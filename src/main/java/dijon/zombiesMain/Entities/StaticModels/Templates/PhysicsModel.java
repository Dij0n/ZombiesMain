package dijon.zombiesMain.Entities.StaticModels.Templates;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.BoundingBox;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public abstract class PhysicsModel extends StaticModel{

    private float mass = 1.0f;
    private float size = 0.25f;
    private Vector3f velocity = new Vector3f(0, 0, 0);
    private Vector3f angularVelocity = new Vector3f(0, 0, 0);
    private float restitution = 1f;
    private float friction = 0.5f;

    private Vector3f GRAVITY = new Vector3f(0, -0.04f, 0);

    private List<Vector3f> vertices = new ArrayList<>();

    public PhysicsModel(String modelPath) {
        super(modelPath);
        physicsRunnable.runTaskTimer(ZombiesMain.instance, 0, 1);
        initializeVertices();
    }

    private void initializeVertices() {
        vertices.add(new Vector3f(-size, -size, -size));
        vertices.add(new Vector3f(size, -size, -size));
        vertices.add(new Vector3f(-size, size, -size));
        vertices.add(new Vector3f(size, size, -size));
        vertices.add(new Vector3f(-size, -size, size));
        vertices.add(new Vector3f(size, -size, size));
        vertices.add(new Vector3f(-size, size, size));
        vertices.add(new Vector3f(size, size, size));
    }

    // Add or remove vertices for custom shapes
    public void addVertex(float x, float y, float z) {
        vertices.add(new Vector3f(x, y, z));
    }

    public void clearVertices() {
        vertices.clear();
    }

    @Override
    public void remove() {
        itemDisplay.remove();
        physicsRunnable.cancel();
    }

    public void applyForce(float forceX, float forceY, float forceZ) {
        float accelerationX = forceX / mass;
        float accelerationY = forceY / mass;
        float accelerationZ = forceZ / mass;

        velocity.x += accelerationX;
        velocity.y += accelerationY;
        velocity.z += accelerationZ;
    }

    public void applyForceAtPoint(float forceX, float forceY, float forceZ, float pointX, float pointY, float pointZ) {
        Vector3f force = new Vector3f(forceX, forceY, forceZ);
        Vector3f point = new Vector3f(pointX, pointY, pointZ);

        applyForce(forceX, forceY, forceZ);

        Vector3f relativePos = new Vector3f(
                point.x - getPointerPosition().x,
                point.y - getPointerPosition().y,
                point.z - getPointerPosition().z
        );

        Vector3f torque = relativePos.cross(force);

        float inertia = (mass * size * size) / 6.0f;

        float angAccelX = torque.x / inertia;
        float angAccelY = torque.y / inertia;
        float angAccelZ = torque.z / inertia;

        angularVelocity.x += angAccelX;
        angularVelocity.y += angAccelY;
        angularVelocity.z += angAccelZ;

        float angularDamping = 0.98f;
        angularVelocity.x *= angularDamping;
        angularVelocity.y *= angularDamping;
        angularVelocity.z *= angularDamping;
    }

    public void updatePhysics() {
        setInterpolation();
        applyForce(
                GRAVITY.x * mass,
                GRAVITY.y * mass,
                GRAVITY.z * mass
        );

        // Predict next position
        Vector3f nextPosition = new Vector3f(
                getPointerPosition().x + velocity.x,
                getPointerPosition().y + velocity.y,
                getPointerPosition().z + velocity.z
        );

        // Check for collisions and resolve them
        checkAndResolveCollisions(nextPosition);

        // Move the object
        transform(velocity.x, velocity.y, velocity.z);

        // Apply rotation
        rotateX(angularVelocity.x);
        rotateY(angularVelocity.y);
        rotateZ(angularVelocity.z);

        // Apply damping
        float linearDamping = 0.935f;
        velocity.x *= linearDamping;
        velocity.y *= linearDamping;
        velocity.z *= linearDamping;
        angularVelocity.x *= linearDamping;
        angularVelocity.y *= linearDamping;
        angularVelocity.z *= linearDamping;
    }

    private void checkAndResolveCollisions(Vector3f nextPosition) {
        // Get the world and current position
        World world = itemDisplay.getWorld();

        // Get the current rotation
        Quaternionf rotation = getQuaternionRotation();

        // Calculate the bounding box in the next position
        BoundingBox nextBoundingBox = calculateAABBBoundingBox(nextPosition, rotation);

        // Find all blocks that the bounding box might intersect with
        List<Block> potentialCollisions = getBlocksInBoundingBox(world, nextBoundingBox);

        // Check for collisions with each block
        for (Block block : potentialCollisions) {
            BoundingBox blockBox = BoundingBox.of(block);

            // Calculate the exact collision point and normal
            CollisionResult result = findCollisionDetails(nextBoundingBox, blockBox);

            if (result != null) {
                // Resolve the collision
                resolveCollision(result);
            }
        }
    }

    private Quaternionf getQuaternionRotation() {
        // Get the current rotation quaternion from the item display
        return new Quaternionf(
                itemDisplay.getTransformation().getLeftRotation().x,
                itemDisplay.getTransformation().getLeftRotation().y,
                itemDisplay.getTransformation().getLeftRotation().z,
                itemDisplay.getTransformation().getLeftRotation().w
        );
    }

    private BoundingBox calculateAABBBoundingBox(Vector3f position, Quaternionf rotation) {
        // Transform all vertices to world space and find the min/max of each axis
        float minX = Float.MAX_VALUE, minY = Float.MAX_VALUE, minZ = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE, maxY = -Float.MAX_VALUE, maxZ = -Float.MAX_VALUE;

        for (Vector3f vertex : vertices) {
            // Rotate the vertex
            Vector3f rotatedVertex = new Vector3f(vertex);
            rotation.transform(rotatedVertex);

            // Translate the vertex
            rotatedVertex.add(position);

            // Update the bounds
            minX = Math.min(minX, rotatedVertex.x);
            minY = Math.min(minY, rotatedVertex.y);
            minZ = Math.min(minZ, rotatedVertex.z);
            maxX = Math.max(maxX, rotatedVertex.x);
            maxY = Math.max(maxY, rotatedVertex.y);
            maxZ = Math.max(maxZ, rotatedVertex.z);
        }

        return new BoundingBox(minX, minY, minZ, maxX, maxY, maxZ);
    }

    private List<Block> getBlocksInBoundingBox(World world, BoundingBox box) {
        List<Block> blocks = new ArrayList<>();

        // Get the min and max coordinates of the bounding box
        int minX = (int) Math.floor(box.getMinX());
        int minY = (int) Math.floor(box.getMinY());
        int minZ = (int) Math.floor(box.getMinZ());
        int maxX = (int) Math.ceil(box.getMaxX());
        int maxY = (int) Math.ceil(box.getMaxY());
        int maxZ = (int) Math.ceil(box.getMaxZ());

        // Add all blocks in the region to the list
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if(world.getBlockAt(x, y, z).isSolid()) blocks.add(world.getBlockAt(x, y, z));
                }
            }
        }

        return blocks;
    }

    private CollisionResult findCollisionDetails(BoundingBox objectBox, BoundingBox blockBox) {
        // Check if the boxes intersect
        if (!objectBox.overlaps(blockBox)) {
            return null;
        }

        // Calculate the overlap on each axis
        float overlapX = (float) Math.min(
                objectBox.getMaxX() - blockBox.getMinX(),
                blockBox.getMaxX() - objectBox.getMinX()
        );

        float overlapY = (float) Math.min(
                objectBox.getMaxY() - blockBox.getMinY(),
                blockBox.getMaxY() - objectBox.getMinY()
        );

        float overlapZ = (float) Math.min(
                objectBox.getMaxZ() - blockBox.getMinZ(),
                blockBox.getMaxZ() - objectBox.getMinZ()
        );

        // Find the minimum overlap
        Vector3f normal = new Vector3f();
        float penetrationDepth;

        if (overlapX < overlapY && overlapX < overlapZ) {
            penetrationDepth = overlapX;
            normal.x = (objectBox.getCenter().getX() < blockBox.getCenter().getX()) ? -1 : 1;
        } else if (overlapY < overlapZ) {
            penetrationDepth = overlapY;
            normal.y = (objectBox.getCenter().getY() < blockBox.getCenter().getY()) ? -1 : 1;
        } else {
            penetrationDepth = overlapZ;
            normal.z = (objectBox.getCenter().getZ() < blockBox.getCenter().getZ()) ? -1 : 1;
        }

        // Calculate the collision point (approximation)
        Vector3f collisionPoint = new Vector3f(
                (float) (blockBox.getCenter().getX() - normal.x * blockBox.getWidthX() / 2),
                (float) (blockBox.getCenter().getY() - normal.y * blockBox.getHeight() / 2),
                (float) (blockBox.getCenter().getZ() - normal.z * blockBox.getWidthZ() / 2)
        );

        return new CollisionResult(collisionPoint, normal, penetrationDepth);
    }

    private void resolveCollision(CollisionResult collision) {
        // Calculate velocity along the normal
        float velocityAlongNormal = velocity.dot(collision.collisionNormal);

        // Only resolve if objects are moving toward each other
        if (velocityAlongNormal >= 0) {
            return;
        }

        // Calculate impulse
        float j = -(1 + restitution) * velocityAlongNormal;
        j /= 1 / mass;

        // Apply impulse
        Vector3f impulse = new Vector3f(collision.collisionNormal).mul(j);
        velocity.add(new Vector3f(impulse).div(mass));

        // Calculate and apply friction
        Vector3f tangent = new Vector3f(velocity);
        tangent.sub(new Vector3f(collision.collisionNormal).mul(velocityAlongNormal));
        float tangentMagnitude = tangent.length();

        if (tangentMagnitude > 0.001f) {
            tangent.normalize();
            float frictionImpulse = -tangentMagnitude * friction;
            velocity.add(new Vector3f(tangent).mul(frictionImpulse / mass));
        }

        // Apply position correction to prevent sinking
        float percent = 0.4f; // Penetration percentage to correct
        float slop = 0.01f; // Penetration allowance

        Vector3f correction = new Vector3f(collision.collisionNormal).mul(
                Math.max(collision.penetrationDepth - slop, 0) * percent
        );

        // Apply correction in the opposite direction of the collision normal
        Vector3f adjustedVelocity = new Vector3f(velocity);
        adjustedVelocity.sub(new Vector3f(collision.collisionNormal).mul(
                velocityAlongNormal + correction.length()
        ));

        velocity.set(adjustedVelocity);
    }

    public Vector3f getPointerPosition() {
        return new Vector3f(
                (float) (itemDisplay.getTransformation().getTranslation().x + itemDisplay.getLocation().getX()),
                (float) (itemDisplay.getTransformation().getTranslation().y + itemDisplay.getLocation().getY()),
                (float) (itemDisplay.getTransformation().getTranslation().z + itemDisplay.getLocation().getZ())
        );
    }

    public BukkitRunnable physicsRunnable = new BukkitRunnable() {
        @Override
        public void run() {
            updatePhysics();
        }
    };

    private class CollisionResult {
        Vector3f collisionPoint;
        Vector3f collisionNormal;
        float penetrationDepth;

        public CollisionResult(Vector3f point, Vector3f normal, float depth) {
            this.collisionPoint = point;
            this.collisionNormal = normal;
            this.penetrationDepth = depth;
        }
    }

    //TODO
    // Make a debug to see the AABB bounding box
    // Fix the collision point approximation
    // Allow it to apply a force at the point of collision on the box

}
