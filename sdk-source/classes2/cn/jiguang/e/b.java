package cn.jiguang.e;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class b {
    private static volatile boolean a;
    private static boolean b;

    public static final class a {
        final Map<String, Object> a;
        final long b;

        public a(Map<String, Object> map, long j2) {
            this.a = map;
            this.b = j2;
        }
    }

    private static int a(Map<String, Object> map, String str, String str2, JSONArray jSONArray) {
        Object obj = map.get(str);
        String str3 = obj instanceof String ? (String) obj : "";
        String strB = TextUtils.isEmpty(str3) ? "" : e.b(str3);
        if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(strB)) {
            jSONArray.put(str);
            return -3;
        }
        boolean zIsEmpty = TextUtils.isEmpty(strB);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (zIsEmpty && zIsEmpty2) {
            return 1;
        }
        if (zIsEmpty) {
            return -1;
        }
        if (zIsEmpty2) {
            return -2;
        }
        return strB.equals(str2) ? 1 : 0;
    }

    public static void b(final Context context) {
        final a aVarC = c(context);
        if (aVarC == null) {
            return;
        }
        d.a(new Runnable() { // from class: cn.jiguang.e.b.2
            @Override // java.lang.Runnable
            public void run() {
                Context context2 = context;
                a aVar = aVarC;
                b.a(context2, aVar.a, aVar.b);
            }
        });
    }

    private static a c(Context context) {
        if (b) {
            return null;
        }
        b = true;
        try {
            File fileA = e.a(context, ".xml");
            return new a(new HashMap(e.h(context).getAll()), fileA.exists() ? fileA.length() : -1L);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityColdCompare", "take snapshot failed, " + th.getMessage());
            return null;
        }
    }

    public static void a(final Context context) {
        if (a) {
            return;
        }
        a = true;
        try {
            cn.jiguang.aq.d.a("FUTURE_TASK", new Runnable() { // from class: cn.jiguang.e.b.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (e.a) {
                        b.b(context);
                    }
                }
            });
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityColdCompare", "request cold compare failed, " + th.getMessage());
        }
    }

    public static void a(Context context, Map<String, Object> map, long j2) {
        String str;
        c.a aVarA = c.a(context);
        if (!aVarA.a) {
            cn.jiguang.r.f.c("IdentityColdCompare", "file_none, skip");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sp_sz", j2);
            Object obj = map.get("state");
            jSONObject.put("sp_state", obj instanceof Integer ? ((Integer) obj).intValue() : -1);
            long jLongValue = map.get("ver") instanceof Long ? ((Long) map.get("ver")).longValue() : -1L;
            jSONObject.put("sp_ver", jLongValue);
            c.b bVar = aVarA.b;
            String str2 = "";
            if (bVar == null) {
                long j3 = aVarA.e;
                StringBuilder sb = new StringBuilder();
                sb.append(aVarA.c);
                if (aVarA.d != null) {
                    str2 = ", " + aVarA.d;
                }
                sb.append(str2);
                cn.jiguang.u.c.a(context, "identity_file_v1", "cold", "file_bad", j3, sb.toString(), null, jSONObject, null);
                return;
            }
            JSONArray jSONArray = new JSONArray();
            long j4 = bVar.b;
            int iA = a(map, "uid_n", j4 > 0 ? String.valueOf(j4) : "", jSONArray);
            int iA2 = a(map, "pwd_n", bVar.c, jSONArray);
            int iA3 = a(map, "rid_n", bVar.d, jSONArray);
            int iA4 = a(map, "device_id_n", bVar.f, jSONArray);
            if (obj != null && iA == 1 && iA2 == 1 && iA3 == 1 && (iA4 == 1 || iA4 == -2)) {
                cn.jiguang.r.f.c("IdentityColdCompare", "same, did=" + iA4);
                return;
            }
            jSONObject.put("c_uid", iA);
            jSONObject.put("c_pwd", iA2);
            jSONObject.put("c_rid", iA3);
            jSONObject.put("c_did", iA4);
            if (jSONArray.length() > 0) {
                jSONObject.put("dec_fail", jSONArray);
            }
            if (obj == null) {
                str = "sp_none";
            } else {
                long j5 = bVar.f205j;
                if (jLongValue == j5) {
                    str = "eq";
                } else {
                    str = jLongValue < j5 ? "sp_behind" : "file_behind";
                }
            }
            jSONObject.put("rel", str);
            jSONObject.put("file_state", bVar.a);
            jSONObject.put("file_sp_ver", bVar.f205j);
            jSONObject.put("file_gen", bVar.f202g);
            jSONObject.put("file_eid", bVar.f203h);
            jSONObject.put("file_event_time", bVar.f204i);
            jSONObject.put("age_ms", System.currentTimeMillis() - bVar.f204i);
            cn.jiguang.u.c.a(context, "identity_file_v1", "cold", "diff", aVarA.e, null, null, jSONObject, null);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityColdCompare", "cold compare failed, " + th.getMessage());
        }
    }
}
