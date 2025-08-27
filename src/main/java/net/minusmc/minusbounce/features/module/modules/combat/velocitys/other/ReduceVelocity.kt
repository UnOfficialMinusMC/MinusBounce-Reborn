package net.minusmc.minusbounce.features.module.modules.combat.velocitys.other

import net.minusmc.minusbounce.features.module.modules.combat.velocitys.VelocityMode
import net.minusmc.minusbounce.value.FloatValue

class ReduceVelocity : VelocityMode("Reduce") {
    private val attackReduceAmount = FloatValue("AttackReduceAmount", 0.8f, 0.3f, 1f)

    override fun onUpdate() {
        val player = mc.thePlayer ?: return

        if (player.hurtTime >= 3) {
            val factor = attackReduceAmount.get().toDouble()
            player.motionX *= factor
            player.motionZ *= factor
        }
    }
}