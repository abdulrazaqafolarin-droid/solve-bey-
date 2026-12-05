package com.bytedance.adsdk.ugeno.kq.kq;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends kq {
    private int bob;
    private int csi;
    private int fou;
    private Paint rhi;

    public oq(com.bytedance.adsdk.ugeno.oq.bob bobVar, JSONObject jSONObject) {
        super(bobVar, jSONObject);
        Paint paint = new Paint();
        this.rhi = paint;
        paint.setAntiAlias(true);
    }

    private void bob(Canvas canvas) {
        try {
            if (this.oq.ls() > 0.0f) {
                this.rhi.setColor(this.bob);
                this.rhi.setAlpha((int) ((1.0f - this.oq.ls()) * 255.0f));
                ((ViewGroup) this.oq.ubx().getParent()).setClipChildren(true);
                int i = this.fou;
                int i2 = this.csi;
                canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * this.oq.ls(), this.rhi);
            }
        } catch (Throwable th) {
            Log.d("BaseEffectWrapper", "ripple animation error " + th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void kq(Canvas canvas) {
        bob(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void oq() {
        this.bob = com.bytedance.adsdk.ugeno.rjo.kq.kq(this.kq.optString("backgroundColor"), -1);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void kq(int i, int i2) {
        this.fou = i / 2;
        this.csi = i2 / 2;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void oq(Canvas canvas) {
        bob(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public List<PropertyValuesHolder> bob() {
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(fou(), 0.0f, 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(propertyValuesHolderOfFloat);
        return arrayList;
    }
}
