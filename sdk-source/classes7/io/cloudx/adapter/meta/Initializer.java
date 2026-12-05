package io.cloudx.adapter.meta;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.facebook.ads.AudienceNetworkAds;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.adapter.meta.Initializer;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MetaAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/meta/Initializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "adapter-meta_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Initializer implements CloudXAdapterInitializer {

    @NotNull
    public static final Initializer INSTANCE = new Initializer();

    private Initializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$0(CloudXLogger cloudXLogger, CloudXAdapterInitListener cloudXAdapterInitListener, AudienceNetworkAds.InitResult initResult) {
        if (!initResult.isSuccess()) {
            CloudXLogger.DefaultImpls.e$default(cloudXLogger, "Meta SDK failed to finish initialization: " + initResult.getMessage(), null, 2, null);
            cloudXAdapterInitListener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), initResult.getMessage(), null, 2, null));
            return;
        }
        CloudXLogger.DefaultImpls.d$default(cloudXLogger, "Meta SDK successfully finished initialization: " + initResult.getMessage(), null, 2, null);
        MetaAdapterInitializerKt.a = true;
        cloudXAdapterInitListener.onInitialized();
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
        boolean testMode = params.getTestMode();
        if (MetaAdapterInitializerKt.a) {
            CloudXLogger.DefaultImpls.d$default(logger, "Meta SDK already initialized", null, 2, null);
            listener.onInitialized();
            return;
        }
        CloudXLogger.DefaultImpls.d$default(logger, "Setting Meta Audience Network test mode: " + testMode, null, 2, null);
        MetaAdapterInitializerKt.a(testMode);
        AudienceNetworkAds.InitListener initListener = new AudienceNetworkAds.InitListener() { // from class: w1.a
            public final void onInitialized(AudienceNetworkAds.InitResult initResult) {
                Initializer.initialize$lambda$0(logger, listener, initResult);
            }
        };
        List<String> metaPlacementIds = MetaUtilsKt.getMetaPlacementIds(serverExtras);
        if (metaPlacementIds.isEmpty()) {
            CloudXLogger.DefaultImpls.w$default(logger, "No Meta placement IDs found for Meta adapter initialization", null, 2, null);
        }
        CloudXLogger.DefaultImpls.d$default(logger, "Initializing Meta Audience Network SDK with placement IDs: " + metaPlacementIds, null, 2, null);
        AudienceNetworkAds.buildInitSettings(context).withMediationService(MetaAdapterInitializerKt.b()).withPlacementIds(metaPlacementIds).withInitListener(initListener).initialize();
    }
}
