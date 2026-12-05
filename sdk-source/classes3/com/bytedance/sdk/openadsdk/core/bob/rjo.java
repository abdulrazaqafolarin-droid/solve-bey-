package com.bytedance.sdk.openadsdk.core.bob;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class rjo extends bob {
    private bob bob;
    private final String kq;
    private final com.bytedance.sdk.openadsdk.core.vvw.kq oq;

    public rjo(String str, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar) {
        this(str, kqVar, null);
    }

    public void kq(bob bobVar) {
        this.bob = bobVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.bob, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    public rjo(String str, com.bytedance.sdk.openadsdk.core.vvw.kq kqVar, bob bobVar) {
        this.kq = str;
        this.oq = kqVar;
        this.bob = bobVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        com.bytedance.sdk.openadsdk.core.vvw.kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.csi(this.kq);
        }
        if (view != null) {
            if (view.getId() == mxq.csi) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == mxq.dgq) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.kq);
            }
        }
        bob bobVar = this.bob;
        if (bobVar != null) {
            bobVar.nb = this.nb;
            bobVar.ou = this.ou;
            bobVar.ebt = this.ebt;
            int i = this.ebt;
            bobVar.ibd = i;
            bobVar.rs = i;
            bobVar.kq(view, f, f2, f3, f4, sparseArray, z2);
        }
    }
}
