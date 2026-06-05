package com.voltclient.mixins;

import com.voltclient.networking.NetworkOptimizer;
import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import net.minecraft.network.ClientConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public class ClientConnectionMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {
        if (NetworkOptimizer.isTcpNoDelayEnabled()) {
            try {
                Channel channel = ((ClientConnection)(Object)this).getChannel();
                if (channel != null && channel.isOpen()) {
                    channel.config().setOption(
                        io.netty.channel.socket.SocketChannelConfig.TCP_NODELAY,
                        true
                    );
                }
            } catch (Exception e) {
                // Silently ignore if TCP_NODELAY cannot be set
            }
        }
    }
}
