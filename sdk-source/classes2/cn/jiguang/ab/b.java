package cn.jiguang.ab;

import android.content.Context;
import androidx.media3.extractor.ogg.OggPageHeader;
import cn.jiguang.ar.k;
import cn.jiguang.ar.r;
import cn.jiguang.ar.s;
import cn.jiguang.internal.JConstants;
import cn.jiguang.q.j;
import cn.jiguang.r.f;
import java.nio.ByteBuffer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static Integer a;
    private static String b;
    private static final String c = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, 16, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, 16, 93, 73, 71, 114, 116, 113, 126, 73, 83, 40, 88, 83, 45, 125, 127, 75, 93, 11, 42, 57, 83, 122, 121, 114, 65, 121, 110, 66, 68, 103, 117, 66, 33, 98, 64, 102, 107, 94, 82, 72, 7, 110, 99, 71, 98, 120, 123, 118, 47, 57, 95, 35, 68, 75, 123, 106, 81, 90, 4, 83, 125, 106, 97, 90, 5, 23, 122, 92, 114, 125, 122, 111, 109, 66, 96, 93, 101, 118, 111, 99, 71, 103, 120, 87, 122, 114, 98, 92, 92, 65, 32, 109, 97, 40, 87, 29, 36});
    private static final String d = k.b(new byte[]{109, 80, 79, 112, 92, 113, 16, 94, 75, 69, 96, 119, 115, 80, 106, 37, 85, 97, 101, 91, 73, 71, 68, 113, 97, 45, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 61, 102, 9, 110, 96, 82, 38, 85, 90, 85, 75, 110, 87, 89, 120, 71, 99, 67, 66, 90, 8, 76, 91, 123, 94, 40, 92, 69, 86, 74, 103, 40, 87, 106, 86, 48, 64, 114, 70, 117, 97, 120, 85, 125, 3, 18, 64, 113, 90, 101, 5, 70, 118, 78, 76, 82, 113, 98, 85, 76, 92, 97, 104, 110, 78, 49, 89, 96, 116, 65, 83, 99, 36, 64, 31, 108, 94, 49, 93, 37, 73, 16, 76, 74, 99, 121, 122, 86, 97, 121, 89, 86, 82, 22, 67, 56, 119, 105, 99, 105, 106, 110, 101, 72, 1, 23, 73, 68, 84, 101, 2, 76, 78, 35, 83, 105, 74, 102, 92, 113, 68, 124, 65, 65, 76, 94, 125, 33, 66, 79, 73, 62, 35, 120, 31, 17, 119, 109, 82, 71, 69, 66, 80, 106, 46, 95, 99, 117, 96, 93, 69, 107, 73, 103, 124, 106, 83, 84, 127, 106, 93, 64, 47, 62, 113, 107, 122, 122, 82, 38, 97, 105, 93, 73, 71, 80, 114});

    public static class a {
        public final byte[] a;
        public final int b;
        public final String c;
        public final long d;
        public final String e;
        public final int f;

        public a(byte[] bArr, int i2, String str, long j2, String str2, int i3) {
            this.a = bArr;
            this.b = i2;
            this.c = str;
            this.d = j2;
            this.e = str2;
            this.f = i3;
        }
    }

    public static int a() {
        Integer num = a;
        if (num != null) {
            return num.intValue();
        }
        Integer numValueOf = Integer.valueOf(Math.abs(new SecureRandom().nextInt()));
        a = numValueOf;
        return numValueOf.intValue();
    }

    public static a b(Context context) {
        return a(context, 0L, null, true);
    }

    public static a a(Context context, long j2, String str) {
        return a(context, j2, str, true);
    }

    private static a a(Context context, long j2, String str, boolean z) {
        String str2;
        String str3;
        int i2;
        j.a aVarC;
        String str4 = str != null ? str : "";
        if (j2 <= 0) {
            j2 = a();
        }
        String str5 = c;
        String str6 = d;
        if (!z || (aVarC = j.c()) == null) {
            str2 = str5;
            str3 = str6;
            i2 = 0;
        } else {
            str2 = aVarC.f;
            str3 = aVarC.f258g;
            i2 = aVarC.a;
        }
        s.a aVarA = s.a.a(context, j2 + "", str4, str2, str3, cn.jiguang.x.c.e(context));
        b = new String(aVarA.b());
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b();
        int iD = aVarA.d();
        byte[] bArrA = aVarA.a();
        bVar.a(3 == iD ? 4 : iD);
        if (z) {
            bVar.b(i2);
        }
        bVar.b(bArrA);
        return new a(a(bVar.b()), iD, b, j2, str4, z ? i2 : 0);
    }

    public static String a(Context context) {
        return b;
    }

    public static String a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.getShort()];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(long j2, int i2, long j3, short s, int i3, int i4, int i5) {
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(20480);
        bVar.b(0);
        bVar.a(8);
        bVar.a(2);
        bVar.b(j2);
        bVar.a(i2);
        bVar.b(j3);
        bVar.a(s);
        bVar.a(i3);
        bVar.b(i4);
        bVar.a(i5);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(long j2, long j3, String str, String str2, String str3, long j4, byte b2, int i2, String str4, String str5, String str6, String str7, int i3, int i4, String str8) {
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(20480);
        bVar.b(0);
        bVar.a(30);
        bVar.a(1);
        bVar.b(j2);
        bVar.a(0L);
        bVar.b(j3);
        bVar.a(97);
        bVar.a(0);
        bVar.b(0);
        bVar.a(str);
        bVar.a(str3);
        bVar.a(str2);
        bVar.a(0);
        bVar.a(j4);
        bVar.a((int) b2);
        bVar.a(i2);
        bVar.a(str4);
        bVar.a(str5);
        bVar.a(str6);
        bVar.a(str7);
        bVar.a(i3);
        bVar.a(i4);
        bVar.a(str8);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(long j2, String str, String str2, String str3, String str4, long j3, String str5) {
        int iA = a();
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(20480);
        bVar.b(0);
        bVar.a(38);
        bVar.a(0);
        bVar.b(j2);
        bVar.a(iA);
        bVar.b(0L);
        bVar.a(str);
        bVar.a(str2);
        bVar.a(str3);
        bVar.a(0);
        bVar.a(str4);
        bVar.a(j3);
        bVar.a(str5);
        bVar.b(bVar.a(), 0);
        return bVar.b();
    }

    public static byte[] a(Context context, int i2, int i3, long j2, byte[] bArr, long j3) {
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(20480);
        bVar.b(0);
        bVar.a(i3);
        bVar.a(i2);
        bVar.b(j2);
        bVar.a(JConstants.tcpSessionId);
        if (j3 == 0) {
            j3 = cn.jiguang.d.a.f(context);
        }
        bVar.b(j3);
        bVar.a(bArr);
        bVar.b(bVar.a(), 0);
        return a(context, bVar.b());
    }

    public static byte[] a(Context context, byte[] bArr) {
        return a(context, bArr, new byte[0]);
    }

    public static byte[] a(Context context, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        int length = bArr.length - 24;
        byte[] bArr3 = new byte[24];
        byte[] bArr4 = new byte[length];
        System.arraycopy(bArr, 0, bArr3, 0, 24);
        System.arraycopy(bArr, 24, bArr4, 0, length);
        String strA = a(context);
        try {
            byte b2 = JConstants.tcpAlgorithm;
            byte[] bArrA = b2 == 2 ? new r().a(bArr4, strA) : s.a(bArr4, strA, strA.substring(0, 16), true);
            int length2 = bArr2 != null ? bArr2.length : 0;
            int i2 = length2 + 24;
            int length3 = bArrA.length + i2;
            byte[] bArr5 = new byte[length3];
            System.arraycopy(bArr3, 0, bArr5, 0, 24);
            if (length2 > 0) {
                System.arraycopy(bArr2, 0, bArr5, 24, length2);
            }
            System.arraycopy(bArrA, 0, bArr5, i2, bArrA.length);
            byte b3 = (byte) ((length3 >>> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
            bArr5[0] = b3;
            bArr5[1] = (byte) (length3 & OggPageHeader.MAX_SEGMENT_COUNT);
            bArr5[0] = (byte) (b3 | 128);
            bArr5[4] = b2;
            return bArr5;
        } catch (Exception e) {
            f.i("CorePackage", "e:" + e);
            f.j("CorePackage", "encrpt data failed");
            return null;
        }
    }

    public static byte[] a(short s, short s2, String str) {
        cn.jiguang.ae.b bVar = new cn.jiguang.ae.b(20480);
        bVar.a((int) s);
        bVar.a((int) s2);
        bVar.a(str);
        return bVar.b();
    }

    private static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
