package com.bytedance.sdk.openadsdk.rjo;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.GeckoHubImp;
import com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.mxq.bob;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static final String[] kq = {"gecko16-normal-useast5.tiktokv.us"};

    public interface kq {
        void kq();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.rjo.oq$oq, reason: collision with other inner class name */
    public static class C0107oq {
        private static final oq kq = new oq();
    }

    public static void bob() {
        try {
            GeckoHubImp.setThreadPoolExecutorCallback(new IThreadPoolCallback() { // from class: com.bytedance.sdk.openadsdk.rjo.oq.2
                @Override // com.bykv.vk.openvk.preload.geckox.IThreadPoolCallback
                public ExecutorService getThreadPool() {
                    return nz.csi();
                }
            });
        } catch (Throwable th) {
            fax.kq("GeckoHub", "setThreadPoolExecutor error", th);
        }
    }

    private static String fou() {
        String[] strArrWj = sns.fou().wj();
        if (strArrWj == null) {
            strArrWj = kq;
        }
        String str = strArrWj[new SecureRandom().nextInt(strArrWj.length)];
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        SecureRandom secureRandom = new SecureRandom();
        String[] strArr = kq;
        return strArr[secureRandom.nextInt(strArr.length)];
    }

    public ILoader oq() {
        try {
            return GeckoHubImp.inst(sns.kq()).getGeckoResLoader();
        } catch (Throwable th) {
            fax.kq("GeckoHub", "getGeckoResLoader error", th);
            return null;
        }
    }

    private oq() {
        try {
            GeckoHubImp.inst(sns.kq());
        } catch (Throwable th) {
            fax.kq("GeckoHub", "GeckoHubImp init error", th);
        }
    }

    public static oq kq() {
        return C0107oq.kq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(Map<String, uml> map, JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject == null) {
                jSONObject2.put(GraphResponse.SUCCESS_KEY, false);
                jSONObject2.put(SDKConstants.PARAM_DEBUG_MESSAGE, str);
                jSONObject2.put("code", 1);
                jSONObject = jSONObject2;
            }
            Iterator<uml> it = map.values().iterator();
            while (it.hasNext()) {
                bob.kq(it.next(), jSONObject);
            }
        } catch (Throwable th) {
            fax.kq("GeckoHub", "upLoadStateEvent error", th);
        }
    }

    public void kq(Map<String, uml> map) {
        kq(map, (kq) null, false);
    }

    public void kq(final Map<String, uml> map, final kq kqVar, boolean z2) {
        try {
            String strKq = vvw.kq(sns.kq());
            if (TextUtils.isEmpty(strKq)) {
                return;
            }
            for (uml umlVar : map.values()) {
                if (umlVar != null) {
                    if (!z2 && umlVar.vsm()) {
                        map.remove(umlVar.ugp());
                    } else {
                        bob.oq(umlVar);
                    }
                }
            }
            if (map.isEmpty()) {
                return;
            }
            GeckoHubImp.setRandomHost(fou());
            GeckoHubImp.inst(sns.kq()).preload(strKq, new IStatisticMonitor() { // from class: com.bytedance.sdk.openadsdk.rjo.oq.1
                @Override // com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor
                public void upload(String str, JSONObject jSONObject) {
                    if ("geckosdk_update_stats".equals(str)) {
                        uml umlVar2 = (uml) map.get(jSONObject.optString("channel"));
                        if (umlVar2 != null) {
                            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(str, jSONObject, umlVar2);
                            return;
                        }
                        return;
                    }
                    if ("download_gecko_end".equals(str)) {
                        kq kqVar2 = kqVar;
                        if (kqVar2 != null) {
                            kqVar2.kq();
                        }
                        oq.oq(map, jSONObject, "");
                    }
                }
            }, map.keySet(), new com.bytedance.sdk.openadsdk.rjo.kq());
        } catch (Throwable th) {
            oq(map, null, th.toString());
            fax.kq("GeckoHub", "releaseGeckoResLoader error", th);
        }
    }

    public void kq(ILoader iLoader) {
        if (iLoader != null) {
            try {
                GeckoHubImp.inst(sns.kq()).releaseGeckoResLoader(iLoader);
            } catch (Throwable th) {
                fax.kq("GeckoHub", "releaseGeckoResLoader error", th);
            }
        }
    }

    public WebResourceResponseModel kq(ILoader iLoader, String str, String str2) {
        if (iLoader == null) {
            return null;
        }
        try {
            return GeckoHubImp.inst(sns.kq()).findResAndMsg(iLoader, str, str2);
        } catch (Throwable th) {
            fax.kq("GeckoHub", "findRes error", th);
            return null;
        }
    }

    public int kq(ILoader iLoader, String str) {
        try {
            return GeckoHubImp.inst(sns.kq()).getResCount(iLoader, str);
        } catch (Throwable th) {
            fax.kq("GeckoHub", "getResCount error", th);
            return 0;
        }
    }
}
