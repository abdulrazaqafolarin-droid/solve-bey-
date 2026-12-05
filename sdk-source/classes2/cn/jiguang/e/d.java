package cn.jiguang.e;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class d {
    private static final Map<String, a> a = new LinkedHashMap<String, a>() { // from class: cn.jiguang.e.d.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, a> entry) {
            return size() > 32;
        }
    };

    public static final class a {
        final String a;
        final boolean b;
        final String c;

        public a(String str, boolean z, String str2) {
            this.a = str;
            this.b = z;
            this.c = str2;
        }
    }

    public static void a(Context context, c.b bVar, int i2, boolean z, String str, String str2) {
        a aVarRemove;
        Map<String, a> map = a;
        synchronized (map) {
            aVarRemove = map.remove(bVar.f203h);
        }
        if (aVarRemove != null) {
            a(context, bVar, aVarRemove, i2, z, z ? "ok" : str, str2, -1L, -1L);
        }
    }

    public static void a(Context context, c.b bVar, int i2, boolean z, String str, String str2, boolean z2, long j2, long j3) {
        a aVarRemove;
        boolean z3;
        String str3;
        String str4;
        Map<String, a> map = a;
        synchronized (map) {
            try {
                aVarRemove = z2 ? map.remove(bVar.f203h) : map.get(bVar.f203h);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVarRemove == null) {
            return;
        }
        if (i2 == 0) {
            z3 = (aVarRemove.b && z) ? false : true;
        } else {
            z3 = z2;
        }
        if (z3) {
            if (!z) {
                if (str == null) {
                    str4 = "fail";
                } else {
                    str3 = str;
                }
                a(context, bVar, aVarRemove, i2, z, str3, str2, j2, j3);
            }
            str4 = "ok";
            str3 = str4;
            a(context, bVar, aVarRemove, i2, z, str3, str2, j2, j3);
        }
    }

    private static void a(Context context, c.b bVar, a aVar, int i2, boolean z, String str, String str2, long j2, long j3) {
        long usableSpace;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eid", bVar.f203h);
            jSONObject.put("event_time", bVar.f204i);
            jSONObject.put("sp_ok", aVar.b ? 1 : 0);
            jSONObject.put("sp_k", aVar.c);
            jSONObject.put("sp_ver", bVar.f205j);
            jSONObject.put("file_ok", z ? 1 : 0);
            jSONObject.put("attempt", i2);
            jSONObject.put("gen", bVar.f202g);
            jSONObject.put("cost", j2);
            try {
                usableSpace = context.getFilesDir().getUsableSpace();
            } catch (Throwable unused) {
                usableSpace = -1;
            }
            jSONObject.put("free", usableSpace);
            String str3 = aVar.a;
            StringBuilder sb = new StringBuilder();
            sb.append("sp");
            sb.append(aVar.b ? 1 : 0);
            sb.append(i2 > 0 ? "|final" : "");
            cn.jiguang.u.c.a(context, "identity_file_v1", "publish", str, j3, str2, str3, jSONObject, sb.toString());
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileRecorder", "report failed, " + th.getMessage());
        }
    }

    public static void a(final Context context, e.b bVar, final long j2, final String str, final String str2, final String str3, final long j3) {
        final String str4 = bVar.f212g;
        final long j4 = bVar.f213h;
        final long j5 = bVar.f214i;
        a(bVar);
        a(new Runnable() { // from class: cn.jiguang.e.d.2
            @Override // java.lang.Runnable
            public void run() {
                c.a(context, j2, str, str2, str3, j3, j5, str4, j4);
            }
        });
    }

    public static void a(final Context context, e.b bVar, final boolean z) {
        final String str = bVar.f212g;
        final long j2 = bVar.f213h;
        final long j3 = bVar.f214i;
        a(bVar);
        a(new Runnable() { // from class: cn.jiguang.e.d.3
            @Override // java.lang.Runnable
            public void run() {
                c.a(context, z, j3, str, j2);
            }
        });
    }

    private static void a(e.b bVar) {
        Map<String, a> map = a;
        synchronized (map) {
            map.put(bVar.f212g, new a(bVar.f, bVar.f215j, bVar.f216k));
        }
    }

    public static void a(final Runnable runnable) {
        try {
            cn.jiguang.aq.d.a("DELAY_TASK", new Runnable() { // from class: cn.jiguang.e.d.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        cn.jiguang.r.f.i("IdentityFileRecorder", "file task failed, " + th);
                    }
                }
            });
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityFileRecorder", "file task rejected, " + th);
        }
    }
}
