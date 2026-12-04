package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;
import com.yalantis.ucrop.view.UCropView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityMultiPhotoBindingImpl extends ActivityMultiPhotoBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts c = null;

    @Nullable
    public static final SparseIntArray d;

    @NonNull
    public final ConstraintLayout a;
    public long b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d = sparseIntArray;
        sparseIntArray.put(R.id.previewView, 1);
        sparseIntArray.put(R.id.btnClose, 2);
        sparseIntArray.put(R.id.btnFlash, 3);
        sparseIntArray.put(R.id.btnRotate, 4);
        sparseIntArray.put(R.id.btnEditDelete, 5);
        sparseIntArray.put(R.id.topBarBarrier, 6);
        sparseIntArray.put(R.id.editCropView, 7);
        sparseIntArray.put(R.id.cameraBar, 8);
        sparseIntArray.put(R.id.btnShutter, 9);
        sparseIntArray.put(R.id.btnShutterCrop, 10);
        sparseIntArray.put(R.id.btnPhotos, 11);
        sparseIntArray.put(R.id.bottomRow, 12);
        sparseIntArray.put(R.id.firstPhotoContainer, 13);
        sparseIntArray.put(R.id.layoutFirstThumbnail, 14);
        sparseIntArray.put(R.id.ivFirstThumbnail, 15);
        sparseIntArray.put(R.id.viewFirstSeparator, 16);
        sparseIntArray.put(R.id.rvThumbnails, 17);
        sparseIntArray.put(R.id.btnSolve, 18);
    }

    public ActivityMultiPhotoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, c, d));
    }

    public void executeBindings() {
        synchronized (this) {
            this.b = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.b != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.b = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    public ActivityMultiPhotoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[12], (AppCompatImageView) objArr[2], (AppCompatImageView) objArr[5], (AppCompatImageView) objArr[3], (LinearLayout) objArr[11], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[10], (ShapeTextView) objArr[18], (LinearLayout) objArr[8], (UCropView) objArr[7], (LinearLayout) objArr[13], (RoundCornerImageView) objArr[15], (ShapeFrameLayout) objArr[14], (PreviewView) objArr[1], (RecyclerView) objArr[17], (Barrier) objArr[6], (ShapeTextView) objArr[16]);
        this.b = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
