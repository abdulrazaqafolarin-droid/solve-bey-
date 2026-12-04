package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewNewHomeTutorBinding implements ViewBinding {

    @NonNull
    public final ShapeFrameLayout a;

    @NonNull
    public final FrameLayout artwork;

    @NonNull
    public final LinearLayout copy;

    public ViewNewHomeTutorBinding(@NonNull ShapeFrameLayout shapeFrameLayout, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout) {
        this.a = shapeFrameLayout;
        this.artwork = frameLayout;
        this.copy = linearLayout;
    }

    @NonNull
    public static ViewNewHomeTutorBinding bind(@NonNull View view) {
        int i = R.id.artwork;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.artwork);
        if (frameLayout != null) {
            i = R.id.copy;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.copy);
            if (linearLayout != null) {
                return new ViewNewHomeTutorBinding((ShapeFrameLayout) view, frameLayout, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewNewHomeTutorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewNewHomeTutorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_new_home_tutor, viewGroup, false);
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
