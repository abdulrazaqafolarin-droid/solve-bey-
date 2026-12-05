package com.hjq.permissions;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class NotificationListenerPermissionCompat {
    public static Intent a(@NonNull Context context) {
        AndroidManifestInfo.ServiceInfo serviceInfo;
        Intent intent = null;
        if (AndroidVersion.d()) {
            AndroidManifestInfo androidManifestInfoK = PermissionUtils.k(context);
            if (androidManifestInfoK == null) {
                serviceInfo = null;
                break;
            }
            serviceInfo = null;
            for (AndroidManifestInfo.ServiceInfo serviceInfo2 : androidManifestInfoK.f) {
                if (TextUtils.equals(serviceInfo2.b, Permission.BIND_NOTIFICATION_LISTENER_SERVICE)) {
                    if (serviceInfo != null) {
                        serviceInfo = null;
                        break;
                    }
                    serviceInfo = serviceInfo2;
                }
            }
            if (serviceInfo != null) {
                Intent intent2 = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                intent2.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", new ComponentName(context, serviceInfo.a).flattenToString());
                if (PermissionUtils.a(context, intent2)) {
                    intent = intent2;
                }
            }
        }
        if (intent == null) {
            intent = AndroidVersion.k() ? new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS") : new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        }
        return !PermissionUtils.a(context, intent) ? PermissionIntentManager.b(context) : intent;
    }

    public static boolean b(@NonNull Context context) {
        if (!AndroidVersion.h()) {
            return true;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        for (String str : string.split(":")) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (TextUtils.equals(componentNameUnflattenFromString.getPackageName(), context.getPackageName())) {
                try {
                    Class.forName(componentNameUnflattenFromString.getClassName());
                    return true;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }
}
