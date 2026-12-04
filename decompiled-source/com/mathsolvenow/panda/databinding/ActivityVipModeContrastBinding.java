package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.AIModeContrastView;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityVipModeContrastBinding extends ViewDataBinding {

    @NonNull
    public final ShapeTextView btnBottom;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvTitle;

    @NonNull
    public final AIModeContrastView viewAIContrast;

    public ActivityVipModeContrastBinding(Object obj, View view, int i, ShapeTextView shapeTextView, ConstraintLayout constraintLayout, TitleView titleView, AppCompatTextView appCompatTextView, AIModeContrastView aIModeContrastView) {
        super(obj, view, i);
        this.btnBottom = shapeTextView;
        this.main = constraintLayout;
        this.titleView = titleView;
        this.tvTitle = appCompatTextView;
        this.viewAIContrast = aIModeContrastView;
    }

    public static ActivityVipModeContrastBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVipModeContrastBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVipModeContrastBinding) ViewDataBinding.bind(obj, view, R.layout.activity_vip_mode_contrast);
    }

    @NonNull
    @Deprecated
    public static ActivityVipModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVipModeContrastBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_mode_contrast, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVipModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVipModeContrastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVipModeContrastBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_mode_contrast, (ViewGroup) null, false, obj);
    }
}
