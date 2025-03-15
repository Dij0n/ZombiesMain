package dijon.zombiesMain.Entities.StaticModels.Templates;

import dijon.zombiesMain.ZombiesMain;
import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.scheduler.BukkitRunnable;
import org.joml.Vector3f;

public abstract class PhysicsModel extends StaticModel{

    private float mass = 1.0f;
    private float size = 0.25f; // Half the width of the cube
    private Vector3f velocity = new Vector3f(0, 0, 0);
    private Vector3f angularVelocity = new Vector3f(0, 0, 0);
    private float restitution = 0.8f;
    private float friction = 0.7f;

    private Vector3f GRAVITY = new Vector3f(0, -0.04f, 0);

    public PhysicsModel(String modelPath) {
        super(modelPath);
        physicsRunnable.runTaskTimer(ZombiesMain.instance, 0, 1);
    }

    @Override
    public void remove(){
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

    public void applyImpulse(float impulseX, float impulseY, float impulseZ) {
        velocity.x += impulseX / mass;
        velocity.y += impulseY / mass;
        velocity.z += impulseZ / mass;
    }

    public void updatePhysics() {
        setInterpolation();
        applyForce(
                GRAVITY.x * mass,
                GRAVITY.y * mass,
                GRAVITY.z * mass
        );

        // Check for collisions with the hitbox
        checkHitboxCollisions();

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

    // Get the min and max points of the hitbox in world space
    private Vector3f[] getHitboxBounds() {
        Vector3f center = getPointerPosition();

        // Min and max points of the axis-aligned bounding box
        Vector3f min = new Vector3f(
                center.x - size,
                center.y - size,
                center.z - size
        );

        Vector3f max = new Vector3f(
                center.x + size,
                center.y + size,
                center.z + size
        );

        return new Vector3f[] { min, max };
    }

    // Simplified collision detection that checks each block the hitbox might intersect
    private void checkHitboxCollisions() {
        Vector3f[] bounds = getHitboxBounds();
        Vector3f min = bounds[0];
        Vector3f max = bounds[1];

        // Add velocity to get the next position's bounds
        Vector3f nextMin = new Vector3f(min.x + velocity.x, min.y + velocity.y, min.z + velocity.z);
        Vector3f nextMax = new Vector3f(max.x + velocity.x, max.y + velocity.y, max.z + velocity.z);

        // Find blocks that might intersect with the hitbox's path
        int minBlockX = (int) Math.floor(Math.min(min.x, nextMin.x));
        int minBlockY = (int) Math.floor(Math.min(min.y, nextMin.y));
        int minBlockZ = (int) Math.floor(Math.min(min.z, nextMin.z));
        int maxBlockX = (int) Math.ceil(Math.max(max.x, nextMax.x));
        int maxBlockY = (int) Math.ceil(Math.max(max.y, nextMax.y));
        int maxBlockZ = (int) Math.ceil(Math.max(max.z, nextMax.z));

        World world = itemDisplay.getWorld();

        // Track if we've had any collision this frame
        boolean hadCollision = false;
        Vector3f collisionNormal = new Vector3f(0, 0, 0);

        // Check each block in the potential collision area
        for (int x = minBlockX; x <= maxBlockX; x++) {
            for (int y = minBlockY; y <= maxBlockY; y++) {
                for (int z = minBlockZ; z <= maxBlockZ; z++) {
                    Block block = world.getBlockAt(x, y, z);

                    // Skip air blocks
                    if (block.getType() == Material.AIR) {
                        continue;
                    }

                    // Simple AABB vs AABB collision test
                    if (nextMin.x < x + 1 && nextMax.x > x &&
                            nextMin.y < y + 1 && nextMax.y > y &&
                            nextMin.z < z + 1 && nextMax.z > z) {

                        // Calculate which face we're colliding with
                        Vector3f blockCenter = new Vector3f(x + 0.5f, y + 0.5f, z + 0.5f);
                        Vector3f direction = new Vector3f(
                                getPointerPosition().x - blockCenter.x,
                                getPointerPosition().y - blockCenter.y,
                                getPointerPosition().z - blockCenter.z
                        );

                        // Determine dominant axis for collision normal
                        float absX = Math.abs(direction.x);
                        float absY = Math.abs(direction.y);
                        float absZ = Math.abs(direction.z);

                        if (absX > absY && absX > absZ) {
                            collisionNormal.x = Math.signum(direction.x);
                            collisionNormal.y = 0;
                            collisionNormal.z = 0;
                        } else if (absY > absX && absY > absZ) {
                            collisionNormal.x = 0;
                            collisionNormal.y = Math.signum(direction.y);
                            collisionNormal.z = 0;
                        } else {
                            collisionNormal.x = 0;
                            collisionNormal.y = 0;
                            collisionNormal.z = Math.signum(direction.z);
                        }

                        hadCollision = true;
                        break;
                    }
                }
                if (hadCollision) break;
            }
            if (hadCollision) break;
        }

        // If we found a collision, respond to it
        if (hadCollision) {
            handleCollision(collisionNormal);
        }
    }

    private void handleCollision(Vector3f normal) {
        float dotProduct = velocity.dot(normal);
        Vector3f currentPos = getPointerPosition();
        Bukkit.getLogger().info(String.valueOf(dotProduct));

        if (dotProduct < 0) {
            velocity.x = velocity.x - (2.0f * dotProduct * normal.x * restitution);
            velocity.y = velocity.y - (2.0f * dotProduct * normal.y * restitution);
            velocity.z = velocity.z - (2.0f * dotProduct * normal.z * restitution);

            Vector3f tangent = new Vector3f();
            if (dotProduct <= -0.1) {
                // Project velocity onto the collision plane
                float normalDotVel = normal.dot(velocity);
                tangent.x = velocity.x - normal.x * normalDotVel;
                tangent.y = velocity.y - normal.y * normalDotVel;
                tangent.z = velocity.z - normal.z * normalDotVel;

                // Normalize tangent
                float tangentLength = (float) Math.sqrt(
                        tangent.x * tangent.x +
                                tangent.y * tangent.y +
                                tangent.z * tangent.z
                );

                if (tangentLength > 0.001f) {
                    tangent.x /= tangentLength;
                    tangent.y /= tangentLength;
                    tangent.z /= tangentLength;
                } else {
                    // If tangent is nearly zero, compute a default tangent
                    tangent = computeTangentVector(normal);
                }
            } else {
                return;
            }

            // Calculate contact point offset in the tangent direction
            Vector3f contactPoint = new Vector3f(
                    currentPos.x + tangent.x * size,
                    currentPos.y + tangent.y * size,
                    currentPos.z + tangent.z * size
            );

            // Calculate relative position from center to contact
            Vector3f relativeContact = new Vector3f(
                    contactPoint.x - currentPos.x,
                    contactPoint.y - currentPos.y,
                    contactPoint.z - currentPos.z
            );

            // Keep impact force along the normal
            Vector3f impactForce = new Vector3f(
                    -normal.x * Math.abs(dotProduct) * 0.2f,
                    -normal.y * Math.abs(dotProduct) * 0.2f,
                    -normal.z * Math.abs(dotProduct) * 0.2f
            );

            // Add frictional force component (tangential to surface)
            float normalForce = Math.abs(dotProduct); // Approximation of normal force

            // Add friction force in the tangent direction
            impactForce.x += tangent.x * friction * normalForce * 0.2f;
            impactForce.y += tangent.y * friction * normalForce * 0.2f;
            impactForce.z += tangent.z * friction * normalForce * 0.2f;

            // Calculate torque
            Vector3f torque = relativeContact.cross(impactForce);

            // Apply torque to angular velocity
            float inertia = (mass * size * size);
            angularVelocity.x += torque.x / inertia;
            angularVelocity.y += torque.y / inertia;
            angularVelocity.z += torque.z / inertia;
        }
    }

    public Vector3f getPointerPosition() {
        return new Vector3f(
                (float) (itemDisplay.getTransformation().getTranslation().x + itemDisplay.getLocation().getX()),
                (float) (itemDisplay.getTransformation().getTranslation().y + itemDisplay.getLocation().getY()),
                (float) (itemDisplay.getTransformation().getTranslation().z + itemDisplay.getLocation().getZ())
        );
    }

    private Vector3f computeTangentVector(Vector3f normal) {
        Vector3f tangent = new Vector3f();

        // Find a non-parallel vector to compute a cross product with
        Vector3f ref = new Vector3f(1, 0, 0); // Try X axis first

        // If normal is nearly parallel to ref, use Y axis instead
        if (Math.abs(normal.x) > 0.9f) {
            ref = new Vector3f(0, 1, 0);
        }

        // Cross product gives us a vector perpendicular to the normal
        tangent.x = normal.y * ref.z - normal.z * ref.y;
        tangent.y = normal.z * ref.x - normal.x * ref.z;
        tangent.z = normal.x * ref.y - normal.y * ref.x;

        // Normalize
        float tangentLength = (float) Math.sqrt(
                tangent.x * tangent.x +
                        tangent.y * tangent.y +
                        tangent.z * tangent.z
        );

        if (tangentLength > 0.001f) {
            tangent.x /= tangentLength;
            tangent.y /= tangentLength;
            tangent.z /= tangentLength;
        } else {
            // If somehow we still got a zero vector, use a default
            tangent.set(0, 1, 0);
        }

        return tangent;
    }

    public BukkitRunnable physicsRunnable = new BukkitRunnable() {
        @Override
        public void run() {
            updatePhysics();
            //visualizeHitbox();
        }
    };

    // Debug method to visualize the hitbox (optional)
    public void visualizeHitbox() {
        Vector3f[] bounds = getHitboxBounds();
        Vector3f min = bounds[0];
        Vector3f max = bounds[1];
        World world = itemDisplay.getWorld();

        // Corners of the box
        float minX = min.x, minY = min.y, minZ = min.z;
        float maxX = max.x, maxY = max.y, maxZ = max.z;

        // Draw particles at each corner
        world.spawnParticle(Particle.FLAME, minX, minY, minZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, maxX, minY, minZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, minX, maxY, minZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, maxX, maxY, minZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, minX, minY, maxZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, maxX, minY, maxZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, minX, maxY, maxZ, 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.FLAME, maxX, maxY, maxZ, 1, 0, 0, 0, 0);
    }



}
