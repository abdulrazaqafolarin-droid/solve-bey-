package com.bytedance.sdk.openadsdk.core.ubx.oq.csi;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.fou;
import com.bytedance.adsdk.ugeno.oq.bob;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.adsdk.ugeno.oq.kq<kq> {
    private int et;
    private JSONArray jwr;
    private int rxz;

    public oq(Context context) {
        super(context);
        this.et = 0;
        this.rxz = 0;
    }

    private void bob() {
        List<bob<View>> list = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq;
        if (list == null || list.isEmpty()) {
            return;
        }
        bob<View> bobVar = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.get(0);
        if (this.jwr == null) {
            return;
        }
        for (int i = 0; i < this.jwr.length(); i++) {
            vvw vvwVar = new vvw(this.oq);
            vvwVar.kq(this.pw);
            try {
                JSONObject jSONObjectOptJSONObject = this.jwr.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    if (jSONObjectOptJSONObject.has("$chunk")) {
                        this.fou.put("$item", jSONObjectOptJSONObject.optJSONArray("$chunk"));
                    } else {
                        this.fou.put("$item", jSONObjectOptJSONObject);
                    }
                    ((kq) this.csi).kq(vvwVar.kq(bobVar.fgm(), this.fou, (JSONObject) null));
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void fou() {
        for (int i = 0; i < ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.size(); i++) {
            bob<View> bobVar = ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.get(i);
            if (bobVar != null) {
                vvw vvwVar = new vvw(this.oq);
                vvwVar.kq(this.pw);
                ((kq) this.csi).kq(vvwVar.kq(bobVar.fgm(), this.fou, (JSONObject) null));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T extends android.view.View, android.view.View] */
    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public View kq() {
        try {
            kq kqVar = new kq(this.oq);
            this.csi = kqVar;
            kqVar.kq((fou) this);
        } catch (Throwable unused) {
            this.csi = new View(this.oq);
        }
        return this.csi;
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq, com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        T t2 = this.csi;
        if (t2 instanceof kq) {
            ((kq) t2).setOrientation(this.et);
            ((kq) this.csi).kq(this);
            if (this.rxz == 1) {
                fou();
            } else {
                bob();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        super.kq(str, str2);
        if (TextUtils.isEmpty(str)) {
        }
        str.hashCode();
        switch (str) {
            case "driveMode":
                this.rxz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, 0);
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
            case "dataList":
                this.jwr = com.bytedance.adsdk.ugeno.rjo.oq.kq(str2, (JSONArray) null);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq
    public void kq(bob bobVar) {
        if (bobVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.add(bobVar);
    }

    @Override // com.bytedance.adsdk.ugeno.oq.kq
    public void kq(bob bobVar, ViewGroup.LayoutParams layoutParams) {
        if (bobVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.oq.kq) this).kq.add(bobVar);
    }
}
