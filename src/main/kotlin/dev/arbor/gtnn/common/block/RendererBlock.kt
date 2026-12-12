package dev.arbor.gtnn.common.block

//? if forge {
import com.gregtechceu.gtceu.api.block.AppearanceBlock
//?} else {
/*
import net.minecraft.world.level.block.Block
*/
//?}
import com.lowdragmc.lowdraglib.client.renderer.IBlockRendererProvider
import com.lowdragmc.lowdraglib.client.renderer.IRenderer
import net.minecraft.world.level.block.state.BlockState
import net.minecraftforge.api.distmarker.Dist
import net.minecraftforge.api.distmarker.OnlyIn

open class RendererBlock(properties: Properties, val renderer: IRenderer?) :
    //? if forge {
    AppearanceBlock(properties),
    //?} else {
    /*
    Block(properties),
    */
    //?}
    IBlockRendererProvider {
    @OnlyIn(Dist.CLIENT)
    override fun getRenderer(state: BlockState?): IRenderer? {
        return renderer
    }
}