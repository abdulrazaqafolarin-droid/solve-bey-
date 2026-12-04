package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class FragmentExamPrepBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final FrameLayout content;

    @NonNull
    public final FrameLayout layoutRoot;

    @NonNull
    public final ProgressBar loading;

    @NonNull
    public final Button retry;

    @NonNull
    public final FrameLayout webContainer;

    public FragmentExamPrepBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3, @NonNull ProgressBar progressBar, @NonNull Button button, @NonNull FrameLayout frameLayout4) {
        this.a = frameLayout;
        this.content = frameLayout2;
        this.layoutRoot = frameLayout3;
        this.loading = progressBar;
        this.retry = button;
        this.webContainer = frameLayout4;
    }

    @NonNull
    public static FragmentExamPrepBinding bind(@NonNull View view) {
        int i = 2131362166;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, 2131362166);
        if (frameLayout != null) {
            FrameLayout frameLayout2 = (FrameLayout) view;
            i = R.id.loading;
            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R.id.loading);
            if (progressBar != null) {
                i = R.id.retry;
                Button button = (Button) ViewBindings.findChildViewById(view, R.id.retry);
                if (button != null) {
                    i = R.id.webContainer;
                    FrameLayout frameLayout3 = (FrameLayout) ViewBindings.findChildViewById(view, R.id.webContainer);
                    if (frameLayout3 != null) {
                        return new FragmentExamPrepBinding(frameLayout2, frameLayout, frameLayout2, progressBar, button, frameLayout3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentExamPrepBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentExamPrepBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_exam_prep, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
