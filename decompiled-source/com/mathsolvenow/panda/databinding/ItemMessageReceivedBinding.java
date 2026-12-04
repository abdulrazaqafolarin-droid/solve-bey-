package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXViewV2;
import com.mathsolvenow.panda.ui.view.DotProgressBar;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemMessageReceivedBinding implements ViewBinding {

    @NonNull
    public final ShapeRelativeLayout a;

    @NonNull
    public final LinearLayout lyTryAgain;

    @NonNull
    public final DotProgressBar pbLoading;

    @NonNull
    public final TextView textReceived;

    @NonNull
    public final TeXViewV2 textReceivedWebview;

    public ItemMessageReceivedBinding(@NonNull ShapeRelativeLayout shapeRelativeLayout, @NonNull LinearLayout linearLayout, @NonNull DotProgressBar dotProgressBar, @NonNull TextView textView, @NonNull TeXViewV2 teXViewV2) {
        this.a = shapeRelativeLayout;
        this.lyTryAgain = linearLayout;
        this.pbLoading = dotProgressBar;
        this.textReceived = textView;
        this.textReceivedWebview = teXViewV2;
    }

    @NonNull
    public static ItemMessageReceivedBinding bind(@NonNull View view) {
        int i = R.id.ly_try_again;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.ly_try_again);
        if (linearLayout != null) {
            i = R.id.pb_loading;
            DotProgressBar dotProgressBar = (DotProgressBar) ViewBindings.findChildViewById(view, R.id.pb_loading);
            if (dotProgressBar != null) {
                i = R.id.text_received;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.text_received);
                if (textView != null) {
                    i = R.id.text_received_webview;
                    TeXViewV2 teXViewV2 = (TeXViewV2) ViewBindings.findChildViewById(view, R.id.text_received_webview);
                    if (teXViewV2 != null) {
                        return new ItemMessageReceivedBinding((ShapeRelativeLayout) view, linearLayout, dotProgressBar, textView, teXViewV2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemMessageReceivedBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMessageReceivedBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_message_received, viewGroup, false);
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
