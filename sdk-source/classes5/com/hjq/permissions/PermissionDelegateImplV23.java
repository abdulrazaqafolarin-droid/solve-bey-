package com.hjq.permissions;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@RequiresApi(api = 23)
class PermissionDelegateImplV23 extends PermissionDelegateImplV21 {
    public static Intent e(@NonNull Context context) {
        Intent intent = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        intent.setData(PermissionUtils.l(context));
        if (!PermissionUtils.a(context, intent)) {
            intent = new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        }
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static Intent f(@NonNull Context context) {
        Intent intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS");
        intent.setData(PermissionUtils.l(context));
        if (PhoneRomUtils.k() || PhoneRomUtils.l()) {
            intent = new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
        }
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static Intent g(@NonNull Context context) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(PermissionUtils.l(context));
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static boolean h(@NonNull Context context) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).isIgnoringBatteryOptimizations(context.getPackageName());
    }

    public static boolean i(@NonNull Context context) {
        return ((NotificationManager) context.getSystemService(NotificationManager.class)).isNotificationPolicyAccessGranted();
    }

    public static boolean j(@NonNull Context context) {
        if (AndroidVersion.l()) {
            return Settings.System.canWrite(context);
        }
        return true;
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public Intent getPermissionIntent(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.WRITE_SETTINGS)) {
            return g(context);
        }
        if (PermissionUtils.h(str, Permission.ACCESS_NOTIFICATION_POLICY)) {
            return f(context);
        }
        return PermissionUtils.h(str, Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS) ? e(context) : super.getPermissionIntent(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isGrantedPermission(@NonNull Context context, @NonNull String str) {
        if (!AndroidVersion.f()) {
            if (PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) {
                return super.isGrantedPermission(context, str);
            }
            if (PermissionUtils.h(str, Permission.NEARBY_WIFI_DEVICES)) {
                return PermissionUtils.f(context, Permission.ACCESS_FINE_LOCATION);
            }
            if (PermissionUtils.h(str, Permission.BODY_SENSORS_BACKGROUND)) {
                return PermissionUtils.f(context, Permission.BODY_SENSORS);
            }
            if (PermissionUtils.h(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.h(str, Permission.READ_MEDIA_VIDEO) || PermissionUtils.h(str, Permission.READ_MEDIA_AUDIO)) {
                return PermissionUtils.f(context, Permission.READ_EXTERNAL_STORAGE);
            }
        }
        if (!AndroidVersion.e()) {
            if (PermissionUtils.h(str, Permission.BLUETOOTH_SCAN)) {
                return PermissionUtils.f(context, Permission.ACCESS_FINE_LOCATION);
            }
            if (PermissionUtils.h(str, Permission.BLUETOOTH_CONNECT) || PermissionUtils.h(str, Permission.BLUETOOTH_ADVERTISE)) {
                return true;
            }
        }
        if (!AndroidVersion.d() && PermissionUtils.h(str, Permission.MANAGE_EXTERNAL_STORAGE)) {
            return PermissionUtils.f(context, Permission.READ_EXTERNAL_STORAGE) && PermissionUtils.f(context, Permission.WRITE_EXTERNAL_STORAGE);
        }
        if (!AndroidVersion.c()) {
            if (PermissionUtils.h(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
                return PermissionUtils.f(context, Permission.ACCESS_FINE_LOCATION);
            }
            if (PermissionUtils.h(str, Permission.ACTIVITY_RECOGNITION)) {
                return true;
            }
            if (PermissionUtils.h(str, Permission.ACCESS_MEDIA_LOCATION)) {
                return PermissionUtils.f(context, Permission.READ_EXTERNAL_STORAGE);
            }
        }
        if (!AndroidVersion.o() && PermissionUtils.h(str, Permission.ACCEPT_HANDOVER)) {
            return true;
        }
        if (!AndroidVersion.n()) {
            if (PermissionUtils.h(str, Permission.ANSWER_PHONE_CALLS)) {
                return true;
            }
            if (PermissionUtils.h(str, Permission.READ_PHONE_NUMBERS)) {
                return PermissionUtils.f(context, Permission.READ_PHONE_STATE);
            }
        }
        if (PermissionUtils.h(str, Permission.GET_INSTALLED_APPS) || PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) {
            return super.isGrantedPermission(context, str);
        }
        if (!PermissionUtils.q(str)) {
            return PermissionUtils.f(context, str);
        }
        if (PermissionUtils.h(str, Permission.WRITE_SETTINGS)) {
            return j(context);
        }
        if (PermissionUtils.h(str, Permission.ACCESS_NOTIFICATION_POLICY)) {
            return i(context);
        }
        return PermissionUtils.h(str, Permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS) ? h(context) : super.isGrantedPermission(context, str);
    }

    @Override // com.hjq.permissions.PermissionDelegateImplV21, com.hjq.permissions.PermissionDelegateImplV19, com.hjq.permissions.PermissionDelegateImplV18, com.hjq.permissions.PermissionDelegateImplV14, com.hjq.permissions.PermissionDelegate
    public boolean isPermissionPermanentDenied(@NonNull Activity activity, @NonNull String str) {
        if (!AndroidVersion.f()) {
            if (PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) {
                return super.isPermissionPermanentDenied(activity, str);
            }
            if (PermissionUtils.h(str, Permission.NEARBY_WIFI_DEVICES)) {
                return (PermissionUtils.f(activity, Permission.ACCESS_FINE_LOCATION) || PermissionUtils.v(activity, Permission.ACCESS_FINE_LOCATION)) ? false : true;
            }
            if (PermissionUtils.h(str, Permission.BODY_SENSORS_BACKGROUND)) {
                return (PermissionUtils.f(activity, Permission.BODY_SENSORS) || PermissionUtils.v(activity, Permission.BODY_SENSORS)) ? false : true;
            }
            if (PermissionUtils.h(str, Permission.READ_MEDIA_IMAGES) || PermissionUtils.h(str, Permission.READ_MEDIA_VIDEO) || PermissionUtils.h(str, Permission.READ_MEDIA_AUDIO)) {
                return (PermissionUtils.f(activity, Permission.READ_EXTERNAL_STORAGE) || PermissionUtils.v(activity, Permission.READ_EXTERNAL_STORAGE)) ? false : true;
            }
        }
        if (!AndroidVersion.e()) {
            if (PermissionUtils.h(str, Permission.BLUETOOTH_SCAN)) {
                return (PermissionUtils.f(activity, Permission.ACCESS_FINE_LOCATION) || PermissionUtils.v(activity, Permission.ACCESS_FINE_LOCATION)) ? false : true;
            }
            if (PermissionUtils.h(str, Permission.BLUETOOTH_CONNECT) || PermissionUtils.h(str, Permission.BLUETOOTH_ADVERTISE)) {
                return false;
            }
        }
        if (!AndroidVersion.c()) {
            if (PermissionUtils.h(str, Permission.ACCESS_BACKGROUND_LOCATION)) {
                return (PermissionUtils.f(activity, Permission.ACCESS_FINE_LOCATION) || PermissionUtils.v(activity, Permission.ACCESS_FINE_LOCATION)) ? false : true;
            }
            if (PermissionUtils.h(str, Permission.ACTIVITY_RECOGNITION)) {
                return false;
            }
            if (PermissionUtils.h(str, Permission.ACCESS_MEDIA_LOCATION)) {
                return (PermissionUtils.f(activity, Permission.READ_EXTERNAL_STORAGE) || PermissionUtils.v(activity, Permission.READ_EXTERNAL_STORAGE)) ? false : true;
            }
        }
        if (!AndroidVersion.o() && PermissionUtils.h(str, Permission.ACCEPT_HANDOVER)) {
            return false;
        }
        if (!AndroidVersion.n()) {
            if (PermissionUtils.h(str, Permission.ANSWER_PHONE_CALLS)) {
                return false;
            }
            if (PermissionUtils.h(str, Permission.READ_PHONE_NUMBERS)) {
                return (PermissionUtils.f(activity, Permission.READ_PHONE_STATE) || PermissionUtils.v(activity, Permission.READ_PHONE_STATE)) ? false : true;
            }
        }
        if (PermissionUtils.h(str, Permission.GET_INSTALLED_APPS) || PermissionUtils.h(str, Permission.POST_NOTIFICATIONS)) {
            return super.isPermissionPermanentDenied(activity, str);
        }
        if (PermissionUtils.q(str)) {
            return false;
        }
        return (PermissionUtils.f(activity, str) || PermissionUtils.v(activity, str)) ? false : true;
    }
}
