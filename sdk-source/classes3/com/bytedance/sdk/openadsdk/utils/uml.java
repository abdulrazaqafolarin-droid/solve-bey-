package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class uml {
    /* JADX INFO: Access modifiers changed from: private */
    public static com.bytedance.sdk.openadsdk.mxq.kq.oq oq(String str, int i, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        com.bytedance.sdk.openadsdk.mxq.kq.oq oqVar = new com.bytedance.sdk.openadsdk.mxq.kq.oq();
        oqVar.kq(str);
        oqVar.kq(umlVar);
        oqVar.oq(wol.kq(umlVar));
        oqVar.kq(i);
        oqVar.kq(false);
        oqVar.oq(umlVar.wqw());
        return oqVar;
    }

    public static boolean kq(Context context, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str2, boolean z2) {
        if (!(context instanceof Activity)) {
            Activity activityOq = com.bytedance.sdk.openadsdk.core.nze.kq().csi().oq();
            if (activityOq != null && kq(activityOq)) {
                context = activityOq;
            }
        } else if (!kq((Activity) context)) {
            context = null;
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.sns.kq();
        }
        if (context == null) {
            return false;
        }
        wol.kq(umlVar);
        if (!com.bytedance.sdk.component.utils.wcx.kq(str)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(oq(str2, 5, umlVar));
            return false;
        }
        String strOq = com.bytedance.sdk.openadsdk.core.model.uml.oq(context, umlVar);
        if (TextUtils.isEmpty(strOq)) {
            return oq(context, str, umlVar, str2, z2);
        }
        try {
            CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder();
            builder.setUrlBarHidingEnabled(false);
            builder.setShareState(2);
            try {
                CustomTabsIntent customTabsIntentBuild = builder.build();
                if (!(context instanceof Activity)) {
                    customTabsIntentBuild.intent.addFlags(268435456);
                }
                com.bytedance.sdk.openadsdk.core.kq.kq.kq(context, strOq, customTabsIntentBuild, Uri.parse(str));
                if (context instanceof TTBaseActivity) {
                    ((TTBaseActivity) context).bob(true);
                }
                com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq = oq(str2, 100, umlVar);
                oqVarOq.kq(true);
                oqVarOq.oq(8);
                com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq);
            } catch (Throwable th) {
                String message = th.getMessage();
                com.bytedance.sdk.component.utils.fax.bob("OpenUtils", message);
                com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq2 = oq(str2, 13, umlVar);
                oqVarOq2.bob(message);
                com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq2);
                oq(context, str, umlVar, str2, true);
            }
            return true;
        } catch (Throwable th2) {
            String message2 = th2.getMessage();
            com.bytedance.sdk.component.utils.fax.bob("OpenUtils", message2);
            com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq3 = oq(str2, 12, umlVar);
            oqVarOq3.bob(message2);
            com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq3);
            return oq(context, str, umlVar, str2, z2);
        }
    }

    private static boolean oq(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.uml umlVar, final String str2, boolean z2) {
        Intent intent = new Intent("android.intent.action.VIEW");
        try {
            intent.setData(Uri.parse(str));
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return com.bytedance.sdk.component.utils.oq.kq(context, intent, new com.bytedance.sdk.component.utils.oq.InterfaceC0049oq() { // from class: com.bytedance.sdk.openadsdk.utils.uml.1
                @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
                public void kq() {
                    com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq = uml.oq(str2, 100, umlVar);
                    oqVarOq.kq(true);
                    oqVarOq.oq(2);
                    com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq);
                }

                @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
                public void kq(Throwable th) {
                    String message = th.getMessage();
                    com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq = uml.oq(str2, 7, umlVar);
                    oqVarOq.bob(message);
                    oqVarOq.oq(2);
                    com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq);
                }
            }, z2);
        } catch (Throwable th) {
            String message = th.getMessage();
            com.bytedance.sdk.openadsdk.mxq.kq.oq oqVarOq = oq(str2, 6, umlVar);
            oqVarOq.bob(message);
            oqVarOq.oq(2);
            com.bytedance.sdk.openadsdk.fou.bob.kq(oqVarOq);
            return false;
        }
    }

    public static boolean kq(Context context, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str2) {
        if (context instanceof Activity) {
            if (!kq((Activity) context)) {
                context = null;
            }
        } else {
            Activity activityOq = com.bytedance.sdk.openadsdk.core.nze.kq().csi().oq();
            if (activityOq != null && kq(activityOq)) {
                context = activityOq;
            }
        }
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.sns.kq();
        }
        Context context2 = context;
        if (context2 == null || !kq(str)) {
            return false;
        }
        new Intent("android.intent.action.VIEW").setData(Uri.parse(str));
        HashMap map = new HashMap();
        map.put("deeplink_url", str);
        map.put("jsb_deeplink", 1);
        return com.bytedance.sdk.openadsdk.fax.kq.kq.kq.kq(context2, str, umlVar, wol.oq(umlVar), map, true);
    }

    public static boolean kq(String str) {
        return !TextUtils.isEmpty(str);
    }

    public static boolean kq(Activity activity) {
        return (activity == null || activity.isDestroyed() || activity.isFinishing()) ? false : true;
    }
}
