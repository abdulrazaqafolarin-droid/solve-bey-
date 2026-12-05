package io.cloudx.adapter.inmobi;

import androidx.annotation.Keep;
import com.inmobi.compliance.InMobiPrivacyCompliance;
import com.inmobi.sdk.InMobiSdk;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyHandler;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyParams;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: InMobiPrivacyHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lio/cloudx/adapter/inmobi/PrivacyHandler;", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyHandler;", "<init>", "()V", "updatePrivacySettings", "", "params", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyParams;", "adapter-inmobi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInMobiPrivacyHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InMobiPrivacyHandler.kt\nio/cloudx/adapter/inmobi/PrivacyHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class PrivacyHandler implements CloudXAdapterPrivacyHandler {

    @NotNull
    public static final PrivacyHandler INSTANCE = new PrivacyHandler();

    private PrivacyHandler() {
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacyHandler
    public void updatePrivacySettings(@NotNull CloudXAdapterPrivacyParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CloudXLogger logger = params.getLogger();
        CloudXAdapterPrivacySettings settings = params.getSettings();
        CloudXLogger.DefaultImpls.d$default(logger, "updatePrivacySettings(manualHasUserConsent=" + settings.getManualHasUserConsent() + ", manualIsDoNotSell=" + settings.getManualIsDoNotSell() + ')', null, 2, null);
        Boolean manualHasUserConsent = settings.getManualHasUserConsent();
        if (manualHasUserConsent != null) {
            InMobiSdk.setPartnerGDPRConsent(new JSONObject().put("gdpr_consent_available", manualHasUserConsent.booleanValue()));
        }
        Boolean manualIsDoNotSell = settings.getManualIsDoNotSell();
        if (manualIsDoNotSell != null) {
            InMobiPrivacyCompliance.setDoNotSell(manualIsDoNotSell.booleanValue());
        }
    }
}
