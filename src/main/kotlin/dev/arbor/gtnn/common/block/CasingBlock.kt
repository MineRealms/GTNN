package dev.arbor.gtnn.common.block

import net.minecraft.network.chat.Component
import net.minecraft.network.chat.MutableComponent
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.TooltipFlag
//? if forge {
import net.minecraft.world.level.BlockGetter
//?} else {
/*
import net.minecraft.world.item.Item
*/
//?}
import net.minecraft.world.level.block.Block

open class CasingBlock(properties: Properties) : Block(properties) {
    private val tooltips = ArrayList<Component>()

    fun addTooltip(vararg components: Component) {
        this.tooltips.addAll(listOf(*components))
    }

    fun addTooltip(components: MutableList<MutableComponent>) {
        this.tooltips.addAll(components)
    }

    //? if forge {
    override fun appendHoverText(
        stack: ItemStack, level: BlockGetter?, tooltip: MutableList<Component>, flag: TooltipFlag
    ) {
        super.appendHoverText(stack, level, tooltip, flag)
        if (!this.tooltips.isEmpty()) {
            tooltip.addAll(this.tooltips)
        }
    }
    //?} else {
    /*
    override fun appendHoverText(
        stack: ItemStack, context: Item.TooltipContext, tooltip: MutableList<Component>, flag: TooltipFlag
    ) {
        super.appendHoverText(stack, context, tooltip, flag)
        if (!this.tooltips.isEmpty()) {
            tooltip.addAll(this.tooltips)
        }
    }
    */
    //?}
}