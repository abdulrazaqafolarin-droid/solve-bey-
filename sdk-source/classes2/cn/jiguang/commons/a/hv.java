package cn.jiguang.commons.a;

import android.app.AppOpsManager;
import android.content.pm.PackageInfo;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class hv {
    public static boolean a() {
        return a("android.permission.ACCESS_FINE_LOCATION") || a("android.permission.ACCESS_COARSE_LOCATION");
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PackageInfo packageInfoA = hu.a();
            if (packageInfoA != null) {
                for (String str2 : packageInfoA.requestedPermissions) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            di.d("PermissionUtils", "hasPermissionDefined error: " + th.getMessage());
        }
        return false;
    }

    public static boolean a(String str) {
        String strPermissionToOp;
        boolean z = false;
        try {
            if (gy.a().getApplicationInfo().targetSdkVersion < 23 ? !((strPermissionToOp = AppOpsManager.permissionToOp(str)) != null && ((AppOpsManager) gy.a().getSystemService("appops")).noteProxyOpNoThrow(strPermissionToOp, gy.a().getPackageName()) != 0) : gy.a().checkSelfPermission(str) == 0) {
                z = true;
            }
        } catch (Throwable th) {
            di.d("PermissionUtils", "checkPermission error: " + th.getMessage());
        }
        return z;
    }
}
