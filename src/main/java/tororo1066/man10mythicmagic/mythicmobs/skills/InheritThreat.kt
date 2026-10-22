package tororo1066.man10mythicmagic.mythicmobs.skills

import io.lumine.mythic.api.adapters.AbstractEntity
import io.lumine.mythic.api.config.MythicLineConfig
import io.lumine.mythic.api.skills.ITargetedEntitySkill
import io.lumine.mythic.api.skills.SkillMetadata
import io.lumine.mythic.api.skills.SkillResult
import io.lumine.mythic.core.mobs.ActiveMob
import io.lumine.mythic.core.skills.SkillMechanic
import tororo1066.man10mythicmagic.Man10MythicMagic
import java.io.File

class InheritThreat(config: MythicLineConfig, file: File?) : SkillMechanic(Man10MythicMagic.mythicMobs.skillManager,file,config.line,config), ITargetedEntitySkill {
    init {
        isAsyncSafe = false
    }

    override fun castAtEntity(data: SkillMetadata, target: AbstractEntity): SkillResult {
        val caster = data.caster as? ActiveMob ?: return SkillResult.INVALID_TARGET
        val target = Man10MythicMagic.mythicMobs.mobManager.getActiveMob(target.uniqueId)?.orElse(null) ?: return SkillResult.INVALID_TARGET

        caster.importThreatTable(target.threatTable)

        return SkillResult.SUCCESS
    }
}