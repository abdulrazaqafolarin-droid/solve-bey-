package com.bytedance.sdk.openadsdk.component.syt;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq {
    private uml bob;
    private boolean csi = false;
    private oq fou;
    private Context kq;
    private FrameLayout oq;

    public bob(Context context) {
        this.kq = context.getApplicationContext();
    }

    public boolean bob() {
        return this.csi;
    }

    public boolean csi() {
        oq oqVar = this.fou;
        return (oqVar == null || oqVar.ubx() == null || !this.fou.ubx().rhi()) ? false : true;
    }

    public void dgq() {
        try {
            if (rhi()) {
                ubx();
            }
        } catch (Throwable th) {
            fax.bob("TTAppOpenVideoManager", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public boolean fou() {
        oq oqVar = this.fou;
        return (oqVar == null || oqVar.ubx() == null || !this.fou.ubx().oq()) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq
    public long getVideoProgress() {
        return wki();
    }

    public void kq(FrameLayout frameLayout, uml umlVar) {
        this.oq = frameLayout;
        this.bob = umlVar;
        this.fou = new oq(this.kq, frameLayout, umlVar);
    }

    public void nn() {
        oq oqVar = this.fou;
        if (oqVar == null) {
            return;
        }
        oqVar.fou();
        this.fou = null;
    }

    public long nze() {
        oq oqVar = this.fou;
        if (oqVar != null) {
            return oqVar.dgq() + this.fou.rjo();
        }
        return 0L;
    }

    public oq oq() {
        return this.fou;
    }

    public boolean rhi() {
        oq oqVar = this.fou;
        return (oqVar == null || oqVar.ubx() == null || !this.fou.ubx().rjo()) ? false : true;
    }

    public boolean rjo() {
        oq oqVar = this.fou;
        return oqVar != null && oqVar.suf();
    }

    public long suf() {
        oq oqVar = this.fou;
        if (oqVar != null) {
            return oqVar.rjo();
        }
        return 0L;
    }

    public void syt() {
        try {
            if (csi()) {
                this.fou.oq();
            }
        } catch (Throwable th) {
            fax.bob("TTAppOpenVideoManager", "open_ad", "AppOpenVideoManager onPause throw Exception :" + th.getMessage());
        }
    }

    public void ubx() {
        oq oqVar = this.fou;
        if (oqVar != null) {
            oqVar.bob();
        }
    }

    public void vvw() {
        oq oqVar = this.fou;
        if (oqVar == null) {
            return;
        }
        this.kq = null;
        oqVar.fou();
        this.fou = null;
    }

    public long wki() {
        oq oqVar = this.fou;
        if (oqVar != null) {
            return oqVar.rhi();
        }
        return 0L;
    }

    public boolean kq() {
        com.bytedance.sdk.openadsdk.core.wki.kq.oq oqVarKq = uml.kq(CacheDirFactory.getICacheDir(0).oq(), this.bob);
        oqVarKq.oq(this.bob.dra());
        oqVarKq.oq(this.oq.getWidth());
        oqVarKq.bob(this.oq.getHeight());
        oqVarKq.bob(this.bob.jnr());
        oqVarKq.kq(0L);
        oqVarKq.kq(true);
        return this.fou.kq(oqVarKq);
    }

    public void kq(boolean z2) {
        this.csi = z2;
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
        oq oqVar = this.fou;
        if (oqVar != null) {
            oqVar.kq(kqVar);
        }
    }

    public boolean kq(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.kq kqVar, uml umlVar) {
        kq(frameLayout, umlVar);
        kq(kqVar);
        try {
            return kq();
        } catch (Throwable th) {
            fax.bob("TTAppOpenVideoManager", "open_ad", "ttAppOpenAd playVideo error: " + th.getMessage());
            return false;
        }
    }

    public boolean kq(float f) {
        try {
            oq oqVar = this.fou;
            if (oqVar != null) {
                return oqVar.kq(f);
            }
            return false;
        } catch (Throwable th) {
            fax.bob("TTAppOpenVideoManager", "open_ad", "setPlaybackSpeed error: " + th.getMessage());
            return false;
        }
    }

    public void kq(int i) {
        if (this.fou != null) {
            nze.kq kqVar = new nze.kq();
            kqVar.oq(wki());
            kqVar.fou(nze());
            kqVar.bob(suf());
            kqVar.bob(i);
            kqVar.fou(this.fou.syt());
            kqVar.kq(this.fou.sns());
            this.fou.kq(kqVar);
        }
    }
}
