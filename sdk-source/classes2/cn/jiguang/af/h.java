package cn.jiguang.af;

import android.content.Context;
import cn.jiguang.api.ReportCallBack;
import cn.jpush.android.api.InAppSlotParams;
import java.io.File;
import java.io.FilenameFilter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class h implements Thread.UncaughtExceptionHandler {
    private static h a = new h();
    private volatile Thread d;
    private String e;
    private Thread.UncaughtExceptionHandler b = null;
    private volatile boolean c = false;
    private g f = new g();

    private h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return "sentry" + File.separator + cn.jiguang.ar.f.a() + ".envelope";
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        cn.jiguang.r.f.c("SentryCrashHandler", "uncaughtException");
        if (this.d == Thread.currentThread()) {
            cn.jiguang.r.f.m("SentryCrashHandler", "reentrant dispatch, break handler loop");
            return;
        }
        this.d = Thread.currentThread();
        try {
            a(b(thread, th));
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.b;
            if (uncaughtExceptionHandler != this && uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } finally {
            this.d = null;
        }
    }

    public static h a() {
        return a;
    }

    private Throwable b(Thread thread, Throwable th) {
        cn.jiguang.ag.c cVar = new cn.jiguang.ag.c();
        cVar.a(Boolean.FALSE);
        cVar.a("UncaughtExceptionHandler");
        return new c(cVar, th, thread);
    }

    public synchronized void b() {
        cn.jiguang.r.f.c("SentryCrashHandler", "setUncaughtExceptionHandler");
        if (Thread.getDefaultUncaughtExceptionHandler() == this) {
            return;
        }
        if (this.c) {
            return;
        }
        this.b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.c = true;
    }

    private JSONObject a(Context context, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "sentry_crash_log");
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = d.a(context, th);
            if (jSONObjectA != null && jSONObjectA.length() != 0) {
                jSONObject2.put("sentry_envelope_item_header", d.a(InAppSlotParams.SLOT_KEY.EVENT));
                jSONObject2.put("sentry_envelope_item", jSONObjectA);
                jSONArray.put(jSONObject2);
                jSONObject.put("sentry_envelope_header", d.a(true));
                JSONObject jSONObject3 = new JSONObject();
                cn.jiguang.ag.i iVarA = this.f.a();
                iVarA.a(cn.jiguang.ag.i.a.Crashed, "", true);
                jSONObject3.put("sentry_envelope_item_header", d.a("session"));
                jSONObject3.put("sentry_envelope_item", d.a(context, iVarA));
                jSONArray.put(jSONObject3);
                jSONObject.put("sentry_envelope_items", jSONArray);
                return jSONObject;
            }
            return null;
        } catch (Throwable th2) {
            cn.jiguang.r.f.l("SentryCrashHandler", "generalJSONLog error : " + th2.getMessage());
            return null;
        }
    }

    public void b(final Context context) {
        cn.jiguang.aq.d.a("DELAY_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.af.h.2
            @Override // cn.jiguang.aq.b
            public void a() {
                File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + "sentry");
                if (file.exists() && file.isDirectory() && file.canWrite() && file.canRead()) {
                    for (File file2 : file.listFiles(new FilenameFilter() { // from class: cn.jiguang.af.h.2.1
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file3, String str) {
                            return str.endsWith(".envelope");
                        }
                    })) {
                        String str = "sentry" + File.separator + file2.getName();
                        JSONObject jSONObjectA = cn.jiguang.ar.j.a(str);
                        if (jSONObjectA != null) {
                            h.this.a(context, jSONObjectA, str);
                        }
                    }
                }
            }
        }, 10000L);
    }

    public void a(final Context context) {
        cn.jiguang.r.f.c("SentryCrashHandler", "init");
        this.f.b();
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.af.h.1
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
            @Override // cn.jiguang.aq.b
            public void a() {
                try {
                    cn.jiguang.ag.i iVarA = h.this.f.a();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sentry_envelope_header", d.a(false));
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sentry_envelope_item_header", d.a("session"));
                    jSONObject2.put("sentry_envelope_item", d.a(context, iVarA));
                    jSONArray.put(jSONObject2);
                    jSONObject.put("sentry_envelope_items", jSONArray);
                    jSONObject.put("type", "sentry_crash_log");
                    cn.jiguang.r.f.c("SentryCrashHandler", "session is " + jSONObject.toString());
                    h hVar = h.this;
                    hVar.e = hVar.c();
                    cn.jiguang.ar.j.a(h.this.e, jSONObject);
                    h hVar2 = h.this;
                    hVar2.a(context, jSONObject, hVar2.e);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void a(final Context context, final JSONObject jSONObject, final String str) {
        if (context == null) {
            cn.jiguang.r.f.i("SentryCrashHandler", "Action - reportCrashLog context is null");
            return;
        }
        if (cn.jiguang.d.b.a(context)) {
            try {
                cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.af.h.3
                    @Override // cn.jiguang.aq.b
                    public void a() {
                        cn.jiguang.t.g.a(context, jSONObject, new ReportCallBack() { // from class: cn.jiguang.af.h.3.1
                            @Override // cn.jiguang.api.ReportCallBack
                            public void onFinish(int i2) {
                                if (i2 == 0) {
                                    cn.jiguang.ar.j.d(str);
                                }
                            }
                        });
                    }
                });
            } catch (Throwable th) {
                cn.jiguang.r.f.l("SentryCrashHandler", "report crash e:" + th);
            }
        }
    }

    public void a(Thread thread, Throwable th) {
        cn.jiguang.r.f.c("SentryCrashHandler", "handleException catch exception");
        a(th);
    }

    public void a(Throwable th) {
        Context contextA = cn.jiguang.ar.d.a(null);
        if (contextA == null) {
            cn.jiguang.r.f.i("SentryCrashHandler", "handleException context is null");
            return;
        }
        d.b(contextA, th);
        if (i.a()) {
            try {
                JSONObject jSONObjectA = a(contextA, th);
                if (jSONObjectA == null) {
                    return;
                }
                cn.jiguang.r.f.c("SentryCrashHandler", "crash log is : " + jSONObjectA.toString());
                String strC = c();
                this.e = strC;
                cn.jiguang.ar.j.a(strC, jSONObjectA);
                a(contextA, jSONObjectA, this.e);
            } catch (Throwable unused) {
            }
        }
    }
}
