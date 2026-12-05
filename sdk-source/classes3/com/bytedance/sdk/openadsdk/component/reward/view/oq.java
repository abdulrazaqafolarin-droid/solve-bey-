package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.blankj.utilcode.constant.MemoryConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    private com.bytedance.sdk.openadsdk.core.rhi.bob bob;
    private float csi;
    private float fou;
    private final boolean kq;
    private final boolean oq;
    private com.bytedance.sdk.openadsdk.activity.syt rhi;
    private boolean rjo;

    public oq(@NonNull Context context, boolean z2, boolean z3, final int i) {
        super(context);
        this.kq = z2;
        this.oq = z3;
        if (z2) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.oq.2
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
                }
            });
            setClipToOutline(true);
            return;
        }
        this.bob = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.bob, layoutParams);
        this.bob.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.oq.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
            }
        });
        this.bob.setClipToOutline(true);
    }

    public void kq(syt sytVar, FrameLayout.LayoutParams layoutParams) {
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = this.bob;
        if (bobVar != null) {
            bobVar.addView(sytVar, layoutParams);
        } else {
            addView(sytVar, layoutParams);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu;
        super.onAttachedToWindow();
        if (this.rjo || (sytVar = this.rhi) == null || (kqVarOu = sytVar.ou()) == null) {
            return;
        }
        kqVarOu.ebt.oq(true);
        this.rjo = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu;
        super.onDetachedFromWindow();
        if (!this.rjo || (sytVar = this.rhi) == null || (kqVarOu = sytVar.ou()) == null) {
            return;
        }
        kqVarOu.ebt.oq(false);
        this.rjo = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rhi.bob, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (this.oq) {
            float f = this.fou;
            if (f > 0.0f) {
                int iMax = Math.max(0, (size - ((int) (size2 * f))) / 2);
                setPadding(iMax, 0, iMax, 0);
            } else {
                float f2 = this.csi;
                if (f2 > 0.0f) {
                    int iMax2 = Math.max(0, (size - ((int) (size * f2))) / 2);
                    setPadding(iMax2, 0, iMax2, 0);
                }
            }
        } else if (this.kq) {
            float f3 = this.fou;
            if (f3 > 0.0f) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) (size / f3), MemoryConstants.GB);
            } else {
                float f4 = this.csi;
                if (f4 > 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f4), MemoryConstants.GB);
                }
            }
        } else {
            float f5 = this.fou;
            if (f5 > 0.0f) {
                int iMax3 = Math.max(0, (size - ((int) (size2 * f5))) / 2);
                setPadding(iMax3, 0, iMax3, 0);
            } else {
                float f6 = this.csi;
                if (f6 > 0.0f) {
                    int iMax4 = Math.max(0, (size - ((int) (size * f6))) / 2);
                    setPadding(iMax4, 0, iMax4, 0);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVarOu;
        super.onWindowFocusChanged(z2);
        if (this.rjo == z2 || (sytVar = this.rhi) == null || (kqVarOu = sytVar.ou()) == null) {
            return;
        }
        kqVarOu.ebt.oq(z2);
    }

    public void setScene(com.bytedance.sdk.openadsdk.activity.syt sytVar) {
        this.rhi = sytVar;
    }

    public void setWidthAndHeightRatio(float f) {
        this.fou = f;
    }

    public void setWidthOrHeightInParentRatio(float f) {
        this.csi = f;
    }

    public void kq() {
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = this.bob;
        if (bobVar != null) {
            bobVar.removeAllViews();
        } else {
            removeAllViews();
        }
    }
}
