package com.mathsolvenow.panda.ui.detail.v9.render.strategy;

import com.mathsolvenow.panda.ui.detail.v9.render.bridge.TexBridgeAdapter;
import com.mathsolvenow.panda.ui.detail.v9.render.mapper.CompatSolveContentMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RenderStrategyFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategyFactory;", "", "<init>", "()V", "create", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/RenderStrategy;", "useCompatRenderer", "", "host", "Lcom/mathsolvenow/panda/ui/detail/v9/render/strategy/HistoryRenderHost;", "texBridgeAdapter", "Lcom/mathsolvenow/panda/ui/detail/v9/render/bridge/TexBridgeAdapter;", "solveContentMapper", "Lcom/mathsolvenow/panda/ui/detail/v9/render/mapper/CompatSolveContentMapper;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RenderStrategyFactory {

    @NotNull
    public static final RenderStrategyFactory INSTANCE = new RenderStrategyFactory();

    @NotNull
    public final RenderStrategy create(boolean useCompatRenderer, @NotNull HistoryRenderHost host, @NotNull TexBridgeAdapter texBridgeAdapter, @NotNull CompatSolveContentMapper solveContentMapper) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(texBridgeAdapter, "texBridgeAdapter");
        Intrinsics.checkNotNullParameter(solveContentMapper, "solveContentMapper");
        return !useCompatRenderer ? new LegacyRenderStrategy(host) : new CompatRenderStrategy(host, texBridgeAdapter, solveContentMapper);
    }
}
