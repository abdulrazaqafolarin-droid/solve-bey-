package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityHistorySelectionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatImageButton btnClose;

    @NonNull
    public final ShapeTextView btnConfirm;

    @NonNull
    public final AppCompatButton btnRetry;

    @NonNull
    public final AppCompatImageView emptyIcon;

    @NonNull
    public final RecyclerView historyList;

    @NonNull
    public final LinearLayout layoutRoot;

    @NonNull
    public final ProgressBar loading;

    @NonNull
    public final AppCompatCheckBox selectAll;

    @NonNull
    public final LinearLayout statusContainer;

    @NonNull
    public final AppCompatTextView statusText;

    public ActivityHistorySelectionBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatImageButton appCompatImageButton, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatButton appCompatButton, @NonNull AppCompatImageView appCompatImageView, @NonNull RecyclerView recyclerView, @NonNull LinearLayout linearLayout2, @NonNull ProgressBar progressBar, @NonNull AppCompatCheckBox appCompatCheckBox, @NonNull LinearLayout linearLayout3, @NonNull AppCompatTextView appCompatTextView) {
        this.a = linearLayout;
        this.btnClose = appCompatImageButton;
        this.btnConfirm = shapeTextView;
        this.btnRetry = appCompatButton;
        this.emptyIcon = appCompatImageView;
        this.historyList = recyclerView;
        this.layoutRoot = linearLayout2;
        this.loading = progressBar;
        this.selectAll = appCompatCheckBox;
        this.statusContainer = linearLayout3;
        this.statusText = appCompatTextView;
    }

    @NonNull
    public static ActivityHistorySelectionBinding bind(@NonNull View view) {
        int i = R.id.btnClose;
        AppCompatImageButton appCompatImageButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnClose);
        if (appCompatImageButtonFindChildViewById != null) {
            i = R.id.btnConfirm;
            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnConfirm);
            if (shapeTextViewFindChildViewById != null) {
                i = R.id.btnRetry;
                AppCompatButton appCompatButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnRetry);
                if (appCompatButtonFindChildViewById != null) {
                    i = R.id.emptyIcon;
                    AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.emptyIcon);
                    if (appCompatImageViewFindChildViewById != null) {
                        i = R.id.historyList;
                        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.historyList);
                        if (recyclerViewFindChildViewById != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i = R.id.loading;
                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, R.id.loading);
                            if (progressBar != null) {
                                i = R.id.selectAll;
                                AppCompatCheckBox appCompatCheckBoxFindChildViewById = ViewBindings.findChildViewById(view, R.id.selectAll);
                                if (appCompatCheckBoxFindChildViewById != null) {
                                    i = R.id.statusContainer;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.statusContainer);
                                    if (linearLayout2 != null) {
                                        i = R.id.statusText;
                                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.statusText);
                                        if (appCompatTextViewFindChildViewById != null) {
                                            return new ActivityHistorySelectionBinding(linearLayout, appCompatImageButtonFindChildViewById, shapeTextViewFindChildViewById, appCompatButtonFindChildViewById, appCompatImageViewFindChildViewById, recyclerViewFindChildViewById, linearLayout, progressBar, appCompatCheckBoxFindChildViewById, linearLayout2, appCompatTextViewFindChildViewById);
                                        }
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
    public static ActivityHistorySelectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityHistorySelectionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_history_selection, viewGroup, false);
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
