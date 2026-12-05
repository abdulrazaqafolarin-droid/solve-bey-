package com.bytedance.sdk.component.csi.csi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ubx extends kq {
    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public void kq(final com.bytedance.sdk.component.csi.bob.bob bobVar) {
        final com.bytedance.sdk.component.csi.bob.rhi rhiVarWcx = bobVar.wcx();
        com.bytedance.sdk.component.csi.fou fouVarFou = rhiVarWcx.fou();
        bobVar.kq(false);
        try {
            com.bytedance.sdk.component.csi.rhi rhiVarKq = fouVarFou.kq(new com.bytedance.sdk.component.csi.oq.oq(bobVar.kq(), bobVar.wki(), bobVar.suf(), bobVar.mq()));
            int iOq = rhiVarKq.oq();
            bobVar.kq(rhiVarKq.kq());
            if (rhiVarKq.oq() != 200) {
                String.valueOf(rhiVarKq);
                Object objBob = rhiVarKq.bob();
                kq(iOq, rhiVarKq.fou(), objBob instanceof Throwable ? (Throwable) objBob : null, bobVar);
                return;
            }
            final byte[] bArr = (byte[]) rhiVarKq.bob();
            bobVar.kq(new oq(bArr, rhiVarKq));
            final String strDgq = bobVar.dgq();
            final com.bytedance.sdk.component.csi.oq oqVarGm = bobVar.gm();
            if (oqVarGm.csi()) {
                rhiVarWcx.oq(bobVar.gm()).kq(strDgq, bArr);
            }
            rhiVarWcx.rjo().submit(new Runnable() { // from class: com.bytedance.sdk.component.csi.csi.ubx.1
                @Override // java.lang.Runnable
                public void run() {
                    if (oqVarGm.rjo()) {
                        rhiVarWcx.bob(bobVar.gm()).kq(strDgq, bArr);
                    }
                }
            });
        } catch (Throwable th) {
            kq(1004, "net request failed!", th, bobVar);
        }
    }

    private void kq(int i, String str, Throwable th, com.bytedance.sdk.component.csi.bob.bob bobVar) {
        bobVar.kq(new syt(i, str, th));
    }

    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public String kq() {
        return "net_request";
    }
}
