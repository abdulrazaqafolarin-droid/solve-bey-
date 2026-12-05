package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.extractor.ogg.OggPageHeader;
import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.utils.StringUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class u4 {
    private static final byte[] a = {-83, -98, -53, -112, -29, -118, 55, 117, 59, 8, -12, -15, 73, 110, -67, 57, 117, 4, -26, 97, 66, -12, 125, 91, -119, -103, -30, 114, 123, 54, 51, -77};
    private static final byte[] b;

    public enum a {
        NONE(-1),
        DEFAULT(0),
        V2(1);

        private final int a;

        a(int i2) {
            this.a = i2;
        }

        public int b() {
            return this.a;
        }

        public static a a(int i2) {
            if (i2 == 0) {
                return DEFAULT;
            }
            return i2 == 1 ? V2 : DEFAULT;
        }
    }

    static {
        byte[] bArr = new byte[32];
        b = bArr;
        System.arraycopy(new byte[]{18, 12, 28, 20, 17, 23, 26, 9, 21, 3, 14, 29, 4, 0, 2, 7, 10, 29, 6, 20, 1}, 0, bArr, 0, 21);
    }

    public static byte[] a(String str, long j2, a aVar, String str2, com.applovin.impl.sdk.k kVar) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        if (a.NONE == aVar) {
            return str.getBytes();
        }
        return a.V2 == aVar ? a(str, j2, false, str2, kVar) : a(str, j2, str2, kVar);
    }

    public static String b(String str, long j2, a aVar, String str2, com.applovin.impl.sdk.k kVar) {
        if (str2 == null) {
            throw new IllegalArgumentException("No SDK key specified");
        }
        if (str2.length() < 86) {
            throw new IllegalArgumentException("SDK key is too short");
        }
        if (TextUtils.isEmpty(str) || a.NONE == aVar) {
            return str;
        }
        byte[] bArrA = a.V2 == aVar ? a(str, j2, true, str2, kVar) : a(str, j2, str2, kVar);
        if (bArrA != null) {
            return new String(bArrA);
        }
        return null;
    }

    private static int c(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        int iA;
        int i2;
        if (bArr == null || bArr.length == 0 || TextUtils.isEmpty(str) || (iA = a(bArr, (byte) 58)) < 0) {
            return 0;
        }
        byte[] bytes = a(b, kVar).getBytes();
        int i3 = iA + 1;
        int length = bytes.length + i3;
        if (bArr.length <= length || bArr[length] != 58 || bArr.length <= (i2 = length + 55) || bArr[i2] != 58 || !Arrays.equals(Arrays.copyOfRange(bArr, i3, bytes.length + i3), bytes)) {
            return 0;
        }
        int i4 = length + 56;
        if (length + 64 > bArr.length) {
            return 0;
        }
        return i4;
    }

    private static byte[] a(String str, long j2, String str2, com.applovin.impl.sdk.k kVar) {
        char c = ' ';
        try {
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bArrA = a(strSubstring2, a, kVar);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(((byte) (j2 & 255)) ^ bArrA[0]);
            byteArrayOutputStream.write(((byte) ((j2 >> 8) & 255)) ^ bArrA[1]);
            byteArrayOutputStream.write(((byte) ((j2 >> 16) & 255)) ^ bArrA[2]);
            byteArrayOutputStream.write(((byte) ((j2 >> 24) & 255)) ^ bArrA[3]);
            byteArrayOutputStream.write(((byte) ((j2 >> 32) & 255)) ^ bArrA[4]);
            byteArrayOutputStream.write(((byte) ((j2 >> 40) & 255)) ^ bArrA[5]);
            byteArrayOutputStream.write(((byte) ((j2 >> 48) & 255)) ^ bArrA[6]);
            byteArrayOutputStream.write(((byte) ((j2 >> 56) & 255)) ^ bArrA[7]);
            int i2 = 0;
            while (i2 < bytes.length) {
                long j3 = j2 + ((long) i2);
                long j4 = (j3 ^ (j3 >> 33)) * (-4417276706812531889L);
                long j5 = (j4 ^ (j4 >> 29)) * (-8796714831421723037L);
                long j6 = j5 ^ (j5 >> c);
                String str3 = strSubstring;
                byteArrayOutputStream.write((byte) (((long) ((i2 >= bytes.length ? (byte) 0 : bytes[i2]) ^ bArrA[i2 % bArrA.length])) ^ (j6 & 255)));
                int i3 = i2 + 1;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i3 % bArrA.length] ^ (i3 >= bytes.length ? (byte) 0 : bytes[i3]))) ^ ((j6 >> 8) & 255)));
                int i4 = i2 + 2;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i4 % bArrA.length] ^ (i4 >= bytes.length ? (byte) 0 : bytes[i4]))) ^ ((j6 >> 16) & 255)));
                int i5 = i2 + 3;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i5 % bArrA.length] ^ (i5 >= bytes.length ? (byte) 0 : bytes[i5]))) ^ ((j6 >> 24) & 255)));
                int i6 = i2 + 4;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i6 % bArrA.length] ^ (i6 >= bytes.length ? (byte) 0 : bytes[i6]))) ^ ((j6 >> 32) & 255)));
                int i7 = i2 + 5;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i7 % bArrA.length] ^ (i7 >= bytes.length ? (byte) 0 : bytes[i7]))) ^ ((j6 >> 40) & 255)));
                int i8 = i2 + 6;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i8 % bArrA.length] ^ (i8 >= bytes.length ? (byte) 0 : bytes[i8]))) ^ ((j6 >> 48) & 255)));
                int i9 = i2 + 7;
                byteArrayOutputStream.write((byte) (((long) (bArrA[i9 % bArrA.length] ^ (i9 >= bytes.length ? (byte) 0 : bytes[i9]))) ^ ((j6 >> 56) & 255)));
                i2 += 8;
                strSubstring = str3;
                c = ' ';
            }
            String str4 = strSubstring;
            String strC = c(byteArrayOutputStream.toByteArray());
            return ("1:" + a(a, kVar) + ":" + str4 + ":" + strC).getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            kVar.D().a("AppLovinSdk", "encode", e);
            return null;
        }
    }

    public static String b(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        if (str != null) {
            if (str.length() < 86) {
                throw new IllegalArgumentException("SDK key is too short");
            }
            if (bArr == null) {
                return null;
            }
            if (bArr.length == 0) {
                return "";
            }
            a aVarB = b(bArr);
            if (a.NONE == aVarB) {
                return new String(bArr);
            }
            if (aVarB == a.V2) {
                return a(bArr, str, kVar);
            }
            return a(new String(bArr), str, kVar);
        }
        throw new IllegalArgumentException("No SDK key specified");
    }

    private static String c(byte[] bArr) {
        return a(Base64.encode(bArr, 2));
    }

    public static a b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            char c = (char) bArr[0];
            if (c == '2') {
                return a.V2;
            }
            if (c == '{') {
                return a.NONE;
            }
            return a.DEFAULT;
        }
        return a.NONE;
    }

    private static byte[] b(String str) {
        return Base64.decode(a(str), 0);
    }

    private static byte[] a(String str, long j2, boolean z, String str2, com.applovin.impl.sdk.k kVar) {
        ByteBuffer byteBufferAllocate;
        try {
            byte[] bytes = str.getBytes("UTF-8");
            int length = bytes.length;
            String strSubstring = str2.substring(32);
            String strSubstring2 = str2.substring(0, 32);
            byte[] bArr = b;
            byte[] bArrA = a(strSubstring2, bArr, kVar);
            long jC = n7.c(bArrA) ^ j2;
            byte[] bytes2 = String.format("2:%s:%s:", a(bArr, kVar), strSubstring).getBytes();
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate2.putLong(length);
            byteBufferAllocate2.putLong(jC);
            byteBufferAllocate2.flip();
            byte[] bArrA2 = a(n7.a(bytes), j2, bArrA);
            if (z) {
                byte[] bytes3 = c(byteBufferAllocate2.array()).getBytes();
                byte[] bytes4 = c(bArrA2).getBytes();
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + bytes3.length + bytes4.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(bytes3);
                byteBufferAllocate.put(bytes4);
            } else {
                byteBufferAllocate = ByteBuffer.allocate(bytes2.length + byteBufferAllocate2.remaining() + bArrA2.length);
                byteBufferAllocate.put(bytes2);
                byteBufferAllocate.put(byteBufferAllocate2);
                byteBufferAllocate.put(bArrA2);
            }
            byteBufferAllocate.flip();
            return byteBufferAllocate.array();
        } catch (UnsupportedEncodingException e) {
            kVar.D().a("AppLovinSdk", "encode2", e);
            throw new RuntimeException("UTF-8 encoding not found", e);
        } catch (IOException e2) {
            kVar.D().a("AppLovinSdk", "encode2", e2);
            return null;
        }
    }

    private static byte[] a(byte[] bArr, long j2, byte[] bArr2) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        long j3 = j2;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i2 % 8;
            if (i3 == 0) {
                long j4 = ((long) i2) + j2;
                long j5 = (j4 ^ (j4 >>> 33)) * (-4417276706812531889L);
                long j6 = (j5 ^ (j5 >>> 29)) * (-8796714831421723037L);
                j3 = j6 ^ (j6 >>> 32);
            }
            bArrCopyOf[i2] = (byte) (((long) bArrCopyOf[i2]) ^ (((j3 >> (i3 * 8)) & 255) ^ ((long) bArr2[i2 % bArr2.length])));
        }
        return bArrCopyOf;
    }

    private static String a(String str, String str2, com.applovin.impl.sdk.k kVar) {
        String str3;
        String[] strArrSplit = str.split(":");
        char c = 0;
        try {
            try {
                if (!"1".equals(strArrSplit[0])) {
                    return null;
                }
                try {
                    if (strArrSplit.length != 4) {
                        return null;
                    }
                    String str4 = strArrSplit[1];
                    String str5 = strArrSplit[2];
                    byte[] bArrB = b(strArrSplit[3]);
                    if (!str2.endsWith(str5)) {
                        return null;
                    }
                    byte[] bArr = a;
                    if (!a(bArr, kVar).equals(str4)) {
                        return null;
                    }
                    char c2 = ' ';
                    byte[] bArrA = a(str2.substring(0, 32), bArr, kVar);
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrB);
                    char c3 = '\b';
                    long j2 = (((long) ((byteArrayInputStream.read() ^ bArrA[1]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 8) | ((long) ((byteArrayInputStream.read() ^ bArrA[0]) & OggPageHeader.MAX_SEGMENT_COUNT)) | (((long) ((byteArrayInputStream.read() ^ bArrA[2]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 16) | (((long) ((byteArrayInputStream.read() ^ bArrA[3]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 24) | (((long) ((byteArrayInputStream.read() ^ bArrA[4]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 32) | (((long) ((byteArrayInputStream.read() ^ bArrA[5]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 40) | (((long) ((byteArrayInputStream.read() ^ bArrA[6]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 48) | (((long) ((byteArrayInputStream.read() ^ bArrA[7]) & OggPageHeader.MAX_SEGMENT_COUNT)) << 56);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[8];
                    int i2 = byteArrayInputStream.read(bArr2);
                    int i3 = 0;
                    while (i2 >= 0) {
                        ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                        long j3 = ((long) i3) + j2;
                        long j4 = (j3 ^ (j3 >> 33)) * (-4417276706812531889L);
                        long j5 = (j4 ^ (j4 >> 29)) * (-8796714831421723037L);
                        long j6 = j5 ^ (j5 >> c2);
                        byteArrayOutputStream.write((byte) (((long) (bArr2[c] ^ bArrA[i3 % bArrA.length])) ^ (j6 & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i3 + 1) % bArrA.length] ^ bArr2[1])) ^ ((j6 >> c3) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i3 + 2) % bArrA.length] ^ bArr2[2])) ^ ((j6 >> 16) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[3] ^ bArrA[(i3 + 3) % bArrA.length])) ^ ((j6 >> 24) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i3 + 4) % bArrA.length] ^ bArr2[4])) ^ ((j6 >> 32) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i3 + 5) % bArrA.length] ^ bArr2[5])) ^ ((j6 >> 40) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArrA[(i3 + 6) % bArrA.length] ^ bArr2[6])) ^ ((j6 >> 48) & 255)));
                        byteArrayOutputStream.write((byte) (((long) (bArr2[7] ^ bArrA[(i3 + 7) % bArrA.length])) ^ ((j6 >> 56) & 255)));
                        i3 += 8;
                        byteArrayInputStream = byteArrayInputStream2;
                        i2 = byteArrayInputStream2.read(bArr2);
                        j2 = j2;
                        c3 = '\b';
                        c = 0;
                        c2 = ' ';
                    }
                    return new String(byteArrayOutputStream.toByteArray(), "UTF-8").trim();
                } catch (IOException e) {
                    e = e;
                    str3 = null;
                    com.applovin.impl.sdk.o.b("AppLovinSdk", "Failed to read bytes", e);
                    kVar.D().a("AppLovinSdk", "decode", e);
                    return str3;
                }
            } catch (IOException e2) {
                e = e2;
                str3 = null;
            }
        } catch (UnsupportedEncodingException e3) {
            kVar.D().a("AppLovinSdk", "decode", e3);
            throw new RuntimeException("UTF-8 encoding not found", e3);
        }
    }

    private static String a(byte[] bArr, String str, com.applovin.impl.sdk.k kVar) {
        try {
            int iC = c(bArr, str, kVar);
            if (iC == 0) {
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, iC, bArr.length);
            if (bArrCopyOfRange.length < 16) {
                return null;
            }
            long jA = n7.a(bArrCopyOfRange, 8);
            byte[] bArrA = a(str.substring(0, 32), b, kVar);
            return new String(n7.d(a(Arrays.copyOfRange(bArrCopyOfRange, 16, bArrCopyOfRange.length), jA ^ n7.c(bArrA), bArrA)), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            kVar.D().a("AppLovinSdk", "decode2", e);
            throw new RuntimeException("UTF-8 encoding not found", e);
        } catch (IOException e2) {
            com.applovin.impl.sdk.o.b("AppLovinSdk", "Failed to ungzip decode", e2);
            kVar.D().a("AppLovinSdk", "decode2", e2);
            return null;
        }
    }

    private static int a(byte[] bArr, byte b2) {
        if (bArr != null && bArr.length != 0) {
            for (int i2 = 0; i2 < bArr.length; i2++) {
                if (bArr[i2] == b2) {
                    return i2;
                }
            }
        }
        return -1;
    }

    private static byte[] a(String str, byte[] bArr, com.applovin.impl.sdk.k kVar) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(Constants.SHA256);
            messageDigest.update(bArr);
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            kVar.D().a("AppLovinSdk", "SHA256", e);
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }

    private static String a(byte[] bArr, com.applovin.impl.sdk.k kVar) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr);
            return StringUtils.toHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            kVar.D().a("AppLovinSdk", "SHA1", e);
            throw new RuntimeException("SHA-1 algorithm not found", e);
        }
    }

    private static String a(String str) {
        return str.replace('-', '+').replace('_', '/').replace('*', '=');
    }

    private static String a(byte[] bArr) {
        return new String(bArr, "UTF-8").replace('+', '-').replace('/', '_').replace('=', '*');
    }
}
