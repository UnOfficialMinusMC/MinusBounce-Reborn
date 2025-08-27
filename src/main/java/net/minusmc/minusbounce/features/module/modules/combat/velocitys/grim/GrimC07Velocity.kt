package net.minusmc.minusbounce.features.module.modules.combat.velocitys.grim

import net.minusmc.minusbounce.event.ReceivedPacketEvent
import net.minusmc.minusbounce.features.module.modules.combat.velocitys.VelocityMode
import net.minecraft.network.play.server.S12PacketEntityVelocity
import net.minecraft.network.play.server.S27PacketExplosion
import net.minecraft.network.play.client.C03PacketPlayer
import net.minecraft.network.play.client.C07PacketPlayerDigging
import net.minecraft.util.BlockPos
import net.minecraft.util.EnumFacing

class GrimC07Velocity : VelocityMode("GrimC07") {
    private val useC06 = true
    private var canCancel = false

    override fun onEnable() {
        canCancel = false
    }

    override fun onUpdate() {
        if (canCancel) {
            if (useC06)
                mc.netHandler.addToSendQueue(C03PacketPlayer.C06PacketPlayerPosLook(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ, mc.thePlayer.rotationYaw, mc.thePlayer.rotationPitch, mc.thePlayer.onGround))
            else
                mc.netHandler.addToSendQueue(C03PacketPlayer(mc.thePlayer.onGround))

            mc.netHandler.addToSendQueue(
                C07PacketPlayerDigging(
                    C07PacketPlayerDigging.Action.STOP_DESTROY_BLOCK,
                    BlockPos(mc.thePlayer),
                    EnumFacing.DOWN
                )
            )
            canCancel = false
        }
    }

    override fun onReceivedPacket(event: ReceivedPacketEvent) {
        val packet = event.packet

        if (packet is S12PacketEntityVelocity && packet.entityID == mc.thePlayer.entityId) {
            event.isCancelled = true
            canCancel = true
        } else if (packet is S27PacketExplosion) {
            event.isCancelled = true
            canCancel = true
        }
    }
}
