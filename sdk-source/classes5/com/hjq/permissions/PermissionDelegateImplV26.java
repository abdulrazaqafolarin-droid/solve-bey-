package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@RequiresApi(api = 26)
class PermissionDelegateImplV26 extends PermissionDelegateImplV23 {
    public static Intent k(@NonNull Context context) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(PermissionUtils.l(context));
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static Intent l(@NonNull Context context) {
        Intent intent = new Intent("android.settings.PICTURE_IN_PICTURE_SETTINGS");
        intent.setData(PermissionUtils.l(context));
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static boolean m(@NonNull Context context) {
        return context.getPackageManager().canRequestPackageInstalls();
    }

    public static boolean n(@NonNull Context context) {
        return PermissionUtils.d(context, "android:picture_in_picture");
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public Intent getPermissionIntent(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.REQUEST_INSTALL_PACKAGES)) {
            return k(context);
        }
        return PermissionUtils.h(str, Permission.PICTURE_IN_PICTURE) ? l(context) : super.getPermissionIntent(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isGrantedPermission(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.REQUEST_INSTALL_PACKAGES)) {
            return m(context);
        }
        if (PermissionUtils.h(str, Permission.PICTURE_IN_PICTURE)) {
            return n(context);
        }
        return (PermissionUtils.h(str, Permission.READ_PHONE_NUMBERS) || PermissionUtils.h(str, Permission.ANSWER_PHONE_CALLS)) ? PermissionUtils.f(context, str) : super.isGrantedPermission(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isPermissionPermanentDenied(@NonNull Activity activity, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.REQUEST_INSTALL_PACKAGES) || PermissionUtils.h(str, Permission.PICTURE_IN_PICTURE)) {
            return false;
        }
        if (PermissionUtils.h(str, Permission.READ_PHONE_NUMBERS) || PermissionUtils.h(str, Permission.ANSWER_PHONE_CALLS)) {
            return (PermissionUtils.f(activity, str) || PermissionUtils.v(activity, str)) ? false : true;
        }
        return super.isPermissionPermanentDenied(activity, str);
    }
}
