package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityQrLoginBindingImpl extends ActivityQrLoginBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(2131363600, 1);
        sparseIntArray.put(R.id.btnClose, 2);
        sparseIntArray.put(R.id.cameraContainer, 3);
        sparseIntArray.put(R.id.cameraPreview, 4);
        sparseIntArray.put(R.id.scanLine, 5);
        sparseIntArray.put(R.id.tvStatus, 6);
        sparseIntArray.put(R.id.loginCard, 7);
        sparseIntArray.put(R.id.btnLoginOnMobile, 8);
        sparseIntArray.put(R.id.scrollControls, 9);
        sparseIntArray.put(R.id.guide, 10);
        sparseIntArray.put(R.id.tvStepTwo, 11);
        sparseIntArray.put(R.id.btnPermission, 12);
        sparseIntArray.put(R.id.btnRetry, 13);
        sparseIntArray.put(R.id.successPanel, 14);
        sparseIntArray.put(R.id.tvSuccessDescription, 15);
        sparseIntArray.put(R.id.tvSuccessEmail, 16);
    }

    public ActivityQrLoginBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, b, c));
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

    public ActivityQrLoginBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageButton) objArr[2], (ShapeTextView) objArr[8], (ShapeTextView) objArr[12], (ShapeTextView) objArr[13], (FrameLayout) objArr[3], (PreviewView) objArr[4], (LinearLayout) objArr[10], (ConstraintLayout) objArr[0], (ShapeLinearLayout) objArr[7], (AppCompatImageView) objArr[5], (NestedScrollView) objArr[9], (NestedScrollView) objArr[14], (ShapeTextView) objArr[6], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[16], (AppCompatTextView) objArr[1]);
        this.a = -1L;
        this.layoutRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
