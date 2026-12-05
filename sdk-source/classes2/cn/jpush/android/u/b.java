package cn.jpush.android.u;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class b {
    protected a a;
    protected cn.jpush.android.d.d b;
    protected cn.jpush.android.t.a c;
    protected Context d;
    protected int e;
    private cn.jpush.android.s.c f;

    public interface a {
        void a(Context context, View view);

        void a(Context context, View view, Object obj);
    }

    public b(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        this.c = aVar;
        this.b = dVar;
        this.d = context;
        this.e = i2;
    }

    private void c(View view) {
        view.setOnTouchListener(new cn.jpush.android.s.b(this, null, this.b.aH, new cn.jpush.android.s.b.a() { // from class: cn.jpush.android.u.b.3
            @Override // cn.jpush.android.s.b.a
            public void a(View view2, Object obj) {
                b bVar = b.this;
                a aVar = bVar.a;
                if (aVar != null) {
                    aVar.a(bVar.d, view2, bVar.b);
                }
            }

            @Override // cn.jpush.android.s.b.a
            public boolean a(Object obj) {
                return true;
            }
        }));
    }

    public int a(int i2) {
        return n.b(this.d, i2);
    }

    public int b(int i2) {
        return n.c(this.d, i2);
    }

    public abstract void c();

    public abstract void d();

    public abstract View e();

    public abstract boolean f();

    public abstract void g();

    public void h() {
        try {
            View viewE = e();
            cn.jpush.android.t.a aVarK = k();
            if (aVarK != null && viewE != null) {
                a(viewE);
                int i2 = this.e;
                if (10 == i2 || 11 == i2 || 40 == i2) {
                    c(viewE);
                    b(viewE);
                    return;
                }
                return;
            }
            Logger.w("BaseInAppWrapper", "startViewAnimation param is null, view:" + viewE + "config:" + aVarK);
        } catch (Throwable th) {
            Logger.w("BaseInAppWrapper", "start in-app with animation error. " + th.getMessage());
        }
    }

    public void i() {
        cn.jpush.android.s.c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        }
    }

    public cn.jpush.android.d.d j() {
        return this.b;
    }

    public cn.jpush.android.t.a k() {
        return this.c;
    }

    public static b a(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i2) {
        if (i2 == 10 || i2 == 11) {
            return new cn.jpush.android.u.a(context, aVar, dVar, i2);
        }
        if (i2 == 20 || i2 == 21) {
            return new d(context, aVar, dVar, i2);
        }
        if (i2 == 30 || i2 == 31) {
            return new c(context, aVar, dVar, i2);
        }
        if (i2 != 40) {
            return null;
        }
        return new f(context, aVar, dVar, i2);
    }

    private void b(final View view) {
        if (this.f == null) {
            this.f = new cn.jpush.android.s.c();
        }
        long jE = (long) (this.c.e() + this.c.f());
        Logger.d("BaseInAppWrapper", "configAutoDismiss autoTickTime: " + jE);
        this.f.a(new cn.jpush.android.s.c.a() { // from class: cn.jpush.android.u.b.2
            @Override // cn.jpush.android.s.c.a
            public void a() {
                try {
                    Logger.d("BaseInAppWrapper", "dismiss timer reach, dismiss notify inapp message");
                    cn.jpush.android.r.a.a(view, new Point(0, -n.a(b.this.d, 94)), (long) b.this.c.g(), new cn.jpush.android.r.a.InterfaceC0034a() { // from class: cn.jpush.android.u.b.2.1
                        @Override // cn.jpush.android.r.a.InterfaceC0034a
                        public void a() {
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            b bVar = b.this;
                            a aVar = bVar.a;
                            if (aVar != null) {
                                aVar.a(bVar.d, view, bVar.b);
                            }
                        }
                    });
                } catch (Throwable th) {
                    Logger.w("BaseInAppWrapper", "in-app slide to dismiss error." + th.getMessage());
                }
            }
        }, jE, 1000L);
    }

    public static boolean c(int i2) {
        return 10 == i2 || 11 == i2;
    }

    private void a(final View view) {
        Point point = new Point(0, -n.a(this.d, 94));
        Point point2 = new Point(0, 0);
        long jF = (long) this.c.f();
        Logger.d("BaseInAppWrapper", "slideIntoView startPoint: " + point + ", endPoint: " + point2 + ", toShowTime: " + jF);
        cn.jpush.android.r.a.a(view, point, point2, jF, new cn.jpush.android.r.a.InterfaceC0034a() { // from class: cn.jpush.android.u.b.1
            @Override // cn.jpush.android.r.a.InterfaceC0034a
            public void a() {
                Logger.d("BaseInAppWrapper", "notify inapp show animation end");
                b bVar = b.this;
                a aVar = bVar.a;
                if (aVar != null) {
                    aVar.a(bVar.d, view);
                }
            }
        });
    }

    public void a(a aVar) {
        this.a = aVar;
    }
}
