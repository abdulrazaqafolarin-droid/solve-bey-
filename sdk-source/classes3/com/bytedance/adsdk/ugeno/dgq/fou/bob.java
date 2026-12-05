package com.bytedance.adsdk.ugeno.dgq.fou;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.adsdk.ugeno.core.rhi;
import com.bytedance.adsdk.ugeno.core.ubx;
import com.bytedance.adsdk.ugeno.csi;
import com.bytedance.adsdk.ugeno.rjo.fou;
import com.bytedance.adsdk.ugeno.rjo.syt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends com.bytedance.adsdk.ugeno.oq.bob<kq> {
    protected ImageView.ScaleType et;
    private int iaf;
    protected boolean jwr;
    protected String kq;
    private float oz;
    protected String rxz;
    private float zp;

    public bob(Context context) {
        super(context);
        this.et = ImageView.ScaleType.FIT_XY;
        this.iaf = -1;
        this.oz = -1.0f;
        this.zp = -1.0f;
    }

    private void dgq() {
        if (TextUtils.isEmpty(this.kq)) {
            return;
        }
        ((kq) this.csi).setImageDrawable(null);
        if (this.kq.startsWith("local://")) {
            try {
                String strReplace = this.kq.replace("local://", "");
                if (TextUtils.equals(bob(), "raw")) {
                    ((kq) this.csi).setImageResource(fou.kq(this.oq, strReplace));
                    return;
                } else {
                    ((kq) this.csi).setImageResource(fou.oq(this.oq, strReplace));
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        if (!this.kq.startsWith("@")) {
            nn();
            return;
        }
        try {
            ((kq) this.csi).setImageResource(Integer.parseInt(this.kq.substring(1)));
        } catch (Exception unused2) {
        }
    }

    private void nn() {
        if (this.oz > 0.0f) {
            csi.kq().oq().kq(this.dgq, this.kq, new com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.1
                @Override // com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq
                public void kq(Bitmap bitmap) {
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn != null) {
                            rhi unused = ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn != null) {
                        rhi unused2 = ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn;
                    }
                    final Bitmap bitmapKq = syt.kq(((com.bytedance.adsdk.ugeno.oq.bob) bob.this).oq, bitmap, (int) bob.this.oz);
                    if (bitmapKq != null) {
                        syt.kq(new Runnable() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((kq) ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).csi).setImageBitmap(bitmapKq);
                            }
                        });
                    }
                    bob bobVar = bob.this;
                    if (bobVar.jwr || bobVar.zp > 0.0f) {
                        Bitmap bitmapKq2 = syt.kq(((com.bytedance.adsdk.ugeno.oq.bob) bob.this).oq, bitmap, bob.this.zp > 0.0f ? (int) bob.this.zp : 10);
                        if (bitmapKq2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.oq.bob) bob.this).oq.getResources(), bitmapKq2);
                            syt.kq(new Runnable() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((kq) ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).csi).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.kq kqVarOq = csi.kq().oq();
        ubx ubxVar = this.dgq;
        String str = this.kq;
        T t2 = this.csi;
        kqVarOq.kq(ubxVar, str, (ImageView) t2, ((kq) t2).getWidth(), ((kq) this.csi).getHeight(), new com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.2
            @Override // com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq
            public void kq(Bitmap bitmap) {
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn != null) {
                        rhi unused = ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn;
                    }
                } else if (((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn != null) {
                    rhi unused2 = ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).evn;
                }
            }
        });
        if (this.jwr || this.zp > 0.0f) {
            csi.kq().oq().kq(this.dgq, this.kq, new com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.3
                @Override // com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq
                public void kq(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapKq = syt.kq(((com.bytedance.adsdk.ugeno.oq.bob) bob.this).oq, bitmap, bob.this.zp > 0.0f ? (int) bob.this.zp : 10);
                    syt.kq(new Runnable() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapKq != null) {
                                ((kq) ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).csi).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.oq.bob) bob.this).oq.getResources(), bitmapKq));
                            }
                        }
                    });
                }
            });
        }
    }

    private ImageView.ScaleType suf(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            case "fill":
            case "fitXY":
            default:
                return scaleType;
        }
    }

    public String bob() {
        return this.rxz;
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    /* JADX INFO: renamed from: fou, reason: merged with bridge method [inline-methods] */
    public kq kq() {
        kq kqVar = new kq(this.oq);
        kqVar.kq(this);
        return kqVar;
    }

    public void nze(String str) {
        this.kq = str;
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        dgq();
        ((kq) this.csi).setScaleType(this.et);
        ((kq) this.csi).setBorderColor(this.qip);
        ((kq) this.csi).setCornerRadius(this.syw);
        ((kq) this.csi).setBorderWidth(this.ea);
        int i = this.iaf;
        if (i != -1) {
            ((kq) this.csi).setColorFilter(i);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob, com.bytedance.adsdk.ugeno.fou
    public void rjo() {
        super.rjo();
        ((kq) this.csi).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.dgq.fou.bob.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((kq) ((com.bytedance.adsdk.ugeno.oq.bob) bob.this).csi).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !com.bumptech.glide.load.resource.drawable.a.a(drawable)) {
                    return;
                }
                b.a(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob, com.bytedance.adsdk.ugeno.fou
    public void syt() {
        super.syt();
        Drawable drawable = ((kq) this.csi).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !com.bumptech.glide.load.resource.drawable.a.a(drawable)) {
            return;
        }
        b.a(drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
        }
        super.kq(str, str2);
        str.hashCode();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.et = suf(str2);
                break;
            case "imageBlur":
                this.oz = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, -1.0f);
                break;
            case "isBgGaussianBlur":
                this.jwr = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, false);
                break;
            case "src":
                this.kq = str2;
                break;
            case "tintColor":
                this.iaf = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                break;
            case "imageBgBlur":
                this.zp = com.bytedance.adsdk.ugeno.rjo.bob.kq(str2, -1.0f);
                break;
        }
    }
}
