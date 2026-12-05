package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.mxq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends View implements kq<bob> {
    private kq<bob> kq;

    public bob(Context context) {
        this(context, null);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void clickSkip() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void clickSound(String str) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.clickSound(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public View getCloseButton() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            return kqVar.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Object obj = this.kq;
        if (obj instanceof View) {
            return (View) obj;
        }
        return null;
    }

    public bob kq(@NonNull uml umlVar) {
        if (this.kq != null) {
            return this;
        }
        TopLayoutDislike2 topLayoutDislike2Load = new TopLayoutDislike2(getContext()).load(umlVar);
        this.kq = topLayoutDislike2Load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            kq(topLayoutDislike2Load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setCountDownFor1InN(CharSequence charSequence, int i) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setCountDownFor1InN(charSequence, i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setListener(oq oqVar) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setListener(oqVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowDislike(boolean z2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setShowDislike(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowEndCardNextAd(boolean z2, uml umlVar) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setShowEndCardNextAd(z2, umlVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowPlayableNextAd(boolean z2, uml umlVar) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setShowPlayableNextAd(z2, umlVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowSkip(boolean z2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setShowSkip(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setShowSound(boolean z2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setShowSound(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipEnable(boolean z2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setSkipEnable(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipInvisiable() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSkipText(CharSequence charSequence) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setSoundMute(boolean z2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showCloseButton() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showCountDownText() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.kq
    public void showSkipButton() {
        kq<bob> kqVar = this.kq;
        if (kqVar != null) {
            kqVar.showSkipButton();
        }
    }

    public bob(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bob(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void kq(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
        if (view != null) {
            view.setId(mxq.qy);
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }
}
