package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.v9.media.ZoomableImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ItemImageGalleryFullscreenBinding extends ViewDataBinding {

    @NonNull
    public final ZoomableImageView imageView;

    @NonNull
    public final FrameLayout rootLayout;

    public ItemImageGalleryFullscreenBinding(Object obj, View view, int i, ZoomableImageView zoomableImageView, FrameLayout frameLayout) {
        super(obj, view, i);
        this.imageView = zoomableImageView;
        this.rootLayout = frameLayout;
    }

    public static ItemImageGalleryFullscreenBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ItemImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ItemImageGalleryFullscreenBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ItemImageGalleryFullscreenBinding) ViewDataBinding.bind(obj, view, R.layout.item_image_gallery_fullscreen);
    }

    @NonNull
    @Deprecated
    public static ItemImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ItemImageGalleryFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_image_gallery_fullscreen, viewGroup, z, obj);
    }

    @NonNull
    public static ItemImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemImageGalleryFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ItemImageGalleryFullscreenBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_image_gallery_fullscreen, (ViewGroup) null, false, obj);
    }
}
