package io.cloudx.adapter.mintegral;

import android.content.Context;
import androidx.annotation.Keep;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyHandler;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyParams;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MintegralPrivacyHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/mintegral/PrivacyHandler;", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyHandler;", "<init>", "()V", "updatePrivacySettings", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyParams;", "adapter-mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivacyHandler implements CloudXAdapterPrivacyHandler {

    @NotNull
    public static final PrivacyHandler INSTANCE = new PrivacyHandler();

    private PrivacyHandler() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacyHandler
    public void updatePrivacySettings(@NotNull CloudXAdapterPrivacyParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CloudXLogger logger = params.getLogger();
        Context context = params.getContext();
        CloudXAdapterPrivacySettings settings = params.getSettings();
        CloudXLogger.DefaultImpls.d$default(logger, "updatePrivacySettings(manualHasUserConsent=" + settings.getManualHasUserConsent() + ", manualIsDoNotSell=" + settings.getManualIsDoNotSell() + ')', null, 2, null);
        try {
            MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
            Boolean manualHasUserConsent = settings.getManualHasUserConsent();
            if (manualHasUserConsent != null) {
                mBridgeSDK.setConsentStatus(context, manualHasUserConsent.booleanValue() ? 1 : 0);
            } else {
                mBridgeSDK.setConsentStatus(context);
            }
            Boolean manualIsDoNotSell = settings.getManualIsDoNotSell();
            if (manualIsDoNotSell != null) {
                mBridgeSDK.setDoNotTrackStatus(context, manualIsDoNotSell.booleanValue());
            }
        } catch (Exception e) {
            logger.e("Failed to update Mintegral privacy settings", e);
        }
    }
}
