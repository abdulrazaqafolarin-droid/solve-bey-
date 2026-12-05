package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.internal.security.CertificateUtil;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static String kq;

    public static String bob() {
        return BuildConfig.VERSION_NAME;
    }

    public static String csi() {
        return com.bytedance.sdk.openadsdk.core.dgq.oq().syt();
    }

    public static String fou() {
        return wol.syt();
    }

    public static String kq() {
        return "open_news";
    }

    public static String oq() {
        return "1371";
    }

    public static String rhi() {
        return com.bytedance.sdk.component.utils.wcx.rjo(com.bytedance.sdk.openadsdk.core.sns.kq());
    }

    public static String rjo() {
        try {
            if (!TextUtils.isEmpty(kq)) {
                return kq;
            }
            String strKq = com.bytedance.sdk.openadsdk.core.dgq.kq("sdk_app_sha1", 259200000L);
            kq = strKq;
            if (kq(strKq)) {
                return kq;
            }
            String strKq2 = com.bytedance.sdk.component.utils.bob.kq(com.bytedance.sdk.openadsdk.core.sns.kq());
            kq = strKq2;
            if (!kq(strKq2)) {
                return "";
            }
            String upperCase = kq.toUpperCase();
            kq = upperCase;
            com.bytedance.sdk.openadsdk.core.dgq.kq("sdk_app_sha1", upperCase);
            return kq;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String kq(Context context) {
        return com.bytedance.sdk.openadsdk.core.vvw.kq(context);
    }

    private static boolean kq(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(CertificateUtil.DELIMITER)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }
}
