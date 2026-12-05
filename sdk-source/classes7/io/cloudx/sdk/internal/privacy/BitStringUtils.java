package io.cloudx.sdk.internal.privacy;

import android.util.Base64;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BitStringUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/privacy/BitStringUtils;", "", "<init>", "()V", "base64UrlToBits", "", "encoded", "readBit", "", "bits", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "readInt", "offset", "length", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BitStringUtils {

    @NotNull
    public static final BitStringUtils INSTANCE = new BitStringUtils();

    public static final CharSequence b(byte b) {
        String string = Integer.toString(b & UByte.MAX_VALUE, CharsKt.checkRadix(2));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.padStart(string, 8, '0');
    }

    @NotNull
    public final String base64UrlToBits(@NotNull String encoded) {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        byte[] bArrDecode = Base64.decode(encoded + StringsKt.repeat("=", (4 - (encoded.length() % 4)) % 4), 10);
        Intrinsics.checkNotNull(bArrDecode);
        return ArraysKt.joinToString$default(bArrDecode, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: io.cloudx.sdk.internal.privacy.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BitStringUtils.b(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final boolean readBit(@NotNull String bits, int index) {
        Intrinsics.checkNotNullParameter(bits, "bits");
        return index < bits.length() && bits.charAt(index) == '1';
    }

    public final int readInt(@NotNull String bits, int offset, int length) {
        Intrinsics.checkNotNullParameter(bits, "bits");
        int i = length + offset;
        if (i > bits.length()) {
            return 0;
        }
        String strSubstring = bits.substring(offset, i);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Integer intOrNull = StringsKt.toIntOrNull(strSubstring, 2);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }
}
