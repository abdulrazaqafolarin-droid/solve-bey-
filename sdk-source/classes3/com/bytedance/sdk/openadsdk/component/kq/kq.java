package com.bytedance.sdk.openadsdk.component.kq;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.bob.bob;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.ou.oq.csi;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends com.bytedance.sdk.openadsdk.core.bob.kq {
    private final com.bytedance.sdk.openadsdk.component.syt.kq kq;

    public kq(@NonNull Context context, @NonNull uml umlVar, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.syt.kq kqVar) {
        super(context, umlVar, str, i);
        this.kq = kqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        if (view.getTag() == "open_ad_click_button_tag") {
            kq("click_bar");
        } else {
            kq("click_material");
        }
        HashMap map = new HashMap();
        map.put("duration", Long.valueOf(this.kq.bob()));
        kq(map);
        super.kq(view, f, f2, f3, f4, sparseArray, z2);
        csi.kq(((com.bytedance.sdk.openadsdk.core.bob.oq) this).rhi, 9);
    }
}
