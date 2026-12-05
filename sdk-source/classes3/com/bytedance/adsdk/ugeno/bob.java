package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.rjo.syt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Deprecated
public class bob extends com.bytedance.adsdk.ugeno.oq.kq<com.bytedance.adsdk.ugeno.rhi.oq> {
    private JSONArray aed;
    private String et;
    private float fsp;
    private float iaf;
    private float job;
    private com.bytedance.adsdk.ugeno.oq.bob ju;
    private boolean jwr;
    private int kfr;
    private float oyl;
    private float oz;
    private boolean rxz;
    private int vt;
    private boolean ymy;
    private float yo;
    private String zp;

    public bob(Context context) {
        super(context);
        this.jwr = true;
        this.rxz = true;
        this.iaf = 0.0f;
        this.oz = 2000.0f;
        this.zp = "normal";
        this.ymy = true;
        this.kfr = Color.parseColor("#666666");
        this.vt = Color.parseColor("#ffffff");
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void kq(JSONObject jSONObject) {
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq, com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        JSONArray jSONArray = this.aed;
        if (jSONArray == null || jSONArray.length() <= 0) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).rjo((int) this.job).syt((int) this.fsp).dgq((int) this.oyl).bob(this.ymy).csi(this.vt).rhi(this.kfr).bob(this.zp).fou(this.jwr).csi(this.yo).kq(this.rxz).fou((int) this.oz).bob(this.ymy);
        for (int i = 0; i < this.aed.length(); i++) {
            vvw vvwVar = new vvw(this.oq);
            vvwVar.kq(this.pw);
            com.bytedance.adsdk.ugeno.oq.bob<View> bobVarOq = vvwVar.oq(this.ju.fgm(), (com.bytedance.adsdk.ugeno.oq.bob<View>) null);
            vvwVar.oq(this.aed.optJSONObject(i));
            ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).kq(bobVarOq);
        }
        if (this.rxz) {
            ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).bob();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public View kq() {
        com.bytedance.adsdk.ugeno.rhi.oq oqVar = new com.bytedance.adsdk.ugeno.rhi.oq(this.oq);
        this.csi = oqVar;
        oqVar.kq((fou) this);
        return this.csi;
    }

    public void kq(com.bytedance.adsdk.ugeno.rhi.bob bobVar) {
        T t2 = this.csi;
        if (t2 != 0) {
            ((com.bytedance.adsdk.ugeno.rhi.oq) t2).setOnPageChangeListener(bobVar);
        }
    }

    public void kq(int i) {
        T t2 = this.csi;
        if (t2 != 0) {
            ((com.bytedance.adsdk.ugeno.rhi.oq) t2).wki(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        this.ju = bobVar;
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        super.kq(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "delayStart":
                this.iaf = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f);
                break;
            case "indicatorColor":
                this.kfr = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                break;
            case "nextMargin":
                this.oyl = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "effect":
                this.zp = str2;
                break;
            case "direction":
                this.et = str2;
                break;
            case "indicator":
                this.ymy = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "previousMargin":
                this.fsp = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "loop":
                this.jwr = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "speed":
                this.oz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 500.0f);
                break;
            case "pageCount":
                this.yo = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 1.0f);
                break;
            case "pageMargin":
                this.job = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.vt = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                break;
            case "autoplay":
                this.rxz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "dataList":
                this.aed = com.bytedance.adsdk.ugeno.rjo.oq.kq(str2, (JSONArray) null);
                break;
        }
    }
}
