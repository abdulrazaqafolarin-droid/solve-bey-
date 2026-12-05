package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.e;
import com.apm.insight.k.h;
import com.apm.insight.l.f;
import com.apm.insight.l.j;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.l;
import com.apm.insight.runtime.m;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: compiled from: CrashCatchDispatcher.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class a implements Thread.UncaughtExceptionHandler {
    private static a a = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f682i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile ThreadLocal<Boolean> f683j = new ThreadLocal<>();
    private static volatile long l = 10000;
    private static ArrayList<b> m = new ArrayList<>();
    private Thread.UncaughtExceptionHandler b;
    private c c;
    private c d;
    private volatile int e = 0;
    private volatile int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f684g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ConcurrentHashMap<String, Object> f685h = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JSONArray f686k;

    private a() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public static a a() {
        if (a == null) {
            a = new a();
        }
        return a;
    }

    private void c(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    private void d() {
        synchronized (this) {
            this.f--;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (this.f != 0 && SystemClock.uptimeMillis() - jUptimeMillis < l) {
            SystemClock.sleep(50L);
        }
    }

    private static void e() {
        File fileA = j.a(e.g());
        File fileA2 = j.a();
        if (f.b(fileA) && f.b(fileA2)) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (!h.a() && SystemClock.uptimeMillis() - jUptimeMillis < l) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    private static int f() {
        int iA = 0;
        for (int i2 = 0; i2 < m.size(); i2++) {
            try {
                try {
                    iA |= m.get(i2).a();
                } catch (Throwable th) {
                    com.apm.insight.c.a();
                    com.apm.insight.runtime.j.a(th, "NPTH_CATCH");
                }
            } catch (Throwable unused) {
            }
        }
        return iA;
    }

    private static Throwable g() {
        for (int i2 = 0; i2 < m.size(); i2++) {
            try {
                m.get(i2);
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    public final void b(c cVar) {
        this.d = cVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }

    private static boolean b(Thread thread, Throwable th) {
        ICrashFilter iCrashFilterB = e.b().b();
        if (iCrashFilterB != null) {
            try {
                if (!iCrashFilterB.onJavaCrashFilter(th, thread)) {
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    public static void c(final String str) {
        if (str == null) {
            return;
        }
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("data", (Object) str);
                        aVar.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a aVarA = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, aVar);
                        if (aVarA != null) {
                            com.apm.insight.k.d.a().c(aVarA.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static boolean c() {
        Boolean bool = f683j.get();
        return bool != null && bool.booleanValue();
    }

    public final void a(c cVar) {
        this.c = cVar;
    }

    public final boolean b(String str) {
        return this.f684g.containsKey(str);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cc A[Catch: all -> 0x01d0, TRY_LEAVE, TryCatch #6 {all -> 0x01d0, blocks: (B:101:0x01c6, B:103:0x01cc), top: B:153:0x01c6 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:115:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:157:0x01a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:82:0x018b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v24, types: [int] */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v40, types: [int] */
    /* JADX WARN: Type inference failed for: r0v42, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.apm.insight.g.a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [int] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [long] */
    /* JADX WARN: Type inference failed for: r5v10, types: [long] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [long] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [long] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.apm.insight.g.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private Throwable a(Thread thread, Throwable th) {
        boolean zC;
        boolean z;
        CrashType crashType;
        ?? r2;
        ?? r5;
        ?? r4;
        boolean z2;
        ?? r3;
        ?? r6;
        ?? r7;
        String strA;
        ?? r8;
        c cVar;
        boolean z3;
        if (this.e >= 3) {
            return null;
        }
        this.e++;
        this.f++;
        if (f682i) {
            f683j.set(Boolean.TRUE);
        }
        f682i = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = false;
        boolean z5 = (com.apm.insight.runtime.a.b.c() == -1 || jCurrentTimeMillis - com.apm.insight.runtime.a.b.c() <= e.i().getLaunchCrashInterval()) && !(e.n() && e.q() == 0);
        try {
            zC = com.apm.insight.l.m.c(th);
            if (zC) {
                try {
                    if (com.apm.insight.l.m.d(th)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } catch (Throwable unused) {
                    z = false;
                }
            } else {
                z3 = false;
            }
            z = z3;
        } catch (Throwable unused2) {
            zC = false;
        }
        try {
            if (z5) {
                try {
                    crashType = CrashType.LAUNCH;
                } catch (Throwable th2) {
                    th = th2;
                    z2 = false;
                    r2 = z;
                    r5 = jCurrentTimeMillis;
                    r4 = 1;
                    try {
                        if (!com.apm.insight.l.m.c(th)) {
                            com.apm.insight.a.a(th);
                        }
                        if (!z4) {
                            if (r2 != 0) {
                                a(thread, th, z5, r5);
                            }
                            e();
                            d();
                            c(thread, th);
                            return null;
                        }
                        synchronized (this) {
                            this.f -= r4;
                            this.e -= r4;
                            return g();
                        }
                    } catch (Throwable th3) {
                        if (!z4) {
                            if (r2 != 0 && !z2) {
                                try {
                                    a(thread, th, z5, r5);
                                } catch (Throwable unused3) {
                                    throw th3;
                                }
                            }
                            e();
                            d();
                            c(thread, th);
                            throw th3;
                        }
                        synchronized (this) {
                            this.f -= r4;
                            this.e -= r4;
                            return g();
                        }
                    }
                }
            } else {
                try {
                    crashType = CrashType.JAVA;
                } catch (Throwable th4) {
                    th = th4;
                    r2 = z;
                    r5 = jCurrentTimeMillis;
                    r4 = 1;
                    z2 = false;
                    if (!com.apm.insight.l.m.c(th)) {
                        com.apm.insight.a.a(th);
                    }
                    if (!z4) {
                        if (r2 != 0) {
                            a(thread, th, z5, r5);
                        }
                        e();
                        d();
                        c(thread, th);
                        return null;
                    }
                    synchronized (this) {
                        this.f -= r4;
                        this.e -= r4;
                        return g();
                    }
                }
            }
            String strA2 = e.a(jCurrentTimeMillis, crashType, zC, false);
            File file = new File(j.a(e.g()), strA2);
            ?? r9 = "logEventStack";
            String strA3 = a(new File(file, "logEventStack"), th, thread, z);
            boolean z6 = (f() & 1) != 0 || (strA3 != null && e.i().isCrashIgnored(strA3));
            try {
                JSONArray jSONArrayA = com.apm.insight.entity.b.a(th, thread, file);
                this.f686k = jSONArrayA;
                if (jSONArrayA == null || z6) {
                    try {
                        strA = e.a(jCurrentTimeMillis, z5 ? CrashType.LAUNCH : CrashType.JAVA, zC, true);
                        File file2 = new File(j.a(e.g()), strA);
                        file.renameTo(file2);
                        new File(file2, "logEventStack");
                        r8 = "logEventStack";
                    } catch (Throwable th5) {
                        th = th5;
                        z2 = false;
                        r3 = z;
                        r6 = jCurrentTimeMillis;
                        r7 = 1;
                        z4 = z6;
                        r2 = r3;
                        r4 = r7;
                        r5 = r6;
                        if (!com.apm.insight.l.m.c(th)) {
                            com.apm.insight.a.a(th);
                        }
                        if (!z4) {
                            if (r2 != 0 && !z2) {
                                a(thread, th, z5, r5);
                            }
                            e();
                            d();
                            c(thread, th);
                            return null;
                        }
                        synchronized (this) {
                            this.f -= r4;
                            this.e -= r4;
                        }
                        return g();
                    }
                } else {
                    strA = strA2;
                    r8 = jSONArrayA;
                }
                com.apm.insight.a.d();
                com.apm.insight.k.b.a().b();
                z2 = com.apm.insight.runtime.a.a("exception_modules", "oom_callback") == 1;
                if (z && z2) {
                    r8 = z5;
                    r9 = jCurrentTimeMillis;
                    try {
                        a(thread, th, r8, r9);
                    } catch (Throwable th6) {
                        th = th6;
                        r3 = z;
                        r6 = jCurrentTimeMillis;
                        r7 = 1;
                        z4 = z6;
                        r2 = r3;
                        r4 = r7;
                        r5 = r6;
                        if (!com.apm.insight.l.m.c(th)) {
                            com.apm.insight.a.a(th);
                        }
                        if (!z4) {
                            if (r2 != 0) {
                                a(thread, th, z5, r5);
                            }
                            e();
                            d();
                            c(thread, th);
                            return null;
                        }
                        synchronized (this) {
                            this.f -= r4;
                            this.e -= r4;
                            return g();
                        }
                    }
                }
                ?? ValueOf = String.valueOf(z5);
                com.apm.insight.a.a((Object) "[uncaughtException] isLaunchCrash=".concat(ValueOf));
                com.apm.insight.a.a.a();
                boolean zB = b(thread, th);
                try {
                    if (!zB || (cVar = this.c) == null || !z5) {
                        ValueOf = z;
                        r9 = jCurrentTimeMillis;
                        r8 = 1;
                        if (zB) {
                            ?? r10 = this.d;
                            if (r10 != 0) {
                                ValueOf = ValueOf;
                                r8 = r8;
                                r9 = r9;
                                r10.a(r9, thread, th, strA, strA3, z6);
                                com.apm.insight.a.a((Object) ("[uncaughtException] mLaunchCrashDisposer " + th.toString()));
                                ValueOf = ValueOf;
                                r8 = r8;
                                r9 = r9;
                            }
                        }
                        if (!z6) {
                            if (ValueOf != 0 && !z2) {
                                a(thread, th, z5, r9);
                            }
                            e();
                            d();
                            c(thread, th);
                            return null;
                        }
                        synchronized (this) {
                            this.f -= r8;
                            this.e -= r8;
                        }
                        return g();
                    }
                    ValueOf = z;
                    r9 = jCurrentTimeMillis;
                    r8 = 1;
                    cVar.a(jCurrentTimeMillis, thread, th, strA, strA3, z6);
                    com.apm.insight.a.a((Object) ("[uncaughtException] mLaunchCrashDisposer " + th.toString()));
                    ValueOf = ValueOf;
                    r8 = r8;
                    r9 = r9;
                    if (!z6) {
                        if (ValueOf != 0) {
                            a(thread, th, z5, r9);
                        }
                        e();
                        d();
                        c(thread, th);
                        return null;
                    }
                    synchronized (this) {
                        this.f -= r8;
                        this.e -= r8;
                        return g();
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r3 = ValueOf;
                    r7 = r8;
                    r6 = r9;
                    z4 = z6;
                    r2 = r3;
                    r4 = r7;
                    r5 = r6;
                    if (!com.apm.insight.l.m.c(th)) {
                        com.apm.insight.a.a(th);
                    }
                    if (!z4) {
                        if (r2 != 0) {
                            a(thread, th, z5, r5);
                        }
                        e();
                    } else {
                        synchronized (this) {
                            this.f -= r4;
                            this.e -= r4;
                            return g();
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                r3 = z;
                r6 = jCurrentTimeMillis;
                r7 = 1;
                z2 = false;
            }
        } catch (Throwable unused4) {
        }
    }

    public static boolean b() {
        return f682i;
    }

    private String a(File file, Throwable th, Thread thread, boolean z) {
        String absolutePath = file.getAbsolutePath();
        this.f685h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.c(absolutePath);
        } catch (Throwable unused) {
        }
        String strA = null;
        if (z) {
            int iH = NativeImpl.h(absolutePath);
            if (iH > 0) {
                try {
                    e.g();
                    NativeImpl.a(iH, com.apm.insight.l.a.b());
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, th.getMessage());
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.a(iH, ": ");
                        NativeImpl.a(iH, th.getMessage());
                    }
                    NativeImpl.a(iH, "\n");
                    NativeImpl.a(iH, thread.getName());
                    NativeImpl.a(iH, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.a(iH, "stack:");
                    NativeImpl.a(iH, "\n");
                } catch (Throwable unused3) {
                }
                com.apm.insight.l.m.a(th, iH);
                NativeImpl.b(iH);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                try {
                    StringBuilder sb = new StringBuilder();
                    e.g();
                    sb.append(com.apm.insight.l.a.b());
                    sb.append("\n");
                    fileOutputStream.write(sb.toString().getBytes());
                    fileOutputStream.write((th.getMessage() + "\n").getBytes());
                    fileOutputStream.write((th + "\n").getBytes());
                    fileOutputStream.write((thread.getName() + "\n").getBytes());
                } catch (Throwable unused4) {
                }
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused5) {
                }
                try {
                    strA = com.apm.insight.l.m.a(th, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new com.apm.insight.l.e.a() { // from class: com.apm.insight.g.a.1
                        private boolean a = false;

                        @Override // com.apm.insight.l.e.a
                        public final boolean a(String str) {
                            if (!this.a && str.contains("android.os.Looper.loop")) {
                                this.a = true;
                            }
                            return !this.a;
                        }
                    } : new com.apm.insight.l.e.a());
                    com.apm.insight.a.a((Closeable) fileOutputStream);
                } catch (Throwable th2) {
                    try {
                        th.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th2 + "\n").getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                        } catch (Throwable unused6) {
                        }
                    }
                }
                com.apm.insight.a.a((Closeable) fileOutputStream);
            } catch (Throwable unused7) {
            }
        }
        return strA;
    }

    public final void a(Thread thread, Throwable th, boolean z, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> listC;
        CrashType crashType;
        if (z) {
            listC = l.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            listC = l.a().c();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : listC) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                if (iCrashCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iCrashCallback).a(crashType, com.apm.insight.l.m.a(th), thread, this.f686k);
                } else {
                    iCrashCallback.onCrash(crashType, com.apm.insight.l.m.a(th), thread);
                }
                aVar.b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
                aVar.b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        }
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> listA = l.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        for (IOOMCallback iOOMCallback : listA) {
            try {
                if (iOOMCallback instanceof com.apm.insight.b) {
                    ((com.apm.insight.b) iOOMCallback).a(crashType, th, thread, j2, this.f686k);
                } else {
                    iOOMCallback.onCrash(crashType, th, thread, j2);
                }
            } catch (Throwable th2) {
                com.apm.insight.a.b(th2);
            }
        }
    }

    public final void a(String str) {
        this.f684g.put(str, new Object());
    }

    public static void a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            m.a().a(new Runnable() { // from class: com.apm.insight.g.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.apm.insight.entity.a aVarA = com.apm.insight.entity.a.a(System.currentTimeMillis(), e.g(), th);
                        aVarA.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a aVarA2 = com.apm.insight.runtime.a.f.a().a(CrashType.CUSTOM_JAVA, aVarA);
                        if (aVarA2 != null) {
                            com.apm.insight.k.d.a().c(aVarA2.c());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void a(long j2) {
        l = j2;
    }
}
