package io.yukkuric.hexop.actions

import at.petrak.hexcasting.api.casting.asActionResult
import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getEntity
import at.petrak.hexcasting.api.casting.iota.Iota
import io.yukkuric.hexop.legacy.caster
import io.yukkuric.hexop.mixin.accessor.AccessorMob
import io.yukkuric.hexop.mixin.accessor.AccessorNearestAttackableTargetGoal
import net.minecraft.server.level.ServerPlayer
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.TamableAnimal
import net.minecraft.world.entity.monster.Enemy
import net.minecraft.world.entity.npc.AbstractVillager
import net.minecraft.world.entity.player.Player
import net.minecraft.world.entity.projectile.Projectile

object OpCheckHostility : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val target = args.getEntity(env.world, 0)
        val caster = env.caster
        return hostilityNum(target, caster).asActionResult
    }

    private fun hostilityNum(target: Entity, caster: ServerPlayer?): Int {
        if (caster != null) {
            if (target.isAlliedTo(caster)) return -1
            if (target is TamableAnimal && target.owner == caster) return -1
            if (target is Projectile) return target.owner?.let { hostilityNum(it, caster) } ?: 1
        }
        if (target is AbstractVillager) return -1
        if (target is Enemy) return 1

        if (target is AccessorMob) {
            for (w in target.targetSelector.availableGoals) {
                val goal = w.goal
                if (goal !is AccessorNearestAttackableTargetGoal) continue
                if (Player::class.java.isAssignableFrom(goal.targetType)) return 1
            }
        }
        return 0
    }
}
