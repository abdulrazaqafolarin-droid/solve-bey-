package cn.jiguang.m;

import android.content.Context;
import cn.jiguang.p.f;
import cn.jiguang.t.g;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d extends cn.jiguang.h.a {
    private Context a;
    private cn.jiguang.n.a b;

    public static final class a {
        private static final d a = new d();
    }

    private d() {
    }

    public static d d() {
        return a.a;
    }

    @Override // cn.jiguang.h.a
    public String b(Context context) {
        this.a = context;
        f.a = true;
        return "JWakeReport";
    }

    @Override // cn.jiguang.h.a
    public boolean c(Context context, String str) {
        return cn.jiguang.h.b.a(context, str);
    }

    @Override // cn.jiguang.h.a
    public void e(Context context, String str) {
        if (this.b.w) {
            JSONArray jSONArrayB = cn.jiguang.p.c.b(context);
            if (jSONArrayB == null || jSONArrayB.length() == 0) {
                cn.jiguang.r.f.c("JWakeReport", "no report wakeData");
            } else {
                cn.jiguang.r.f.c("JWakeReport", "report wakeData:" + jSONArrayB);
                g.a(context, jSONArrayB);
                cn.jiguang.p.c.c(context);
                cn.jiguang.h.b.b(context, true);
                super.e(context, str);
            }
        } else {
            cn.jiguang.r.f.i("JWakeReport", "server set do not report wake data.");
        }
        if (!this.b.x) {
            cn.jiguang.r.f.i("JWakeReport", "server set do not report waked data.");
            return;
        }
        JSONArray jSONArrayA = f.a(context);
        if (jSONArrayA == null || jSONArrayA.length() == 0) {
            cn.jiguang.r.f.c("JWakeReport", "no report wakedData");
            return;
        }
        cn.jiguang.r.f.c("JWakeReport", "report wakedData:" + jSONArrayA);
        g.a(context, jSONArrayA);
        f.b(context);
        cn.jiguang.h.b.b(context, true);
        super.e(context, str);
    }

    @Override // cn.jiguang.h.a
    public boolean b(Context context, String str) {
        return true;
    }

    @Override // cn.jiguang.h.a
    public void d(Context context, String str) {
        this.b = cn.jiguang.p.b.b(context);
        super.d(context, str);
    }
}
