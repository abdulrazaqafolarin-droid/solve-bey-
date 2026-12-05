package cn.jiguang.am;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.ar.j;
import cn.jiguang.ar.l;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends cn.jiguang.ai.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<Long, Long> f53g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f54h = 0;
    protected String a;
    protected final Object b;
    private int c;
    private C0014b d;
    private a e;
    private String f;

    public static class a {
        private int a;
        private long b;
        private long c;
        private long d;
        private Map<String, Integer> e = new HashMap();

        public int a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }

        public long d() {
            return this.d;
        }

        public Map<String, Integer> e() {
            return this.e;
        }

        public void b(long j2) {
            this.c = j2;
        }

        public void c(long j2) {
            this.d = j2;
        }

        public void a(int i2) {
            this.a = i2;
        }

        public void a(long j2) {
            this.b = j2;
        }

        public void a(String str) {
            if (this.e == null) {
                this.e = new HashMap();
            }
            Integer num = this.e.get(str);
            if (num == null) {
                num = 0;
            }
            this.e.put(str, Integer.valueOf(num.intValue() + 1));
        }

        public void a(Map<String, Integer> map) {
            this.e = map != null ? new HashMap(map) : new HashMap();
        }
    }

    /* JADX INFO: renamed from: cn.jiguang.am.b$b, reason: collision with other inner class name */
    public static class C0014b {
        private int a;
        private long b;
        private long c;
        private long d;

        public int a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }

        public long d() {
            return this.d;
        }

        public void b(long j2) {
            this.c = j2;
        }

        public void c(long j2) {
            this.d = j2;
        }

        public void a(int i2) {
            this.a = i2;
        }

        public void a(long j2) {
            this.b = j2;
        }
    }

    public b(Context context, String str, String str2, long j2) {
        super(context, str);
        this.b = new Object();
        if (j2 > 0) {
            this.a = j2 + "_" + str2;
        } else {
            this.a = str2;
        }
        this.f = "tcp_save_" + this.a + "_" + System.identityHashCode(this);
    }

    private static void m() {
        final l lVarA = l.a();
        if (lVarA.b("tcp_start_time_map_cleanup")) {
            lVarA.a("tcp_start_time_map_cleanup");
        }
        lVarA.a("tcp_start_time_map_cleanup", new Runnable() { // from class: cn.jiguang.am.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.o();
                synchronized (b.f53g) {
                    try {
                        if (b.f53g.isEmpty()) {
                            cn.jiguang.r.f.c("TCPBaseMoniter", "startTimeMap is empty, cleanup task will stop");
                        } else {
                            lVarA.a("tcp_start_time_map_cleanup", this, 300000L);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 300000L);
        cn.jiguang.r.f.c("TCPBaseMoniter", "Started cleanup task for startTimeMap");
    }

    private static void n() {
        l lVarA = l.a();
        if (lVarA.b("tcp_start_time_map_cleanup")) {
            lVarA.a("tcp_start_time_map_cleanup");
            cn.jiguang.r.f.c("TCPBaseMoniter", "Stopped cleanup task for startTimeMap");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<Long, Long> map = f53g;
        synchronized (map) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                Iterator<Map.Entry<Long, Long>> it = map.entrySet().iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry<Long, Long> next = it.next();
                    long jLongValue = jCurrentTimeMillis - next.getValue().longValue();
                    if (jLongValue > 600000) {
                        it.remove();
                        i2++;
                        cn.jiguang.r.f.c("TCPBaseMoniter", "Cleaned expired startTime entry: id=" + next.getKey() + ", elapsed=" + jLongValue + "ms");
                    }
                }
                if (i2 > 0) {
                    cn.jiguang.r.f.c("TCPBaseMoniter", "Cleaned " + i2 + " expired startTime entries");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long a(long j2) {
        cn.jiguang.r.f.i("TCPBaseMoniter", "start(long startTime) is not supported for this monitor type");
        return 0L;
    }

    public long b(long j2) {
        Long lRemove;
        boolean zIsEmpty;
        if (j2 <= 0) {
            cn.jiguang.r.f.c("TCPBaseMoniter", "id is invalid, cannot end");
            return 0L;
        }
        Map<Long, Long> map = f53g;
        synchronized (map) {
            lRemove = map.remove(Long.valueOf(j2));
            zIsEmpty = map.isEmpty();
        }
        if (zIsEmpty) {
            n();
        }
        if (lRemove != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            c(jCurrentTimeMillis);
            h();
            return jCurrentTimeMillis;
        }
        cn.jiguang.r.f.i("TCPBaseMoniter", "start time not found for id: " + j2);
        return 0L;
    }

    public void c(long j2) {
        synchronized (this.b) {
            try {
                this.c++;
                if (this.d == null) {
                    this.d = new C0014b();
                }
                int i2 = this.d.a + 1;
                this.d.a = i2;
                long j3 = this.d.b;
                this.d.b = j3 + ((j2 - j3) / ((long) i2));
                if (i2 == 1 || j2 < this.d.c) {
                    this.d.c = j2;
                }
                if (i2 == 1 || j2 > this.d.d) {
                    this.d.d = j2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long d() {
        long j2;
        Map<Long, Long> map = f53g;
        synchronized (map) {
            try {
                j2 = f54h + 1;
                f54h = j2;
                map.put(Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                if (map.size() == 1) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }

    public int e() {
        return this.c;
    }

    public C0014b f() {
        return this.d;
    }

    public a g() {
        return this.e;
    }

    public boolean h() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.r.f.i("TCPBaseMoniter", "fileName is null or empty, cannot save");
            return false;
        }
        l lVarA = l.a();
        if (lVarA.b(this.f)) {
            lVarA.a(this.f);
            cn.jiguang.r.f.c("TCPBaseMoniter", "Cancelled existing save task for: " + this.a);
        }
        lVarA.a(this.f, new Runnable() { // from class: cn.jiguang.am.b.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObjectB = b.this.b();
                    if (jSONObjectB == null) {
                        cn.jiguang.r.f.i("TCPBaseMoniter", "toJson() returned null, cannot save");
                        return;
                    }
                    if (j.a(b.this.a, jSONObjectB)) {
                        cn.jiguang.r.f.c("TCPBaseMoniter", "Successfully saved monitor data to file: " + b.this.a);
                        return;
                    }
                    cn.jiguang.r.f.i("TCPBaseMoniter", "Failed to save monitor data to file: " + b.this.a);
                } catch (Throwable th) {
                    cn.jiguang.r.f.b("TCPBaseMoniter", "Exception while saving monitor data: " + th.getMessage(), th);
                }
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        cn.jiguang.r.f.c("TCPBaseMoniter", "Scheduled save task for: " + this.a + " (delay 2s)");
        return true;
    }

    public boolean i() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.r.f.i("TCPBaseMoniter", "fileName is null or empty, cannot delete");
            return false;
        }
        try {
            boolean zD = j.d(this.a);
            if (zD) {
                cn.jiguang.r.f.c("TCPBaseMoniter", "Successfully deleted monitor data file: " + this.a);
            } else {
                cn.jiguang.r.f.i("TCPBaseMoniter", "Failed to delete monitor data file: " + this.a);
            }
            return zD;
        } catch (Throwable th) {
            cn.jiguang.r.f.b("TCPBaseMoniter", "Exception while deleting monitor data file: " + th.getMessage(), th);
            return false;
        }
    }

    public boolean j() {
        String str = this.a;
        if (str == null || str.isEmpty()) {
            cn.jiguang.r.f.i("TCPBaseMoniter", "fileName is null or empty, cannot load");
            return false;
        }
        try {
            JSONObject jSONObjectA = j.a(this.a);
            if (jSONObjectA == null) {
                cn.jiguang.r.f.c("TCPBaseMoniter", "No data found in file: " + this.a);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.r.f.i("TCPBaseMoniter", "No 'extra' field found in file: " + this.a);
                return false;
            }
            this.c = jSONObjectOptJSONObject.optInt("c", 0);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(CmcdData.Factory.STREAMING_FORMAT_SS);
            if (jSONObjectOptJSONObject2 != null) {
                C0014b c0014b = new C0014b();
                this.d = c0014b;
                c0014b.a = jSONObjectOptJSONObject2.optInt("c", 0);
                this.d.b = jSONObjectOptJSONObject2.optLong("n_avg", 0L);
                this.d.c = jSONObjectOptJSONObject2.optLong("n_min", 0L);
                this.d.d = jSONObjectOptJSONObject2.optLong("n_max", 0L);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("f");
            if (jSONObjectOptJSONObject3 != null) {
                a aVar = new a();
                this.e = aVar;
                aVar.a = jSONObjectOptJSONObject3.optInt("c", 0);
                this.e.b = jSONObjectOptJSONObject3.optLong("n_avg", 0L);
                this.e.c = jSONObjectOptJSONObject3.optLong("n_min", 0L);
                this.e.d = jSONObjectOptJSONObject3.optLong("n_max", 0L);
                String strOptString = jSONObjectOptJSONObject3.optString("t", "");
                if (strOptString == null || strOptString.isEmpty()) {
                    this.e.e = new HashMap();
                } else {
                    this.e.e = a(strOptString);
                }
            }
            cn.jiguang.r.f.c("TCPBaseMoniter", "Successfully loaded monitor data from file: " + this.a);
            return true;
        } catch (Throwable th) {
            cn.jiguang.r.f.b("TCPBaseMoniter", "Exception while loading monitor data: " + th.getMessage(), th);
            return false;
        }
    }

    public long a(long j2, int i2, String str) {
        Long lRemove;
        boolean zIsEmpty;
        if (j2 <= 0) {
            cn.jiguang.r.f.c("TCPBaseMoniter", "id is invalid, cannot end");
            return 0L;
        }
        Map<Long, Long> map = f53g;
        synchronized (map) {
            lRemove = map.remove(Long.valueOf(j2));
            zIsEmpty = map.isEmpty();
        }
        if (zIsEmpty) {
            n();
        }
        if (lRemove != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
            a(jCurrentTimeMillis, i2);
            h();
            return jCurrentTimeMillis;
        }
        cn.jiguang.r.f.i("TCPBaseMoniter", "start time not found for id: " + j2);
        return 0L;
    }

    public String a(Map<String, Integer> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (!z) {
                sb.append("|");
            }
            sb.append(entry.getKey());
            sb.append(":");
            sb.append(entry.getValue());
            z = false;
        }
        return sb.toString();
    }

    public Map<String, Integer> a(String str) {
        HashMap map = new HashMap();
        if (str != null && !str.isEmpty()) {
            try {
                for (String str2 : str.split("\\|")) {
                    if (str2 != null && !str2.isEmpty()) {
                        String[] strArrSplit = str2.split(":");
                        if (strArrSplit.length == 2) {
                            String str3 = strArrSplit[0];
                            try {
                                map.put(str3, Integer.valueOf(Integer.parseInt(strArrSplit[1])));
                            } catch (NumberFormatException unused) {
                                cn.jiguang.r.f.i("TCPBaseMoniter", "Failed to parse count for code: " + str3);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.r.f.b("TCPBaseMoniter", "Failed to parse types string: " + str, th);
            }
        }
        return map;
    }

    @Override // cn.jiguang.ai.a
    public JSONObject a() {
        if (this.c <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c", this.c);
            if (this.d != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("c", this.d.a);
                jSONObject2.put("n_avg", this.d.b);
                jSONObject2.put("n_min", this.d.c);
                jSONObject2.put("n_max", this.d.d);
                jSONObject.put(CmcdData.Factory.STREAMING_FORMAT_SS, jSONObject2);
            }
            if (this.e != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("c", this.e.a);
                jSONObject3.put("n_avg", this.e.b);
                jSONObject3.put("n_min", this.e.c);
                jSONObject3.put("n_max", this.e.d);
                if (this.e.e != null && !this.e.e.isEmpty()) {
                    jSONObject3.put("t", a(this.e.e));
                }
                jSONObject.put("f", jSONObject3);
            }
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.r.f.i("TCPBaseMoniter", "build getExtraJson data failed, " + e.getMessage());
            return null;
        }
    }

    public void a(int i2) {
        this.c = i2;
    }

    public void a(long j2, int i2) {
        synchronized (this.b) {
            try {
                this.c++;
                if (this.e == null) {
                    this.e = new a();
                }
                int i3 = this.e.a + 1;
                this.e.a = i3;
                long j3 = this.e.b;
                this.e.b = j3 + ((j2 - j3) / ((long) i3));
                if (i3 == 1 || j2 < this.e.c) {
                    this.e.c = j2;
                }
                if (i3 == 1 || j2 > this.e.d) {
                    this.e.d = j2;
                }
                this.e.a(String.valueOf(i2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    public void a(C0014b c0014b) {
        this.d = c0014b;
    }
}
