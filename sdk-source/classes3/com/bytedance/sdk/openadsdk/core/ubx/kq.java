package com.bytedance.sdk.openadsdk.core.ubx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.a;
import com.bumptech.glide.load.resource.drawable.b;
import com.bytedance.sdk.component.csi.mxq;
import com.bytedance.sdk.component.csi.nn;
import com.bytedance.sdk.component.csi.ubx;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq implements com.bytedance.adsdk.ugeno.kq {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ubx.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0072kq {
        void kq(Drawable drawable);
    }

    public static class oq implements mxq {
        private final int bob;
        private final int fou;
        private final WeakReference<ImageView> kq;
        private final kq oq;

        public oq(ImageView imageView, kq kqVar, int i, int i2) {
            this.kq = new WeakReference<>(imageView);
            this.oq = kqVar;
            this.bob = i;
            this.fou = i2;
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.csi.mxq
        public void kq(ubx ubxVar) {
            try {
                final ImageView imageView = this.kq.get();
                if (imageView == null) {
                    return;
                }
                final Object objOq = ubxVar.oq();
                if (objOq instanceof Drawable) {
                    nz.kq((Runnable) new syt("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.oq.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && a.a(objOq)) {
                                b.a(objOq).start();
                            }
                            imageView.setImageDrawable((Drawable) objOq);
                        }
                    });
                    return;
                }
                if (!(objOq instanceof byte[])) {
                    if (objOq instanceof Bitmap) {
                        nz.kq((Runnable) new syt("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.oq.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objOq);
                            }
                        });
                    }
                } else {
                    if (ubxVar.csi()) {
                        if (Build.VERSION.SDK_INT <= 30) {
                            this.oq.kq((byte[]) objOq, imageView);
                            return;
                        } else {
                            this.oq.kq(imageView, (byte[]) objOq, this.bob, this.fou);
                            return;
                        }
                    }
                    if (this.oq.kq((byte[]) objOq)) {
                        this.oq.kq(imageView, (byte[]) objOq, this.bob, this.fou);
                        return;
                    }
                    final Bitmap bitmapKq = new com.bytedance.sdk.component.csi.fou.bob.oq.oq(this.bob, this.fou, imageView.getScaleType(), Bitmap.Config.RGB_565, this.bob, this.fou).kq((byte[]) objOq);
                    if (bitmapKq != null) {
                        nz.kq((Runnable) new syt("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.oq.2
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap(bitmapKq);
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                fax.bob("ImageLoaderProvider", th.getMessage());
            }
        }
    }

    private void oq(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap bitmapKq = new com.bytedance.sdk.component.csi.fou.bob.oq.oq(i, i2, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i, i2).kq(bArr);
        if (bitmapKq != null) {
            nz.kq((Runnable) new syt("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapKq);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable oq(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            boolean zBob = com.bytedance.sdk.openadsdk.multipro.oq.bob();
            File fileKq = rjo.kq(sns.kq(), zBob, zBob ? "UGEN_GIF_AD_CACHE/" : "/UGEN_GIF_CACHE/", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileKq);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileKq));
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return drawableDecodeDrawable;
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(sns.kq().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                }
                return bitmapDrawable;
            } catch (Throwable th) {
                th = th;
                try {
                    fax.kq("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    return null;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.kq
    public void kq(com.bytedance.adsdk.ugeno.core.ubx ubxVar, String str, ImageView imageView, int i, int i2, com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq interfaceC0018kq) {
        String strKq = fou.kq(str);
        nn nnVarBob = com.bytedance.sdk.openadsdk.nn.fou.kq(strKq).bob(1);
        kq(ubxVar, nnVarBob, strKq);
        nnVarBob.kq(new oq(imageView, this, i, i2), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final ImageView imageView, byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
                if (drawableDecodeDrawable != null) {
                    nz.kq((Runnable) new syt("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (a.a(drawableDecodeDrawable)) {
                                b.a(drawableDecodeDrawable).start();
                            }
                            imageView.setImageDrawable(drawableDecodeDrawable);
                        }
                    });
                    return;
                }
                return;
            } catch (IOException e) {
                fax.bob("ImageLoaderProvider", e.getMessage());
                return;
            }
        }
        oq(imageView, bArr, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(byte[] bArr, final ImageView imageView) {
        try {
            kq(bArr, new InterfaceC0072kq() { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.3
                @Override // com.bytedance.sdk.openadsdk.core.ubx.kq.InterfaceC0072kq
                public void kq(final Drawable drawable) {
                    nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28 && a.a(drawable)) {
                                b.a(drawable).start();
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            });
        } catch (Exception e) {
            fax.bob("ImageLoaderProvider", e.getMessage());
        }
    }

    private void kq(final byte[] bArr, final InterfaceC0072kq interfaceC0072kq) {
        nz.oq(new syt("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableOq = kq.this.oq(bArr);
                InterfaceC0072kq interfaceC0072kq2 = interfaceC0072kq;
                if (interfaceC0072kq2 != null) {
                    interfaceC0072kq2.kq(drawableOq);
                }
            }
        });
    }

    public boolean kq(byte[] bArr) {
        return com.bytedance.sdk.component.utils.ubx.kq(bArr, 0);
    }

    public void oq(com.bytedance.adsdk.ugeno.core.ubx ubxVar, String str, final com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq interfaceC0018kq) {
        nn nnVarBob = com.bytedance.sdk.openadsdk.nn.fou.kq(str).bob(2);
        kq(ubxVar, nnVarBob, str);
        nnVarBob.kq(new mxq() { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.5
            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(ubx ubxVar2) {
                if (ubxVar2 == null) {
                    interfaceC0018kq.kq(null);
                    return;
                }
                if (interfaceC0018kq != null) {
                    Object objOq = ubxVar2.oq();
                    if (objOq instanceof Bitmap) {
                        interfaceC0018kq.kq((Bitmap) objOq);
                        return;
                    }
                    if (ubxVar2.oq() instanceof byte[]) {
                        try {
                            interfaceC0018kq.kq(BitmapFactory.decodeByteArray((byte[]) ubxVar2.oq(), 0, ((byte[]) ubxVar2.oq()).length));
                            return;
                        } catch (Throwable unused) {
                        }
                    }
                    interfaceC0018kq.kq(null);
                }
            }

            @Override // com.bytedance.sdk.component.csi.mxq
            public void kq(int i, String str2, Throwable th) {
                com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq interfaceC0018kq2 = interfaceC0018kq;
                if (interfaceC0018kq2 != null) {
                    interfaceC0018kq2.kq(null);
                }
            }
        }, 4);
    }

    @Override // com.bytedance.adsdk.ugeno.kq
    public void kq(com.bytedance.adsdk.ugeno.core.ubx ubxVar, String str, com.bytedance.adsdk.ugeno.kq.InterfaceC0018kq interfaceC0018kq) {
        oq(ubxVar, fou.kq(str), interfaceC0018kq);
    }

    private void kq(com.bytedance.adsdk.ugeno.core.ubx ubxVar, @NonNull nn nnVar, String str) {
        Map<String, Object> mapOq;
        if (ubxVar == null || (mapOq = ubxVar.oq()) == null) {
            return;
        }
        Object obj = mapOq.get("image_info");
        if (obj instanceof Map) {
            nnVar.kq((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapOq.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        nnVar.oq(str2);
    }
}
