package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.common.mxq;
import com.bytedance.sdk.openadsdk.common.suf;
import com.bytedance.sdk.openadsdk.component.reward.vvw;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.widget.wcx;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class syt implements com.bytedance.sdk.openadsdk.core.wki.fou.oq {
    private wcx bob;
    protected com.bytedance.sdk.openadsdk.component.reward.kq.kq dgq;
    protected mxq fax;
    protected boolean gm;
    private boolean kq;
    public int nn;
    public String nze;
    private boolean oq;
    protected uml rhi;
    protected final oq rjo;
    public boolean sns;
    public String suf;
    public int ubx;
    public boolean vvw;
    protected IListenerManager wcx;
    public boolean wki;
    protected final AtomicBoolean syt = new AtomicBoolean(false);
    public boolean mxq = false;

    public syt(oq oqVar, uml umlVar, int i, int i2, boolean z2) {
        this.rjo = oqVar;
        this.rhi = umlVar;
        this.nn = i;
        this.ubx = i2;
        this.sns = z2;
    }

    private com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq ha() {
        return new com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq() { // from class: com.bytedance.sdk.openadsdk.activity.syt.4
            @Override // com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq
            public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, View view) {
                syt.this.oq(kqVar);
            }
        };
    }

    private Runnable mq() {
        return new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.syt.2
            @Override // java.lang.Runnable
            public void run() {
                syt.this.syw();
            }
        };
    }

    private com.bytedance.sdk.openadsdk.common.kq.oq nb() {
        return new com.bytedance.sdk.openadsdk.common.kq.oq() { // from class: com.bytedance.sdk.openadsdk.activity.syt.3
            @Override // com.bytedance.sdk.openadsdk.common.kq.oq
            public void kq(boolean z2, int i) {
                syt sytVar = syt.this;
                if (sytVar instanceof kq) {
                    ((kq) sytVar).kq(z2, i);
                } else if (sytVar instanceof csi) {
                    sytVar.ubx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.kq.oq
            public void kq() {
                syt.this.syw();
            }
        };
    }

    private mxq syt() {
        return new mxq(this.dgq) { // from class: com.bytedance.sdk.openadsdk.activity.syt.1
            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void bob() {
                syt.this.syw();
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public boolean kq() {
                return syt.this.rjo.vvw().getBoolean("user_has_give_up_reward", false);
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public boolean oq() {
                return syt.this.rjo.vvw().getBoolean("reward_verify", false);
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void kq(boolean z2) {
                syt.this.rjo.vvw().putBoolean("user_has_give_up_reward", z2);
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
                syt.this.kq(kqVar);
            }
        };
    }

    public void a_() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        oq oqVar = this.rjo;
        boolean z2 = oqVar != null && oqVar.bob();
        if (z2 && (kqVar = this.dgq) != null && !(kqVar.aq instanceof rhi)) {
            this.fax = syt();
        }
        if (z2) {
            kq(this.fax);
        }
    }

    public boolean b_() {
        return false;
    }

    public void bob() {
    }

    public abstract void bob(boolean z2);

    public boolean bss() {
        return this.sns;
    }

    public abstract boolean c_();

    public void csi(boolean z2) {
        this.oq = z2;
    }

    public abstract String d_();

    public abstract void e_();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ea() {
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this, true);
        }
    }

    public boolean ebt() {
        return false;
    }

    public abstract boolean f_();

    public void fou() {
    }

    public void gm() {
        wcx wcxVar = this.bob;
        if (wcxVar != null) {
            wcxVar.syt();
            this.bob = null;
        }
        this.kq = false;
    }

    public abstract boolean jhe();

    public void jq() {
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(this.rhi.mku()).kq(), this.rhi);
        oqVarKq.kq("material_meta", this.rhi);
        oqVarKq.kq("ad_slot", this.rhi.clh());
        com.bytedance.sdk.openadsdk.core.wki.csi.kq.kq(oqVarKq, new com.bykv.vk.openvk.kq.kq.kq.csi.oq() { // from class: com.bytedance.sdk.openadsdk.activity.syt.8
            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i) {
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.csi.kq.InterfaceC0004kq
            public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, int i, String str) {
            }
        });
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.view.syt kq();

    public void kq(Activity activity) {
    }

    public abstract void kq(Activity activity, oq.csi csiVar);

    public abstract void kq(String str);

    public boolean ktb() {
        return false;
    }

    public boolean ls() {
        uml umlVarKq = this.rjo.kq();
        if (umlVarKq != null) {
            List<uml> listPcz = umlVarKq.pcz();
            for (int i = 0; i < listPcz.size(); i++) {
                uml umlVar = listPcz.get(i);
                if (umlVar != null && umlVar.syw()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nn() {
        toString();
        rz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nz() {
        fou(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(int i) {
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.kq.kq ou();

    public void oxe() {
        fou(0);
    }

    public final void pfu() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            oq("onAdVideoBarClick");
        } else {
            this.rjo.wki();
        }
    }

    public boolean pms() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void qip() {
        uml umlVar;
        pfu();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null || (umlVar = kqVar.oq) == null) {
            return;
        }
        umlVar.fc();
        this.dgq.oq.bob(true);
        if (uml.csi(this.dgq.oq)) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
            uml umlVar2 = kqVar2.oq;
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar2, kqVar2.csi, umlVar2.lkh());
        }
    }

    public void rhi(boolean z2) {
        this.gm = z2;
    }

    public void rz() {
        oq oqVar = this.rjo;
        if (oqVar == null || oqVar.wcx()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            oq("onAdShow");
        } else {
            this.rjo.nze();
        }
        this.rjo.fax();
    }

    public void syw() {
        if (this.rhi != null) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoForceBreak", this.rhi);
        }
        this.rjo.rjo();
    }

    public oq tvh() {
        return this.rjo;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ui() {
        if (ou() != null) {
            ou().ebt.kq();
        }
    }

    public abstract String uml();

    public Activity wbn() {
        return this.rjo.syt();
    }

    public int wee() {
        return this.ubx;
    }

    public boolean wf() {
        return false;
    }

    public boolean wol() {
        oq oqVar = this.rjo;
        return oqVar != null && oqVar.kq(this, this.nn);
    }

    public void xk() {
        if (bss() || ou() == null || ou().nz == null || !ou().oq.vfe()) {
            return;
        }
        wcx wcxVar = new wcx(ou(), new wcx.kq() { // from class: com.bytedance.sdk.openadsdk.activity.syt.9
            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public void bob() {
                oq oqVar = syt.this.rjo;
                if (oqVar != null) {
                    oqVar.fgm();
                }
                syt.this.csi(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public void csi() {
                syt.this.csi(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public int fou() {
                oq oqVar = syt.this.rjo;
                if (oqVar != null) {
                    return oqVar.zfx();
                }
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public void kq() {
                syt sytVar = syt.this;
                sytVar.bob(sytVar.ou());
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public void oq() {
                oq oqVar = syt.this.rjo;
                if (oqVar != null) {
                    oqVar.ha();
                }
                syt.this.csi(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.wcx.kq
            public void rhi() {
                syt.this.csi(1);
            }
        });
        this.bob = wcxVar;
        wcxVar.kq(ou().nz);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void xn() {
        pfu();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public List<uml> xp() {
        return this.rjo.ibd();
    }

    public JSONObject ye() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.nze);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put("user_id", this.suf);
            jSONObject.put("trans_id", ebt.kq().replace("-", ""));
            if (ou() != null) {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu = ou();
                jSONObject.put("duration", (int) kqVarOu.mq.ebt());
                jSONObject.put("reward_name", kqVarOu.oq.hn());
                jSONObject.put("reward_amount", kqVarOu.oq.aq());
                jSONObject.put("network", com.bytedance.sdk.component.utils.wcx.bob(kqVarOu.bss));
                JSONObject jSONObjectZj = kqVarOu.oq.zj();
                jSONObjectZj.put("gaid", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
                jSONObject.put("extra", jSONObjectZj);
                jSONObject.put("video_duration", kqVarOu.oq.job().rhi());
                String strFou = "unKnow";
                int iOz = kqVarOu.oq.oz();
                if (iOz == 2) {
                    strFou = wol.oq();
                } else if (iOz == 1) {
                    strFou = wol.fou();
                }
                jSONObject.put("user_agent", strFou);
            }
            return jSONObject;
        } catch (Throwable th) {
            fax.kq("Scene", "", th);
            return null;
        }
    }

    public boolean ysx() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu;
        wcx wcxVar;
        if (bss() || (kqVarOu = ou()) == null || !kqVarOu.oq.vfe() || (wcxVar = this.bob) == null) {
            return false;
        }
        return wcxVar.kq(kqVarOu.yyl);
    }

    private void bob(final String str) {
        nz.bob(new com.bytedance.sdk.component.syt.syt("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.syt.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    syt.this.bob(1).executeFullVideoCallback(syt.this.uml(), str);
                } catch (Throwable th) {
                    fax.bob("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void csi(int i) {
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(i);
        }
    }

    public void fou(final int i) {
        if (this.rjo.vvw().getBoolean("reward_verify", false) || this.rjo.mxq() || this.rjo.vvw().getBoolean("user_has_give_up_reward", false)) {
            return;
        }
        this.rjo.vvw().putBoolean("reward_verify", true);
        if (ou() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu = ou();
        if (sns.fou().mxq(String.valueOf(kqVarOu.rhi))) {
            kq(true, kqVarOu.oq.aq(), kqVarOu.oq.hn(), 0, "", i);
        } else {
            sns.bob().kq(ye(), new jhe.oq() { // from class: com.bytedance.sdk.openadsdk.activity.syt.7
                @Override // com.bytedance.sdk.openadsdk.core.jhe.oq
                public void kq(int i2, String str) {
                    syt.this.kq(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe.oq
                public void kq(com.bytedance.sdk.openadsdk.core.uml.oq oqVar) {
                    syt.this.kq(oqVar.oq, oqVar.bob.kq(), oqVar.bob.oq(), 0, "", i);
                }
            });
        }
    }

    public void kq(Activity activity, Bundle bundle) {
    }

    public final void oq(Activity activity, oq.csi csiVar) {
        if (this.kq) {
            return;
        }
        this.kq = true;
        kq(activity, csiVar);
    }

    public final IListenerManager bob(int i) {
        if (this.wcx == null) {
            this.wcx = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq().kq(i));
        }
        return this.wcx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(Bundle bundle) {
    }

    public void kq(syt sytVar, syt sytVar2, oq.csi csiVar) {
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
    }

    public void oq(String str) {
        if (c_()) {
            kq(str, false, 0, "", 0, "");
        } else {
            bob(str);
        }
    }

    public void kq(Map<String, Object> map, float f, float f2) {
    }

    private void kq(mxq mxqVar) {
        com.bytedance.sdk.openadsdk.common.kq.oq(new suf.kq(this.dgq, "BVA", mq(), nb()).kq(b_()).kq(mxqVar).kq(ha()).kq());
    }

    public void bob(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (wol()) {
            return;
        }
        oq.csi csiVar = new oq.csi(8, kqVar);
        csiVar.fou = kqVar.syw;
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.oq(this, csiVar);
        }
    }

    public void oq(Activity activity) {
        if (com.bytedance.sdk.openadsdk.jhe.kq.syt() && activity != null && activity.isChangingConfigurations()) {
            oq oqVar = this.rjo;
            if (oqVar == null || oqVar.kq() == null) {
                return;
            }
            nn.kq(this.rjo.kq(), "close_interception_config_change", this.rjo.kq().csi(), (String) null);
            return;
        }
        Objects.toString(this.rjo);
        if (!this.rjo.wcx() && !ls()) {
            long jDgq = this.rjo.kq().dgq();
            if (jDgq > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jDgq;
                if (jElapsedRealtime > 0) {
                    this.rhi.oq(jElapsedRealtime);
                }
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu = ou();
            if (kqVarOu != null) {
                kqVarOu.kq(BackupConstant.CLOSE_NOT_SHOW_ONE_TO_N_CODE, BackupConstant.CLOSE_NOT_SHOW_CODE_MSG, 1004);
                kqVarOu.ebt.kq();
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            oq("onAdClose");
        } else {
            this.rjo.suf();
        }
    }

    public void kq(boolean z2, boolean z3, boolean z4, int i) {
        this.rjo.kq(this, z2, z3, z4, i);
    }

    private void kq(final String str, final boolean z2, final int i, final String str2, final int i2, final String str3) {
        nz.bob(new com.bytedance.sdk.component.syt.syt("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.syt.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    syt.this.bob(0).executeRewardVideoCallback(syt.this.uml(), str, z2, i, str2, i2, str3);
                } catch (Throwable th) {
                    fax.bob("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void kq(boolean z2, int i, String str, int i2, String str2, int i3) {
        if (this.rjo.mxq()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onRewardVerify", z2, i, str, i2, str2);
        } else {
            this.rjo.kq(this, z2, i, str, i2, str2);
        }
        vvw.kq(this.rhi, z2, i3);
    }

    public void fax() {
    }

    public void rs() {
    }

    public void suf() {
    }

    public void wki() {
    }

    public void yyl() {
    }

    public void kq(uml umlVar, int i, int i2) {
        this.rhi = umlVar;
        this.nn = i;
        this.ubx = i2;
    }

    public void oq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        if (kqVar == null) {
            return;
        }
        try {
            int iZfx = this.rjo.zfx();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(iZfx, 0));
            com.bytedance.sdk.openadsdk.fou.bob.csi(this.rhi, kqVar.csi, jSONObject);
        } catch (Throwable unused) {
        }
        bob(kqVar);
    }
}
