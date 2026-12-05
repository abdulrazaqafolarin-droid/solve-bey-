package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.common.wcx;
import com.bytedance.sdk.openadsdk.core.fax;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ibd;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.zfx;
import com.bytedance.sdk.openadsdk.core.mq;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.syt;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.yyl;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo implements rs.kq {
    private final rhi bob;
    private final Context kq;
    private final jhe<com.bytedance.sdk.openadsdk.fou.kq> oq;
    private AdSlot rhi;
    private PAGAppOpenAdLoadListener rjo;
    private int syt;
    private boolean ubx;
    private final AtomicBoolean fou = new AtomicBoolean(false);
    private int csi = 0;
    private volatile int dgq = 0;
    private final zfx nn = new zfx();

    public rjo(Context context) {
        if (context != null) {
            this.kq = context.getApplicationContext();
        } else {
            this.kq = sns.kq();
        }
        this.oq = sns.bob();
        this.bob = rhi.kq(this.kq);
    }

    private void bob(final AdSlot adSlot) {
        final yyl yylVarOq = yyl.oq();
        ibd ibdVar = new ibd();
        ibdVar.ubx = this.nn;
        ibdVar.fou = 1;
        ibdVar.dgq = 2;
        this.oq.kq(adSlot, ibdVar, 3, (fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.rjo.1
            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                rjo.this.dgq = 3;
                rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                rjo.this.kq(kqVar, bobVar, adSlot, yylVarOq);
            }
        });
    }

    private void fou(final AdSlot adSlot) {
        final yyl yylVarOq = yyl.oq();
        ibd ibdVar = new ibd();
        ibdVar.ubx = this.nn;
        ibdVar.fou = 1;
        ibdVar.dgq = 2;
        this.oq.kq(adSlot, ibdVar, 3, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.component.rjo.2
            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                rjo.this.dgq = 3;
                rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                rjo.this.kq(kqVar, bobVar, adSlot, yylVarOq);
            }
        });
    }

    private void oq(@NonNull AdSlot adSlot) {
        this.dgq = 1;
        if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
            bob(adSlot);
        } else {
            fou(adSlot);
        }
    }

    public static rjo kq(Context context) {
        return new rjo(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        final yyl yylVarOq = yyl.oq();
        ibd ibdVar = new ibd();
        ibdVar.ubx = this.nn;
        ibdVar.fou = 1;
        ibdVar.dgq = 2;
        this.dgq = 1;
        this.oq.kq(this.rhi, ibdVar, 3, (fax) new mq() { // from class: com.bytedance.sdk.openadsdk.component.rjo.5
            boolean kq = false;

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public String kq() {
                if (!com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
                    return rjo.this.bob.bob(rjo.this.csi);
                }
                com.bytedance.sdk.openadsdk.component.csi.oq oqVarKq = wcx.kq().kq(rjo.this.rhi);
                if (oqVarKq == null) {
                    return null;
                }
                rjo.this.rhi.setCacheTime(oqVarKq.fou());
                return oqVarKq.oq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.fax
            public boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                uml umlVarRhi;
                if (kqVar != null && kqVar.csi() && (umlVarRhi = kqVar.rhi()) != null) {
                    boolean zCsi = uml.csi(umlVarRhi);
                    if (umlVarRhi.fgm() || !zCsi || com.bytedance.sdk.openadsdk.component.rjo.kq.rhi() || !TextUtils.isEmpty(rjo.this.bob.kq(umlVarRhi))) {
                        this.kq = !rjo.this.bob.fou(umlVarRhi.clh());
                    } else {
                        this.kq = false;
                        com.bytedance.sdk.openadsdk.component.fou.kq.oq(kqVar.rhi());
                    }
                    com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(umlVarRhi);
                }
                return this.kq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(int i, String str) {
                rjo.this.dgq = 3;
                rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
            public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                uml umlVarRhi;
                if (kqVar == null || (umlVarRhi = kqVar.rhi()) == null) {
                    return;
                }
                umlVarRhi.bob(rjo.this.nn.nn());
                if (this.kq) {
                    rjo.this.bob.kq(umlVarRhi.clh(), umlVarRhi.jp());
                    rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 101, umlVarRhi, (com.bytedance.sdk.openadsdk.core.model.kq) null));
                } else {
                    rjo rjoVar = rjo.this;
                    rjoVar.kq(kqVar, bobVar, rjoVar.rhi, yylVarOq);
                }
            }
        });
    }

    public void kq(@NonNull AdSlot adSlot, com.bytedance.sdk.openadsdk.common.rjo rjoVar, int i) {
        if (rjoVar == null) {
            return;
        }
        if (i <= 0) {
            i = com.bytedance.sdk.openadsdk.component.rjo.kq.rjo();
        }
        this.rhi = adSlot;
        adSlot.setCacheScene(0);
        if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
            wcx.kq().oq(adSlot);
        }
        this.nn.kq = !TextUtils.isEmpty(this.rhi.getBidAdm());
        if (rjoVar instanceof PAGAppOpenAdLoadListener) {
            this.rjo = (PAGAppOpenAdLoadListener) rjoVar;
        }
        this.csi = kq(this.rhi);
        this.syt = i;
        this.nn.kq(yyl.oq());
        this.nn.oq(com.bytedance.sdk.openadsdk.component.rjo.kq.oq());
        this.nn.oq(com.bytedance.sdk.openadsdk.component.rjo.kq.bob());
        if (this.nn.kq) {
            oq(this.rhi);
        } else {
            new rs(suf.oq().getLooper(), this).sendEmptyMessageDelayed(1, i);
            kq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob() {
        uml umlVarOq = this.bob.oq(this.rhi);
        if (umlVarOq != null) {
            umlVarOq.bob(this.nn.nn());
            if (umlVarOq.clh() == null) {
                umlVarOq.kq(this.rhi);
            }
            com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(umlVarOq);
            boolean zCsi = uml.csi(umlVarOq);
            if (!umlVarOq.fgm() && zCsi) {
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.rhi()) {
                    kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 101, umlVarOq, (com.bytedance.sdk.openadsdk.core.model.kq) null));
                    return;
                } else if (TextUtils.isEmpty(this.bob.kq(umlVarOq))) {
                    kq(false);
                    com.bytedance.sdk.openadsdk.component.fou.kq.oq(umlVarOq);
                    return;
                } else {
                    kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 101, umlVarOq, (com.bytedance.sdk.openadsdk.core.model.kq) null));
                    return;
                }
            }
            kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 101, umlVarOq, (com.bytedance.sdk.openadsdk.core.model.kq) null));
            return;
        }
        kq(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar, AdSlot adSlot, yyl yylVar) {
        this.dgq = 2;
        if (kqVar != null && kqVar.fou() != null && kqVar.fou().size() != 0) {
            final uml umlVar = kqVar.fou().get(0);
            long jYsx = umlVar.ysx();
            zfx zfxVar = this.nn;
            zfxVar.oq = jYsx;
            umlVar.bob(zfxVar.nn());
            boolean zRjo = uml.rjo(umlVar);
            if (umlVar.fgm()) {
                kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
                return;
            }
            if (!zRjo && !umlVar.fhf()) {
                if (uml.csi(umlVar)) {
                    if (com.bytedance.sdk.openadsdk.component.rjo.kq.rhi()) {
                        zfx zfxVar2 = this.nn;
                        zfxVar2.oq = -1L;
                        zfxVar2.kq(3);
                        kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
                        kq(umlVar, adSlot, false, kqVar);
                        return;
                    }
                    kq(umlVar, adSlot, !this.nn.kq, kqVar);
                    if (this.nn.kq) {
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(umlVar, yylVar.fou());
                        if (jYsx == 0) {
                            this.nn.kq(2);
                            kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
                            return;
                        } else {
                            suf.oq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.rjo.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    rjo.this.nn.kq(2);
                                    rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
                                }
                            }, jYsx);
                            return;
                        }
                    }
                    return;
                }
                zfx zfxVar3 = this.nn;
                zfxVar3.oq = -1L;
                zfxVar3.kq(3);
                kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
                kq(umlVar, false, kqVar);
                return;
            }
            kq(new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar));
            if (uml.csi(umlVar)) {
                kq(umlVar, adSlot, false, kqVar);
                return;
            } else {
                kq(umlVar, false, kqVar);
                return;
            }
        }
        this.dgq = 3;
        kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, 20001, syt.kq(20001)));
        bobVar.kq(-3);
        bobVar.bob(3);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
    }

    private void kq() {
        nz.oq(new com.bytedance.sdk.component.syt.syt("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.rjo.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                    rjo.this.oq();
                } else {
                    rjo.this.bob();
                }
            }
        });
    }

    private void kq(boolean z2) {
        if (z2) {
            this.bob.kq(this.csi, (String) null);
        }
        oq(this.rhi);
    }

    private void kq(@NonNull final uml umlVar, AdSlot adSlot, final boolean z2, final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.bob.kq(umlVar, adSlot, this.nn, new rhi.oq() { // from class: com.bytedance.sdk.openadsdk.component.rjo.6
            @Override // com.bytedance.sdk.openadsdk.component.rhi.oq
            public void kq() {
                if (z2) {
                    rjo.this.dgq = 4;
                    com.bytedance.sdk.openadsdk.component.csi.bob bobVar = new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar);
                    bobVar.kq(true);
                    rjo.this.kq(bobVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.rhi.oq
            public void kq(int i, String str) {
                if (z2) {
                    rjo.this.dgq = 5;
                    rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, 10003, syt.kq(10003)));
                }
            }
        });
    }

    private void kq(@NonNull final uml umlVar, final boolean z2, final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        this.bob.kq(umlVar, this.nn, new rhi.kq() { // from class: com.bytedance.sdk.openadsdk.component.rjo.7
            @Override // com.bytedance.sdk.openadsdk.component.rhi.kq
            public void kq(com.bytedance.sdk.openadsdk.gm.kq.oq oqVar) {
                if (z2) {
                    rjo.this.dgq = 4;
                    com.bytedance.sdk.openadsdk.component.csi.bob bobVar = new com.bytedance.sdk.openadsdk.component.csi.bob(1, 100, umlVar, kqVar);
                    bobVar.kq(true);
                    rjo.this.kq(bobVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.rhi.kq
            public void kq() {
                if (z2) {
                    rjo.this.dgq = 5;
                    rjo.this.kq(new com.bytedance.sdk.openadsdk.component.csi.bob(2, 100, 10003, syt.kq(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.component.csi.bob bobVar) {
        int iOq = bobVar.oq();
        int iBob = bobVar.bob();
        com.bytedance.sdk.openadsdk.component.fou.kq.kq(this.nn, iBob, iOq);
        if (!this.fou.compareAndSet(false, true)) {
            if (iOq == 1 && iBob == 100 && !this.nn.kq) {
                rhi.kq(sns.kq()).kq(new com.bytedance.sdk.openadsdk.component.csi.kq(this.csi, bobVar.fou(), bobVar.kq()));
                if (this.ubx) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.fou.kq.kq(bobVar.fou(), 1, this.nn);
                return;
            }
            return;
        }
        if (iOq != 1) {
            if (iOq == 2 || iOq == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.rjo;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(bobVar.csi(), bobVar.rhi());
                }
                if (iOq == 3) {
                    com.bytedance.sdk.openadsdk.component.fou.kq.kq(this.dgq, this.syt, this.nn);
                    return;
                }
                return;
            }
            return;
        }
        if (iBob == 100 && !this.nn.kq) {
            this.bob.kq(new com.bytedance.sdk.openadsdk.component.csi.kq(this.csi, bobVar.fou(), bobVar.kq()));
        }
        if (this.rjo != null) {
            this.rjo.onAdLoaded(new fou(this.kq, bobVar.fou(), iBob == 101, this.rhi));
        }
        if (iBob == 101) {
            com.bytedance.sdk.openadsdk.component.fou.kq.kq(bobVar.fou(), this.nn.kq().fou());
        } else if (iBob == 100) {
            com.bytedance.sdk.openadsdk.component.fou.kq.kq(bobVar.fou(), 0, this.nn);
            this.ubx = true;
        }
    }

    public int kq(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message.what != 1 || this.fou.get()) {
            return;
        }
        kq(new com.bytedance.sdk.openadsdk.component.csi.bob(3, 102, 10002, syt.kq(10002)));
    }
}
