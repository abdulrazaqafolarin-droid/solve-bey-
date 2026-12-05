package cn.jiguang.ar;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static String a = "";
    private static String b = "";

    public static JSONObject a(Context context) {
        StringBuilder sb;
        String str;
        if (context == null) {
            cn.jiguang.r.f.i("JDeviceHelper", "when getDInfo, context can't be null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String strJ = a.a().j(context);
            String strD = cn.jiguang.f.b.d();
            if (TextUtils.isEmpty(strJ)) {
                strJ = "";
            }
            jSONObject.put("resolution", strJ);
            if (TextUtils.isEmpty(strD)) {
                strD = "";
            }
            jSONObject.put("screensize", strD);
            jSONObject.put("os_version", a.a().v(context));
            jSONObject.put("model", a.a().q(context));
            jSONObject.put("brand", a.a().r(context));
            jSONObject.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, a.a().m(context));
            jSONObject.put("language", a.a().s(context));
            jSONObject.put("manufacturer", a.a().t(context));
            jSONObject.put("timezone", a.a().u(context));
            return jSONObject;
        } catch (JSONException e) {
            e = e;
            sb = new StringBuilder();
            str = "package json exception: ";
            sb.append(str);
            sb.append(e.getMessage());
            cn.jiguang.r.f.i("JDeviceHelper", sb.toString());
            return null;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder();
            str = "getDInfo exception: ";
            sb.append(str);
            sb.append(e.getMessage());
            cn.jiguang.r.f.i("JDeviceHelper", sb.toString());
            return null;
        }
    }
}
