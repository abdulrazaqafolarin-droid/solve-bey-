package com.bytedance.adsdk.ugeno.kq.kq;

import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.rjo.syt;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends kq {
    private static final float mxq;
    private static final float nze;
    private static final float sns;
    private static final float suf;
    private int bob;
    private Path csi;
    private float dgq;
    private Paint fou;
    private int nn;
    private com.bytedance.adsdk.ugeno.rjo.kq.C0022kq rhi;
    private int rjo;
    private int syt;
    private int ubx;
    private boolean vvw;
    private float wcx;
    private Path wki;

    static {
        float radians = (float) Math.toRadians(30.0d);
        suf = radians;
        nze = (float) Math.tan(radians);
        mxq = (float) Math.cos(radians);
        sns = (float) Math.sin(radians);
    }

    public fou(com.bytedance.adsdk.ugeno.oq.bob bobVar, JSONObject jSONObject) {
        super(bobVar, jSONObject);
        this.vvw = true;
        Paint paint = new Paint();
        this.fou = paint;
        paint.setAntiAlias(true);
        this.csi = new Path();
        this.dgq = this.oq.uml();
        this.wki = new Path();
    }

    private void bob(Canvas canvas) {
        LinearGradient linearGradient;
        try {
            if (this.oq.rz() > 0.0f) {
                int i = this.nn;
                float f = nze;
                float fRz = (i + (i * f)) * this.oq.rz();
                this.wki.reset();
                this.wki.moveTo(fRz, 0.0f);
                int i2 = this.ubx;
                float f2 = fRz - (i2 * f);
                this.wki.lineTo(f2, i2);
                this.wki.lineTo(f2 + this.bob, this.ubx);
                this.wki.lineTo(this.bob + fRz, 0.0f);
                this.wki.close();
                float f3 = this.wcx;
                float f4 = mxq * f3;
                float f5 = f3 * sns;
                if (!this.vvw || this.rhi == null) {
                    float f6 = fRz + f4;
                    int i3 = this.syt;
                    linearGradient = new LinearGradient(fRz, 0.0f, f6, f5, new int[]{i3, this.rjo, i3}, (float[]) null, Shader.TileMode.CLAMP);
                } else {
                    linearGradient = new LinearGradient(fRz, 0.0f, fRz + f4, f5, this.rhi.oq, (float[]) null, Shader.TileMode.CLAMP);
                }
                this.fou.setShader(linearGradient);
                Path path = this.csi;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                canvas.drawPath(this.wki, this.fou);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    @SuppressLint({"DrawAllocation"})
    public void kq(Canvas canvas) {
        bob(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void oq() {
        this.bob = (int) syt.kq(this.oq.ubx().getContext(), this.kq.optInt("shineWidth", 30));
        String strOptString = this.kq.optString("backgroundColor", "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))");
        String str = TextUtils.isEmpty(strOptString) ? "linear-gradient(90deg, rgba(255, 255, 255, 0), rgba(255, 255, 255, 0.25) 30%, rgba(255, 255, 255, 0.3) 50%, rgba(255, 255, 255, 0.25) 70%, rgba(255, 255, 255, 0))" : strOptString;
        if (str.startsWith("linear")) {
            this.rhi = com.bytedance.adsdk.ugeno.rjo.kq.oq(str);
        } else {
            int iKq = com.bytedance.adsdk.ugeno.rjo.kq.kq(str);
            this.rjo = iKq;
            this.syt = com.bytedance.adsdk.ugeno.rjo.kq.kq(iKq, 32);
            this.vvw = false;
        }
        this.wcx = mxq * this.bob;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void kq(int i, int i2) {
        this.nn = i;
        this.ubx = i2;
        try {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            Path path = this.csi;
            float f = this.dgq;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
        } catch (Throwable unused) {
        }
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
