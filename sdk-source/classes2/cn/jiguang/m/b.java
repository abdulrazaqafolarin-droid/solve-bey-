package cn.jiguang.m;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.ar.j;
import cn.jiguang.p.e;
import cn.jiguang.r.f;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {

    public static class a extends cn.jiguang.aq.b {
        private Context a;
        private JSONObject b;

        public a(Context context, JSONObject jSONObject) {
            this.a = context;
            this.b = jSONObject;
            this.f60h = "JWakeCmd#WakeAction";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                b.c(this.a, this.b);
            } catch (Throwable th) {
                f.i("JWakeCmd", "WakeAction failed:" + th.getMessage());
            }
        }
    }

    public static void a(Context context) {
        try {
            if (cn.jiguang.h.b.g(context)) {
                return;
            }
            File fileC = j.c("bwct.catch.v2");
            boolean z = fileC == null || !fileC.exists() || j.b(fileC);
            cn.jiguang.h.b.e(context, "JWakeCmdcmd");
            if (z) {
                cn.jiguang.h.b.h(context);
            }
            f.c("JWakeCmd", "clear legacy cmd wake cache, done:" + z);
        } catch (Throwable th) {
            f.i("JWakeCmd", "clearLegacyCache failed:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, JSONObject jSONObject) {
        ApplicationInfo applicationInfo;
        try {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                int iOptInt = jSONObject2.optInt("type", 1);
                String strOptString = jSONObject2.optString("pkgName", "");
                String strOptString2 = jSONObject2.optString("serviceName", "");
                int iOptInt2 = jSONObject2.optInt("delay_time");
                if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString)) {
                    if (iOptInt != 1) {
                        f.c("JWakeCmd", "cmd type " + iOptInt + " ignored, no cached cmd wake target any more");
                        return;
                    }
                    try {
                        applicationInfo = context.getPackageManager().getApplicationInfo(strOptString, 128);
                    } catch (Throwable unused) {
                        f.j("JWakeCmd", "not found application:" + strOptString);
                        applicationInfo = null;
                    }
                    if (applicationInfo == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    cn.jiguang.n.c cVar = new cn.jiguang.n.c();
                    cVar.a = strOptString;
                    cVar.b = strOptString2;
                    cVar.c = applicationInfo.targetSdkVersion;
                    cVar.f232j = 1;
                    cVar.f233k = iOptInt2;
                    cVar.f229g = 4;
                    arrayList.add(cVar);
                    e.a().a(context, arrayList);
                    return;
                }
                f.i("JWakeCmd", "Incomplete data:" + jSONObject);
            } catch (Throwable th) {
                f.i("JWakeCmd", "stop wake,the json form cmd is illegal:" + th.getMessage());
            }
        } catch (Throwable th2) {
            f.i("JWakeCmd", "parse throwable:" + th2.getMessage());
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        try {
            if (jSONObject == null) {
                f.i("JWakeCmd", "executeWakeAction: cmd json is null, cmd wake no longer replays cache, skip");
                return;
            }
            f.c("JWakeCmd", "executeWakeAction: [JWakeCmd] from cmd");
            boolean zBooleanValue = ((Boolean) cn.jiguang.m.a.c(context)).booleanValue();
            f.c("JWakeCmd", "JWakeCmd isActionUserEnable:" + zBooleanValue);
            if (zBooleanValue) {
                cn.jiguang.v.b.a(new a(context, jSONObject));
            }
        } catch (Throwable th) {
            f.j("JWakeCmd", "[executeWakeAction] failed:" + th.getMessage());
        }
    }
}
