package net.mobilelize.netprodis.mixin;

import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.listener.PacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(NetworkThreadUtils.class)
public class NetworkMixin {
    @Redirect(
        method = "method_11072",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/network/listener/PacketListener;shouldCrashOnException()Z")
    )
    private static boolean suppressClientPacketFailure(PacketListener listener) {
        return !(listener instanceof ClientPlayPacketListener) && listener.shouldCrashOnException();
    }
}
