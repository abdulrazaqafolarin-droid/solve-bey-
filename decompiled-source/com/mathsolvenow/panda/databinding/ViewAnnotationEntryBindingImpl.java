package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.v9.AnnotationCircleLoaderView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ViewAnnotationEntryBindingImpl extends ViewAnnotationEntryBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.mainContainer, 1);
        sparseIntArray.put(R.id.loadingView, 2);
        sparseIntArray.put(R.id.titleText, 3);
        sparseIntArray.put(R.id.failedContainer, 4);
        sparseIntArray.put(R.id.retryButton, 5);
        sparseIntArray.put(R.id.failureInfoContainer, 6);
        sparseIntArray.put(R.id.failureText, 7);
    }

    public ViewAnnotationEntryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, b, c));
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

    public ViewAnnotationEntryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[0], (LinearLayout) objArr[4], (LinearLayout) objArr[6], (AppCompatTextView) objArr[7], (AnnotationCircleLoaderView) objArr[2], (LinearLayout) objArr[1], (FrameLayout) objArr[5], (AppCompatTextView) objArr[3]);
        this.a = -1L;
        this.annotationEntryRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
