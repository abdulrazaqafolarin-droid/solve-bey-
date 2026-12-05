package com.hjq.permissions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class PermissionIntentManager {
    @NonNull
    public static Intent a() {
        return new Intent("android.settings.SETTINGS");
    }

    @NonNull
    public static Intent b(@NonNull Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(PermissionUtils.l(context));
        if (PermissionUtils.a(context, intent)) {
            return intent;
        }
        Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
        if (PermissionUtils.a(context, intent2)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        return PermissionUtils.a(context, intent3) ? intent3 : a();
    }

    @Nullable
    public static Intent c(Context context) {
        Intent intent = new Intent("com.oppo.safe.permission.PermissionTopActivity");
        Intent intentJ = j(context);
        if (!PermissionUtils.a(context, intent)) {
            intent = null;
        }
        return PermissionUtils.a(context, intentJ) ? StartActivityManager.a(intent, intentJ) : intent;
    }

    @Nullable
    public static Intent d(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.huawei.systemmanager", "com.huawei.systemmanager.addviewmonitor.AddViewMonitorActivity");
        Intent intent2 = new Intent();
        intent2.setClassName("com.huawei.systemmanager", "com.huawei.notificationmanager.ui.NotificationManagmentActivity");
        Intent intentE = e(context);
        String strD = PhoneRomUtils.d();
        if (strD == null) {
            strD = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (strD.startsWith("3.0")) {
            if (!PermissionUtils.a(context, intent2)) {
                intent2 = null;
            }
            if (PermissionUtils.a(context, intent)) {
                intent2 = StartActivityManager.a(intent2, intent);
            }
        } else {
            if (!PermissionUtils.a(context, intent)) {
                intent = null;
            }
            intent2 = PermissionUtils.a(context, intent2) ? StartActivityManager.a(intent, intent2) : intent;
        }
        return PermissionUtils.a(context, intentE) ? StartActivityManager.a(intent2, intentE) : intent2;
    }

    @Nullable
    public static Intent e(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.huawei.systemmanager");
        if (PermissionUtils.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    @Nullable
    public static Intent f(Context context) {
        Intent intentPutExtra = new Intent().setAction("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", context.getPackageName());
        Intent intentM = m(context);
        if (!PermissionUtils.a(context, intentPutExtra)) {
            intentPutExtra = null;
        }
        return PermissionUtils.a(context, intentM) ? StartActivityManager.a(intentPutExtra, intentM) : intentPutExtra;
    }

    @Nullable
    public static Intent g(Context context) {
        return f(context);
    }

    @Nullable
    public static Intent h(Context context) {
        Intent intent = new Intent();
        intent.setClassName("com.android.settings", "com.android.settings.Settings$AppOpsDetailsActivity");
        Bundle bundle = new Bundle();
        bundle.putString("package", context.getPackageName());
        intent.putExtra(":settings:show_fragment_args", bundle);
        intent.setData(PermissionUtils.l(context));
        if (PermissionUtils.a(context, intent)) {
            return intent;
        }
        return null;
    }

    @Nullable
    public static Intent i(Context context) {
        return h(context);
    }

    @Nullable
    public static Intent j(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.oppo.safe");
        if (PermissionUtils.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        Intent launchIntentForPackage2 = context.getPackageManager().getLaunchIntentForPackage("com.color.safecenter");
        if (PermissionUtils.a(context, launchIntentForPackage2)) {
            return launchIntentForPackage2;
        }
        Intent launchIntentForPackage3 = context.getPackageManager().getLaunchIntentForPackage("com.oplus.safecenter");
        if (PermissionUtils.a(context, launchIntentForPackage3)) {
            return launchIntentForPackage3;
        }
        return null;
    }

    @Nullable
    public static Intent k(Context context) {
        Intent intentL = l(context);
        if (PermissionUtils.a(context, intentL)) {
            return intentL;
        }
        return null;
    }

    @Nullable
    public static Intent l(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.iqoo.secure");
        if (PermissionUtils.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }

    @Nullable
    public static Intent m(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.miui.securitycenter");
        if (PermissionUtils.a(context, launchIntentForPackage)) {
            return launchIntentForPackage;
        }
        return null;
    }
}
