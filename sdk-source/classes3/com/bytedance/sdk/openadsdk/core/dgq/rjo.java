package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.core.model.ibd;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.yyl;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    private final Context bob;
    private PAGBannerAdLoadListener fou;
    private AdSlot kq;
    private com.bytedance.sdk.openadsdk.core.model.uml syt;
    private final AtomicBoolean csi = new AtomicBoolean(false);
    private int rhi = 5;
    private final yyl rjo = yyl.bob();
    private final com.bytedance.sdk.openadsdk.core.jhe oq = com.bytedance.sdk.openadsdk.core.sns.bob();

    private rjo(Context context) {
        if (context != null) {
            this.bob = context.getApplicationContext();
        } else {
            this.bob = com.bytedance.sdk.openadsdk.core.sns.kq();
        }
    }

    public static rjo kq(Context context) {
        return new rjo(context);
    }

    public void kq(AdSlot adSlot, int i, @Nullable com.bytedance.sdk.openadsdk.common.rjo rjoVar) {
        this.rjo.csi();
        if (this.csi.get()) {
            return;
        }
        this.rhi = i;
        this.csi.set(true);
        this.kq = adSlot;
        if (rjoVar instanceof PAGBannerAdLoadListener) {
            this.fou = (PAGBannerAdLoadListener) rjoVar;
        }
        kq(adSlot);
    }

    private void kq(final AdSlot adSlot) {
        if (adSlot == null) {
            return;
        }
        ibd ibdVar = new ibd();
        ibdVar.dgq = 2;
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            this.oq.kq(adSlot, ibdVar, this.rhi, (com.bytedance.sdk.openadsdk.core.fax) new com.bytedance.sdk.openadsdk.core.mq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.rjo.1
                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rjo.this.kq(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                    rjo.this.kq(kqVar, bobVar, adSlot);
                }
            });
        } else {
            this.oq.kq(adSlot, ibdVar, this.rhi, new com.bytedance.sdk.openadsdk.core.jhe.kq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.rjo.2
                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(int i, String str) {
                    rjo.this.kq(i, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                    rjo.this.kq(kqVar, bobVar, adSlot);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar, AdSlot adSlot) {
        if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVarUbx = kqVar.ubx();
            this.syt = umlVarUbx;
            kq(umlVarUbx, adSlot);
            if (com.bytedance.sdk.component.utils.nze.fou()) {
                Log.e("ExpressAdLoadManager", "onAdLoad: net work response duration = " + this.rjo.fou() + "run in  " + Thread.currentThread().getName());
            }
            if (this.csi.getAndSet(false)) {
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.rjo.3
                    @Override // java.lang.Runnable
                    public void run() {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (rjo.this.syt != null) {
                            rjo rjoVar = rjo.this;
                            rjoVar.kq(rjoVar.syt, jElapsedRealtime);
                        }
                    }
                });
                return;
            }
            return;
        }
        kq(-3, com.bytedance.sdk.openadsdk.core.syt.kq(-3));
        bobVar.kq(-3);
        bobVar.bob(8);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, AdSlot adSlot) {
        for (com.bytedance.sdk.openadsdk.core.model.uml umlVar2 : umlVar.pcz()) {
            if (com.bytedance.sdk.openadsdk.core.model.uml.csi(umlVar2) && umlVar2.job() != null && umlVar2.job().ubx() != null) {
                if (com.bytedance.sdk.openadsdk.core.sns.fou().csi(String.valueOf(umlVar2.tt())) && com.bytedance.sdk.openadsdk.core.sns.fou().uaj()) {
                    com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = com.bytedance.sdk.openadsdk.core.model.uml.kq(CacheDirFactory.getICacheDir(umlVar2.mku()).bob(), umlVar2);
                    oqVarKq.kq("material_meta", umlVar2);
                    oqVarKq.kq("ad_slot", adSlot);
                    com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, null);
                }
            }
        }
    }

    private PAGBannerAd kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        int width;
        int height;
        PAGBannerSize pAGBannerSizeGkh = umlVar.gkh();
        float fMin = Math.min(this.kq.getExpressViewAcceptedHeight(), 250.0f);
        if (pAGBannerSizeGkh != null) {
            width = pAGBannerSizeGkh.getWidth();
            height = pAGBannerSizeGkh.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        float expressViewAcceptedWidth = width > 0 ? width : this.kq.getExpressViewAcceptedWidth();
        if (height > 0) {
            fMin = height;
        }
        this.kq.setExpressViewAccepted(expressViewAcceptedWidth, fMin);
        return new com.bytedance.sdk.openadsdk.core.fou.rjo(this.bob, umlVar, this.kq);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, long j) {
        if (this.fou != null) {
            PAGBannerAd pAGBannerAdKq = kq(umlVar);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jFou = this.rjo.fou();
            if (!TextUtils.isEmpty(this.kq.getBidAdm())) {
                com.bytedance.sdk.openadsdk.mxq.bob.kq(umlVar, jFou);
            }
            this.fou.onAdLoaded(pAGBannerAdKq);
            kq(umlVar, jFou, j, jElapsedRealtime);
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, final long j, final long j2, final long j3) {
        try {
            if (com.bytedance.sdk.openadsdk.core.sns.fou().ui() && com.bytedance.sdk.openadsdk.jhe.kq.fou()) {
                try {
                    if (this.rhi != 1 || umlVar == null || umlVar.pcz() == null || umlVar.pcz().isEmpty() || umlVar.fou().kq() == null) {
                        return;
                    }
                    final JSONObject jSONObjectKq = umlVar.fou().kq();
                    com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, jSONObjectKq.optString("tag", ""), "load_ad_time", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.rjo.4
                        @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                        public JSONObject bob() {
                            try {
                                long jOptLong = jSONObjectKq.optLong("callback_start", 0L);
                                long j4 = j2;
                                long j5 = j4 - jOptLong;
                                long j6 = j3 - j4;
                                JSONObject jSONObjectOptJSONObject = jSONObjectKq.optJSONObject("extra_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("thread_dispatch_duration", j5);
                                jSONObjectOptJSONObject.put("build_banner_ad_duration", j6);
                                jSONObjectOptJSONObject.put("ad_load_duration_full", j);
                                return jSONObjectOptJSONObject;
                            } catch (Throwable unused) {
                                return null;
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                        public JSONObject oq() {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("duration", jSONObjectKq.optLong("duration", 0L));
                            } catch (Throwable unused) {
                            }
                            return jSONObject;
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i, String str) {
        PAGBannerAdLoadListener pAGBannerAdLoadListener;
        if (!this.csi.getAndSet(false) || (pAGBannerAdLoadListener = this.fou) == null) {
            return;
        }
        pAGBannerAdLoadListener.onError(i, str);
    }
}
