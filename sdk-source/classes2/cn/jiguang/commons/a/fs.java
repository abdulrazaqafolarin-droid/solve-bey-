package cn.jiguang.commons.a;

import android.os.Build;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fs extends a {
    private static String a;
    private static String b;

    private fs() {
    }

    public static fs b() {
        return ft.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JDeviceMac";
    }

    public /* synthetic */ fs(byte b2) {
        this();
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        s next;
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 < 29) {
                di.a("JDeviceMac", "it need not business, because os version less than 29, current is " + i2);
                return;
            }
            String strB = ay.a().b(1010, z);
            di.a("JDeviceMac", "mac: " + strB);
            if (TextUtils.equals(strB, a)) {
                di.a("JDeviceMac", "mac unchanged, skip report: " + strB);
                return;
            }
            a = strB;
            List<s> listA = gf.a(z);
            if (listA.isEmpty()) {
                di.d("JDeviceMac", "wifi info list empty");
                return;
            }
            Iterator<s> it = listA.iterator();
            s sVar = null;
            s sVar2 = null;
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (TextUtils.equals(next.c, "connect")) {
                    di.a("JDeviceMac", "connect wifi: " + next.toString());
                    break;
                } else if (TextUtils.equals(next.c, "strongest")) {
                    di.a("JDeviceMac", "strongest wifi: " + next.toString());
                    sVar2 = next;
                }
            }
            if (next != null && !TextUtils.isEmpty(next.b) && !TextUtils.equals(next.b, "<unknown ssid>") && !TextUtils.equals(next.b, "unknownssid")) {
                di.c("JDeviceMac", "use connect wifi, ssid: " + next.b);
                sVar = next;
            } else if (sVar2 != null && !TextUtils.isEmpty(sVar2.b) && !TextUtils.equals(sVar2.b, "<unknown ssid>") && !TextUtils.equals(sVar2.b, "unknownssid")) {
                di.c("JDeviceMac", "use strongest wifi, ssid: " + sVar2.b);
                sVar = sVar2;
            }
            if (sVar == null) {
                di.d("JDeviceMac", "exact wifi info null, cannot report ssid mac");
                return;
            }
            if (!TextUtils.isEmpty(b) && TextUtils.equals(b, sVar.b)) {
                di.a("JDeviceMac", "ssid unchanged, skip report: " + sVar.b);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("tag", sVar.c);
                jSONObject.put("l_mac_address", strB);
                jSONObject.put("ssid", sVar.b);
                di.a("JDeviceMac", "report ssid data success");
                be.a().a(jSONObject, "ssid_mac_info");
                b = sVar.b;
                a.a("JDeviceMac");
            } catch (Throwable th) {
                di.d("JDeviceMac", "ssid mac report err: " + th.getMessage());
            }
        } catch (Throwable th2) {
            di.d("JDeviceMac", "ssid mac err:" + th2.getMessage());
        }
    }
}
