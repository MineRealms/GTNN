package dev.arbor.gtnn.common.item.behaviors

import com.gregtechceu.gtceu.api.item.ComponentItem
import com.gregtechceu.gtceu.api.item.component.IAddInformation
import com.gregtechceu.gtceu.api.item.component.IItemComponent
import dev.arbor.gtnn.api.item.INNDurabilityBar
import net.minecraft.client.color.item.ItemColor
import net.minecraft.nbt.CompoundTag
import net.minecraft.nbt.Tag
import net.minecraft.network.chat.Component
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
//? if neoforge {
/*
import com.gregtechceu.gtceu.common.data.item.GTDataComponents
import net.minecraft.world.item.Item
import net.minecraft.world.item.component.CustomData
*/
//?}
//? if forge {
import net.minecraft.world.level.Level
//?}
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn
import java.util.function.Supplier
import kotlin.math.min

//? if neoforge {
/*
private const val CATALYST_STATS_KEY = "GTNN.CatalystStats"

private fun ItemStack.catalystStatsTag(): CompoundTag {
    val root = getOrDefault(GTDataComponents.DATA_COPY_TAG, CustomData.of(CompoundTag())).copyTag()
    return if (root.contains(CATALYST_STATS_KEY, Tag.TAG_COMPOUND.toInt())) {
        root.getCompound(CATALYST_STATS_KEY)
    } else {
        CompoundTag()
    }
}

private fun ItemStack.saveCatalystStatsTag(tag: CompoundTag) {
    val root = getOrDefault(GTDataComponents.DATA_COPY_TAG, CustomData.of(CompoundTag())).copyTag()
    root.put(CATALYST_STATS_KEY, tag)
    set(GTDataComponents.DATA_COPY_TAG, CustomData.of(root))
}
*/
//?}

class CatalystBehavior(private val maxDurability: Int) : IItemComponent, INNDurabilityBar, IAddInformation {
    private fun getCatalystStatsTag(itemStack: ItemStack): CompoundTag? {
        //? if forge {
        return itemStack.getTagElement("GTNN.CatalystStats")
        //?} else {
        /*
        val tag = itemStack.catalystStatsTag()
        return if (tag.isEmpty) null else tag
        */
        //?}
    }

    private fun getOrCreateCatalystStatsTag(itemStack: ItemStack): CompoundTag {
        //? if forge {
        return itemStack.getOrCreateTagElement("GTNN.CatalystStats")
        //?} else {
        /*
        return itemStack.catalystStatsTag()
        */
        //?}
    }

    override fun getMaxDurability(itemStack: ItemStack): Int {
        return maxDurability
    }

    override fun getDamage(itemStack: ItemStack?): Int {
        val compound = itemStack?.let { getCatalystStatsTag(it) }
        if (compound == null || !compound.contains("Damage", Tag.TAG_ANY_NUMERIC.toInt())) {
            return 0
        }
        return compound.getInt("Damage")
    }

    override fun setDamage(itemStack: ItemStack?, damage: Int) {
        val compound = itemStack?.let { getOrCreateCatalystStatsTag(it) }
        compound?.putInt("Damage", min(maxDurability.toDouble(), damage.toDouble()).toInt())
        //? if neoforge {
        /*
        if (itemStack != null && compound != null) itemStack.saveCatalystStatsTag(compound)
        */
        //?}
    }

    //? if forge {
    override fun appendHoverText(
        itemStack: ItemStack, level: Level?, list: MutableList<Component>, tooltipFlag: TooltipFlag
    ) {
        val damage = this.getDamage(itemStack)
        list.add(
            Component.translatable(
                "metaitem.tool.tooltip.durability", maxDurability - damage, maxDurability
            )
        )
    }
    //?} else {
    /*
    override fun appendHoverText(
        itemStack: ItemStack,
        context: Item.TooltipContext,
        list: MutableList<Component>,
        tooltipFlag: TooltipFlag
    ) {
        val damage = this.getDamage(itemStack)
        list.add(
            Component.translatable(
                "metaitem.tool.tooltip.durability", maxDurability - damage, maxDurability
            )
        )
    }
    */
    //?}

    companion object {
        @OnlyIn(Dist.CLIENT)
        fun getItemStackColor(color: Int): Supplier<ItemColor?> {
            return Supplier { ItemColor { _: ItemStack?, i: Int -> if (i == 1) color else -1 } }
        }

        fun getBehaviour(itemStack: ItemStack): CatalystBehavior? {
            val componentItem = itemStack.item as? ComponentItem
            if (componentItem != null) {
                for (component in componentItem.components) {
                    if (component is CatalystBehavior) {
                        return component
                    }
                }
            }
            return null
        }
    }
}