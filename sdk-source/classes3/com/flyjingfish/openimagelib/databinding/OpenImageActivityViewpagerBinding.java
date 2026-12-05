package com.flyjingfish.openimagelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.R;
import com.flyjingfish.openimagelib.widget.TouchCloseLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class OpenImageActivityViewpagerBinding implements ViewBinding {

    @NonNull
    public final TouchCloseLayout a;

    @NonNull
    public final FrameLayout flTouchView;

    @NonNull
    public final View vBg;

    @NonNull
    public final ViewPager2 viewPager;

    public OpenImageActivityViewpagerBinding(@NonNull TouchCloseLayout touchCloseLayout, @NonNull FrameLayout frameLayout, @NonNull View view, @NonNull ViewPager2 viewPager2) {
        this.a = touchCloseLayout;
        this.flTouchView = frameLayout;
        this.vBg = view;
        this.viewPager = viewPager2;
    }

    @NonNull
    public static OpenImageActivityViewpagerBinding bind(@NonNull View view) {
        View viewFindChildViewById;
        ViewPager2 viewPager2FindChildViewById;
        int i = R.id.fl_touch_view;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout == null || (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.v_bg))) == null || (viewPager2FindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.viewPager))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OpenImageActivityViewpagerBinding((TouchCloseLayout) view, frameLayout, viewFindChildViewById, viewPager2FindChildViewById);
    }

    @NonNull
    public static OpenImageActivityViewpagerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OpenImageActivityViewpagerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.open_image_activity_viewpager, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public TouchCloseLayout getRoot() {
        return this.a;
    }
}
