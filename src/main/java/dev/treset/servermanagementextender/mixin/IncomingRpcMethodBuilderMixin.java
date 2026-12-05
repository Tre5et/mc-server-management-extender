package dev.treset.servermanagementextender.mixin;

import dev.treset.servermanagementextender.accessors.IncomingRpcMethodBuilderAccessor;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.jsonrpc.IncomingRpcMethod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(IncomingRpcMethod.IncomingRpcMethodBuilder.class)
public abstract class IncomingRpcMethodBuilderMixin<Params, Result, T extends IncomingRpcMethod<Params, Result>> implements IncomingRpcMethodBuilderAccessor<Params, Result, T> {

    @Shadow public abstract IncomingRpcMethod<Params, Result> build();

    @Override
    @SuppressWarnings("unchecked")
    public T msme$register(Identifier id) {
        return (T)Registry.register(BuiltInRegistries.INCOMING_RPC_METHOD, id, this.build());
    }
}
