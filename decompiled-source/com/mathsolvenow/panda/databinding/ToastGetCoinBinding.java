package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ToastGetCoinBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ImageView ivGem;

    @NonNull
    public final TextView tvGem;

    public ToastGetCoinBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.a = shapeLinearLayout;
        this.ivGem = imageView;
        this.tvGem = textView;
    }

    @NonNull
    public static ToastGetCoinBinding bind(@NonNull View view) {
        int i = R.id.iv_gem;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.iv_gem);
        if (imageView != null) {
            i = R.id.tv_gem;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tv_gem);
            if (textView != null) {
                return new ToastGetCoinBinding((ShapeLinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ToastGetCoinBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ToastGetCoinBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.toast_get_coin, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
