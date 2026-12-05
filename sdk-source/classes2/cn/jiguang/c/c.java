package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.af.i;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    public static Object a(Context context, String str, String str2, Bundle bundle, Object... objArr) {
        try {
            if (!"notify_mssl_verify".equals(str2)) {
                f.c("JGetCoreHelper", "onEvent: unknown action: " + str2);
                return null;
            }
            boolean zC = i.c(context);
            f.c("JGetCoreHelper", "notify_mssl_verify enable=" + zC);
            return Boolean.valueOf(zC);
        } catch (Throwable th) {
            f.i("JGetCoreHelper", "onEvent: " + th);
            return null;
        }
    }
}
