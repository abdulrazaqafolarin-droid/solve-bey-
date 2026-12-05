package cn.jiguang.commons.a;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.text.TextUtils;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gf {
    private static int a(List<s> list, List<ScanResult> list2, String str, String str2) {
        String str3;
        ArrayList arrayList = new ArrayList(list2);
        Collections.sort(arrayList, new gg());
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ScanResult scanResult = (ScanResult) arrayList.get(i3);
            if (scanResult != null) {
                try {
                    String strB = id.b(scanResult.SSID);
                    if (TextUtils.isEmpty(strB) || "<unknown ssid>".equals(strB) || "unknownssid".equals(strB)) {
                        str3 = "skip invalid ssid: " + strB;
                    } else {
                        s sVar = new s();
                        sVar.a = be.a().l();
                        sVar.b = strB;
                        String str4 = "connect";
                        if (i3 != 0) {
                            if (!TextUtils.equals(strB, str) || !TextUtils.equals(scanResult.BSSID, str2)) {
                                sVar.c = null;
                            }
                            sVar.d = scanResult.level;
                            sVar.e = scanResult.BSSID;
                            list.add(sVar);
                            i2++;
                            str3 = "added wifi: " + strB + " " + scanResult.BSSID + " " + scanResult.level;
                        } else if (!TextUtils.equals(strB, str) || !TextUtils.equals(scanResult.BSSID, str2)) {
                            str4 = "strongest";
                        }
                        sVar.c = str4;
                        sVar.d = scanResult.level;
                        sVar.e = scanResult.BSSID;
                        list.add(sVar);
                        i2++;
                        str3 = "added wifi: " + strB + " " + scanResult.BSSID + " " + scanResult.level;
                    }
                    di.a("JLocationWifi", str3);
                } catch (Throwable th) {
                    di.d("JLocationWifi", "scan err " + i3 + ": " + th.getMessage());
                }
            }
        }
        return i2;
    }

    private static String b(boolean z) {
        try {
            try {
                List<WifiConfiguration> listC = ay.a().c(1508, z);
                if (listC == null || listC.isEmpty()) {
                    di.d("JLocationWifi", "no wifi config");
                    return null;
                }
                try {
                    int iA = ay.a().a(1611, z, -1);
                    if (iA == -1) {
                        di.d("JLocationWifi", "invalid net id: " + iA);
                        return null;
                    }
                    di.a("JLocationWifi", "search net id " + iA + " in " + listC.size());
                    for (WifiConfiguration wifiConfiguration : listC) {
                        if (wifiConfiguration != null && wifiConfiguration.networkId == iA) {
                            String str = wifiConfiguration.SSID;
                            if (!TextUtils.isEmpty(str)) {
                                di.a("JLocationWifi", "found wifi config: " + str);
                                return id.b(str);
                            }
                        }
                    }
                    di.d("JLocationWifi", "no match net id: " + iA);
                    return null;
                } catch (Throwable th) {
                    di.d("JLocationWifi", "net id err: " + th.getMessage());
                    return null;
                }
            } catch (Throwable th2) {
                di.d("JLocationWifi", "wifi config err: " + th2.getMessage());
                return null;
            }
        } catch (Throwable th3) {
            di.e("JLocationWifi", "wifi config ssid err: " + th3.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103  */
    public static List<s> a(boolean z) {
        ec ecVarB;
        int i2;
        String strB;
        String strB2;
        ArrayList arrayList = new ArrayList();
        try {
            List listC = ay.a().c(1505, z);
            try {
                strB = ay.a().b(1608, z);
                try {
                    StringBuilder sb = new StringBuilder("ssid: ");
                    sb.append(strB != null ? "ok" : "null");
                    di.a("JLocationWifi", sb.toString());
                } catch (Throwable th) {
                    th = th;
                    di.d("JLocationWifi", "ssid err: " + th.getMessage());
                }
            } catch (Throwable th2) {
                th = th2;
                strB = null;
            }
            try {
                strB2 = ay.a().b(1601, z);
                try {
                    StringBuilder sb2 = new StringBuilder("bssid: ");
                    sb2.append(strB2 != null ? "ok" : "null");
                    di.a("JLocationWifi", sb2.toString());
                } catch (Throwable th3) {
                    th = th3;
                    di.d("JLocationWifi", "bssid err: " + th.getMessage());
                }
            } catch (Throwable th4) {
                th = th4;
                strB2 = null;
            }
            if (listC != null && !listC.isEmpty()) {
                int iA = a(arrayList, (List<ScanResult>) listC, strB, strB2);
                di.a("JLocationWifi", "wifi scan: " + listC.size() + ", processed: " + iA);
                if (iA <= 0) {
                    di.a("JLocationWifi", "wifi scan all filtered, try current wifi");
                }
                if (arrayList.size() > 0) {
                    ecVarB = ec.b();
                    i2 = PathInterpolatorCompat.MAX_NUM_POINTS;
                } else {
                    ecVarB = ec.b();
                    i2 = 3001;
                }
                ecVarB.e(Integer.valueOf(i2));
                return arrayList;
            }
            di.a("JLocationWifi", "wifi scan empty");
            a(arrayList, z, strB, strB2);
        } catch (Throwable th5) {
            di.e("JLocationWifi", "wifi list err: " + th5.getMessage());
            ec.b().e((Object) 3002);
            a(arrayList, z, (String) null, (String) null);
        }
        if (arrayList.size() > 0) {
            ecVarB = ec.b();
            i2 = PathInterpolatorCompat.MAX_NUM_POINTS;
        } else {
            ecVarB = ec.b();
            i2 = 3001;
        }
        ecVarB.e(Integer.valueOf(i2));
        return arrayList;
    }

    private static void a(List<s> list, boolean z, String str, String str2) {
        try {
            di.a("JLocationWifi", "get current wifi");
            if (str == null) {
                try {
                    str = ay.a().b(1608, z);
                } catch (Throwable th) {
                    di.d("JLocationWifi", "ssid err: " + th.getMessage());
                }
            }
            StringBuilder sb = new StringBuilder("ssid: ");
            sb.append(str != null ? "ok" : "null");
            di.a("JLocationWifi", sb.toString());
            if (str2 == null) {
                try {
                    str2 = ay.a().b(1601, z);
                } catch (Throwable th2) {
                    di.d("JLocationWifi", "bssid err: " + th2.getMessage());
                }
            }
            StringBuilder sb2 = new StringBuilder("bssid: ");
            sb2.append(str2 != null ? "ok" : "null");
            di.a("JLocationWifi", sb2.toString());
            int i2 = -1;
            try {
                int iA = ay.a().a(1610, z, -1);
                di.a("JLocationWifi", "signal: " + iA);
                i2 = iA;
            } catch (Throwable th3) {
                di.d("JLocationWifi", "signal err: " + th3.getMessage());
            }
            if (TextUtils.isEmpty(str) || "<unknown ssid>".equals(str) || "unknownssid".equals(str)) {
                di.a("JLocationWifi", "ssid empty, try config");
                str = b(z);
            }
            if (!TextUtils.isEmpty(str) && !"<unknown ssid>".equals(str) && !"unknownssid".equals(str)) {
                if (TextUtils.isEmpty(str2)) {
                    di.d("JLocationWifi", "bssid empty");
                    return;
                }
                s sVar = new s();
                sVar.a = be.a().l();
                sVar.b = str;
                sVar.e = str2;
                sVar.d = i2;
                sVar.c = "strongest";
                list.add(sVar);
                di.c("JLocationWifi", "wifi added: " + str + " " + str2 + " " + i2);
                return;
            }
            di.d("JLocationWifi", "ssid still empty");
        } catch (Throwable th4) {
            di.e("JLocationWifi", "current wifi err: " + th4.getMessage());
        }
    }
}
