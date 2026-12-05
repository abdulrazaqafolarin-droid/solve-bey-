package com.bytedance.adsdk.ugeno.kq.kq;

import android.animation.PropertyValuesHolder;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends kq {
    private String bob;
    private float csi;
    private PorterDuffXfermode dgq;
    private float fou;
    private LinearGradient nn;
    private View rhi;
    private Paint rjo;
    private Paint syt;
    private Matrix ubx;

    public bob(com.bytedance.adsdk.ugeno.oq.bob bobVar, JSONObject jSONObject) {
        super(bobVar, jSONObject);
        this.rhi = this.oq.ubx();
        Paint paint = new Paint();
        this.rjo = paint;
        paint.setAntiAlias(true);
        this.rhi.setLayerType(2, null);
        this.dgq = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.syt = new Paint();
        this.ubx = new Matrix();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void bob(Canvas canvas) {
        byte b;
        try {
            if (this.oq.oxe() <= 0.0f) {
                this.rjo.setXfermode(this.dgq);
                canvas.drawRect(0.0f, 0.0f, this.fou, this.csi, this.rjo);
                return;
            }
            int iOxe = (int) (this.fou * this.oq.oxe());
            int iOxe2 = (int) (this.csi * this.oq.oxe());
            this.rjo.setXfermode(this.dgq);
            String str = this.bob;
            switch (str.hashCode()) {
                case -1383228885:
                    if (!str.equals("bottom")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 115029:
                    if (!str.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case 3317767:
                    if (!str.equals(ViewHierarchyConstants.DIMENSION_LEFT_KEY)) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 108511772:
                    if (!str.equals("right")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                float f = iOxe;
                canvas.drawRect(f, 0.0f, this.fou, this.csi, this.rjo);
                this.ubx.setTranslate(f, this.csi);
                this.nn.setLocalMatrix(this.ubx);
                this.syt.setShader(this.nn);
                if (this.oq.oxe() <= 1.0f && this.oq.oxe() > 0.9f) {
                    this.syt.setAlpha((int) (255.0f - (this.oq.oxe() * 255.0f)));
                }
                canvas.drawRect(0.0f, 0.0f, f, this.csi, this.syt);
                return;
            }
            if (b == 1) {
                float f2 = iOxe;
                canvas.drawRect(0.0f, 0.0f, this.fou - f2, this.csi, this.rjo);
                this.ubx.setTranslate(this.fou - f2, 0.0f);
                this.nn.setLocalMatrix(this.ubx);
                this.syt.setShader(this.nn);
                if (this.oq.oxe() <= 1.0f && this.oq.oxe() > 0.9f) {
                    this.syt.setAlpha((int) (255.0f - (this.oq.oxe() * 255.0f)));
                }
                float f3 = this.fou;
                canvas.drawRect(f3, this.csi, f3 - f2, 0.0f, this.syt);
                return;
            }
            if (b == 2) {
                float f4 = iOxe2;
                canvas.drawRect(0.0f, f4, this.fou, this.csi, this.rjo);
                this.ubx.setTranslate(0.0f, f4);
                this.nn.setLocalMatrix(this.ubx);
                this.syt.setShader(this.nn);
                if (this.oq.oxe() <= 1.0f && this.oq.oxe() > 0.9f) {
                    this.syt.setAlpha((int) (255.0f - (this.oq.oxe() * 255.0f)));
                }
                canvas.drawRect(0.0f, 0.0f, this.fou, f4, this.syt);
                return;
            }
            if (b != 3) {
                return;
            }
            float f5 = iOxe2;
            canvas.drawRect(0.0f, 0.0f, this.fou, this.csi - f5, this.rjo);
            this.ubx.setTranslate(0.0f, this.csi - f5);
            this.nn.setLocalMatrix(this.ubx);
            this.syt.setShader(this.nn);
            if (this.oq.oxe() <= 1.0f && this.oq.oxe() > 0.9f) {
                this.syt.setAlpha((int) (255.0f - (this.oq.oxe() * 255.0f)));
            }
            float f6 = this.fou;
            float f7 = this.csi;
            canvas.drawRect(f6, f7, 0.0f, f7 - f5, this.syt);
        } catch (Throwable th) {
            Log.e("BaseEffectWrapper", th.getMessage());
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void kq(Canvas canvas) {
        bob(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void oq() {
        this.bob = this.kq.optString("direction", ViewHierarchyConstants.DIMENSION_LEFT_KEY);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void kq(int i, int i2) {
        this.fou = i;
        this.csi = i2;
        String str = this.bob;
        str.hashCode();
        switch (str) {
            case "bottom":
                this.nn = new LinearGradient(0.0f, -this.csi, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "top":
                this.nn = new LinearGradient(0.0f, this.csi, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "left":
                this.nn = new LinearGradient(this.fou, 0.0f, 0.0f, 0.0f, 0, -1, Shader.TileMode.CLAMP);
                break;
            case "right":
                this.nn = new LinearGradient(-this.fou, 0.0f, 0.0f, this.csi, 0, -1, Shader.TileMode.CLAMP);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public void oq(Canvas canvas) {
        bob(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.kq.kq.kq
    public List<PropertyValuesHolder> bob() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PropertyValuesHolder.ofFloat("rubIn", 0.0f, 1.0f));
        arrayList.add(PropertyValuesHolder.ofFloat(com.bytedance.adsdk.ugeno.kq.csi.ALPHA.oq(), 0.0f, 1.0f));
        return arrayList;
    }
}
