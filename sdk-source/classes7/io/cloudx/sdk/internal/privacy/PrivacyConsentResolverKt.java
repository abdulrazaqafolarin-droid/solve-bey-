package io.cloudx.sdk.internal.privacy;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrivacyConsentResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"resolveIabGdprConsent", "", "tcfProvider", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "gppProvider", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "(Lio/cloudx/sdk/internal/privacy/TCFProvider;Lio/cloudx/sdk/internal/privacy/GPPProvider;)Ljava/lang/Boolean;", "resolveIabUsPrivacyDoNotSell", "usPrivacyProvider", "Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;", "(Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;)Ljava/lang/Boolean;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PrivacyConsentResolverKt {
    @Nullable
    public static final Boolean resolveIabGdprConsent(@NotNull TCFProvider tcfProvider, @NotNull GPPProvider gppProvider) {
        String strTcString;
        GppConsent gppConsentDecodeTcString;
        GppConsent gppConsentDecodeGpp;
        Intrinsics.checkNotNullParameter(tcfProvider, "tcfProvider");
        Intrinsics.checkNotNullParameter(gppProvider, "gppProvider");
        List<Integer> listGppSid = gppProvider.gppSid();
        if (listGppSid != null && listGppSid.contains(2) && (gppConsentDecodeGpp = gppProvider.decodeGpp(GppTarget.EU_TCF)) != null) {
            return Boolean.valueOf(!gppConsentDecodeGpp.requiresPiiRemoval());
        }
        if (!Intrinsics.areEqual(tcfProvider.gdprApplies(), Boolean.TRUE) || (strTcString = tcfProvider.tcString()) == null || StringsKt.isBlank(strTcString) || (gppConsentDecodeTcString = gppProvider.decodeTcString(strTcString)) == null) {
            return null;
        }
        return Boolean.valueOf(!gppConsentDecodeTcString.requiresPiiRemoval());
    }

    @Nullable
    public static final Boolean resolveIabUsPrivacyDoNotSell(@NotNull USPrivacyProvider usPrivacyProvider) {
        Intrinsics.checkNotNullParameter(usPrivacyProvider, "usPrivacyProvider");
        String strUsPrivacyString = usPrivacyProvider.usPrivacyString();
        if (strUsPrivacyString == null || StringsKt.isBlank(strUsPrivacyString) || strUsPrivacyString.length() < 3) {
            return null;
        }
        char cCharAt = strUsPrivacyString.charAt(2);
        if (cCharAt == 'Y' || cCharAt == 'y') {
            return Boolean.TRUE;
        }
        if (cCharAt == 'N' || cCharAt == 'n') {
            return Boolean.FALSE;
        }
        return null;
    }
}
