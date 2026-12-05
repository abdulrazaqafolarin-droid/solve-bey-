package com.bytedance.sdk.openadsdk.core.wki.oq;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.utils.dgq;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.dgq.nb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.rjo;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends com.bytedance.sdk.openadsdk.core.wki.kq.kq {
    private final String bss;
    private final Runnable ea;
    private int jq;
    private WeakReference<kq> ls;
    private long nz;
    private rjo oxe;
    private int pfu;
    private final com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq pms;
    private final ibd.kq qip;
    private int rz;
    private WeakReference<com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou> syw;
    private final boolean tvh;
    private boolean wbn;
    private final boolean wee;
    private final boolean wol;
    private boolean xk;
    private int xp;
    private oq ye;
    private int ysx;
    private long yyl;

    public interface kq {
        void kq(int i);

        void rhi();
    }

    public bob(Context context, ViewGroup viewGroup, uml umlVar, String str, boolean z2, boolean z3, boolean z4, rjo rjoVar) {
        super(context, umlVar, viewGroup);
        this.nz = 0L;
        this.yyl = 0L;
        this.wbn = true;
        this.rz = 0;
        this.pfu = 0;
        this.pms = new com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1
            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void csi(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt.ovs();
                if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    fouVarKq.bob(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq);
                }
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(1);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void fou(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt.ovs();
                if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    fouVarKq.oq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq);
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 3);
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(0);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 5);
                            com.bytedance.sdk.openadsdk.ou.kq.bob.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 5);
                            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(9);
                            }
                        } catch (Exception unused) {
                        }
                        bob.this.wee();
                    }
                });
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt.ovs();
                if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
                    return;
                }
                fouVarKq.fou(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void oq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.removeCallbacks(bob.this.ea);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (bob.this.syw != null && bob.this.syw.get() != null) {
                            bob.this.syw.get();
                        }
                        if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                        }
                    }
                });
                if (bob.this.wol) {
                    return;
                }
                bob bobVar = bob.this;
                bobVar.kq(bobVar.oxe);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, long j) {
                if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).mq.get()) {
                    bob.this.rs();
                }
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ou = false;
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.removeCallbacks(bob.this.ea);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                        }
                        if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).nze || bob.this.ls == null || bob.this.ls.get() == null) {
                            return;
                        }
                        ((kq) bob.this.ls.get()).rhi();
                    }
                });
                bob.this.xn();
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 0);
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.bob();
                }
                bob bobVar = bob.this;
                bobVar.kq(bobVar.oxe);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, final com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar2) {
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                if (uml.rhi(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt)) {
                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.5
                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar3 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                            try {
                                kqVar3.oq("video_player");
                                kqVar3.fou(wol.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt));
                                kqVar3.kq(BuildConfig.VERSION_NAME);
                            } catch (Throwable unused) {
                            }
                            return kqVar3;
                        }
                    });
                }
                String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                kqVar2.kq();
                kqVar2.oq();
                kqVar2.bob();
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.6
                    @Override // java.lang.Runnable
                    public void run() {
                        int iKq = kqVar2.kq();
                        int iOq = kqVar2.oq();
                        if (!bob.this.ibd() || iOq == -1004) {
                            if (bob.this.fou(iKq, iOq)) {
                                String unused2 = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.kq2(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, (WeakReference<Context>) null, false);
                                bob.this.oq(true);
                                bob.this.csi();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                            }
                            if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rs != null) {
                                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rs.oq(bob.this.yyl, com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).wf));
                            }
                            if (bob.this.syw == null || bob.this.syw.get() == null || bob.this.ibd()) {
                                return;
                            }
                            ((com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou) bob.this.syw.get()).kq(iKq, iOq);
                        }
                    }
                });
                bob.this.kq(kqVar2);
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt.ovs();
                if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    fouVarKq.kq(com.bytedance.sdk.openadsdk.core.vvw.kq.kq.GENERAL_LINEAR_AD_ERROR);
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 6);
                com.bytedance.sdk.openadsdk.ou.kq.bob.oq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt);
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(14);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void bob(com.bykv.vk.openvk.kq.kq.kq.kq kqVar) {
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, boolean z5) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                        }
                    }
                });
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2) {
                dgq.kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.8
                    @Override // java.lang.Runnable
                    public void run() {
                        bob.this.wbn();
                    }
                });
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i, int i2, int i3) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ou = true;
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.9
                    @Override // java.lang.Runnable
                    public void run() {
                        if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.sns();
                            ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.postDelayed(bob.this.ea, 8000L);
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 2);
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(4);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, int i) {
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ou = false;
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.removeCallbacks(bob.this.ea);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.10
                    @Override // java.lang.Runnable
                    public void run() {
                        ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                    }
                });
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, 0);
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).ha.kq(5);
                }
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.kq.InterfaceC0006kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.kq kqVar, final long j, final long j2) {
                if (Math.abs(j - ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq) < 50) {
                    return;
                }
                if (!((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).mq.get()) {
                    bob.this.rs();
                }
                bob bobVar = bob.this;
                bobVar.kq(bobVar.oxe);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        bob.this.kq(j, j2);
                        bob.this.oq(j, j2);
                    }
                });
            }
        };
        this.xp = 0;
        this.ea = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.4
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo != null) {
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.kq2(((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).syt, (WeakReference<Context>) null, false);
                    ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.oq();
                    bob.this.oq(true);
                    String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                }
            }
        };
        this.qip = new ibd.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.6
            @Override // com.bytedance.sdk.component.utils.ibd.kq
            @WorkerThread
            public void kq(Context context2, Intent intent, boolean z5, final int i) {
                nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        bob.this.rhi(i);
                    }
                });
            }
        };
        this.xk = false;
        this.ysx = wcx.bob(context);
        kq(z2);
        this.bss = str;
        try {
            this.rz = viewGroup.getWidth();
            this.pfu = viewGroup.getHeight();
        } catch (Throwable unused) {
        }
        kq(context);
        this.wol = true;
        this.wee = z3;
        this.tvh = z4;
        if (rjoVar != null) {
            this.oxe = rjoVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fou(int i, int i2) {
        boolean z2 = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            return true;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bykv.vk.openvk.kq.kq.kq.rhi.oq syw() {
        csi csiVar;
        if (this.ubx.getResources().getConfiguration().orientation != 1 || (csiVar = this.rjo) == null) {
            return null;
        }
        return csiVar.wki();
    }

    private void tvh() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            if (!bobVar.rjo()) {
                this.rhi.kq(false, this.dgq, this.mxq);
            } else if (this.wki) {
                fax();
            } else {
                oq(this.xn);
            }
        }
        if (this.fax.get()) {
            ha();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wbn() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar;
        int i;
        int i2;
        try {
            if (syw() != null && (bobVar = this.rhi) != null && this.ebt != null) {
                int iFou = bobVar.fou();
                int iCsi = this.rhi.csi();
                final int width = this.ebt.getWidth();
                final int height = this.ebt.getHeight();
                if (width > 0 && height > 0 && iCsi > 0 && iFou > 0) {
                    if (iFou == iCsi) {
                        i2 = width > height ? height : width;
                        i = i2;
                    } else if (iFou > iCsi) {
                        i2 = (int) ((((double) width) * 1.0d) / ((double) ((iFou * 1.0f) / iCsi)));
                        i = width;
                    } else {
                        i = (int) ((((double) height) * 1.0d) / ((double) ((iCsi * 1.0f) / iFou)));
                        i2 = height;
                    }
                    if (i2 <= height && i2 > 0) {
                        height = i2;
                    }
                    if (i <= width && i > 0) {
                        width = i;
                    }
                    this.bob.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.5
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
                                layoutParams.addRule(13);
                                if (bob.this.syw() instanceof TextureView) {
                                    ((TextureView) bob.this.syw()).setLayoutParams(layoutParams);
                                    String unused = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                                } else if (bob.this.syw() instanceof SurfaceView) {
                                    ((SurfaceView) bob.this.syw()).setLayoutParams(layoutParams);
                                    String unused2 = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                                }
                            } catch (Throwable unused3) {
                                String unused4 = ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).kq;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            Objects.toString(this.ubx);
            Objects.toString(syw());
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wee() {
        this.xp++;
        csi csiVar = this.rjo;
        if (csiVar == null) {
            return;
        }
        csiVar.oq();
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = this.rs;
        if (kqVar != null) {
            kqVar.kq(this.yyl, com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(this.dgq, this.wf));
        }
        this.yyl = System.currentTimeMillis() - this.nz;
        if (this.wbn) {
            this.rjo.kq2(this.syt, (WeakReference<Context>) null, true);
        }
        if (!this.jhe) {
            this.jhe = true;
            long j = this.wf;
            oq(j, j);
            long j2 = this.wf;
            this.dgq = j2;
            this.nn = j2;
            oq(this.oxe);
        }
        if (!this.nze && this.gm) {
            csi(this.rjo, null);
        }
        this.suf = true;
    }

    public int bss() {
        return this.jq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void csi() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.vvw();
            this.rhi = null;
        }
        if (this.wbn) {
            if ("embeded_ad".equals(this.bss)) {
                this.rjo.fax();
            } else {
                this.rjo.kq2(this.syt, (WeakReference<Context>) null, true);
            }
            this.bob.removeCallbacksAndMessages(null);
            this.vvw.clear();
            if (this.nze) {
                nz();
            }
        }
    }

    public void mxq() {
        if (this.xk || !this.uml) {
            return;
        }
        Context applicationContext = sns.kq().getApplicationContext();
        this.xk = true;
        ibd.kq(this.qip, applicationContext);
    }

    public void nz() {
        if (this.xk && this.uml) {
            this.xk = false;
            ibd.kq(this.qip);
        }
    }

    public void rhi(boolean z2) {
        this.wbn = z2;
    }

    public void rjo(boolean z2) {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
        }
        csi csiVar2 = this.rjo;
        if (csiVar2 != null && z2) {
            csiVar2.wcx();
        }
        tvh();
    }

    public void wol() {
        if (this.rhi != null) {
            oq(false);
            zfx();
            this.fax.set(false);
            this.jhe = false;
            kq(this.oxe);
            this.rhi.dgq();
        }
    }

    public void yyl() {
        com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.kq(13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rhi(int i) {
        csi(i);
        if (i == 4) {
            this.sns = false;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void fou() {
        kq(true, 3);
    }

    private void bob(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        bobVar.fou(0);
        this.rhi.kq(bobVar);
        this.nz = System.currentTimeMillis();
        this.rjo.bob(8);
        this.rjo.bob(0);
        kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.3
            @Override // java.lang.Runnable
            public void run() {
                if (((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rhi == null) {
                    return;
                }
                bob.this.nz = System.currentTimeMillis();
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rjo.fou(0);
                ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).rhi.kq(true, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).dgq, ((com.bytedance.sdk.openadsdk.core.wki.kq.kq) bob.this).mxq);
            }
        });
        if (this.nze) {
            mxq();
        }
    }

    public void fou(int i) {
        this.jq = i;
    }

    public void oq(int i, int i2) {
        kq(i, i2);
        csi csiVar = this.rjo;
        if (csiVar == null || i <= 0 || i2 <= 0) {
            return;
        }
        csiVar.bob(i, i2);
        this.rjo.kq(i, i2);
        wbn();
    }

    public void kq(final rhi.kq kqVar) {
        csi csiVar;
        if (!this.nze || (csiVar = this.rjo) == null) {
            return;
        }
        csiVar.kq(new rhi.kq() { // from class: com.bytedance.sdk.openadsdk.core.wki.oq.bob.2
            @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.kq
            public void kq(View view, int i) {
                rhi.kq kqVar2 = kqVar;
                if (kqVar2 != null) {
                    kqVar2.kq(view, i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(long j, long j2) {
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        this.syt.fou(j);
        this.dgq = j;
        this.wf = j2;
        this.rjo.kq(j, j2);
        this.rjo.kq(com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(j, j2));
        try {
            com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = this.rs;
            if (kqVar != null) {
                kqVar.kq(j, j2);
            }
        } catch (Throwable th) {
            fax.kq(this.kq, "onProgressUpdate error: ", th);
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.syt.ovs();
        if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.kq(j, j2, this.ha);
    }

    public void kq(PAGNativeAd pAGNativeAd) {
        csi csiVar;
        if (!this.nze || (csiVar = this.rjo) == null) {
            return;
        }
        csiVar.kq(pAGNativeAd);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void bob() {
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
        }
        csi csiVar2 = this.rjo;
        if (csiVar2 != null) {
            csiVar2.wcx();
        }
        tvh();
    }

    private void csi(int i) {
        if (this.ysx == i) {
            return;
        }
        this.ysx = i;
        if (i != 4 && i != 0) {
            this.wcx = false;
        }
        if (!this.wcx && !wki() && this.wee) {
            bob(2, i);
        }
        WeakReference<kq> weakReference = this.ls;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.ls.get().kq(this.ysx);
    }

    public void kq(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return;
        }
        this.rz = i;
        this.pfu = i2;
    }

    public void kq(oq oqVar) {
        this.ye = oqVar;
    }

    private void kq(Context context) {
        ViewGroup bobVar;
        if (this.nze) {
            bobVar = new com.bytedance.sdk.openadsdk.nze.fou(context);
        } else {
            bobVar = new com.bytedance.sdk.openadsdk.nze.bob(context);
        }
        ViewGroup viewGroup = bobVar;
        if (this.nze) {
            this.rjo = new csi(context, viewGroup, true, 17, this.syt, this, jhe());
        } else {
            this.rjo = new fou(context, viewGroup, true, 17, this.syt, this, false);
        }
        this.rjo.kq(this);
    }

    private boolean bob(int i, int i2) {
        if (i2 == 0) {
            oq();
            this.sns = true;
            csi csiVar = this.rjo;
            if (csiVar != null) {
                csiVar.kq2(this.syt, (WeakReference<Context>) null, false);
            }
        }
        if (i2 != 4 && i2 != 0) {
            csi csiVar2 = this.rjo;
            if (csiVar2 != null) {
                csiVar2.kq();
            }
            oq();
            this.sns = true;
            this.wcx = false;
            csi csiVar3 = this.rjo;
            if (csiVar3 != null) {
                return csiVar3.kq(i, this.syt.job(), this.tvh);
            }
        } else if (i2 == 4) {
            this.sns = false;
            csi csiVar4 = this.rjo;
            if (csiVar4 != null) {
                csiVar4.nze();
            }
        }
        return true;
    }

    public com.bytedance.sdk.openadsdk.core.vvw.rhi kq(View view, List<Pair<View, FriendlyObstructionPurpose>> list) {
        if (!this.syt.bbl()) {
            return null;
        }
        if (this.ha == null) {
            this.ha = com.bytedance.sdk.openadsdk.core.vvw.rhi.kq();
        }
        this.ha.kq(view, this.syt);
        if (list != null && list.size() > 0) {
            for (Pair<View, FriendlyObstructionPurpose> pair : list) {
                if (pair != null) {
                    Object obj = pair.second;
                    this.ha.kq((View) pair.first, obj == null ? FriendlyObstructionPurpose.OTHER : (FriendlyObstructionPurpose) obj);
                }
            }
        }
        return this.ha;
    }

    public void bob(int i) {
        csi(i);
        if (i == 4) {
            this.sns = false;
            bob();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.kq.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.fou fouVar) {
        this.syw = new WeakReference<>(fouVar);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq() {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.dgq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.kq.kq, com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        super.kq(bobVar);
        if (this.rhi != null) {
            ApmHelper.reportCustomError("", "twice playVideoUrl", new IllegalStateException());
            return true;
        }
        if (TextUtils.isEmpty(bobVar.mxq())) {
            return false;
        }
        oq(false);
        bobVar.mxq();
        bobVar.oq(com.bytedance.sdk.openadsdk.jhe.kq.kq("player_force_raw_url", 0) == 1);
        int i = this.jq + 1;
        this.jq = i;
        bobVar.csi = i;
        oq(bobVar);
        zfx();
        com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.kq(false, 0.0f);
        }
        if (!nb.oq(this.bss) || this.dgq <= 0) {
            this.dgq = bobVar.nn();
        }
        if (nb.oq(this.bss) && this.dgq == this.wf) {
            this.dgq = 0L;
        }
        if (bobVar.nn() <= 0) {
            this.jhe = false;
            this.fax.set(false);
        } else {
            long jNn = bobVar.nn();
            this.dgq = jNn;
            this.nn = Math.max(this.nn, jNn);
        }
        csi csiVar = this.rjo;
        if (csiVar != null) {
            csiVar.kq();
            if (this.xp == 0) {
                this.rjo.rjo();
            }
            this.rjo.bob(bobVar.syt(), bobVar.dgq());
            this.rjo.bob(this.ebt);
            this.rjo.kq(bobVar.syt(), bobVar.dgq());
        }
        if (this.rhi == null) {
            com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.wki.fou.bob();
            this.rhi = bobVar2;
            bobVar2.kq(this.pms);
        }
        wcx();
        this.yyl = 0L;
        try {
            bob(bobVar);
            return true;
        } catch (Exception e) {
            kq(new com.bykv.vk.openvk.kq.kq.kq.bob.kq(-10, 0, e.getMessage()));
            fax.bob(this.kq, "[video] invoke NativeVideoController#playVideo cause exception :".concat(String.valueOf(e)));
            return false;
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(boolean z2, int i) {
        if (!this.jhe && this.fax.get()) {
            if (z2) {
                kq(i, false);
                this.jhe = false;
            } else {
                fgm();
            }
        }
        csi();
        com.bytedance.sdk.openadsdk.core.vvw.rhi rhiVar = this.ha;
        if (rhiVar != null) {
            rhiVar.fou();
        }
    }

    public final void kq(int i, boolean z2) {
        if (z2 || this.ktb) {
            if (z2) {
                this.ktb = false;
            }
            if (this.jhe || !this.fax.get()) {
                return;
            }
            nze.kq kqVar = new nze.kq();
            kqVar.oq(rhi());
            kqVar.fou(dgq());
            kqVar.bob(rjo());
            kqVar.bob(i);
            kqVar.fou(syt());
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.rjo, kqVar, this.oxe);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view) {
        com.bytedance.sdk.openadsdk.core.wki.fou.bob bobVar = this.rhi;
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
            csi csiVar = this.rjo;
            if (csiVar != null) {
                csiVar.bob(this.ebt);
            }
            csi(this.dgq);
            csi csiVar2 = this.rjo;
            if (csiVar2 != null) {
                csiVar2.oq(false, false);
                return;
            }
            return;
        }
        rjo(false);
        csi csiVar3 = this.rjo;
        if (csiVar3 != null) {
            csiVar3.oq(false, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.kq.kq
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.oq oqVar, View view, boolean z2) {
        bob(!this.gm);
        if (this.ubx instanceof Activity) {
            csi csiVar = this.rjo;
            if (csiVar != null) {
                csiVar.oq(this.ebt);
                this.rjo.bob(false);
            }
            kq(1);
            WeakReference<com.bykv.vk.openvk.kq.kq.kq.fou.bob.oq> weakReference = this.ibd;
            com.bykv.vk.openvk.kq.kq.kq.fou.bob.oq oqVar2 = weakReference != null ? weakReference.get() : null;
            if (oqVar2 != null) {
                oqVar2.kq(this.gm);
            }
        }
    }

    public void kq(kq kqVar) {
        this.ls = new WeakReference<>(kqVar);
    }
}
