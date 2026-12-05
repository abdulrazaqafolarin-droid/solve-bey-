package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {

    @Nullable
    public com.bytedance.sdk.openadsdk.activity.syt aq;
    public final boolean bob;
    public final Context bss;
    public final String csi;
    public final AtomicBoolean dgq;
    public boolean ea;
    public final nn ebt;
    public final AtomicBoolean fax;
    public final mxq fgm;
    public com.bytedance.sdk.openadsdk.component.reward.vvw fm;
    public final boolean fou;
    public final AtomicBoolean gm;
    public com.bytedance.sdk.openadsdk.wki.dgq ha;
    public boolean hlh;
    public com.bytedance.sdk.openadsdk.component.reward.top.bob hn;
    public final rhi ibd;
    public final fou jhe;
    private String jhy;
    public int jq;
    public final int kq;

    @NonNull
    public final vvw ktb;
    public boolean ls;

    @NonNull
    public final nze mq;
    public final AtomicBoolean mxq;
    private int mz;
    public final com.bytedance.sdk.openadsdk.component.reward.view.dgq nb;
    public final AtomicBoolean nn;
    public boolean noa;
    public final com.bytedance.sdk.openadsdk.component.reward.view.syt nz;
    public final AtomicBoolean nze;
    public uml oq;
    public final ubx ou;
    public int oxe;
    public boolean pfu;
    public int pms;
    private long pw;
    public boolean qdf;
    public long qip;
    public boolean rao;
    public boolean rhg;
    public final int rhi;
    public int rjo;
    public final boolean rrl;
    public final bob rs;
    private int rul;
    public int rz;
    public final AtomicBoolean sns;
    public final AtomicBoolean suf;
    public int syt;
    public boolean syw;
    public final boolean tvh;
    public com.bytedance.sdk.openadsdk.utils.suf uaj;
    public final AtomicBoolean ubx;
    public boolean ui;
    public final syt uml;
    private long vho;
    public final AtomicBoolean vvw;
    public String wbn;
    public final AtomicBoolean wcx;
    public final rs wee;
    public final csi wf;
    public boolean wj;
    public final AtomicBoolean wki;
    public final com.bytedance.sdk.openadsdk.core.wki.fou.oq wol;
    public boolean wxb;
    public com.bytedance.sdk.openadsdk.component.reward.oq.oq xk;
    public final com.bytedance.sdk.openadsdk.component.reward.view.ubx xn;
    public boolean xp;
    public float ye;
    public boolean ysx;

    @NonNull
    public final Activity yyl;
    public final wki zfx;

    public kq(@NonNull Activity activity, rs rsVar, @NonNull uml umlVar, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, int i, boolean z2) {
        this(activity, rsVar, umlVar, oqVar, i, z2, null);
    }

    public boolean bob() {
        return this.rul != 0;
    }

    public void csi() {
        if (this.vho <= 0) {
            this.vho = SystemClock.elapsedRealtime();
        }
        this.pw += SystemClock.elapsedRealtime() - this.vho;
    }

    public Map<String, Object> dgq() {
        uml umlVar;
        HashMap map = new HashMap();
        if (this.nb != null && (umlVar = this.oq) != null && umlVar.fm() == 2) {
            map.put("dynamic_show_type", Integer.valueOf(this.nb.ubx()));
            JSONObject jSONObjectKq = this.nb.kq((JSONObject) null);
            if (jSONObjectKq != null) {
                Iterator<String> itKeys = jSONObjectKq.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectKq.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return map;
    }

    public void fou() {
        this.vho = SystemClock.elapsedRealtime();
    }

    public int kq() {
        return this.rul;
    }

    public int oq() {
        return this.mz;
    }

    public long rhi() {
        return this.pw + (SystemClock.elapsedRealtime() - this.vho);
    }

    public boolean rjo() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        return !this.hlh || (sytVar = this.aq) == null || !(sytVar instanceof com.bytedance.sdk.openadsdk.activity.csi) || ((com.bytedance.sdk.openadsdk.activity.csi) sytVar).kq;
    }

    public com.bytedance.sdk.openadsdk.fou.rjo syt() {
        if (!this.oq.rhi()) {
            com.bytedance.sdk.openadsdk.fou.rjo rjoVar = new com.bytedance.sdk.openadsdk.fou.rjo();
            rjoVar.kq(System.currentTimeMillis(), 1.0f);
            return rjoVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.nb;
        if (dgqVar != null && dgqVar.kq() != null) {
            return this.nb.kq().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.fou.rjo rjoVar2 = new com.bytedance.sdk.openadsdk.fou.rjo();
        rjoVar2.kq(System.currentTimeMillis(), 1.0f);
        return rjoVar2;
    }

    public kq(@NonNull Activity activity, rs rsVar, @NonNull uml umlVar, com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar, int i, boolean z2, @Nullable kq kqVar) {
        this.rjo = 0;
        this.syt = 0;
        this.dgq = new AtomicBoolean(false);
        this.nn = new AtomicBoolean(false);
        this.ubx = new AtomicBoolean(false);
        this.vvw = new AtomicBoolean(false);
        this.wki = new AtomicBoolean(false);
        this.suf = new AtomicBoolean(false);
        this.nze = new AtomicBoolean(false);
        this.mxq = new AtomicBoolean(false);
        this.sns = new AtomicBoolean(false);
        this.wcx = new AtomicBoolean(false);
        this.gm = new AtomicBoolean(false);
        this.fax = new AtomicBoolean(false);
        this.ls = false;
        this.oxe = 1;
        this.qip = 0L;
        this.aq = null;
        this.rhg = true;
        this.rao = false;
        this.wxb = false;
        this.mz = -1;
        this.jhy = "";
        this.rul = 0;
        this.yyl = activity;
        this.wol = oqVar;
        Context contextKq = com.bytedance.sdk.openadsdk.core.sns.kq();
        this.bss = contextKq;
        this.oq = umlVar;
        this.kq = i;
        this.noa = kqVar != null;
        this.ui = i == 0 || i == 1;
        this.tvh = i == 0 || i == 2;
        this.wee = rsVar;
        this.rrl = z2;
        boolean z3 = umlVar.clh().getDurationSlotType() == 7;
        this.fou = z3;
        this.csi = z3 ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.ysx = umlVar.rhi();
        int iTt = umlVar.tt();
        this.rhi = iTt;
        this.syw = com.bytedance.sdk.openadsdk.core.sns.fou().sns(String.valueOf(iTt));
        this.bob = com.bytedance.sdk.openadsdk.core.settings.ubx.bob().suf(String.valueOf(iTt));
        this.ou = new ubx(this);
        this.xn = i == 2 ? new com.bytedance.sdk.openadsdk.component.reward.view.vvw(this) : umlVar.rhi() ? new com.bytedance.sdk.openadsdk.component.reward.view.ubx(this) : new com.bytedance.sdk.openadsdk.component.reward.view.nn(this);
        this.nz = new com.bytedance.sdk.openadsdk.component.reward.view.syt(this);
        this.mq = new nze(this);
        this.jhe = new fou(this);
        this.uml = new syt(this, umlVar);
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = kqVar != null ? kqVar.nb : new com.bytedance.sdk.openadsdk.component.reward.view.dgq(this);
        this.nb = dgqVar;
        dgqVar.kq(this);
        this.fgm = new mxq(this);
        this.zfx = new wki(this);
        this.ktb = new vvw(this);
        this.wf = new csi(this);
        this.ebt = new nn(this);
        rhi rhiVar = kqVar != null ? kqVar.ibd : new rhi(this);
        this.ibd = rhiVar;
        rhiVar.kq(this);
        this.rs = new bob(this);
        this.ha = new com.bytedance.sdk.openadsdk.wki.dgq(contextKq);
        this.uaj = com.bytedance.sdk.openadsdk.utils.dgq.kq(activity, new com.bytedance.sdk.openadsdk.utils.dgq.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.kq.1
            @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
            public View kq() {
                com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar = kq.this.xn;
                if (ubxVar != null) {
                    return ubxVar.nn();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.dgq.kq
            public void oq() {
                vvw vvwVar = kq.this.ktb;
                if (vvwVar != null) {
                    vvwVar.csi();
                }
            }
        });
    }

    public void kq(int i, String str, int i2) {
        this.mz = i;
        this.jhy = str;
        this.rul = i2;
    }

    public void kq(boolean z2) {
        this.ea = z2;
        this.ktb.fou(z2);
    }
}
