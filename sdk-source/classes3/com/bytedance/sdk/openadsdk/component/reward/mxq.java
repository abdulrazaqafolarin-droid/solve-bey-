package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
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
public class mxq {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile mxq kq;
    private com.bytedance.sdk.component.syt.syt csi;
    private final Context oq;
    private final AtomicBoolean bob = new AtomicBoolean(false);
    private final List<oq> fou = Collections.synchronizedList(new ArrayList());
    private final ibd.kq rhi = new ibd.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.2
        @Override // com.bytedance.sdk.component.utils.ibd.kq
        public void kq(Context context, Intent intent, boolean z2, int i) {
            if (z2) {
                if (mxq.this.csi == null) {
                    mxq mxqVar = mxq.this;
                    mxqVar.csi = new com.bytedance.sdk.openadsdk.component.reward.bob("net connect task", mxqVar.fou);
                }
                com.bytedance.sdk.component.utils.dgq.kq().post(mxq.this.csi);
            }
        }
    };

    public static class bob implements PAGRewardedAdLoadListener {
        private final AtomicInteger bob;
        private final com.bytedance.sdk.openadsdk.core.model.kq fou;
        private final PAGRewardedAdLoadListener kq;
        private final AtomicBoolean oq;

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.rjo
        public void onError(int i, String str) {
            if (this.bob.decrementAndGet() > 0 || this.kq == null || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.onError(i, str);
            com.bytedance.sdk.openadsdk.mxq.bob.kq("choose_ad_load_error", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.bob.1
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                @Nullable
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", bob.this.fou.oq());
                    return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("choose_ad_load_error").oq(jSONObject.toString());
                }
            });
        }

        private bob(PAGRewardedAdLoadListener pAGRewardedAdLoadListener, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            this.oq = new AtomicBoolean(false);
            this.kq = pAGRewardedAdLoadListener;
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
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            this.bob.decrementAndGet();
            if (this.kq == null || !this.oq.compareAndSet(false, true)) {
                return;
            }
            this.kq.onAdLoaded(pAGRewardedAd);
        }
    }

    public static class kq implements PAGRewardedAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.kq bob;
        private final boolean csi;
        private final PAGRewardedAdLoadListener fou;
        private final Context kq;
        private final AdSlot oq;

        public kq(Context context, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, boolean z2) {
            this.kq = context;
            this.oq = adSlot;
            this.bob = kqVar;
            this.fou = pAGRewardedAdLoadListener;
            this.csi = z2;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
            mxq.kq(this.kq).kq(this.oq, this.bob, this.fou, pAGRewardedAd, this.csi);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.rjo
        public void onError(int i, String str) {
            PAGRewardedAdLoadListener pAGRewardedAdLoadListener = this.fou;
            if (pAGRewardedAdLoadListener != null) {
                pAGRewardedAdLoadListener.onError(i, str);
            }
        }
    }

    public static class oq extends com.bytedance.sdk.component.syt.syt {
        final com.bytedance.sdk.openadsdk.core.model.kq bob;
        final uml kq;
        final AdSlot oq;

        public oq(uml umlVar, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
            super("Reward Task");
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
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.oq.1
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
                    nze nzeVarKq = nze.kq(com.bytedance.sdk.openadsdk.core.sns.kq());
                    oq oqVar = oq.this;
                    nzeVarKq.kq(oqVar.oq, oqVar.bob);
                }
            });
        }
    }

    private mxq(Context context) {
        this.oq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context.getApplicationContext();
        oq();
    }

    private void fou(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.nze.fou()) {
            com.bykv.vk.openvk.kq.kq.kq.rjo.oq.kq(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.oq = 1;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 7, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.7
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    gm gmVar = new gm(mxq.this.oq, kqVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        mxq.this.kq(adSlot, kqVar, pAGRewardedAdLoadListener, (PAGRewardedAd) gmVar.kq(), false);
                    }
                    mxq.this.kq(kqVar, gmVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(6);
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
        if (nze.kq(this.oq).oq(adSlot.getCodeId(), false) != null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.oq = 2;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 7, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.3
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                mxq.this.kq(kqVar, new gm(mxq.this.oq, kqVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    private void oq(final AdSlot adSlot) {
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.oq = 2;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 7, (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.1
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                return nze.kq(mxq.this.oq).kq(adSlot.getCodeId(), false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                boolean zKq = nze.kq(mxq.this.oq).kq(kqVar);
                this.kq = zKq;
                return zKq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (this.kq || kqVar.fou() == null || kqVar.fou().isEmpty()) {
                    return;
                }
                mxq.this.kq(kqVar, new gm(mxq.this.oq, kqVar, adSlot), adSlot, true, (PAGRewardedAdLoadListener) null);
            }
        });
    }

    public static mxq kq(Context context) {
        if (kq == null) {
            synchronized (mxq.class) {
                try {
                    if (kq == null) {
                        kq = new mxq(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    private void oq(final AdSlot adSlot, final PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.component.utils.nze.fou()) {
            com.bykv.vk.openvk.kq.kq.kq.rjo.oq.kq(adSlot.getBidAdm());
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
        ibdVar.oq = 1;
        if (com.bytedance.sdk.openadsdk.core.sns.fou().vvw(adSlot.getCodeId()) || adSlot.getExpressViewAcceptedWidth() > 0.0f || adSlot.isExpressAd()) {
            ibdVar.dgq = 2;
        }
        com.bytedance.sdk.openadsdk.core.sns.bob().kq(adSlot, ibdVar, 7, (com.bytedance.sdk.openadsdk.core.fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.4
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(i, str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
                    gm gmVar = new gm(mxq.this.oq, kqVar, adSlot);
                    if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                        com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(kqVar.fou().isEmpty() ? null : kqVar.fou().get(0));
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVar.rhi(), System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                    if (pAGRewardedAdLoadListener != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                        mxq.this.kq(adSlot, kqVar, pAGRewardedAdLoadListener, gmVar.kq(), this.kq);
                    }
                    mxq.this.kq(kqVar, gmVar, adSlot, false, pAGRewardedAdLoadListener);
                    return;
                }
                PAGRewardedAdLoadListener pAGRewardedAdLoadListener2 = pAGRewardedAdLoadListener;
                if (pAGRewardedAdLoadListener2 != null) {
                    pAGRewardedAdLoadListener2.onError(-3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
                    bobVar.kq(-3);
                    bobVar.bob(6);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                if (!TextUtils.isEmpty(adSlot.getBidAdm())) {
                    return null;
                }
                String strKq = nze.kq(mxq.this.oq).kq(adSlot.getCodeId(), true);
                if (TextUtils.isEmpty(strKq)) {
                    return null;
                }
                return strKq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                boolean zKq = nze.kq(mxq.this.oq).kq(kqVar);
                this.kq = zKq;
                return zKq;
            }
        });
    }

    private void bob(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarOq;
        if (TextUtils.isEmpty(adSlot.getBidAdm()) && (kqVarOq = nze.kq(this.oq).oq(adSlot.getCodeId(), true)) != null && kqVarOq.csi()) {
            kq(kqVarOq, adSlot, pAGRewardedAdLoadListener);
        } else {
            fou(adSlot, pAGRewardedAdLoadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(AdSlot adSlot) {
        nze.kq(this.oq).kq(adSlot.getCodeId());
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

    public void kq(String str, uml umlVar) {
        nze.kq(this.oq).kq(str, umlVar);
    }

    private void oq() {
        if (this.bob.get()) {
            return;
        }
        this.bob.set(true);
        ibd.kq(this.rhi, this.oq);
    }

    public void kq() {
        try {
            nze.kq(this.oq).kq();
        } catch (Throwable unused) {
        }
    }

    public void kq(AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            oq(adSlot, pAGRewardedAdLoadListener);
        } else {
            bob(adSlot, pAGRewardedAdLoadListener);
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, AdSlot adSlot, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        uml umlVarRhi = kqVar.rhi();
        for (uml umlVar : kqVar.fou()) {
            if (umlVar.clh() == null) {
                umlVar.kq(adSlot);
            }
        }
        gm gmVar = new gm(this.oq, kqVar, adSlot);
        if (!ha.bob(umlVarRhi)) {
            gmVar.oq();
        }
        if (pAGRewardedAdLoadListener != null) {
            com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVar);
            if (com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 0) {
                kq(adSlot, kqVar, pAGRewardedAdLoadListener, (PAGRewardedAd) gmVar.kq(), true);
            }
            bob bobVar = new bob(new kq(this.oq, adSlot, kqVar, pAGRewardedAdLoadListener, true), kqVar);
            for (int i = 0; i < kqVar.fou().size(); i++) {
                kq(kqVar.fou().get(i), adSlot, bobVar, gmVar);
                if (kqVar.nn()) {
                    break;
                }
            }
        }
        for (final int i2 = 0; i2 < kqVar.fou().size(); i2++) {
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(kqVar.fou().get(i2), new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.5
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                    com.bytedance.sdk.component.utils.fax.kq("RewardVideoLoadManager", "onCachedResponse: i=" + i2 + ", isSuccess=" + z2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private void kq(uml umlVar, AdSlot adSlot, final bob bobVar, final gm gmVar) {
        boolean z2;
        boolean z3 = false;
        if (bobVar != null) {
            z2 = com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
        }
        if (ha.bob(umlVar)) {
            z3 = z2;
        } else {
            com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
            oqVarKq.kq("material_meta", umlVar);
            oqVarKq.kq("ad_slot", adSlot);
            com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.6
                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i) {
                    Log.d("RewardVideoLoadManager", "onVideoPreloadSuccess: ");
                    if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    bobVar.onAdLoaded(gmVar.kq());
                }

                @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i, String str) {
                    if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                        return;
                    }
                    bobVar.onError(i, str);
                }
            });
        }
        if (z3) {
            bobVar.onAdLoaded(gmVar.kq());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, gm gmVar, AdSlot adSlot, boolean z2, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        if (!z2) {
            com.bytedance.sdk.openadsdk.suf.kq.kq().kq(kqVar.rhi());
        }
        bob bobVar = new bob(new kq(this.oq, adSlot, kqVar, pAGRewardedAdLoadListener, false), kqVar);
        kq(kqVar);
        for (int i = 0; i < kqVar.fou().size(); i++) {
            uml umlVar = kqVar.fou().get(i);
            int iUi = umlVar.ui();
            if (i == 0 && iUi == 43) {
                umlVar.job().rhi(0);
            }
            kq(kqVar, umlVar, gmVar, adSlot, z2, bobVar);
            if (kqVar.nn() && iUi != 43) {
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
        for (final int i = 0; i < kqVar.fou().size(); i++) {
            uml umlVar = kqVar.fou().get(i);
            if (i >= iMxq) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(umlVar, new com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.8
                @Override // com.bytedance.sdk.openadsdk.core.wki.bob.kq.InterfaceC0083kq
                public void kq(boolean z2) {
                    com.bytedance.sdk.component.utils.fax.kq("RewardVideoLoadManager", "onCachedResponse: i=" + i + ", isSuccess=" + z2);
                }
            });
        }
    }

    private void kq(final com.bytedance.sdk.openadsdk.core.model.kq kqVar, uml umlVar, final gm gmVar, final AdSlot adSlot, final boolean z2, final bob bobVar) {
        if (z2 && !ha.bob(umlVar) && com.bytedance.sdk.openadsdk.core.sns.fou().ebt(adSlot.getCodeId()).fou == 1 && !com.bytedance.sdk.component.utils.wcx.fou(this.oq)) {
            kq(new oq(umlVar, adSlot, kqVar));
            return;
        }
        boolean z3 = false;
        boolean z4 = bobVar != null && com.bytedance.sdk.openadsdk.core.sns.fou().rs() == 1;
        if (!ha.bob(umlVar)) {
            if (umlVar.job() != null) {
                com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(umlVar.mku()).kq(), umlVar);
                oqVarKq.kq("material_meta", umlVar);
                oqVarKq.kq("ad_slot", adSlot);
                com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.9
                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i) {
                        gmVar.oq();
                        if (z2) {
                            nze.kq(mxq.this.oq).kq(adSlot, kqVar);
                        } else {
                            if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                                return;
                            }
                            bobVar.onAdLoaded(gmVar.kq());
                        }
                    }

                    @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
                    public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar2, int i, String str) {
                        if (bobVar == null || com.bytedance.sdk.openadsdk.core.sns.fou().rs() != 1) {
                            return;
                        }
                        bobVar.onError(i, str);
                    }
                });
            } else {
                z3 = z4;
            }
            z4 = z3;
        } else if (z2) {
            nze.kq(this.oq).kq(adSlot, kqVar);
        }
        if (z4) {
            bobVar.onAdLoaded(gmVar.kq());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.kq kqVar, PAGRewardedAdLoadListener pAGRewardedAdLoadListener, PAGRewardedAd pAGRewardedAd, final boolean z2) {
        com.bytedance.sdk.openadsdk.core.suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.mxq.10
            @Override // java.lang.Runnable
            public void run() {
                if (z2) {
                    mxq.this.fou(adSlot);
                } else {
                    nze.kq(mxq.this.oq).kq(adSlot, kqVar);
                    mxq.this.fou(adSlot);
                }
            }
        });
        if (pAGRewardedAdLoadListener != null) {
            pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
        }
    }

    private void kq(oq oqVar) {
        if (oqVar == null) {
            return;
        }
        if (this.fou.size() > 0) {
            this.fou.remove(0);
        }
        this.fou.add(oqVar);
    }
}
