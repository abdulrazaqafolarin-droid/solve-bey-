package com.bytedance.sdk.openadsdk.common;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class sns extends com.bytedance.sdk.openadsdk.core.rhi.bob implements com.bytedance.sdk.openadsdk.bob.nn.oq {
    private kq bob;
    private String csi;
    private Context fou;
    private View kq;
    private uml oq;
    private boolean rhi;
    private final com.bytedance.sdk.openadsdk.bob.nn rjo;

    public interface kq {
        void kq(View view);

        void kq(FilterWord filterWord);

        void oq(View view);
    }

    public sns(@NonNull Context context, @NonNull uml umlVar) {
        this(context.getApplicationContext());
        this.oq = umlVar;
        this.fou = context;
        fou();
        csi();
    }

    private void csi() {
        com.bytedance.sdk.openadsdk.bob.nn nnVar;
        uml umlVar = this.oq;
        if (umlVar == null || (nnVar = this.rjo) == null) {
            return;
        }
        nnVar.kq(umlVar.ok());
    }

    private void fou() {
        this.rjo.kq(this.oq.jnr());
        this.rjo.kq(this);
    }

    private com.bytedance.sdk.openadsdk.bob.vvw.kq rhi() {
        return new com.bytedance.sdk.openadsdk.bob.vvw.kq() { // from class: com.bytedance.sdk.openadsdk.common.sns.2
            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void bob() {
                sns.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void kq() {
                sns.this.setVisibility(8);
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void oq() {
                sns.this.setVisibility(0);
            }

            @Override // com.bytedance.sdk.openadsdk.bob.vvw.kq
            public void kq(int i, FilterWord filterWord, String str) {
                sns.this.rjo.bob(str);
                sns.this.setVisibility(0);
            }
        };
    }

    public void bob() {
        Context context = this.fou;
        if (context instanceof Activity) {
            boolean zIsFinishing = ((Activity) context).isFinishing();
            com.bytedance.sdk.openadsdk.bob.vvw vvwVar = new com.bytedance.sdk.openadsdk.bob.vvw(this.fou, this.rjo);
            vvwVar.kq(rhi());
            vvwVar.kq("", this.oq);
            if (zIsFinishing || vvwVar.isShowing()) {
                return;
            }
            vvwVar.show();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.sdk.openadsdk.bob.nn nnVar = this.rjo;
        if (nnVar != null) {
            nnVar.kq();
        }
    }

    public void oq() {
        setVisibility(8);
        this.rhi = false;
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.oq(this);
        }
    }

    public void setCallback(kq kqVar) {
        this.bob = kqVar;
    }

    public void setDislikeSource(String str) {
        this.csi = str;
        this.rjo.oq(str);
    }

    private void kq(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.sns.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (sns.this.rjo != null) {
                    sns.this.rjo.csi();
                } else {
                    sns.this.oq();
                }
            }
        });
        setBackgroundColor(Color.parseColor("#80000000"));
        this.kq = new com.bytedance.sdk.openadsdk.bob.dgq(context, this.rjo);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = bss.oq(getContext(), 20.0f);
        layoutParams.rightMargin = bss.oq(getContext(), 20.0f);
        this.kq.setLayoutParams(layoutParams);
        this.kq.setClickable(true);
        csi();
    }

    public sns(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public sns(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public sns(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rhi = false;
        this.rjo = new com.bytedance.sdk.openadsdk.bob.nn();
        kq(context, attributeSet);
    }

    public void kq() {
        if (this.kq.getParent() == null) {
            addView(this.kq);
        }
        setVisibility(0);
        this.rhi = true;
        kq kqVar = this.bob;
        if (kqVar != null) {
            kqVar.kq(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.bob.nn.oq
    public void kq(int i) {
        if (com.bytedance.sdk.openadsdk.bob.nn.oq == i) {
            FilterWord filterWordOq = this.rjo.oq();
            if (filterWordOq == null || com.bytedance.sdk.openadsdk.bob.nn.kq.equals(filterWordOq)) {
                return;
            }
            kq kqVar = this.bob;
            if (kqVar != null) {
                try {
                    kqVar.kq(filterWordOq);
                } catch (Throwable unused) {
                }
            }
            oq();
            return;
        }
        if (com.bytedance.sdk.openadsdk.bob.nn.bob == i) {
            oq();
        } else if (com.bytedance.sdk.openadsdk.bob.nn.csi == i) {
            bob();
        }
    }
}
