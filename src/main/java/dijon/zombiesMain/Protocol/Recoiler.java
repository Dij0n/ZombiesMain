package dijon.zombiesMain.Protocol;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.WrappedAttribute;
import dijon.zombiesMain.Guns.Gun;
import org.bukkit.entity.Player;

import java.util.Collections;

public class Recoiler {

    PacketContainer zoomInPacket;
    PacketContainer zoomOutPacket;
    PacketContainer adsPacket;
    PacketContainer adsZoomOutPacket;

    Player p;
    Gun gun;

    public Recoiler(Player p, Gun customGun){
        this.p = p;
        this.gun = customGun;

        initializeZooms();
        initializeADSZooms();
    }

    public Recoiler(Player p){
        this.p = p;
        this.gun = null;
        initializeZooms();
    }

    public void zoomOut(){
        ProtocolLibrary.getProtocolManager().sendServerPacket(p, zoomOutPacket);
    }

    public void normalZoom(){
        ProtocolLibrary.getProtocolManager().sendServerPacket(p, zoomInPacket);
    }

    public void normalZoomADS(){
        if(gun == null) return;
        ProtocolLibrary.getProtocolManager().sendServerPacket(p, adsPacket);
    }

    public void zoomOutADS(){
        if(gun == null) return;
        ProtocolLibrary.getProtocolManager().sendServerPacket(p, adsZoomOutPacket);
    }


    private void initializeZooms(){


        zoomOutPacket = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.UPDATE_ATTRIBUTES);
        zoomOutPacket.getIntegers().write(0, p.getEntityId());

        WrappedAttribute speedAttribute = WrappedAttribute.newBuilder()
                .attributeKey("generic.movement_speed")
                .baseValue(0.12)
                .build();

        zoomOutPacket.getAttributeCollectionModifier().write(0, Collections.singletonList(speedAttribute));

        zoomInPacket = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.UPDATE_ATTRIBUTES);
        zoomInPacket.getIntegers().write(0, p.getEntityId());

        WrappedAttribute normalAttribute = WrappedAttribute.newBuilder()
                .attributeKey("generic.movement_speed")
                .baseValue(0.1)
                .build();

        zoomInPacket.getAttributeCollectionModifier().write(0, Collections.singletonList(normalAttribute));
    }

    private void initializeADSZooms(){
        adsPacket = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.UPDATE_ATTRIBUTES);
        adsPacket.getIntegers().write(0, p.getEntityId());

        WrappedAttribute adsAttribute = WrappedAttribute.newBuilder()
                .attributeKey("generic.movement_speed")
                .baseValue(0.065)
                .build();

        adsPacket.getAttributeCollectionModifier().write(0, Collections.singletonList(adsAttribute));

        adsZoomOutPacket = ProtocolLibrary.getProtocolManager().createPacket(PacketType.Play.Server.UPDATE_ATTRIBUTES);
        adsZoomOutPacket.getIntegers().write(0, p.getEntityId());

        WrappedAttribute adsZoomAttribute = WrappedAttribute.newBuilder()
                .attributeKey("generic.movement_speed")
                .baseValue(0.063)
                .build();

        adsZoomOutPacket.getAttributeCollectionModifier().write(0, Collections.singletonList(adsZoomAttribute));
    }

}
