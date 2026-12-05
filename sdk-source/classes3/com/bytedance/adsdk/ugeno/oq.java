package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.fou.dgq;
import com.bytedance.adsdk.ugeno.fou.rhi;
import com.bytedance.adsdk.ugeno.rjo.syt;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.adsdk.ugeno.oq.kq<com.bytedance.adsdk.ugeno.rhi.oq> implements com.bytedance.adsdk.ugeno.rhi.bob {
    private float aed;
    private boolean ax;
    private float ayo;
    private int et;
    private int fsp;
    private float iaf;
    private int job;
    private boolean ju;
    private int jvy;
    private boolean jwr;
    private float kfr;
    private boolean kiq;
    private String oyl;
    private float oz;
    private int qvq;
    private boolean rxz;
    private float tk;
    private boolean vdk;
    private JSONArray vi;
    private float vt;
    private float wqw;
    private float xb;
    private int xgx;
    private String ymy;
    private float yo;
    private boolean ze;
    private String zp;

    public oq(Context context) {
        super(context);
        this.et = 0;
        this.jwr = true;
        this.rxz = true;
        this.iaf = 500.0f;
        this.oz = 2000.0f;
        this.zp = "slide";
        this.ymy = "dot";
        this.kfr = 8.0f;
        this.vt = 8.0f;
        this.yo = 50.0f;
        this.aed = 90.0f;
        this.ju = false;
        this.job = Color.parseColor("#666666");
        this.fsp = Color.parseColor("#ffffff");
        this.oyl = "row";
        this.wqw = 1.0f;
        this.xb = 0.0f;
        this.ayo = 0.0f;
        this.tk = 0.0f;
        this.xgx = 0;
        this.qvq = 0;
        this.vdk = true;
        this.ze = false;
        this.kiq = true;
        float fKq = syt.kq(this.oq, 8.0f);
        this.kfr = fKq;
        this.vt = fKq;
    }

    private int ea() {
        if (this.xgx == 1) {
            List<com.bytedance.adsdk.ugeno.oq.bob<View>> list = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.vi;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    private void pms() {
        List<com.bytedance.adsdk.ugeno.oq.bob<View>> list = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq;
        if (list == null || list.isEmpty()) {
            return;
        }
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.get(0);
        if (this.vi == null) {
            return;
        }
        for (int i = 0; i < this.vi.length(); i++) {
            vvw vvwVar = new vvw(this.oq);
            kq(vvwVar);
            vvwVar.kq(this.pw);
            try {
                JSONObject jSONObjectOptJSONObject = this.vi.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.fou.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.fou.put("$item", jSONObjectOptJSONObject);
                    }
                    ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).kq(vvwVar.kq(bobVar.fgm(), this.fou, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void rjo(int i) {
        if (this.ldy == null) {
            return;
        }
        if (this.jvy == 0 && i == ea() - 1) {
            this.ldy.kq("SwiperView://reloop", 1);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
        }
        if (this.jvy == ea() - 1 && i == 0) {
            this.ldy.kq("SwiperView://reloop", 0);
            Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
        }
    }

    private void syt(int i) {
        dgq dgqVar = this.ldy;
        if (dgqVar == null) {
            return;
        }
        dgqVar.kq("SwiperView://slide", Integer.valueOf(this.jvy), Integer.valueOf(i), Integer.valueOf(!this.ax ? 1 : 0));
    }

    private void xp() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.size(); i++) {
            com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.get(i);
            if (bobVar != null) {
                vvw vvwVar = new vvw(this.oq);
                kq(vvwVar);
                vvwVar.kq(this.pw);
                ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).kq(vvwVar.kq(bobVar.fgm(), this.fou, (JSONObject) null));
            }
        }
    }

    public void bob() {
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).wki(((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).getCurrentItem() + 1);
    }

    public void fou() {
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).wki(((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).getCurrentItem() - 1);
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public View kq() {
        com.bytedance.adsdk.ugeno.rhi.oq oqVar = new com.bytedance.adsdk.ugeno.rhi.oq(this.oq);
        this.csi = oqVar;
        oqVar.kq((fou) this);
        return this.csi;
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq, com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).bob((int) this.iaf).csi(this.ze).kq(this.ymy).kq(this.kfr).oq(this.vt).bob(this.yo).fou(this.aed).oq(this.oyl).kq(this.et).oq().fou(this.jwr).kq(this.rxz).oq((int) this.iaf).fou((int) this.oz).oq(this.vdk).bob(this.ju).rhi(this.job).csi(this.fsp).syt((int) this.ayo).dgq((int) this.tk).rjo((int) this.xb).csi(this.wqw).bob(this.zp).wki(this.qvq);
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).setOnPageChangeListener(this);
        if (this.xgx == 1) {
            xp();
        } else {
            pms();
        }
        ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).bob();
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        if (bobVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.add(bobVar);
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, ViewGroup.LayoutParams layoutParams) {
        if (bobVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.add(bobVar);
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        super.kq(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "startIndex":
                this.qvq = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0);
                break;
            case "indicatorColor":
                this.job = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2, this.job);
                break;
            case "indicatorStyle":
                this.ymy = str2;
                break;
            case "indicatorWidth":
                this.kfr = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 8.0f));
                break;
            case "indicatorHeight":
                this.vt = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 8.0f));
                break;
            case "nextMargin":
                this.tk = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "driveMode":
                this.xgx = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0);
                break;
            case "effect":
                this.zp = str2;
                break;
            case "direction":
                if (TextUtils.equals(str2, "vertical")) {
                    this.et = 1;
                    break;
                } else {
                    this.et = 0;
                    break;
                }
                break;
            case "disableOnInteraction":
                this.ze = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, false);
                break;
            case "indicator":
                this.ju = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, false);
                break;
            case "indicatorX":
                this.yo = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 50.0f);
                break;
            case "indicatorY":
                this.aed = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 90.0f);
                break;
            case "previousMargin":
                this.ayo = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "loop":
                this.jwr = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "delay":
                this.oz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 2000.0f);
                break;
            case "speed":
                this.iaf = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 500.0f);
                break;
            case "indicatorDirection":
                this.oyl = str2;
                break;
            case "allowTouchMove":
                this.vdk = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "pageCount":
                this.wqw = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 1.0f);
                break;
            case "pageMargin":
                this.xb = syt.kq(this.oq, com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0.0f));
                break;
            case "indicatorSelectedColor":
                this.fsp = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2, this.fsp);
                break;
            case "autoplay":
                this.rxz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, true);
                break;
            case "dataList":
                this.vi = com.bytedance.adsdk.ugeno.rjo.oq.kq(str2, (JSONArray) null);
                break;
        }
    }

    public void kq(int i) {
        if (((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.rhi.oq) this.csi).wki(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.rhi.bob
    public void kq(boolean z2, int i, float f, int i2) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z2 + "; position=" + i + "; positionOffset=" + f + "; positionOffsetPixels=" + i2);
        kq(z2, i, f);
    }

    @Override // com.bytedance.adsdk.ugeno.rhi.bob
    public void kq(boolean z2, int i, int i2, boolean z3, boolean z4) {
        if (this.jvy != i) {
            rjo(i);
            syt(i);
            this.jvy = i;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z2 + "; position=" + i + "; loopPosition=" + i2 + "; isFirst=" + z3 + "; isLast=" + z4);
    }

    @Override // com.bytedance.adsdk.ugeno.rhi.bob
    public void kq(boolean z2, int i) {
        if (i == 0) {
            if (!z2) {
                this.kiq = true;
            }
            this.ax = false;
        } else if (i == 1) {
            this.ax = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z2 + "; state=" + i);
    }

    private void kq(boolean z2, int i, float f) {
        if (this.ldy != null && !z2 && i == ea() - 1 && f == 0.0f && this.kiq) {
            this.ldy.kq("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.kiq = false;
        }
    }

    private void kq(vvw vvwVar) {
        if (this.ze) {
            vvwVar.kq(new com.bytedance.adsdk.ugeno.core.csi() { // from class: com.bytedance.adsdk.ugeno.oq.1
                @Override // com.bytedance.adsdk.ugeno.core.csi
                public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, List<rhi.kq> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && ((com.bytedance.adsdk.ugeno.oq.bob) oq.this).csi != null) {
                        ((com.bytedance.adsdk.ugeno.rhi.oq) ((com.bytedance.adsdk.ugeno.oq.bob) oq.this).csi).rhi();
                    }
                }
            });
        }
    }
}
