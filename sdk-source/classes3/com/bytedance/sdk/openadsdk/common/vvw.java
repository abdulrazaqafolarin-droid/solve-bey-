package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.rs;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw extends com.bytedance.sdk.openadsdk.core.rhi.bob {
    private int bob;
    private Runnable csi;
    private long fou;
    protected ubx kq;
    protected boolean oq;
    private Runnable rhi;
    private boolean rjo;
    private int syt;

    public vvw(@NonNull Context context) {
        super(context);
        this.fou = 10L;
        this.oq = true;
        this.rjo = false;
        this.syt = 1;
        bob();
    }

    private void bob() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(int i) {
        ubx ubxVar = this.kq;
        if (ubxVar != null) {
            ubxVar.kq(i);
        }
        if (i == 100 && this.oq) {
            oq();
        }
    }

    public ubx getLoadingStyle() {
        return this.kq;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bob(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.csi;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.csi = null;
        }
    }

    public void setOnlyLoading(boolean z2) {
        this.rjo = z2;
    }

    private void bob(int i) {
        if (this.syt != i) {
            this.syt = i;
        }
    }

    public void kq(uml umlVar) {
        com.bytedance.sdk.openadsdk.core.model.mq mqVarNb;
        if (umlVar != null && (mqVarNb = umlVar.nb()) != null) {
            this.fou = mqVarNb.kq();
        }
        ubx ubxVar = new ubx(getContext());
        this.kq = ubxVar;
        View viewKq = ubxVar.kq();
        if (viewKq.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewKq.getParent()).removeView(viewKq);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        viewKq.setLayoutParams(layoutParams);
        if (umlVar != null) {
            boolean zAyo = umlVar.ayo();
            com.bytedance.sdk.openadsdk.core.widget.sns snsVarOq = this.kq.oq();
            if (snsVarOq != null) {
                if (!this.rjo && !zAyo) {
                    com.bytedance.sdk.openadsdk.core.model.wcx wcxVarQvq = (umlVar.qvq() == null || TextUtils.isEmpty(umlVar.qvq().kq())) ? null : umlVar.qvq();
                    if (wcxVarQvq != null && !TextUtils.isEmpty(wcxVarQvq.kq())) {
                        try {
                            com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVarQvq).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, wcxVarQvq.kq(), new rs(snsVarOq)));
                        } catch (Throwable unused) {
                            snsVarOq.setVisibility(8);
                        }
                    } else {
                        snsVarOq.setVisibility(8);
                    }
                } else {
                    snsVarOq.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.rhi.syt sytVarBob = this.kq.bob();
            if (sytVarBob != null) {
                if (!this.rjo && !zAyo) {
                    if (!TextUtils.isEmpty(umlVar.gg())) {
                        sytVarBob.setText(umlVar.gg());
                    } else {
                        sytVarBob.setVisibility(8);
                    }
                } else {
                    sytVarBob.setText("Loading");
                }
            }
        }
        addView(viewKq);
        bob(getResources().getConfiguration().orientation);
    }

    public void oq() {
        this.bob = 0;
        ubx ubxVar = this.kq;
        if (ubxVar != null) {
            removeView(ubxVar.kq);
            this.kq.fou();
        }
        setVisibility(8);
        this.kq = null;
        Runnable runnable = this.csi;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.rhi;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.rhi = null;
        this.csi = null;
    }

    public void kq() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.vvw.1
            @Override // java.lang.Runnable
            public void run() {
                vvw vvwVar = vvw.this;
                if (vvwVar.kq != null) {
                    vvwVar.setVisibility(0);
                }
            }
        });
        if (this.csi == null) {
            this.csi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.vvw.2
                @Override // java.lang.Runnable
                public void run() {
                    vvw.this.oq();
                }
            };
        }
        postDelayed(this.csi, this.fou * 1000);
    }

    public void kq(int i) {
        if (i == 100 || Math.abs(i - this.bob) >= 7) {
            this.bob = i;
            if (com.bykv.vk.openvk.kq.kq.oq.oq.kq.kq()) {
                oq(this.bob);
                return;
            }
            if (this.rhi == null) {
                this.rhi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.vvw.3
                    @Override // java.lang.Runnable
                    public void run() {
                        vvw vvwVar = vvw.this;
                        vvwVar.oq(vvwVar.bob);
                    }
                };
            }
            post(this.rhi);
        }
    }
}
