package cn.jiguang.commons.j;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.commons.a.df;
import cn.jiguang.commons.a.dg;
import java.util.LinkedHashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m {
    private static LinkedHashSet<c> bs = new LinkedHashSet<>();
    static df c = new dg();

    public static void a(c cVar) {
        bs.add(cVar);
    }

    public static void b(Bundle bundle) {
        for (c cVar : bs) {
            if (cVar != null) {
                cVar.c(bundle);
            }
        }
    }

    public static Object e(int i2, String str, Bundle bundle, Object... objArr) {
        return c.a(null, i2, str, bundle, objArr);
    }

    public static Object e(Context context, int i2, String str, Bundle bundle, Object... objArr) {
        return c.a(context, i2, str, bundle, objArr);
    }

    public static void e(JSONObject jSONObject) {
        try {
            for (c cVar : bs) {
                if (cVar != null) {
                    cVar.r(jSONObject);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
