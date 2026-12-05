package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@RequiresApi(api = 29)
class PermissionDelegateImplV29 extends PermissionDelegateImplV28 {
    public static boolean p() {
        return com.bumptech.glide.load.model.stream.a.a();
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isGrantedPermission(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.ACCESS_MEDIA_LOCATION)) {
            return o(context) && PermissionUtils.f(context, Permission.ACCESS_MEDIA_LOCATION);
        }
        if (PermissionUtils.h(str, Permission.ACCESS_BACKGROUND_LOCATION) || PermissionUtils.h(str, Permission.ACTIVITY_RECOGNITION)) {
            return PermissionUtils.f(context, str);
        }
        if (AndroidVersion.d() || !PermissionUtils.h(str, Permission.MANAGE_EXTERNAL_STORAGE) || p()) {
            return super.isGrantedPermission(context, str);
        }
        return false;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV28, com.hjq.permissions.PermissionDelegateImplV26, com.hjq.permissions.PermissionDelegateImplV23, com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isPermissionPermanentDenied(@NonNull Activity activity, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
            if (PermissionUtils.f(activity, Permission.ACCESS_FINE_LOCATION)) {
                return (PermissionUtils.f(activity, str) || PermissionUtils.v(activity, str)) ? false : true;
            }
            return !PermissionUtils.v(activity, Permission.ACCESS_FINE_LOCATION);
        }
        if (PermissionUtils.h(str, Permission.ACCESS_MEDIA_LOCATION)) {
            return (!o(activity) || PermissionUtils.f(activity, str) || PermissionUtils.v(activity, str)) ? false : true;
        }
        if (PermissionUtils.h(str, Permission.ACTIVITY_RECOGNITION)) {
            return (PermissionUtils.f(activity, str) || PermissionUtils.v(activity, str)) ? false : true;
        }
        if (AndroidVersion.d() || !PermissionUtils.h(str, Permission.MANAGE_EXTERNAL_STORAGE) || p()) {
            return super.isPermissionPermanentDenied(activity, str);
        }
        return true;
    }

    public final boolean o(@NonNull Context context) {
        if (AndroidVersion.f() && AndroidVersion.b(context) >= 33) {
            return PermissionUtils.f(context, Permission.READ_MEDIA_IMAGES) || isGrantedPermission(context, Permission.MANAGE_EXTERNAL_STORAGE);
        }
        if (!AndroidVersion.d() || AndroidVersion.b(context) < 30) {
            return PermissionUtils.f(context, Permission.READ_EXTERNAL_STORAGE);
        }
        return PermissionUtils.f(context, Permission.READ_EXTERNAL_STORAGE) || isGrantedPermission(context, Permission.MANAGE_EXTERNAL_STORAGE);
    }
}
