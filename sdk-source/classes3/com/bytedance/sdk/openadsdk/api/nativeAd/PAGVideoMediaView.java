package com.bytedance.sdk.openadsdk.api.nativeAd;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.bob.kq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.wki.oq.rhi;
import com.bytedance.sdk.openadsdk.utils.fou;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGVideoMediaView extends PAGMediaView implements kq.InterfaceC0055kq {
    private final com.bytedance.sdk.openadsdk.kq.oq.kq bob;
    private uml fou;
    private rhi oq;

    public PAGVideoMediaView(Context context, @Nullable View view, @Nullable com.bytedance.sdk.openadsdk.kq.oq.kq kqVar) {
        super(context);
        kq(view);
        this.bob = kqVar;
    }

    private void kq(View view) {
        if (view instanceof rhi) {
            rhi rhiVar = (rhi) view;
            this.oq = rhiVar;
            addView(rhiVar, -1, -1);
        }
    }

    private boolean oq() {
        rhi rhiVar = this.oq;
        if (rhiVar != null) {
            return rhiVar.wki();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void close() {
        rhi rhiVar = this.oq;
        if (rhiVar != null) {
            rhiVar.mxq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq
    public long getVideoProgress() {
        rhi rhiVar = this.oq;
        if (rhiVar == null || rhiVar.getNativeVideoController() == null) {
            return 0L;
        }
        return this.oq.getNativeVideoController().rhi();
    }

    public void handleInterruptVideo() {
        if (oq()) {
            return;
        }
        kq();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fou.kq(this, this.fou);
    }

    public void setMaterialMeta(uml umlVar) {
        this.fou = umlVar;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        if (onClickListener instanceof kq) {
            ((kq) onClickListener).kq((kq.InterfaceC0055kq) this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
    public void setVideoAdListener(final PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar = this.bob;
        if (kqVar == null) {
            return;
        }
        kqVar.kq(new PAGVideoAdListener() { // from class: com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView.1
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdComplete() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPaused() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoAdPlay() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener
            public void onVideoError() {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }
        });
    }

    private void kq() {
        rhi rhiVar = this.oq;
        if (rhiVar != null) {
            rhiVar.nze();
        }
    }
}
