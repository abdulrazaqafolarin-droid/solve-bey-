package io.cloudx.sdk.internal.privacy;

import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EuTcfDecoder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/privacy/EuTcfDecoder;", "", "", "vendorId", "<init>", "(I)V", "", "tcString", "Lio/cloudx/sdk/internal/privacy/GppConsent;", "decode", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "bits", "", "a", "(Ljava/lang/String;)Z", "b", "c", "I", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EuTcfDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int vendorId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger = CXLogger.INSTANCE.forComponent("EuTcfDecoder");

    public EuTcfDecoder(int i) {
        this.vendorId = i;
    }

    public final boolean a(String bits) {
        try {
            if (bits.length() < 230) {
                CloudXLogger.DefaultImpls.e$default(this.logger, "TCF string too short (" + bits.length() + " bits), missing vendor consent section", null, 2, null);
                return false;
            }
            BitStringUtils bitStringUtils = BitStringUtils.INSTANCE;
            int i = bitStringUtils.readInt(bits, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 16);
            if (i >= this.vendorId) {
                return bitStringUtils.readBit(bits, 229) ? c(bits) : b(bits);
            }
            CloudXLogger.DefaultImpls.d$default(this.logger, "Vendor " + this.vendorId + " is beyond MaxVendorId (" + i + "), no consent", null, 2, null);
            return false;
        } catch (Exception e) {
            this.logger.e("Failed to parse vendor consent", e);
            return false;
        }
    }

    public final boolean b(String bits) {
        int i = this.vendorId + 229;
        if (i < bits.length()) {
            return BitStringUtils.INSTANCE.readBit(bits, i);
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, "BitField too short for vendor " + this.vendorId, null, 2, null);
        return false;
    }

    public final boolean c(String bits) {
        int i = 242;
        if (242 > bits.length()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Range encoding too short, missing NumEntries", null, 2, null);
            return false;
        }
        int i2 = BitStringUtils.INSTANCE.readInt(bits, 230, 12);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + 1;
            if (i4 > bits.length()) {
                CloudXLogger.DefaultImpls.e$default(this.logger, "Range encoding too short at entry " + i3, null, 2, null);
                return false;
            }
            BitStringUtils bitStringUtils = BitStringUtils.INSTANCE;
            if (!bitStringUtils.readBit(bits, i)) {
                i += 17;
                if (i > bits.length()) {
                    CloudXLogger.DefaultImpls.e$default(this.logger, "Range encoding too short for single vendor ID", null, 2, null);
                    return false;
                }
                if (bitStringUtils.readInt(bits, i4, 16) == this.vendorId) {
                    return true;
                }
            } else {
                if (i + 33 > bits.length()) {
                    CloudXLogger.DefaultImpls.e$default(this.logger, "Range encoding too short for vendor range", null, 2, null);
                    return false;
                }
                int i5 = bitStringUtils.readInt(bits, i4, 16);
                int i6 = bitStringUtils.readInt(bits, i + 17, 16);
                i += 33;
                int i7 = this.vendorId;
                if (i5 <= i7 && i7 <= i6) {
                    return true;
                }
            }
        }
        return false;
    }

    @Nullable
    public final GppConsent decode(@NotNull String tcString) {
        Intrinsics.checkNotNullParameter(tcString, "tcString");
        try {
            BitStringUtils bitStringUtils = BitStringUtils.INSTANCE;
            String strBase64UrlToBits = bitStringUtils.base64UrlToBits(tcString);
            CloudXLogger.DefaultImpls.d$default(this.logger, "Decoded TCF bit string length: " + strBase64UrlToBits.length() + " bits", null, 2, null);
            return new GppConsent(null, null, Boolean.valueOf(bitStringUtils.readBit(strBase64UrlToBits, 152)), Boolean.valueOf(bitStringUtils.readBit(strBase64UrlToBits, 153)), Boolean.valueOf(a(strBase64UrlToBits)), 3, null);
        } catch (Exception e) {
            this.logger.e("TC string decode failed", e);
            return null;
        }
    }
}
