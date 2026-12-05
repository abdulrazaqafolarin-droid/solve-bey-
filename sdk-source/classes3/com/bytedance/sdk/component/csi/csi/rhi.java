package com.bytedance.sdk.component.csi.csi;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi extends kq {
    private byte[] oq(com.bytedance.sdk.component.csi.bob.bob bobVar, String str) {
        com.bytedance.sdk.component.csi.bob bobVarBob = bobVar.wcx().bob(bobVar.gm());
        if (bobVarBob == null) {
            return null;
        }
        return bobVarBob.kq(str);
    }

    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public void kq(com.bytedance.sdk.component.csi.bob.bob bobVar) {
        String strDgq = bobVar.dgq();
        byte[] bArrKq = (bobVar.fax() || bobVar.gm().dgq()) ? kq(bobVar, strDgq) : oq(bobVar, strDgq);
        if (bArrKq == null) {
            bobVar.kq(new ubx());
        } else {
            bobVar.kq(new oq(bArrKq, null));
            bobVar.wcx().oq(bobVar.gm()).kq(strDgq, bArrKq);
        }
    }

    private byte[] kq(com.bytedance.sdk.component.csi.bob.bob bobVar, String str) {
        bobVar.wcx().bob(bobVar.gm());
        Collection<com.bytedance.sdk.component.csi.bob> collectionBob = bobVar.wcx().bob();
        if (collectionBob == null) {
            return null;
        }
        Iterator<com.bytedance.sdk.component.csi.bob> it = collectionBob.iterator();
        while (it.hasNext()) {
            byte[] bArrKq = it.next().kq(str);
            if (bArrKq != null) {
                return bArrKq;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.csi.csi.dgq
    public String kq() {
        return "disk_cache";
    }
}
