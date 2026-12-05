package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.Base64Variants;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import java.io.IOException;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UUIDDeserializer extends FromStringDeserializer<UUID> {
    public static final int[] a;
    private static final long serialVersionUID = 1;

    static {
        int[] iArr = new int[127];
        a = iArr;
        Arrays.fill(iArr, -1);
        for (int i = 0; i < 10; i++) {
            a[i + 48] = i;
        }
        for (int i2 = 0; i2 < 6; i2++) {
            int[] iArr2 = a;
            int i3 = i2 + 10;
            iArr2[i2 + 97] = i3;
            iArr2[i2 + 65] = i3;
        }
    }

    public UUIDDeserializer() {
        super(UUID.class);
    }

    public static int e(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long f(byte[] bArr, int i) {
        return ((((long) e(bArr, i + 4)) << 32) >>> 32) | (((long) e(bArr, i)) << 32);
    }

    public int a(String str, int i, DeserializationContext deserializationContext, char c) throws JsonMappingException {
        throw deserializationContext.weirdStringException(str, handledType(), String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", Character.valueOf(c), Integer.toHexString(c)));
    }

    public final UUID c(String str, DeserializationContext deserializationContext) throws IOException {
        return (UUID) deserializationContext.handleWeirdStringValue(handledType(), str, "UUID has to be represented by standard 36-char representation", new Object[0]);
    }

    public final UUID d(byte[] bArr, DeserializationContext deserializationContext) throws JsonMappingException {
        if (bArr.length == 16) {
            return new UUID(f(bArr, 0), f(bArr, 8));
        }
        throw InvalidFormatException.from(deserializationContext.getParser(), "Can only construct UUIDs from byte[16]; got " + bArr.length + " bytes", bArr, handledType());
    }

    public int g(String str, int i, DeserializationContext deserializationContext) throws JsonMappingException {
        char cCharAt = str.charAt(i);
        int i2 = i + 1;
        char cCharAt2 = str.charAt(i2);
        if (cCharAt <= 127 && cCharAt2 <= 127) {
            int[] iArr = a;
            int i3 = iArr[cCharAt2] | (iArr[cCharAt] << 4);
            if (i3 >= 0) {
                return i3;
            }
        }
        return (cCharAt > 127 || a[cCharAt] < 0) ? a(str, i, deserializationContext, cCharAt) : a(str, i2, deserializationContext, cCharAt2);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object getEmptyValue(DeserializationContext deserializationContext) {
        return new UUID(0L, 0L);
    }

    public int h(String str, int i, DeserializationContext deserializationContext) throws JsonMappingException {
        return (g(str, i, deserializationContext) << 24) + (g(str, i + 2, deserializationContext) << 16) + (g(str, i + 4, deserializationContext) << 8) + g(str, i + 6, deserializationContext);
    }

    public int i(String str, int i, DeserializationContext deserializationContext) throws JsonMappingException {
        return (g(str, i, deserializationContext) << 8) + g(str, i + 2, deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public UUID _deserialize(String str, DeserializationContext deserializationContext) throws IOException {
        if (str.length() != 36) {
            return str.length() == 24 ? d(Base64Variants.getDefaultVariant().decode(str), deserializationContext) : c(str, deserializationContext);
        }
        if (str.charAt(8) != '-' || str.charAt(13) != '-' || str.charAt(18) != '-' || str.charAt(23) != '-') {
            c(str, deserializationContext);
        }
        return new UUID((((long) h(str, 0, deserializationContext)) << 32) + ((((long) i(str, 9, deserializationContext)) << 16) | ((long) i(str, 14, deserializationContext))), ((((long) h(str, 28, deserializationContext)) << 32) >>> 32) | (((long) (i(str, 24, deserializationContext) | (i(str, 19, deserializationContext) << 16))) << 32));
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public UUID _deserializeEmbedded(Object obj, DeserializationContext deserializationContext) throws IOException {
        return obj instanceof byte[] ? d((byte[]) obj, deserializationContext) : (UUID) super._deserializeEmbedded(obj, deserializationContext);
    }
}
