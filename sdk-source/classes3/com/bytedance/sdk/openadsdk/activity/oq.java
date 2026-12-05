package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.kq.ubx;
import com.bytedance.sdk.openadsdk.component.reward.mxq;
import com.bytedance.sdk.openadsdk.component.reward.sns;
import com.bytedance.sdk.openadsdk.component.reward.vvw;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.nb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.fou.nn;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private static com.bytedance.sdk.openadsdk.kq.bob.oq bob;
    private static com.bytedance.sdk.openadsdk.kq.csi.kq oq;
    private final boolean dgq;
    private boolean fax;
    private final uml fou;
    private boolean gm;
    public vvw kq;
    private final boolean mq;
    private boolean mxq;
    private final boolean nn;
    private Bundle nze;
    private final com.bytedance.sdk.openadsdk.wki.dgq rhi;
    private com.bytedance.sdk.openadsdk.kq.csi.kq rjo;
    private Runnable sns;
    private int suf;
    private com.bytedance.sdk.openadsdk.kq.bob.oq syt;
    private com.bytedance.sdk.openadsdk.activity.bob ubx;
    private final boolean vvw;
    private Activity wki;
    private final Bundle csi = new Bundle();
    private final ubx.oq wcx = new ubx.oq();
    private final boolean jhe = com.bytedance.sdk.openadsdk.jhe.kq.nn();

    public static class bob implements Runnable {
        private final uml kq;

        public bob(uml umlVar) {
            this.kq = umlVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.kq.fhf()) {
                return;
            }
            if (this.kq.aa()) {
                if (com.bytedance.sdk.openadsdk.utils.oq.oq()) {
                    sns.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.kq.clh());
                    return;
                } else {
                    mxq.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.kq.clh());
                    return;
                }
            }
            if (com.bytedance.sdk.openadsdk.utils.oq.oq()) {
                com.bytedance.sdk.openadsdk.component.reward.rjo.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.kq.clh());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.rhi.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.kq.clh());
            }
        }
    }

    public static class csi {
        public final com.bytedance.sdk.openadsdk.component.reward.kq.kq bob;
        public boolean csi;
        public boolean fou;
        public final Bundle kq = new Bundle();
        public final int oq;

        public csi(int i, com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
            this.oq = i;
            this.bob = kqVar;
        }

        public String toString() {
            return super.toString();
        }
    }

    public static class fou extends AbstractC0052oq {
        private final int nn;
        private int ubx;
        private boolean vvw;

        public fou(oq oqVar, uml umlVar, com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar) {
            super(oqVar, umlVar, bobVar);
            if (umlVar == null) {
                this.nn = 100;
            } else if (umlVar.rhg() >= 0) {
                this.nn = Math.min(100, umlVar.rhg());
            } else {
                this.nn = com.bytedance.sdk.openadsdk.core.sns.fou().ebt(String.valueOf(umlVar.tt())).rhi;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.oq.AbstractC0052oq, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.vvw && this.fou <= this.ubx) {
                this.vvw = true;
                syt sytVarUbx = this.kq.ubx();
                if (sytVarUbx != null) {
                    sytVarUbx.oxe();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.oq.AbstractC0052oq
        public int kq(uml umlVar) {
            if (umlVar != null) {
                return umlVar.dm();
            }
            return 30;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.oq.AbstractC0052oq
        public void kq(int i, uml umlVar) {
            boolean z2 = this.rhi == 0;
            int i2 = this.fou;
            super.kq(i, umlVar);
            if (!z2) {
                if (this.bob < i2) {
                    this.ubx = (int) ((1.0f - (this.nn / 100.0f)) * this.fou);
                    return;
                }
                return;
            }
            if (this.rhi == 1) {
                this.ubx = 3;
            } else {
                this.ubx = (int) ((1.0f - (this.nn / 100.0f)) * this.bob);
            }
            vvw vvwVar = this.kq.kq;
            if (vvwVar != null) {
                vvwVar.kq(this.fou);
            }
        }
    }

    public static class kq extends AbstractC0052oq {
        public kq(oq oqVar, uml umlVar, com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar) {
            super(oqVar, umlVar, bobVar);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.oq.AbstractC0052oq
        public int kq(uml umlVar) {
            if (umlVar != null) {
                return umlVar.wx();
            }
            return 5;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.oq$oq, reason: collision with other inner class name */
    public static abstract class AbstractC0052oq implements Handler.Callback {
        protected float bob;
        private int bss;
        protected int csi;
        private boolean ebt;
        private int fax;
        private int fgm;
        protected int fou;
        private boolean ha;
        private boolean ibd;
        private int jhe;
        protected final oq kq;
        private int ktb;
        private boolean ls;
        private int mq;
        private boolean mxq;
        private int nb;
        private boolean nz;
        private boolean nze;
        protected uml oq;
        private int ou;
        protected int rhi;
        private int rs;
        private boolean sns;
        private boolean suf;
        private boolean syw;
        private int tvh;
        private final com.bytedance.sdk.openadsdk.component.reward.top.bob ubx;
        private int uml;
        private final Context vvw;
        private boolean wbn;
        private float wcx;
        private int wee;
        private int wf;
        private boolean wol;
        private int xn;
        private boolean yyl;
        private final Handler nn = new Handler(Looper.getMainLooper(), this);
        private final int wki = 1000;
        protected int rjo = -1;
        private int gm = 1000;
        private boolean zfx = false;
        boolean syt = false;
        public int dgq = -1;

        public AbstractC0052oq(oq oqVar, uml umlVar, com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar) {
            this.kq = oqVar;
            this.oq = umlVar;
            this.ubx = bobVar;
            this.vvw = bobVar.getContext();
            this.fou = kq(umlVar);
        }

        private void csi(int i) {
            if (this.ls && i == 4) {
                this.rhi = i;
                kq(i, 1000);
            }
        }

        private void fou(int i) {
            if (this.rjo > 0 && this.sns && i == 3) {
                this.rhi = i;
                kq(i, 1000);
            }
        }

        private void nn() {
            int i = this.rjo;
            if (i > 0) {
                this.rjo = i - 1;
            }
            if (this.rjo == 0 && this.sns) {
                this.sns = false;
                oq oqVar = this.kq;
                if (oqVar == null || oqVar.ubx() == null) {
                    return;
                }
                syt sytVarUbx = this.kq.ubx();
                if (sytVarUbx instanceof com.bytedance.sdk.openadsdk.activity.csi) {
                    ((com.bytedance.sdk.openadsdk.activity.csi) sytVarUbx).mq();
                }
            }
        }

        private void suf() {
            syt sytVarUbx;
            this.syw = true;
            this.wf = 0;
            oq oqVar = this.kq;
            if (oqVar == null || (sytVarUbx = oqVar.ubx()) == null || sytVarUbx.ysx()) {
                return;
            }
            vvw();
        }

        private void ubx() {
            if (this.kq.gm()) {
                this.ubx.showSkipButton();
                this.nze = true;
            } else {
                this.mxq = true;
                this.ubx.showCloseButton();
            }
            this.ubx.setShowPlayableNextAd(false, this.oq);
        }

        private void vvw() {
            com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
            if (this.ha || this.nze || this.mxq || (bobVar = this.ubx) == null) {
                return;
            }
            bobVar.setShowEndCardNextAd(true, this.oq);
        }

        private void wki() {
            int i = this.wf;
            int i2 = this.bss;
            boolean z2 = this.syw;
            int i3 = this.tvh;
            int i4 = this.wee;
            if (i < i2 || z2) {
                return;
            }
            if (i3 >= i4) {
                this.wbn = false;
            } else {
                this.tvh = i3 + 1;
                suf();
            }
        }

        public void bob() {
            this.nn.removeMessages(this.rhi);
        }

        public void dgq() {
            if (this.wbn) {
                this.syw = true;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i = message.what;
            if (i == 1 || i == 2) {
                kq(message);
            } else if (i == 3) {
                if (this.rjo > 0) {
                    nn();
                    if (this.rjo >= 0) {
                        kq(message.what, 1000);
                    }
                }
            } else if (i == 4) {
                if (this.ls) {
                    csi();
                    if (this.ls && !this.ha) {
                        kq(message.what, 1000);
                    }
                }
            } else if (i == 5 && this.wbn) {
                rjo();
                if (this.wbn && !this.ha) {
                    kq(message.what, 1000);
                }
            }
            return true;
        }

        public int kq() {
            return this.fou;
        }

        public abstract int kq(uml umlVar);

        public void oq() {
            this.ls = false;
            this.wbn = false;
            this.syt = false;
            this.fgm = 0;
            this.dgq = -1;
            this.syw = false;
            this.wee = 0;
            this.wf = 0;
            this.ktb = 0;
            this.ebt = false;
            this.tvh = 0;
            this.zfx = false;
            com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.ubx;
            if (bobVar != null) {
                bobVar.setShowPlayableNextAd(false, this.oq);
            }
        }

        public void rhi() {
            this.ibd = true;
        }

        public void rjo() {
            if (this.ibd && this.wbn && !this.ha) {
                int i = this.ktb;
                int i2 = this.wf;
                boolean z2 = this.ebt;
                int i3 = i + 1;
                this.ktb = i3;
                this.wf = i2 + 1;
                if (z2 && i3 >= this.xn) {
                    vvw();
                }
                if (this.yyl || this.nz) {
                    wki();
                }
            }
        }

        public void syt() {
            if (this.wbn) {
                vvw();
                this.syw = false;
            }
        }

        public void bob(int i) {
            this.rjo = i;
            if (i > 0) {
                this.sns = true;
                if (this.fou <= 0 || this.nze) {
                    fou(3);
                }
            }
        }

        public void kq(boolean z2) {
            this.ebt = z2;
            this.wf = 0;
            if (z2) {
                int i = this.uml;
                int i2 = this.mq;
                this.fax = i - i2;
                this.ou = i2;
                this.nb = i;
            }
        }

        public void csi() {
            if (this.ibd && this.ls) {
                if (this.mxq) {
                    this.ls = false;
                }
                if (this.ha) {
                    return;
                }
                int i = this.rs;
                boolean z2 = this.ebt;
                int i2 = i + 1;
                this.rs = i2;
                if (z2) {
                    this.nb = this.uml;
                } else {
                    this.nb = this.fax + this.mq;
                }
                if (i2 >= this.fax) {
                    if (!this.syt) {
                        this.fgm++;
                        this.syt = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("click_countdown_remaining", this.fou);
                            jSONObject.put("hint_sequence", this.fgm);
                            com.bytedance.sdk.openadsdk.fou.bob.fou(this.oq, this.kq.ubx().d_(), jSONObject);
                        } catch (Throwable unused) {
                        }
                    }
                    com.bytedance.sdk.openadsdk.activity.bob bobVar = this.kq.ubx;
                    int i3 = this.ou;
                    this.ou = i3 - 1;
                    bobVar.kq(i3, this.fou);
                } else {
                    this.syt = false;
                    this.kq.ubx.kq(-1, this.fou);
                }
                if (this.ebt && this.rs >= this.jhe) {
                    boolean z3 = this.nze;
                    boolean z4 = this.mxq;
                    if (!z3 && !z4) {
                        this.ubx.setShowPlayableNextAd(true, this.oq);
                    }
                }
                if (this.rs < this.nb || this.kq.ubx() == null) {
                    return;
                }
                syt sytVarUbx = this.kq.ubx();
                if (sytVarUbx instanceof com.bytedance.sdk.openadsdk.activity.csi) {
                    this.nn.removeMessages(4);
                    ((com.bytedance.sdk.openadsdk.activity.csi) sytVarUbx).mq();
                }
            }
        }

        public void fou() {
            if (this.nze || this.mxq) {
                return;
            }
            kq(-1);
            this.zfx = true;
            com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.ubx;
            if (bobVar != null) {
                bobVar.setCountDownFor1InN("", -1);
                this.ubx.setShowEndCardNextAd(true, this.oq);
            }
        }

        public void kq(int i) {
            int i2 = this.rhi;
            if (i != -1) {
                this.dgq = i;
            }
            this.nn.removeMessages(i2);
        }

        private void kq(@NonNull Message message) {
            int i = this.fou;
            if (i > 0) {
                int i2 = this.csi;
                int i3 = (int) ((((double) (i2 - i)) * 100.0d) / ((double) i2));
                com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.ubx;
                StringBuilder sb = new StringBuilder();
                int i4 = this.fou;
                this.fou = i4 - 1;
                sb.append(i4);
                sb.append("s");
                bobVar.setCountDownFor1InN(sb.toString(), i3);
                nn();
                csi();
                if (this.fou >= 0) {
                    kq(message.what, this.gm);
                }
                rjo();
                return;
            }
            fou(3);
            csi(4);
            kq(5, true);
            ubx();
        }

        public void oq(int i) {
            if (this.dgq != 2 || i == 1) {
                if (i != -1) {
                    this.dgq = i;
                }
                if (this.nn.hasMessages(this.rhi) || this.zfx) {
                    return;
                }
                oq oqVar = this.kq;
                if (oqVar == null || oqVar.ubx() == null || this.kq.ubx().ou() == null || !this.kq.ubx().ou().nn.get()) {
                    int i2 = this.fou;
                    boolean z2 = this.nze;
                    int i3 = this.rhi;
                    if (i3 == 1 || i3 == 2) {
                        if (i2 < 0 || z2 || this.mxq) {
                            return;
                        }
                        this.nn.sendEmptyMessageDelayed(i3, this.gm);
                        return;
                    }
                    if (i3 == 3) {
                        fou(3);
                    } else if (i3 == 4) {
                        csi(4);
                    } else if (i3 == 5) {
                        kq(5, true);
                    }
                }
            }
        }

        private void kq(int i, int i2) {
            if (this.zfx) {
                return;
            }
            this.nn.removeMessages(i);
            this.nn.sendEmptyMessageDelayed(i, i2);
        }

        private void kq(int i, boolean z2) {
            if (this.wbn && i == 5) {
                this.rhi = i;
                if (z2) {
                    kq(i, 1000);
                } else {
                    this.nn.sendEmptyMessage(i);
                }
            }
        }

        public void oq(boolean z2) {
            if (z2) {
                this.gm = (int) (1000.0f / this.wcx);
            } else {
                this.gm = 1000;
            }
        }

        public void kq(uml umlVar, boolean z2) {
            this.fax = ha.mq(umlVar);
            this.mq = ha.ou(umlVar);
            this.jhe = ha.ebt(umlVar);
            this.uml = ha.ibd(umlVar);
            this.ou = this.mq;
            this.ibd = false;
            this.ebt = false;
            this.rs = 0;
            this.ls = true;
            com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar = this.ubx;
            if (bobVar != null) {
                bobVar.setShowPlayableNextAd(false, umlVar);
            }
            this.ha = z2;
            if (this.fou <= 0 || this.nze) {
                csi(4);
            }
        }

        public void kq(int i, uml umlVar) {
            if (umlVar != null && umlVar.ygi() != null) {
                this.wcx = umlVar.ygi().kq();
                this.oq = umlVar;
            }
            int i2 = this.fou;
            boolean z2 = this.nze;
            boolean z3 = this.mxq;
            int i3 = this.rhi;
            if (z2 || z3) {
                return;
            }
            float f = i;
            this.bob = f;
            if (f <= i2) {
                this.rhi = 2;
                this.fou = (int) f;
            } else if (i3 == 0) {
                this.rhi = 1;
            }
            if (!this.suf) {
                this.csi = this.fou;
                this.suf = true;
            }
            int i4 = this.rhi;
            if (i3 == i4 && this.nn.hasMessages(i4)) {
                return;
            }
            this.nn.removeCallbacksAndMessages(null);
            this.nn.sendEmptyMessage(this.rhi);
        }

        public void kq(syt sytVar) {
            uml umlVar;
            nb nbVarKq;
            if (sytVar == null || (umlVar = sytVar.rhi) == null || (nbVarKq = umlVar.kq()) == null) {
                return;
            }
            this.xn = nbVarKq.bob();
            this.ha = sytVar.sns;
            this.wee = nbVarKq.kq();
            this.wol = sytVar.mxq;
            this.bss = nbVarKq.oq();
            this.nz = fax.rhi(sytVar.rhi);
            this.yyl = fax.csi(sytVar.rhi);
            this.wbn = true;
            if ((this.fou <= 0 || this.nze) && !this.nn.hasMessages(5)) {
                kq(5, false);
            }
        }
    }

    public oq(Activity activity, uml umlVar, boolean z2) {
        this.fou = umlVar;
        this.fax = z2;
        this.wki = activity;
        this.rhi = new com.bytedance.sdk.openadsdk.wki.dgq(activity.getApplicationContext());
        boolean zLs = umlVar.ls();
        this.dgq = zLs;
        this.nn = zLs && 39 == umlVar.ui();
        this.vvw = zLs && 40 == umlVar.ui();
        int iUi = umlVar.ui();
        if (iUi == 43 || iUi == 44) {
            this.ubx = new com.bytedance.sdk.openadsdk.activity.fou(this.wki, umlVar, this);
        } else {
            this.ubx = new dgq(this.wki, umlVar, this);
        }
        this.mq = com.bytedance.sdk.openadsdk.jhe.kq.kq("adapt_decor_size", 0) == 1;
        this.ubx.kq();
        ktb();
    }

    private void ktb() {
        if (this.fou.aa()) {
            this.kq = new vvw(new vvw.kq() { // from class: com.bytedance.sdk.openadsdk.activity.oq.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.vvw.kq
                public void kq() {
                    syt sytVarUbx;
                    if (oq.this.vvw().getBoolean("reward_verify", false) || oq.this.mxq() || oq.this.vvw().getBoolean("user_has_give_up_reward", false) || (sytVarUbx = oq.this.ubx()) == null) {
                        return;
                    }
                    sytVarUbx.fou(1);
                }
            });
        }
    }

    public boolean bob() {
        return this.jhe;
    }

    public boolean csi() {
        if (this.fou != null && this.dgq) {
            return this.nn || this.vvw;
        }
        return false;
    }

    public void dgq() {
        this.ubx.dgq();
    }

    public boolean ebt() {
        return this.gm;
    }

    public void fax() {
        this.fou.rjo(true);
        this.ubx.mxq();
    }

    public void fgm() {
        this.ubx.gm();
    }

    public boolean fou() {
        return this.vvw;
    }

    public boolean gm() {
        return this.ubx.fou();
    }

    public void ha() {
        this.ubx.wcx();
    }

    public List<uml> ibd() {
        return this.ubx.nze();
    }

    public boolean jhe() {
        return this.ubx.csi();
    }

    public com.bytedance.sdk.openadsdk.wki.dgq mq() {
        return this.rhi;
    }

    public boolean mxq() {
        return this.mxq;
    }

    public syt nb() {
        return this.ubx.wki();
    }

    public int nn() {
        return this.ubx.nn();
    }

    public void nze() {
        if (wcx()) {
            return;
        }
        fax();
        Objects.toString(this.rjo);
        Objects.toString(this.syt);
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.rjo;
        if (kqVar != null) {
            kqVar.kq();
        } else {
            com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.syt;
            if (oqVar != null) {
                oqVar.kq();
            } else {
                syt sytVarUbx = ubx();
                nn.kq(this.fou, "show", sytVarUbx != null ? sytVarUbx.wee() : 0);
            }
        }
        Runnable runnable = this.sns;
        if (runnable != null) {
            runnable.run();
            this.sns = null;
        }
    }

    public boolean ou() {
        return this.ubx instanceof com.bytedance.sdk.openadsdk.activity.fou;
    }

    public boolean rhi() {
        return this.dgq;
    }

    public void rjo() {
        Activity activity = this.wki;
        if (activity != null) {
            activity.finish();
        }
    }

    public void rs() {
        this.ubx.sns();
    }

    public void sns() {
        this.mxq = true;
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.bob();
        }
    }

    public void suf() {
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.rjo;
        if (kqVar != null) {
            kqVar.oq();
            return;
        }
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.syt;
        if (oqVar != null) {
            oqVar.oq();
        } else {
            syt sytVarUbx = ubx();
            nn.kq(this.fou, "close", sytVarUbx != null ? sytVarUbx.wee() : 0);
        }
    }

    public Activity syt() {
        com.bytedance.sdk.openadsdk.activity.bob bobVar = this.ubx;
        return bobVar == null ? this.wki : bobVar.kq;
    }

    public syt ubx() {
        return this.ubx.ubx();
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.bob uml() {
        return this.ubx.vvw();
    }

    public Bundle vvw() {
        return this.csi;
    }

    public boolean wcx() {
        return this.fou.bss();
    }

    public void wki() {
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.rjo;
        if (kqVar != null) {
            kqVar.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.syt;
        if (oqVar != null) {
            oqVar.onAdClicked();
        }
    }

    public int zfx() {
        return this.ubx.syt();
    }

    public void bob(TTAdActivity tTAdActivity) {
        this.suf = 4;
        this.ubx.bob();
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.kq();
        }
    }

    public void fou(TTAdActivity tTAdActivity) {
        this.suf = 5;
        this.ubx.rjo();
    }

    public uml kq() {
        return this.fou;
    }

    public boolean oq() {
        return this.mq;
    }

    public boolean kq(uml umlVar) {
        return (umlVar == null || fax.wki(umlVar) || umlVar.vfe() || umlVar.oqf() == null || umlVar.oqf().fou() <= 0) ? false : true;
    }

    public void oq(TTAdActivity tTAdActivity) {
        this.suf = 3;
        this.ubx.oq();
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.oq();
        }
        this.wcx.kq(tTAdActivity, this.fou.nvp(), this.fou.tqu(), this.mq);
    }

    public void csi(TTAdActivity tTAdActivity) {
        this.suf = 6;
        this.ubx.kq(tTAdActivity);
        this.wcx.kq(tTAdActivity);
        this.wki = null;
    }

    public void kq(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.kq.csi.kq kqVar, com.bytedance.sdk.openadsdk.kq.bob.oq oqVar) {
        this.nze = bundle;
        this.suf = 1;
        this.rjo = kqVar;
        this.syt = oqVar;
        if (!this.fax && bundle != null) {
            if (kqVar == null) {
                this.rjo = oq;
                oq = null;
            }
            if (oqVar == null) {
                this.syt = bob;
                bob = null;
            }
        }
        this.ubx.kq(bundle);
    }

    public void oq(syt sytVar) {
        sytVar.kq(this.wki, this.nze);
        int i = this.suf;
        if (i == 2) {
            sytVar.wki();
            return;
        }
        if (i == 3) {
            sytVar.wki();
            sytVar.bob();
            sytVar.bob(true);
        } else if (i == 4) {
            sytVar.bob(false);
            sytVar.suf();
        } else {
            if (i != 5) {
                return;
            }
            sytVar.fou();
        }
    }

    public void kq(TTAdActivity tTAdActivity) {
        this.suf = 2;
        this.ubx.rhi();
    }

    public void oq(syt sytVar, csi csiVar) {
        this.ubx.kq(sytVar, csiVar);
    }

    public void kq(boolean z2) {
        this.ubx.kq(z2);
    }

    public void oq(boolean z2) {
        this.gm = z2;
    }

    public void kq(TTAdActivity tTAdActivity, Bundle bundle, int i) {
        com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(this.fou, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle, i);
        if (this.fax) {
            return;
        }
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.rjo;
        if (kqVar != null) {
            oq = kqVar;
            return;
        }
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.syt;
        if (oqVar != null) {
            bob = oqVar;
        }
    }

    public void oq(syt sytVar, int i) {
        this.ubx.oq(sytVar, i);
    }

    public void kq(syt sytVar, csi csiVar) {
        this.ubx.kq(sytVar, null, csiVar);
    }

    public void kq(Activity activity) {
        this.ubx.oq(activity);
    }

    public void kq(final syt sytVar, final boolean z2, final int i, final String str, final int i2, final String str2) {
        Activity activity;
        if (!wcx()) {
            this.sns = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.oq.2
                @Override // java.lang.Runnable
                public void run() {
                    oq.this.kq(sytVar, z2, i, str, i2, str2);
                }
            };
            return;
        }
        if (mxq()) {
            return;
        }
        sns();
        if (this.rjo == null || (activity = this.wki) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.oq.3
            @Override // java.lang.Runnable
            public void run() {
                oq.this.rjo.kq(z2, i, str, i2, str2);
            }
        });
        if (rhi()) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), sytVar.rhi, sytVar.d_(), z2 ? "reward_success" : "reward_fail");
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.activity.kq kqVar, boolean z2) {
        this.ubx.kq(kqVar, z2);
    }

    public void kq(syt sytVar) {
        com.bytedance.sdk.openadsdk.activity.bob bobVar = this.ubx;
        if (bobVar == null) {
            return;
        }
        bobVar.kq(sytVar);
    }

    public void kq(syt sytVar, boolean z2) {
        com.bytedance.sdk.openadsdk.activity.bob bobVar = this.ubx;
        if (bobVar == null) {
            return;
        }
        bobVar.kq(sytVar, z2);
    }

    public void kq(View view) {
        this.ubx.kq(view);
    }

    public void kq(View view, boolean z2) {
        this.ubx.kq(view, z2);
    }

    public boolean kq(syt sytVar, int i) {
        return this.ubx.kq(sytVar, i);
    }

    public void kq(float f) {
        this.ubx.kq(f);
    }

    public void kq(Map<String, Object> map, syt sytVar, float f, float f2) {
        this.ubx.kq(map, sytVar, f, f2);
    }

    public void kq(int i) {
        this.ubx.kq(i);
    }

    public void kq(syt sytVar, boolean z2, boolean z3, boolean z4, int i) {
        this.ubx.kq(sytVar, z2, z3, z4, i);
    }
}
