package com.bytedance.sdk.component.csi.bob.kq.oq;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.csi.sns;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq implements sns {
    private com.bytedance.sdk.component.csi.bob.kq.bob<String, Bitmap> bob;
    private int kq;
    private int oq;

    public oq(int i, int i2) {
        this.oq = i;
        this.kq = i2;
        this.bob = new com.bytedance.sdk.component.csi.bob.kq.bob<String, Bitmap>(i) { // from class: com.bytedance.sdk.component.csi.bob.kq.oq.oq.1
            @Override // com.bytedance.sdk.component.csi.bob.kq.bob
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public int oq(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return oq.kq(bitmap);
            }
        };
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public boolean oq(String str) {
        return this.bob.kq(str) != null;
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public boolean kq(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.bob.kq(str, bitmap);
        return true;
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public Bitmap kq(String str) {
        return this.bob.kq(str);
    }

    public static int kq(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
