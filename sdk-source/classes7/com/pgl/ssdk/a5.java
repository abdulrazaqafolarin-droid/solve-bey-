package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class a5 {
    public static int a = 504;
    public static String b = null;
    public static String c = "";
    static boolean d;
    private static long e;
    private static Context f;

    public static void a(Context context, String str) {
        if (f == null) {
            f = context;
        }
        int i = a;
        if (i == 102 || i == 202 || i == 200) {
            return;
        }
        e = System.currentTimeMillis();
        d = false;
        b = str;
        a = 102;
        ar.b(new ao(context, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, null));
    }

    public static void b() {
        Context context = f;
        if (context != null) {
            ar.b(new ao(context, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, null));
            a = 102;
            com.pgl.ssdk.ces.b bVarE = com.pgl.ssdk.ces.b.e();
            if (bVarE != null) {
                bVarE.a("");
            }
        }
    }

    public static synchronized String a() {
        try {
            if (TextUtils.isEmpty(c)) {
                c = (String) com.pgl.ssdk.ces.a.meta(303, f, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized Object a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return com.pgl.ssdk.ces.a.meta(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, f, bArr);
    }
}
