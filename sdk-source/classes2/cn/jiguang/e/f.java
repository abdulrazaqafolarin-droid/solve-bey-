package cn.jiguang.e;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import cn.jiguang.ar.s;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class f {
    private static volatile k a;

    private f() {
    }

    private static Bundle a(int i2, String str, String str2, String str3, long j2, String str4) {
        Bundle bundle = new Bundle();
        bundle.putInt("state", i2);
        bundle.putString("uid_n", str);
        bundle.putString("pwd_n", str2);
        bundle.putString("rid_n", str3);
        bundle.putLong("rid_time", j2);
        bundle.putString("device_id_n", str4);
        return bundle;
    }

    private static long b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static void c(Context context) {
        g(context);
        f(context);
    }

    private static Bundle d(Context context) {
        try {
            byte[] bArrB = h(context).b();
            if (bArrB == null) {
                return null;
            }
            return a(context, bArrB);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStoreRecordFile", "get failed, " + th.getMessage());
            return null;
        }
    }

    private static Bundle e(Context context) {
        String strC;
        long jLongValue = ((Long) l.a(context, g.N())).longValue();
        String str = (String) l.a(context, g.O());
        String str2 = (String) l.a(context, g.Q());
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) l.a(context, g.R());
        }
        long jLongValue2 = ((Long) l.a(context, g.P())).longValue();
        try {
            strC = cn.jiguang.ar.h.c(context);
        } catch (Throwable unused) {
            strC = null;
        }
        boolean z = (jLongValue <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? false : true;
        int i2 = z ? 3 : 2;
        String strA = e.a(z ? String.valueOf(jLongValue) : "");
        if (!z) {
            str2 = "";
        }
        String strA2 = e.a(str2);
        if (!z) {
            str = "";
        }
        return a(i2, strA, strA2, e.a(str), z ? jLongValue2 : 0L, e.a(strC));
    }

    private static void f(Context context) {
        try {
            long jLongValue = ((Long) l.a(context, g.N())).longValue();
            String str = (String) l.a(context, g.O());
            if (jLongValue <= 0 && TextUtils.isEmpty(str)) {
                return;
            }
            l.a(context, (g<?>[]) new g[]{g.N().a((Long) null), g.O().a((String) null), g.Q().a((String) null), g.R().a((String) null), g.P().a((Long) null)});
            cn.jiguang.r.f.c("IdentityStoreRecordFile", "legacy identity sp cleared");
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStoreRecordFile", "clear legacy sp failed, " + th.getMessage());
        }
    }

    private static void g(Context context) {
        try {
            File fileA = k.a(context, "jcore_identity");
            boolean zA = a(new File(fileA, "identity_v1"));
            a(new File(fileA, "identity_v1.mid"));
            a(new File(fileA, "identity_v1.mid.new"));
            a(new File(fileA, "identity_v1.mid.bak"));
            fileA.delete();
            cn.jiguang.r.f.c("IdentityStoreRecordFile", "legacy identity file removed, ok=" + zA);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStoreRecordFile", "delete failed, " + th.getMessage());
        }
    }

    private static k h(final Context context) {
        k kVar;
        k kVar2 = a;
        if (kVar2 != null) {
            return kVar2;
        }
        synchronized (f.class) {
            try {
                if (a == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    a = new k(k.a(context, "jcore_identity"), "identity_v1", new k.a() { // from class: cn.jiguang.e.f.1
                        @Override // cn.jiguang.e.k.a
                        public void a(String str, String str2, long j2, String str3) {
                            cn.jiguang.u.c.a(context, "identity_v1", str, str2, j2, str3);
                        }
                    });
                }
                kVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    public static Bundle a(Context context) {
        Bundle bundleD = d(context);
        if (bundleD != null) {
            return bundleD;
        }
        if (!h(context).c()) {
            return e(context);
        }
        cn.jiguang.r.f.i("IdentityStoreRecordFile", "legacy file exists but unreadable, skip this time");
        return null;
    }

    public static boolean b(Context context) {
        return h(context).c();
    }

    private static Bundle a(Context context, byte[] bArr) {
        String string;
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
            int i2 = jSONObject.getInt(CmcdConfiguration.KEY_STREAM_TYPE);
            String strOptString = jSONObject.optString("uid", "");
            String strOptString2 = jSONObject.optString("pwd", "");
            String strOptString3 = jSONObject.optString("rid", "");
            if (e.a(i2, b(a(strOptString)), a(strOptString2), a(strOptString3))) {
                return a(i2, strOptString, strOptString2, strOptString3, jSONObject.optLong("rt", 0L), jSONObject.optString("did", ""));
            }
            string = "state=" + i2;
            String str = string;
            cn.jiguang.r.f.i("IdentityStoreRecordFile", "decode reject, " + str);
            cn.jiguang.u.c.a(context, "identity_v1", "read", "decode", (long) bArr.length, str);
            return null;
        } catch (Throwable th) {
            string = th.toString();
        }
    }

    private static String a(String str) {
        String strB;
        return (TextUtils.isEmpty(str) || (strB = s.b(str, cn.jiguang.a.a.f4j)) == null) ? "" : strB;
    }

    private static boolean a(File file) {
        return !file.exists() || file.delete();
    }
}
