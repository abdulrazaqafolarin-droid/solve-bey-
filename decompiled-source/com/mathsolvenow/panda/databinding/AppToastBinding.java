package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class AppToastBinding implements ViewBinding {

    @NonNull
    public final ShapeFrameLayout a;

    @NonNull
    public final TextView text;

    public AppToastBinding(@NonNull ShapeFrameLayout shapeFrameLayout, @NonNull TextView textView) {
        this.a = shapeFrameLayout;
        this.text = textView;
    }

    @NonNull
    public static AppToastBinding bind(@NonNull View view) {
        TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131363397);
        if (textView != null) {
            return new AppToastBinding((ShapeFrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363397)));
    }

    @NonNull
    public static AppToastBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static AppToastBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.app_toast, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeFrameLayout getRoot() {
        return this.a;
    }
}
