package com.bytedance.sdk.openadsdk.core.dgq;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mq extends com.bytedance.sdk.component.adexpress.oq.kq<kq> {
    private final View bob;
    private com.bytedance.sdk.component.adexpress.oq.rjo csi;
    private com.bytedance.sdk.component.adexpress.oq.bob fou;
    AtomicBoolean kq = new AtomicBoolean(false);
    private kq oq;
    private final com.bytedance.sdk.component.adexpress.oq.wki rhi;

    public mq(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.oq.wki wkiVar) {
        this.bob = view;
        this.rhi = wkiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        if (this.kq.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.oq.bob bobVar = this.fou;
        if (bobVar == null || !bobVar.kq((fax) this.bob, 0)) {
            this.csi.kq(107, "backup false");
            return;
        }
        this.rhi.csi().rjo();
        kq kqVar = (kq) this.bob.findViewWithTag("tt_express_backup_fl_tag_26");
        this.oq = kqVar;
        if (kqVar == null) {
            this.csi.kq(107, "backupview is null");
            return;
        }
        com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
        kq kqVar2 = this.oq;
        float realWidth = kqVar2 == null ? 0.0f : kqVar2.getRealWidth();
        kq kqVar3 = this.oq;
        float realHeight = kqVar3 != null ? kqVar3.getRealHeight() : 0.0f;
        sufVar.kq(true);
        sufVar.kq(realWidth);
        sufVar.oq(realHeight);
        this.csi.kq(this.oq, sufVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.fou
    public void kq(com.bytedance.sdk.component.adexpress.oq.rjo rjoVar) {
        this.csi = rjoVar;
        nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.mq.1
            @Override // java.lang.Runnable
            public void run() {
                mq.this.oq();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.fou
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public kq csi() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.kq
    public void kq(com.bytedance.sdk.component.adexpress.oq.bob bobVar) {
        this.fou = bobVar;
    }
}
