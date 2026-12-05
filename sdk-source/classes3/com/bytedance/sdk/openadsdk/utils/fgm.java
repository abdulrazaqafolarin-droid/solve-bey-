package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fgm {
    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, Double d) {
        if (umlVar == null || umlVar.ll() == null) {
            return;
        }
        Map<String, Object> mapLl = umlVar.ll();
        try {
            Object obj = umlVar.ll().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapLl.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d));
                }
                com.bytedance.sdk.openadsdk.core.sns.bob().kq(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.fax.bob("report Win error", new Object[0]);
        }
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, Double d, String str, String str2) {
        if (umlVar == null || umlVar.ll() == null) {
            return;
        }
        Map<String, Object> mapLl = umlVar.ll();
        try {
            Object obj = umlVar.ll().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapLl.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.sns.bob().kq(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.fax.bob("report Loss error", new Object[0]);
        }
    }
}
