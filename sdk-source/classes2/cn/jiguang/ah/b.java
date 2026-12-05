package cn.jiguang.ah;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.ar.j;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static String a = "ex_stat.catch.";
    private static String b = "ex_stat.catch.";
    private Context c;

    public static final class a {
        private static final b a = new b();
    }

    private b() {
    }

    public void b() {
        final long jLongValue = ((Long) l.a(this.c, g.f())).longValue();
        if (0 == jLongValue) {
            jLongValue = System.currentTimeMillis();
            l.a(this.c, (g<?>[]) new g[]{g.f().a(Long.valueOf(jLongValue))});
        }
        if (System.currentTimeMillis() - jLongValue < JConstants.DAY) {
            f.c("ExceptMonitorManager", "it not business time, interval: 86400000");
        } else {
            cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.b.1
                @Override // cn.jiguang.aq.b
                public void a() {
                    try {
                        synchronized (b.class) {
                            cn.jiguang.ah.a.a(b.this.c, jLongValue, JConstants.DAY);
                            a(b.b);
                            a(b.a);
                            l.a(b.this.c, (g<?>[]) new g[]{g.f().a(Long.valueOf(System.currentTimeMillis()))});
                        }
                    } catch (Throwable th) {
                        f.i("ExceptMonitorManager", "save data error:" + th.getMessage());
                    }
                }

                private void a(String str) {
                    JSONObject jSONObjectA = j.a(str);
                    if (jSONObjectA == null || !jSONObjectA.has("data")) {
                        f.c("ExceptMonitorManager", "exception not has data:" + str);
                        return;
                    }
                    f.c("ExceptMonitorManager", "start report exception monitor data:" + str);
                    cn.jiguang.v.b.a(b.this.c, jSONObjectA, "sdk_moniter");
                    j.d(str);
                }
            });
        }
    }

    public static b a() {
        return a.a;
    }

    public void a(Context context) {
        if (this.c == null) {
            this.c = context.getApplicationContext();
            b += cn.jiguang.ar.a.a(this.c).replace(this.c.getPackageName(), "");
        }
    }

    public void a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            if (((Boolean) l.a(context, g.p())).booleanValue()) {
                a(TextUtils.equals(str2, "EX_ANR") ? new cn.jiguang.ak.a(context, str) : new cn.jiguang.ak.b(context, str));
            }
        } else {
            f.i("ExceptMonitorManager", "exception occurred for param is null, exType is " + str2);
        }
    }

    private void a(final cn.jiguang.ai.a aVar) {
        cn.jiguang.aq.d.a("FUTURE_TASK", new cn.jiguang.aq.b() { // from class: cn.jiguang.ah.b.2
            /* JADX WARN: Bottom block not found for handler: all -> 0x00cd */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00e9, code lost:
            
                return;
             */
            @Override // cn.jiguang.aq.b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void a() {
                /*
                    Method dump skipped, instruction units count: 234
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.ah.b.AnonymousClass2.a():void");
            }
        });
    }
}
