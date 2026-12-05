package com.flyjingfish.openimagelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.flyjingfish.openimagelib.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class OpenImageIndicatorImageBinding implements ViewBinding {

    @NonNull
    public final ImageView a;

    @NonNull
    public final ImageView ivShowPos;

    public OpenImageIndicatorImageBinding(@NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.a = imageView;
        this.ivShowPos = imageView2;
    }

    @NonNull
    public static OpenImageIndicatorImageBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ImageView imageView = (ImageView) view;
        return new OpenImageIndicatorImageBinding(imageView, imageView);
    }

    @NonNull
    public static OpenImageIndicatorImageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OpenImageIndicatorImageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.open_image_indicator_image, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ImageView getRoot() {
        return this.a;
    }
}
