package cn.jiguang.ar;

import androidx.media3.extractor.ogg.OggPageHeader;
import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class r {
    private byte[] a = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, -128, -33, -108, -6, 117, -113, Utf8.REPLACEMENT_BYTE, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, 15, 75, 112, 86, -99, 53, 30, 36, 14, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, 33, 120, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, 26, 85, -83, -109, 50, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, 13, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, -68, 127, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, 49, -120, -91, -51, 123, -67, 45, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, 95, 62, -41, -53, 57, 72};
    private int[] b = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    private static int a(char c) {
        return (byte) "0123456789abcdef".indexOf(c);
    }

    private int b(int i2) {
        return a(i2, 24) ^ (((a(i2, 2) ^ i2) ^ a(i2, 10)) ^ a(i2, 18));
    }

    private int c(int i2) {
        return a(i2, 23) ^ (a(i2, 13) ^ i2);
    }

    private int a(int i2) {
        byte[] bArr = this.a;
        return (bArr[i2 & OggPageHeader.MAX_SEGMENT_COUNT] & 255) | ((bArr[(i2 >>> 24) & OggPageHeader.MAX_SEGMENT_COUNT] & 255) << 24) | ((bArr[(i2 >>> 16) & OggPageHeader.MAX_SEGMENT_COUNT] & 255) << 16) | ((bArr[(i2 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT] & 255) << 8);
    }

    private static byte[] b(byte[] bArr) {
        int length = 16 - (bArr.length % 16);
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + length);
        for (int i2 = 0; i2 < length; i2++) {
            bArrCopyOf[bArr.length + i2] = (byte) length;
        }
        return bArrCopyOf;
    }

    private static byte[] c(byte[] bArr) {
        int length = bArr.length - bArr[bArr.length - 1];
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private int a(int i2, int i3) {
        return (i2 >>> (32 - i3)) | (i2 << i3);
    }

    public byte[] b(byte[] bArr, String str) {
        return b(bArr, a(str), str.substring(0, 16).getBytes("utf-8"));
    }

    private static void a(byte[] bArr, byte[] bArr2) {
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ bArr2[i2]);
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("key's length should be 16");
        }
        if (bArr3 != null && bArr3.length != 16) {
            bArr3 = null;
        }
        int[] iArrA = a(bArr2, true);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[16];
        byte[] bArr6 = new byte[bArr.length];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 16;
            if (i3 > bArr.length) {
                return c(bArr6);
            }
            System.arraycopy(bArr, i2, bArr4, 0, 16);
            a(bArr4, bArr5, iArrA);
            if (bArr3 != null) {
                a(bArr5, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            System.arraycopy(bArr, i2, bArr3, 0, 16);
            System.arraycopy(bArr5, 0, bArr6, i2, 16);
            i2 = i3;
        }
    }

    public void a(byte[] bArr, byte[] bArr2, int[] iArr) {
        int[] iArrA = a(bArr);
        for (int i2 = 0; i2 < 32; i2 += 4) {
            int iB = iArrA[0] ^ b(a(((iArrA[1] ^ iArrA[2]) ^ iArrA[3]) ^ iArr[i2]));
            iArrA[0] = iB;
            int iB2 = b(a((iB ^ (iArrA[2] ^ iArrA[3])) ^ iArr[i2 + 1])) ^ iArrA[1];
            iArrA[1] = iB2;
            int iB3 = b(a((iB2 ^ (iArrA[3] ^ iArrA[0])) ^ iArr[i2 + 2])) ^ iArrA[2];
            iArrA[2] = iB3;
            iArrA[3] = b(a((iB3 ^ (iArrA[1] ^ iArrA[0])) ^ iArr[i2 + 3])) ^ iArrA[3];
        }
        for (int i3 = 0; i3 < 16; i3 += 4) {
            int i4 = iArrA[3 - (i3 / 4)];
            bArr2[i3] = (byte) ((i4 >>> 24) & OggPageHeader.MAX_SEGMENT_COUNT);
            bArr2[i3 + 1] = (byte) ((i4 >>> 16) & OggPageHeader.MAX_SEGMENT_COUNT);
            bArr2[i3 + 2] = (byte) ((i4 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
            bArr2[i3 + 3] = (byte) (i4 & OggPageHeader.MAX_SEGMENT_COUNT);
        }
    }

    public static byte[] a(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toLowerCase().toCharArray();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (a(charArray[i3 + 1]) | (a(charArray[i3]) << 4));
        }
        return bArr;
    }

    public byte[] a(byte[] bArr, String str) {
        byte[] bArrA = a(str);
        String strSubstring = str.substring(0, 16);
        cn.jiguang.r.f.c("SM4", "seed=" + str);
        return a(bArr, bArrA, strSubstring.getBytes("utf-8"));
    }

    public byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("key's length should be 16");
        }
        if (bArr3 != null && bArr3.length != 16) {
            bArr3 = null;
        }
        byte[] bArrB = b(bArr);
        int[] iArrA = a(bArr2, false);
        byte[] bArr4 = new byte[16];
        byte[] bArr5 = new byte[bArrB.length];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 16;
            if (i3 > bArrB.length) {
                return bArr5;
            }
            System.arraycopy(bArrB, i2, bArr4, 0, 16);
            if (bArr3 != null) {
                a(bArr4, bArr3);
            } else {
                bArr3 = new byte[16];
            }
            a(bArr4, bArr3, iArrA);
            System.arraycopy(bArr3, 0, bArr5, i2, bArr3.length);
            i2 = i3;
        }
    }

    private int[] a(byte[] bArr) {
        int[] iArr = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 4;
            iArr[i2] = (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
        }
        return iArr;
    }

    public int[] a(byte[] bArr, boolean z) {
        int[] iArrA = a(bArr);
        iArrA[0] = iArrA[0] ^ (-1548633402);
        iArrA[1] = iArrA[1] ^ 1453994832;
        iArrA[2] = iArrA[2] ^ 1736282519;
        iArrA[3] = iArrA[3] ^ (-1301273892);
        int[] iArr = new int[32];
        for (int i2 = 0; i2 < 32; i2 += 4) {
            int iC = iArrA[0] ^ c(a(((iArrA[1] ^ iArrA[2]) ^ iArrA[3]) ^ this.b[i2]));
            iArrA[0] = iC;
            iArr[i2] = iC;
            int i3 = i2 + 1;
            int iC2 = iArrA[1] ^ c(a(((iArrA[2] ^ iArrA[3]) ^ iArrA[0]) ^ this.b[i3]));
            iArrA[1] = iC2;
            iArr[i3] = iC2;
            int i4 = i2 + 2;
            int iC3 = iArrA[2] ^ c(a(((iArrA[3] ^ iArrA[0]) ^ iArrA[1]) ^ this.b[i4]));
            iArrA[2] = iC3;
            iArr[i4] = iC3;
            int i5 = i2 + 3;
            int iC4 = iArrA[3] ^ c(a(((iArrA[0] ^ iArrA[1]) ^ iArrA[2]) ^ this.b[i5]));
            iArrA[3] = iC4;
            iArr[i5] = iC4;
        }
        if (z) {
            for (int i6 = 0; i6 < 16; i6++) {
                int i7 = iArr[i6];
                int i8 = 31 - i6;
                iArr[i6] = iArr[i8];
                iArr[i8] = i7;
            }
        }
        return iArr;
    }
}
