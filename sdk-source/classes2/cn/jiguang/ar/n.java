package cn.jiguang.ar;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class n {
    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if ("wifi".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("2g".equals(str)) {
            return 2;
        }
        if ("3g".equals(str)) {
            return 3;
        }
        if ("4g".equals(str)) {
            return 4;
        }
        return "5g".equals(str) ? 5 : 0;
    }

    public static int b(Context context) {
        return a(a(context));
    }

    public static String c() {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManagerB = b();
        if (connectivityManagerB == null || (activeNetwork = connectivityManagerB.getActiveNetwork()) == null || (networkCapabilities = connectivityManagerB.getNetworkCapabilities(activeNetwork)) == null) {
            return null;
        }
        boolean zHasTransport = networkCapabilities.hasTransport(3);
        boolean zHasTransport2 = networkCapabilities.hasTransport(1);
        boolean zHasTransport3 = networkCapabilities.hasTransport(0);
        if (zHasTransport) {
            return "ethernet";
        }
        if (zHasTransport2) {
            return "wifi";
        }
        if (zHasTransport3) {
            return "cellular";
        }
        return null;
    }

    public static String a(Context context) {
        return cn.jiguang.f.b.f("unknown");
    }

    public static ConnectivityManager b() {
        Context contextA = d.a();
        if (contextA != null && p.a(contextA, "android.permission.ACCESS_NETWORK_STATE")) {
            return (ConnectivityManager) contextA.getSystemService("connectivity");
        }
        return null;
    }

    public static String c(Context context) {
        return cn.jiguang.f.b.f("unknown");
    }

    public static boolean a() {
        return a(10000);
    }

    private static boolean b(int i2) {
        return i2 == 0 || i2 == 4 || i2 == 5 || i2 == 2 || i2 == 6 || i2 == 3;
    }

    private static boolean a(int i2) {
        NetworkCapabilities networkCapabilities;
        int i3;
        ConnectivityManager connectivityManagerB = b();
        Network activeNetwork = connectivityManagerB.getActiveNetwork();
        if (activeNetwork != null && (networkCapabilities = connectivityManagerB.getNetworkCapabilities(activeNetwork)) != null) {
            boolean zHasCapability = networkCapabilities.hasCapability(12);
            boolean zHasCapability2 = networkCapabilities.hasCapability(16);
            if (!zHasCapability || !zHasCapability2) {
                return a(connectivityManagerB, i2);
            }
            if (i2 == 0) {
                i3 = 0;
            } else {
                if (i2 != 1) {
                    return true;
                }
                i3 = 1;
            }
            return networkCapabilities.hasTransport(i3) || a(connectivityManagerB, i2);
        }
        return a(connectivityManagerB, i2);
    }

    private static boolean a(ConnectivityManager connectivityManager, int i2) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return false;
        }
        if (10000 == i2) {
            return true;
        }
        int type = activeNetworkInfo.getType();
        if (i2 == 0) {
            return b(type);
        }
        return type == i2;
    }
}
