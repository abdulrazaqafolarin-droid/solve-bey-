package cn.jiguang.af;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static a a;
    private static final Object b = new Object();

    public static void a() {
        synchronized (b) {
            try {
                a aVar = a;
                if (aVar != null) {
                    aVar.interrupt();
                    a = null;
                    cn.jiguang.r.f.c("AnrHelper", "AnrHelper removed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(cn.jiguang.ag.a aVar) {
        cn.jiguang.ag.c cVar = new cn.jiguang.ag.c();
        cVar.a("ANR");
        h.a().a(new c(cVar, aVar, aVar.a(), true));
    }

    public static void a(Context context) {
        synchronized (b) {
            try {
                a aVar = a;
                if (aVar != null && aVar.isAlive()) {
                    cn.jiguang.r.f.c("AnrHelper", "AnrHelper already started.");
                    return;
                }
                a = null;
                a aVar2 = new a(10000L, false, new a.InterfaceC0012a() { // from class: cn.jiguang.af.b.1
                    @Override // cn.jiguang.af.a.InterfaceC0012a
                    public void a(cn.jiguang.ag.a aVar3) {
                        b.b(aVar3);
                    }
                }, context);
                a = aVar2;
                aVar2.start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
