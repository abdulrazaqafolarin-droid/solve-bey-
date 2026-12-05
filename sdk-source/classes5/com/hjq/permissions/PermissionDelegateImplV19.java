package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@RequiresApi(api = 19)
class PermissionDelegateImplV19 extends PermissionDelegateImplV18 {
    @Override // com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public Intent getPermissionIntent(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.SYSTEM_ALERT_WINDOW)) {
            return WindowPermissionCompat.a(context);
        }
        if (PermissionUtils.h(str, Permission.GET_INSTALLED_APPS)) {
            return GetInstalledAppsPermissionCompat.a(context);
        }
        if (PermissionUtils.h(str, Permission.NOTIFICATION_SERVICE)) {
            return NotificationPermissionCompat.a(context);
        }
        return (AndroidVersion.f() || !PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) ? super.getPermissionIntent(context, str) : NotificationPermissionCompat.a(context);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isGrantedPermission(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.SYSTEM_ALERT_WINDOW)) {
            return WindowPermissionCompat.b(context);
        }
        if (PermissionUtils.h(str, Permission.GET_INSTALLED_APPS)) {
            return GetInstalledAppsPermissionCompat.b(context);
        }
        if (PermissionUtils.h(str, Permission.NOTIFICATION_SERVICE)) {
            return NotificationPermissionCompat.b(context);
        }
        return (AndroidVersion.f() || !PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) ? super.isGrantedPermission(context, str) : NotificationPermissionCompat.b(context);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isPermissionPermanentDenied(@NonNull Activity activity, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.SYSTEM_ALERT_WINDOW)) {
            return false;
        }
        if (PermissionUtils.h(str, Permission.GET_INSTALLED_APPS)) {
            return GetInstalledAppsPermissionCompat.d(activity);
        }
        if (PermissionUtils.h(str, Permission.NOTIFICATION_SERVICE)) {
            return false;
        }
        if (AndroidVersion.f() || !PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) {
            return super.isPermissionPermanentDenied(activity, str);
        }
        return false;
    }
}
