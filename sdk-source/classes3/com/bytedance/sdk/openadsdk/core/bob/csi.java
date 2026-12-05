package com.bytedance.sdk.openadsdk.core.bob;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class csi extends kq {
    public csi(@NonNull Context context, @NonNull uml umlVar, @NonNull String str, int i) {
        super(context, umlVar, str, i);
    }

    public abstract void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, int i, int i2, int i3, boolean z2);

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        if (kq(view, z2)) {
            kq(view, f, f2, f3, f4, sparseArray, this.rs, this.ebt, this.ibd, z2);
        }
        super.kq(view, f, f2, f3, f4, sparseArray, z2);
    }
}
