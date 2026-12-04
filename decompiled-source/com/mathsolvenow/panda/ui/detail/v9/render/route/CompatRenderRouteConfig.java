package com.mathsolvenow.panda.ui.detail.v9.render.route;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CompatRenderRouteConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/render/route/CompatRenderRouteConfig;", "", "<init>", "()V", "", "renderProtocol", "", "shouldUseLegacyRenderer", "(Ljava/lang/String;)Z", "shouldUseCompatRenderer", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CompatRenderRouteConfig {

    @NotNull
    public static final CompatRenderRouteConfig INSTANCE = new CompatRenderRouteConfig();

    public final boolean shouldUseCompatRenderer(@NotNull String renderProtocol) {
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return !shouldUseLegacyRenderer(renderProtocol);
    }

    public final boolean shouldUseLegacyRenderer(@NotNull String renderProtocol) {
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return FirebaseRemoteConfig.getInstance().getBoolean("solve_v9_force_legacy_renderer") && Intrinsics.areEqual(renderProtocol, RenderProtocol.LEGACY_V4);
    }
}
