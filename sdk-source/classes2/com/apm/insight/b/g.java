package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.apm.insight.runtime.p;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LooperDispatchMonitor.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class g {
    private static int r = 2;
    private c a;
    private int b;
    private volatile int c;
    private int d;
    private int e;
    private f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f668k;
    private String l;
    private com.apm.insight.b.e m;
    private volatile boolean n;
    private boolean o;
    private final p p;
    private volatile boolean q;
    private Runnable s;

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class a {
        long a;
        long b;
        long c;
        boolean d;
        int e;
        StackTraceElement[] f;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class b {
        a a;
        private int b;

        public final void a(a aVar) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public interface c {
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class d {
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class e {
        public long a;
        long b;
        long c;
        int d;
        int e;
        long f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f669g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f670h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f671i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f672j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private d f673k;

        public final JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(JThirdPlatFormInterface.KEY_MSG, g.a(this.f670h));
                jSONObject.put("cpuDuration", this.f669g);
                jSONObject.put("duration", this.f);
                jSONObject.put("type", this.d);
                jSONObject.put("count", this.e);
                jSONObject.put("messageCount", this.e);
                jSONObject.put("lastDuration", this.b - this.c);
                jSONObject.put(TtmlNode.START, this.a);
                jSONObject.put(TtmlNode.END, this.b);
                jSONObject.put("block_uuid", (Object) null);
                jSONObject.put("sblock_uuid", (Object) null);
                jSONObject.put("belong_frame", false);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        public final void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1L;
            this.f670h = null;
            this.f672j = null;
            this.f673k = null;
            this.f671i = null;
        }
    }

    public g() {
        this((byte) 0);
    }

    public static /* synthetic */ b c() {
        return null;
    }

    public static /* synthetic */ p e() {
        return null;
    }

    private g(byte b2) {
        this.b = 0;
        this.c = 0;
        this.d = 100;
        this.e = 200;
        this.f664g = -1L;
        this.f665h = -1L;
        this.f666i = -1;
        this.f667j = -1L;
        this.n = false;
        this.o = false;
        this.q = false;
        this.s = new Runnable() { // from class: com.apm.insight.b.g.2
            private long b;
            private long a = 0;
            private int c = -1;
            private int d = 0;
            private int e = 0;

            @Override // java.lang.Runnable
            public final void run() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (g.c().a != null) {
                    throw null;
                }
                a aVar = new a((byte) 0);
                if (this.c == g.this.c) {
                    this.d++;
                } else {
                    this.d = 0;
                    this.e = 0;
                    this.b = jUptimeMillis;
                }
                this.c = g.this.c;
                int i2 = this.d;
                if (i2 > 0 && i2 - this.e >= g.r && this.a != 0 && jUptimeMillis - this.b > 700 && g.this.q) {
                    aVar.f = Looper.getMainLooper().getThread().getStackTrace();
                    this.e = this.d;
                }
                aVar.d = g.this.q;
                aVar.c = (jUptimeMillis - this.a) - 300;
                aVar.a = jUptimeMillis;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                this.a = jUptimeMillis2;
                aVar.b = jUptimeMillis2 - jUptimeMillis;
                aVar.e = g.this.c;
                g.e().a(g.this.s, 300L);
                g.c().a(aVar);
            }
        };
        this.a = new c() { // from class: com.apm.insight.b.g.1
        };
        this.p = null;
    }

    public static /* synthetic */ int d(g gVar) {
        int i2 = gVar.b;
        gVar.b = i2 + 1;
        return i2;
    }

    public final JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        try {
            int i2 = 0;
            for (e eVar : this.f.a()) {
                if (eVar != null) {
                    i2++;
                    jSONArray.put(eVar.a().put(TtmlNode.ATTR_ID, i2));
                }
            }
        } catch (Throwable unused) {
        }
        return jSONArray;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        this.n = true;
        this.d = 100;
        this.e = 300;
        this.f = new f(100);
        this.m = new com.apm.insight.b.e() { // from class: com.apm.insight.b.g.3
            @Override // com.apm.insight.b.e
            public final boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public final void b(String str) {
                super.b(str);
                g.d(g.this);
                g.a(g.this, false, com.apm.insight.b.e.a);
                g gVar = g.this;
                gVar.f668k = gVar.l;
                g.this.l = "no message running";
                g.this.q = false;
            }

            @Override // com.apm.insight.b.e
            public final void a(String str) {
                g.this.q = true;
                g.this.l = str;
                super.a(str);
                g.a(g.this, true, com.apm.insight.b.e.a);
            }
        };
        h.a();
        h.a(this.m);
        j.a(j.a());
    }

    /* JADX INFO: compiled from: LooperDispatchMonitor.java */
    public static class f {
        private int a;
        private int b;
        private e c;
        private List<e> d = new ArrayList();

        public f(int i2) {
            this.a = i2;
        }

        public final e a(int i2) {
            e eVar = this.c;
            if (eVar != null) {
                eVar.d = i2;
                this.c = null;
                return eVar;
            }
            e eVar2 = new e();
            eVar2.d = i2;
            return eVar2;
        }

        public final void a(e eVar) {
            int size = this.d.size();
            int i2 = this.a;
            if (size < i2) {
                this.d.add(eVar);
                this.b = this.d.size();
                return;
            }
            int i3 = this.b % i2;
            this.b = i3;
            e eVar2 = this.d.set(i3, eVar);
            eVar2.b();
            this.c = eVar2;
            this.b++;
        }

        public final List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            if (this.d.size() == this.a) {
                for (int i3 = this.b; i3 < this.d.size(); i3++) {
                    arrayList.add(this.d.get(i3));
                }
                while (i2 < this.b - 1) {
                    arrayList.add(this.d.get(i2));
                    i2++;
                }
            } else {
                while (i2 < this.d.size()) {
                    arrayList.add(this.d.get(i2));
                    i2++;
                }
            }
            return arrayList;
        }
    }

    private void a(int i2, long j2, String str) {
        a(i2, j2, str, true);
    }

    private void a(int i2, long j2, String str, boolean z) {
        this.o = true;
        e eVarA = this.f.a(i2);
        eVarA.f = j2 - this.f664g;
        if (z) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            eVarA.f669g = jCurrentThreadTimeMillis - this.f667j;
            this.f667j = jCurrentThreadTimeMillis;
        } else {
            eVarA.f669g = -1L;
        }
        eVarA.e = this.b;
        eVarA.f670h = str;
        eVarA.f671i = this.f668k;
        eVarA.a = this.f664g;
        eVarA.b = j2;
        eVarA.c = this.f665h;
        this.f.a(eVarA);
        this.b = 0;
        this.f664g = j2;
    }

    public final e a(long j2) {
        e eVar = new e();
        eVar.f670h = this.l;
        eVar.f671i = this.f668k;
        eVar.f = j2 - this.f665h;
        eVar.f669g = 0 - this.f667j;
        eVar.e = this.b;
        return eVar;
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] strArrSplit = str.split(":");
            String str3 = strArrSplit.length == 2 ? strArrSplit[1] : "";
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length > 1) {
                    str = strArrSplit2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] strArrSplit3 = str.split("\\(");
                if (strArrSplit3.length > 1) {
                    str = strArrSplit3[1];
                }
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static /* synthetic */ void a(g gVar, boolean z, long j2) {
        int i2 = gVar.c + 1;
        gVar.c = i2;
        gVar.c = i2 & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        gVar.o = false;
        if (gVar.f664g < 0) {
            gVar.f664g = j2;
        }
        if (gVar.f665h < 0) {
            gVar.f665h = j2;
        }
        if (gVar.f666i < 0) {
            gVar.f666i = Process.myTid();
            gVar.f667j = SystemClock.currentThreadTimeMillis();
        }
        long j3 = j2 - gVar.f664g;
        int i3 = gVar.e;
        if (j3 > i3) {
            long j4 = gVar.f665h;
            if (j2 - j4 <= i3) {
                gVar.a(9, j2, gVar.l);
            } else if (z) {
                if (gVar.b == 0) {
                    gVar.a(1, j2, "no message running");
                } else {
                    gVar.a(9, j4, gVar.f668k);
                    gVar.a(1, j2, "no message running", false);
                }
            } else if (gVar.b == 0) {
                gVar.a(8, j2, gVar.l, true);
            } else {
                gVar.a(9, j4, gVar.f668k, false);
                gVar.a(8, j2, gVar.l, true);
            }
        }
        gVar.f665h = j2;
    }
}
