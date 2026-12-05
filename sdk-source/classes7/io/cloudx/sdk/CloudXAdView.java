package io.cloudx.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.widget.FrameLayout;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXAdView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0014H&J\b\u0010\u0016\u001a\u00020\u0014H&J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019H&J\u001a\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&R\u001a\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lio/cloudx/sdk/CloudXAdView;", "Landroid/widget/FrameLayout;", "Lio/cloudx/sdk/CloudXDestroyable;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lio/cloudx/sdk/CloudXAdViewListener;", "getListener", "()Lio/cloudx/sdk/CloudXAdViewListener;", "setListener", "(Lio/cloudx/sdk/CloudXAdViewListener;)V", "revenueListener", "Lio/cloudx/sdk/CloudXAdRevenueListener;", "getRevenueListener", "()Lio/cloudx/sdk/CloudXAdRevenueListener;", "setRevenueListener", "(Lio/cloudx/sdk/CloudXAdRevenueListener;)V", "load", "", "startAutoRefresh", "stopAutoRefresh", "setPlacement", "placement", "", "setCustomData", "customData", "setExtraParameter", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public abstract class CloudXAdView extends FrameLayout implements CloudXDestroyable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudXAdView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public abstract CloudXAdViewListener getListener();

    @Nullable
    public abstract CloudXAdRevenueListener getRevenueListener();

    public abstract void load();

    public abstract void setCustomData(@Nullable String customData);

    public abstract void setExtraParameter(@NotNull String key, @Nullable Object value);

    public abstract void setListener(@Nullable CloudXAdViewListener cloudXAdViewListener);

    public abstract void setPlacement(@Nullable String placement);

    public abstract void setRevenueListener(@Nullable CloudXAdRevenueListener cloudXAdRevenueListener);

    public abstract void startAutoRefresh();

    public abstract void stopAutoRefresh();
}
