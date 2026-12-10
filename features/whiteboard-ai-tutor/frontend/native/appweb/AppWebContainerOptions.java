package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.web.network.NativeNetworkConfig;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppWebContainerOptions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebContainerOptions;", "", "<init>", "()V", "NATIVE_NETWORK_ENABLED", "", "network", "Lcom/mathsolvenow/web/network/NativeNetworkConfig;", TtmlNode.ATTR_TTS_ORIGIN, "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebContainerOptions {

    @NotNull
    public static final AppWebContainerOptions INSTANCE = new AppWebContainerOptions();
    public static final boolean NATIVE_NETWORK_ENABLED = false;

    @NotNull
    public final NativeNetworkConfig network(@NotNull String origin) {
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        return new NativeNetworkConfig(false, SetsKt.setOf(origin), SetsKt.setOf(new String[]{"/assets/", "/static/"}));
    }
}
