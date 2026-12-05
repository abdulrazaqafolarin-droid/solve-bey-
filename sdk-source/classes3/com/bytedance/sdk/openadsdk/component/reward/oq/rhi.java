package com.bytedance.sdk.openadsdk.component.reward.oq;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {
    @NonNull
    public static oq kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
        uml umlVar = kqVar.oq;
        if (rjo.kq(umlVar) && !bob.kq(umlVar)) {
            return new rjo(kqVar);
        }
        if (fou.kq(umlVar)) {
            return new fou(kqVar);
        }
        return bob.kq(umlVar) ? new bob(kqVar) : new csi(kqVar);
    }
}
