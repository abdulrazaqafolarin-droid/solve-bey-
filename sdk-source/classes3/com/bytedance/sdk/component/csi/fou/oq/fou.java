package com.bytedance.sdk.component.csi.fou.oq;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.csi.gm;
import com.bytedance.sdk.component.utils.ubx;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou<T> implements rhi {
    private void oq(final com.bytedance.sdk.component.csi.fou.bob.bob bobVar, final byte[] bArr, final com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        try {
            new com.bytedance.sdk.component.csi.fou.bob.oq.kq().kq(bArr, bobVar.sns(), new com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq() { // from class: com.bytedance.sdk.component.csi.fou.oq.fou.2
                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq(Drawable drawable) {
                    kqVar.kq(new com.bytedance.sdk.component.csi.fou.bob.fou().kq(bobVar, drawable, null, true));
                }

                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq() {
                    kqVar.kq(1002, "decode gif fail", new Exception("decode gif fail"));
                }

                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.rhi.kq(bArr)) {
                        fou.this.kq(bobVar, bArr, true, kqVar);
                    } else {
                        kqVar.kq(1001, "result type is gif but data not image", new Exception("gif not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            kqVar.kq(AdError.SERVER_ERROR_CODE, "decode gif error", th);
        }
    }

    @Override // com.bytedance.sdk.component.csi.fou.oq.rhi
    public boolean kq(com.bytedance.sdk.component.csi.fou.bob.bob bobVar, gm gmVar, com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        byte[] bArrSuf = bobVar.suf();
        if (bArrSuf == null) {
            kqVar.kq(AdError.SERVER_ERROR_CODE, "imageData is empty", new Exception("imageData is empty"));
            return false;
        }
        int iVvw = bobVar.vvw();
        bobVar.kq(bArrSuf.length);
        if (iVvw == 2) {
            boolean z2 = (com.bytedance.sdk.component.utils.rhi.oq(bArrSuf) || ubx.kq(bArrSuf, 0)) ? false : true;
            if (com.bytedance.sdk.component.utils.rhi.kq(bArrSuf)) {
                kq(bobVar, bArrSuf, z2, kqVar);
            } else {
                kqVar.kq(1001, "result type is bit but data not image", new Exception("not image format"));
            }
        } else if (iVvw == 3) {
            kqVar.kq(new com.bytedance.sdk.component.csi.fou.bob.fou().kq(bobVar, bArrSuf, null, com.bytedance.sdk.component.utils.rhi.oq(bArrSuf)));
        } else if (com.bytedance.sdk.component.utils.rhi.oq(bArrSuf)) {
            oq(bobVar, bArrSuf, kqVar);
        } else if (ubx.kq(bArrSuf, 0)) {
            kq(bobVar, bArrSuf, kqVar);
        } else if (com.bytedance.sdk.component.utils.rhi.kq(bArrSuf)) {
            kq(bobVar, bArrSuf, true, kqVar);
        } else {
            kqVar.kq(1001, "is not supprot image type", new Exception("not supprot image type"));
        }
        return false;
    }

    private void kq(final com.bytedance.sdk.component.csi.fou.bob.bob bobVar, final byte[] bArr, final com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        try {
            new com.bytedance.sdk.component.csi.fou.bob.oq.kq().kq(bArr, new com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq() { // from class: com.bytedance.sdk.component.csi.fou.oq.fou.1
                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq(Drawable drawable) {
                    kqVar.kq(new com.bytedance.sdk.component.csi.fou.bob.fou().kq(bobVar, drawable, null, false));
                }

                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq() {
                    kqVar.kq(1002, "decode webp animate fail", new Exception("decode webp animate fail"));
                }

                @Override // com.bytedance.sdk.component.csi.fou.bob.oq.kq.InterfaceC0036kq
                public void kq(byte[] bArr2) {
                    if (com.bytedance.sdk.component.utils.rhi.kq(bArr)) {
                        fou.this.kq(bobVar, bArr, true, kqVar);
                    } else {
                        kqVar.kq(1001, "result type is webp animated but data not image", new Exception("webp animated not image format"));
                    }
                }
            });
        } catch (Throwable th) {
            kqVar.kq(AdError.SERVER_ERROR_CODE, "decode webp animation error", th);
        }
    }

    @Override // com.bytedance.sdk.component.csi.fou.oq.rhi
    public String kq() {
        return "decode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.component.csi.fou.bob.bob bobVar, byte[] bArr, boolean z2, com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        try {
            com.bytedance.sdk.component.csi.fou.bob.rhi rhiVarSns = bobVar.sns();
            Bitmap bitmapKq = rhiVarSns.kq(bobVar).kq(bArr);
            if (bitmapKq != null) {
                bobVar.nn();
                bobVar.kq();
                bitmapKq.getWidth();
                bitmapKq.getHeight();
                bitmapKq.getByteCount();
                kqVar.kq(new com.bytedance.sdk.component.csi.fou.bob.fou().kq(bobVar, bitmapKq, null, false));
                if (z2) {
                    kq(bobVar.wcx(), rhiVarSns, bobVar.nn(), bitmapKq);
                    return;
                }
                return;
            }
            bobVar.nn();
            bobVar.kq();
            kqVar.kq(1002, "decode failed bitmap null", new Exception("decode failed bitmap null"));
        } catch (Throwable th) {
            bobVar.nn();
            bobVar.kq();
            kqVar.kq(1002, "decode failed:" + th.getMessage(), th);
        }
    }

    private void kq(com.bytedance.sdk.component.csi.oq oqVar, com.bytedance.sdk.component.csi.fou.bob.rhi rhiVar, String str, Bitmap bitmap) {
        if (oqVar == null || rhiVar == null || !oqVar.csi()) {
            return;
        }
        rhiVar.kq(oqVar).kq(str, bitmap);
    }
}
