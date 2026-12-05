package cn.jiguang.i;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.e.g;
import cn.jiguang.e.l;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static c d = new c();
    private String a;
    private String b;
    private String c;

    public static final class a {
        private static final c a = new c();
    }

    private c() {
    }

    public static c a() {
        return a.a;
    }

    public String b(Context context) {
        if (!TextUtils.isEmpty(this.b)) {
            return this.b;
        }
        String str = (String) l.a(context, g.aU());
        this.b = str;
        if (!TextUtils.isEmpty(str)) {
            return this.b;
        }
        this.b = cn.jiguang.f.b.r();
        l.a(context, (g<?>[]) new g[]{g.aU().a(this.b)});
        return this.b;
    }

    public String c(Context context) {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        String str = (String) l.a(context, g.aV());
        this.c = str;
        if (!TextUtils.isEmpty(str)) {
            return this.c;
        }
        this.c = cn.jiguang.f.b.u();
        l.a(context, (g<?>[]) new g[]{g.aV().a(this.c)});
        return this.c;
    }

    public String a(Context context) {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        String str = (String) l.a(context, g.aT());
        this.a = str;
        if (!TextUtils.isEmpty(str)) {
            return this.a;
        }
        this.a = cn.jiguang.f.b.c();
        l.a(context, (g<?>[]) new g[]{g.aT().a(this.a)});
        return this.a;
    }
}
