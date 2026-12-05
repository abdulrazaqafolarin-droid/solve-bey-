package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.extractor.AacUtil;
import cn.jiguang.e.l;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g {
    private Context a;
    private cn.jiguang.ad.a b;
    private long c;
    private volatile boolean d;

    public static final class a {
        private static final g a = new g();
    }

    private g() {
        this.b = new cn.jiguang.ad.a() { // from class: cn.jiguang.z.g.1
            @Override // cn.jiguang.ad.a
            public void a(Message message) {
                cn.jiguang.r.f.c("PeriodWorker", "time is up, next period=" + (h.b().h() * 1000));
                g gVar = g.this;
                gVar.e(gVar.a);
            }
        };
        this.a = cn.jiguang.ar.d.a();
    }

    private boolean c(Context context) {
        if (!cn.jiguang.e.j.a(context)) {
            return false;
        }
        cn.jiguang.r.f.c("PeriodWorker", "push unregistered, stop period task");
        b(context);
        return true;
    }

    private void d(Context context) {
        this.c = SystemClock.elapsedRealtime();
        if (((Boolean) l.a(context, cn.jiguang.e.g.ar())).booleanValue()) {
            cn.jiguang.z.a.a(context);
        } else {
            cn.jiguang.z.a.b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Context context) {
        cn.jiguang.r.f.c("PeriodWorker", "periodTask...");
        if (cn.jiguang.q.h.b()) {
            cn.jiguang.r.f.d("PeriodWorker", "[key-step]Your sdk is disabled already, no receiver task can be handled.");
            return;
        }
        if (c(context)) {
            return;
        }
        d(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", false);
        bundle.putLong("delay_time", 0L);
        a(context, false);
        h.b().a(bundle);
        c.a().a(context, 19, 0, "periodTask");
        cn.jiguang.i.a.a(context, "periodtask", null);
    }

    public void b() {
        if (c(this.a)) {
            return;
        }
        this.c = SystemClock.elapsedRealtime();
        cn.jiguang.z.a.a(this.a);
        cn.jiguang.ad.b.a().a(AacUtil.AAC_ELD_MAX_RATE_BYTES_PER_SECOND, h.b().g() * 1000, this.b);
    }

    public static g a() {
        return a.a;
    }

    public void b(Context context) {
        cn.jiguang.r.f.c("PeriodWorker", "PeriodWorker stop");
        this.d = true;
        this.c = 0L;
        cn.jiguang.ad.b.a().b(AacUtil.AAC_ELD_MAX_RATE_BYTES_PER_SECOND);
        if (context == null) {
            context = this.a;
        }
        if (context != null) {
            cn.jiguang.z.a.a(context);
        }
    }

    public void a(Context context) {
        Context contextA = cn.jiguang.ar.d.a(context);
        this.a = contextA;
        if (c(contextA)) {
            return;
        }
        this.d = false;
        cn.jiguang.ad.b.a().a(AacUtil.AAC_ELD_MAX_RATE_BYTES_PER_SECOND, h.b().g() * 1000, this.b);
    }

    public void a(Context context, boolean z) {
        cn.jiguang.r.f.f("PeriodWorker", "PeriodWorker resume");
        if (c(context)) {
            return;
        }
        if (this.d) {
            z = true;
        }
        if (this.c > 0 && SystemClock.elapsedRealtime() > this.c + ((long) ((h.b().g() + 5) * 1000))) {
            cn.jiguang.r.f.f("PeriodWorker", "schedule time is expired, execute now");
            a(context);
            e(context);
        } else if (!z) {
            cn.jiguang.r.f.c("PeriodWorker", "need not change period task");
        } else {
            a(context);
            d(context);
        }
    }
}
