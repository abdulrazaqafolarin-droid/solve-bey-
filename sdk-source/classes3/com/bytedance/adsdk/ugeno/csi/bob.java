package com.bytedance.adsdk.ugeno.csi;

import android.view.View;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    int csi;
    int dgq;
    int mxq;
    float nn;
    int nze;
    int rhi;
    int rjo;
    boolean sns;
    int syt;
    float ubx;
    int vvw;
    boolean wcx;
    int wki;
    int kq = Integer.MAX_VALUE;
    int oq = Integer.MAX_VALUE;
    int bob = Target.SIZE_ORIGINAL;
    int fou = Target.SIZE_ORIGINAL;
    List<Integer> suf = new ArrayList();

    public int kq() {
        return this.rjo;
    }

    public int oq() {
        return this.syt - this.dgq;
    }

    public void kq(View view, int i, int i2, int i3, int i4) {
        oq oqVar = (oq) view.getLayoutParams();
        this.kq = Math.min(this.kq, (view.getLeft() - oqVar.wki()) - i);
        this.oq = Math.min(this.oq, (view.getTop() - oqVar.suf()) - i2);
        this.bob = Math.max(this.bob, view.getRight() + oqVar.nze() + i3);
        this.fou = Math.max(this.fou, view.getBottom() + oqVar.mxq() + i4);
    }
}
