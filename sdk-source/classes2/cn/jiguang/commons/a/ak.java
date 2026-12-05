package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ak {
    private static final Pattern a = Pattern.compile("^\\s*\\[\\s*(\\d*)\\s*,\\s*(\\d*)\\s*\\]\\s*$");

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            di.d("ConfigRefreshManager", "jsonContent is null");
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            di.d("ConfigRefreshManager", "configs is empty");
            return;
        }
        di.a("ConfigRefreshManager", "reset config start, count=" + jSONArrayOptJSONArray.length());
        int i2 = 0;
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            try {
                if (b(jSONArrayOptJSONArray.getJSONObject(i3))) {
                    i2++;
                }
            } catch (Throwable th) {
                di.b("ConfigRefreshManager", "process config[" + i3 + "] failed", th);
            }
        }
        di.a("ConfigRefreshManager", "reset config done, success=" + i2 + "/" + jSONArrayOptJSONArray.length());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    private static boolean b(JSONObject jSONObject) {
        byte b;
        String strOptString = jSONObject.optString("type");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        if (!a(jSONObject.optString("sdk_range"))) {
            di.a("ConfigRefreshManager", "skip config " + strOptString + " due to sdk version");
            return false;
        }
        try {
            int iHashCode = strOptString.hashCode();
            if (iHashCode != -363875687) {
                if (iHashCode != 3327218) {
                    if (iHashCode == 3582119 && strOptString.equals("uaid")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                } else if (strOptString.equals("loc2")) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (strOptString.equals("data_conf")) {
                b = 1;
            } else {
                b = -1;
            }
            if (b == 0) {
                gj.e().b(new al());
                di.a("ConfigRefreshManager", "location config updated");
                return true;
            }
            if (b == 1) {
                ap.e().b(new am());
                di.a("ConfigRefreshManager", "data config updated");
                return true;
            }
            if (b == 2) {
                gl.a().b(gy.a());
                di.a("ConfigRefreshManager", "uaid config updated");
                return true;
            }
            di.d("ConfigRefreshManager", "unknown config type: " + strOptString);
            return false;
        } catch (Throwable th) {
            di.b("ConfigRefreshManager", strOptString + " config update failed", th);
            return false;
        }
    }

    private static boolean a(String str) {
        int i2;
        int i3;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Matcher matcher = a.matcher(str.trim());
            if (!matcher.matches()) {
                di.d("ConfigRefreshManager", "invalid sdk range format: " + str);
                return true;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            be.a();
            int iB = ib.a().b("jversion", 0);
            if (!TextUtils.isEmpty(strGroup) && iB < (i3 = Integer.parseInt(strGroup))) {
                di.a("ConfigRefreshManager", "sdk version " + iB + " < min " + i3);
                return false;
            }
            if (TextUtils.isEmpty(strGroup2) || iB <= (i2 = Integer.parseInt(strGroup2))) {
                return true;
            }
            di.a("ConfigRefreshManager", "sdk version " + iB + " > max " + i2);
            return false;
        } catch (NumberFormatException unused) {
            di.d("ConfigRefreshManager", "parse sdk range failed: " + str);
            return true;
        }
    }
}
