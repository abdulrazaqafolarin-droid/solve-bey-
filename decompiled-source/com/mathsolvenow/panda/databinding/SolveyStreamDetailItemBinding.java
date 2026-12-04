package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolveyStreamDetailItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout layoutItem;

    @NonNull
    public final TeXView webview;

    public SolveyStreamDetailItemBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TeXView teXView) {
        this.a = linearLayout;
        this.layoutItem = linearLayout2;
        this.webview = teXView;
    }

    @NonNull
    public static SolveyStreamDetailItemBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.webview);
        if (teXView != null) {
            return new SolveyStreamDetailItemBinding(linearLayout, linearLayout, teXView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.webview)));
    }

    @NonNull
    public static SolveyStreamDetailItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SolveyStreamDetailItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.solvey_stream_detail_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
