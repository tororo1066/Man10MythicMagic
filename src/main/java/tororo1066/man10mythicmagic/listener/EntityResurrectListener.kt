package tororo1066.man10mythicmagic.listener

import io.lumine.mythic.bukkit.events.MythicDamageEvent
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.entity.EntityResurrectEvent
import tororo1066.man10mythicmagic.Man10MythicMagic
import tororo1066.tororopluginapi.sEvent.SEvent

class EntityResurrectListener {

    companion object {
        private const val MYTHIC_TAG = "ignore_resurrect"
        private const val TAG = "man10mythicmagic_ignore_resurrect"
    }

    init {
        SEvent(Man10MythicMagic.plugin).register<EntityResurrectEvent> { e ->
            if (e.isCancelled) return@register
            val player = e.entity as? Player ?: return@register
            if (e.entity.hasMetadata(TAG)) {
                e.isCancelled = true
                val hand = e.hand ?: return@register
                val itemStack = player.inventory.getItem(hand).takeIf { !it.isEmpty } ?: return@register
                itemStack.amount -= 1
            }
        }

        SEvent(Man10MythicMagic.plugin).register<MythicDamageEvent> { e ->
            if (e.damageMetadata.tags.contains(MYTHIC_TAG)) {
                e.target.setMetadata(TAG, Man10MythicMagic.plugin)

                Bukkit.getScheduler().runTask(Man10MythicMagic.plugin, Runnable {
                    e.target.removeMetadata(TAG)
                })
            }
        }
    }
}