package cn.jiguang.commons.a;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: cn.jiguang.commons.a.if, reason: invalid class name */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Cif {
    private static WifiManager a;

    public static List<ScanResult> a() {
        String str;
        String str2;
        String str3;
        try {
            WifiManager wifiManagerB = b();
            if (wifiManagerB == null) {
                di.d("WifiUtils", "scan:err:no_manager");
                ec.b().e((Object) 3022);
                return null;
            }
            if (!c()) {
                di.d("WifiUtils", "scan:err:wifi_disabled");
                ec.b().e((Object) 3023);
                return null;
            }
            int i2 = Build.VERSION.SDK_INT;
            boolean zA = hv.a("android.permission.ACCESS_FINE_LOCATION");
            boolean zA2 = hv.a("android.permission.ACCESS_COARSE_LOCATION");
            if (!zA && !zA2) {
                di.d("WifiUtils", "perm:denied:location");
                ec.b().e((Object) 3018);
                return null;
            }
            if (i2 >= 30 && !zA) {
                di.d("WifiUtils", "perm:recommend:fine_location");
            }
            if (i2 >= 29 && !hk.a().e()) {
                di.d("WifiUtils", "scan:err:loc_disabled");
                ec.b().e((Object) 3024);
                return null;
            }
            List<ScanResult> scanResults = wifiManagerB.getScanResults();
            if (scanResults == null) {
                di.d("WifiUtils", "scan:err:null_results");
                return null;
            }
            if (scanResults.isEmpty()) {
                di.a("WifiUtils", "scan:empty");
                return scanResults;
            }
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            for (ScanResult scanResult : scanResults) {
                if (scanResult != null && (str = scanResult.SSID) != null && !TextUtils.isEmpty(str) && !scanResult.SSID.equals("<unknown ssid>") && (str2 = scanResult.BSSID) != null && !TextUtils.isEmpty(str2)) {
                    if (hashSet.contains(scanResult.BSSID)) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ScanResult scanResult2 = (ScanResult) arrayList.get(i3);
                            if (scanResult.BSSID.equals(scanResult2.BSSID)) {
                                if (scanResult.level <= scanResult2.level) {
                                    break;
                                }
                                arrayList.set(i3, scanResult);
                                break;
                            }
                        }
                    } else {
                        int i4 = scanResult.level;
                        if (i4 < -100 || i4 > 0) {
                            str3 = "scan:filter:invalid_signal";
                        } else if (scanResult.frequency <= 0) {
                            str3 = "scan:filter:invalid_freq";
                        } else {
                            arrayList.add(scanResult);
                            hashSet.add(scanResult.BSSID);
                        }
                        di.a("WifiUtils", str3);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                try {
                    Collections.sort(arrayList, new ig());
                } catch (Throwable th) {
                    di.d("WifiUtils", "scan:err:sort:" + th.getMessage());
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            di.d("WifiUtils", "scan:err:" + th2.getMessage());
            ec.b().e((Object) 3002);
            return null;
        }
    }

    private static WifiManager b() {
        try {
            if (hv.b("android.permission.ACCESS_WIFI_STATE")) {
                if (a == null) {
                    a = (WifiManager) gy.a().getApplicationContext().getSystemService("wifi");
                }
                return a;
            }
            di.d("WifiUtils", "perm:denied:wifi_state");
            ec.b().e((Object) 3017);
            return null;
        } catch (Throwable th) {
            di.d("WifiUtils", "wifi:err:manager:" + th.getMessage());
            return null;
        }
    }

    private static boolean c() {
        String str;
        WifiManager wifiManagerB = b();
        if (wifiManagerB == null) {
            str = "wifi:null:manager";
        } else {
            try {
                return wifiManagerB.isWifiEnabled();
            } catch (Throwable th) {
                str = "wifi:err:state:" + th.getMessage();
            }
        }
        di.d("WifiUtils", str);
        return false;
    }
}
