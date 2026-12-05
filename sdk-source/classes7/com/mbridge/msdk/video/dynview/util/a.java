package com.mbridge.msdk.video.dynview.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: UIControlUtil.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class a {
    public static int a(CampaignEx campaignEx) {
        if (campaignEx == null || campaignEx.getRewardTemplateMode() == null) {
            return 1;
        }
        return campaignEx.getRewardTemplateMode().g();
    }

    public static int b(CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
            int iK = campaignEx.getRewardTemplateMode().k();
            if (iK != 302 && iK != 802 && iK != 902) {
                if (iK == 904) {
                    if (!a(campaignEx.getRewardTemplateMode().j())) {
                        return -1;
                    }
                }
            }
            return -3;
        }
        return 100;
    }

    public static boolean a(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static String a(long j, Context context) {
        String strP = m0.p(context);
        if (strP.startsWith("zh")) {
            if (!strP.contains("TW") && !strP.contains("HK")) {
                return j + " 秒后自动播放";
            }
            return j + " 秒後自動播放";
        }
        if (strP.startsWith("ja")) {
            return j + " 秒後自動的に再生 ";
        }
        if (strP.startsWith("de")) {
            return "Automatische Wiedergabe nach " + j + " Sekunden";
        }
        if (strP.startsWith("ko")) {
            return j + " 초 후 자동 재생 ";
        }
        if (strP.startsWith("fr")) {
            return "Lecture de vidéo dans " + j + " secondes";
        }
        if (strP.startsWith("ar")) {
            return " ثوان" + j + "لعب تلقائيا بعد ";
        }
        if (strP.startsWith("ru")) {
            return "Автовоспроизведение через " + j + " секунд";
        }
        return "Auto play after " + j + " s";
    }

    public static String a(Context context, int i) {
        String str;
        if (i == 1) {
            str = "_por";
        } else {
            str = "_land";
        }
        String strP = m0.p(context);
        if (strP.startsWith("zh")) {
            if (!strP.contains("TW") && !strP.contains("HK")) {
                return "mbridge_reward_two_title_zh";
            }
            return "mbridge_reward_two_title_zh_trad";
        }
        if (strP.startsWith("ja")) {
            return "mbridge_reward_two_title_japan" + str;
        }
        if (strP.startsWith("de")) {
            return "mbridge_reward_two_title_germany" + str;
        }
        if (strP.startsWith("ko")) {
            return "mbridge_reward_two_title_korea" + str;
        }
        if (strP.startsWith("fr")) {
            return "mbridge_reward_two_title_france" + str;
        }
        if (strP.startsWith("ar")) {
            return "mbridge_reward_two_title_arabia" + str;
        }
        if (strP.startsWith("ru")) {
            return "mbridge_reward_two_title_russian" + str;
        }
        return "mbridge_reward_two_title_en" + str;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter("alecfc");
            return !TextUtils.isEmpty(queryParameter) && queryParameter.equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            return "";
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return "";
        }
    }
}
