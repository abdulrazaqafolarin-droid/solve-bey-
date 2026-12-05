package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.e.j;
import cn.jiguang.q.m;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {

    public static class a {
        public static void a(Context context, String str, Bundle bundle, Object... objArr) {
            if (bundle == null) {
                f.i("JPushScenarios", "onEvent: bundle is null");
                return;
            }
            String string = bundle.getString("type");
            if (!"start_service".equals(string)) {
                f.c("JPushScenarios", "onEvent: unknown type: " + string);
                return;
            }
            long j2 = bundle.getLong("jg_time_start_id", 0L);
            long j3 = bundle.getLong("time_id", 0L);
            if (j2 > 0 && j3 > 0) {
                m.a(context, 0, j2, j3);
                return;
            }
            f.i("JPushScenarios", "onEvent: invalid time values, jgTimeStartId=" + j2 + ", timeId=" + j3);
        }
    }

    public static void a(Context context, String str, String str2, Bundle bundle, Object... objArr) {
        if ("jpush_scenarios".equals(str2)) {
            a.a(context, str, bundle, objArr);
            return;
        }
        if (!"push_register_state".equals(str2)) {
            f.c("JSendCoreHelper", "onEvent: unknown action: " + str2);
            return;
        }
        if (bundle == null) {
            f.i("JSendCoreHelper", "onEvent: push_register_state bundle is null");
            return;
        }
        boolean z = bundle.getBoolean("push_registered", true);
        j.a(!z);
        cn.jiguang.f.b.c(z);
        b.a(context, "tcp_a30", bundle);
    }
}
