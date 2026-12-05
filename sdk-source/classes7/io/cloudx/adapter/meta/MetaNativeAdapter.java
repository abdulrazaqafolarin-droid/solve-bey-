package io.cloudx.adapter.meta;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterErrorListener;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapter;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterListener;
import io.cloudx.sdk.internal.ads.nativead.CXNativeAdLoader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaNativeAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0002\u001c \b\u0007\u0018\u0000 42\u00020\u0001:\u00014BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lio/cloudx/adapter/meta/MetaNativeAdapter;", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapter;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "", "", "localExtras", "adm", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/util/Map;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "params", "", "load", "(Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;)V", "destroy", "()V", "Lcom/facebook/ads/NativeAd$NativeOptions;", "a", "()Lcom/facebook/ads/NativeAd$NativeOptions;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "io/cloudx/adapter/meta/MetaNativeAdapter$createMediaViewListener$1", "c", "(Ljava/lang/String;)Lio/cloudx/adapter/meta/MetaNativeAdapter$createMediaViewListener$1;", "metaPlacementId", "io/cloudx/adapter/meta/MetaNativeAdapter$createAdListener$1", "b", "(Ljava/lang/String;)Lio/cloudx/adapter/meta/MetaNativeAdapter$createAdListener$1;", "Landroid/content/Context;", "Landroid/os/Bundle;", "Ljava/util/Map;", "d", "Ljava/lang/String;", "e", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;", "f", "Lio/cloudx/sdk/CloudXLogger;", "Lcom/facebook/ads/NativeAd;", "g", "Lcom/facebook/ads/NativeAd;", "nativeAd", "", "h", "Z", "closedFired", "Companion", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@VisibleForTesting
public final class MetaNativeAdapter implements CloudXNativeAdAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> localExtras;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final String adm;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public CloudXNativeAdAdapterListener listener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public NativeAd nativeAd;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean closedFired;

    /* JADX INFO: compiled from: MetaNativeAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0006*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/cloudx/adapter/meta/MetaNativeAdapter$Companion;", "", "<init>", "()V", "Lkotlin/Result;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "a", "()Ljava/lang/Object;", "", "KEY_VIDEO_FULLSCREEN_DISABLED", "Ljava/lang/String;", "KEY_START_VIDEO_UNMUTED", "KEY_VIDEO_MEDIA_CONTROLS_HIDDEN", "", "PRELOADED_ICON_SIZE_DP", "I", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object a() {
            try {
                return Result.m282constructorimpl(NativeAd.NativeOptions.class);
            } catch (Throwable th) {
                Result.Companion companion = Result.INSTANCE;
                return Result.m282constructorimpl(ResultKt.createFailure(th));
            }
        }

        public Companion() {
        }
    }

    public MetaNativeAdapter(@NotNull Context context, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @Nullable String str, @Nullable CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.localExtras = localExtras;
        this.adm = str;
        this.listener = cloudXNativeAdAdapterListener;
        this.logger = logger;
    }

    public final NativeAd.NativeOptions a() {
        NativeAd.NativeOptions nativeOptions = new NativeAd.NativeOptions();
        Object obj = this.localExtras.get(CXNativeAdLoader.KEY_VIDEO_FULLSCREEN_DISABLED);
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null && bool.booleanValue()) {
            nativeOptions.setDisableFullScreen(Boolean.TRUE);
            CloudXLogger.DefaultImpls.d$default(this.logger, "NativeOptions: disableFullScreen = true", null, 2, null);
        }
        Object obj2 = this.localExtras.get(CXNativeAdLoader.KEY_START_VIDEO_UNMUTED);
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool2 != null && bool2.booleanValue()) {
            nativeOptions.setUnMuteVolume(Boolean.TRUE);
            CloudXLogger.DefaultImpls.d$default(this.logger, "NativeOptions: unMuteVolume = true", null, 2, null);
        }
        Object obj3 = this.localExtras.get(CXNativeAdLoader.KEY_VIDEO_MEDIA_CONTROLS_HIDDEN);
        Boolean bool3 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        if (bool3 != null && bool3.booleanValue()) {
            nativeOptions.setHideMediaControls(Boolean.TRUE);
            CloudXLogger.DefaultImpls.d$default(this.logger, "NativeOptions: hideMediaControls = true", null, 2, null);
        }
        return nativeOptions;
    }

    public final MetaNativeAdapter$createAdListener$1 b(String metaPlacementId) {
        return new MetaNativeAdapter$createAdListener$1(this, metaPlacementId);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.adapter.meta.MetaNativeAdapter$createMediaViewListener$1] */
    public final MetaNativeAdapter$createMediaViewListener$1 c(final String placementId) {
        return new MediaViewListener() { // from class: io.cloudx.adapter.meta.MetaNativeAdapter$createMediaViewListener$1
            public void onComplete(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView video complete for " + placementId, null, 2, null);
            }

            public void onEnterFullscreen(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView enter fullscreen for " + placementId, null, 2, null);
            }

            public void onExitFullscreen(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView exit fullscreen for " + placementId, null, 2, null);
            }

            public void onFullscreenBackground(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView fullscreen background for " + placementId, null, 2, null);
            }

            public void onFullscreenForeground(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView fullscreen foreground for " + placementId, null, 2, null);
            }

            public void onPause(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView video pause for " + placementId, null, 2, null);
            }

            public void onPlay(MediaView mediaView) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView video play for " + placementId, null, 2, null);
            }

            public void onVolumeChange(MediaView mediaView, float volume) {
                CloudXLogger.DefaultImpls.d$default(this.a.logger, "MediaView volume change for " + placementId + ": " + volume, null, 2, null);
            }
        };
    }

    @Override // io.cloudx.sdk.CloudXDestroyable
    public void destroy() {
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        CloudXLogger.DefaultImpls.d$default(this.logger, "Destroying native ad for Meta placement: " + metaPlacementId, null, 2, null);
        NativeAd nativeAd = this.nativeAd;
        if (nativeAd != null) {
            nativeAd.unregisterView();
        }
        NativeAd nativeAd2 = this.nativeAd;
        if (nativeAd2 != null) {
            nativeAd2.destroy();
        }
        this.nativeAd = null;
        this.listener = null;
    }

    @Override // io.cloudx.sdk.adapter.CloudXNativeAdAdapter
    public void load(@NotNull CloudXAdapterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Result.m287isFailureimpl(INSTANCE.a())) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Using a version of Meta SDK that does not support native ads", null, 2, null);
            CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener = this.listener;
            if (cloudXNativeAdAdapterListener != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXNativeAdAdapterListener, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_CONFIGURATION(), "Using a version of Meta SDK that does not support native ads", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        String metaPlacementId = MetaUtilsKt.getMetaPlacementId(this.serverExtras);
        if (metaPlacementId == null || metaPlacementId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Meta placement ID is null or empty", null, 2, null);
            CloudXNativeAdAdapterListener cloudXNativeAdAdapterListener2 = this.listener;
            if (cloudXNativeAdAdapterListener2 != null) {
                CloudXAdapterErrorListener.DefaultImpls.onAdError$default(cloudXNativeAdAdapterListener2, CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Meta placement ID is null or empty", null, 2, null), null, 2, null);
                return;
            }
            return;
        }
        CloudXLogger.DefaultImpls.d$default(this.logger, "Loading native ad for Meta placement: " + metaPlacementId, null, 2, null);
        NativeAd nativeAd = new NativeAd(this.context, metaPlacementId, a());
        this.nativeAd = nativeAd;
        int i = (int) (((float) 40) * this.context.getResources().getDisplayMetrics().density);
        NativeAdBase.NativeAdLoadConfigBuilder nativeAdLoadConfigBuilderWithPreloadedIconView = nativeAd.buildLoadAdConfig().withAdListener(b(metaPlacementId)).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.ALL).withPreloadedIconView(i, i);
        String str = this.adm;
        if (str != null && !StringsKt.isBlank(str)) {
            nativeAdLoadConfigBuilderWithPreloadedIconView.withBid(this.adm);
        }
        nativeAd.loadAd(nativeAdLoadConfigBuilderWithPreloadedIconView.build());
    }
}
