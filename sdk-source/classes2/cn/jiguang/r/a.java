package cn.jiguang.r;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.e.m;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static String a(Context context) {
        if (!m.a(context)) {
            f.i("LogExternalManage", "readLogs: log is not enabled");
            return "";
        }
        String strA = b.a(context, m.b(context));
        StringBuilder sb = new StringBuilder();
        sb.append("readLogs: logs len: ");
        sb.append(TextUtils.isEmpty(strA) ? 0 : strA.length());
        f.c("LogExternalManage", sb.toString());
        return strA;
    }

    private static void b(Context context) {
        try {
            boolean zA = m.a(context);
            f.c("LogExternalManage", "isExternalLogEnabled: " + zA);
            if (zA) {
                d.b(context);
                m.a(context, false);
                if (d.c(context)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("log_enable", 0);
                    jSONObject2.put("log_print", 0);
                    jSONObject2.put("local_upload_enable", 0);
                    jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONObject2);
                    cn.jiguang.d.a.a(context, jSONObject);
                }
            }
        } catch (Throwable th) {
            f.l("LogExternalManage", "disableSDKLocalLog failed: " + th.getMessage());
        }
    }

    public static void a(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        boolean z = bundle.getBoolean("enable", false);
        boolean z2 = bundle.getBoolean("upload", false);
        f.c("LogExternalManage", "enableSDKLocalLog: enable=" + z + ", upload=" + z2);
        if (z) {
            a(context, z2);
        } else {
            b(context);
        }
    }

    private static void a(Context context, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_enable", 1);
            jSONObject2.put("log_print", 1);
            jSONObject2.put("local_upload_enable", z ? 1 : 0);
            jSONObject2.put("expire", 7);
            jSONObject.put(AppLovinEventTypes.USER_VIEWED_CONTENT, jSONObject2);
            d.a(context);
            cn.jiguang.d.a.a(context, jSONObject);
            m.a(context, true);
            m.b(context, z);
            f.c("LogExternalManage", "enableSDKLocalLog: " + jSONObject.toString() + ", isUpload=" + z + ", spLogEnable: " + m.a(context));
        } catch (Throwable th) {
            f.l("LogExternalManage", "enableSDKLocalLog failed: " + th.getMessage());
        }
    }
}
