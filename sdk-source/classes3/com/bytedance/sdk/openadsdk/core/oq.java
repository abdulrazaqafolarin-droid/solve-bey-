package com.bytedance.sdk.openadsdk.core;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareConstants;
import com.google.ads.mediation.pangle.PangleRequestHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {

    public static class kq {
        public String kq;
        public int oq;

        public kq(String str, int i) {
            this.kq = str;
            this.oq = i;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.ubx.syt.kq bob(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVar = new com.bytedance.sdk.openadsdk.core.ubx.syt.kq();
        kqVar.kq(jSONObject.optString("id"));
        kqVar.oq(jSONObject.optString("md5"));
        kqVar.bob(jSONObject.optString("url"));
        return kqVar;
    }

    private static FilterWord csi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    FilterWord filterWordCsi = csi(jSONArrayOptJSONArray.optJSONObject(i));
                    if (filterWordCsi != null && filterWordCsi.isValid()) {
                        filterWord.addOption(filterWordCsi);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static com.bytedance.sdk.openadsdk.core.model.syt dgq(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.syt sytVar = new com.bytedance.sdk.openadsdk.core.model.syt();
        if (jSONObject == null) {
            sytVar.bob(0);
            sytVar.fou(0);
            sytVar.oq(new ArrayList());
            sytVar.csi(0);
            sytVar.kq(new ArrayList());
            sytVar.oq(0);
            sytVar.kq(0);
            return sytVar;
        }
        sytVar.bob(jSONObject.optInt("interceptor_x", 0));
        sytVar.fou(jSONObject.optInt("interceptor_y", 0));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
            }
        }
        sytVar.oq(arrayList);
        sytVar.csi(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        sytVar.kq(arrayList2);
        sytVar.oq(jSONObject.optInt("boc_index", 0));
        sytVar.kq(jSONObject.optInt("is_act", 0));
        return sytVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.rjo fou(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("splash_clickarea", 2);
        int iOptInt2 = jSONObject.optInt("splash_layout_id", 1);
        long jOptLong = jSONObject.optLong("load_wait_time", 0L);
        long j = jOptLong >= 0 ? jOptLong : 0L;
        int iOptInt3 = jSONObject.optInt("skip_time", -1);
        com.bytedance.sdk.openadsdk.core.model.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.model.rjo();
        rjoVar.oq(iOptInt);
        rjoVar.bob(iOptInt2);
        rjoVar.kq(j);
        rjoVar.kq(iOptInt3);
        return rjoVar;
    }

    private static boolean kq(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.suf nn(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.suf sufVar = new com.bytedance.sdk.openadsdk.core.model.suf();
        sufVar.kq(jSONObject.optInt("if_send_click", 0));
        return sufVar;
    }

    public static AdSlot oq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("mCodeId", "");
        int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int iOptInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        float fOptDouble = (float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
        int iOptInt3 = jSONObject.optInt("mAdCount", 6);
        boolean zOptBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String strOptString2 = jSONObject.optString("mRewardName", "");
        int iOptInt4 = jSONObject.optInt("mRewardAmount", 0);
        String strOptString3 = jSONObject.optString("mMediaExtra", "");
        String strOptString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int iOptInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean zOptBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean zOptBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String strOptString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(strOptString).setImageAcceptedSize(iOptInt, iOptInt2).setExpressViewAcceptedSize(fOptDouble, fOptDouble2).setAdCount(iOptInt3).setSupportDeepLink(zOptBoolean).setRewardName(strOptString2).setRewardAmount(iOptInt4).setMediaExtra(strOptString3).setUserID(strOptString4).setNativeAdType(iOptInt5).setIsAutoPlay(zOptBoolean2).isExpressAd(zOptBoolean3).withBid(strOptString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.rhi rhi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.rhi rhiVar = new com.bytedance.sdk.openadsdk.core.model.rhi();
        rhiVar.oq(jSONObject.optString(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING));
        rhiVar.bob(jSONObject.optString("package_name"));
        rhiVar.kq(jSONObject.optString("download_url"));
        rhiVar.kq(jSONObject.optDouble("score", -1.0d));
        rhiVar.kq(jSONObject.optInt("comment_num", -1));
        rhiVar.oq(jSONObject.optInt("app_size", 0));
        rhiVar.fou(jSONObject.optString("app_category"));
        return rhiVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.mq rjo(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.mq mqVar = new com.bytedance.sdk.openadsdk.core.model.mq();
        if (jSONObject == null) {
            mqVar.kq(10L);
            mqVar.oq(20L);
            mqVar.bob(10L);
            mqVar.fou(20L);
            mqVar.kq("");
            return mqVar;
        }
        mqVar.kq(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        mqVar.oq(jSONObject.optLong("straight_lp_showtime", 20L));
        mqVar.bob(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        mqVar.fou(jSONObject.optLong("straight_agg_showtime", 20L));
        mqVar.kq(jSONObject.optString("loading_text", ""));
        return mqVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.gm syt(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.gm gmVar = new com.bytedance.sdk.openadsdk.core.model.gm();
        if (jSONObject == null) {
            gmVar.fou(5);
            gmVar.csi(30);
            gmVar.rhi(70);
            gmVar.rjo(1);
            gmVar.syt(com.bytedance.sdk.openadsdk.core.model.gm.kq);
            gmVar.bob(0);
            gmVar.oq(0);
            gmVar.kq(3);
            return gmVar;
        }
        gmVar.fou(jSONObject.optInt("ceiling_time", 5));
        gmVar.csi(jSONObject.optInt("ceiling_ratio", 30));
        gmVar.rhi(jSONObject.optInt("expand_ratio", 70));
        gmVar.rjo(jSONObject.optInt("back_type", 1));
        gmVar.syt(jSONObject.optInt("boc_return_type", com.bytedance.sdk.openadsdk.core.model.gm.kq));
        gmVar.bob(jSONObject.optInt("pre_render_status", 0));
        gmVar.oq(jSONObject.optInt("pre_render_use_gecko", 0));
        gmVar.kq(jSONObject.optInt("pre_render_add_type", 3));
        return gmVar;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.wki ubx(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.wki wkiVar = new com.bytedance.sdk.openadsdk.core.model.wki();
        wkiVar.kq(jSONObject.optString("deeplink_url"));
        wkiVar.oq(jSONObject.optString("fallback_url"));
        wkiVar.kq(jSONObject.optInt("fallback_type"));
        return wkiVar;
    }

    private static Map<String, Object> vvw(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.kq, ArrayList<Integer>> kq(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar) {
        ArrayList arrayList;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.kq kqVar = new com.bytedance.sdk.openadsdk.core.model.kq();
            kqVar.kq(jSONObject.optString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID));
            kqVar.kq(jSONObject.optInt("ret"));
            kqVar.oq(jSONObject.optInt("multi_ad_style", 0));
            kqVar.oq(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("gdid_encrypted");
            kqVar.kq(com.bytedance.sdk.openadsdk.core.model.jhe.kq(jSONObject.optJSONObject("loop_config")));
            String strOptString2 = jSONObject.optString("auction_price");
            if (kqVar.bob() != 0) {
                return null;
            }
            kqVar.kq(com.bytedance.sdk.openadsdk.core.model.ou.kq(jSONObject.optString("multi_ad_config")));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                jSONArrayOptJSONArray.length();
                int i = 0;
                ArrayList arrayList3 = kqVar.nn() ? new ArrayList() : null;
                while (i < jSONArrayOptJSONArray.length()) {
                    com.bytedance.sdk.openadsdk.core.model.uml umlVarKq = kq(jSONArrayOptJSONArray.optJSONObject(i), adSlot, ibdVar, kqVar, i);
                    if (!kqVar.nn()) {
                        arrayList = arrayList3;
                        arrayList = umlVar;
                    }
                    arrayList = arrayList3;
                    int iKq = kq(umlVarKq);
                    if (iKq != 200) {
                        if (umlVarKq != null) {
                            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVarKq, com.bytedance.sdk.openadsdk.utils.wol.bob(umlVarKq.uc()), iKq);
                        } else {
                            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, "", iKq);
                        }
                        arrayList2.add(Integer.valueOf(iKq));
                        if (arrayList != 0 && umlVarKq != null) {
                            arrayList.add(new kq(umlVarKq.pfu(), iKq));
                        }
                        if (umlVarKq != null && (umlVarKq.ui() == 39 || umlVarKq.ui() == 41)) {
                            kqVar.oq(0);
                        }
                        jSONArrayOptJSONArray.remove(i);
                        i--;
                    } else {
                        umlVarKq.suf(strOptString2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            umlVarKq.dgq(strOptString);
                        }
                        kqVar.kq(umlVarKq);
                    }
                    i++;
                    umlVar = null;
                    arrayList3 = arrayList;
                }
                List<com.bytedance.sdk.openadsdk.core.model.uml> listFou = kqVar.fou();
                kq(listFou, kqVar);
                if (listFou != null) {
                    if (kqVar.nn() && listFou.size() == 1) {
                        kqVar.oq(0);
                        com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = listFou.get(0);
                        if (umlVar2 != null) {
                            umlVar2.dgq(false);
                        }
                    }
                    int size = listFou.size();
                    jSONObject.put("creatives", jSONArrayOptJSONArray);
                    for (int i2 = 0; i2 < size; i2++) {
                        com.bytedance.sdk.openadsdk.core.model.uml umlVar3 = listFou.get(i2);
                        if (umlVar3 != null) {
                            if (i2 > 0) {
                                umlVar3.kmo();
                            }
                            umlVar3.wf(jSONObject.toString());
                        }
                    }
                }
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    kq((ArrayList<kq>) arrayList3);
                }
            }
            return new Pair<>(kqVar, arrayList2);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.AdInfoFactory", th.getMessage());
            return null;
        }
    }

    private static int bob(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        int iKq;
        String strBob = com.bytedance.sdk.openadsdk.utils.wol.bob(umlVar.uc());
        if (umlVar.ty() == 0) {
            iKq = kq(umlVar.ne());
            if (iKq != 200) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq);
                return iKq;
            }
        } else {
            iKq = 200;
        }
        int iWqw = umlVar.wqw();
        if (iWqw != 2 && iWqw != 3) {
            if (iWqw == 4) {
                int iKq2 = kq(umlVar.xo());
                if (iKq2 == 200) {
                    return iKq2;
                }
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq2);
                return iKq2;
            }
            if (iWqw != 8) {
                return iKq;
            }
        }
        if (!fou(umlVar) || !TextUtils.isEmpty(umlVar.ze())) {
            return iKq;
        }
        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.LANDING_PAGE_TYPE_CODE);
        return TTAdConstant.LANDING_PAGE_TYPE_CODE;
    }

    private static boolean fou(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        return (umlVar.bns() || umlVar.rn()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    private static int oq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        int iKq;
        String strBob = com.bytedance.sdk.openadsdk.utils.wol.bob(umlVar.uc());
        if (umlVar.ty() == 0) {
            iKq = kq(umlVar.ne());
            com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq);
        } else {
            iKq = 200;
        }
        int iWqw = umlVar.wqw();
        if (iWqw == 2 || iWqw == 3) {
            if (fou(umlVar) && TextUtils.isEmpty(umlVar.ze())) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.LANDING_PAGE_TYPE_CODE);
                iKq = 406;
            }
        } else if (iWqw == 4) {
            com.bytedance.sdk.openadsdk.core.model.rhi rhiVarXo = umlVar.xo();
            if (rhiVarXo == null) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.DOWNLOAD_APP_INFO_CODE);
                iKq = 407;
            } else if (TextUtils.isEmpty(rhiVarXo.bob()) && TextUtils.isEmpty(rhiVarXo.kq())) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME);
                iKq = 417;
            } else if (TextUtils.isEmpty(rhiVarXo.bob())) {
                iKq = TTAdConstant.PACKAGE_NAME_CODE;
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.PACKAGE_NAME_CODE);
            } else if (TextUtils.isEmpty(rhiVarXo.kq())) {
                iKq = TTAdConstant.DOWNLOAD_URL_CODE;
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.DOWNLOAD_URL_CODE);
            }
        } else if (iWqw == 8) {
            if (fou(umlVar)) {
                com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.LANDING_PAGE_TYPE_CODE);
                iKq = 406;
            }
        }
        if (iKq == 417 || iKq == 407 || iKq == 406) {
            return iKq;
        }
        if (iKq != 200) {
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, strBob, iKq);
        }
        return 200;
    }

    private static void kq(List<com.bytedance.sdk.openadsdk.core.model.uml> list, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = list.get(0);
        if (!kqVar.nn() || umlVar == null || !umlVar.mv() || com.bytedance.sdk.openadsdk.utils.wol.fgm() == 0) {
            return;
        }
        kqVar.oq(0);
        umlVar.dgq(false);
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.uml kq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return kq(jSONObject, null, null, null, 0);
    }

    /* JADX WARN: Code duplicated, block: B:172:0x06ad A[PHI: r0
  0x06ad: PHI (r0v88 int) = (r0v87 int), (r0v138 int) binds: [B:165:0x0699, B:170:0x06aa] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.uml kq(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, com.bytedance.sdk.openadsdk.core.model.kq kqVar, int i) {
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarKq;
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarKq2;
        int i2;
        com.bytedance.sdk.openadsdk.core.vvw.kq kqVar2;
        com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq kqVar3;
        com.bytedance.sdk.openadsdk.core.vvw.kq kqVarKq;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = new com.bytedance.sdk.openadsdk.core.model.uml();
        if (kqVar != null) {
            umlVar.kq(kqVar);
            if (kqVar.nn()) {
                int iOptInt = jSONObject.optInt("interaction_method");
                if (iOptInt != 30 && iOptInt != 39 && iOptInt != 40 && iOptInt != 41 && iOptInt != 43 && iOptInt != 44) {
                    kqVar.oq(0);
                    umlVar.dgq(false);
                } else {
                    umlVar.dgq(true);
                }
            }
        }
        umlVar.kq(i);
        kq(jSONObject, umlVar);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("multi_ad_scene");
        if (jSONObjectOptJSONObject4 != null) {
            umlVar.kq(com.bytedance.sdk.openadsdk.core.model.ebt.kq(jSONObjectOptJSONObject4));
        }
        if (jSONObject.has("raw_response_info")) {
            umlVar.wf(jSONObject.optString("raw_response_info"));
        }
        umlVar.suf(jSONObject.optInt("proportion_watching", -1));
        umlVar.nze(jSONObject.optBoolean("mate_disable_cache", false));
        umlVar.fgm(jSONObject.optInt("interaction_type"));
        umlVar.ha(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.uml.bob, 0));
        umlVar.zfx(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.uml.oq, 0));
        umlVar.ktb(jSONObject.optInt(com.bytedance.sdk.openadsdk.core.model.uml.fou, 0));
        umlVar.wcx(jSONObject.optString("target_url"));
        umlVar.uml(jSONObject.optString("ad_id"));
        umlVar.nb(jSONObject.optString("app_log_url"));
        umlVar.ou(jSONObject.optString("settings_url"));
        umlVar.mxq(jSONObject.optString(ShareConstants.FEED_SOURCE_PARAM));
        umlVar.sns(jSONObject.optString(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING));
        umlVar.yyl(jSONObject.optInt("dislike_control", 0));
        umlVar.nb(jSONObject.optInt("play_bar_show_time", -200));
        umlVar.ibd(jSONObject.optString("gecko_id"));
        umlVar.oq(jSONObject.optInt("lp_cache_count", 0));
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("set_click_type");
            umlVar.oq(jSONObjectOptJSONObject5.optDouble(SDKConstants.PARAM_GAME_REQUESTS_CTA, 2.0d));
            umlVar.kq(jSONObjectOptJSONObject5.optDouble("other", 1.0d));
        }
        JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(ShareConstants.MEDIA_EXTENSION);
        umlVar.rhi(jSONObjectOptJSONObject6);
        if (jSONObjectOptJSONObject6 != null) {
            umlVar.kq(new com.bytedance.sdk.openadsdk.core.model.sns(jSONObjectOptJSONObject6));
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("icon");
        umlVar.nn(jSONObject.optBoolean("screenshot", false));
        umlVar.jhe(jSONObject.optInt("play_bar_style", 0));
        umlVar.rs(jSONObject.optString("market_url", ""));
        umlVar.fax(jSONObject.optInt("video_adaptation", 0));
        umlVar.sns(jSONObject.optInt("feed_video_opentype", 0));
        umlVar.bob(jSONObject.optJSONObject("session_params"));
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("dynamic_configs");
        umlVar.fou(jSONObjectOptJSONObject8);
        if (jSONObjectOptJSONObject8 != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject8.optJSONObject("speed_config")) != null) {
            com.bytedance.sdk.openadsdk.core.model.fgm fgmVar = new com.bytedance.sdk.openadsdk.core.model.fgm();
            fgmVar.kq((float) jSONObjectOptJSONObject3.optDouble("speed", 1.0d));
            fgmVar.kq(jSONObjectOptJSONObject3.optInt("type", 0));
            umlVar.kq(fgmVar);
        }
        umlVar.suf(jSONObject.optString("auction_price", ""));
        umlVar.syw(jSONObject.optInt("mrc_report", 0));
        if (jSONObject.optBoolean("isMrcReportFinish", false)) {
            umlVar.qad();
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("render");
        if (jSONObjectOptJSONObject9 != null) {
            umlVar.wcx(jSONObjectOptJSONObject9.optInt("render_sequence", 0));
            umlVar.gm(jSONObjectOptJSONObject9.optInt("backup_render_control", 1));
            umlVar.ls(jSONObjectOptJSONObject9.optInt("reserve_time", 100));
            umlVar.rz(jSONObjectOptJSONObject9.optInt("render_thread", 0));
        }
        umlVar.nze(jSONObject.optInt("render_control", ibdVar != null ? ibdVar.dgq : 1));
        if (jSONObjectOptJSONObject7 != null) {
            com.bytedance.sdk.openadsdk.core.model.wcx wcxVar = new com.bytedance.sdk.openadsdk.core.model.wcx();
            wcxVar.kq(jSONObjectOptJSONObject7.optString("url"));
            wcxVar.oq(jSONObjectOptJSONObject7.optInt(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
            wcxVar.kq(jSONObjectOptJSONObject7.optInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
            umlVar.kq(wcxVar);
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("reward_data");
        if (jSONObjectOptJSONObject10 != null) {
            umlVar.wki(jSONObjectOptJSONObject10.optInt("reward_amount", 0));
            umlVar.vvw(jSONObjectOptJSONObject10.optString("reward_name", ""));
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("cover_image");
        if (jSONObjectOptJSONObject11 != null) {
            com.bytedance.sdk.openadsdk.core.model.wcx wcxVar2 = new com.bytedance.sdk.openadsdk.core.model.wcx();
            wcxVar2.kq(jSONObjectOptJSONObject11.optString("url"));
            wcxVar2.oq(jSONObjectOptJSONObject11.optInt(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
            wcxVar2.kq(jSONObjectOptJSONObject11.optInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
            umlVar.oq(wcxVar2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                com.bytedance.sdk.openadsdk.core.model.wcx wcxVar3 = new com.bytedance.sdk.openadsdk.core.model.wcx();
                JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray.optJSONObject(i3);
                wcxVar3.kq(jSONObjectOptJSONObject12.optString("url"));
                wcxVar3.oq(jSONObjectOptJSONObject12.optInt(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY));
                wcxVar3.kq(jSONObjectOptJSONObject12.optInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY));
                wcxVar3.kq(jSONObjectOptJSONObject12.optBoolean("image_preview"));
                wcxVar3.oq(jSONObjectOptJSONObject12.optString("image_key"));
                umlVar.bob(wcxVar3);
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray2 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                umlVar.jvy().add(jSONArrayOptJSONArray2.optString(i4));
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                umlVar.lqo().add(jSONArrayOptJSONArray3.optString(i5));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("play_start");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i6 = 0; i6 < jSONArrayOptJSONArray4.length(); i6++) {
                umlVar.tn().add(jSONArrayOptJSONArray4.optString(i6));
            }
        }
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("click_area");
        if (jSONObjectOptJSONObject13 != null) {
            com.bytedance.sdk.openadsdk.core.model.ubx ubxVar = new com.bytedance.sdk.openadsdk.core.model.ubx();
            ubxVar.kq = jSONObjectOptJSONObject13.optBoolean("click_upper_content_area", true);
            ubxVar.oq = jSONObjectOptJSONObject13.optBoolean("click_upper_non_content_area", true);
            ubxVar.bob = jSONObjectOptJSONObject13.optBoolean("click_lower_content_area", true);
            ubxVar.fou = jSONObjectOptJSONObject13.optBoolean("click_lower_non_content_area", true);
            ubxVar.csi = jSONObjectOptJSONObject13.optBoolean("click_button_area", true);
            ubxVar.rhi = jSONObjectOptJSONObject13.optBoolean("click_video_area", true);
            umlVar.kq(ubxVar);
        }
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject14 != null) {
            umlVar.kq(oq(jSONObjectOptJSONObject14));
        } else {
            umlVar.kq(adSlot);
        }
        if (adSlot != null) {
            Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
            if (requestExtraMap != null && requestExtraMap.containsKey(PangleRequestHelper.ADMOB_WATERMARK_KEY)) {
                umlVar.nn(String.valueOf(requestExtraMap.get(PangleRequestHelper.ADMOB_WATERMARK_KEY)));
            }
        } else {
            umlVar.nn(jSONObject.optString("identificationOverlayContent"));
        }
        umlVar.uml(jSONObject.optInt("intercept_flag", 0));
        umlVar.gm(jSONObject.optString("phone_num"));
        umlVar.fax(jSONObject.optString("title"));
        umlVar.mq(jSONObject.optString("description"));
        umlVar.jhe(jSONObject.optString("button_text"));
        umlVar.mq(jSONObject.optInt("ad_logo", 1));
        umlVar.ebt(jSONObject.optString("ext"));
        umlVar.ibd(jSONObject.optInt("cover_click_area", 0));
        umlVar.wf(jSONObject.optInt("image_mode"));
        umlVar.nz(jSONObject.optInt("orientation", 1));
        umlVar.kq((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        umlVar.ibd(jSONObject.optInt("cover_click_area", 0));
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("app");
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("deep_link");
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("oem");
        umlVar.rhi(jSONObject.optInt("is_web_jump_ip", 0));
        umlVar.kq(com.bytedance.sdk.openadsdk.core.model.rs.kq(jSONObjectOptJSONObject17));
        umlVar.kq(rhi(jSONObjectOptJSONObject15));
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("interaction_method_params");
        umlVar.kq(dgq(jSONObject.optJSONObject("arbitrage_interceptor_params")));
        umlVar.kq(rjo(jSONObjectOptJSONObject18));
        umlVar.kq(syt(jSONObjectOptJSONObject18));
        umlVar.kq(ubx(jSONObjectOptJSONObject16));
        umlVar.kq(new com.bytedance.sdk.openadsdk.core.model.ha(jSONObject));
        JSONArray jSONArrayOptJSONArray5 = jSONObject.optJSONArray("filter_words");
        if (jSONArrayOptJSONArray5 != null) {
            for (int i7 = 0; i7 < jSONArrayOptJSONArray5.length(); i7++) {
                FilterWord filterWordCsi = csi(jSONArrayOptJSONArray5.optJSONObject(i7));
                if (filterWordCsi != null && filterWordCsi.isValid()) {
                    umlVar.kq(filterWordCsi);
                }
            }
        }
        umlVar.xn(jSONObject.optInt("count_down"));
        umlVar.bob(jSONObject.optLong("expiration_time"));
        umlVar.ye(jSONObject.optInt("video_encode_type", 0));
        umlVar.oxe(0);
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_VIDEO);
        if (jSONObjectOptJSONObject19 != null) {
            oqVarKq = kq(jSONObjectOptJSONObject19, umlVar, true);
            umlVar.oq(oqVarKq);
            umlVar.syt(jSONObjectOptJSONObject19.optInt("multi_played_percent", 50));
        } else {
            oqVarKq = null;
        }
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject20 != null) {
            oqVarKq2 = kq(jSONObjectOptJSONObject20, umlVar, false);
            umlVar.bob(oqVarKq2);
        } else {
            oqVarKq2 = null;
        }
        if (umlVar.tpg() == 0) {
            umlVar.kq(oqVarKq);
            umlVar.ye(0);
        } else {
            if (oqVarKq2 != null && oqVarKq != null) {
                if (TextUtils.isEmpty(oqVarKq2.vvw())) {
                    oqVarKq2.fou(oqVarKq.vvw());
                }
                if (TextUtils.isEmpty(oqVarKq2.wki())) {
                    oqVarKq2.csi(oqVarKq.wki());
                }
                if (oqVarKq2.fou() == -1) {
                    oqVarKq2.fou(oqVarKq.fou());
                }
            }
            if (oqVarKq2 != null) {
                umlVar.kq(oqVarKq2);
            } else {
                umlVar.kq(oqVarKq);
            }
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject21 != null) {
            umlVar.kq(nn(jSONObjectOptJSONObject21));
        }
        umlVar.kq(vvw(jSONObject.optJSONObject("media_ext")));
        JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("tpl_info");
        if (jSONObjectOptJSONObject22 != null) {
            com.bytedance.sdk.openadsdk.core.model.uml.kq kqVar4 = new com.bytedance.sdk.openadsdk.core.model.uml.kq();
            kqVar4.bob(jSONObjectOptJSONObject22.optString("id"));
            kqVar4.fou(jSONObjectOptJSONObject22.optString("md5"));
            kqVar4.csi(jSONObjectOptJSONObject22.optString("url"));
            kqVar4.rhi(jSONObjectOptJSONObject22.optString("data"));
            kqVar4.rjo(jSONObjectOptJSONObject22.optString("diff_data"));
            String strOptString = jSONObjectOptJSONObject22.optString("dynamic_creative");
            kqVar4.syt(strOptString);
            kqVar4.oq(jSONObjectOptJSONObject22.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
            kqVar4.dgq(jSONObjectOptJSONObject22.optString("media_view"));
            try {
                ArrayList arrayList = new ArrayList();
                JSONObject jSONObject2 = new JSONObject(strOptString);
                JSONArray jSONArrayOptJSONArray6 = jSONObject2.optJSONArray("tag_ids");
                if (jSONArrayOptJSONArray6 != null) {
                    for (int i8 = 0; i8 < jSONArrayOptJSONArray6.length(); i8++) {
                        arrayList.add(Integer.valueOf(jSONArrayOptJSONArray6.optInt(i8)));
                    }
                }
                String strOptString2 = jSONObject2.optString("music_url");
                kqVar4.kq(arrayList);
                kqVar4.kq(strOptString2);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.fax.bob("TTAD.AdInfoFactory", e.getMessage());
            }
            kqVar4.nn(jSONObjectOptJSONObject22.optString("engine_version"));
            kqVar4.ubx(jSONObjectOptJSONObject22.optString("ugen_url"));
            kqVar4.vvw(jSONObjectOptJSONObject22.optString("ugen_md5"));
            kqVar4.wki(jSONObjectOptJSONObject22.optString("ugen_data"));
            umlVar.kq(kqVar4);
        }
        JSONObject jSONObjectOptJSONObject23 = jSONObject.optJSONObject("tpl_info_v3");
        if (jSONObjectOptJSONObject23 != null) {
            umlVar.kq(com.bytedance.sdk.openadsdk.core.model.ktb.kq(jSONObjectOptJSONObject23));
        }
        JSONObject jSONObjectOptJSONObject24 = jSONObject.optJSONObject("dynamic_creative");
        if (jSONObjectOptJSONObject24 != null) {
            umlVar.oq(jSONObjectOptJSONObject24);
        }
        umlVar.nze(jSONObject.optString("creative_extra"));
        umlVar.mxq(jSONObject.optInt("if_block_lp", 0));
        umlVar.ou(jSONObject.optInt("cache_sort", 1));
        umlVar.ebt(jSONObject.optInt("if_sp_cache", 0));
        JSONObject jSONObjectOptJSONObject25 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject25 != null) {
            umlVar.kq(fou(jSONObjectOptJSONObject25));
        }
        umlVar.wol(jSONObject.optInt("is_package_open", 1));
        umlVar.wki(jSONObject.optString("ad_info", null));
        umlVar.rs(jSONObject.optInt("ua_policy", 2));
        umlVar.bss(jSONObject.optInt("playable_duration_time", 30));
        umlVar.wee(jSONObject.optInt("playable_close_time", -1));
        umlVar.tvh(jSONObject.optInt("playable_endcard_close_time", -1));
        umlVar.wbn(jSONObject.optInt("endcard_close_time", -1));
        umlVar.nn(jSONObject.optInt("interaction_method"));
        umlVar.ubx(jSONObject.optInt("top_area_leave_blank", 0));
        umlVar.xp(jSONObject.optInt("lp_click_type", -1));
        umlVar.csi(jSONObject.optInt("lp_click_interval", -1));
        umlVar.ha(jSONObject.optString("dsp_html"));
        umlVar.dgq(jSONObject.optInt("image_stay", 0));
        int iOptInt2 = jSONObject.optInt("dsp_material_type", 0);
        if (iOptInt2 < 0 || iOptInt2 > 3) {
            iOptInt2 = 0;
        }
        if (iOptInt2 == 0) {
            if (jSONObject.optBoolean("is_vast", false)) {
                iOptInt2 = 1;
            }
            i2 = jSONObject.optBoolean("is_html", false) ? 2 : iOptInt2;
        }
        umlVar.pms(i2);
        if (i2 == 1 || i2 == 3) {
            int iUc = umlVar.uc();
            if (iUc < 0) {
                if (umlVar.clh() != null) {
                    iUc = umlVar.clh().getDurationSlotType();
                } else {
                    iUc = umlVar.ain();
                }
            }
            String strBob = com.bytedance.sdk.openadsdk.utils.wol.bob(iUc);
            if (jSONObject.has("vast_json")) {
                kqVarKq = com.bytedance.sdk.openadsdk.core.vvw.kq.kq(jSONObject.optJSONObject("vast_json"));
            } else {
                String strOptString3 = jSONObject.optString("dsp_vast");
                if (TextUtils.isEmpty(strOptString3)) {
                    kq(umlVar, strBob);
                    return null;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Pair<com.bytedance.sdk.openadsdk.core.vvw.kq, com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq> pairKq = kq(strOptString3, umlVar.nvp(), iUc);
                if (pairKq != null) {
                    kqVar2 = (com.bytedance.sdk.openadsdk.core.vvw.kq) pairKq.first;
                    kqVar3 = (com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq) pairKq.second;
                } else {
                    kqVar2 = null;
                    kqVar3 = null;
                }
                com.bytedance.sdk.openadsdk.core.vvw.bob.fou.oq(umlVar, strBob, kqVar2, jElapsedRealtime, kqVar3);
                kqVarKq = kqVar2;
            }
            if (kqVarKq == null) {
                return null;
            }
            kq(kqVarKq, umlVar);
        }
        umlVar.fgm(jSONObject.optString("deep_link_appname", ""));
        umlVar.jq(jSONObject.optInt("landing_page_download_clicktype", 1));
        JSONObject jSONObjectOptJSONObject26 = jSONObject.optJSONObject("dsp_style");
        if (jSONObjectOptJSONObject26 != null) {
            umlVar.kq(new com.bytedance.sdk.openadsdk.core.model.nze(jSONObjectOptJSONObject26));
        }
        JSONObject jSONObjectOptJSONObject27 = jSONObject.optJSONObject("dsp_adchoices");
        if (jSONObjectOptJSONObject27 != null) {
            umlVar.rjo(jSONObjectOptJSONObject27.optString("adchoices_icon", ""));
            umlVar.syt(jSONObjectOptJSONObject27.optString("adchoices_url", ""));
        }
        String strOptString4 = jSONObject.optString("gdid_encrypted");
        if (!TextUtils.isEmpty(strOptString4)) {
            umlVar.dgq(strOptString4);
        }
        umlVar.pms();
        JSONObject jSONObjectOptJSONObject28 = jSONObject.optJSONObject("ugen");
        if (jSONObjectOptJSONObject28 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject28.optJSONObject("endcard")) != null) {
            umlVar.kq(bob(jSONObjectOptJSONObject2));
            JSONObject jSONObjectOptJSONObject29 = jSONObjectOptJSONObject2.optJSONObject("overlay");
            if (jSONObjectOptJSONObject29 != null) {
                umlVar.oq(bob(jSONObjectOptJSONObject29));
            }
        }
        umlVar.rjo(jSONObject.optInt("preload_h5_type", 0));
        umlVar.syt(jSONObject.optBoolean("hasReportShow", false));
        umlVar.ubx(jSONObject.optString("endcard_creative", ""));
        umlVar.rjo(jSONObject.optJSONObject("ad_label"));
        JSONObject jSONObjectOptJSONObject30 = jSONObject.optJSONObject("ev");
        if (jSONObjectOptJSONObject30 != null) {
            umlVar.mxq(jSONObjectOptJSONObject30.optBoolean("enable", com.bytedance.sdk.openadsdk.ou.kq.bob.kq));
            umlVar.ea(jSONObjectOptJSONObject30.optInt("wait_time", com.bytedance.sdk.openadsdk.ou.kq.bob.oq));
            umlVar.xn(jSONObjectOptJSONObject30.optString("label", com.bytedance.sdk.openadsdk.ou.kq.bob.bob));
            umlVar.kq(new com.bytedance.sdk.openadsdk.ou.kq.oq(umlVar));
        }
        if (jSONObject.has("banner") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("banner")) != null) {
            umlVar.kq(new PAGBannerSize(jSONObjectOptJSONObject.optInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, 0), jSONObjectOptJSONObject.optInt(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, 0)));
        }
        JSONArray jSONArrayOptJSONArray7 = jSONObject.optJSONArray("ad_tracks");
        if (jSONArrayOptJSONArray7 != null && jSONArrayOptJSONArray7.length() > 0) {
            com.bytedance.sdk.openadsdk.core.model.csi csiVar = new com.bytedance.sdk.openadsdk.core.model.csi(jSONArrayOptJSONArray7);
            if (csiVar.fou()) {
                umlVar.kq(csiVar);
            }
        }
        JSONObject jSONObjectOptJSONObject31 = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject31 != null) {
            umlVar.kq(new com.bytedance.sdk.openadsdk.core.model.nb(jSONObjectOptJSONObject31));
        }
        return umlVar;
    }

    private static void kq(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("iv_skip_time", -1);
            int iOptInt2 = jSONObject.optInt("rv_skip_time", -1);
            if (iOptInt != -1) {
                umlVar.qip(iOptInt);
            }
            if (iOptInt2 != -1) {
                umlVar.ysx(iOptInt2);
            }
        }
    }

    private static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.vvw.kq, com.bytedance.sdk.openadsdk.core.vvw.kq.oq.kq> kq(String str, int i, int i2) {
        int iBob;
        int iCsi;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i2 == 1 || i2 == 5) {
            iBob = 0;
            iCsi = 0;
        } else {
            iBob = bss.bob(sns.kq());
            iCsi = bss.csi(sns.kq());
            if (i == 2) {
                iCsi = iBob;
                iBob = iCsi;
            }
        }
        com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi csiVar = new com.bytedance.sdk.openadsdk.core.vvw.kq.kq.csi(sns.kq(), iBob, iCsi);
        return new Pair<>(csiVar.kq(str, (File) null, new ArrayList()), csiVar.rhi);
    }

    private static void kq(com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        kqVar.kq(umlVar);
        if (!kq(umlVar.wqw())) {
            umlVar.fgm(2);
        }
        umlVar.nze(1);
        umlVar.kq(kqVar);
        if (!TextUtils.isEmpty(kqVar.fou())) {
            umlVar.fax(kqVar.fou());
        }
        if (!TextUtils.isEmpty(kqVar.csi())) {
            umlVar.mq(kqVar.csi());
        }
        umlVar.wcx(kqVar.rhi());
        umlVar.kq((com.bytedance.sdk.openadsdk.core.model.rhi) null);
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = umlVar.job();
        if (oqVarJob == null) {
            oqVarJob = new com.bykv.vk.openvk.kq.kq.kq.bob.oq();
        }
        oqVarJob.bob(kqVar.rjo());
        oqVarJob.kq(kqVar.syt());
        oqVarJob.rhi((String) null);
        oqVarJob.oq((String) null);
        oqVarJob.fou((String) null);
        umlVar.kq(oqVarJob);
        if (kqVar.oq() != null && !TextUtils.isEmpty(kqVar.oq().csi())) {
            com.bytedance.sdk.openadsdk.core.model.wcx wcxVar = new com.bytedance.sdk.openadsdk.core.model.wcx();
            wcxVar.kq(kqVar.oq().csi());
            wcxVar.kq(kqVar.oq().oq());
            wcxVar.oq(kqVar.oq().bob());
            umlVar.kq(wcxVar);
            return;
        }
        if (umlVar.qvq() == null) {
            com.bytedance.sdk.openadsdk.core.model.wcx wcxVar2 = new com.bytedance.sdk.openadsdk.core.model.wcx();
            wcxVar2.kq("https://lf-static.tiktokpangle-cdn-us.com/obj/ad-pattern-tx/static/images/2023620white.jpeg");
            wcxVar2.kq(98);
            wcxVar2.oq(98);
            umlVar.kq(wcxVar2);
        }
    }

    @Nullable
    private static com.bykv.vk.openvk.kq.kq.kq.bob.oq kq(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.uml umlVar, boolean z2) {
        int iOptInt;
        if (jSONObject == null) {
            return null;
        }
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVar = new com.bykv.vk.openvk.kq.kq.kq.bob.oq();
        oqVar.oq(jSONObject.optInt("cover_height"));
        oqVar.bob(jSONObject.optInt("cover_width"));
        oqVar.kq(jSONObject.optString("resolution"));
        oqVar.kq(jSONObject.optLong("size"));
        double dOptDouble = jSONObject.optDouble("video_duration", 0.0d);
        oqVar.kq(dOptDouble);
        int i = 1;
        int iOptInt2 = jSONObject.optInt("replay_time", 1);
        if (dOptDouble <= 15.0d && umlVar.fm() != 1 && com.bytedance.sdk.openadsdk.core.model.uml.csi(umlVar)) {
            i = iOptInt2;
        }
        oqVar.nn(i);
        oqVar.oq(jSONObject.optString("cover_url"));
        oqVar.bob(jSONObject.optString("video_url"));
        oqVar.fou(jSONObject.optString("endcard"));
        oqVar.csi(jSONObject.optString("playable_download_url"));
        oqVar.rhi(jSONObject.optString("file_hash"));
        oqVar.syt(jSONObject.optInt("if_playable_loading_show", 0));
        oqVar.dgq(jSONObject.optInt("remove_loading_page_type", 0));
        oqVar.kq(jSONObject.optInt("fallback_endcard_judge", 0));
        oqVar.csi(jSONObject.optInt("video_preload_size", 307200));
        oqVar.rhi(jSONObject.optInt("reward_video_cached_type", 0));
        oqVar.rjo(jSONObject.optInt("execute_cached_type", 0));
        if (z2) {
            iOptInt = jSONObject.optInt("endcard_render", 0);
        } else {
            iOptInt = jSONObject.optInt("endcard_render", -1);
        }
        oqVar.fou(iOptInt);
        return oqVar;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a5  */
    private static int kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        int iKq;
        int iKq2;
        if (umlVar == null) {
            com.bytedance.sdk.openadsdk.fou.bob.bob((com.bytedance.sdk.openadsdk.core.model.uml) null, "", TTAdConstant.MATE_IS_NULL_CODE);
            return TTAdConstant.MATE_IS_NULL_CODE;
        }
        String strBob = com.bytedance.sdk.openadsdk.utils.wol.bob(umlVar.uc());
        if (!TextUtils.isEmpty(umlVar.dra()) && umlVar.dra().length() > 1) {
            if (umlVar.rn()) {
                if (umlVar.uc() < 0) {
                    if (umlVar.clh() != null) {
                        umlVar.clh().getDurationSlotType();
                    } else {
                        umlVar.ain();
                    }
                }
                if (umlVar.wk()) {
                    strBob = "fullscreen_interstitial_ad";
                }
                if (TextUtils.isEmpty(umlVar.dt())) {
                    com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, strBob, "load_html_fail", (JSONObject) null);
                    return TTAdConstant.MATE_IS_NULL_CODE;
                }
                com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, strBob, "load_html_success", (JSONObject) null);
            }
            if (umlVar.ty() == 0) {
                int iPcj = umlVar.pcj();
                if (iPcj == 2 || iPcj == 3 || iPcj == 4) {
                    iKq = kq(umlVar.kiq());
                    if (iKq != 200) {
                        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq);
                        return iKq;
                    }
                } else if (iPcj == 5 || iPcj == 15) {
                    iKq2 = kq(umlVar.job(), umlVar.bns());
                    if (iKq2 != 200) {
                        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq2);
                        return iKq2;
                    }
                } else if (iPcj == 16) {
                    iKq = kq(umlVar.kiq());
                    if (iKq != 200) {
                        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq);
                        return iKq;
                    }
                } else if (iPcj == 50) {
                    iKq2 = kq(umlVar.job(), umlVar.bns());
                    if (iKq2 != 200) {
                        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, iKq2);
                        return iKq2;
                    }
                }
            }
            if (com.bytedance.sdk.openadsdk.core.settings.ubx.bob().nb()) {
                return bob(umlVar);
            }
            return oq(umlVar);
        }
        com.bytedance.sdk.openadsdk.fou.bob.bob(umlVar, strBob, TTAdConstant.AD_ID_IS_NULL_CODE);
        return TTAdConstant.AD_ID_IS_NULL_CODE;
    }

    private static int kq(com.bytedance.sdk.openadsdk.core.model.wki wkiVar) {
        if (wkiVar == null) {
            return 200;
        }
        if (TextUtils.isEmpty(wkiVar.kq())) {
            return TTAdConstant.DEEPLINK_UNAVAILABLE_CODE;
        }
        if (TextUtils.isEmpty(wkiVar.oq())) {
            return TTAdConstant.DEEPLINK_FALLBACK_CODE;
        }
        if (wkiVar.bob() == 1 || wkiVar.bob() == 2) {
            return 200;
        }
        return TTAdConstant.DEEPLINK_FALLBACK_TYPE_CODE;
    }

    private static int kq(com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVar, boolean z2) {
        if (oqVar == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(oqVar.ubx())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z2 || !TextUtils.isEmpty(oqVar.nn())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int kq(com.bytedance.sdk.openadsdk.core.model.rhi rhiVar) {
        if (rhiVar == null) {
            return TTAdConstant.DOWNLOAD_APP_INFO_CODE;
        }
        if (TextUtils.isEmpty(rhiVar.kq())) {
            return TTAdConstant.DOWNLOAD_URL_CODE;
        }
        if (TextUtils.isEmpty(rhiVar.bob())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int kq(List<com.bytedance.sdk.openadsdk.core.model.wcx> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (com.bytedance.sdk.openadsdk.core.model.wcx wcxVar : list) {
            if (wcxVar == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(wcxVar.kq())) {
                return 412;
            }
        }
        return 200;
    }

    private static void kq(final ArrayList<kq> arrayList) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.core.oq.1
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                for (kq kqVar : arrayList) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", kqVar.kq);
                    jSONObject2.put("error_msg", kqVar.oq);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("multiple_ads_parsing_error").oq(jSONObject.toString());
            }
        });
    }
}
