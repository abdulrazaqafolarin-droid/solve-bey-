package com.bytedance.sdk.openadsdk.mq.kq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.wki.rhi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends kq {
    private rhi bob;
    private FrameLayout csi;
    private final FrameLayout fou;
    private volatile boolean oq;
    private String rhi;

    public oq(Context context, uml umlVar, int i, boolean z2, FrameLayout frameLayout, String str) {
        super(context, umlVar, i, z2, frameLayout);
        this.fou = frameLayout;
        this.rhi = str;
        oq(false);
        int iBob = bss.bob(context);
        int iCsi = bss.csi(context);
        if (i == 1) {
            if (iBob <= iCsi) {
                this.kq.layout(0, 0, iBob, iCsi);
                return;
            }
        } else {
            if (i != 2) {
                return;
            }
            if (iBob > iCsi) {
                this.kq.layout(0, 0, iBob, iCsi);
                return;
            }
        }
        this.kq.layout(0, 0, iCsi, iBob);
    }

    public String dgq() {
        return this.rhi;
    }

    public void syt() {
        super.kq(true, new rhi() { // from class: com.bytedance.sdk.openadsdk.mq.kq.oq.1
            @Override // com.bytedance.sdk.openadsdk.wki.rhi
            public void kq() {
                if (oq.this.bob != null) {
                    oq.this.bob.kq();
                } else {
                    oq.this.oq = true;
                }
            }
        });
    }

    public void kq(FrameLayout frameLayout, rhi rhiVar) {
        this.csi = frameLayout;
        frameLayout.addView(this.fou);
        this.bob = rhiVar;
        if (this.oq) {
            this.bob.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mq.kq.kq
    public void kq() {
        this.csi.setVisibility(0);
        super.kq();
    }
}
