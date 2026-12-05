package com.bytedance.sdk.openadsdk.component.oq;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.common.rjo;
import com.bytedance.sdk.openadsdk.core.fax;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.bob;
import com.bytedance.sdk.openadsdk.core.model.ibd;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.syt;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.oq;
import com.bytedance.sdk.openadsdk.utils.yyl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static volatile kq kq;
    private final jhe oq = sns.bob();

    private kq() {
    }

    public static kq kq() {
        if (kq == null) {
            synchronized (kq.class) {
                try {
                    if (kq == null) {
                        kq = new kq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public void kq(final Context context, final AdSlot adSlot, final rjo rjoVar) {
        final yyl yylVarOq = yyl.oq();
        if (oq.kq()) {
            this.oq.kq(adSlot, new ibd(), 5, (fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.oq.kq.1
                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rjoVar.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, bob bobVar) {
                    kq.this.kq(kqVar, bobVar, context, adSlot, rjoVar, yylVarOq);
                }
            });
        } else {
            this.oq.kq(adSlot, new ibd(), 5, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.oq.kq.2
                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rjoVar.onError(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, bob bobVar) {
                    kq.this.kq(kqVar, bobVar, context, adSlot, rjoVar, yylVarOq);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, bob bobVar, Context context, AdSlot adSlot, rjo rjoVar, yyl yylVar) {
        if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
            List<uml> listFou = kqVar.fou();
            ArrayList arrayList = new ArrayList(listFou.size());
            for (uml umlVar : listFou) {
                if (uml.csi(umlVar) || (umlVar != null && umlVar.bu())) {
                    PAGNativeAd pAGNativeAdKq = kq(context, umlVar, adSlot);
                    if (rjoVar instanceof PAGNativeAdLoadListener) {
                        arrayList.add(pAGNativeAdKq);
                    }
                }
                if (uml.csi(umlVar) && umlVar.job() != null && umlVar.job().ubx() != null) {
                    if (sns.fou().csi(String.valueOf(umlVar.tt())) && sns.fou().uaj()) {
                        if (umlVar.job() != null) {
                            umlVar.job().rhi(1);
                        }
                        if (umlVar.hmq() != null) {
                            umlVar.hmq().rhi(1);
                        }
                        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).bob(), umlVar);
                        oqVarKq.kq("material_meta", umlVar);
                        oqVarKq.kq("ad_slot", adSlot);
                        com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, null);
                    }
                    IPBroadcastReceiver.oq(context, umlVar);
                }
            }
            boolean z2 = rjoVar instanceof PAGNativeAdLoadListener;
            if (z2 && !arrayList.isEmpty()) {
                if (adSlot != null && !TextUtils.isEmpty(adSlot.getBidAdm())) {
                    com.bytedance.sdk.openadsdk.mxq.bob.kq(listFou.get(0), yylVar.fou());
                }
                if (z2) {
                    ((PAGNativeAdLoadListener) rjoVar).onAdLoaded(arrayList.get(0));
                }
                if (bobVar.csi() == null || bobVar.csi().isEmpty()) {
                    return;
                }
                bobVar.bob(4);
                bob.kq(bobVar);
                return;
            }
            rjoVar.onError(-4, syt.kq(-4));
            bobVar.kq(-4);
            bobVar.bob(4);
            bob.kq(bobVar);
            return;
        }
        rjoVar.onError(-3, syt.kq(-3));
        bobVar.kq(-3);
        bobVar.bob(4);
        bob.kq(bobVar);
    }

    private PAGNativeAd kq(Context context, uml umlVar, AdSlot adSlot) {
        if (umlVar.fm() != 2) {
            return new com.bytedance.sdk.openadsdk.kq.oq.oq(context, umlVar, 5, adSlot);
        }
        if (umlVar.job() != null) {
            return new com.bytedance.sdk.openadsdk.kq.oq.kq.oq(context, umlVar, adSlot);
        }
        return new com.bytedance.sdk.openadsdk.kq.oq.kq.bob(context, umlVar, adSlot);
    }
}
