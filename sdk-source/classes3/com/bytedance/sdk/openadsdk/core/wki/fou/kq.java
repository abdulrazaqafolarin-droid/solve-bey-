package com.bytedance.sdk.openadsdk.core.wki.fou;

import android.content.Context;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dgq;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.component.reward.view.syt;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw.fou;
import com.bytedance.sdk.openadsdk.core.vvw.rhi;
import com.bytedance.sdk.openadsdk.fou.rjo;
import com.bytedance.sdk.openadsdk.ou.oq.csi;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.wee;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends com.bytedance.sdk.openadsdk.core.wki.kq.kq {
    private final rjo bss;
    private final AtomicBoolean ls;
    protected long nz;
    private InterfaceC0086kq oxe;
    private final Runnable pfu;
    private boolean rz;
    private final int syw;
    private long tvh;
    private boolean wbn;
    private long wee;
    final bob.oq wol;
    protected boolean yyl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wki.fou.kq$1, reason: invalid class name */
    public class AnonymousClass1 implements bob.oq {
        private boolean oq = true;

        public AnonymousClass1() {
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void bob(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void csi(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 0);
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(1);
            }
            if (kq.this.oxe != null) {
                kq.this.oxe.kq(1);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void fou(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            fou fouVarKq;
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.ovs();
            if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.oq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).dgq);
            }
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 3);
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(0);
            }
            if (kq.this.oxe != null) {
                kq.this.oxe.kq(2);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            fou fouVarKq;
            if (kq.this.ls.compareAndSet(false, true)) {
                String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                            try {
                                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(9);
                            } catch (Exception unused2) {
                            }
                        }
                        kq.this.ls();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.ovs();
                if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    long jRhi = kq.this.rhi();
                    fouVarKq.fou(jRhi);
                    fouVarKq.csi(jRhi);
                }
                csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 5);
                com.bytedance.sdk.openadsdk.ou.kq.bob.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 5);
                if (kq.this.oxe != null) {
                    kq.this.oxe.kq(3);
                }
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.removeCallbacks(kq.this.pfu);
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.4
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.oq();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, long j) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).fax.get()) {
                kq.this.rs();
            }
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ou = false;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.removeCallbacks(kq.this.pfu);
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.3
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.oq();
                    }
                }
            });
            if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).fax.get()) {
                kq kqVar2 = kq.this;
                kqVar2.nz = j;
                kqVar2.kq(kqVar2.bss);
                kq.this.xn();
            }
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.bob();
            }
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 0);
            if (kq.this.oxe != null) {
                kq.this.oxe.kq(1);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar2) {
            fou fouVarKq;
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            kqVar2.kq();
            kqVar2.oq();
            kqVar2.bob();
            if (uml.rhi(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt)) {
                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.5
                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                        try {
                            kqVar3.oq("video_player");
                            kqVar3.fou(wol.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt));
                            kqVar3.kq(BuildConfig.VERSION_NAME);
                        } catch (Throwable unused2) {
                        }
                        return kqVar3;
                    }
                });
            }
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.removeCallbacks(kq.this.pfu);
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.6
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.oq();
                    }
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs.oq(kq.this.tvh, com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).dgq, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).wf));
                    }
                }
            });
            kq.this.kq(kqVar2);
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 6);
            com.bytedance.sdk.openadsdk.ou.kq.bob.oq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt);
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(14);
            }
            if (kq.this.oxe != null) {
                kq.this.oxe.kq(4);
            }
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.ovs();
            if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
                return;
            }
            fouVarKq.kq(com.bytedance.sdk.openadsdk.core.vvw.kq.kq.GENERAL_LINEAR_AD_ERROR);
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, boolean z2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.removeCallbacks(kq.this.pfu);
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.7
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.oq();
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.8
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rhi == null) {
                        return;
                    }
                    try {
                        final float fFou = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rhi.fou();
                        final float fCsi = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rhi.csi();
                        if (fFou == 0.0f || fCsi == 0.0f) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.8.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!kq.this.rz()) {
                                    kq.this.kq(fFou, fCsi);
                                    return;
                                }
                                if (fax.oq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt) || ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).nb.rhi == 4) {
                                    kq.this.kq(true, fFou, fCsi);
                                    return;
                                }
                                if (fax.bob(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt)) {
                                    kq.this.kq(true, fFou, fCsi);
                                    return;
                                }
                                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.vho() == 3) {
                                    kq.this.kq(true, fFou, fCsi);
                                } else if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.vho() == 0) {
                                    kq.this.bob(fFou, fCsi);
                                } else {
                                    kq.this.oq(fFou, fCsi);
                                }
                            }
                        });
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.bob(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq, th.getMessage());
                    }
                }
            });
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2, int i3) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ou = true;
            kq.this.syw();
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.9
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.sns();
                    }
                }
            });
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 3);
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(4);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
            String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ou = false;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.removeCallbacks(kq.this.pfu);
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.10
                @Override // java.lang.Runnable
                public void run() {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.oq();
                    }
                }
            });
            csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt, 0);
            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha.kq(5);
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
        public void kq(final com.bykv.vk.openvk.kq.kq.kq.kq kqVar, long j, long j2) {
            fou fouVarKq;
            if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).dgq) < 50) {
                return;
            }
            if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).fax.get()) {
                kq.this.rs();
            }
            kq kqVar2 = kq.this;
            kqVar2.kq(kqVar2.bss);
            kq.this.kq(j, j2);
            kq.this.oq(j, j2);
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt.ovs();
            if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.kq(j, j2, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).ha);
            }
            if (!this.oq || j2 - j >= 500) {
                return;
            }
            this.oq = false;
            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).bob.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.1.2
                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass1.this.kq(kqVar);
                }
            }, 1000L);
        }

        @Override // com.bytedance.sdk.openadsdk.core.wki.fou.bob.oq
        public void kq(int i, int i2) {
            kq.this.tvh();
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wki.fou.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0086kq {
        void kq(int i);
    }

    public kq(Context context, ViewGroup viewGroup, uml umlVar, rjo rjoVar) {
        super(context, umlVar, viewGroup);
        this.wee = 0L;
        this.tvh = 0L;
        this.wbn = false;
        this.nz = 0L;
        this.yyl = false;
        this.ls = new AtomicBoolean(false);
        this.wol = new AnonymousClass1();
        this.pfu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs != null) {
                    kq.this.mxq();
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs.kq();
                }
            }
        };
        this.bss = rjoVar;
        this.syw = umlVar.tt();
        if (umlVar.bbl() && this.ebt != null) {
            if (this.ha == null) {
                this.ha = rhi.kq();
            }
            this.ha.kq(this.ebt, umlVar);
        }
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = new com.bytedance.sdk.openadsdk.core.wki.oq.csi(context.getApplicationContext(), new com.bytedance.sdk.openadsdk.nze.fou(context), true, 17, this.syt, this);
        this.rjo = csiVar;
        csiVar.kq(this);
    }

    public void mxq() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.kq.kq
    public boolean ou() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ls() {
        if (this.rjo == null) {
            return;
        }
        this.bob.removeCallbacks(this.pfu);
        this.rjo.oq();
        this.tvh = System.currentTimeMillis() - this.wee;
        if (!this.wbn) {
            this.wbn = true;
            long j = this.wf;
            oq(j, j);
            long j2 = this.wf;
            this.dgq = j2;
            this.nn = j2;
            oq(this.bss);
        }
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = this.rs;
        if (kqVar != null) {
            kqVar.kq(this.tvh, com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(this.dgq, this.wf));
        }
        this.suf = true;
    }

    private boolean pfu() {
        return wol() == null || this.rhi == null || (!com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.syt.mz()) ? this.syt.zp() != null : this.syt.yo() != null) || this.syt.vd() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean rz() {
        return this.syt.tqu() == 100.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syw() {
        int iYe;
        int i = this.nb.rhi;
        if (i == 2 || i == 1) {
            iYe = sns.fou().ye() * 1000;
        } else {
            iYe = i == 4 ? sns.fou().dgq(String.valueOf(this.syw)) : PAGErrorCode.LOAD_FACTORY_NULL_CODE;
        }
        this.bob.removeCallbacks(this.pfu);
        this.bob.postDelayed(this.pfu, iYe);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tvh() {
        oq(this.bss);
        this.nb.csi = this.rhi.mq();
        if (uml.rhi(this.syt)) {
            com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.2
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    try {
                        kqVar.oq("video_player");
                        kqVar.fou(wol.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).syt));
                        kqVar.kq(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return kqVar;
                }
            });
        }
        zfx();
        this.fax.set(false);
        this.ls.set(false);
        kq(this.bss);
    }

    private void wbn() {
        this.rhi.bob(ktb());
        this.rhi.kq(this.nb);
        this.wee = System.currentTimeMillis();
        this.rjo.bob(8);
        this.rjo.bob(0);
        kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rhi == null) {
                    return;
                }
                kq.this.wee = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.fou(0);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rhi.kq(true, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).dgq, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).mxq);
            }
        });
    }

    public void bss() {
        rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.kq(2);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void csi() {
        fou();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void fou() {
        bob bobVar = this.rhi;
        if (bobVar == null) {
            return;
        }
        bobVar.vvw();
        this.rhi = null;
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.dgq();
        }
        this.bob.removeCallbacks(this.pfu);
        this.bob.removeCallbacksAndMessages(null);
        rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.fou();
        }
    }

    public void nz() {
        this.wol.kq((com.bykv.vk.openvk.kq.kq.kq.kq) null, 0, 0);
    }

    public void rhi(boolean z2) {
        this.rz = z2;
    }

    public void wee() {
        rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.kq(13);
        }
    }

    public com.bykv.vk.openvk.kq.kq.kq.rhi.oq wol() {
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = this.rjo;
        if (csiVar != null) {
            return csiVar.wki();
        }
        return null;
    }

    public void yyl() {
        fou fouVarKq;
        if (this.wbn || !this.fax.get()) {
            return;
        }
        ha();
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.syt.ovs();
        if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.bob(rhi());
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void bob() {
        fou fouVarKq;
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
            this.rjo.nze();
            this.rjo.wcx();
        }
        bob bobVar = this.rhi;
        if (bobVar != null) {
            if (bobVar.rjo()) {
                if (this.wki) {
                    if (com.bytedance.sdk.openadsdk.core.dgq.jhe()) {
                        this.rhi.oq(3);
                        bob bobVar2 = this.rhi;
                        bobVar2.kq(false, bobVar2.wcx(), this.mxq);
                    } else {
                        fax();
                    }
                } else {
                    oq(this.xn);
                }
            } else {
                this.rhi.kq(false, this.dgq, this.mxq);
            }
        }
        if (this.wbn || !this.fax.get()) {
            return;
        }
        ha();
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.syt.ovs();
        if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.bob(rhi());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(float f, float f2) {
        try {
            Objects.toString(this.syt.clh());
            if (pfu()) {
                return;
            }
            int[] iArrOq = bss.oq(sns.kq());
            boolean z2 = false;
            boolean z3 = this.syt.nvp() == 1;
            float f3 = iArrOq[0];
            float f4 = iArrOq[1];
            if (z3) {
                if (f > f2) {
                    kq(f3, f4, f, f2, true);
                    return;
                }
            } else if (f < f2) {
                kq(f3, f4, f, f2, false);
                return;
            }
            float f5 = f / f2;
            float f6 = f3 / f4;
            if (z3) {
                if (f6 < 0.5625f && f5 == 0.5625f) {
                    f = (9.0f * f4) / 16.0f;
                    z2 = true;
                    f2 = f4;
                }
            } else if (f6 > 1.7777778f && f5 == 1.7777778f) {
                f2 = (9.0f * f3) / 16.0f;
                z2 = true;
                f = f3;
            }
            if (z2) {
                f3 = f;
                f4 = f2;
            }
            int i = (int) f3;
            int i2 = (int) f4;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(13);
            if (wol() != null) {
                if (wol() instanceof TextureView) {
                    ((TextureView) wol()).setLayoutParams(layoutParams);
                } else if (wol() instanceof SurfaceView) {
                    ((SurfaceView) wol()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.ebt.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                    layoutParams2.width = i;
                    this.ebt.setLayoutParams(layoutParams2);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq(this.kq, "changeSize error", th);
        }
    }

    public void kq(boolean z2, float f, float f2) {
        try {
            Objects.toString(this.syt.clh());
            if (!pfu() || z2) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) f, (int) f2);
                layoutParams.addRule(13);
                if (wol() != null) {
                    if (wol() instanceof TextureView) {
                        ((TextureView) wol()).setLayoutParams(layoutParams);
                    } else if (wol() instanceof SurfaceView) {
                        ((SurfaceView) wol()).setLayoutParams(layoutParams);
                    }
                    ViewGroup.LayoutParams layoutParams2 = this.ebt.getLayoutParams();
                    if (this.ebt.getHeight() > 0) {
                        float fMin = Math.min(this.ebt.getWidth() / f, this.ebt.getHeight() / f2);
                        if (layoutParams2 != null) {
                            layoutParams.width = (int) (f * fMin);
                            layoutParams.height = (int) (f2 * fMin);
                            if (wol() instanceof TextureView) {
                                ((TextureView) wol()).setLayoutParams(layoutParams);
                            } else if (wol() instanceof SurfaceView) {
                                ((SurfaceView) wol()).setLayoutParams(layoutParams);
                            }
                            if (this.nb.rhi == 4) {
                                layoutParams2.width = layoutParams.width;
                                layoutParams2.height = layoutParams.height;
                                this.ebt.setLayoutParams(layoutParams2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq(this.kq, "changeSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(float f, float f2) {
        try {
            if (wol() != null && this.rhi != null) {
                boolean z2 = this.syt.nvp() == 1;
                int[] iArrOq = bss.oq(sns.kq());
                kq(iArrOq[0], iArrOq[1], f, f2, z2);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(final long j, final long j2) {
        this.syt.fou(j);
        this.dgq = j;
        this.wf = j2;
        final int iKq = com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j, j2);
        this.bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.fou.kq.5
            @Override // java.lang.Runnable
            public void run() {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.kq(j, j2);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rjo.kq(iKq);
                try {
                    if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs != null) {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).rs.kq(j, j2);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) kq.this).kq, "onProgressUpdate error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.kq.kq, com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(@NonNull com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        int iFxn;
        super.kq(bobVar);
        if (this.rhi != null) {
            return false;
        }
        bobVar.mxq();
        if (TextUtils.isEmpty(bobVar.mxq())) {
            return false;
        }
        bobVar.oq(com.bytedance.sdk.openadsdk.jhe.kq.kq("player_force_raw_url", 0) == 1);
        oq(bobVar);
        bobVar.fou(1);
        this.yyl = !bobVar.mxq().startsWith("http");
        if (this.ha != null) {
            if (this.nb.rhi == 1) {
                iFxn = this.syt.hxh();
            } else {
                iFxn = this.syt.fxn();
            }
            if (this.ebt != null) {
                try {
                    int iUc = this.syt.uc();
                    if (iUc == 7 || iUc == 8) {
                        View viewKq = wee.kq(this.ebt, (Class<? extends View>) syt.class);
                        if (viewKq != null) {
                            View viewFindViewById = viewKq.findViewById(mxq.suf);
                            View viewFindViewById2 = viewKq.findViewById(mxq.czb);
                            View viewFindViewById3 = viewKq.findViewById(mxq.xo);
                            rhi rhiVar = this.ha;
                            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                            rhiVar.kq(viewFindViewById2, friendlyObstructionPurpose);
                            this.ha.kq(viewFindViewById, friendlyObstructionPurpose);
                            this.ha.kq(viewFindViewById3, friendlyObstructionPurpose);
                            if (this.rz) {
                                View viewKq2 = wee.kq(this.ebt, (Class<? extends View>) com.bytedance.sdk.openadsdk.core.ubx.oq.rhi.kq.class);
                                if (viewKq2 instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.rhi.kq) {
                                    this.ha.kq(((com.bytedance.sdk.openadsdk.core.ubx.oq.rhi.kq) viewKq2).getMarkView(), friendlyObstructionPurpose);
                                }
                            }
                        }
                        Iterator<View> it = wee.kq(this.ebt, 1).iterator();
                        while (it.hasNext()) {
                            this.ha.kq(it.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    } else if (iUc == 3) {
                        Iterator<View> it2 = wee.kq(this.ebt, 2).iterator();
                        while (it2.hasNext()) {
                            this.ha.kq(it2.next(), FriendlyObstructionPurpose.OTHER);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            this.ha.kq(iFxn > 0, iFxn / 1000.0f);
        }
        zfx();
        if (bobVar.nn() > 0) {
            long jNn = bobVar.nn();
            this.dgq = jNn;
            this.nn = Math.max(this.nn, jNn);
        }
        if (this.dgq == this.wf) {
            this.dgq = 0L;
        }
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
            this.rjo.rjo();
            this.rjo.bob(bobVar.syt(), bobVar.dgq());
            this.rjo.bob(this.ebt);
        }
        bob bobVar2 = new bob();
        this.rhi = bobVar2;
        bobVar2.kq(this.wol);
        wcx();
        this.tvh = 0L;
        wbn();
        return true;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(boolean z2, int i) {
        fou();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(float f, float f2) {
        ViewGroup viewGroup;
        try {
            if (wol() != null && this.rhi != null && (viewGroup = this.ebt) != null) {
                float width = viewGroup.getWidth();
                float f3 = f / (width * 1.0f);
                float height = this.ebt.getHeight();
                if (f3 <= f2 / (1.0f * height)) {
                    width = f * (height / f2);
                } else {
                    height = f2 * (width / f);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) width, (int) height);
                layoutParams.addRule(13);
                if (wol() instanceof TextureView) {
                    ((TextureView) wol()).setLayoutParams(layoutParams);
                } else if (wol() instanceof SurfaceView) {
                    ((SurfaceView) wol()).setLayoutParams(layoutParams);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq(this.kq, "changeVideoSizeSupportInteraction error", th);
        }
    }

    private void kq(float f, float f2, float f3, float f4, boolean z2) {
        RelativeLayout.LayoutParams layoutParams;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            try {
                f3 = this.syt.job().bob();
                f4 = this.syt.job().oq();
            } catch (Throwable unused) {
                return;
            }
        }
        if (f4 > 0.0f && f3 > 0.0f) {
            if (z2) {
                if (f3 < f4) {
                    return;
                }
                layoutParams = new RelativeLayout.LayoutParams((int) f, (int) ((f4 * f) / f3));
            } else if (f3 > f4) {
                return;
            } else {
                layoutParams = new RelativeLayout.LayoutParams((int) ((f3 * f2) / f4), (int) f2);
            }
            layoutParams.addRule(13);
            if (wol() != null) {
                if (wol() instanceof TextureView) {
                    ((TextureView) wol()).setLayoutParams(layoutParams);
                } else if (wol() instanceof SurfaceView) {
                    ((SurfaceView) wol()).setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.ebt.getLayoutParams();
                if (!com.bytedance.sdk.component.adexpress.fou.oq.kq(sns.kq()) || this.ebt.getHeight() <= 0 || layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
                this.ebt.setLayoutParams(layoutParams2);
            }
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        bob bobVar = this.rhi;
        if (bobVar == null) {
            return;
        }
        if (bobVar.rhi()) {
            oq();
            this.rjo.oq(true, false);
            this.rjo.rhi();
            return;
        }
        if (!this.rhi.rjo()) {
            com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar = this.rjo;
            if (csiVar != null) {
                csiVar.bob(this.ebt);
            }
            csi(this.dgq);
            com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar2 = this.rjo;
            if (csiVar2 != null) {
                csiVar2.oq(false, false);
                return;
            }
            return;
        }
        bob();
        com.bytedance.sdk.openadsdk.core.wki.oq.csi csiVar3 = this.rjo;
        if (csiVar3 != null) {
            csiVar3.oq(false, false);
        }
    }

    public void kq(InterfaceC0086kq interfaceC0086kq) {
        this.oxe = interfaceC0086kq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq() {
        if (this.rhi != null) {
            tvh();
            this.rhi.dgq();
        }
    }
}
