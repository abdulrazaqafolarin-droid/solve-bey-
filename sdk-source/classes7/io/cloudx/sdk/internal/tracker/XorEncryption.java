package io.cloudx.sdk.internal.tracker;

import android.util.Base64;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.nio.ByteBuffer;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: XorEncryption.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\f\u0010\u0012\u001a\u00020\u0011*\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/tracker/XorEncryption;", "", "<init>", "()V", "STATIC_SECRET", "", "generateXorSecret", "", "accountId", "generateCampaignIdBase64", "encrypt", "payload", "secret", "xorWithSecretIntChunks", "input", "intToByteArray", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "xorHashCode", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XorEncryption {

    @NotNull
    public static final XorEncryption INSTANCE = new XorEncryption();

    @NotNull
    private static final String STATIC_SECRET = "cloudx";

    private XorEncryption() {
    }

    private final byte[] intToByteArray(int value) {
        byte[] bArr = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr[i] = (byte) ((value >> ((3 - i) * 8)) & KotlinVersion.MAX_COMPONENT_VALUE);
        }
        return bArr;
    }

    private final int xorHashCode(String str) {
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        int length = ((bytes.length + 3) / 4) * 4;
        byte[] bArr = new byte[length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        int i = ByteBuffer.wrap(bArr, 0, 4).getInt();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(4, length), 4);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                i ^= ByteBuffer.wrap(bArr, first, 4).getInt();
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return i;
    }

    private final byte[] xorWithSecretIntChunks(byte[] input, byte[] secret) {
        int i = ByteBuffer.wrap(secret).getInt();
        int length = ((input.length + 3) / 4) * 4;
        byte[] bArr = new byte[length];
        System.arraycopy(input, 0, bArr, 0, input.length);
        byte[] bArr2 = new byte[length];
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, length - 1, 4);
        if (progressionLastElement >= 0) {
            int i2 = 0;
            while (true) {
                System.arraycopy(ByteBuffer.allocate(4).putInt(ByteBuffer.wrap(bArr, i2, 4).getInt() ^ i).array(), 0, bArr2, i2, 4);
                if (i2 == progressionLastElement) {
                    break;
                }
                i2 += 4;
            }
        }
        return ArraysKt.sliceArray(bArr2, RangesKt.until(0, input.length));
    }

    @NotNull
    public final String encrypt(@NotNull String payload, @NotNull byte[] secret) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(secret, "secret");
        byte[] bytes = payload.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(xorWithSecretIntChunks(bytes, secret), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @NotNull
    public final String generateCampaignIdBase64(@NotNull String accountId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        String strEncodeToString = Base64.encodeToString(intToByteArray(xorHashCode(StringsKt.reversed(accountId).toString()) ^ xorHashCode(STATIC_SECRET)), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    @NotNull
    public final byte[] generateXorSecret(@NotNull String accountId) {
        Intrinsics.checkNotNullParameter(accountId, "accountId");
        return intToByteArray(xorHashCode(StringsKt.reversed(accountId).toString()));
    }
}
