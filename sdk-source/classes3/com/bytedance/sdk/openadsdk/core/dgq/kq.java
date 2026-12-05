package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.ha;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    protected com.bytedance.sdk.openadsdk.core.model.uml bob;
    protected TTDislikeDialogAbstract csi;
    protected boolean dgq;
    protected com.bytedance.sdk.openadsdk.bob.bob fou;
    private com.bytedance.sdk.openadsdk.fou.rjo kq;
    protected boolean nn;
    protected Context oq;
    protected String rhi;
    protected int rjo;
    protected int syt;
    protected String ubx;

    public kq(@NonNull Context context) {
        super(context);
        this.rhi = "embeded_ad";
        this.dgq = true;
        this.nn = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public String getDescription() {
        if (TextUtils.isEmpty(this.bob.gg())) {
            return !TextUtils.isEmpty(this.bob.be()) ? this.bob.be() : "";
        }
        return this.bob.gg();
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.bob;
        if (umlVar == null) {
            return "";
        }
        if (umlVar.xo() == null || TextUtils.isEmpty(this.bob.xo().oq())) {
            return !TextUtils.isEmpty(this.bob.fsp()) ? this.bob.fsp() : "";
        }
        return this.bob.xo().oq();
    }

    public float getRealHeight() {
        return bss.bob(this.oq, this.syt);
    }

    public float getRealWidth() {
        return bss.bob(this.oq, this.rjo);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        if (this.bob.xo() != null && !TextUtils.isEmpty(this.bob.xo().oq())) {
            return this.bob.xo().oq();
        }
        if (TextUtils.isEmpty(this.bob.fsp())) {
            return !TextUtils.isEmpty(this.bob.gg()) ? this.bob.gg() : "";
        }
        return this.bob.fsp();
    }

    public com.bytedance.sdk.openadsdk.core.wki.oq.rhi getVideoView() {
        com.bytedance.sdk.openadsdk.core.wki.oq.rhi rhiVar;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.bob;
        if (umlVar != null && this.oq != null) {
            if (com.bytedance.sdk.openadsdk.core.model.uml.csi(umlVar)) {
                try {
                    rhiVar = new com.bytedance.sdk.openadsdk.core.wki.oq.rhi(this.oq, this.bob, this.rhi, true, false, this.kq);
                    rhiVar.setVideoCacheUrl(this.ubx);
                    rhiVar.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.kq.2
                        @Override // com.bytedance.sdk.openadsdk.core.wki.oq.rhi.oq
                        public void kq(boolean z2, long j, long j2, long j3, boolean z3) {
                        }
                    });
                    rhiVar.setIsAutoPlay(this.dgq);
                    rhiVar.kq(this.nn, "bannerGetVideoView");
                } catch (Throwable unused) {
                    rhiVar = null;
                }
            } else {
                rhiVar = null;
            }
            if (com.bytedance.sdk.openadsdk.core.model.uml.csi(this.bob) && rhiVar != null && rhiVar.kq(0L, true, false)) {
                return rhiVar;
            }
        }
        return null;
    }

    public void kq() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.csi;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.bob.bob bobVar = this.fou;
        if (bobVar != null) {
            bobVar.kq();
        } else {
            TTDelegateActivity.kq(this.bob, (String) null);
        }
    }

    public abstract void kq(View view, int i, com.bytedance.sdk.openadsdk.core.model.mxq mxqVar);

    public void setDislikeInner(ha haVar) {
        if (haVar instanceof com.bytedance.sdk.openadsdk.bob.bob) {
            this.fou = (com.bytedance.sdk.openadsdk.bob.bob) haVar;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        if (tTDislikeDialogAbstract != null && (umlVar = this.bob) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(umlVar.jnr(), this.bob.ok());
        }
        this.csi = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void kq(View view, boolean z2) {
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar;
        if (view == null) {
            return;
        }
        if (z2) {
            Context context = this.oq;
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.bob;
            String str = this.rhi;
            oqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(context, umlVar, str, wol.kq(str));
        } else {
            Context context2 = this.oq;
            com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.bob;
            String str2 = this.rhi;
            oqVar = new com.bytedance.sdk.openadsdk.core.bob.oq(context2, umlVar2, str2, wol.kq(str2));
        }
        view.setOnTouchListener(oqVar);
        view.setOnClickListener(oqVar);
        oqVar.kq(new oq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.kq.1
            @Override // com.bytedance.sdk.openadsdk.core.dgq.oq
            public void kq(View view2, int i, com.bytedance.sdk.openadsdk.core.model.mxq mxqVar) {
                kq.this.kq(view2, i, mxqVar);
            }
        });
    }

    public void kq(View view) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.bob;
        if (umlVar == null || umlVar.job() == null || view == null) {
            return;
        }
        kq(view, this.bob.rrl() == 1 && this.dgq);
    }
}
