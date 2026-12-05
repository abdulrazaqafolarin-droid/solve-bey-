package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends View implements com.bytedance.sdk.component.utils.rs.kq {
    private kq bob;
    private List<View> csi;
    private final Handler dgq;
    private View fou;
    private boolean kq;
    private final AtomicBoolean nn;
    private boolean oq;

    @Nullable
    private List<View> rhi;
    private boolean rjo;
    private final Runnable suf;
    private int syt;
    private ViewTreeObserver.OnGlobalLayoutListener ubx;
    private boolean vvw;
    private boolean wki;

    public interface kq {
        void kq();

        void kq(View view);

        void kq(boolean z2);

        void oq();
    }

    public rjo(Context context, View view, boolean z2) {
        super(sns.kq());
        this.dgq = new com.bytedance.sdk.component.utils.rs(suf.oq().getLooper(), this);
        this.nn = new AtomicBoolean(true);
        this.wki = false;
        this.suf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rjo.3
            @Override // java.lang.Runnable
            public void run() {
                if (rjo.this.bob != null) {
                    rjo.this.bob.kq(rjo.this.fou);
                }
            }
        };
        this.vvw = z2;
        this.fou = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.ubx = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.rjo.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (rjo.this.wki) {
                    return;
                }
                rjo.this.csi();
                rjo.this.fou();
            }
        };
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.rjo = false;
        oq();
        if (this.ubx != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.ubx);
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        csi();
        this.rjo = true;
        bob();
        kq(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        oq();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        bob();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(z2);
        }
    }

    public void setAdType(int i) {
        this.syt = i;
    }

    public void setCallback(kq kqVar) {
        this.bob = kqVar;
    }

    public void setNeedCheckingShow(boolean z2) {
        this.oq = z2;
        if (!z2 && this.kq) {
            csi();
        } else {
            if (!z2 || this.kq) {
                return;
            }
            fou();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.csi = list;
    }

    public void setRefCreativeViews(@Nullable List<View> list) {
        this.rhi = list;
    }

    private void bob() {
        kq kqVar;
        if (this.nn.getAndSet(true) || (kqVar = this.bob) == null) {
            return;
        }
        kqVar.oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void csi() {
        if (this.kq) {
            this.dgq.removeCallbacksAndMessages(null);
            this.kq = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou() {
        if (!this.oq || this.kq) {
            return;
        }
        this.kq = true;
        this.dgq.sendEmptyMessage(1);
    }

    private void oq() {
        kq kqVar;
        if (!this.nn.getAndSet(false) || (kqVar = this.bob) == null) {
            return;
        }
        kqVar.kq();
    }

    private boolean rhi() {
        View view = this.fou;
        if (view instanceof com.bytedance.sdk.openadsdk.core.dgq.fax) {
            return ((com.bytedance.sdk.openadsdk.core.dgq.fax) view).uml();
        }
        return true;
    }

    public void kq() {
        kq(this.csi, (com.bytedance.sdk.openadsdk.core.bob.bob) null);
        kq(this.rhi, (com.bytedance.sdk.openadsdk.core.bob.bob) null);
    }

    public void kq(List<View> list, com.bytedance.sdk.openadsdk.core.bob.bob bobVar) {
        if (com.bytedance.sdk.component.utils.wki.oq(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(bobVar);
                    view.setOnTouchListener(bobVar);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message.what == 1 && this.kq) {
            if (rhi() && xn.kq(this.fou, 20, this.syt, this.vvw)) {
                csi();
                this.wki = true;
                suf.bob().post(this.suf);
                kq(true);
                return;
            }
            this.dgq.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void kq(final boolean z2) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.dgq.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.rjo.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (rjo.this.ubx != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(rjo.this.ubx);
                    } catch (Exception unused) {
                    }
                }
                if (z2) {
                    rjo.this.ubx = null;
                }
            }
        });
    }
}
