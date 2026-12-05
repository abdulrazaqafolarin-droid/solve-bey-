package com.bytedance.adsdk.ugeno.dgq.kq;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.csi;
import com.bytedance.adsdk.ugeno.dgq.rhi.oq;
import com.bytedance.adsdk.ugeno.oq.bob;
import com.bytedance.adsdk.ugeno.rjo.fou;
import com.bytedance.adsdk.ugeno.rjo.syt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends oq {
    private String iaf;
    private String jwr;
    private int kfr;
    private String oz;
    private String rxz;
    private boolean vt;
    private com.bytedance.adsdk.ugeno.rjo.kq.C0022kq ymy;
    private boolean yo;
    private int zp;

    public kq(Context context) {
        super(context);
        this.rxz = "row";
    }

    private void fou() {
        if (TextUtils.isEmpty(this.jwr)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setCompoundDrawables(null, null, null, null);
        if (!this.jwr.startsWith("local://")) {
            csi.kq().oq().kq(this.dgq, this.jwr, new com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq() { // from class: com.bytedance.adsdk.ugeno.dgq.kq.kq.1
                @Override // com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq
                public void kq(final Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    syt.kq(new Runnable() { // from class: com.bytedance.adsdk.ugeno.dgq.kq.kq.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            kq.this.oq(new BitmapDrawable(((bob) kq.this).oq.getResources(), bitmap));
                        }
                    });
                }
            });
            return;
        }
        try {
            String strReplace = this.jwr.replace("local://", "");
            Context context = this.oq;
            oq(syt.kq(context, fou.oq(context, strReplace)));
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.dgq.rhi.oq, com.bytedance.adsdk.ugeno.oq.bob
    public void oq() {
        super.oq();
        fou();
        ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void tvh() {
        super.tvh();
        if (this.vt) {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setTextColor(this.kfr);
        }
        if (this.yo) {
            if (this.aqe) {
                kq(this.ymy);
            } else {
                fou(this.zp);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oq.bob
    public void wbn() {
        super.wbn();
        if (this.vt) {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setTextColor(((oq) this).et);
        }
        if (this.yo) {
            if (this.aqe) {
                kq(this.ul);
            } else {
                fou(this.yyl);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.dgq.rhi.oq, com.bytedance.adsdk.ugeno.oq.bob
    public void kq(String str, String str2) {
        super.kq(str, str2);
        str.hashCode();
        switch (str) {
            case "direction":
                this.rxz = str2;
                break;
            case "highlightTextColor":
            case "highlightedTextColor":
                this.kfr = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                this.vt = true;
                break;
            case "image":
                this.jwr = str2;
                break;
            case "highlightImage":
                this.iaf = str2;
                break;
            case "highlightBackgroundColor":
                if (com.bytedance.adsdk.ugeno.rjo.kq.bob(str2)) {
                    this.aqe = true;
                    this.ymy = com.bytedance.adsdk.ugeno.rjo.kq.oq(str2);
                } else {
                    this.zp = com.bytedance.adsdk.ugeno.rjo.kq.kq(str2);
                    this.aqe = false;
                }
                this.yo = true;
                break;
            case "highlightBackgroundImage":
                this.oz = str2;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    public void oq(Drawable drawable) {
        byte b;
        if (drawable == null) {
            return;
        }
        switch (this.rxz) {
            case "column_reverse":
                b = 2;
                break;
            case "column":
                b = 1;
                break;
            case "row_reverse":
                b = 0;
                break;
            case "row":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
            return;
        }
        if (b == 1) {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (b != 2) {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((com.bytedance.adsdk.ugeno.dgq.rhi.kq) this.csi).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
