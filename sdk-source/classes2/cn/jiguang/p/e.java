package cn.jiguang.p;

import android.content.Context;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private cn.jiguang.n.a a;
    private cn.jiguang.o.a b;
    private cn.jiguang.o.b c;
    private long d;

    public static final class a {
        private static final e a = new e();
    }

    private e() {
        this.d = System.currentTimeMillis();
    }

    public static e a() {
        return a.a;
    }

    private synchronized cn.jiguang.o.a b(Context context) {
        try {
            cn.jiguang.o.b bVar = this.c;
            if (bVar == null || bVar.getState() == Thread.State.TERMINATED) {
                this.c = new cn.jiguang.o.b("jg_wk_thread");
            }
            if (this.c.getState() == Thread.State.NEW) {
                this.c.start();
                this.b = null;
            }
            if (this.b == null) {
                this.b = new cn.jiguang.o.a(context, this.c.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    private void b(Context context, cn.jiguang.n.c cVar) {
        cn.jiguang.r.f.c("JWakeTaskHelper", "the delay w task time up, start to process it, tPkg: " + cVar.a);
        List<cn.jiguang.n.b> listA = cn.jiguang.m.a.a(context, (List<cn.jiguang.n.c>) new ArrayList<cn.jiguang.n.c>(cVar) { // from class: cn.jiguang.p.e.1
            final /* synthetic */ cn.jiguang.n.c a;

            {
                this.a = cVar;
                add(cVar);
            }
        });
        if (listA == null || listA.isEmpty()) {
            return;
        }
        c.a(context, this.a, listA);
        cn.jiguang.n.a aVar = this.a;
        if ((aVar.w || aVar.x) && !listA.isEmpty()) {
            a(context);
        }
    }

    public void a(Context context) {
        try {
            if (cn.jiguang.d.a.f(context) <= 0) {
                cn.jiguang.r.f.c("JWakeTaskHelper", "[First Wake] not registered yet, skip first wake report");
            } else if (cn.jiguang.h.b.f(context)) {
                cn.jiguang.r.f.c("JWakeTaskHelper", "[First Wake] first wake already reported, skip");
            } else {
                cn.jiguang.r.f.c("JWakeTaskHelper", "[First Wake] first wake detected, trigger immediate report");
                cn.jiguang.m.d.d().a(context);
            }
        } catch (Throwable th) {
            cn.jiguang.r.f.i("JWakeTaskHelper", "[First Wake] checkAndTriggerFirstWakeReport error:" + th.getMessage());
        }
    }

    public void a(Context context, int i2, Object obj) {
        if (i2 == 1000 && (obj instanceof cn.jiguang.n.c)) {
            b(context, (cn.jiguang.n.c) obj);
        }
    }

    public void a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.c> list) {
        this.a = aVar;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (cn.jiguang.n.c cVar : list) {
                if (a(cVar.f233k * 1000)) {
                    arrayList.add(cVar);
                    a(context, cVar);
                }
            }
            if (!arrayList.isEmpty()) {
                list.removeAll(arrayList);
            }
        }
        int size = list != null ? list.size() : 0;
        cn.jiguang.r.f.c("JWakeTaskHelper", "start w task, wakeTarget size: " + size + ", dWakeTarget size: " + arrayList.size());
        if (size > 0) {
            List<cn.jiguang.n.b> listA = cn.jiguang.m.a.a(context, list);
            c.a(context, this.a, listA);
            if (aVar.w || aVar.x) {
                if (listA == null || !listA.isEmpty()) {
                    a(context);
                }
            }
        }
    }

    private void a(Context context, cn.jiguang.n.c cVar) {
        long jMax = Math.max(0L, ((long) (cVar.f233k * 1000)) - Math.max(0L, System.currentTimeMillis() - this.d));
        Message messageObtain = Message.obtain();
        messageObtain.what = 1000;
        messageObtain.obj = cVar;
        b(context).sendMessageDelayed(messageObtain, jMax);
        cn.jiguang.r.f.c("JWakeTaskHelper", "add delay w task, delayTime: " + jMax + ", tPkg: " + cVar.a);
    }

    public void a(Context context, List<cn.jiguang.n.c> list) {
        cn.jiguang.n.a aVarB = b.b(context);
        a(context, aVarB, cn.jiguang.m.a.a(context, aVarB, list));
    }

    public void a(Context context, boolean z) {
        if (z) {
            this.d = System.currentTimeMillis();
        }
    }

    public boolean a(int i2) {
        return cn.jiguang.v.b.b.get() && i2 > 0 && System.currentTimeMillis() - this.d < ((long) i2);
    }
}
