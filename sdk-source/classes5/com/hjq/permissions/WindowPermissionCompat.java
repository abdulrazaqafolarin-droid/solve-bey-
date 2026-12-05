package com.hjq.permissions;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class WindowPermissionCompat {
    public static Intent a(@NonNull Context context) {
        if (AndroidVersion.l()) {
            if (AndroidVersion.d() && PhoneRomUtils.m() && PhoneRomUtils.n()) {
                return StartActivityManager.a(PermissionIntentManager.f(context), PermissionIntentManager.b(context));
            }
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(PermissionUtils.l(context));
            return PermissionUtils.a(context, intent) ? intent : PermissionIntentManager.b(context);
        }
        if (PhoneRomUtils.j()) {
            return StartActivityManager.a(PermissionIntentManager.d(context), PermissionIntentManager.b(context));
        }
        if (PhoneRomUtils.m()) {
            return StartActivityManager.a(PhoneRomUtils.n() ? PermissionIntentManager.g(context) : null, PermissionIntentManager.b(context));
        }
        if (PhoneRomUtils.i()) {
            return StartActivityManager.a(PermissionIntentManager.c(context), PermissionIntentManager.b(context));
        }
        if (PhoneRomUtils.p()) {
            return StartActivityManager.a(PermissionIntentManager.k(context), PermissionIntentManager.b(context));
        }
        return PhoneRomUtils.o() ? StartActivityManager.a(PermissionIntentManager.i(context), PermissionIntentManager.b(context)) : PermissionIntentManager.b(context);
    }

    public static boolean b(@NonNull Context context) {
        if (AndroidVersion.l()) {
            return Settings.canDrawOverlays(context);
        }
        if (AndroidVersion.i()) {
            return PermissionUtils.e(context, "OP_SYSTEM_ALERT_WINDOW", 24);
        }
        return true;
    }
}
