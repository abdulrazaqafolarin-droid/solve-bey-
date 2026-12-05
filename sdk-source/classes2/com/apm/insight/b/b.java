package com.apm.insight.b;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.work.WorkRequest;
import cn.jiguang.internal.JConstants;
import com.adjust.sdk.Constants;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.l.m;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.n;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ANRManager.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class b {
    private static volatile boolean z = true;
    private c a;
    private final Context b;
    private volatile boolean c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f660h;
    private JSONArray m;
    private JSONObject n;
    private JSONArray q;
    private JSONArray r;
    private JSONObject s;
    private boolean t;
    private volatile boolean v;
    private long d = -1;
    private File e = null;
    private boolean f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f661i = "unknown";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f662j = "unknown";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f663k = "unknown";
    private String l = "npth_inner_default";
    private int o = 0;
    private long p = -1;
    private final Object u = new Object();
    private long w = -1;
    private long x = 0;
    private final Runnable y = new Runnable() { // from class: com.apm.insight.b.b.1
        @Override // java.lang.Runnable
        public final void run() {
            try {
                b.this.g();
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    };
    private int A = 0;
    private List<Pattern> B = null;
    private Pattern C = null;
    private File D = null;

    public b(Context context) {
        this.b = context;
    }

    private static boolean h() {
        boolean zA = com.apm.insight.l.a.a();
        boolean z2 = !zA;
        if (zA || com.apm.insight.runtime.a.b.d().e() > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            return z2;
        }
        return false;
    }

    private File i() {
        if (this.D == null) {
            this.D = new File(this.b.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.b().replaceAll(":", "_"));
        }
        return this.D;
    }

    public final void b() {
        if (this.c) {
            this.c = false;
            c cVar = this.a;
            if (cVar != null) {
                cVar.b();
            }
            this.a = null;
        }
    }

    public final void c() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final void d() {
        synchronized (this.u) {
        }
        this.y.run();
    }

    public final void e() {
        if (NativeImpl.h()) {
            try {
                com.apm.insight.l.f.a(i(), String.valueOf(this.A + 1), false);
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public final void f() {
        File fileI = i();
        try {
            int iIntValue = Integer.decode(com.apm.insight.l.f.a(fileI.getAbsolutePath(), "\n")).intValue();
            this.A = iIntValue;
            if (iIntValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.f.a(fileI);
        }
    }

    public final boolean g() {
        String str;
        String str2;
        JSONArray jSONArrayB;
        JSONArray jSONArrayA;
        JSONObject jSONObject;
        boolean z2;
        JSONObject jSONObjectA;
        boolean z3;
        String str3;
        String str4;
        JSONArray jSONArray;
        final long j2;
        JSONObject jSONObjectA2;
        JSONObject jSONObject2;
        String str5;
        JSONObject jSONObject3;
        boolean zB = com.apm.insight.runtime.i.a().b();
        long jUptimeMillis = SystemClock.uptimeMillis();
        a(jUptimeMillis);
        String strA = d.a(this.b);
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str6 = Constants.NORMAL;
        TextUtils.isEmpty(strA);
        if (TextUtils.isEmpty(strA)) {
            str = "unknown";
            str2 = "unknown";
            jSONArrayB = null;
            jSONArrayA = null;
            jSONObject = null;
            z2 = false;
            jSONObjectA = null;
            z3 = false;
            str3 = Constants.NORMAL;
            str4 = "unknown";
            jSONArray = null;
            j2 = jCurrentTimeMillis;
            jSONObjectA2 = null;
        } else {
            synchronized (this.u) {
            }
            if (this.f659g == null || System.currentTimeMillis() - this.d > 20000) {
                if (this.v) {
                    this.v = false;
                    str6 = "trace_after";
                }
                b(jUptimeMillis);
            } else {
                str6 = "trace_last";
            }
            JSONObject jSONObject4 = this.f659g;
            String str7 = this.f661i;
            String str8 = this.f662j;
            String str9 = this.f663k;
            JSONArray jSONArray2 = this.m;
            JSONArray jSONArray3 = this.r;
            JSONArray jSONArray4 = this.q;
            JSONObject jSONObject5 = this.s;
            JSONObject jSONObject6 = this.f660h;
            z3 = this.t;
            long j3 = this.p;
            this.f659g = null;
            this.m = null;
            this.q = null;
            this.f660h = null;
            this.r = null;
            this.f661i = "unknown";
            this.f662j = "unknown";
            this.f663k = "unknown";
            this.o = 0;
            jSONArrayA = jSONArray4;
            str2 = str9;
            str4 = str7;
            jSONArray = jSONArray2;
            jSONObjectA = jSONObject6;
            jSONObject = jSONObject5;
            jSONArrayB = jSONArray3;
            str = str8;
            str3 = str6;
            j2 = j3;
            jSONObjectA2 = jSONObject4;
            z2 = true;
        }
        if (TextUtils.isEmpty(strA)) {
            if (this.f659g == null || System.currentTimeMillis() - this.d <= 20000) {
                if (this.f659g == null || System.currentTimeMillis() - this.d <= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS || !NativeImpl.h()) {
                    return false;
                }
                com.apm.insight.l.f.a(i());
                return false;
            }
            this.f659g = null;
            this.m = null;
            this.q = null;
            this.f660h = null;
            this.r = null;
            this.f661i = "unknown";
            this.f662j = "unknown";
            this.f663k = "unknown";
            this.o = 0;
            this.e = null;
            return false;
        }
        if (jSONObjectA2 == null) {
            if (jSONArrayA == null) {
                try {
                    jSONArrayB = f.b().b();
                    jSONArrayA = j.a(jUptimeMillis);
                    jSONObject3 = jSONObjectA2;
                    try {
                        jSONObjectA = f.b().a(jUptimeMillis).a();
                        JSONObject jSONObject7 = new JSONObject();
                        try {
                            com.apm.insight.l.a.a(this.b, jSONObject7);
                            jSONObject = jSONObject7;
                        } catch (Throwable unused) {
                            jSONObject = jSONObject7;
                            jSONObjectA2 = jSONObject3;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    jSONObject3 = jSONObjectA2;
                }
            } else {
                jSONObject3 = jSONObjectA2;
            }
            jSONObjectA2 = d.a();
        }
        JSONObject jSONObject8 = jSONObjectA;
        if (jSONObjectA2 != null && jSONObjectA2.length() > 0) {
            try {
                jSONObjectA2.put("pid", Process.myPid());
                jSONObjectA2.put("package", this.b.getPackageName());
                jSONObjectA2.put("is_remote_process", 0);
                jSONObjectA2.put("is_new_stack", 10);
                com.apm.insight.entity.a aVar = new com.apm.insight.entity.a(new JSONObject());
                String str10 = str2;
                aVar.a("data", (Object) jSONObjectA2.toString());
                JSONObject jSONObject9 = jSONObjectA2;
                aVar.a("is_anr", (Object) 1);
                aVar.a("anrType", (Object) str3);
                if (com.apm.insight.e.x()) {
                    aVar.a("history_message", (Object) jSONArrayB);
                    aVar.a("current_message", jSONObject8);
                    aVar.a("pending_messages", (Object) jSONArrayA);
                }
                aVar.a("anr_time", Long.valueOf(System.currentTimeMillis()));
                aVar.a("crash_time", Long.valueOf(j2));
                com.apm.insight.c.a.b();
                aVar.c(jSONObject);
                aVar.a("anr_info", (Object) strA);
                if (jSONArray != null) {
                    aVar.a("dump_trace", (Object) jSONArray);
                }
                JSONObject jSONObject10 = this.n;
                aVar.a("all_thread_stacks", (jSONObject10 == null || jSONObject10.length() == 0) ? m.b((String) null) : this.n);
                com.apm.insight.runtime.a.f fVarA = com.apm.insight.runtime.a.f.a();
                CrashType crashType = CrashType.ANR;
                com.apm.insight.entity.a aVarA = fVarA.a(crashType, aVar);
                aVarA.a("is_background", Boolean.valueOf(z3));
                aVarA.a("logcat", (Object) com.apm.insight.runtime.h.a(com.apm.insight.e.f()));
                aVarA.a("has_dump", (Object) "true");
                aVarA.a("crash_uuid", (Object) com.apm.insight.e.a(j2, crashType, false, false));
                JSONObject jSONObjectOptJSONObject = aVarA.c().optJSONObject("filters");
                com.apm.insight.entity.d.b(aVarA.c());
                if (jSONObjectOptJSONObject == null) {
                    try {
                        jSONObject2 = new JSONObject();
                        try {
                            aVarA.a("filters", jSONObject2);
                        } catch (Throwable unused4) {
                            jSONObjectOptJSONObject = jSONObject2;
                            jSONObject2 = jSONObjectOptJSONObject;
                        }
                    } catch (Throwable unused5) {
                        jSONObject2 = jSONObjectOptJSONObject;
                    }
                } else {
                    jSONObject2 = jSONObjectOptJSONObject;
                }
                jSONObject2.put("anrType", str3);
                jSONObject2.put("max_utm_thread", str4);
                jSONObject2.put("max_stm_thread", str);
                jSONObject2.put("max_utm_stm_thread", str10);
                jSONObject2.put("max_utm_thread_version", this.l);
                long j4 = j2 - com.apm.insight.e.j();
                if (j4 < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) {
                    str5 = "0 - 30s";
                } else if (j4 < 60000) {
                    str5 = "30s - 1min";
                } else if (j4 < 120000) {
                    str5 = "1min - 2min";
                } else if (j4 < 300000) {
                    str5 = "2min - 5min";
                } else if (j4 < 600000) {
                    str5 = "5min - 10min";
                } else if (j4 < 1800000) {
                    str5 = "10min - 30min";
                } else {
                    str5 = j4 < JConstants.HOUR ? "30min - 1h" : "1h - ";
                }
                jSONObject2.put("crash_length", str5);
                jSONObject2.put("disable_looper_monitor", String.valueOf(com.apm.insight.runtime.a.c()));
                jSONObject2.put("npth_force_apm_crash", String.valueOf(com.apm.insight.c.a.b()));
                jSONObject2.put("sdk_version", "2008-20250701130429");
                jSONObject2.put("has_logcat", String.valueOf(aVarA.a()));
                jSONObject2.put("memory_leak", String.valueOf(com.apm.insight.entity.a.a(com.apm.insight.e.f())));
                jSONObject2.put("fd_leak", String.valueOf(com.apm.insight.entity.a.b(com.apm.insight.e.f())));
                jSONObject2.put("threads_leak", String.valueOf(com.apm.insight.entity.a.c(com.apm.insight.e.f())));
                jSONObject2.put("is_64_devices", String.valueOf(Header.a()));
                jSONObject2.put("is_64_runtime", String.valueOf(NativeImpl.f()));
                jSONObject2.put("is_x86_devices", String.valueOf(Header.b()));
                jSONObject2.put("has_meminfo_file", String.valueOf(com.apm.insight.l.j.d(com.apm.insight.e.f()).exists()));
                jSONObject2.put("is_root", com.apm.insight.nativecrash.a.k() ? "true" : "false");
                jSONObject2.put("anr_normal_trace", String.valueOf(!this.v));
                jSONObject2.put("anr_no_run", String.valueOf(zB));
                jSONObject2.put("crash_after_crash", Npth.hasCrash() ? "true" : "false");
                jSONObject2.put("from_file", String.valueOf(d.b()));
                jSONObject2.put("has_dump", "true");
                jSONObject2.put("from_kill", "false");
                jSONObject2.put("last_resume_activity", com.apm.insight.runtime.a.b.d().h());
                int i2 = this.o;
                if (i2 > 0) {
                    jSONObject2.put("may_have_stack_overflow", String.valueOf(i2));
                }
                try {
                    a(strA, jSONObject2);
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                com.apm.insight.a.a.a();
                CrashType crashType2 = CrashType.LAUNCH;
                com.apm.insight.e.e();
                try {
                    if (com.apm.insight.a.e().length() > RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
                        aVarA.a("has_system_traces", "true");
                    }
                } catch (Throwable unused6) {
                }
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.nativecrash.b.a(com.apm.insight.l.j.e(com.apm.insight.e.f()), com.apm.insight.l.j.f(com.apm.insight.e.f()));
                    jSONObject2.put("leak_threads_count", String.valueOf(jSONArrayA2.length()));
                    if (jSONArrayA2.length() > 0) {
                        com.apm.insight.l.f.a(com.apm.insight.l.j.g(com.apm.insight.e.f()), jSONArrayA2);
                    }
                } catch (Throwable unused7) {
                }
                String strOptString = jSONObject9.optString("mainStackFromTrace");
                JSONArray jSONArrayA3 = com.apm.insight.entity.b.a(strOptString);
                com.apm.insight.entity.b.a(aVarA.c(), jSONArrayA3, new com.apm.insight.entity.b.a() { // from class: com.apm.insight.b.b.2
                    @Override // com.apm.insight.entity.b.a
                    public final void a(JSONObject jSONObject11) {
                        com.apm.insight.k.d.a().a(jSONObject11, j2, b.this.f);
                    }
                });
                b(strOptString, jSONArrayA3);
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
        }
        return z2;
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.a = new c(this);
        this.d = com.apm.insight.e.j();
        this.c = true;
    }

    private JSONObject c(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < jSONArrayB.length(); i2++) {
                sb.append(jSONArrayB.getString(i2));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean a(long j2) {
        if (this.v) {
            this.v = false;
            b(j2);
        }
        return false;
    }

    private void b(long j2) {
        if (this.x != this.w) {
            try {
                this.p = System.currentTimeMillis();
                if (com.apm.insight.e.x()) {
                    this.r = f.b().b();
                    this.q = j.a(j2);
                    this.f660h = f.b().a(j2).a();
                }
                JSONObject jSONObject = new JSONObject();
                this.s = jSONObject;
                com.apm.insight.l.a.a(this.b, jSONObject);
                this.t = h();
                this.f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                this.d = this.p;
                String strB = com.apm.insight.l.j.b();
                File file = new File(new File(com.apm.insight.l.j.f(this.b), strB), "trace_" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB);
                NativeImpl.i(file.getAbsolutePath());
                try {
                    JSONArray jSONArrayA = com.apm.insight.l.f.a(file.getAbsolutePath());
                    this.m = jSONArrayA;
                    a(jSONArrayA);
                } catch (IOException unused2) {
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
                if (this.f659g == null) {
                    this.f659g = d.a();
                }
            } catch (Throwable th2) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th2, "NPTH_CATCH");
            }
            com.apm.insight.a.d();
        } else {
            try {
                this.d = this.p;
                String strB2 = com.apm.insight.l.j.b();
                File file2 = new File(new File(com.apm.insight.l.j.f(this.b), strB2), "trace" + com.apm.insight.l.a.b().replace(':', '_') + ".txt");
                file2.getParentFile().mkdirs();
                com.apm.insight.l.f.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                n.a("anr_trace", strB2);
                NativeImpl.i(file2.getAbsolutePath());
                try {
                    JSONArray jSONArrayA2 = com.apm.insight.l.f.a(file2.getAbsolutePath());
                    this.m = jSONArrayA2;
                    a(jSONArrayA2);
                } catch (IOException unused3) {
                } catch (Throwable th3) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th3, "NPTH_CATCH");
                }
                if (this.f659g == null) {
                    this.f659g = d.a();
                }
            } catch (Throwable th4) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th4, "NPTH_CATCH");
            }
        }
        long j3 = this.w;
        this.x = j3;
        this.w = -1L;
        if (j3 == -1) {
            this.x = (-1) - 1;
        }
    }

    private void a(JSONArray jSONArray) {
        char c;
        int[] iArrB;
        int[] iArrB2;
        if (jSONArray == null) {
            return;
        }
        this.f659g = null;
        this.n = null;
        this.o = 0;
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        this.f661i = "unknown";
        this.f662j = "unknown";
        this.f663k = "unknown";
        int[] iArr = {0, 0, 0};
        JSONArray jSONArray5 = jSONArray4;
        String string = null;
        boolean z2 = false;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            if (TextUtils.isEmpty(strOptString)) {
                if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                    if (this.f659g == null && "main".equals(string)) {
                        this.f659g = c(jSONArray5);
                    } else {
                        jSONArray2.put(a(string, jSONArray5));
                    }
                    try {
                        if (!"main".equals(string)) {
                            string = string.substring(0, string.indexOf(40)).trim();
                        }
                    } catch (Throwable unused) {
                    }
                    String str = string;
                    if (!a(str)) {
                        try {
                            iArrB2 = b(jSONArray5);
                        } catch (IllegalArgumentException e) {
                            com.apm.insight.c.a();
                            com.apm.insight.runtime.j.a(e, "NPTH_CATCH");
                            iArrB2 = null;
                        } catch (Throwable unused2) {
                            iArrB2 = null;
                        }
                        if (iArrB2 != null) {
                            int i3 = iArrB2[0];
                            if (i3 > iArr[0]) {
                                iArr[0] = i3;
                                this.f661i = str;
                            }
                            int i4 = iArrB2[1];
                            if (i4 > iArr[1]) {
                                iArr[1] = i4;
                                this.f662j = str;
                            }
                            int i5 = iArrB2[2];
                            if (i5 > iArr[2]) {
                                iArr[2] = i5;
                                this.f663k = str;
                            }
                        }
                    }
                }
                if (jSONArray5.length() > 0) {
                    jSONArray5 = new JSONArray();
                }
                string = null;
            } else {
                if (!z2) {
                    c = 2;
                    if (strOptString.startsWith("DALVIK THREADS") || strOptString.startsWith("suspend") || strOptString.startsWith("\"")) {
                        z2 = true;
                    }
                    jSONArray3.put(strOptString);
                } else if (z2) {
                    if (strOptString.contains(" prio=")) {
                        if (jSONArray5.length() > 0 && !TextUtils.isEmpty(string)) {
                            if (this.f659g == null && "main".equals(string)) {
                                this.f659g = c(jSONArray5);
                            } else {
                                jSONArray2.put(a(string, jSONArray5));
                            }
                            try {
                                if (!"main".equals(string)) {
                                    string = string.substring(0, string.indexOf(40)).trim();
                                }
                            } catch (Throwable unused3) {
                            }
                            String str2 = string;
                            if (!a(str2)) {
                                try {
                                    iArrB = b(jSONArray5);
                                } catch (IllegalArgumentException e2) {
                                    com.apm.insight.c.a();
                                    com.apm.insight.runtime.j.a(e2, "NPTH_CATCH");
                                    iArrB = null;
                                } catch (Throwable unused4) {
                                    iArrB = null;
                                }
                                if (iArrB != null) {
                                    int i6 = iArrB[0];
                                    if (i6 > iArr[0]) {
                                        iArr[0] = i6;
                                        this.f661i = str2;
                                    }
                                    int i7 = iArrB[1];
                                    if (i7 > iArr[1]) {
                                        iArr[1] = i7;
                                        this.f662j = str2;
                                    }
                                    int i8 = iArrB[2];
                                    if (i8 > iArr[2]) {
                                        iArr[2] = i8;
                                        this.f663k = str2;
                                    }
                                }
                            }
                        }
                        String strSubstring = strOptString.substring(1, strOptString.indexOf(34, 1));
                        if ("main".equals(strSubstring)) {
                            c = 2;
                            string = strSubstring;
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append(strSubstring);
                            sb.append("  (");
                            c = 2;
                            sb.append(strOptString.substring(strOptString.indexOf(34, 2) + 1));
                            sb.append(" )");
                            string = sb.toString();
                        }
                        if (jSONArray5.length() > 0) {
                            jSONArray5 = new JSONArray();
                        }
                        jSONArray5.put(strOptString);
                    } else {
                        c = 2;
                        if (TextUtils.isEmpty(string)) {
                            jSONArray3.put(strOptString);
                        } else {
                            jSONArray5.put(strOptString);
                        }
                    }
                }
            }
            c = 2;
        }
        if (jSONArray2.length() > 0) {
            this.m = jSONArray3;
            try {
                JSONObject jSONObject = new JSONObject();
                this.n = jSONObject;
                jSONObject.put("thread_all_count", jSONArray2.length());
                this.n.put("thread_stacks", jSONArray2);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    @Nullable
    private int[] b(@NonNull JSONArray jSONArray) throws IllegalArgumentException {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            String strOptString = jSONArray.optString(i2);
            int iIndexOf = (strOptString == null || strOptString.isEmpty()) ? -1 : strOptString.indexOf("utm=");
            if (iIndexOf > 0) {
                if (this.C == null) {
                    this.C = Pattern.compile("[^0-9]+");
                }
                String[] strArrSplit = this.C.split(strOptString.substring(iIndexOf));
                if (strArrSplit == null || strArrSplit.length < 2) {
                    return null;
                }
                try {
                    int iIntValue = Integer.decode(strArrSplit[1]).intValue();
                    int iIntValue2 = Integer.decode(strArrSplit[2]).intValue();
                    return new int[]{iIntValue, iIntValue2, iIntValue + iIntValue2};
                } catch (Throwable unused) {
                    throw new IllegalArgumentException("Err stack line: ".concat(strOptString));
                }
            }
        }
        return null;
    }

    private static String b(float f) {
        return a(f / 100.0f);
    }

    private static void b(String str, JSONArray jSONArray) {
        for (ICrashCallback iCrashCallback : l.a().e()) {
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(CrashType.ANR, str, (Thread) null, jSONArray);
                } else {
                    iCrashCallback.onCrash(CrashType.ANR, str, null);
                }
            } catch (Throwable th) {
                com.apm.insight.c.a();
                com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
            }
        }
    }

    private boolean a(String str) {
        if (this.B == null) {
            JSONArray jSONArrayB = com.apm.insight.runtime.a.b();
            if (jSONArrayB != null) {
                this.B = new LinkedList();
                this.l = jSONArrayB.optString(0);
                for (int i2 = 1; i2 < jSONArrayB.length(); i2++) {
                    try {
                        this.B.add(Pattern.compile(jSONArrayB.optString(i2)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.B == null) {
                LinkedList linkedList = new LinkedList();
                this.B = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.B.add(Pattern.compile("^default_npth_thread$"));
                this.B.add(Pattern.compile("^RenderThread$"));
                this.B.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.B.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayB = com.apm.insight.a.b(jSONArray);
        if (jSONArrayB.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", jSONArrayB);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:115:0x0203  */
    /* JADX WARN: Code duplicated, block: B:116:0x0206  */
    /* JADX WARN: Code duplicated, block: B:117:0x0209  */
    /* JADX WARN: Code duplicated, block: B:118:0x020c  */
    /* JADX WARN: Code duplicated, block: B:119:0x020f  */
    /* JADX WARN: Code duplicated, block: B:121:0x021c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0229  */
    /* JADX WARN: Code duplicated, block: B:125:0x022c A[PHI: r27
  0x022c: PHI (r27v2 char) = (r3v29 char), (r27v15 char) binds: [B:123:0x0227, B:117:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:127:0x0236  */
    /* JADX WARN: Code duplicated, block: B:128:0x0239 A[PHI: r27
  0x0239: PHI (r27v3 char) = (r27v2 char), (r27v16 char) binds: [B:126:0x0234, B:116:0x0206] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:130:0x0243  */
    /* JADX WARN: Code duplicated, block: B:131:0x0246 A[PHI: r27
  0x0246: PHI (r27v4 char) = (r27v3 char), (r27v17 char) binds: [B:129:0x0241, B:115:0x0203] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:133:0x024e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0250 A[PHI: r27
  0x0250: PHI (r27v13 char) = (r27v4 char), (r27v18 char) binds: [B:132:0x024c, B:113:0x01ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x0258  */
    /* JADX WARN: Code duplicated, block: B:137:0x025a A[PHI: r27
  0x025a: PHI (r27v5 char) = (r27v13 char), (r27v18 char) binds: [B:135:0x0256, B:113:0x01ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x025f  */
    /* JADX WARN: Code duplicated, block: B:144:0x0282  */
    /* JADX WARN: Code duplicated, block: B:145:0x0285  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b6 A[LOOP:2: B:100:0x01e8->B:154:0x02b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:183:0x0360  */
    /* JADX WARN: Code duplicated, block: B:186:0x036f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0381  */
    /* JADX WARN: Code duplicated, block: B:191:0x0385 A[LOOP:4: B:189:0x0382->B:191:0x0385, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x0397  */
    /* JADX WARN: Code duplicated, block: B:202:0x03d2 A[PHI: r15 r22 r23 r24 r25
  0x03d2: PHI (r15v6 java.lang.String) = (r15v5 java.lang.String), (r15v7 java.lang.String), (r15v12 java.lang.String), (r15v26 java.lang.String) binds: [B:200:0x03c3, B:197:0x03a4, B:155:0x02be, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x03d2: PHI (r22v3 char) = (r22v1 char), (r22v4 char), (r22v7 char), (r22v8 char) binds: [B:200:0x03c3, B:197:0x03a4, B:155:0x02be, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x03d2: PHI (r23v6 java.lang.String) = (r23v2 java.lang.String), (r23v7 java.lang.String), (r23v11 java.lang.String), (r23v12 java.lang.String) binds: [B:200:0x03c3, B:197:0x03a4, B:155:0x02be, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x03d2: PHI (r24v8 java.util.HashMap) = (r24v4 java.util.HashMap), (r24v9 java.util.HashMap), (r24v14 java.util.HashMap), (r24v24 java.util.HashMap) binds: [B:200:0x03c3, B:197:0x03a4, B:155:0x02be, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]
  0x03d2: PHI (r25v8 java.util.HashMap) = (r25v4 java.util.HashMap), (r25v9 java.util.HashMap), (r25v14 java.util.HashMap), (r25v23 java.util.HashMap) binds: [B:200:0x03c3, B:197:0x03a4, B:155:0x02be, B:15:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:211:0x042c  */
    /* JADX WARN: Code duplicated, block: B:212:0x0432  */
    /* JADX WARN: Code duplicated, block: B:215:0x0449  */
    /* JADX WARN: Code duplicated, block: B:216:0x044f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0466  */
    /* JADX WARN: Code duplicated, block: B:221:0x046c  */
    /* JADX WARN: Code duplicated, block: B:240:0x03d8 A[EDGE_INSN: B:240:0x03d8->B:205:0x03d8 BREAK  A[LOOP:0: B:3:0x0045->B:207:0x03ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x02be A[EDGE_INSN: B:244:0x02be->B:155:0x02be BREAK  A[LOOP:2: B:100:0x01e8->B:154:0x02b6], SYNTHETIC] */
    private void a(String str, JSONObject jSONObject) throws JSONException {
        HashMap map;
        String str2;
        char c;
        char c2;
        String str3;
        char c3;
        boolean z2;
        String str4;
        String str5;
        String strTrim;
        String[] strArrSplit;
        int i2;
        String string;
        HashMap map2;
        String str6;
        int i3;
        char c4;
        String str7;
        String[] strArr;
        float fFloatValue;
        SystemClock.uptimeMillis();
        String[] strArrSplit2 = str.split("\n");
        float[] fArr = new float[3];
        int i4 = 0;
        Float fValueOf = Float.valueOf(-1.0f);
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        fArr[2] = -1.0f;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        int length = strArrSplit2.length;
        String str8 = "unknown";
        char c5 = 0;
        boolean z3 = false;
        String strTrim2 = "unknown";
        String str9 = strTrim2;
        while (true) {
            if (i4 >= length) {
                map = map6;
                map7 = map7;
                break;
            }
            String strTrim3 = strArrSplit2[i4];
            if (!TextUtils.isEmpty(strTrim3)) {
                if (c5 == 0) {
                    c2 = c5;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    str3 = strTrim2;
                    String strTrim4 = strTrim3.trim();
                    if (strTrim4.startsWith("tag:")) {
                        strTrim2 = strTrim4.replace("tag:", "").trim();
                        c = 1;
                    } else {
                        strTrim2 = str3;
                        c = c2;
                    }
                    c3 = 4;
                } else if (c5 == 1) {
                    c2 = c5;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    strTrim3 = strTrim3.trim();
                    String lowerCase = strTrim3.toLowerCase();
                    if (lowerCase.startsWith("shortmsg")) {
                        strTrim3.substring(strTrim3.indexOf(58));
                        z2 = false;
                    } else {
                        if (lowerCase.startsWith("reason:")) {
                            strTrim3.substring(strTrim3.indexOf(58));
                            z2 = true;
                        } else {
                            str3 = strTrim2;
                            if (lowerCase.contains("appfreeze")) {
                                str9 = "AppFreeze";
                                c = '\n';
                                strTrim2 = str3;
                            } else {
                                strTrim2 = str3;
                                c = c2;
                            }
                        }
                        c3 = 4;
                    }
                    if (lowerCase.contains("input dispatch")) {
                        str5 = "Input dispatching timed out";
                    } else {
                        if (lowerCase.contains("broadcast of intent")) {
                            str5 = "Broadcast of Intent";
                        } else if (lowerCase.contains("executing service")) {
                            str4 = strTrim2;
                            if (!"null".equalsIgnoreCase(str4)) {
                                str9 = "executing service";
                                strTrim2 = str4;
                            } else {
                                strTrim2 = strTrim3.substring(strTrim3.indexOf("service ") + 8).trim();
                                str9 = "executing service";
                            }
                        } else {
                            str4 = strTrim2;
                            if (lowerCase.contains("service.startforeground")) {
                                str9 = "not call Service.startForeground";
                                strTrim2 = str4;
                            } else {
                                strTrim2 = str4;
                                str9 = str2;
                            }
                        }
                        if (z2) {
                            c = 2;
                            c3 = 4;
                        }
                        strTrim = strTrim3.trim();
                        if (strTrim.startsWith("Load:")) {
                            strArrSplit = strTrim.replace("Load:", "").trim().split("/");
                            if (3 == strArrSplit.length) {
                                for (i2 = 0; i2 < strArrSplit.length; i2++) {
                                    fArr[i2] = Float.valueOf(strArrSplit[i2]).floatValue();
                                }
                            }
                            c = 3;
                        } else {
                            c = c2;
                        }
                        c3 = 4;
                    }
                    str9 = str5;
                    if (z2) {
                        c = 2;
                        c3 = 4;
                    }
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        strArrSplit = strTrim.replace("Load:", "").trim().split("/");
                        if (3 == strArrSplit.length) {
                            while (i2 < strArrSplit.length) {
                                fArr[i2] = Float.valueOf(strArrSplit[i2]).floatValue();
                            }
                        }
                        c = 3;
                    } else {
                        c = c2;
                    }
                    c3 = 4;
                } else if (c5 != 2) {
                    if (c5 != 3) {
                        c2 = c5;
                        map = map6;
                        map7 = map7;
                        str2 = str8;
                        str3 = strTrim2;
                    } else {
                        String[] strArrSplit3 = strTrim3.split("\\s");
                        c2 = c5;
                        str2 = str8;
                        if (strArrSplit3.length < 2) {
                            map = map6;
                            map7 = map7;
                        } else {
                            if ("CPU".equalsIgnoreCase(strArrSplit3[0]) && "usage".equalsIgnoreCase(strArrSplit3[1])) {
                                if (strTrim3.contains("ago")) {
                                    z3 = true;
                                }
                                if (map3.isEmpty() && map4.isEmpty() && map5.isEmpty() && map7.isEmpty() && map6.isEmpty()) {
                                    map = map6;
                                    map7 = map7;
                                    c = c2;
                                }
                                c3 = 4;
                            } else if (map3.isEmpty() || map4.isEmpty() || map5.isEmpty() || map7.isEmpty() || map6.isEmpty()) {
                                if (map3.isEmpty() && strArrSplit3[1].equalsIgnoreCase("TOTAL:")) {
                                    string = "";
                                    map2 = map3;
                                } else if (strTrim3.contains(this.b.getPackageName())) {
                                    string = "";
                                    int i5 = 0;
                                    while (i5 < strArrSplit3.length) {
                                        if (strArrSplit3[i5].contains(this.b.getPackageName())) {
                                            StringBuilder sb = new StringBuilder();
                                            String str10 = strArrSplit3[i5];
                                            sb.append(str10.substring(str10.indexOf(47) + 1, strArrSplit3[i5].length() - 1));
                                            sb.append('_');
                                            string = sb.toString();
                                        }
                                        i5++;
                                        this = this;
                                    }
                                    map2 = map5;
                                } else if (map4.isEmpty() && strTrim3.contains("system_server:")) {
                                    string = "";
                                    map2 = map4;
                                } else if (map7.isEmpty() && strTrim3.contains("kswapd")) {
                                    string = "";
                                    map2 = map7;
                                } else if (!map6.isEmpty() || !strTrim3.contains("dex2oat")) {
                                    string = "";
                                    map2 = null;
                                } else {
                                    string = "";
                                    map2 = map6;
                                }
                                if (map2 != null) {
                                    int i6 = 0;
                                    do {
                                        str6 = "%";
                                        if (strArrSplit3[i6].contains("%")) {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    } while (i6 < strArrSplit3.length);
                                    try {
                                        float fFloatValue2 = Float.valueOf(strArrSplit3[i6].replace("%", "")).floatValue();
                                        map = map6;
                                        try {
                                            String str11 = string + "total";
                                            if (map2 != map3) {
                                                fFloatValue2 /= com.apm.insight.l.d.d();
                                            }
                                            try {
                                                map2.put(str11, Float.valueOf(fFloatValue2));
                                            } catch (Throwable unused) {
                                                map2.put(string + "total", fValueOf);
                                            }
                                        } catch (Throwable unused2) {
                                            map7 = map7;
                                            map2.put(string + "total", fValueOf);
                                            i3 = i6 + 3;
                                            c4 = 0;
                                            while (i3 < strArrSplit3.length) {
                                                str7 = "softirq";
                                                if (c4 != 0) {
                                                    if ("user".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        str7 = "user";
                                                        c4 = 1;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str12 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str12, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else {
                                                    if (c4 != 1) {
                                                        if (c4 != 2) {
                                                            c4 = c4;
                                                            if ("iowait".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                str7 = "iowait";
                                                                c4 = 3;
                                                            } else if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                str7 = "irq";
                                                                c4 = 4;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str13 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= com.apm.insight.l.d.d();
                                                                }
                                                                map2.put(str13, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c4 < 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i3 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        } else if (c4 != 3) {
                                                            c4 = c4;
                                                            if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                str7 = "irq";
                                                                c4 = 4;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str14 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= com.apm.insight.l.d.d();
                                                                }
                                                                map2.put(str14, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c4 < 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i3 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        } else if (c4 != 4) {
                                                            c4 = c4;
                                                            if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 5;
                                                            } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                c4 = 6;
                                                            }
                                                            if (str7 != null) {
                                                                fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                                strArr = strArrSplit3;
                                                                String str15 = string + str7;
                                                                if (map2 == map3) {
                                                                    fFloatValue /= com.apm.insight.l.d.d();
                                                                }
                                                                map2.put(str15, Float.valueOf(fFloatValue));
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c4 < 6) {
                                                                break;
                                                                break;
                                                            } else {
                                                                i3 += 3;
                                                                strArrSplit3 = strArr;
                                                                str6 = str6;
                                                            }
                                                        } else {
                                                            c4 = c4;
                                                            if (c4 != 5) {
                                                                if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                                    c4 = 6;
                                                                }
                                                            }
                                                            if (str7 != null) {
                                                                try {
                                                                    fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                                    strArr = strArrSplit3;
                                                                    try {
                                                                        String str16 = string + str7;
                                                                        if (map2 == map3) {
                                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                                        }
                                                                        try {
                                                                            map2.put(str16, Float.valueOf(fFloatValue));
                                                                        } catch (Throwable unused3) {
                                                                            map2.put(string + str7, fValueOf);
                                                                        }
                                                                    } catch (Throwable unused4) {
                                                                        str6 = str6;
                                                                        map2.put(string + str7, fValueOf);
                                                                        if (c4 < 6) {
                                                                            i3 += 3;
                                                                            strArrSplit3 = strArr;
                                                                            str6 = str6;
                                                                        } else {
                                                                            break;
                                                                            str3 = strTrim2;
                                                                            strTrim2 = str3;
                                                                            c = c2;
                                                                            c3 = 4;
                                                                            if (c >= c3) {
                                                                                break;
                                                                                String str17 = str9;
                                                                                jSONObject.put("anr_tag", strTrim2);
                                                                                jSONObject.put("anr_has_ago", String.valueOf(z3));
                                                                                jSONObject.put("anr_reason", str17);
                                                                                a(map5, jSONObject, "app");
                                                                                a(map3, jSONObject, "total");
                                                                                if (map4.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_systemserver_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_systemserver_total", b(com.apm.insight.l.c.AnonymousClass1.a(map4).floatValue()));
                                                                                }
                                                                                if (map7.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_kswapd_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_kswapd_total", b(com.apm.insight.l.c.AnonymousClass1.a(map7).floatValue()));
                                                                                }
                                                                                if (map.isEmpty()) {
                                                                                    jSONObject.put("npth_anr_dex2oat_total", "not found");
                                                                                } else {
                                                                                    jSONObject.put("npth_anr_dex2oat_total", b(com.apm.insight.l.c.AnonymousClass1.a(map).floatValue()));
                                                                                }
                                                                            }
                                                                            i4++;
                                                                            c5 = c;
                                                                            strArrSplit2 = strArrSplit2;
                                                                            length = length;
                                                                            str8 = str2;
                                                                            map6 = map;
                                                                            map7 = map7;
                                                                        }
                                                                    }
                                                                } catch (Throwable unused5) {
                                                                    strArr = strArrSplit3;
                                                                }
                                                            } else {
                                                                strArr = strArrSplit3;
                                                                str6 = str6;
                                                            }
                                                            if (c4 < 6) {
                                                                break;
                                                            }
                                                            i3 += 3;
                                                            strArrSplit3 = strArr;
                                                            str6 = str6;
                                                        }
                                                    }
                                                    c4 = c4;
                                                    str7 = null;
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str18 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str18, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                }
                                                if ("kernel".equalsIgnoreCase(strArrSplit3[i3])) {
                                                    str7 = "kernel";
                                                    c4 = 2;
                                                } else if ("iowait".equalsIgnoreCase(strArrSplit3[i3])) {
                                                    str7 = "iowait";
                                                    c4 = 3;
                                                } else if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                    str7 = "irq";
                                                    c4 = 4;
                                                } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                    c4 = 5;
                                                } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                    c4 = 6;
                                                } else {
                                                    c4 = c4;
                                                    str7 = null;
                                                }
                                                if (str7 != null) {
                                                    fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                    strArr = strArrSplit3;
                                                    String str19 = string + str7;
                                                    if (map2 == map3) {
                                                        fFloatValue /= com.apm.insight.l.d.d();
                                                    }
                                                    map2.put(str19, Float.valueOf(fFloatValue));
                                                } else {
                                                    strArr = strArrSplit3;
                                                    str6 = str6;
                                                }
                                                if (c4 < 6) {
                                                    break;
                                                    break;
                                                } else {
                                                    i3 += 3;
                                                    strArrSplit3 = strArr;
                                                    str6 = str6;
                                                }
                                            }
                                            str3 = strTrim2;
                                            strTrim2 = str3;
                                            c = c2;
                                            c3 = 4;
                                            if (c >= c3) {
                                                break;
                                                String str110 = str9;
                                                jSONObject.put("anr_tag", strTrim2);
                                                jSONObject.put("anr_has_ago", String.valueOf(z3));
                                                jSONObject.put("anr_reason", str110);
                                                a(map5, jSONObject, "app");
                                                a(map3, jSONObject, "total");
                                                if (map4.isEmpty()) {
                                                    jSONObject.put("npth_anr_systemserver_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_systemserver_total", b(com.apm.insight.l.c.AnonymousClass1.a(map4).floatValue()));
                                                }
                                                if (map7.isEmpty()) {
                                                    jSONObject.put("npth_anr_kswapd_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_kswapd_total", b(com.apm.insight.l.c.AnonymousClass1.a(map7).floatValue()));
                                                }
                                                if (map.isEmpty()) {
                                                    jSONObject.put("npth_anr_dex2oat_total", "not found");
                                                } else {
                                                    jSONObject.put("npth_anr_dex2oat_total", b(com.apm.insight.l.c.AnonymousClass1.a(map).floatValue()));
                                                }
                                            }
                                            i4++;
                                            c5 = c;
                                            strArrSplit2 = strArrSplit2;
                                            length = length;
                                            str8 = str2;
                                            map6 = map;
                                            map7 = map7;
                                        }
                                    } catch (Throwable unused6) {
                                        map = map6;
                                    }
                                    i3 = i6 + 3;
                                    c4 = 0;
                                    while (i3 < strArrSplit3.length) {
                                        str7 = "softirq";
                                        if (c4 != 0) {
                                            if ("user".equalsIgnoreCase(strArrSplit3[i3])) {
                                                str7 = "user";
                                                c4 = 1;
                                            }
                                            if (str7 != null) {
                                                fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                strArr = strArrSplit3;
                                                String str111 = string + str7;
                                                if (map2 == map3) {
                                                    fFloatValue /= com.apm.insight.l.d.d();
                                                }
                                                map2.put(str111, Float.valueOf(fFloatValue));
                                            } else {
                                                strArr = strArrSplit3;
                                                str6 = str6;
                                            }
                                            if (c4 < 6) {
                                                break;
                                                break;
                                            } else {
                                                i3 += 3;
                                                strArrSplit3 = strArr;
                                                str6 = str6;
                                            }
                                        } else {
                                            if (c4 != 1) {
                                                if (c4 != 2) {
                                                    c4 = c4;
                                                    if ("iowait".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        str7 = "iowait";
                                                        c4 = 3;
                                                    } else if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        str7 = "irq";
                                                        c4 = 4;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str112 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str112, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else if (c4 != 3) {
                                                    c4 = c4;
                                                    if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        str7 = "irq";
                                                        c4 = 4;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str113 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str113, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else if (c4 != 4) {
                                                    c4 = c4;
                                                    if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 5;
                                                    } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                        c4 = 6;
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str114 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str114, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                } else {
                                                    c4 = c4;
                                                    if (c4 != 5) {
                                                        if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                                            c4 = 6;
                                                        }
                                                    }
                                                    if (str7 != null) {
                                                        fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                        strArr = strArrSplit3;
                                                        String str115 = string + str7;
                                                        if (map2 == map3) {
                                                            fFloatValue /= com.apm.insight.l.d.d();
                                                        }
                                                        map2.put(str115, Float.valueOf(fFloatValue));
                                                    } else {
                                                        strArr = strArrSplit3;
                                                        str6 = str6;
                                                    }
                                                    if (c4 < 6) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i3 += 3;
                                                        strArrSplit3 = strArr;
                                                        str6 = str6;
                                                    }
                                                }
                                            }
                                            c4 = c4;
                                            str7 = null;
                                            if (str7 != null) {
                                                fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                                strArr = strArrSplit3;
                                                String str116 = string + str7;
                                                if (map2 == map3) {
                                                    fFloatValue /= com.apm.insight.l.d.d();
                                                }
                                                map2.put(str116, Float.valueOf(fFloatValue));
                                            } else {
                                                strArr = strArrSplit3;
                                                str6 = str6;
                                            }
                                            if (c4 < 6) {
                                                break;
                                                break;
                                            } else {
                                                i3 += 3;
                                                strArrSplit3 = strArr;
                                                str6 = str6;
                                            }
                                        }
                                        if ("kernel".equalsIgnoreCase(strArrSplit3[i3])) {
                                            str7 = "kernel";
                                            c4 = 2;
                                        } else if ("iowait".equalsIgnoreCase(strArrSplit3[i3])) {
                                            str7 = "iowait";
                                            c4 = 3;
                                        } else if ("irq".equalsIgnoreCase(strArrSplit3[i3])) {
                                            str7 = "irq";
                                            c4 = 4;
                                        } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                            c4 = 5;
                                        } else if ("softirq".equalsIgnoreCase(strArrSplit3[i3])) {
                                            c4 = 6;
                                        } else {
                                            c4 = c4;
                                            str7 = null;
                                        }
                                        if (str7 != null) {
                                            fFloatValue = Float.valueOf(strArrSplit3[i3 - 1].replace(str6, "")).floatValue();
                                            strArr = strArrSplit3;
                                            String str117 = string + str7;
                                            if (map2 == map3) {
                                                fFloatValue /= com.apm.insight.l.d.d();
                                            }
                                            map2.put(str117, Float.valueOf(fFloatValue));
                                        } else {
                                            strArr = strArrSplit3;
                                            str6 = str6;
                                        }
                                        if (c4 < 6) {
                                            break;
                                            break;
                                        } else {
                                            i3 += 3;
                                            strArrSplit3 = strArr;
                                            str6 = str6;
                                        }
                                    }
                                } else {
                                    map = map6;
                                    map7 = map7;
                                }
                            }
                            map = map6;
                            map7 = map7;
                            c = 4;
                            c3 = 4;
                        }
                        str3 = strTrim2;
                    }
                    strTrim2 = str3;
                    c = c2;
                    c3 = 4;
                } else {
                    c2 = c5;
                    map = map6;
                    map7 = map7;
                    str2 = str8;
                    strTrim = strTrim3.trim();
                    if (strTrim.startsWith("Load:")) {
                        strArrSplit = strTrim.replace("Load:", "").trim().split("/");
                        if (3 == strArrSplit.length) {
                            while (i2 < strArrSplit.length) {
                                fArr[i2] = Float.valueOf(strArrSplit[i2]).floatValue();
                            }
                        }
                        c = 3;
                    } else {
                        c = c2;
                    }
                    c3 = 4;
                }
                if (c >= c3) {
                    break;
                }
            } else {
                map = map6;
                map7 = map7;
                str2 = str8;
                c = c5;
            }
            i4++;
            c5 = c;
            strArrSplit2 = strArrSplit2;
            length = length;
            str8 = str2;
            map6 = map;
            map7 = map7;
        }
        String str118 = str9;
        jSONObject.put("anr_tag", strTrim2);
        jSONObject.put("anr_has_ago", String.valueOf(z3));
        jSONObject.put("anr_reason", str118);
        a(map5, jSONObject, "app");
        a(map3, jSONObject, "total");
        if (map4.isEmpty()) {
            jSONObject.put("npth_anr_systemserver_total", "not found");
        } else {
            jSONObject.put("npth_anr_systemserver_total", b(com.apm.insight.l.c.AnonymousClass1.a(map4).floatValue()));
        }
        if (map7.isEmpty()) {
            jSONObject.put("npth_anr_kswapd_total", "not found");
        } else {
            jSONObject.put("npth_anr_kswapd_total", b(com.apm.insight.l.c.AnonymousClass1.a(map7).floatValue()));
        }
        if (map.isEmpty()) {
            jSONObject.put("npth_anr_dex2oat_total", "not found");
        } else {
            jSONObject.put("npth_anr_dex2oat_total", b(com.apm.insight.l.c.AnonymousClass1.a(map).floatValue()));
        }
    }

    private static void a(HashMap<String, Float> map, JSONObject jSONObject, String str) throws JSONException {
        String strConcat = "npth_anr_".concat(String.valueOf(str));
        if (map.isEmpty()) {
            jSONObject.put(strConcat + "_total", "not found");
            return;
        }
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        float fFloatValue5 = 0.0f;
        for (Map.Entry<String, Float> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.endsWith("user")) {
                fFloatValue += entry.getValue().floatValue();
            } else if (key.endsWith("kernel")) {
                fFloatValue2 += entry.getValue().floatValue();
            } else if (key.endsWith("iowait")) {
                fFloatValue3 += entry.getValue().floatValue();
            } else if (key.endsWith("irq")) {
                fFloatValue4 += entry.getValue().floatValue();
            } else if (key.endsWith("softirq")) {
                fFloatValue5 += entry.getValue().floatValue();
            }
        }
        float f = fFloatValue + fFloatValue2 + fFloatValue3 + fFloatValue4 + fFloatValue5;
        jSONObject.put(strConcat + "_total", b(f));
        jSONObject.put(strConcat + "_kernel_user_ratio", a(fFloatValue2, f));
        jSONObject.put(strConcat + "_iowait_user_ratio", a(fFloatValue3, f));
    }

    private static String a(float f, float f2) {
        if (f2 > 0.0f) {
            return a(f / f2);
        }
        return f > 0.0f ? "100%" : "0%";
    }

    private static String a(float f) {
        if (f <= 0.0f) {
            return "0%";
        }
        if (f <= 0.1f) {
            return "0% - 10%";
        }
        if (f <= 0.3f) {
            return "10% - 30%";
        }
        if (f <= 0.6f) {
            return "30% - 60%";
        }
        if (f <= 0.9f) {
            return "60% - 90%";
        }
        return "90% - 100%";
    }
}
