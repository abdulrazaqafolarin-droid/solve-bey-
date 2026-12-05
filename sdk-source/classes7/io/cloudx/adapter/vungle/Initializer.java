package io.cloudx.adapter.vungle;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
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

/* JADX INFO: compiled from: VungleAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/adapter/vungle/Initializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "adapter-vungle_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Initializer implements CloudXAdapterInitializer {

    @NotNull
    public static final Initializer INSTANCE = new Initializer();

    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    private Initializer() {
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
        Context context = params.getContext();
        Bundle serverExtras = params.getServerExtras();
        if (initialized.get()) {
            CloudXLogger.DefaultImpls.d$default(logger, "Vungle SDK already initialized", null, 2, null);
            listener.onInitialized();
            return;
        }
        String vungleAppId = VungleUtilsKt.getVungleAppId(serverExtras);
        if (vungleAppId == null || vungleAppId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(logger, "Vungle app ID is null or empty", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Vungle app ID is null or empty", null, 2, null));
            return;
        }
        CloudXLogger.DefaultImpls.d$default(logger, "Initializing Vungle SDK with app id: " + vungleAppId, null, 2, null);
        InitializationListener initializationListener = new InitializationListener() { // from class: io.cloudx.adapter.vungle.Initializer$initialize$initListener$1
            @Override // com.vungle.ads.InitializationListener
            public void onError(VungleError vungleError) {
                Intrinsics.checkNotNullParameter(vungleError, "vungleError");
                Initializer.initialized.set(false);
                CloudXLogger.DefaultImpls.e$default(logger, "Vungle SDK failed to initialize: " + vungleError.getErrorMessage(), null, 2, null);
                listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), vungleError.getErrorMessage(), null, 2, null));
            }

            @Override // com.vungle.ads.InitializationListener
            public void onSuccess() {
                CloudXLogger.DefaultImpls.d$default(logger, "Vungle SDK v" + VungleAds.INSTANCE.getSdkVersion() + " initialized successfully", null, 2, null);
                Initializer.initialized.set(true);
                listener.onInitialized();
            }
        };
        VungleAds.Companion companion = VungleAds.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        companion.init(applicationContext, vungleAppId, initializationListener);
    }
}
