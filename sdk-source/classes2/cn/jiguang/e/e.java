package cn.jiguang.e;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import cn.jiguang.ar.s;
import java.io.File;
import java.io.FileInputStream;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class e {
    private static volatile Bundle e;
    private static long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static long f209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile long f210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f211i;
    private static final long b = new SecureRandom().nextLong() | 1;
    private static volatile long c = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
    static final Object a = new Object();
    private static final ConcurrentHashMap<String, String> d = new ConcurrentHashMap<>();

    public static final class a implements SharedPreferences.Editor {
        private final SharedPreferences.Editor a;
        private final b b;

        public a(SharedPreferences.Editor editor, b bVar) {
            this.a = editor;
            this.b = bVar;
        }

        private SharedPreferences.Editor a(String str, Object obj) {
            this.b.m.remove(str);
            this.b.l.put(str, obj);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.a.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.a.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.a.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            this.a.putBoolean(str, z);
            return a(str, Boolean.valueOf(z));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            this.a.putFloat(str, f);
            return a(str, Float.valueOf(f));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i2) {
            this.a.putInt(str, i2);
            return a(str, Integer.valueOf(i2));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j2) {
            this.a.putLong(str, j2);
            return a(str, Long.valueOf(j2));
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            this.a.putString(str, str2);
            return a(str, str2);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            this.a.putStringSet(str, set);
            return a(str, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.a.remove(str);
            this.b.l.remove(str);
            this.b.m.add(str);
            return this;
        }
    }

    public static class b {
        final String f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f214i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f215j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        String f216k;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final String f212g = a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final long f213h = System.currentTimeMillis();
        final Map<String, Object> l = new HashMap();
        final Set<String> m = new HashSet();

        public b(String str) {
            this.f = str;
        }

        private static String a() {
            try {
                return UUID.randomUUID().toString();
            } catch (Throwable unused) {
                return "t" + System.currentTimeMillis() + "-" + System.nanoTime();
            }
        }

        public void a(Context context) {
        }
    }

    public static long a(Context context) {
        return a(b(context, "uid_n"), 0L);
    }

    private static SharedPreferences.Editor b(Context context, SharedPreferences.Editor editor, b bVar) {
        long j2 = h(context).getLong("ver", 0L) + 1;
        bVar.f214i = j2;
        bVar.l.put("ver", Long.valueOf(j2));
        return editor.putLong("ver", j2);
    }

    public static String c(Context context) {
        return b(context, "pwd_n");
    }

    public static long d(Context context) {
        Context contextP = p(context);
        if (contextP == null) {
            return 0L;
        }
        return q(contextP) ? i(contextP).getLong("rid_time", 0L) : n(contextP).getLong("rid_time", 0L);
    }

    public static String e(Context context) {
        String strB = b(context, "device_id_n");
        return !TextUtils.isEmpty(strB) ? strB : cn.jiguang.ar.h.c(context);
    }

    public static boolean f(Context context) {
        return a(context) > 0 && !TextUtils.isEmpty(b(context));
    }

    public static void g(Context context) {
        Bundle bundleA;
        Context contextP = p(context);
        if (contextP == null || !q(contextP)) {
            return;
        }
        j(contextP);
        if (!h(contextP).contains("state")) {
            i(contextP);
            return;
        }
        synchronized (a) {
            bundleA = a(h(contextP));
        }
        b(contextP, bundleA);
    }

    public static SharedPreferences h(Context context) {
        return context.getSharedPreferences("cn.jiguang.cache.identity_", 0);
    }

    private static SharedPreferences i(Context context) {
        j(context);
        SharedPreferences sharedPreferencesH = h(context);
        if (!sharedPreferencesH.contains("state")) {
            a(context, sharedPreferencesH);
        }
        return sharedPreferencesH;
    }

    private static void j(Context context) {
        try {
            cn.jiguang.e.b.a(context);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "cold compare skipped, " + th);
        }
    }

    private static void k(Context context) {
        try {
            cn.jiguang.e.b.b(context);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "cold compare skipped, " + th);
        }
    }

    private static boolean l(Context context) {
        FileInputStream fileInputStream = null;
        try {
            File fileA = a(context, ".xml");
            if (!fileA.exists()) {
                cn.jiguang.r.f.i("IdentityStore", "verify: xml missing");
                return false;
            }
            FileInputStream fileInputStream2 = new FileInputStream(fileA);
            try {
                int iMin = (int) Math.min(fileA.length(), 65536L);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = fileInputStream2.read(bArr, i2, iMin - i2);
                    if (i3 < 0) {
                        break;
                    }
                    i2 += i3;
                }
                String str = new String(bArr, 0, i2, "UTF-8");
                String str2 = "name=\"ver\" value=\"" + h(context).getLong("ver", 0L) + "\"";
                boolean zContains = str.contains(str2);
                if (!zContains) {
                    cn.jiguang.r.f.i("IdentityStore", "verify: " + str2 + " not on disk, len=" + i2);
                }
                try {
                    fileInputStream2.close();
                } catch (Throwable unused) {
                }
                return zContains;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                try {
                    cn.jiguang.r.f.i("IdentityStore", "verify failed, " + th.getMessage());
                    return false;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static JSONObject m(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            File fileA = a(context, ".xml");
            jSONObject.put("sz", fileA.exists() ? fileA.length() : -1L);
            jSONObject.put("bak", a(context, ".xml.bak").exists() ? 1 : 0);
            jSONObject.put("intr", Thread.currentThread().isInterrupted() ? 1 : 0);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "collect diag failed, " + th.getMessage());
        }
        return jSONObject;
    }

    private static Bundle n(Context context) {
        Bundle bundleA = e;
        if (bundleA == null) {
            synchronized (a) {
                try {
                    bundleA = e;
                    if (bundleA == null) {
                        SharedPreferences sharedPreferencesH = h(context);
                        bundleA = sharedPreferencesH.contains("state") ? a(sharedPreferencesH) : f.a(context);
                        if (bundleA == null) {
                            bundleA = new Bundle();
                        } else {
                            e = bundleA;
                            f = 0L;
                            f209g = bundleA.getLong("ver", 0L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        o(context);
        return bundleA;
    }

    private static void o(Context context) {
        if (cn.jiguang.ar.a.b(context)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = f210h;
            if (j2 == 0 || jElapsedRealtime - j2 >= c) {
                f210h = jElapsedRealtime;
                try {
                    cn.jiguang.q.g.a().b();
                } catch (Throwable th) {
                    cn.jiguang.r.f.i("IdentityStore", "request sync failed, " + th.getMessage());
                }
            }
        }
    }

    private static Context p(Context context) {
        if (context == null) {
            return cn.jiguang.ar.d.a();
        }
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    private static boolean q(Context context) {
        try {
            return cn.jiguang.q.d.b(context);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static long a(String str, long j2) {
        try {
            return TextUtils.isEmpty(str) ? j2 : Long.parseLong(str);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public static String b(Context context) {
        return b(context, "rid_n");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0160  */
    /* JADX WARN: Code duplicated, block: B:43:0x0164  */
    private static boolean c(Context context, SharedPreferences.Editor editor, b bVar) {
        String string;
        boolean zCommit;
        String str;
        int i2;
        boolean z;
        String str2;
        long jElapsedRealtime;
        String str3;
        String str4;
        String str5 = bVar.f;
        JSONObject jSONObjectM = m(context);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        try {
            zCommit = editor.commit();
            string = null;
            while (true) {
                if (!zCommit || f211i || l(context)) {
                    z = zCommit;
                    str2 = null;
                    break;
                }
                if (i2 >= 2) {
                    if (jSONObjectM.optLong("sz", -1L) < 0 && !a(context, ".xml").exists()) {
                        f211i = true;
                        cn.jiguang.r.f.i("IdentityStore", str5 + " xml never appeared, treat as non-file SharedPreferences, skip verify from now on");
                        str2 = "nofile";
                        z = zCommit;
                        break;
                    }
                    string = "verify failed after " + i2 + " rewrites";
                    str = "retry";
                    z = false;
                    str2 = null;
                    break;
                }
                i2++;
                cn.jiguang.r.f.i("IdentityStore", str5 + " verify mismatch, rewrite #" + i2);
                try {
                    zCommit = b(context, h(context).edit(), bVar).commit();
                    string = "rewrite #" + i2 + " commit=false";
                } catch (Throwable th) {
                    string = "rewrite #" + i2 + " " + th;
                    zCommit = false;
                }
                if (!zCommit) {
                    str = "retry";
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("IdentityStore", str5 + " failed, " + th2.getMessage());
            string = th2.toString();
            zCommit = false;
        }
        cn.jiguang.r.f.c("IdentityStore", str5 + ", ok=" + zCommit);
        str = "commit";
        i2 = 0;
        if (z) {
            f.c(context);
            if (str2 == null && i2 > 0) {
                str2 = "repaired by rewrite #" + i2;
            }
            if (str2 != null) {
                a(context, bVar, jSONObjectM);
                jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                str3 = "verify";
                str4 = str2;
            }
            bVar.f215j = z;
            if (z) {
                if (str2 != null) {
                    str = "verify";
                } else {
                    str = "ok";
                }
            }
            bVar.f216k = str;
            return z;
        }
        a(context, bVar, jSONObjectM);
        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        str3 = str;
        str4 = string;
        a(context, str3, str5, str4, jElapsedRealtime, jSONObjectM);
        bVar.f215j = z;
        if (z) {
            if (str2 != null) {
                str = "verify";
            } else {
                str = "ok";
            }
        }
        bVar.f216k = str;
        return z;
    }

    private static SharedPreferences.Editor a(Context context, b bVar) {
        return new a(h(context).edit(), bVar);
    }

    private static String b(Context context, String str) {
        Context contextP = p(context);
        if (contextP == null) {
            return "";
        }
        return b(q(contextP) ? i(contextP).getString(str, "") : n(contextP).getString(str, ""));
    }

    private static boolean c(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (q(context)) {
            return true;
        }
        Throwable th = new Throwable();
        cn.jiguang.r.f.m("IdentityStore", ("identity write violation, op=" + str + ", cur process is not owner") + "\n" + Log.getStackTraceString(th));
        cn.jiguang.u.b.a(context, str, th);
        return false;
    }

    private static Bundle a(SharedPreferences sharedPreferences) {
        Bundle bundle = new Bundle();
        bundle.putInt("state", sharedPreferences.getInt("state", 1));
        bundle.putString("uid_n", sharedPreferences.getString("uid_n", ""));
        bundle.putString("pwd_n", sharedPreferences.getString("pwd_n", ""));
        bundle.putString("rid_n", sharedPreferences.getString("rid_n", ""));
        bundle.putLong("rid_time", sharedPreferences.getLong("rid_time", 0L));
        bundle.putString("device_id_n", sharedPreferences.getString("device_id_n", ""));
        bundle.putLong("ver", sharedPreferences.getLong("ver", 0L));
        bundle.putLong("owner_token", b);
        return bundle;
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ConcurrentHashMap<String, String> concurrentHashMap = d;
        String str2 = concurrentHashMap.get(str);
        if (str2 != null) {
            return str2;
        }
        String strB = s.b(str, cn.jiguang.a.a.f4j);
        String str3 = strB != null ? strB : "";
        concurrentHashMap.put(str, str3);
        return str3;
    }

    public static File a(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), "cn.jiguang.cache.identity_" + str);
    }

    private static void b(Context context, Bundle bundle) {
        try {
            String strA = cn.jiguang.ar.a.a(context);
            if (strA != null && !strA.equals(context.getPackageName())) {
                cn.jiguang.q.g.a().a("identitySync", bundle);
                cn.jiguang.r.f.c("IdentityStore", "identity pushed to main process");
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "push identity failed, " + th.getMessage());
        }
    }

    public static String a(String str) {
        String strA;
        return (TextUtils.isEmpty(str) || (strA = s.a(str, cn.jiguang.a.a.f4j)) == null) ? "" : strA;
    }

    private static void a(Context context, SharedPreferences sharedPreferences) {
        synchronized (a) {
            try {
                if (sharedPreferences.contains("state")) {
                    return;
                }
                Bundle bundleA = f.a(context);
                if (bundleA == null) {
                    return;
                }
                k(context);
                b bVar = new b("migrate");
                c(context, b(context, a(context, bVar), bVar).putInt("state", bundleA.getInt("state")).putString("uid_n", bundleA.getString("uid_n", "")).putString("pwd_n", bundleA.getString("pwd_n", "")).putString("rid_n", bundleA.getString("rid_n", "")).putLong("rid_time", bundleA.getLong("rid_time", 0L)).putString("device_id_n", bundleA.getString("device_id_n", "")), bVar);
                b(context, a(sharedPreferences));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4 */
    private static void a(Context context, b bVar, JSONObject jSONObject) {
        try {
            jSONObject.put("eid", bVar.f212g);
            jSONObject.put("event_time", bVar.f213h);
            jSONObject.put("exp_ver", bVar.f214i);
            Map<String, ?> all = h(context).getAll();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : bVar.l.entrySet()) {
                Object value = entry.getValue();
                Object obj = all.get(entry.getKey());
                jSONObject2.put(entry.getKey(), obj == null ? -1 : (value == null || value.getClass() != obj.getClass()) ? 4 : value.equals(obj));
            }
            for (String str : bVar.m) {
                jSONObject2.put(str, all.containsKey(str) ? 3 : 2);
            }
            jSONObject.put("api", jSONObject2);
            Object obj2 = all.get("ver");
            jSONObject.put("api_ver", obj2 instanceof Long ? ((Long) obj2).longValue() : -1L);
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "api compare failed, " + th.getMessage());
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private static void a(Context context, String str, String str2, String str3, long j2, JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("sz", -1L);
        jSONObject.remove("sz");
        try {
            File parentFile = a(context, ".xml").getParentFile();
            jSONObject.put("cost", j2);
            jSONObject.put("free", new File(context.getApplicationInfo().dataDir).getUsableSpace());
            int i2 = 1;
            if (!parentFile.exists()) {
                i2 = 0;
            } else if (parentFile.canWrite()) {
                i2 = 2;
            }
            jSONObject.put("dir", i2);
            jSONObject.put("legacy", f.b(context) ? 1 : 0);
            jSONObject.put("spc", h(context).getClass().getName());
        } catch (Throwable th) {
            cn.jiguang.r.f.i("IdentityStore", "collect diag failed, " + th.getMessage());
        }
        cn.jiguang.u.c.a(context, "identity_sp", "publish", str, jOptLong, str3, str2, jSONObject);
    }

    public static boolean a(int i2, long j2, String str, String str2) {
        if (i2 == 3) {
            return (j2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? false : true;
        }
        return i2 == 2 || i2 == 4 || i2 == 5;
    }

    public static boolean a(Context context, final long j2, final String str, final String str2, final String str3) {
        Context contextP = p(context);
        if (!c(contextP, "commitRegister")) {
            return false;
        }
        if (j2 <= 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            cn.jiguang.r.f.i("IdentityStore", "commitRegister reject, incomplete credential");
            return false;
        }
        String strA = a(String.valueOf(j2));
        String strA2 = a(str);
        String strA3 = a(str2);
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strA3)) {
            cn.jiguang.r.f.m("IdentityStore", "commitRegister reject, encrypt failed");
            a(contextP, "encode", "commitRegister", null, -1L, m(contextP));
            return false;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = new b("commitRegister") { // from class: cn.jiguang.e.e.1
            @Override // cn.jiguang.e.e.b
            public void a(Context context2) {
                d.a(context2, this, j2, str, str2, str3, jCurrentTimeMillis);
            }
        };
        SharedPreferences.Editor editorPutLong = a(contextP, bVar).putInt("state", 3).putString("uid_n", strA).putString("pwd_n", strA2).putString("rid_n", strA3).putLong("rid_time", jCurrentTimeMillis);
        if (!TextUtils.isEmpty(str3)) {
            String strA4 = a(str3);
            if (TextUtils.isEmpty(strA4)) {
                cn.jiguang.r.f.m("IdentityStore", "commitRegister deviceId encrypt failed, keep existing");
                a(contextP, "encode", "commitRegister.deviceId", null, -1L, m(contextP));
            } else {
                editorPutLong.putString("device_id_n", strA4);
            }
        }
        return a(contextP, editorPutLong, bVar);
    }

    private static boolean a(Context context, SharedPreferences.Editor editor, b bVar) {
        boolean zC;
        Bundle bundleA;
        synchronized (a) {
            k(context);
            zC = c(context, b(context, editor, bVar), bVar);
            try {
                bVar.a(context);
            } catch (Throwable th) {
                cn.jiguang.r.f.i("IdentityStore", "record file skipped, " + th.getMessage());
            }
            bundleA = a(h(context));
        }
        b(context, bundleA);
        return zC;
    }

    public static boolean a(Context context, Bundle bundle) {
        try {
            Context contextP = p(context);
            if (contextP != null && bundle != null && bundle.containsKey("state") && !q(contextP)) {
                int i2 = bundle.getInt("state");
                if (!a(i2, a(b(bundle.getString("uid_n")), 0L), b(bundle.getString("pwd_n")), b(bundle.getString("rid_n")))) {
                    cn.jiguang.r.f.i("IdentityStore", "sync reject, state=" + i2);
                    return false;
                }
                long j2 = bundle.getLong("ver", 0L);
                long j3 = bundle.getLong("owner_token", 0L);
                synchronized (a) {
                    try {
                        if (e != null && j3 == f && j2 < f209g) {
                            cn.jiguang.r.f.i("IdentityStore", "sync stale, ver=" + j2 + " < " + f209g);
                            return false;
                        }
                        e = new Bundle(bundle);
                        f = j3;
                        f209g = j2;
                        f210h = SystemClock.elapsedRealtime();
                        cn.jiguang.r.f.c("IdentityStore", "identity synced, state=" + i2 + ", ver=" + j2);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return false;
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("IdentityStore", "apply sync failed, " + th2.getMessage());
            return false;
        }
    }

    public static boolean a(Context context, final boolean z) {
        Context contextP = p(context);
        String str = "commitClear";
        if (!c(contextP, "commitClear")) {
            return false;
        }
        b bVar = new b(str) { // from class: cn.jiguang.e.e.2
            @Override // cn.jiguang.e.e.b
            public void a(Context context2) {
                d.a(context2, this, z);
            }
        };
        SharedPreferences.Editor editorRemove = a(contextP, bVar).putInt("state", 4).remove("uid_n").remove("pwd_n").remove("rid_n").remove("rid_time");
        if (z) {
            editorRemove.remove("device_id_n");
        }
        return a(contextP, editorRemove, bVar);
    }
}
