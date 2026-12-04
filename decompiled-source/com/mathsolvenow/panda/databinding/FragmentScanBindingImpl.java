package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.GridOverlayView;
import com.mathsolvenow.panda.ui.view.SelectView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class FragmentScanBindingImpl extends FragmentScanBinding {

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
        sparseIntArray.put(R.id.preview_view, 1);
        sparseIntArray.put(R.id.maskedNewSelectView, 2);
        sparseIntArray.put(R.id.gridOverlayView, 3);
        sparseIntArray.put(R.id.tvPhotoHint, 4);
        sparseIntArray.put(R.id.ivPhotoFocus, 5);
        sparseIntArray.put(R.id.ocrTensorFlow, 6);
        sparseIntArray.put(R.id.ly_gwc, 7);
        sparseIntArray.put(R.id.tv_gwc_count, 8);
        sparseIntArray.put(R.id.iv_car, 9);
        sparseIntArray.put(R.id.tv_login, 10);
        sparseIntArray.put(R.id.layoutVip, 11);
        sparseIntArray.put(R.id.tvVip, 12);
        sparseIntArray.put(R.id.btn_s, 13);
        sparseIntArray.put(R.id.btn_q, 14);
        sparseIntArray.put(R.id.solveToolbar, 15);
        sparseIntArray.put(R.id.solveClose, 16);
        sparseIntArray.put(R.id.solveHistory, 17);
        sparseIntArray.put(R.id.solveChat, 18);
        sparseIntArray.put(R.id.solveCalculator, 19);
        sparseIntArray.put(R.id.tv_coins_gpt3, 20);
        sparseIntArray.put(R.id.layoutModeSwitch, 21);
        sparseIntArray.put(R.id.tvModeMultiple, 22);
        sparseIntArray.put(R.id.tvModeSingle, 23);
        sparseIntArray.put(R.id.ly_bottom_button, 24);
        sparseIntArray.put(R.id.view_photos, 25);
        sparseIntArray.put(R.id.btn_photo, 26);
        sparseIntArray.put(R.id.btnSaveLoading, 27);
        sparseIntArray.put(R.id.btn_save, 28);
        sparseIntArray.put(R.id.btn_calculator, 29);
        sparseIntArray.put(R.id.icBottomRight, 30);
        sparseIntArray.put(R.id.tvBottomRight, 31);
    }

    public FragmentScanBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 32, c, d));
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

    public FragmentScanBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[29], (ImageView) objArr[26], (AppCompatImageView) objArr[14], (AppCompatImageView) objArr[13], (AppCompatImageButton) objArr[28], (AppCompatImageButton) objArr[27], (GridOverlayView) objArr[3], (AppCompatImageView) objArr[30], (ImageView) objArr[9], (AppCompatImageView) objArr[5], (ShapeLinearLayout) objArr[21], (FrameLayout) objArr[11], (LinearLayout) objArr[24], (LinearLayout) objArr[7], (SelectView) objArr[2], (Group) objArr[6], (PreviewView) objArr[1], (AppCompatImageButton) objArr[19], (AppCompatImageButton) objArr[18], (ShapeFrameLayout) objArr[16], (AppCompatImageButton) objArr[17], (LinearLayout) objArr[15], (TextView) objArr[31], (TextView) objArr[20], (TextView) objArr[8], (TextView) objArr[10], (ShapeTextView) objArr[22], (ShapeTextView) objArr[23], (AppCompatTextView) objArr[4], (ShapeTextView) objArr[12], (LinearLayout) objArr[25]);
        this.b = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
