package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.facebook.share.internal.ShareConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nz {
    private static boolean kq = false;

    public static void kq(boolean z2) {
        kq = z2;
    }

    private static com.bytedance.sdk.openadsdk.mxq.kq.oq kq(int i, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        com.bytedance.sdk.openadsdk.mxq.kq.oq oqVar = new com.bytedance.sdk.openadsdk.mxq.kq.oq();
        oqVar.kq(com.bytedance.sdk.openadsdk.fou.oq.kq.kq);
        oqVar.kq(umlVar);
        oqVar.oq(com.bytedance.sdk.openadsdk.utils.wol.kq(umlVar));
        oqVar.kq(i);
        oqVar.kq(false);
        oqVar.oq(umlVar.wqw());
        return oqVar;
    }

    public static boolean kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable com.bytedance.sdk.openadsdk.core.fou.kq kqVar, String str, @Nullable com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar, boolean z2, int i2) {
        String strKq;
        com.bytedance.sdk.openadsdk.fou.bob.kq(kq(-1, umlVar));
        if (context != null && umlVar != null && i != -1) {
            com.bytedance.sdk.openadsdk.core.model.wki wkiVarNe = umlVar.ne();
            HashMap map = new HashMap();
            if (umlVar.ty() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i2 >= 11));
            }
            if (i2 != 0 && umlVar.bns()) {
                map.put("dsp_click_type", Integer.valueOf(i2));
            }
            if (wkiVarNe != null && !TextUtils.isEmpty(wkiVarNe.kq())) {
                if (kq(context, umlVar, i, str, z2, map)) {
                    com.bytedance.sdk.openadsdk.fou.bob.kq(kq(2, umlVar));
                    com.bytedance.sdk.openadsdk.utils.csi.kq(umlVar);
                    return true;
                }
                if (wkiVarNe.bob() != 2 || umlVar.pcj() == 5 || umlVar.pcj() == 15) {
                    if (wkiVarNe.bob() == 1 && !TextUtils.isEmpty(wkiVarNe.oq())) {
                        strKq = wkiVarNe.oq();
                    } else {
                        strKq = kq(umlVar);
                    }
                } else if (bobVar != null) {
                    if (!bobVar.fou(umlVar)) {
                        if (bobVar.bob(umlVar)) {
                            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.fou.bob.kq(kq(3, umlVar));
                            com.bytedance.sdk.openadsdk.utils.csi.kq(umlVar);
                            return true;
                        }
                        strKq = kq(wkiVarNe, umlVar);
                        com.bytedance.sdk.openadsdk.fou.bob.kq(kq(3, umlVar));
                    } else {
                        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.fou.bob.kq(kq(3, umlVar));
                        com.bytedance.sdk.openadsdk.utils.csi.kq(umlVar);
                        return true;
                    }
                } else {
                    strKq = kq(wkiVarNe, umlVar);
                }
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, "open_fallback_url", map);
            } else {
                strKq = kq(umlVar);
            }
            String str2 = strKq;
            if (umlVar.ty() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.fou.bob.kq(kq(4, umlVar));
                boolean zKq = com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(context, str2, strSubstring, str, umlVar);
                if (zKq) {
                    com.bytedance.sdk.openadsdk.utils.csi.kq(umlVar);
                }
                return zKq;
            }
            boolean zKq2 = kq(context, umlVar, i, pAGNativeAd, kqVar, str, z2, str2);
            if (zKq2) {
                com.bytedance.sdk.openadsdk.utils.csi.kq(umlVar);
            }
            return zKq2;
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(kq(1, umlVar));
        return false;
    }

    private static String kq(com.bytedance.sdk.openadsdk.core.model.wki wkiVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (!TextUtils.isEmpty(wkiVar.oq())) {
            return wkiVar.oq();
        }
        return kq(umlVar);
    }

    private static String kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (umlVar.bns() && umlVar.hw() != null) {
            return umlVar.hw().dgq();
        }
        return umlVar.ze();
    }

    public static boolean kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, String str, boolean z2, Map<String, Object> map) {
        if (umlVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.wki wkiVarNe = umlVar.ne();
        if (wkiVarNe != null && !TextUtils.isEmpty(wkiVarNe.kq())) {
            if (map == null) {
                map = new HashMap<>();
            }
            return com.bytedance.sdk.openadsdk.fax.kq.kq.kq.kq(context, wkiVarNe.kq(), umlVar, i, map, z2);
        }
        fou.kq(umlVar, str, wkiVarNe == null ? -1 : -2, wkiVarNe != null ? wkiVarNe.fou() : null);
        return false;
    }

    public static boolean kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.fou.kq kqVar, String str, boolean z2, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.ha.oq(umlVar)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(kq(5, umlVar));
            return false;
        }
        int iWqw = umlVar.wqw();
        if (iWqw != 2 && iWqw != 8) {
            com.bytedance.sdk.component.utils.oq.kq(context, kq(context, str2, umlVar, i, pAGNativeAd, kqVar, str, z2), null);
            kq = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.uml.kq(context, str2, umlVar, com.bytedance.sdk.openadsdk.fou.oq.kq.kq, false);
    }

    public static void kq(Context context, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, String str2, boolean z2) {
        com.bytedance.sdk.component.utils.oq.kq(context, kq(context, str, umlVar, i, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.fou.kq) null, str2, z2), null);
    }

    public static void kq(Context context, String str, final com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, final String str2, boolean z2, gm gmVar) {
        com.bytedance.sdk.component.utils.oq.kq(context, kq(context, str, umlVar, i, null, null, str2, z2, true, gmVar), new com.bytedance.sdk.component.utils.oq.InterfaceC0049oq() { // from class: com.bytedance.sdk.openadsdk.core.nz.1
            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq() {
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str2, 3, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.component.utils.oq.InterfaceC0049oq
            public void kq(Throwable th) {
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str2, -2, (JSONObject) null);
            }
        });
    }

    private static Intent kq(Context context, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.fou.kq kqVar, String str2, boolean z2) {
        return kq(context, str, umlVar, i, pAGNativeAd, kqVar, str2, z2, false, null);
    }

    public static boolean kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i2);
            com.bytedance.sdk.openadsdk.fou.bob.rhi(umlVar, str, jSONObject);
            Intent intentKq = kq(context, umlVar, str, i);
            if (intentKq == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.oq.kq(context, intentKq, null, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent kq(Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, int i) {
        if (context == null || umlVar == null || !com.bytedance.sdk.openadsdk.core.model.ha.oq(umlVar)) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String strUbx = com.bytedance.sdk.openadsdk.core.model.ha.ubx(umlVar);
        if (!TextUtils.isEmpty(strUbx)) {
            if (strUbx.contains("?")) {
                strUbx = strUbx + "&orientation=portrait";
            } else {
                strUbx = strUbx + "?orientation=portrait";
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            intent.putExtra("url", strUbx);
            intent.putExtra("event_tag", str);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, i);
            intent.putExtra("gecko_id", umlVar.ugp());
            intent.putExtra("web_title", umlVar.gg());
            intent.putExtra("adid", umlVar.dra());
            intent.putExtra("log_extra", umlVar.jnr());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, umlVar.ezl().toString());
        } else {
            umlVar.csi(strUbx);
            umlVar.rhi(str);
            umlVar.fou(i);
            intent.putExtra("meta_index", rs.kq().kq(umlVar));
        }
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent kq(Context context, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.fou.kq kqVar, String str2, boolean z2, boolean z3, gm gmVar) {
        Intent intent;
        if (!z3 && com.bytedance.sdk.openadsdk.core.model.ha.oq(umlVar) && (pAGNativeAd != 0 || kqVar != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            boolean zKq = kq(umlVar, z2);
            intent.putExtra("ad_pending_download", zKq);
            String strUbx = com.bytedance.sdk.openadsdk.core.model.ha.ubx(umlVar);
            if (!TextUtils.isEmpty(strUbx)) {
                if (strUbx.contains("?")) {
                    str = strUbx + "&orientation=portrait";
                } else {
                    str = strUbx + "?orientation=portrait";
                }
            }
            umlVar.oq(zKq);
        } else if (!z3 && umlVar.wqw() == 3 && ((umlVar.ui() == 2 || (umlVar.ui() == 1 && kq)) && !umlVar.ynr())) {
            intent = new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTLandingPageActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            intent.putExtra("url", str);
            intent.putExtra("event_tag", str2);
            intent.putExtra(ShareConstants.FEED_SOURCE_PARAM, i);
            intent.putExtra("gecko_id", umlVar.ugp());
            if (!z3 || gmVar == null) {
                intent.putExtra("web_title", umlVar.gg());
            } else {
                intent.putExtra("web_title", gmVar.oq());
                intent.putExtra("only_loading", gmVar.kq());
            }
            intent.putExtra("adid", umlVar.dra());
            intent.putExtra("log_extra", umlVar.jnr());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, umlVar.ezl().toString());
        } else {
            if (z3 && gmVar != null) {
                umlVar.fax(gmVar.oq());
                umlVar.kq(gmVar.kq());
            }
            umlVar.csi(str);
            umlVar.rhi(str2);
            umlVar.fou(i);
            intent.putExtra("meta_index", rs.kq().kq(umlVar));
        }
        if (umlVar.pcj() == 5 || umlVar.pcj() == 15 || umlVar.pcj() == 50) {
            com.bytedance.sdk.openadsdk.multipro.oq.kq kqVarBob = null;
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.multipro.oq.kq.InterfaceC0100kq) {
                    kqVarBob = ((com.bytedance.sdk.openadsdk.multipro.oq.kq.InterfaceC0100kq) pAGNativeAd).rhi();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.kq.oq.kq.oq) {
                    kqVarBob = ((com.bytedance.sdk.openadsdk.kq.oq.kq.oq) pAGNativeAd).oq();
                }
                if (kqVarBob != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, kqVarBob.kq().toString());
                }
            }
            if (kqVar != null && kqVar.oq() && (kqVarBob = kqVar.bob()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, kqVarBob.kq().toString());
            }
            if (kqVarBob != null) {
                intent.putExtra("video_is_auto_play", kqVarBob.fou);
                if (com.bytedance.sdk.component.utils.nze.fou()) {
                    kqVarBob.kq().toString();
                }
            }
        }
        return intent;
    }

    private static boolean kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, boolean z2) {
        if (z2 && umlVar != null && umlVar.wqw() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.ha.oq(umlVar);
        }
        return false;
    }
}
