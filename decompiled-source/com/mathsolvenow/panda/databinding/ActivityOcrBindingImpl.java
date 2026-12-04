package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.CustomProgressBar;
import com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView;
import com.mathsolvenow.panda.ui.view.TypewriterTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityOcrBindingImpl extends ActivityOcrBinding {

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
        sparseIntArray.put(R.id.bg_view, 1);
        sparseIntArray.put(2131362720, 2);
        sparseIntArray.put(R.id.card_view, 3);
        sparseIntArray.put(R.id.crop_view, 4);
        sparseIntArray.put(R.id.scan_view, 5);
        sparseIntArray.put(R.id.groupOldOcr, 6);
        sparseIntArray.put(R.id.ly_tulin, 7);
        sparseIntArray.put(R.id.iv1, 8);
        sparseIntArray.put(R.id.iv2, 9);
        sparseIntArray.put(R.id.tv_result, 10);
        sparseIntArray.put(R.id.pb_progress, 11);
        sparseIntArray.put(R.id.btn_snap_another, 12);
        sparseIntArray.put(R.id.back, 13);
        sparseIntArray.put(R.id.viewTopStatus, 14);
        sparseIntArray.put(R.id.multiPhotoOcrCropView, 15);
    }

    public ActivityOcrBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, c, d));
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

    public ActivityOcrBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[13], (AppCompatImageView) objArr[1], (TextView) objArr[12], (CardView) objArr[3], (AppCompatImageView) objArr[4], (Group) objArr[6], (AppCompatImageView) objArr[8], (AppCompatImageView) objArr[9], (ConstraintLayout) objArr[7], (View) objArr[2], (MultiPhotoOcrUCropView) objArr[15], (CustomProgressBar) objArr[11], (AppCompatImageView) objArr[5], (TypewriterTextView) objArr[10], (View) objArr[14]);
        this.b = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
