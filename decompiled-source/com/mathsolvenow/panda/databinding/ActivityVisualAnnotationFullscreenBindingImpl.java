package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationPhotoView;
import com.mathsolvenow.panda.ui.view.TopRoundedClipLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityVisualAnnotationFullscreenBindingImpl extends ActivityVisualAnnotationFullscreenBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.topBar, 1);
        sparseIntArray.put(R.id.btnClose, 2);
        sparseIntArray.put(R.id.titleText, 3);
        sparseIntArray.put(R.id.photoView, 4);
        sparseIntArray.put(R.id.annotationWebContainer, 5);
        sparseIntArray.put(R.id.annotationWebView, 6);
        sparseIntArray.put(R.id.dragArea, 7);
        sparseIntArray.put(R.id.dragIndicator, 8);
    }

    public ActivityVisualAnnotationFullscreenBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, b, c));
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

    public ActivityVisualAnnotationFullscreenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TopRoundedClipLayout) objArr[5], (TeXViewV4) objArr[6], (AppCompatImageView) objArr[2], (FrameLayout) objArr[7], (View) objArr[8], (VisualAnnotationPhotoView) objArr[4], (ConstraintLayout) objArr[0], (AppCompatTextView) objArr[3], (ConstraintLayout) objArr[1]);
        this.a = -1L;
        this.rootLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
