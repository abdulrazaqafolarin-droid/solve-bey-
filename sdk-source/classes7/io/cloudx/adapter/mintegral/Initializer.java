package io.cloudx.adapter.mintegral;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MintegralAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lio/cloudx/adapter/mintegral/Initializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$adapter_mintegral_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "setChannelCode", "logger", "Lio/cloudx/sdk/CloudXLogger;", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Initializer implements CloudXAdapterInitializer {

    @NotNull
    public static final Initializer INSTANCE = new Initializer();

    @NotNull
    private static final AtomicBoolean initialized = new AtomicBoolean(false);

    private Initializer() {
    }

    private final void setChannelCode(CloudXLogger logger) {
        try {
            int i = Aa.b;
            Method declaredMethod = Aa.class.getDeclaredMethod("b", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, "Y+H6DFttYrPQYcIAicKwJQKQYrN=");
            CloudXLogger.DefaultImpls.d$default(logger, "Channel code set successfully", null, 2, null);
        } catch (Throwable th) {
            CloudXLogger.DefaultImpls.w$default(logger, "Failed to set channel code: " + th.getMessage(), null, 2, null);
        }
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    @NotNull
    public CloudXAdapterThreadRequirement getInitThreadRequirement() {
        return CloudXAdapterInitializer.DefaultImpls.getInitThreadRequirement(this);
    }

    @NotNull
    public final AtomicBoolean getInitialized$adapter_mintegral_release() {
        return initialized;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    public void initialize(@NotNull CloudXAdapterInitParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final CloudXAdapterInitListener listener = params.getListener();
        final CloudXLogger logger = params.getLogger();
        Context context = params.getContext();
        Bundle serverExtras = params.getServerExtras();
        boolean testMode = params.getTestMode();
        if (MintegralAdapterInitializerKt.isMintegralSdkInitialized()) {
            CloudXLogger.DefaultImpls.d$default(logger, "Mintegral SDK already initialized", null, 2, null);
            listener.onInitialized();
            return;
        }
        String mintegralAppId = MintegralUtilsKt.getMintegralAppId(serverExtras);
        String mintegralAppKey = MintegralUtilsKt.getMintegralAppKey(serverExtras);
        if (mintegralAppId == null || mintegralAppId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(logger, "Mintegral appId is null or empty", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral appId is null or empty", null, 2, null));
            return;
        }
        if (mintegralAppKey == null || mintegralAppKey.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(logger, "Mintegral appKey is null or empty", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "Mintegral appKey is null or empty", null, 2, null));
            return;
        }
        MBridgeConstans.DEBUG = testMode;
        setChannelCode(logger);
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        CloudXLogger.DefaultImpls.d$default(logger, "Initializing Mintegral SDK v17.0.91 with appId: " + mintegralAppId + ", testMode: " + testMode, null, 2, null);
        mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(mintegralAppId, mintegralAppKey), context.getApplicationContext(), new SDKInitStatusListener() { // from class: io.cloudx.adapter.mintegral.Initializer.initialize.1
            public void onInitFail(String errorMessage) {
                if (errorMessage == null) {
                    errorMessage = "Unknown initialization error";
                }
                CloudXLogger.DefaultImpls.e$default(logger, "Mintegral SDK failed to initialize: " + errorMessage, null, 2, null);
                listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), errorMessage, null, 2, null));
            }

            public void onInitSuccess() {
                CloudXLogger.DefaultImpls.d$default(logger, "Mintegral SDK v17.0.91 initialized successfully", null, 2, null);
                Initializer.INSTANCE.getInitialized$adapter_mintegral_release().set(true);
                listener.onInitialized();
            }
        });
    }
}
