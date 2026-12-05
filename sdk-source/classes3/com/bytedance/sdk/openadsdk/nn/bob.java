package com.bytedance.sdk.openadsdk.nn;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements mxq {
    private mxq bob;
    private final WeakReference<ImageView> kq;
    private final String oq = "ImageLoaderToViewWrapper";

    private bob(ImageView imageView, mxq mxqVar) {
        this.kq = new WeakReference<>(imageView);
        this.bob = mxqVar;
    }

    public static mxq kq(uml umlVar, String str, ImageView imageView) {
        return new oq(umlVar, str, new bob(imageView));
    }

    public static mxq kq(uml umlVar, String str, ImageView imageView, mxq mxqVar) {
        return new oq(umlVar, str, new bob(imageView, mxqVar));
    }

    private bob(ImageView imageView) {
        this.kq = new WeakReference<>(imageView);
    }

    @Override // com.bytedance.sdk.component.csi.mxq
    public void kq(ubx ubxVar) {
        final ImageView imageView = this.kq.get();
        if (imageView != null) {
            final Object objOq = ubxVar.oq();
            if (objOq instanceof Bitmap) {
                if (nz.rhi()) {
                    imageView.setImageBitmap((Bitmap) objOq);
                } else {
                    suf.bob().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.nn.bob.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap((Bitmap) objOq);
                        }
                    });
                }
                mxq mxqVar = this.bob;
                if (mxqVar != null) {
                    mxqVar.kq(ubxVar);
                    return;
                }
                return;
            }
            if (objOq instanceof Drawable) {
                if (nz.rhi()) {
                    kq(objOq, imageView);
                } else {
                    suf.bob().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.nn.bob.2
                        @Override // java.lang.Runnable
                        public void run() {
                            bob.this.kq(objOq, imageView);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(Object obj, ImageView imageView) {
        if (Build.VERSION.SDK_INT >= 28 && a.a(obj)) {
            b.a(obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    @Override // com.bytedance.sdk.component.csi.mxq
    public void kq(int i, String str, @Nullable Throwable th) {
        mxq mxqVar = this.bob;
        if (mxqVar != null) {
            mxqVar.kq(i, str, th);
        }
    }
}
