package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityQuestionVideoFullscreenBindingImpl extends ActivityQuestionVideoFullscreenBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.videoWebView, 1);
        sparseIntArray.put(R.id.loadingProgress, 2);
        sparseIntArray.put(R.id.logoText, 3);
        sparseIntArray.put(R.id.btnClose, 4);
        sparseIntArray.put(R.id.errorText, 5);
        sparseIntArray.put(R.id.feedbackAskingView, 6);
        sparseIntArray.put(R.id.feedbackAskingText, 7);
        sparseIntArray.put(R.id.feedbackThumbUp, 8);
        sparseIntArray.put(R.id.feedbackThumbDown, 9);
        sparseIntArray.put(R.id.feedbackPositiveView, 10);
        sparseIntArray.put(R.id.feedbackNegativeView, 11);
        sparseIntArray.put(R.id.feedbackNegativeText, 12);
        sparseIntArray.put(R.id.feedbackThanksView, 13);
        sparseIntArray.put(R.id.feedbackOverlay, 14);
        sparseIntArray.put(R.id.feedbackPopupContainer, 15);
        sparseIntArray.put(R.id.feedbackPopupTitle, 16);
        sparseIntArray.put(R.id.feedbackOptionsLayout, 17);
        sparseIntArray.put(R.id.feedbackOptionFast, 18);
        sparseIntArray.put(R.id.feedbackOptionGlitch, 19);
        sparseIntArray.put(R.id.feedbackOptionQuality, 20);
        sparseIntArray.put(R.id.feedbackOptionUnderstand, 21);
        sparseIntArray.put(R.id.feedbackOptionDetail, 22);
        sparseIntArray.put(R.id.feedbackOptionWrong, 23);
        sparseIntArray.put(R.id.feedbackSendButton, 24);
        sparseIntArray.put(R.id.feedbackCancelButton, 25);
    }

    public ActivityQuestionVideoFullscreenBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, b, c));
    }

    public void executeBindings() {
        synchronized (this) {
            this.a = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.a != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.a = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    public ActivityQuestionVideoFullscreenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[4], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[7], (ShapeLinearLayout) objArr[6], (AppCompatTextView) objArr[25], (AppCompatTextView) objArr[12], (ShapeLinearLayout) objArr[11], (ShapeTextView) objArr[22], (ShapeTextView) objArr[18], (ShapeTextView) objArr[19], (ShapeTextView) objArr[20], (ShapeTextView) objArr[21], (ShapeTextView) objArr[23], (LinearLayout) objArr[17], (FrameLayout) objArr[14], (ShapeConstraintLayout) objArr[15], (AppCompatTextView) objArr[16], (ShapeLinearLayout) objArr[10], (ShapeTextView) objArr[24], (ShapeLinearLayout) objArr[13], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[8], (ProgressBar) objArr[2], (AppCompatTextView) objArr[3], (ConstraintLayout) objArr[0], (WebView) objArr[1]);
        this.a = -1L;
        this.rootLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
