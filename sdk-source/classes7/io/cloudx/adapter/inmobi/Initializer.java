package io.cloudx.adapter.inmobi;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitializer;
import io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiAdapterInitializer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lio/cloudx/adapter/inmobi/Initializer;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitializer;", "<init>", "()V", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "getPartnerName", "()Ljava/lang/String;", MobileAdsBridgeBase.initializeMethodName, "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Initializer implements CloudXAdapterInitializer {

    @NotNull
    public static final Initializer INSTANCE = new Initializer();

    @Nullable
    private static volatile String partnerName;

    private Initializer() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    @NotNull
    public CloudXAdapterThreadRequirement getInitThreadRequirement() {
        return CloudXAdapterInitializer.DefaultImpls.getInitThreadRequirement(this);
    }

    @Nullable
    public final String getPartnerName() {
        return partnerName;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitializer
    public void initialize(@NotNull CloudXAdapterInitParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final CloudXAdapterInitListener listener = params.getListener();
        final CloudXLogger logger = params.getLogger();
        Context context = params.getContext();
        Bundle serverExtras = params.getServerExtras();
        boolean testMode = params.getTestMode();
        partnerName = InMobiUtilsKt.getInMobiPartnerName(serverExtras);
        if (InMobiSdk.isSDKInitialized()) {
            CloudXLogger.DefaultImpls.d$default(logger, "InMobi SDK already initialized", null, 2, null);
            listener.onInitialized();
            return;
        }
        String inMobiAccountId = InMobiUtilsKt.getInMobiAccountId(serverExtras);
        if (inMobiAccountId == null || inMobiAccountId.length() == 0) {
            CloudXLogger.DefaultImpls.e$default(logger, "InMobi account ID is null or empty", null, 2, null);
            listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INVALID_SERVER_EXTRAS(), "InMobi account ID is null or empty", null, 2, null));
            return;
        }
        Object inMobiPlacementIds = InMobiUtilsKt.getInMobiPlacementIds(serverExtras);
        CloudXLogger.DefaultImpls.d$default(logger, "Initializing InMobi SDK with account id: " + inMobiAccountId, null, 2, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Partner name (tp): ");
        String str = partnerName;
        if (str == null) {
            str = "nil";
        }
        sb.append(str);
        CloudXLogger.DefaultImpls.d$default(logger, sb.toString(), null, 2, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Placement IDs: ");
        if (inMobiPlacementIds == null) {
            inMobiPlacementIds = "nil";
        }
        sb2.append(inMobiPlacementIds);
        CloudXLogger.DefaultImpls.d$default(logger, sb2.toString(), null, 2, null);
        InMobiSdk.setLogLevel(testMode ? InMobiSdk.LogLevel.DEBUG : InMobiSdk.LogLevel.ERROR);
        InMobiSdk.init(context.getApplicationContext(), inMobiAccountId, (JSONObject) null, new SdkInitializationListener() { // from class: io.cloudx.adapter.inmobi.Initializer$initialize$initListener$1
            public void onInitializationComplete(Error error) {
                if (error != null) {
                    CloudXLogger.DefaultImpls.e$default(logger, "InMobi SDK failed to initialize: " + error.getMessage(), null, 2, null);
                    listener.onInitializationFailed(CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getADAPTER_INITIALIZATION_ERROR(), error.getMessage(), null, 2, null));
                    return;
                }
                CloudXLogger.DefaultImpls.d$default(logger, "InMobi SDK v" + InMobiSdk.getVersion() + " initialized successfully", null, 2, null);
                listener.onInitialized();
            }
        });
    }
}
