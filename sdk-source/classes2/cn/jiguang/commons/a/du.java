package cn.jiguang.commons.a;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class du {
    private final Context a;

    public du(Context context) {
        this.a = context;
    }

    public final dx a(String str, String str2) {
        ec ecVarB = ec.b();
        ecVarB.k(3070);
        di.a("JSM", "s d: " + str);
        try {
            dm dmVarA = dz.a(str, "GET");
            if (dmVarA == null) {
                throw new IOException("failed to download file: response is null");
            }
            int iC = dmVarA.c();
            if (iC != 200) {
                ecVarB.k(3085);
                throw new IOException("download failed with response code: " + iC);
            }
            byte[] bArrB = dmVarA.b();
            if (bArrB == null || bArrB.length == 0) {
                ecVarB.k(3095);
                throw new IOException("File size exceeds maximum allowed size");
            }
            String strA = dz.a(dmVarA);
            if (TextUtils.isEmpty(strA)) {
                strA = dz.a();
            }
            dx dxVarA = a(bArrB, strA);
            byte[] bArr = dxVarA.c;
            ec ecVarB2 = ec.b();
            if (bArr == null || bArr.length == 0) {
                ecVarB2.k(3090);
                throw new IOException("Downloaded data is null or empty");
            }
            if (bArr.length < 4 || bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                ecVarB2.k(3091);
                di.e("JSM", "d invalid");
                throw new IOException("Downloaded data validation failed");
            }
            String strA2 = ha.a(bArr);
            if (!he.a(new File(dt.a(this.a, str2)), bArr)) {
                ecVarB2.k(3092);
                throw new IOException("Failed to save file atomically");
            }
            if (!a(str2, bArr.length, strA2)) {
                ecVarB2.k(3094);
                throw new IOException("Saved file integrity verification failed");
            }
            ecVarB2.k(3093);
            di.a("JSM", "s ok:  " + bArr.length);
            if (!TextUtils.isEmpty(strA2)) {
                dz.c(strA2);
                di.a("JSM", "c m: " + strA2);
            }
            if (!TextUtils.isEmpty(strA)) {
                dz.b(strA);
                di.a("JSM", "save zip md5: " + strA);
            }
            ecVarB.k(3072);
            return dxVarA;
        } catch (Throwable th) {
            ecVarB.k(3075);
            di.e("JSM", "dl f: " + th.getMessage());
            return new dx(false, null, null);
        }
    }

    private static dx a(byte[] bArr, String str) throws IOException {
        ec ecVarB = ec.b();
        if (TextUtils.isEmpty(str)) {
            ecVarB.k(3074);
            throw new IOException("server md5 is empty, skip verify");
        }
        String strA = ha.a(bArr);
        if (!TextUtils.equals(strA, str)) {
            ecVarB.k(3086);
            di.e("JSM", "m f: " + str + " vs " + strA);
            throw new RuntimeException("MD5 validation failed");
        }
        ecVarB.k(3087);
        di.a("JSM", "m ok");
        try {
            byte[] bArrA = hj.a(bArr);
            ecVarB.k(3089);
            String strA2 = eb.a(bArrA);
            if (strA2 != null) {
                di.a("JSM", "v info: " + strA2);
            }
            return new dx(true, strA2, bArrA);
        } catch (Throwable th) {
            ecVarB.k(3088);
            di.e("JSM", "decompress err: " + th.getMessage());
            throw th;
        }
    }

    public static boolean a(String str) {
        ec ecVarB = ec.b();
        ecVarB.k(3077);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            dm dmVarA = dz.a(str, "HEAD");
            if (dmVarA == null) {
                ecVarB.k(3079);
                return false;
            }
            String strA = dz.a(dmVarA);
            di.a("JSM", "m check: " + strA);
            if (TextUtils.isEmpty(strA)) {
                ecVarB.k(3079);
                return false;
            }
            ecVarB.k(3078);
            return true;
        } catch (Throwable th) {
            ecVarB.k(3080);
            di.d("JSM", "pre-check f: " + th.getMessage());
        }
    }

    private boolean a(String str, long j2, String str2) {
        try {
            String strA = dt.a(this.a, str);
            File file = new File(strA);
            if (file.exists() && file.length() == j2) {
                if (TextUtils.equals(he.e(strA), str2)) {
                    return true;
                }
                di.e("JSM", "s verify f");
                return false;
            }
            di.e("JSM", "s mismatch");
            return false;
        } catch (Throwable th) {
            di.e("JSM", "s verify err: " + th.getMessage());
            return false;
        }
    }
}
