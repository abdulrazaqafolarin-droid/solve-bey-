package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@RequiresApi(api = 14)
class PermissionDelegateImplV14 implements PermissionDelegate {
    public static Intent a(@NonNull Context context) {
        Intent intentPrepare = VpnService.prepare(context);
        return !PermissionUtils.a(context, intentPrepare) ? PermissionIntentManager.b(context) : intentPrepare;
    }

    public static boolean b(@NonNull Context context) {
        return VpnService.prepare(context) == null;
    }

    @Override // com.hjq.permissions.PermissionDelegate
    public Intent getPermissionIntent(@NonNull Context context, @NonNull String str) {
        return PermissionUtils.h(str, Permission.BIND_VPN_SERVICE) ? a(context) : PermissionIntentManager.b(context);
    }

    @Override // com.hjq.permissions.PermissionDelegate
    public boolean isGrantedPermission(@NonNull Context context, @NonNull String str) {
        if (PermissionUtils.h(str, Permission.BIND_VPN_SERVICE)) {
            return b(context);
        }
        return true;
    }

    @Override // com.hjq.permissions.PermissionDelegate
    public boolean isPermissionPermanentDenied(@NonNull Activity activity, @NonNull String str) {
        return false;
    }
}
