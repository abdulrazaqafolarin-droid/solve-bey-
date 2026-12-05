package com.bytedance.sdk.openadsdk.component.reward.oq;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.component.reward.view.syt;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.wcx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends oq {
    private String mxq;
    private com.bytedance.sdk.openadsdk.component.reward.view.rhi nze;
    private ViewGroup suf;
    private final int wki;

    public rjo(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        super(kqVar);
        this.mxq = "fullscreen_interstitial_ad";
        this.wki = this.oq.pcj();
    }

    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob bob(uml umlVar) {
        if (umlVar.wqw() == 4) {
            return new com.bytedance.sdk.openadsdk.fax.kq.kq.oq(sns.kq(), this.mxq);
        }
        return null;
    }

    private boolean fgm() {
        uml umlVar = this.oq;
        return umlVar != null && umlVar.fm() == 2;
    }

    private void ha() {
        wcx wcxVar;
        List<wcx> listKiq = this.oq.kiq();
        if (listKiq == null || listKiq.size() <= 0 || (wcxVar = listKiq.get(0)) == null) {
            return;
        }
        try {
            int iOq = wcxVar.oq();
            int iBob = wcxVar.bob();
            if (iOq != 0 && iBob != 0) {
                this.nze.setRatio(iOq / iBob);
                return;
            }
            int i = this.wki;
            if (i == 33) {
                this.nze.setRatio(1.0f);
            } else if (i == 3) {
                this.nze.setRatio(1.91f);
            } else {
                this.nze.setRatio(0.56f);
            }
        } catch (Exception e) {
            fax.bob("TTAD.RFTI", e.getMessage());
        }
    }

    private void ibd() {
        FrameLayout frameLayout = new FrameLayout(this.kq.yyl);
        this.suf = frameLayout;
        frameLayout.setId(mxq.uv);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.suf.setLayoutParams(layoutParams);
        View viewUbx = this.kq.xn.ubx();
        if (viewUbx != null) {
            layoutParams.bottomMargin = viewUbx.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.rhi rhiVar = new com.bytedance.sdk.openadsdk.component.reward.view.rhi(this.kq.yyl);
        this.nze = rhiVar;
        rhiVar.setId(mxq.ul);
        FrameLayout.LayoutParams layoutParams2 = this.kq.oq.nvp() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.nze.setLayoutParams(layoutParams2);
        this.suf.addView(this.nze);
        rs();
    }

    private void kq(ImageView imageView) {
        List<wcx> listKiq;
        wcx wcxVar;
        uml umlVar = this.oq;
        if (umlVar == null || (listKiq = umlVar.kiq()) == null || listKiq.size() <= 0 || (wcxVar = listKiq.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.nn.fou.kq(listKiq.get(0)).bob(1).kq(com.bytedance.sdk.openadsdk.nn.bob.kq(this.oq, wcxVar.kq(), imageView));
    }

    private void oq(uml umlVar) {
        if (umlVar == null || this.nze == null) {
            return;
        }
        ha();
        kq((ImageView) this.nze);
    }

    private void rs() {
        if (this.suf == null) {
            return;
        }
        kq((View) this.nze);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean csi() {
        return fgm();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public boolean fou() {
        return fgm();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void rhi() {
        if (com.bytedance.sdk.openadsdk.core.model.fax.oq(this.oq)) {
            this.rhi.oq(8);
        }
        this.syt.bob(false);
        this.syt.fou(false);
        if (this.oq.fm() == 2) {
            this.syt.kq(false);
            this.rhi.rhi(8);
            return;
        }
        this.syt.kq(this.oq.bnx());
        if (this.kq.ui) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            int iNz = (int) (kqVar.mq.nz() * 1000.0d);
            kqVar.syt = iNz;
            messageObtain.arg1 = iNz;
            this.kq.wee.sendMessage(messageObtain);
        }
    }

    public void kq(View view) {
        if (view == null || this.kq.yyl == null || this.oq == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.bob.oq kqVar = this.ubx;
        if (kqVar == null) {
            Activity activity = this.kq.yyl;
            uml umlVar = this.oq;
            String str = this.mxq;
            kqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(activity, umlVar, str, wol.kq(str));
            kqVar.kq(bob(this.oq));
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            kqVar.kq(map);
        }
        Activity activity2 = this.kq.yyl;
        if (activity2 != null) {
            kqVar.kq(activity2);
        }
        view.setOnTouchListener(kqVar);
        view.setOnClickListener(kqVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(FrameLayout frameLayout) {
        try {
            ibd();
            oq(this.oq);
            frameLayout.addView(this.suf);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.oq.oq
    public void kq(syt sytVar) {
        if (com.bytedance.sdk.openadsdk.core.model.fax.oq(this.oq)) {
            fou.kq(sytVar, this.oq);
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.kq;
            kqVar.uaj.kq((long) (kqVar.mq.nz() * 1000.0d));
        } else {
            if (!com.bytedance.sdk.openadsdk.core.model.fax.fou(this.oq) && !com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.oq)) {
                super.kq(sytVar);
                return;
            }
            fou.oq(sytVar, this.oq);
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.kq;
            if (kqVar2.hlh) {
                return;
            }
            kqVar2.uaj.kq((long) (kqVar2.mq.nz() * 1000.0d));
        }
    }

    public static boolean kq(uml umlVar) {
        return !uml.csi(umlVar) && umlVar.tqu() == 100.0f;
    }
}
