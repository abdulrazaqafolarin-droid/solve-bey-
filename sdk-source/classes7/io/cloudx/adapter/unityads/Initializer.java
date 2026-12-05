package io.cloudx.adapter.unityads;

import android.os.Bundle;
import androidx.annotation.Keep;
import com.unity3d.ads.InitializationConfiguration;
import com.unity3d.ads.InitializationListener;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsError;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.adapter.unityads.Initializer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UnityAdsAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lio/cloudx/adapter/unityads/Initializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "initializing", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "adapter-unityads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Initializer implements CloudXAdapterInitializer {

    @NotNull
    public static final Initializer INSTANCE = new Initializer();

    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    @NotNull
    private static final AtomicBoolean initializing = new AtomicBoolean(false);

    private Initializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(CloudXLogger cloudXLogger, CloudXAdapterInitListener cloudXAdapterInitListener, UnityAdsError unityAdsError) {
        if (unityAdsError == null) {
            CloudXLogger.DefaultImpls.d$default(cloudXLogger, "Unity Ads SDK v" + UnityAds.getVersion() + " initialized successfully", null, 2, null);
            initialized.set(true);
            initializing.set(false);
            cloudXAdapterInitListener.onInitialized();
            return;
        }
        String message = unityAdsError.getMessage();
        CloudXLogger.DefaultImpls.e$default(cloudXLogger, "Unity Ads SDK failed to initialize: " + message, null, 2, null);
        initialized.set(false);
        initializing.set(false);
        cloudXAdapterInitListener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), message, null, 2, null));
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    @NotNull
    public CloudXAdapterThreadRequirement getInitThreadRequirement() {
        return CloudXAdapterInitializer.DefaultImpls.getInitThreadRequirement(this);
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    public void initialize(@NotNull CloudXAdapterInitParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final CloudXAdapterInitListener listener = params.getListener();
        final CloudXLogger logger = params.getLogger();
        Bundle serverExtras = params.getServerExtras();
        boolean testMode = params.getTestMode();
        if (initialized.get()) {
            CloudXLogger.DefaultImpls.d$default(logger, "Unity Ads SDK already initialized", null, 2, null);
            listener.onInitialized();
            return;
        }
        AtomicBoolean atomicBoolean = initializing;
        if (!atomicBoolean.compareAndSet(false, true)) {
            CloudXLogger.DefaultImpls.d$default(logger, "Unity Ads SDK initialization already in progress", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), "Unity Ads SDK initialization already in progress", null, 2, null));
            return;
        }
        String unityAdsGameId = UnityAdsUtilsKt.getUnityAdsGameId(serverExtras);
        if (unityAdsGameId == null || unityAdsGameId.length() == 0) {
            atomicBoolean.set(false);
            CloudXLogger.DefaultImpls.e$default(logger, "Unity Ads game ID is null or empty", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Unity Ads game ID is null or empty", null, 2, null));
        } else {
            CloudXLogger.DefaultImpls.d$default(logger, "Initializing Unity Ads SDK with game id: " + unityAdsGameId, null, 2, null);
            UnityAds.initialize(new InitializationConfiguration.Builder(unityAdsGameId).withTestMode(testMode).withMediationInfo(new MediationInfo("cloudx", params.getSdkVersion(), "3.2.0")).build(), new InitializationListener() { // from class: x1.b
                @Override // com.unity3d.ads.InitializationListener
                public final void onInitializationComplete(UnityAdsError unityAdsError) {
                    Initializer.initialize$lambda$0(logger, listener, unityAdsError);
                }
            });
        }
    }
}
