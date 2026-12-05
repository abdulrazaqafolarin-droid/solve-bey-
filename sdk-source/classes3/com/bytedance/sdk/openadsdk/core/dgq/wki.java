package com.bytedance.sdk.openadsdk.core.dgq;

import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki implements com.bytedance.adsdk.ugeno.core.wcx, com.bytedance.sdk.component.adexpress.oq.dgq {
    private final com.bytedance.sdk.openadsdk.core.model.uml bob;
    private long csi;
    private final String fou;
    private final com.bytedance.sdk.openadsdk.fou.fou.csi kq;
    private final String oq;
    private boolean rhi;

    public wki(com.bytedance.sdk.openadsdk.fou.fou.csi csiVar, String str, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str2, boolean z2) {
        this.kq = csiVar;
        this.oq = str;
        this.fou = str2;
        this.bob = umlVar;
        this.rhi = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void bob(int i) {
        if (i == 3) {
            this.kq.fou("dynamic_sub_analysis2_end");
        } else {
            this.kq.fou("dynamic_sub_analysis_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void csi() {
        this.kq.oq();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void dgq() {
        this.kq.nze();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void fou() {
        this.kq.kq();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void nn() {
        this.kq.oq();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void rhi(int i) {
        final String str;
        System.currentTimeMillis();
        if (i == 3) {
            this.kq.rjo("dynamic_render2_success");
            str = "dynamic2_render";
        } else {
            this.kq.rjo("dynamic_render_success");
            str = "dynamic_backup_native_render";
        }
        this.kq.kq(true);
        nz.oq(new com.bytedance.sdk.component.syt.syt("dynamic_success") { // from class: com.bytedance.sdk.openadsdk.core.dgq.wki.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.fou.bob.oq(wki.this.bob, wki.this.oq, str, (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void rjo() {
        this.kq.kq(true);
        this.kq.wki();
        nz.oq(new com.bytedance.sdk.component.syt.syt("native_success") { // from class: com.bytedance.sdk.openadsdk.core.dgq.wki.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.fou.bob.oq(wki.this.bob, wki.this.oq, "dynamic_backup_render", (JSONObject) null);
            }
        }, 10);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void syt() {
        this.kq.suf();
    }

    public void ubx() {
        this.kq.ubx();
        this.kq.vvw();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void csi(int i) {
        if (i == 3) {
            this.kq.fou("dynamic_sub_render2_end");
        } else {
            this.kq.fou("dynamic_sub_render_end");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void fou(int i) {
        if (i == 3) {
            this.kq.fou("dynamic_sub_render2_start");
        } else {
            this.kq.fou("dynamic_sub_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void kq(boolean z2) {
        this.kq.kq(z2 ? 1 : 0);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void oq(int i) {
        if (i == 3) {
            this.kq.fou("dynamic_sub_analysis2_start");
        } else {
            this.kq.fou("dynamic_sub_analysis_start");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.wcx
    public void bob() {
        this.kq.csi("ugen_sub_render_start");
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void kq(int i, String str) {
        this.kq.kq(i, str);
        ubx.kq("Web", i, str, this.oq, this.fou, this.bob);
    }

    @Override // com.bytedance.adsdk.ugeno.core.wcx
    public void oq() {
        this.kq.csi("ugen_sub_analysis_end");
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void kq(int i) {
        this.csi = System.currentTimeMillis();
        if (i == 3) {
            this.kq.bob("dynamic_render2_start");
        } else {
            this.kq.bob("dynamic_render_start");
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void rhi() {
        this.kq.bob();
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.dgq
    public void kq(int i, int i2, String str, boolean z2) {
        if (!z2) {
            this.kq.kq(true);
        }
        if (i == 3) {
            this.kq.oq(i2, "dynamic_render2_error");
        } else {
            this.kq.oq(i2, "dynamic_render_error");
        }
        ubx.kq("NDR", i2, str, this.oq, this.fou, this.bob);
    }

    @Override // com.bytedance.adsdk.ugeno.core.wcx
    public void kq() {
        this.kq.kq("ugen_render_start", this.rhi);
        this.kq.csi("ugen_sub_analysis_start");
    }

    @Override // com.bytedance.adsdk.ugeno.core.wcx
    public void kq(com.bytedance.adsdk.ugeno.core.sns snsVar) {
        if (snsVar.kq() == 0) {
            this.kq.csi("ugen_sub_render_end");
            this.kq.rhi("ugen_render_success");
        } else {
            this.kq.bob(snsVar.kq(), "ugen_render_error");
            ubx.kq("UGen", snsVar.kq(), snsVar.oq(), this.oq, this.fou, this.bob);
        }
        this.kq.kq(true);
    }
}
