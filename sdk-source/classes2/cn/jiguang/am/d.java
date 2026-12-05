package cn.jiguang.am;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.ar.j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.sdk.AppLovinMediationProvider;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d extends cn.jiguang.am.b {
    private boolean c;
    private boolean d;
    private long e;
    private long f;

    public static class a extends cn.jiguang.am.b.a {
        private long a;
        private long b;
        private long c;

        private a() {
        }

        public void d(long j2) {
            this.a = j2;
        }

        public void e(long j2) {
            this.b = j2;
        }

        public long f() {
            return this.a;
        }

        public long g() {
            return this.b;
        }

        public long h() {
            return this.c;
        }

        public void f(long j2) {
            this.c = j2;
        }
    }

    public static class b extends cn.jiguang.am.b.C0014b {
        private long a;
        private long b;
        private long c;

        private b() {
        }

        public void d(long j2) {
            this.a = j2;
        }

        public long e() {
            return this.a;
        }

        public long f() {
            return this.b;
        }

        public long g() {
            return this.c;
        }

        public void e(long j2) {
            this.b = j2;
        }

        public void f(long j2) {
            this.c = j2;
        }
    }

    public d(Context context, long j2) {
        super(context, "TCP_INIT_TIME", "t_init.catch.", j2);
        this.c = false;
        this.d = false;
        this.e = 0L;
        this.f = 0L;
    }

    @Override // cn.jiguang.am.b
    public long a(long j2) {
        synchronized (this) {
            try {
                if (this.d) {
                    cn.jiguang.r.f.i("TCPInitMoniter", "Already completed one pair, ignoring new start (only one pair per app lifecycle)");
                    return 0L;
                }
                if (this.c) {
                    cn.jiguang.r.f.i("TCPInitMoniter", "Previous start not ended, ignoring new start");
                    return 0L;
                }
                this.e = j2;
                this.c = true;
                this.f = 0L;
                return 1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.am.b
    public long b(long j2) {
        return a(j2, true);
    }

    @Override // cn.jiguang.am.b
    public void c(long j2) {
        a(j2, 0L);
    }

    @Override // cn.jiguang.am.b
    public long d() {
        cn.jiguang.r.f.i("TCPInitMoniter", "TCPInitMoniter.start() requires startTime parameter, use start(long startTime) instead");
        return 0L;
    }

    @Override // cn.jiguang.am.b
    public boolean j() {
        String str;
        String str2 = ((cn.jiguang.am.b) this).a;
        if (str2 == null || str2.isEmpty()) {
            cn.jiguang.r.f.i("TCPInitMoniter", "fileName is null or empty, cannot load");
            return false;
        }
        try {
            JSONObject jSONObjectA = j.a(((cn.jiguang.am.b) this).a);
            if (jSONObjectA == null) {
                cn.jiguang.r.f.c("TCPInitMoniter", "No data found in file: " + ((cn.jiguang.am.b) this).a);
                return false;
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                cn.jiguang.r.f.i("TCPInitMoniter", "No 'extra' field found in file: " + ((cn.jiguang.am.b) this).a);
                return false;
            }
            a(jSONObjectOptJSONObject.optInt("c", 0));
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(CmcdData.Factory.STREAMING_FORMAT_SS);
            if (jSONObjectOptJSONObject2 != null) {
                b bVar = new b();
                bVar.a(jSONObjectOptJSONObject2.optInt("c", 0));
                str = "TCPInitMoniter";
                try {
                    bVar.a(jSONObjectOptJSONObject2.optLong("avg", 0L));
                    bVar.b(jSONObjectOptJSONObject2.optLong("min", 0L));
                    bVar.c(jSONObjectOptJSONObject2.optLong(AppLovinMediationProvider.MAX, 0L));
                    bVar.d(jSONObjectOptJSONObject2.optLong("n_n_avg", 0L));
                    bVar.e(jSONObjectOptJSONObject2.optLong("n_n_min", 0L));
                    bVar.f(jSONObjectOptJSONObject2.optLong("n_n_max", 0L));
                    a(bVar);
                } catch (Throwable th) {
                    th = th;
                    cn.jiguang.r.f.b(str, "Exception while loading monitor data: " + th.getMessage(), th);
                    return false;
                }
            } else {
                str = "TCPInitMoniter";
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("f");
            if (jSONObjectOptJSONObject3 != null) {
                a aVar = new a();
                aVar.a(jSONObjectOptJSONObject3.optInt("c", 0));
                aVar.a(jSONObjectOptJSONObject3.optLong("avg", 0L));
                aVar.b(jSONObjectOptJSONObject3.optLong("min", 0L));
                aVar.c(jSONObjectOptJSONObject3.optLong(AppLovinMediationProvider.MAX, 0L));
                aVar.d(jSONObjectOptJSONObject3.optLong("n_n_avg", 0L));
                aVar.e(jSONObjectOptJSONObject3.optLong("n_n_min", 0L));
                aVar.f(jSONObjectOptJSONObject3.optLong("n_n_max", 0L));
                String strOptString = jSONObjectOptJSONObject3.optString("t", "");
                if (strOptString != null && !strOptString.isEmpty()) {
                    aVar.a(a(strOptString));
                }
                a(aVar);
            }
            cn.jiguang.r.f.c(str, "Successfully loaded monitor data from file: " + ((cn.jiguang.am.b) this).a);
            return true;
        } catch (Throwable th2) {
            th = th2;
            str = "TCPInitMoniter";
        }
    }

    @Override // cn.jiguang.am.b
    public long a(long j2, int i2, String str) {
        return a(j2, false, i2);
    }

    public void d(long j2) {
        synchronized (this) {
            try {
                if (this.c && !this.d) {
                    if (j2 >= 0) {
                        this.f += j2;
                        return;
                    }
                    cn.jiguang.r.f.i("TCPInitMoniter", "Network time cannot be negative: " + j2);
                    return;
                }
                cn.jiguang.r.f.i("TCPInitMoniter", "Cannot add network time: not in active state");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long a(long j2, boolean z) {
        return a(j2, z, 0);
    }

    private long a(long j2, boolean z, int i2) {
        synchronized (this) {
            try {
                if (!this.c) {
                    cn.jiguang.r.f.i("TCPInitMoniter", "Cannot end: not started yet");
                    return 0L;
                }
                if (this.d) {
                    cn.jiguang.r.f.i("TCPInitMoniter", "Cannot end: already completed once");
                    return 0L;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
                long j3 = jCurrentTimeMillis - this.f;
                cn.jiguang.r.f.i("TCPInitMoniter", "endInit nonNetworkTime:" + j3);
                if (z) {
                    a(jCurrentTimeMillis, j3);
                } else {
                    a(jCurrentTimeMillis, i2, j3);
                }
                this.d = true;
                this.c = false;
                this.e = 0L;
                this.f = 0L;
                h();
                return jCurrentTimeMillis;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // cn.jiguang.am.b, cn.jiguang.ai.a
    public JSONObject a() {
        if (e() <= 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("c", e());
            if (f() != null && (f() instanceof b)) {
                b bVar = (b) f();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("c", bVar.a());
                jSONObject2.put("avg", bVar.b());
                jSONObject2.put("min", bVar.c());
                jSONObject2.put(AppLovinMediationProvider.MAX, bVar.d());
                jSONObject2.put("n_n_avg", bVar.e());
                jSONObject2.put("n_n_min", bVar.f());
                jSONObject2.put("n_n_max", bVar.g());
                jSONObject.put(CmcdData.Factory.STREAMING_FORMAT_SS, jSONObject2);
            }
            if (g() != null && (g() instanceof a)) {
                a aVar = (a) g();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("c", aVar.a());
                jSONObject3.put("avg", aVar.b());
                jSONObject3.put("min", aVar.c());
                jSONObject3.put(AppLovinMediationProvider.MAX, aVar.d());
                jSONObject3.put("n_n_avg", aVar.f());
                jSONObject3.put("n_n_min", aVar.g());
                jSONObject3.put("n_n_max", aVar.h());
                if (aVar.e() != null && !aVar.e().isEmpty()) {
                    jSONObject3.put("t", a(aVar.e()));
                }
                jSONObject.put("f", jSONObject3);
            }
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.r.f.i("TCPInitMoniter", "build getExtraJson data failed, " + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.am.b
    public void a(long j2, int i2) {
        a(j2, i2, 0L);
    }

    public void a(long j2, int i2, long j3) {
        synchronized (this.b) {
            try {
                a(e() + 1);
                a aVar = (a) g();
                if (aVar == null) {
                    aVar = new a();
                    a(aVar);
                }
                int iA = aVar.a() + 1;
                aVar.a(iA);
                long jB = aVar.b();
                long j4 = iA;
                aVar.a(jB + ((j2 - jB) / j4));
                if (iA == 1 || j2 < aVar.c()) {
                    aVar.b(j2);
                }
                if (iA == 1 || j2 > aVar.d()) {
                    aVar.c(j2);
                }
                aVar.a(String.valueOf(i2));
                long jF = aVar.f();
                aVar.d(jF + ((j3 - jF) / j4));
                if (iA == 1 || j3 < aVar.g()) {
                    aVar.e(j3);
                }
                if (iA == 1 || j3 > aVar.h()) {
                    aVar.f(j3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(long j2, long j3) {
        synchronized (this.b) {
            try {
                a(e() + 1);
                b bVar = (b) f();
                if (bVar == null) {
                    bVar = new b();
                    a(bVar);
                }
                int iA = bVar.a() + 1;
                bVar.a(iA);
                long jB = bVar.b();
                long j4 = iA;
                bVar.a(jB + ((j2 - jB) / j4));
                if (iA == 1 || j2 < bVar.c()) {
                    bVar.b(j2);
                }
                if (iA == 1 || j2 > bVar.d()) {
                    bVar.c(j2);
                }
                long jE = bVar.e();
                bVar.d(jE + ((j3 - jE) / j4));
                if (iA == 1 || j3 < bVar.f()) {
                    bVar.e(j3);
                }
                if (iA == 1 || j3 > bVar.g()) {
                    bVar.f(j3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
