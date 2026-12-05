package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StaticFullscreenAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0000¨\u0006\b"}, d2 = {"StaticFullscreenAd", "Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "context", "Landroid/content/Context;", "adm", "", "listener", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StaticFullscreenAdKt {
    @NotNull
    public static final FullscreenAd<FullscreenAd.Listener> StaticFullscreenAd(@NotNull Context context, @NotNull String adm, @Nullable FullscreenAd.Listener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        return new StaticFullscreenAdImpl(context, adm, listener);
    }
}
