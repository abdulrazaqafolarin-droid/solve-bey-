package com.bytedance.sdk.component.csi.fou.oq;

import com.bytedance.sdk.component.csi.gm;
import com.bytedance.sdk.component.csi.wcx;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob implements rhi {
    private void oq(final com.bytedance.sdk.component.csi.oq oqVar, final com.bytedance.sdk.component.csi.fou.bob.rhi rhiVar, final String str, final byte[] bArr) {
        if (oqVar == null || !oqVar.rjo()) {
            return;
        }
        rhiVar.syt().submit(new Runnable() { // from class: com.bytedance.sdk.component.csi.fou.oq.bob.1
            @Override // java.lang.Runnable
            public void run() {
                rhiVar.bob(oqVar).kq(str, bArr);
            }
        });
    }

    @Override // com.bytedance.sdk.component.csi.fou.oq.rhi
    public boolean kq(com.bytedance.sdk.component.csi.fou.bob.bob bobVar, gm gmVar, com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        com.bytedance.sdk.component.csi.oq oqVarWcx = bobVar.wcx();
        com.bytedance.sdk.component.csi.fou.bob.rhi rhiVarSns = bobVar.sns();
        byte[] bArrKq = null;
        if (oqVarWcx != null && rhiVarSns != null) {
            if (oqVarWcx.rhi()) {
                if (gmVar != null) {
                    gmVar.kq("data_cache", bobVar);
                }
                wcx wcxVarOq = rhiVarSns.oq(oqVarWcx);
                bArrKq = wcxVarOq != null ? wcxVarOq.kq(bobVar.dgq()) : null;
                if (gmVar != null) {
                    gmVar.oq("data_cache", bobVar);
                }
                bobVar.dgq();
                bobVar.kq();
            }
            if (oqVarWcx.rjo() && bArrKq == null) {
                if (gmVar != null) {
                    gmVar.kq("disk_cache", bobVar);
                }
                byte[] bArrKq2 = kq(oqVarWcx, rhiVarSns, bobVar.dgq());
                if (bArrKq2 != null) {
                    kq(bobVar.wcx(), rhiVarSns, bobVar.dgq(), bArrKq2);
                }
                if (gmVar != null) {
                    gmVar.oq("disk_cache", bobVar);
                }
                bobVar.dgq();
                bobVar.kq();
                bArrKq = bArrKq2;
            }
        }
        if (rhiVarSns != null && bArrKq == null) {
            if (gmVar != null) {
                gmVar.kq("net_request", bobVar);
            }
            bArrKq = kq(rhiVarSns, bobVar, kqVar);
            bobVar.dgq();
            bobVar.kq();
            if (gmVar != null) {
                gmVar.oq("net_request", bobVar);
            }
        }
        if (bArrKq != null) {
            bobVar.kq(bArrKq);
            return true;
        }
        bobVar.dgq();
        bobVar.kq();
        return false;
    }

    @Override // com.bytedance.sdk.component.csi.fou.oq.rhi
    public String kq() {
        return "data_intercept";
    }

    private byte[] kq(com.bytedance.sdk.component.csi.fou.bob.rhi rhiVar, com.bytedance.sdk.component.csi.fou.bob.bob bobVar, com.bytedance.sdk.component.csi.fou.bob.kq kqVar) {
        com.bytedance.sdk.component.csi.fou fouVarFou = rhiVar.fou();
        bobVar.kq(false);
        try {
            com.bytedance.sdk.component.csi.rhi rhiVarKq = fouVarFou.kq(new com.bytedance.sdk.component.csi.oq.oq(bobVar.kq(), false, false, bobVar.gm()));
            if (rhiVarKq == null) {
                kqVar.kq(1004, "call is empty", new Exception("call is empty"));
                return null;
            }
            int iOq = rhiVarKq.oq();
            if (iOq == 200) {
                byte[] bArr = (byte[]) rhiVarKq.bob();
                if (bArr == null) {
                    kqVar.kq(iOq, rhiVarKq.fou(), new Exception("net data is empty"));
                    return null;
                }
                kq(bobVar.wcx(), rhiVar, bobVar.dgq(), bArr);
                oq(bobVar.wcx(), rhiVar, bobVar.dgq(), bArr);
                return bArr;
            }
            Object objBob = rhiVarKq.bob();
            kqVar.kq(iOq, rhiVarKq.fou(), objBob instanceof Throwable ? (Throwable) objBob : null);
            return null;
        } catch (Throwable th) {
            kqVar.kq(1004, "net request failed!", th);
            return null;
        }
    }

    private byte[] kq(com.bytedance.sdk.component.csi.oq oqVar, com.bytedance.sdk.component.csi.fou.bob.rhi rhiVar, String str) {
        rhiVar.bob(oqVar);
        Collection<com.bytedance.sdk.component.csi.bob> collectionBob = rhiVar.bob();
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

    private void kq(com.bytedance.sdk.component.csi.oq oqVar, com.bytedance.sdk.component.csi.fou.bob.rhi rhiVar, String str, byte[] bArr) {
        if (oqVar == null || !oqVar.rhi()) {
            return;
        }
        rhiVar.oq(oqVar).kq(str, bArr);
    }
}
