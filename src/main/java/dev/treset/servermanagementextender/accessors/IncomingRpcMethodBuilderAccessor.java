package dev.treset.servermanagementextender.accessors;

import net.minecraft.resources.Identifier;
import net.minecraft.server.jsonrpc.IncomingRpcMethod;

public interface IncomingRpcMethodBuilderAccessor<Params, Result, T extends IncomingRpcMethod<Params, Result>> {
   T msme$register(Identifier id);
}
