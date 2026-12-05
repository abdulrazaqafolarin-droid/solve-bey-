package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    private static String bob = null;
    private static volatile int fou = 0;
    private static volatile String kq = "";
    private static volatile String oq = "";

    public static String bob() {
        if (fou != 0) {
            return oq;
        }
        kq();
        return oq;
    }

    public static String fou() {
        if (TextUtils.isEmpty(bob)) {
            bob = sns.kq().getPackageManager().getInstallerPackageName(wol.rhi());
        }
        if (bob == null) {
            bob = "";
        }
        return bob;
    }

    public static String oq() {
        if (fou != 0) {
            return kq;
        }
        kq();
        return kq;
    }

    public static void kq() {
        try {
            AppSet.getClient(sns.kq()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Keep
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = fou.kq = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = fou.oq = appSetIdInfo.getId();
                    int unused3 = fou.fou = 1;
                }
            });
        } catch (Throwable unused) {
            fou = 2;
        }
    }
}
