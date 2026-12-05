package io.cloudx.sdk.internal.privacy;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UsPrivacyDecoder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/privacy/UsPrivacyDecoder;", "", "<init>", "()V", "", "payload", "Lio/cloudx/sdk/internal/privacy/GppConsent;", "decodeUsCa", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "decodeUsNational", "bits", "", "offset", "length", "a", "(Ljava/lang/String;II)Ljava/lang/Integer;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsPrivacyDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger = CXLogger.INSTANCE.forComponent("UsPrivacyDecoder");

    public final Integer a(String bits, int offset, int length) {
        int i = length + offset;
        if (i > bits.length()) {
            return null;
        }
        String strSubstring = bits.substring(offset, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.toIntOrNull(strSubstring, 2);
    }

    @Nullable
    public final GppConsent decodeUsCa(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            String strBase64UrlToBits = BitStringUtils.INSTANCE.base64UrlToBits(payload);
            return new GppConsent(a(strBase64UrlToBits, 12, 2), a(strBase64UrlToBits, 14, 2), null, null, null, 28, null);
        } catch (Exception e) {
            this.logger.e("US-CA decode failed", e);
            return null;
        }
    }

    @Nullable
    public final GppConsent decodeUsNational(@NotNull String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            String strBase64UrlToBits = BitStringUtils.INSTANCE.base64UrlToBits(payload);
            Integer numA = a(strBase64UrlToBits, 18, 2);
            Integer numA2 = a(strBase64UrlToBits, 20, 2);
            return new GppConsent(Integer.valueOf(numA != null ? numA.intValue() : 0), numA2 == null ? a(strBase64UrlToBits, 22, 2) : numA2, null, null, null, 28, null);
        } catch (Exception e) {
            this.logger.e("US-National decode failed", e);
            return null;
        }
    }
}
