package cn.jiguang.commons.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gx {
    private static String a(ConnectivityManager connectivityManager) {
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type == 1) {
                    return "WiFi";
                }
                if (a(type)) {
                    return ie.c();
                }
                if (type == 9) {
                    return "Ethernet";
                }
                if (type == 17) {
                    return "VPN";
                }
                if (type == 7) {
                    return "Bluetooth";
                }
                di.d("ConnectUtils", "Unknown network type: " + type);
                return "Unknown";
            }
            di.d("ConnectUtils", "No active network connection");
            return "";
        } catch (Throwable th) {
            di.e("ConnectUtils", "Error in network info fallback: " + th.getMessage());
            return "";
        }
    }

    public static String b() {
        try {
            ConnectivityManager connectivityManagerC = c();
            if (connectivityManagerC == null) {
                di.d("ConnectUtils", "ConnectivityManager null");
                return "";
            }
            Network activeNetwork = connectivityManagerC.getActiveNetwork();
            if (activeNetwork == null) {
                di.d("ConnectUtils", "No active network");
                return a(connectivityManagerC);
            }
            NetworkCapabilities networkCapabilities = connectivityManagerC.getNetworkCapabilities(activeNetwork);
            if (networkCapabilities == null) {
                di.d("ConnectUtils", "Network capabilities null");
                return a(connectivityManagerC);
            }
            boolean zHasCapability = networkCapabilities.hasCapability(12);
            boolean zHasCapability2 = networkCapabilities.hasCapability(16);
            if (zHasCapability && zHasCapability2) {
                if (networkCapabilities.hasTransport(1)) {
                    return "WiFi";
                }
                if (networkCapabilities.hasTransport(0)) {
                    return ie.c();
                }
                if (networkCapabilities.hasTransport(3)) {
                    return "Ethernet";
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "VPN";
                }
                if (networkCapabilities.hasTransport(2)) {
                    return "Bluetooth";
                }
                di.d("ConnectUtils", "Unknown network transport");
                return a(connectivityManagerC);
            }
            di.d("ConnectUtils", "Network not connected");
            return a(connectivityManagerC);
        } catch (Throwable th) {
            di.e("ConnectUtils", "Error getting current network type: " + th.getMessage());
            return "";
        }
    }

    private static ConnectivityManager c() {
        Context contextA = gy.a();
        if (contextA != null && hv.a("android.permission.ACCESS_NETWORK_STATE")) {
            return (ConnectivityManager) contextA.getSystemService("connectivity");
        }
        return null;
    }

    public static boolean a() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManagerC = c();
        if (connectivityManagerC == null) {
            return false;
        }
        Network activeNetwork = connectivityManagerC.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManagerC.getNetworkCapabilities(activeNetwork)) == null) {
            return a(connectivityManagerC, 10000);
        }
        boolean zHasCapability = networkCapabilities.hasCapability(12);
        boolean zHasCapability2 = networkCapabilities.hasCapability(16);
        if (zHasCapability && zHasCapability2) {
            return true;
        }
        return a(connectivityManagerC, 10000);
    }

    private static boolean a(int i2) {
        return i2 == 0 || i2 == 4 || i2 == 5 || i2 == 2 || i2 == 6 || i2 == 3;
    }

    private static boolean a(ConnectivityManager connectivityManager, int i2) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (10000 == i2) {
                return true;
            }
            int type = activeNetworkInfo.getType();
            if (i2 == 0) {
                return a(type);
            }
            if (type == i2) {
                return true;
            }
        }
        return false;
    }
}
