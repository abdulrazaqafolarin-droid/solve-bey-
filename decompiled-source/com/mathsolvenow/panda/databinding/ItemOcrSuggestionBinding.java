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
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemOcrSuggestionBinding implements ViewBinding {

    @NonNull
    public final ShapeRelativeLayout a;

    @NonNull
    public final ImageView ivArrow;

    @NonNull
    public final TextView tvSuggestion;

    public ItemOcrSuggestionBinding(@NonNull ShapeRelativeLayout shapeRelativeLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.a = shapeRelativeLayout;
        this.ivArrow = imageView;
        this.tvSuggestion = textView;
    }

    @NonNull
    public static ItemOcrSuggestionBinding bind(@NonNull View view) {
        int i = R.id.iv_arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.iv_arrow);
        if (imageView != null) {
            i = R.id.tv_suggestion;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tv_suggestion);
            if (textView != null) {
                return new ItemOcrSuggestionBinding((ShapeRelativeLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemOcrSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemOcrSuggestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ocr_suggestion, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeRelativeLayout getRoot() {
        return this.a;
    }
}
