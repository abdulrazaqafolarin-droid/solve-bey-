package cn.jiguang.h;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: cn.jiguang.h.a$a, reason: collision with other inner class name */
    public class C0021a extends cn.jiguang.aq.b {
        private Context b;
        private String c;
        private Bundle d;

        public C0021a(Context context, String str, Bundle bundle) {
            this.b = context;
            this.c = str;
            this.d = bundle;
            this.f60h = str + "#BundleAction";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                a.this.a(this.b, this.c, this.d);
            } catch (Throwable th) {
                f.i("JCommon", "BundleAction failed:" + th.getMessage());
            }
        }
    }

    public class b extends cn.jiguang.aq.b {
        private Context b;
        private String c;

        public b(Context context, String str) {
            this.b = context;
            this.c = str;
            this.f60h = str + "#CommonAction";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                a.this.f(this.b, this.c);
            } catch (Throwable th) {
                f.i("JCommon", "tag=" + this.c + " dealAction failed:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Context context, String str) {
        boolean zB = b(context, str);
        f.c("JCommon", str + " isBusinessEnable:" + zB);
        if (zB) {
            cn.jiguang.f.b.h(str);
            d(context, str);
        }
        boolean zC = c(context, str);
        f.c("JCommon", str + " isReportEnable:" + zC);
        if (zC) {
            e(context, str);
        }
    }

    private boolean g(Context context, String str) {
        boolean zA = a();
        boolean zB = b();
        boolean zC = c(context);
        boolean zA2 = a(context, str);
        boolean z = zA && zB && zC && zA2;
        f.c("JCommon", str + " isActionEnable:" + z + ",actionUserEnable:" + zA + ",actionCommandEnable:" + zB + ",actionUidEnable:" + zC + ",actionProtectionEnable:" + zA2);
        return z;
    }

    public void a(Context context) {
        try {
            String strB = b(context);
            f.c("JCommon", "executeAction: [" + strB + "] from heartBeat");
            boolean zG = g(context, strB);
            boolean zB = b(context, strB);
            boolean zC = c(context, strB);
            f.c("JCommon", strB + " - isActionEnable:" + zG + ", isBusinessEnable:" + zB + ", reportEnable:" + zC);
            if (zG) {
                if (zB || zC) {
                    cn.jiguang.v.b.a(new b(context, strB));
                }
            }
        } catch (Throwable th) {
            f.c("JCommon", "executeAction failed, error:" + th);
        }
    }

    public abstract String b(Context context);

    public boolean b() {
        return true;
    }

    public boolean c() {
        return true;
    }

    public void d(Context context, String str) {
        cn.jiguang.h.b.b(context, str);
    }

    public void e(Context context, String str) {
        cn.jiguang.h.b.f(context, str);
    }

    public void a(Context context, Bundle bundle) {
        String strB = b(context);
        f.c("JCommon", "executeBundleAction: [" + strB + "] from bundle");
        boolean zA = a();
        f.c("JCommon", strB + " isActionUserEnable:" + zA);
        if (zA) {
            cn.jiguang.v.b.a(new C0021a(context, strB, bundle));
        }
    }

    public boolean b(Context context, String str) {
        return false;
    }

    public boolean c(Context context) {
        return cn.jiguang.d.a.f(context) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, Bundle bundle) {
        a(str, bundle);
        boolean zC = c();
        f.c("JCommon", str + " isActionBundleEnable:" + zC);
        if (zC) {
            d(context, str);
            e(context, str);
        }
    }

    public boolean c(Context context, String str) {
        return false;
    }

    public void a(String str, Bundle bundle) {
        if (bundle != null) {
            f.c("JCommon", str + " parseJson:" + bundle.toString());
        }
    }

    public boolean a() {
        return true;
    }

    public boolean a(Context context, String str) {
        long jB = cn.jiguang.d.b.b(context) * 1000;
        if (Math.abs(jB - cn.jiguang.d.a.g(context)) < cn.jiguang.f.b.g(str)) {
            f.c("JCommon", "isProtectionTime is false");
            return false;
        }
        f.c("JCommon", "isProtectionTime is true");
        return true;
    }
}
