package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.ui.view.DotProgressBar;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolveyStreamGraphItemBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final DotProgressBar graphLoading;

    @NonNull
    public final TeXView graphView;

    @NonNull
    public final Group groupGraphFull;

    @NonNull
    public final Group groupGraphLoading;

    @NonNull
    public final AppCompatImageView ivFullScreenArrow;

    @NonNull
    public final View layoutGraphFull;

    @NonNull
    public final ConstraintLayout layoutItem;

    @NonNull
    public final AppCompatTextView tvFullScreen;

    @NonNull
    public final AppCompatTextView tvGraphLoadingMsg;

    public SolveyStreamGraphItemBinding(@NonNull ConstraintLayout constraintLayout, @NonNull DotProgressBar dotProgressBar, @NonNull TeXView teXView, @NonNull Group group, @NonNull Group group2, @NonNull AppCompatImageView appCompatImageView, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = constraintLayout;
        this.graphLoading = dotProgressBar;
        this.graphView = teXView;
        this.groupGraphFull = group;
        this.groupGraphLoading = group2;
        this.ivFullScreenArrow = appCompatImageView;
        this.layoutGraphFull = view;
        this.layoutItem = constraintLayout2;
        this.tvFullScreen = appCompatTextView;
        this.tvGraphLoadingMsg = appCompatTextView2;
    }

    @NonNull
    public static SolveyStreamGraphItemBinding bind(@NonNull View view) {
        int i = R.id.graphLoading;
        DotProgressBar dotProgressBar = (DotProgressBar) ViewBindings.findChildViewById(view, R.id.graphLoading);
        if (dotProgressBar != null) {
            i = R.id.graphView;
            TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.graphView);
            if (teXView != null) {
                i = R.id.groupGraphFull;
                Group groupFindChildViewById = ViewBindings.findChildViewById(view, R.id.groupGraphFull);
                if (groupFindChildViewById != null) {
                    i = R.id.groupGraphLoading;
                    Group groupFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.groupGraphLoading);
                    if (groupFindChildViewById2 != null) {
                        i = R.id.ivFullScreenArrow;
                        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivFullScreenArrow);
                        if (appCompatImageViewFindChildViewById != null) {
                            i = R.id.layoutGraphFull;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutGraphFull);
                            if (viewFindChildViewById != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i = R.id.tvFullScreen;
                                AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvFullScreen);
                                if (appCompatTextViewFindChildViewById != null) {
                                    i = R.id.tvGraphLoadingMsg;
                                    AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvGraphLoadingMsg);
                                    if (appCompatTextViewFindChildViewById2 != null) {
                                        return new SolveyStreamGraphItemBinding(constraintLayout, dotProgressBar, teXView, groupFindChildViewById, groupFindChildViewById2, appCompatImageViewFindChildViewById, viewFindChildViewById, constraintLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SolveyStreamGraphItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SolveyStreamGraphItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.solvey_stream_graph_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
