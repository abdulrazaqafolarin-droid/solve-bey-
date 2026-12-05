package cn.jiguang.u;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import cn.jiguang.r.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class c {
    private static final Set<String> a = Collections.newSetFromMap(new ConcurrentHashMap());

    private static void a(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("pid", Process.myPid());
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put("android_api", Build.VERSION.SDK_INT);
            a(jSONObject, "os_version", cn.jiguang.ar.a.a().v(context), 32);
        } catch (Throwable unused2) {
        }
        try {
            a(jSONObject, "brand", cn.jiguang.ar.a.a().r(context), 64);
        } catch (Throwable unused3) {
        }
        try {
            a(jSONObject, "manufacturer", cn.jiguang.ar.a.a().t(context), 64);
        } catch (Throwable unused4) {
        }
        try {
            a(jSONObject, "model", cn.jiguang.ar.a.a().q(context), 64);
        } catch (Throwable unused5) {
        }
    }

    private static void a(JSONObject jSONObject, String str, String str2, int i2) throws JSONException {
        if (str2 == null || str2.length() == 0) {
            return;
        }
        if (str2.length() > i2) {
            str2 = str2.substring(0, i2);
        }
        jSONObject.put(str, str2);
    }

    public static boolean a(Context context, String str, String str2, String str3, long j2, String str4) {
        return a(context, "record_file_error", str, str2, str3, j2, str4, null, null, null);
    }

    public static boolean a(Context context, String str, String str2, String str3, long j2, String str4, String str5, JSONObject jSONObject) {
        return a(context, "record_file_error_sp_v1", str, str2, str3, j2, str4, str5, jSONObject, null);
    }

    public static boolean a(Context context, String str, String str2, String str3, long j2, String str4, String str5, JSONObject jSONObject, String str6) {
        return a(context, "record_file_error_probe_v1", str, str2, str3, j2, str4, str5, jSONObject, str6);
    }

    private static boolean a(Context context, String str, String str2, String str3, String str4, long j2, String str5, String str6, JSONObject jSONObject, String str7) {
        String str8;
        String strSubstring = str5;
        if (context != null && str2 != null && str3 != null && str4 != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append("|");
                sb.append(str3);
                sb.append("|");
                sb.append(str4);
                String str9 = "";
                if (str6 == null) {
                    str8 = "";
                } else {
                    str8 = "|" + str6;
                }
                sb.append(str8);
                if (str7 != null) {
                    str9 = "|" + str7;
                }
                sb.append(str9);
                String string = sb.toString();
                if (!a.add(string)) {
                    f.c("RecordFileErrorReporter", "dup in process, skip: " + string);
                    return false;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                String strA = cn.jiguang.ar.a.a(applicationContext);
                if (strSubstring == null) {
                    strSubstring = null;
                } else if (str5.length() > 200) {
                    strSubstring = strSubstring.substring(0, 200);
                }
                JSONObject jSONObject2 = jSONObject != null ? jSONObject : new JSONObject();
                jSONObject2.put("pn", strA);
                jSONObject2.put("f", str2);
                jSONObject2.put("op", str3);
                jSONObject2.put("k", str4);
                jSONObject2.put("sz", j2);
                if (str6 != null) {
                    jSONObject2.put("w", str6);
                }
                if (strSubstring != null) {
                    jSONObject2.put(JThirdPlatFormInterface.KEY_MSG, strSubstring);
                }
                if ("record_file_error_sp_v1".equals(str) || "record_file_error_probe_v1".equals(str)) {
                    a(applicationContext, jSONObject2);
                }
                a.a(applicationContext, str, jSONObject2);
                return true;
            } catch (Throwable th) {
                f.i("RecordFileErrorReporter", "report failed, " + th.getMessage());
            }
        }
        return false;
    }
}
