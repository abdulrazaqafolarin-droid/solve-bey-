package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.DotView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class FragmentHistoryItemBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatButton btnRefush;

    @NonNull
    public final AppCompatImageView ivAsk;

    @NonNull
    public final ShapeConstraintLayout layoutAsk;

    @NonNull
    public final TextView textStatus;

    @NonNull
    public final AppCompatTextView tvAskContent;

    @NonNull
    public final DotView viewDot;

    @NonNull
    public final RoundCornerImageView viewImage;

    public FragmentHistoryItemBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatButton appCompatButton, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull TextView textView, @NonNull AppCompatTextView appCompatTextView, @NonNull DotView dotView, @NonNull RoundCornerImageView roundCornerImageView) {
        this.a = linearLayout;
        this.btnRefush = appCompatButton;
        this.ivAsk = appCompatImageView;
        this.layoutAsk = shapeConstraintLayout;
        this.textStatus = textView;
        this.tvAskContent = appCompatTextView;
        this.viewDot = dotView;
        this.viewImage = roundCornerImageView;
    }

    @NonNull
    public static FragmentHistoryItemBinding bind(@NonNull View view) {
        int i = R.id.btn_refush;
        AppCompatButton appCompatButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.btn_refush);
        if (appCompatButtonFindChildViewById != null) {
            i = R.id.ivAsk;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivAsk);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.layoutAsk;
                ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutAsk);
                if (shapeConstraintLayoutFindChildViewById != null) {
                    i = R.id.text_status;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.text_status);
                    if (textView != null) {
                        i = R.id.tvAskContent;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvAskContent);
                        if (appCompatTextViewFindChildViewById != null) {
                            i = R.id.view_dot;
                            DotView dotView = (DotView) ViewBindings.findChildViewById(view, R.id.view_dot);
                            if (dotView != null) {
                                i = R.id.view_image;
                                RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.view_image);
                                if (roundCornerImageView != null) {
                                    return new FragmentHistoryItemBinding((LinearLayout) view, appCompatButtonFindChildViewById, appCompatImageViewFindChildViewById, shapeConstraintLayoutFindChildViewById, textView, appCompatTextViewFindChildViewById, dotView, roundCornerImageView);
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
    public static FragmentHistoryItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentHistoryItemBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_history_item, viewGroup, false);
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
