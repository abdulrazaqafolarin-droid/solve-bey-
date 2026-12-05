package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.mq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.io.File;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze {
    boolean bob;
    private FrameLayout dgq;
    private String fax;
    private com.bytedance.sdk.openadsdk.fou.rjo fgm;
    final boolean fou;
    private long gm;
    private com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq ha;
    private boolean jhe;
    private boolean nb;
    private final String nn;
    private boolean nze;
    com.bykv.vk.openvk.kq.kq.kq.fou.bob rhi;
    private final Activity rjo;
    private boolean suf;
    private final uml syt;
    private long ubx;
    private final kq uml;
    private long vvw;
    private long wcx;
    private boolean wki;
    protected boolean kq = false;
    boolean oq = false;
    protected boolean csi = false;
    private long mxq = -1;
    private int sns = -1;
    private boolean ou = false;
    private int ebt = 0;
    private float ibd = 1.0f;
    private boolean rs = false;
    private HashSet<String> mq = new HashSet<>();

    public nze(kq kqVar) {
        this.uml = kqVar;
        this.rjo = kqVar.yyl;
        this.syt = kqVar.oq;
        this.fou = kqVar.fou;
        this.nn = kqVar.csi;
    }

    private void ls() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar == null || bobVar.ubx() == null) {
            return;
        }
        this.ubx = this.rhi.rhi();
        if (this.rhi.ubx().bob() || !this.rhi.ubx().oq()) {
            this.rhi.oq();
            this.rhi.fou();
            this.kq = true;
        }
    }

    public void bss() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar).bss();
        }
    }

    public com.bytedance.sdk.openadsdk.fou.rjo csi() {
        return this.fgm;
    }

    public boolean dgq() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return (bobVar == null || bobVar.ubx() == null || !this.rhi.ubx().rjo()) ? false : true;
    }

    public long ebt() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.dgq();
        }
        return 0L;
    }

    public void fax() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.bob();
        }
    }

    public void fgm() {
        int i = this.ebt;
        if (i == 1 || i == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                kq(jSONObject);
            } catch (Throwable th) {
                fax.kq("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public boolean fou() {
        int i;
        if (this.rs) {
            return this.ou && this.ebt == 1;
        }
        return this.ou && ((i = this.ebt) == 2 || i == 1);
    }

    public void gm() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.csi();
        }
    }

    public boolean ha() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return bobVar != null && bobVar.ubx() == null;
    }

    public boolean ibd() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            if (bobVar.ubx() != null) {
                com.bykv.vk.openvk.kq.kq.kq.kq kqVarUbx = this.rhi.ubx();
                if (kqVarUbx.rjo() || kqVarUbx.syt()) {
                    com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar2 = this.rhi;
                    if (bobVar2 instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
                        ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar2).yyl();
                    }
                    return true;
                }
            } else if (ubx()) {
                kq(false);
                com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar3 = this.rhi;
                if (bobVar3 instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
                    ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar3).yyl();
                }
                return true;
            }
        }
        return false;
    }

    public long jhe() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.dgq();
        }
        return 0L;
    }

    public void ktb() {
        this.ou = false;
        wcx();
    }

    public void mq() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.oq();
        }
    }

    public long mxq() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.rjo();
        }
        return 0L;
    }

    public int nb() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.syt();
        }
        return 0;
    }

    public boolean nn() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return bobVar != null && bobVar.suf();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    public double nz() {
        double dRhi;
        long jFou;
        com.bytedance.sdk.openadsdk.component.reward.vvw vvwVar;
        mq mqVarNb = this.syt.nb();
        if (!com.bytedance.sdk.openadsdk.core.model.fax.fou(this.syt) || mqVarNb == null) {
            if (!com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.syt) || mqVarNb == null) {
                com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = this.syt.job();
                dRhi = oqVarJob != null ? oqVarJob.rhi() * ((double) oqVarJob.jhe()) : 0.0d;
            } else {
                jFou = mqVarNb.fou();
            }
            vvwVar = this.uml.fm;
            if (vvwVar != null) {
                vvwVar.kq((long) dRhi);
            }
            return dRhi;
        }
        jFou = mqVarNb.oq();
        dRhi = jFou;
        vvwVar = this.uml.fm;
        if (vvwVar != null) {
            vvwVar.kq((long) dRhi);
        }
        return dRhi;
    }

    public void nze() {
        try {
            if (rhi()) {
                this.rhi.oq();
            }
        } catch (Throwable th) {
            fax.bob("RewardFullVideoPlayerManager onPause throw Exception :" + th.getMessage(), new Object[0]);
        }
    }

    public long ou() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.dgq() + this.rhi.rjo();
        }
        return 0L;
    }

    public boolean rhi() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return (bobVar == null || bobVar.ubx() == null || !this.rhi.ubx().rhi()) ? false : true;
    }

    public boolean rjo() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return bobVar != null && bobVar.wki();
    }

    public boolean rs() {
        return this.rhi != null;
    }

    public com.bykv.vk.openvk.kq.kq.kq.kq sns() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.ubx();
        }
        return null;
    }

    public long suf() {
        return this.ubx;
    }

    public com.bykv.vk.openvk.kq.kq.kq.oq.kq syt() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar instanceof com.bytedance.sdk.openadsdk.component.reward.fou ? ((com.bytedance.sdk.openadsdk.component.reward.fou) bobVar).sns() : bobVar.vvw();
        }
        return null;
    }

    public boolean syw() {
        return this.wki;
    }

    public void tvh() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq();
        }
    }

    public boolean ubx() {
        return this.kq;
    }

    public int uml() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            return bobVar.nn();
        }
        return 0;
    }

    public long vvw() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        return bobVar != null ? bobVar.rhi() : this.ubx;
    }

    public void wbn() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar == null || bobVar.ubx() == null) {
            return;
        }
        this.ubx = this.rhi.rhi();
        gm();
        kq(true);
        this.wki = true;
    }

    public void wcx() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar == null) {
            return;
        }
        bobVar.fou();
        this.rhi = null;
    }

    public void wee() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar).wee();
        }
    }

    public void wf() {
        try {
            if (rhi()) {
                this.csi = true;
                mq();
            }
        } catch (Exception e) {
            fax.bob("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public long wki() {
        return this.vvw;
    }

    public View wol() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            return (View) ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar).wol();
        }
        return null;
    }

    public boolean xn() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar == null || bobVar.ubx() == null) {
            return false;
        }
        return this.rhi.ubx().kq();
    }

    public void yyl() {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar).nz();
        }
    }

    public boolean zfx() {
        return this.bob;
    }

    public boolean bob() {
        return this.ou;
    }

    public void csi(boolean z2) {
        this.nze = z2;
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) bobVar).rhi(z2);
        }
    }

    public long kq() {
        return this.mxq;
    }

    public long oq() {
        return this.wcx;
    }

    private void oq(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.sns) - j);
        int i = this.sns;
        if (i < 0 || iAbs > 500 || i > j2 || iAbs >= 500 || this.mq.contains(this.fax)) {
            return;
        }
        if (this.sns > j) {
            com.bytedance.sdk.openadsdk.core.suf.bob().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nze.1
                @Override // java.lang.Runnable
                public void run() {
                    nze.this.wf();
                    nze.this.uml.nb.kq(nze.this.sns, nze.this.fax);
                }
            }, iAbs);
        } else {
            wf();
            this.uml.nb.kq(this.sns, this.fax);
        }
        this.mq.add(this.fax);
    }

    public void bob(boolean z2) {
        this.bob = z2;
    }

    public void kq(long j) {
        this.mxq = j;
    }

    public void fou(boolean z2) {
        this.nb = z2;
        if (this.rhi instanceof com.bytedance.sdk.openadsdk.core.wki.fou.kq) {
            if (z2) {
                ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) this.rhi).oq(this.syt.job().jhe());
            } else {
                this.syt.job().nn(1);
                ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) this.rhi).oq(1);
            }
        }
    }

    public void kq(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.fou.rjo rjoVar) {
        if (this.jhe) {
            return;
        }
        this.jhe = true;
        this.dgq = frameLayout;
        if (this.syt.ygi() != null) {
            this.ebt = this.syt.ygi().oq();
            this.ibd = this.syt.ygi().kq();
        }
        this.fgm = rjoVar;
        if (uml.csi(this.syt)) {
            this.rs = true;
            this.rhi = new com.bytedance.sdk.openadsdk.core.wki.fou.kq(this.rjo, this.dgq, this.syt, rjoVar);
            fou(this.nb);
            com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq = this.ha;
            if (interfaceC0086kq != null) {
                ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) this.rhi).kq(interfaceC0086kq);
            }
            ((com.bytedance.sdk.openadsdk.core.wki.fou.kq) this.rhi).rhi(this.nze);
            return;
        }
        this.rs = false;
        com.bytedance.sdk.openadsdk.component.reward.fou fouVar = new com.bytedance.sdk.openadsdk.component.reward.fou(this.syt, rjoVar);
        this.rhi = fouVar;
        com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq2 = this.ha;
        if (interfaceC0086kq2 != null) {
            fouVar.kq(interfaceC0086kq2);
        }
    }

    public void oq(long j) {
        this.ubx = j;
    }

    public void oq(boolean z2) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.oq();
            this.suf = z2;
        }
    }

    public void oq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        if (!ibd() || oqVar == null) {
            return;
        }
        oqVar.kq(suf(), true);
    }

    public void kq(com.bytedance.sdk.openadsdk.fou.rjo rjoVar) {
        this.fgm = rjoVar;
    }

    public void kq(long j, long j2) {
        this.vvw = j;
        oq(j, j2);
    }

    public void kq(int i, String str) {
        this.sns = i;
        this.fax = str;
    }

    public void kq(boolean z2) {
        this.kq = z2;
    }

    public void kq(int i, int i2) {
        if (this.rhi != null) {
            com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq kqVar = new com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq();
            kqVar.bob(mxq());
            kqVar.fou(ou());
            kqVar.oq(vvw());
            kqVar.kq(i);
            kqVar.oq(i2);
            com.bytedance.sdk.openadsdk.fou.csi.kq.kq.fou(this.rhi.vvw(), kqVar);
        }
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(kqVar);
        }
    }

    public void kq(boolean z2, String str) {
        com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
        if (bobVar != null) {
            bobVar.kq(z2, str);
        }
    }

    public void kq(String str, boolean z2) {
        if (this.rhi != null) {
            long jVvw = vvw();
            if (this.syt.jq()) {
                jVvw = this.uml.rhi();
            }
            long j = jVvw;
            JSONObject jSONObjectKq = wol.kq(this.syt, this.rhi.rjo(), this.rhi.ubx());
            try {
                jSONObjectKq.put("auto_click", z2);
                if (!z2) {
                    kq kqVar = this.uml;
                    com.bytedance.sdk.openadsdk.fou.bob.kq(jSONObjectKq, kqVar.fou ? kqVar.oq.hxh() : kqVar.oq.fxn(), (int) j);
                }
            } catch (Exception unused) {
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.syt, this.nn, str, j, uml(), jSONObjectKq, this.fgm);
            ou();
            uml();
        }
        bss();
    }

    public boolean kq(long j, boolean z2, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        boolean zKq;
        boolean z3 = false;
        if (!rs()) {
            kq kqVar = this.uml;
            com.bytedance.sdk.openadsdk.fou.nn.kq(kqVar.oq, "show_ad_fail", kqVar.csi, "video_controller_not_ready");
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.fax.fou(this.uml.oq) || com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.uml.oq)) {
            return true;
        }
        if (!z2 || !ha()) {
            kq(oqVar);
        }
        try {
            zKq = kq(j, this.uml.syw);
            try {
                this.wki = false;
            } catch (Exception e) {
                e = e;
                z3 = zKq;
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
                zKq = z3;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (zKq && !z2) {
            this.uml.ebt.kq(map);
        } else if (!zKq) {
            kq kqVar2 = this.uml;
            com.bytedance.sdk.openadsdk.fou.nn.kq(kqVar2.oq, "show_ad_fail", kqVar2.csi, "video_play_fail");
        }
        return zKq;
    }

    public void kq(com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar) {
        if (this.uml.dgq.get()) {
            return;
        }
        kq kqVar = this.uml;
        if (kqVar.ls && !ha.bob(kqVar.oq)) {
            boolean zCsi = uml.csi(this.uml.oq);
            boolean zFou = this.uml.nb.fou();
            int iWki = com.bytedance.sdk.openadsdk.core.sns.fou().wki(String.valueOf(this.uml.rhi));
            if ((!zCsi && iWki == 1 && zFou) || com.bytedance.sdk.openadsdk.core.model.fax.fou(this.uml.oq) || com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.uml.oq) || this.csi || !oqVar.csi()) {
                return;
            }
            this.uml.wee.removeMessages(300);
            Message messageObtain = Message.obtain();
            messageObtain.what = 300;
            this.uml.wee.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    public boolean kq(JSONObject jSONObject) {
        int i;
        if (this.rhi != null && jSONObject != null && ((i = this.ebt) == 1 || i == 2)) {
            int iOptInt = jSONObject.optInt("switch", 0);
            float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.ibd = fOptDouble;
            if (fOptDouble <= 0.0f && this.uml.oq.ygi() != null) {
                this.ibd = this.uml.oq.ygi().kq();
            }
            if (iOptInt == 0) {
                this.ibd = 1.0f;
                if (this.ou) {
                    long jCurrentTimeMillis = this.wcx + (System.currentTimeMillis() - this.gm);
                    this.wcx = jCurrentTimeMillis;
                    com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar = this.rhi;
                    if (bobVar != null) {
                        bobVar.kq(jCurrentTimeMillis);
                    }
                    com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.uml.wol;
                    if (oqVar != null) {
                        oqVar.fou(false);
                    }
                }
            } else if (iOptInt == 1 && !this.ou) {
                this.gm = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar2 = this.uml.wol;
                if (oqVar2 != null) {
                    oqVar2.fou(true);
                }
            }
            this.ou = iOptInt == 1;
            if (this.ebt == 1) {
                return true;
            }
            com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar2 = this.rhi;
            if (bobVar2 == null) {
                return false;
            }
            return bobVar2.kq(this.ibd);
        }
        this.ou = false;
        return false;
    }

    private boolean kq(long j, boolean z2) {
        if (this.rhi == null || this.syt.job() == null) {
            return false;
        }
        String strKq = CacheDirFactory.getICacheDir(this.syt.mku()).kq();
        File file = new File(strKq, this.syt.job().suf());
        if (file.exists() && file.length() > 0) {
            this.oq = true;
        }
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(strKq, this.syt);
        oqVarKq.oq(this.syt.dra());
        oqVarKq.oq(this.dgq.getWidth());
        oqVarKq.bob(this.dgq.getHeight());
        oqVarKq.bob(this.syt.jnr());
        oqVarKq.kq(j);
        oqVarKq.kq(z2);
        return this.rhi.kq(oqVarKq);
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        try {
            this.csi = false;
            if (ubx()) {
                ls();
                oq(oqVar);
            } else if (dgq()) {
                fax();
            }
        } catch (Throwable th) {
            fax.bob("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void kq(boolean z2, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, boolean z3) {
        if (this.suf || !(!z3 || z2 || this.csi)) {
            if (dgq()) {
                fax();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                ls();
                oq(oqVar);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.suf = false;
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq) {
        this.ha = interfaceC0086kq;
    }
}
