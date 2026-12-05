package com.hjq.permissions;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class GetInstalledAppsPermissionCompat {
    public static Intent a(@NonNull Context context) {
        if (PhoneRomUtils.m()) {
            return StartActivityManager.a(PhoneRomUtils.n() ? PermissionIntentManager.f(context) : null, PermissionIntentManager.b(context));
        }
        return PermissionIntentManager.b(context);
    }

    public static boolean b(@NonNull Context context) {
        if (!AndroidVersion.i()) {
            return true;
        }
        if (AndroidVersion.l() && e(context)) {
            return PermissionUtils.f(context, Permission.GET_INSTALLED_APPS);
        }
        if (PhoneRomUtils.m() && c() && PhoneRomUtils.n()) {
            return PermissionUtils.e(context, "OP_GET_INSTALLED_APPS", 10022);
        }
        return true;
    }

    public static boolean c() {
        if (!AndroidVersion.i()) {
            return true;
        }
        try {
            Class.forName(AppOpsManager.class.getName()).getDeclaredField("OP_GET_INSTALLED_APPS");
            return true;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return true;
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
            return true;
        }
    }

    public static boolean d(@NonNull Activity activity) {
        if (!AndroidVersion.i()) {
            return false;
        }
        if (AndroidVersion.l() && e(activity)) {
            return (PermissionUtils.f(activity, Permission.GET_INSTALLED_APPS) || PermissionUtils.v(activity, Permission.GET_INSTALLED_APPS)) ? false : true;
        }
        if (PhoneRomUtils.m() && c() && PhoneRomUtils.n()) {
            return !b(activity);
        }
        return false;
    }

    @RequiresApi(api = 23)
    public static boolean e(Context context) {
        try {
            PermissionInfo permissionInfo = context.getPackageManager().getPermissionInfo(Permission.GET_INSTALLED_APPS, 0);
            if (permissionInfo != null) {
                if (AndroidVersion.o()) {
                    return permissionInfo.getProtection() == 1;
                }
                return (permissionInfo.protectionLevel & 15) == 1;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "oem_installed_apps_runtime_permission_enable") == 1;
        } catch (Settings.SettingNotFoundException e2) {
            e2.printStackTrace();
            return false;
        }
    }
}
