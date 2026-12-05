package com.azure.core.util;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Base64Url {
    public final byte[] a;

    public Base64Url(String str) {
        if (str == null) {
            this.a = null;
        } else {
            this.a = a(str).getBytes(StandardCharsets.UTF_8);
        }
    }

    public static String a(String str) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '\"' && cCharAt != '\'') {
            return str;
        }
        int length = str.length() - 1;
        return str.charAt(length) == cCharAt ? str.substring(1, length) : str;
    }

    public static byte[] b(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return bArr;
        }
        byte b = bArr[0];
        return ((b == 34 || b == 39) && bArr[bArr.length - 1] == b) ? Arrays.copyOfRange(bArr, 1, bArr.length - 1) : bArr;
    }

    public static Base64Url encode(byte[] bArr) {
        return bArr == null ? new Base64Url((String) null) : new Base64Url(Base64Util.encodeURLWithoutPadding(bArr));
    }

    public byte[] decodedBytes() {
        byte[] bArr = this.a;
        if (bArr == null) {
            return null;
        }
        return Base64Util.decodeURL(bArr);
    }

    public byte[] encodedBytes() {
        return CoreUtils.clone(this.a);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Base64Url) {
            return Arrays.equals(this.a, ((Base64Url) obj).encodedBytes());
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String toString() {
        byte[] bArr = this.a;
        return bArr == null ? "" : new String(bArr, StandardCharsets.UTF_8);
    }

    public Base64Url(byte[] bArr) {
        this.a = b(bArr);
    }
}
