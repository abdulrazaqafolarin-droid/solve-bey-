package com.bytedance.sdk.openadsdk.core.ubx.oq;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.adsdk.ugeno.dgq.rhi.oq {
    private String jwr;
    private String rxz;

    public oq(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.dgq.rhi.oq, com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        super.kq(str, str2);
        str.hashCode();
        if (str.equals("before")) {
            this.jwr = str2;
        } else if (str.equals("after")) {
            this.rxz = str2;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.dgq.rhi.oq, com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        if (TextUtils.isEmpty(this.rxz) || TextUtils.equals(this.rxz, "null")) {
            this.rxz = "";
        }
        if (TextUtils.isEmpty(this.jwr) || TextUtils.equals(this.jwr, "null")) {
            this.jwr = "";
        }
        String str = this.jwr + this.rxz;
        ((com.bytedance.adsdk.ugeno.dgq.rhi.oq) this).kq = str;
        ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setText(str);
        ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.dgq.rhi.oq
    public void suf(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
            str = "";
        }
        if (TextUtils.isEmpty(this.rxz) || TextUtils.equals(this.rxz, "null")) {
            this.rxz = "";
        }
        if (TextUtils.isEmpty(this.jwr) || TextUtils.equals(this.jwr, "null")) {
            this.jwr = "";
        }
        String str2 = this.jwr + str + this.rxz;
        ((com.bytedance.adsdk.ugeno.dgq.rhi.oq) this).kq = str2;
        ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setText(str2);
        try {
            float f = this.ktb ? this.ibd : this.ebt;
            float f2 = this.wf ? this.rs : this.ebt;
            float fMeasureText = ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).getPaint().measureText(((com.bytedance.adsdk.ugeno.dgq.rhi.oq) this).kq);
            if (fMeasureText >= 0.0f) {
                csi((int) (f + fMeasureText + f2));
            }
        } catch (Throwable unused) {
        }
    }
}
