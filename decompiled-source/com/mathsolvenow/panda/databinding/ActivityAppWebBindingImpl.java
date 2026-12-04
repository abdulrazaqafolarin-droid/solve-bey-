package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityAppWebBindingImpl extends ActivityAppWebBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.titleView, 1);
        sparseIntArray.put(R.id.layoutWebContainer, 2);
        sparseIntArray.put(R.id.progressLoading, 3);
        sparseIntArray.put(R.id.layoutError, 4);
        sparseIntArray.put(R.id.tvError, 5);
        sparseIntArray.put(R.id.btnRetry, 6);
        sparseIntArray.put(R.id.layoutTutorVoiceLoading, 7);
        sparseIntArray.put(R.id.ivTutorVoiceLoading, 8);
        sparseIntArray.put(R.id.btnTutorVoiceCancel, 9);
    }

    public ActivityAppWebBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, b, c));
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

    public ActivityAppWebBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[9], (AppCompatImageView) objArr[8], (LinearLayout) objArr[4], (LinearLayout) objArr[0], (FrameLayout) objArr[7], (FrameLayout) objArr[2], (ProgressBar) objArr[3], (TitleView) objArr[1], (AppCompatTextView) objArr[5]);
        this.a = -1L;
        this.layoutRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
