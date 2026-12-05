package com.flyjingfish.openimagelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.flyjingfish.openimagelib.R;
import com.flyjingfish.openimagelib.photoview.PhotoView;
import com.flyjingfish.openimagelib.widget.LoadingView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class OpenImageFragmentImageBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final PhotoView ivCoverFg;

    @NonNull
    public final LoadingView loadingView;

    @NonNull
    public final PhotoView photoView;

    public OpenImageFragmentImageBinding(@NonNull FrameLayout frameLayout, @NonNull PhotoView photoView, @NonNull LoadingView loadingView, @NonNull PhotoView photoView2) {
        this.a = frameLayout;
        this.ivCoverFg = photoView;
        this.loadingView = loadingView;
        this.photoView = photoView2;
    }

    @NonNull
    public static OpenImageFragmentImageBinding bind(@NonNull View view) {
        int i = R.id.iv_cover_fg;
        PhotoView photoView = (PhotoView) ViewBindings.findChildViewById(view, i);
        if (photoView != null) {
            i = R.id.loading_view;
            LoadingView loadingView = (LoadingView) ViewBindings.findChildViewById(view, i);
            if (loadingView != null) {
                i = R.id.photo_view;
                PhotoView photoView2 = (PhotoView) ViewBindings.findChildViewById(view, i);
                if (photoView2 != null) {
                    return new OpenImageFragmentImageBinding((FrameLayout) view, photoView, loadingView, photoView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static OpenImageFragmentImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OpenImageFragmentImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.open_image_fragment_image, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
