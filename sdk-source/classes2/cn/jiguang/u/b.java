package cn.jiguang.u;

import android.content.Context;
import android.util.Log;
import cn.jiguang.r.f;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class b {
    private static final Set<String> a = Collections.newSetFromMap(new ConcurrentHashMap());

    public static void a(Context context, String str, Throwable th) {
        if (context == null) {
            return;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (th == null) {
                th = new Throwable();
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (!a.add(str + "|" + stackTraceString.hashCode())) {
                f.c("IdentityViolationReporter", "dup in process, skip: op=" + str);
                return;
            }
            String strA = cn.jiguang.ar.a.a(context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pn", strA);
            jSONObject.put("op", str);
            jSONObject.put("stk", stackTraceString);
            a.a(context, "identity_violation", jSONObject);
        } catch (Throwable th2) {
            f.i("IdentityViolationReporter", "report failed, " + th2.getMessage());
        }
    }
}
