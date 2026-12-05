package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ou;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.mq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile rhi kq;
    private com.bytedance.sdk.component.syt.syt csi;
    private final Context oq;
    private final AtomicBoolean bob = new AtomicBoolean(false);
    private final List<bob> fou = Collections.synchronizedList(new ArrayList());
    private final ibd.kq rhi = new ibd.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.2
        @Override // com.bytedance.sdk.component.utils.ibd.kq
        public void kq(Context context, Intent intent, boolean z2, int i) {
            if (z2) {
                if (rhi.this.csi == null) {
                    rhi rhiVar = rhi.this;
                    rhiVar.csi = new com.bytedance.sdk.openadsdk.component.reward.bob("fsv net connect task", rhiVar.fou);
                }
                com.bytedance.sdk.component.utils.dgq.kq().post(rhi.this.csi);
            }
        }
    };

    public static class bob extends com.bytedance.sdk.component.syt.syt {
        final com.bytedance.sdk.openadsdk.core.model.kq bob;
        final uml kq;
        final AdSlot oq;

        public bob(uml umlVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            super("Fullscreen Task");
            this.kq = umlVar;
            this.oq = adSlot;
            this.bob = kqVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            uml umlVar = this.kq;
            if (umlVar == null || umlVar.job() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.kq.mku()).kq(), this.kq);
            oqVarKq.kq("material_meta", this.kq);
            oqVarKq.kq("ad_slot", this.oq);
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.bob.1
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                    csi csiVarKq = csi.kq(com.bytedance.sdk.openadsdk.core.sns.kq());
                    bob bobVar2 = bob.this;
                    csiVarKq.kq(bobVar2.oq, bobVar2.bob);
                }
            });
        }
    }

    public static class kq implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.kq bob;
        private final boolean csi;
        private final PAGInterstitialAdLoadListener fou;
        private final Context kq;
        private final AdSlot oq;

        public kq(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, boolean z2) {
            this.kq = context;
            this.oq = adSlot;
            this.bob = kqVar;
            this.fou = pAGInterstitialAdLoadListener;
            this.csi = z2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            rhi.kq(this.kq).kq(this.oq, this.bob, this.fou, pAGInterstitialAd, this.csi);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.rjo
        public void onError(int i, String str) {
            PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = this.fou;
            if (pAGInterstitialAdLoadListener != null) {
                pAGInterstitialAdLoadListener.onError(i, str);
            }
        }
    }

    public static class oq implements PAGInterstitialAdLoadListener {
        private final AtomicInteger bob;
        private final com.bytedance.sdk.openadsdk.core.model.kq fou;
        private final PAGInterstitialAdLoadListener kq;
        private final AtomicBoolean oq;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.rjo
        public void onError(int i, String str) {
            if (this.bob.decrementAndGet() > 0 || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.onError(i, str);
            com.bytedance.sdk.openadsdk.mxq.bob.kq("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.oq.1
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                @Nullable
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", oq.this.fou.oq());
                    return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("choose_ad_load_error").oq(jSONObject.toString());
                }
            });
        }

        private oq(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            this.oq = new AtomicBoolean(false);
            this.kq = pAGInterstitialAdLoadListener;
            this.fou = kqVar;
            this.bob = new AtomicInteger(kq());
        }

        private int kq() {
            if (!this.fou.csi()) {
                return 0;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.fou.fou().size(); i2++) {
                uml umlVar = this.fou.fou().get(i2);
                if (umlVar != null && !ha.bob(umlVar) && umlVar.job() != null) {
                    i++;
                }
            }
            return i;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
            this.bob.decrementAndGet();
            if (this.kq == null || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.onAdLoaded(pAGInterstitialAd);
        }
    }

    private rhi(Context context) {
        this.oq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context.getApplicationContext();
        oq();
    }

    private void fou(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.bob = 1;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 8, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.8
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    wcx wcxVar = new wcx(rhi.this.oq, kqVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        rhi.this.kq(adSlot, kqVar, pAGInterstitialAdLoadListener, (PAGInterstitialAd) wcxVar.kq(), false);
                    }
                    rhi.this.kq(kqVar, wcxVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(5);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.csi != null) {
            try {
                com.bytedance.sdk.component.utils.dgq.kq().removeCallbacks(this.csi);
            } catch (Exception unused) {
            }
            this.csi = null;
        }
        bob();
    }

    private void bob(final AdSlot adSlot) {
        if (csi.kq(this.oq).oq(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.bob = 2;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 8, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.3
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                rhi.this.kq(kqVar, new wcx(rhi.this.oq, kqVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    private void oq(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.bob = 2;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 8, (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.1
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                return csi.kq(rhi.this.oq).kq(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                boolean zKq = csi.kq(rhi.this.oq).kq(kqVar);
                this.kq = zKq;
                return zKq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (this.kq || kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                rhi.this.kq(kqVar, new wcx(rhi.this.oq, kqVar), adSlot, true, (PAGInterstitialAdLoadListener) null);
            }
        });
    }

    public static rhi kq(Context context) {
        if (kq == null) {
            synchronized (rhi.class) {
                try {
                    if (kq == null) {
                        kq = new rhi(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(AdSlot adSlot) {
        csi.kq(this.oq).kq(adSlot.getCodeId());
    }

    private void oq(final AdSlot adSlot, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.bob = 1;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 8, (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.4
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    wcx wcxVar = new wcx(rhi.this.oq, kqVar);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGInterstitialAdLoadListener != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        rhi.this.kq(adSlot, kqVar, pAGInterstitialAdLoadListener, wcxVar.kq(), this.kq);
                    }
                    rhi.this.kq(kqVar, wcxVar, adSlot, false, pAGInterstitialAdLoadListener);
                    return;
                }
                PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener2 = pAGInterstitialAdLoadListener;
                if (pAGInterstitialAdLoadListener2 != null) {
                    pAGInterstitialAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(5);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strKq = csi.kq(rhi.this.oq).kq(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strKq)) {
                    return null;
                }
                return strKq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                boolean zKq = csi.kq(rhi.this.oq).kq(kqVar);
                this.kq = zKq;
                return zKq;
            }
        });
    }

    private void bob(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (kqVarOq = csi.kq(this.oq).oq(adSlot.getCodeId(), true)) != null && kqVarOq.csi()) {
            kq(adSlot, kqVarOq, pAGInterstitialAdLoadListener);
        } else {
            fou(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    public void kq() {
        try {
            csi.kq(this.oq).kq();
        } catch (Throwable unused) {
        }
    }

    public void kq(AdSlot adSlot) {
        if (adSlot == null || TextUtils.isEmpty(adSlot.getCodeId()) || !TextUtils.isEmpty(adSlot.getBidAdm())) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            oq(adSlot);
        } else {
            bob(adSlot);
        }
    }

    private void bob() {
        if (this.bob.get()) {
            this.bob.set(false);
            try {
                ibd.kq(this.rhi);
            } catch (Exception unused) {
            }
        }
    }

    private void oq() {
        if (this.bob.get()) {
            return;
        }
        this.bob.set(true);
        ibd.kq(this.rhi, this.oq);
    }

    public void kq(AdSlot adSlot, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            oq(adSlot, pAGInterstitialAdLoadListener);
        } else {
            bob(adSlot, pAGInterstitialAdLoadListener);
        }
    }

    private void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        uml umlVarRhi = kqVar.rhi();
        for (uml umlVar : kqVar.fou()) {
            if (umlVar.clh() == null) {
                umlVar.kq(adSlot);
            }
        }
        wcx wcxVar = new wcx(this.oq, kqVar);
        if (!ha.bob(umlVarRhi)) {
            wcxVar.oq();
        }
        if (pAGInterstitialAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVar);
            if (com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                kq(adSlot, kqVar, pAGInterstitialAdLoadListener, (PAGInterstitialAd) wcxVar.kq(), true);
            }
            oq oqVar = new oq(new kq(this.oq, adSlot, kqVar, pAGInterstitialAdLoadListener, true), kqVar);
            for (int i = 0; i < kqVar.fou().size(); i++) {
                kq(kqVar.fou().get(i), adSlot, oqVar, wcxVar);
                if (kqVar.nn()) {
                    break;
                }
            }
        }
        for (int i2 = 0; i2 < kqVar.fou().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kqVar.fou().get(i2), new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.5
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.kq kqVar, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener, PAGInterstitialAd pAGInterstitialAd, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.6
            @Override // java.lang.Runnable
            public void run() {
                if (z2) {
                    rhi.this.fou(adSlot);
                } else {
                    csi.kq(rhi.this.oq).kq(adSlot, kqVar);
                    rhi.this.fou(adSlot);
                }
            }
        });
        if (pAGInterstitialAdLoadListener != null) {
            pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private void kq(uml umlVar, AdSlot adSlot, final oq oqVar, final wcx wcxVar) {
        boolean z2;
        boolean z3 = false;
        if (oqVar != null) {
            z2 = com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
        }
        if (ha.bob(umlVar) || !uml.csi(umlVar)) {
            z3 = z2;
        } else {
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
            oqVarKq.kq("material_meta", umlVar);
            oqVarKq.kq("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.7
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                    if (oqVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    oqVar.onAdLoaded(wcxVar.kq());
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                    if (oqVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    oqVar.onError(i, str);
                }
            });
        }
        if (z3) {
            oqVar.onAdLoaded(wcxVar.kq());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, wcx wcxVar, AdSlot adSlot, boolean z2, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        if (!z2) {
            com.bytedance.sdk.openadsdk.suf.kq.kq().kq(kqVar.rhi());
        }
        oq oqVar = new oq(new kq(this.oq, adSlot, kqVar, pAGInterstitialAdLoadListener, false), kqVar);
        kq(kqVar);
        for (int i = 0; i < kqVar.fou().size(); i++) {
            uml umlVar = kqVar.fou().get(i);
            int iUi = umlVar.ui();
            if (i == 0 && iUi == 43) {
                umlVar.job().rhi(0);
            }
            kq(kqVar, umlVar, wcxVar, adSlot, z2, oqVar);
            if (kqVar.nn() && umlVar.ui() != 43) {
                return;
            }
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        ou ouVarVvw = kqVar.vvw();
        int iMxq = kqVar.nn() ? 10 : 1;
        if (ouVarVvw != null) {
            iMxq = ouVarVvw.mxq();
        }
        for (final int i = 0; i < kqVar.fou().size() && i < iMxq; i++) {
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kqVar.fou().get(i), new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.9
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                    com.bytedance.sdk.component.utils.fax.kq("ScreenVideoLoadM", "onCachedResponse: i=" + i + ", isSuccess=" + z2);
                }
            });
        }
    }

    private void kq(final com.bytedance.sdk.openadsdk.core.model.kq kqVar, uml umlVar, final wcx wcxVar, final AdSlot adSlot, final boolean z2, final oq oqVar) {
        if (z2 && !ha.bob(umlVar) && uml.csi(umlVar) && com.bytedance.sdk.openadsdk.core.sns.fou().ebt(adSlot.getCodeId()).fou == 1 && !com.bytedance.sdk.component.utils.wcx.fou(this.oq)) {
            kq(new bob(umlVar, adSlot, kqVar));
            return;
        }
        boolean z3 = false;
        boolean z4 = oqVar != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
        if (ha.bob(umlVar)) {
            if (z2) {
                csi.kq(this.oq).kq(adSlot, kqVar);
            }
        } else if (uml.csi(umlVar)) {
            if (umlVar.job() != null) {
                com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
                oqVarKq.kq("material_meta", umlVar);
                oqVarKq.kq("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.rhi.10
                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                        wcxVar.oq();
                        if (z2) {
                            csi.kq(rhi.this.oq).kq(adSlot, kqVar);
                        } else {
                            if (oqVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                                return;
                            }
                            oqVar.onAdLoaded(wcxVar.kq());
                        }
                    }

                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                        if (oqVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                            return;
                        }
                        oqVar.onError(i, str);
                    }
                });
            } else {
                z3 = z4;
            }
            z4 = z3;
        } else if (z2) {
            csi.kq(this.oq).kq(adSlot, kqVar);
        }
        if (z4) {
            oqVar.onAdLoaded(wcxVar.kq());
        }
    }

    private void kq(bob bobVar) {
        if (bobVar == null) {
            return;
        }
        if (this.fou.size() > 0) {
            this.fou.remove(0);
        }
        this.fou.add(bobVar);
    }

    public void kq(String str, uml umlVar) {
        csi.kq(this.oq).kq(str, umlVar);
    }
}
