package com.bytedance.adsdk.oq.kq.kq;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx implements wki, com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq {
    private final boolean bob;
    private final com.bytedance.adsdk.oq.kq.oq.wki csi;
    private final com.bytedance.adsdk.oq.dgq fou;
    private final String oq;
    private boolean rhi;
    private final Path kq = new Path();
    private final oq rjo = new oq();

    public wcx(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar, com.bytedance.adsdk.oq.bob.oq.sns snsVar) {
        this.oq = snsVar.kq();
        this.bob = snsVar.bob();
        this.fou = dgqVar;
        com.bytedance.adsdk.oq.kq.oq.wki wkiVarKq = snsVar.oq().kq();
        this.csi = wkiVarKq;
        kqVar.kq(wkiVarKq);
        wkiVarKq.kq(this);
    }

    private void oq() {
        this.rhi = false;
        this.fou.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.oq.kq.kq.wki
    public Path fou() {
        if (this.rhi) {
            return this.kq;
        }
        this.kq.reset();
        if (this.bob) {
            this.rhi = true;
            return this.kq;
        }
        Path pathRjo = this.csi.rjo();
        if (pathRjo == null) {
            return this.kq;
        }
        this.kq.set(pathRjo);
        this.kq.setFillType(Path.FillType.EVEN_ODD);
        this.rjo.kq(this.kq);
        this.rhi = true;
        return this.kq;
    }

    @Override // com.bytedance.adsdk.oq.kq.oq.kq.InterfaceC0012kq
    public void kq() {
        oq();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036 A[SYNTHETIC] */
    @Override // com.bytedance.adsdk.oq.kq.kq.bob
    public void kq(List<bob> list, List<bob> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            bob bobVar = list.get(i);
            if (bobVar instanceof mq) {
                mq mqVar = (mq) bobVar;
                if (mqVar.oq() == com.bytedance.adsdk.oq.bob.oq.gm.kq.SIMULTANEOUSLY) {
                    this.rjo.kq(mqVar);
                    mqVar.kq(this);
                } else if (!(bobVar instanceof gm)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((gm) bobVar);
                }
            } else if (!(bobVar instanceof gm)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((gm) bobVar);
            }
        }
        this.csi.kq((List<gm>) arrayList);
    }
}
