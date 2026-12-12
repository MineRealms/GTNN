package dev.arbor.gtnn.mixin.mc;

import com.gregtechceu.gtceu.api.recipe.GTRecipeType;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
//? if forge {
import net.minecraftforge.registries.ForgeRegistries;
//?} else {
/*
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeHolder;
*/
//?}

import com.google.gson.JsonElement;
import dev.arbor.gtnn.data.recipes.OreReplace;
import java.util.Map;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if neoforge {
/*
import com.google.common.collect.Multimap;
*/
//?}

@Mixin(RecipeManager.class)
public abstract class RecipeManagerMixin {

    //? if forge {
    @Shadow
    private Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> recipes;

    @Inject(method = "apply*", at = @At(value = "TAIL"))
    private void adjustRecipe(Map<ResourceLocation, JsonElement> map, ResourceManager resourceManager,
                              ProfilerFiller profiler, CallbackInfo ci) {
        for (RecipeType<?> recipeType : ForgeRegistries.RECIPE_TYPES) {
            // GT recipes
            if (recipeType instanceof GTRecipeType) {
                var recipes = this.recipes.get(recipeType);
                if (recipes != null) {
                    // replace gt recipes
                    recipes.values().forEach(OreReplace::init);
                }
            }
        }
    }
    //?} else {
    /*
    @Shadow
    private Multimap<RecipeType<?>, RecipeHolder<?>> byType;

    @Inject(method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V",
            at = @At(value = "TAIL"),
            remap = false)
    private void adjustRecipe(Map<ResourceLocation, JsonElement> map, ResourceManager resourceManager,
                              ProfilerFiller profiler, CallbackInfo ci) {
        for (RecipeType<?> recipeType : BuiltInRegistries.RECIPE_TYPE) {
            if (recipeType instanceof GTRecipeType) {
                var recipes = this.byType.get(recipeType);
                for (RecipeHolder<?> holder : recipes) {
                    OreReplace.init(holder.value());
                }
            }
        }
    }
    */
    //?}
}
