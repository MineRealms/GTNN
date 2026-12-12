package dev.arbor.gtnn.mixin.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.ToastComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import dev.arbor.gtnn.GTNN;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@OnlyIn(Dist.CLIENT)
@Mixin(ToastComponent.class)
public class ToastKiller {

    //? if forge {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public void killToasts(GuiGraphics p_283249_, CallbackInfo ci) {
    //?} else {
    /*
    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;)V", at = @At("HEAD"), cancellable = true, remap = false)
    public void killToasts(GuiGraphics p_283249_, CallbackInfo ci) {
    */
    //?}
        // Debug.Log("Killed a toast that tried to draw");
        if (GTNN.getClientConfig().killToast) ci.cancel();
    }

    //? if forge {
    @Inject(method = "addToast", at = @At("HEAD"), cancellable = true)
    public void addToast(Toast pToast, CallbackInfo ci) {
    //?} else {
    /*
    @Inject(method = "addToast(Lnet/minecraft/client/gui/components/toasts/Toast;)V", at = @At("HEAD"), cancellable = true, remap = false)
    public void addToast(Toast pToast, CallbackInfo ci) {
    */
    //?}
        if (GTNN.getClientConfig().killToast) ci.cancel();
    }

    @OnlyIn(Dist.CLIENT)
    @Mixin(targets = "net.minecraft.client.gui.components.toasts.ToastComponent$ToastInstance")
    static class ToastInstance<T extends Toast> { // inner class of ToastManager

        //? if forge {
        @Inject(method = "render", at = @At("HEAD"), cancellable = true)
        //?} else {
        /*
        @Inject(method = "render(ILnet/minecraft/client/gui/GuiGraphics;)Z", at = @At("HEAD"), cancellable = true, remap = false)
        */
        //?}
        public void render(int pScreenWidth, GuiGraphics pGuiGraphics, CallbackInfoReturnable<Boolean> cir) {
            if (GTNN.getClientConfig().killToast) cir.setReturnValue(true);
        }
    }
}
