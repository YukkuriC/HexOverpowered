package io.yukkuric.hexop.actions

import at.petrak.hexcasting.api.casting.ActionRegistryEntry
import at.petrak.hexcasting.api.casting.castables.Action
import at.petrak.hexcasting.api.casting.math.HexDir
import at.petrak.hexcasting.api.casting.math.HexPattern
import io.yukkuric.hexop.HexOverpowered.opModLoc
import io.yukkuric.hexop.actions.attack.OpFactorCut
import io.yukkuric.hexop.actions.mind_env.*
import net.minecraft.resources.ResourceLocation

class HexOPActions {
    companion object {
        private val CACHED: MutableMap<ResourceLocation, ActionRegistryEntry> = HashMap()

        init {
            wrap("yjsp_media", "eaddaddaeaeaddaddaeaeaddaddae", HexDir.NORTH_EAST, OpChargeMedia)
            wrap("get_personal_media", "qqaqqea", HexDir.EAST, OpGetAttr.GetMana)
            wrap("get_personal_media_max", "qqaqqqd", HexDir.EAST, OpGetAttr.GetMaxMana)
            // mind env
            wrap("mind_stack/push", "waawweeeeedd", HexDir.SOUTH_WEST, OpMindStackEdit.PUSH)
            wrap("mind_stack/pop", "wqaqwweeeee", HexDir.SOUTH_WEST, OpMindStackEdit.POP)
            wrap("mind_stack/size", "waawweeeeewaa", HexDir.SOUTH_WEST, OpMindStackSize)
            wrap("mind_patterns", "waawweeeeaaeaeaeaeaw", HexDir.SOUTH_WEST, OpMindPatterns)
            wrap("mind_env/schedule", "waawedaqqqqdeaqq", HexDir.SOUTH_WEST, OpScheduleCall)
            wrap("mind_env/running_code", "wqaqwweeeeeqdeaqq", HexDir.SOUTH_WEST, OpScheduledCode)
            wrap("check_hostility", "qqqqwdeddqde", HexDir.EAST, OpCheckHostility)
            // attacking spells
            wrap("factor_cut", "waawaawawdeddwaaqawdwddwddw", HexDir.WEST, OpFactorCut)
        }

        @JvmStatic
        fun registerActions(handler: java.util.function.BiConsumer<ResourceLocation, ActionRegistryEntry>) {
            for ((key, value) in CACHED) handler.accept(key, value)
        }

        private fun wrap(name: String, signature: String, dir: HexDir, action: Action?): ActionRegistryEntry {
            val pattern = HexPattern.fromAngleString(signature, dir, false)
            val key = opModLoc(name)
            val entry = ActionRegistryEntry(pattern, action)
            CACHED[key] = entry
            return entry
        }
    }
}
