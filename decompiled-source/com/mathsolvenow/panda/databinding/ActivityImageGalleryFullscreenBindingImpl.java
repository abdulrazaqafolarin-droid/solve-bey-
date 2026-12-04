package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityImageGalleryFullscreenBindingImpl extends ActivityImageGalleryFullscreenBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.imagePager, 1);
        sparseIntArray.put(R.id.pageLabel, 2);
        sparseIntArray.put(R.id.btnClose, 3);
        sparseIntArray.put(R.id.bottomInfoContainer, 4);
        sparseIntArray.put(R.id.feedbackContainer, 5);
        sparseIntArray.put(R.id.feedbackLabel, 6);
        sparseIntArray.put(R.id.likeContainer, 7);
        sparseIntArray.put(R.id.likeButton, 8);
        sparseIntArray.put(R.id.dislikeContainer, 9);
        sparseIntArray.put(R.id.dislikeButton, 10);
        sparseIntArray.put(R.id.domainContainer, 11);
        sparseIntArray.put(R.id.domainLogo, 12);
        sparseIntArray.put(R.id.domainLabel, 13);
        sparseIntArray.put(R.id.descriptionText, 14);
    }

    public ActivityImageGalleryFullscreenBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, b, c));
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

    public ActivityImageGalleryFullscreenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[4], (AppCompatImageView) objArr[3], (AppCompatTextView) objArr[14], (AppCompatImageView) objArr[10], (FrameLayout) objArr[9], (LinearLayout) objArr[11], (AppCompatTextView) objArr[13], (AppCompatImageView) objArr[12], (LinearLayout) objArr[5], (AppCompatTextView) objArr[6], (ViewPager2) objArr[1], (AppCompatImageView) objArr[8], (FrameLayout) objArr[7], (AppCompatTextView) objArr[2], (ConstraintLayout) objArr[0]);
        this.a = -1L;
        this.rootLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
