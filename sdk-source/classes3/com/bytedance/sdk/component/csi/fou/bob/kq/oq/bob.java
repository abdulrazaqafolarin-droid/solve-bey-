package com.bytedance.sdk.component.csi.fou.bob.kq.oq;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.csi.sns;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements sns {
    private final sns kq;
    private final com.bytedance.sdk.component.csi.fou.bob.kq.kq oq;

    public bob(sns snsVar) {
        this(snsVar, null);
    }

    public bob(sns snsVar, com.bytedance.sdk.component.csi.fou.bob.kq.kq kqVar) {
        this.kq = snsVar;
        this.oq = kqVar;
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public boolean oq(String str) {
        return this.kq.oq(str);
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public boolean kq(String str, Bitmap bitmap) {
        return this.kq.kq(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.csi.kq
    public Bitmap kq(String str) {
        return this.kq.kq(str);
    }
}
