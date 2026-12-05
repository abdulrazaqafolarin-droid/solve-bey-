package com.bytedance.sdk.component.adexpress.dynamic.animation.kq;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn extends fou {
    private float csi;
    private kq fou;
    private float rhi;

    public class kq {
        private View oq;

        public kq(View view) {
            this.oq = view;
        }

        public void kq(int i) {
            if (!ViewHierarchyConstants.DIMENSION_TOP_KEY.equals(nn.this.oq.kq())) {
                ViewGroup.LayoutParams layoutParams = this.oq.getLayoutParams();
                layoutParams.height = i;
                this.oq.setLayoutParams(layoutParams);
                this.oq.requestLayout();
                return;
            }
            if (nn.this.bob instanceof ViewGroup) {
                for (int i2 = 0; i2 < ((ViewGroup) nn.this.bob).getChildCount(); i2++) {
                    ((ViewGroup) nn.this.bob).getChildAt(i2).setTranslationY(i - nn.this.csi);
                }
            }
            nn nnVar = nn.this;
            nnVar.bob.setTranslationY(nnVar.csi - i);
        }
    }

    public nn(View view, com.bytedance.sdk.component.adexpress.dynamic.fou.kq kqVar) {
        super(view, kqVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.kq.fou
    public List<ObjectAnimator> kq() {
        int i;
        String str;
        View view = this.bob;
        if ((view instanceof ImageView) && (view.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi)) {
            this.bob = (View) this.bob.getParent();
        }
        this.bob.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.bob, "alpha", 0.0f, 1.0f).setDuration((int) (this.oq.nn() * 1000.0d));
        this.fou = new kq(this.bob);
        final int i2 = this.bob.getLayoutParams().height;
        this.csi = i2;
        this.rhi = this.bob.getLayoutParams().width;
        if (ViewHierarchyConstants.DIMENSION_LEFT_KEY.equals(this.oq.kq()) || "right".equals(this.oq.kq())) {
            i = (int) this.rhi;
            str = ViewHierarchyConstants.DIMENSION_WIDTH_KEY;
        } else {
            str = ViewHierarchyConstants.DIMENSION_HEIGHT_KEY;
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.fou, str, 0, i).setDuration((int) (this.oq.nn() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(kq(duration));
        arrayList.add(kq(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.kq.nn.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                nn.this.fou.kq(i2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        return arrayList;
    }
}
