package com.bytedance.sdk.component.adexpress.dynamic.csi;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.oq.wki;
import com.bytedance.sdk.component.utils.uml;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.share.internal.ShareConstants;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx {
    private static final Set<String> kq = Collections.unmodifiableSet(new HashSet(Arrays.asList("dislike", "close", "close-fill", "webview-close")));
    private static String oq;

    /* JADX WARN: Code duplicated, block: B:219:0x0437  */
    /* JADX WARN: Code duplicated, block: B:222:0x0445 A[Catch: Exception -> 0x0456, TryCatch #5 {Exception -> 0x0456, blocks: (B:220:0x043b, B:222:0x0445, B:227:0x044f), top: B:282:0x043b }] */
    /* JADX WARN: Code duplicated, block: B:224:0x044b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:226:0x044e  */
    public static oq.bob kq(String str, String str2, String str3, boolean z2, boolean z3, int i, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, double d, int i2, double d2, String str4, wki wkiVar) {
        float f;
        float f2;
        oq.bob bobVarKq;
        int i3;
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi;
        String strOptString = str;
        int i4 = i;
        String strFou = wkiVar.fou();
        int iRjo = wkiVar.rjo();
        if (com.bytedance.sdk.component.adexpress.fou.oq() && i2 != 4 && (TextUtils.equals(str2, "text_star") || TextUtils.equals(str2, "score-count") || TextUtils.equals(str2, "score-count-type-1") || TextUtils.equals(str2, "score-count-type-2"))) {
            return new oq.bob(0.0f, 0.0f);
        }
        oq.bob bobVar = new oq.bob();
        if (strOptString.startsWith("<svg") || kq.contains(str2)) {
            try {
                if ("close".equals(str2) || (com.bytedance.sdk.component.adexpress.fou.oq() && "close-fill".equals(str2))) {
                    float fOptDouble = (float) new JSONObject(str3).optDouble("fontSize");
                    bobVar.kq = fOptDouble;
                    bobVar.oq = fOptDouble;
                    return bobVar;
                }
            } catch (Exception unused) {
            }
            bobVar.kq = 10.0f;
            bobVar.oq = 10.0f;
            return bobVar;
        }
        if ("logo".equals(str2)) {
            if (!com.bytedance.sdk.component.adexpress.fou.oq() && ((!TextUtils.isEmpty(str) && strOptString.contains("adx:")) || oq())) {
                return oq() ? kq(bobVar, strOptString, str3, oq) : kq(bobVar, strOptString, str3, "");
            }
            bobVar.kq = "union".equals(strOptString) ? 14.0f : 20.0f;
            bobVar.oq = 10.0f;
            if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                String strIbd = wkiVar.ibd();
                if ("union".equals(strOptString) && TextUtils.isEmpty(strIbd)) {
                    bobVar.kq = 0.0f;
                }
                String str5 = str2 + strOptString;
                float fOq = (float) oq(str3);
                if (str5.contains("logoad")) {
                    String strRs = wkiVar.rs();
                    if (!TextUtils.isEmpty(strRs)) {
                        return kq(strRs, str3);
                    }
                    bobVar.kq = 0.0f;
                }
                bobVar.oq = fOq;
            }
            return bobVar;
        }
        if ("development-name".equals(str2)) {
            strOptString = uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_text_privacy_development") + strOptString;
        }
        if ("app-version".equals(str2)) {
            strOptString = uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_text_privacy_app_version") + strOptString;
        }
        int i5 = 0;
        if ("score-count".equals(str2)) {
            try {
                i5 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused2) {
            }
            if (com.bytedance.sdk.component.adexpress.fou.oq() && i5 < 0) {
                return new oq.bob(0.0f, 0.0f);
            }
            return kq("(" + String.format(uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_comment_num"), Integer.valueOf(i5)) + ")", str3);
        }
        if ("score-count-type-2".equals(str2)) {
            try {
                i5 = Integer.parseInt(strOptString);
            } catch (NumberFormatException unused3) {
            }
            if (com.bytedance.sdk.component.adexpress.fou.oq() && i5 < 0) {
                return new oq.bob(0.0f, 0.0f);
            }
            return kq("(" + String.format(new DecimalFormat("###,###,###").format(i5), Integer.valueOf(i5)) + ")", str3);
        }
        if ("feedback-dislike".equals(str2) && com.bytedance.sdk.component.adexpress.fou.oq()) {
            oq.bob bobVar2 = new oq.bob();
            float fOq2 = (float) oq(str3);
            bobVar2.kq = fOq2;
            bobVar2.oq = fOq2;
            return bobVar2;
        }
        if ("skip-with-time-countdown".equals(str2) || TextUtils.equals("skip-with-countdowns-video-countdown", str2)) {
            if (!wkiVar.kq() || !com.bytedance.sdk.component.adexpress.fou.rhi.oq(strFou)) {
                return d < 10.0d ? kq("0S", str3) : kq("00S", str3);
            }
            if (((int) (d + 0.5d)) - iRjo < 10) {
                return com.bytedance.sdk.component.adexpress.fou.oq() ? kq("0s", str3) : kq(String.format(uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_full_skip"), AppEventsConstants.EVENT_PARAM_VALUE_NO), str3);
            }
            return com.bytedance.sdk.component.adexpress.fou.oq() ? kq("00s", str3) : kq(String.format(uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_full_skip"), "00"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-btn", str2)) {
            return kq("| " + uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_screen_skip_tx"), str3);
        }
        if (TextUtils.equals("skip-with-countdowns-skip-countdown", str2)) {
            return kq("| ".concat(String.format(uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_full_skip_count_down"), "00")), str3);
        }
        if ("skip-with-time-skip-btn".equals(str2)) {
            oq.bob bobVarKq2 = kq("| " + uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_screen_skip_tx"), str3);
            if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                try {
                    bobVarKq2.oq = (float) ((((double) bobVarKq2.oq) * new JSONObject(str3).optDouble("lineHeight")) / 1.2d);
                } catch (Throwable unused4) {
                }
                bobVarKq2.kq = bobVarKq2.oq;
            }
            return bobVarKq2;
        }
        if ("skip".equals(str2)) {
            return kq(uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_screen_skip_tx"), str3);
        }
        if ("timedown".equals(str2)) {
            return kq("0.0", str3);
        }
        if ("text_star".equals(str2)) {
            return (!com.bytedance.sdk.component.adexpress.fou.oq() || (d2 >= 0.0d && d2 <= 5.0d)) ? kq("0.0", str3) : new oq.bob(0.0f, 0.0f);
        }
        if (TextUtils.equals("privacy-detail", str2)) {
            return kq("Permission list | Privacy policy", str3);
        }
        if ("arrowButton".equals(str2)) {
            return kq("Download", str3);
        }
        if ("text".equals(str2) && com.bytedance.sdk.component.adexpress.fou.oq() && TextUtils.isEmpty(strOptString) && (rhiVarCsi = sytVar.nn().csi()) != null) {
            strOptString = rhiVarCsi.wj() != null ? sytVar.nn().csi().wj().optString(com.bytedance.sdk.component.adexpress.fou.rjo.bob(com.bytedance.sdk.component.adexpress.fou.kq())) : "";
        }
        if ("fillButton".equals(str2) || "text".equals(str2) || "button".equals(str2) || "downloadWithIcon".equals(str2) || "downloadButton".equals(str2) || "laceButton".equals(str2) || "cardButton".equals(str2) || "colourMixtureButton".equals(str2) || "arrowButton".equals(str2) || ((ShareConstants.FEED_SOURCE_PARAM.equals(str2) && !(com.bytedance.sdk.component.adexpress.fou.oq() && "open_ad".equals(strFou))) || TextUtils.equals("app-version", str2) || TextUtils.equals("development-name", str2))) {
            return kq(strOptString, str3);
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int length = strOptString.length();
            float fOptDouble2 = (float) jSONObject.optDouble("fontSize");
            float fOptDouble3 = (float) jSONObject.optDouble("letterSpacing");
            float fOptDouble4 = (float) jSONObject.optDouble("lineHeight");
            float fOptDouble5 = (float) jSONObject.optDouble("maxWidth");
            float f3 = (length * (fOptDouble2 + fOptDouble3)) - fOptDouble3;
            if ("muted".equals(str2)) {
                bobVar.kq = fOptDouble2;
                bobVar.oq = fOptDouble2;
                return bobVar;
            }
            if ("star".equals(str2)) {
                if (com.bytedance.sdk.component.adexpress.fou.oq() && (d2 < 0.0d || d2 > 5.0d || i2 != 4)) {
                    return new oq.bob(0.0f, 0.0f);
                }
                oq.bob bobVarKq3 = kq("str", str3);
                bobVarKq3.kq = fOptDouble2 * 5.0f;
                return bobVarKq3;
            }
            if ("icon".equals(str2)) {
                bobVar.kq = fOptDouble2;
                bobVar.oq = fOptDouble2;
                return bobVar;
            }
            if (!z2) {
                f = (float) (((double) (fOptDouble4 * fOptDouble2)) * 1.2d);
                if (f3 <= fOptDouble5) {
                    f2 = f3;
                }
                if ("title".equals(str2) || (com.bytedance.sdk.component.adexpress.fou.oq() && "open_ad".equals(strFou) && ShareConstants.FEED_SOURCE_PARAM.equals(str2))) {
                    try {
                        bobVarKq = kq(strOptString.replace('\n', ' '), str3, false);
                        if (z2) {
                            i3 = ((int) (f3 / fOptDouble5)) + 1;
                            if (z3 || i3 < i4) {
                                i4 = i3;
                            }
                            bobVarKq.oq *= i4;
                        }
                        return bobVarKq;
                    } catch (Exception unused5) {
                    }
                }
                bobVar.kq = f2;
                bobVar.oq = f;
                return bobVar;
            }
            int i6 = ((int) (f3 / fOptDouble5)) + 1;
            if (z3 && i6 >= i4) {
                i6 = i4;
            }
            f = (float) (((double) (fOptDouble4 * fOptDouble2 * i6)) * 1.2d);
            f2 = fOptDouble5;
            if ("title".equals(str2)) {
                bobVarKq = kq(strOptString.replace('\n', ' '), str3, false);
                if (z2) {
                    i3 = ((int) (f3 / fOptDouble5)) + 1;
                    if (z3) {
                        i4 = i3;
                    } else {
                        i4 = i3;
                    }
                    bobVarKq.oq *= i4;
                }
                return bobVarKq;
            }
            bobVarKq = kq(strOptString.replace('\n', ' '), str3, false);
            if (z2) {
                i3 = ((int) (f3 / fOptDouble5)) + 1;
                if (z3) {
                    i4 = i3;
                } else {
                    i4 = i3;
                }
                bobVarKq.oq *= i4;
            }
            return bobVarKq;
            return bobVar;
        } catch (JSONException unused6) {
        }
    }

    public static double oq(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString("fontSize"));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] oq(String str, float f, boolean z2) {
        try {
            TextView textView = new TextView(com.bytedance.sdk.component.adexpress.fou.kq());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z2) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean oq() {
        return !TextUtils.isEmpty(oq);
    }

    public static String kq(String str) {
        String[] strArrSplit;
        return (TextUtils.isEmpty(str) || (strArrSplit = str.split("adx:")) == null || strArrSplit.length < 2) ? "" : strArrSplit[1];
    }

    private static oq.bob kq(oq.bob bobVar, String str, String str2, String str3) {
        if (str.contains("union")) {
            bobVar.kq = 0.0f;
            bobVar.oq = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = kq(str);
            }
            if (TextUtils.isEmpty(str3)) {
                bobVar.kq = 0.0f;
                bobVar.oq = 0.0f;
            } else {
                return kq(str3, str2);
            }
        }
        return bobVar;
    }

    public static oq.bob kq(String str, String str2) {
        return kq(str, str2, false);
    }

    public static oq.bob kq(String str, String str2, boolean z2) {
        oq.bob bobVar = new oq.bob();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] iArrKq = kq(str, (float) oq(str2), z2);
            bobVar.kq = iArrKq[0];
            bobVar.oq = iArrKq[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                bobVar.oq = 0.0f;
            }
        } catch (Exception unused) {
        }
        return bobVar;
    }

    public static int[] kq(String str, float f, boolean z2) {
        int[] iArrOq = oq(str, f, z2);
        return new int[]{com.bytedance.sdk.component.adexpress.fou.rjo.oq(com.bytedance.sdk.component.adexpress.fou.kq(), iArrOq[0]), com.bytedance.sdk.component.adexpress.fou.rjo.oq(com.bytedance.sdk.component.adexpress.fou.kq(), iArrOq[1])};
    }

    public static String kq() {
        return oq;
    }
}
