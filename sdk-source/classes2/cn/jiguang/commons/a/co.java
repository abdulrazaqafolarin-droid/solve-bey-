package cn.jiguang.commons.a;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class co {
    private Context a;
    private Uri b;

    public co(Context context) {
        this.a = context;
        String strB = hx.b("k97muQEI3n3mlJTZdD9q3lC6tvCVkeY7wPOrf0wd0l4zQtrGyn5uq0enBKOySISr", f.c);
        di.a("NubiaOpenIDHelper", "url: " + strB);
        this.b = Uri.parse(strB);
    }

    public final String a() {
        try {
            return cn.a(this.a, this.b);
        } catch (Throwable th) {
            di.d("NubiaOpenIDHelper", "get Ids-oa error: " + th.getMessage());
            return "";
        }
    }
}
