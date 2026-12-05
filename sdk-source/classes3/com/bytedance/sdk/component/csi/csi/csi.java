package com.bytedance.sdk.component.csi.csi;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends kq {
    private byte[] kq;
    private com.bytedance.sdk.component.csi.rhi oq;

    public csi(byte[] bArr, com.bytedance.sdk.component.csi.rhi rhiVar) {
        this.kq = bArr;
        this.oq = rhiVar;
    }

    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public void kq(com.bytedance.sdk.component.csi.bob.bob bobVar) {
        com.bytedance.sdk.component.csi.bob.rhi rhiVarWcx = bobVar.wcx();
        com.bytedance.sdk.component.csi.bob.oq.kq kqVarKq = rhiVarWcx.kq(bobVar);
        try {
            bobVar.mq();
            Bitmap bitmapKq = kqVarKq.kq(this.kq);
            if (bitmapKq == null) {
                kq(1002, "decode failed bitmap null", null, bobVar);
                return;
            }
            bobVar.kq(new wki(bitmapKq, this.oq, false));
            rhiVarWcx.kq(bobVar.gm()).kq(bobVar.nn(), bitmapKq);
        } catch (Throwable th) {
            kq(1002, "decode failed:" + th.getMessage(), th, bobVar);
        }
    }

    private void kq(int i, String str, Throwable th, com.bytedance.sdk.component.csi.bob.bob bobVar) {
        if (this.oq == null) {
            bobVar.kq(new ubx());
        } else {
            bobVar.kq(new syt(i, str, th));
        }
    }

    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public String kq() {
        return "decode";
    }
}
