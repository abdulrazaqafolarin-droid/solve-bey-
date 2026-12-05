package com.bytedance.sdk.openadsdk.kq.oq.kq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.model.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends com.bytedance.sdk.openadsdk.core.dgq.kq {
    private fax kq;
    private com.bytedance.sdk.openadsdk.kq.oq.kq vvw;

    public kq(@NonNull Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.kq
    public void kq(View view, int i, mxq mxqVar) {
        fax faxVar = this.kq;
        if (faxVar != null) {
            faxVar.kq(view, i, mxqVar);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.kq.oq.kq kqVar) {
        this.vvw = kqVar;
    }

    public void kq(fax faxVar) {
        this.kq = faxVar;
        faxVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
