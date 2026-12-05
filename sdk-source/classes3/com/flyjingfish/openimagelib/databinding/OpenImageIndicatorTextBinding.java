package com.flyjingfish.openimagelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.flyjingfish.openimagelib.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class OpenImageIndicatorTextBinding implements ViewBinding {

    @NonNull
    public final TextView a;

    @NonNull
    public final TextView tvShowPos;

    public OpenImageIndicatorTextBinding(@NonNull TextView textView, @NonNull TextView textView2) {
        this.a = textView;
        this.tvShowPos = textView2;
    }

    @NonNull
    public static OpenImageIndicatorTextBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new OpenImageIndicatorTextBinding(textView, textView);
    }

    @NonNull
    public static OpenImageIndicatorTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static OpenImageIndicatorTextBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z2) {
        View viewInflate = layoutInflater.inflate(R.layout.open_image_indicator_text, viewGroup, false);
        if (z2) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public TextView getRoot() {
        return this.a;
    }
}
