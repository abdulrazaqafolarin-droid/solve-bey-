package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewAnswerFeedbackButtonsBinding implements ViewBinding {

    @NonNull
    public final HorizontalScrollView a;

    @NonNull
    public final ShapeConstraintLayout btnMoreConcise;

    @NonNull
    public final ShapeConstraintLayout btnMoreDetailed;

    @NonNull
    public final ShapeLinearLayout btnReAnswer;

    @NonNull
    public final AppCompatTextView tvMoreConcise;

    @NonNull
    public final AppCompatImageView tvMoreConciseIcon;

    @NonNull
    public final AppCompatTextView tvMoreDetailed;

    @NonNull
    public final AppCompatImageView tvMoreDetailedIcon;

    @NonNull
    public final ShapeTextView tvReAnswer;

    public ViewAnswerFeedbackButtonsBinding(@NonNull HorizontalScrollView horizontalScrollView, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatImageView appCompatImageView2, @NonNull ShapeTextView shapeTextView) {
        this.a = horizontalScrollView;
        this.btnMoreConcise = shapeConstraintLayout;
        this.btnMoreDetailed = shapeConstraintLayout2;
        this.btnReAnswer = shapeLinearLayout;
        this.tvMoreConcise = appCompatTextView;
        this.tvMoreConciseIcon = appCompatImageView;
        this.tvMoreDetailed = appCompatTextView2;
        this.tvMoreDetailedIcon = appCompatImageView2;
        this.tvReAnswer = shapeTextView;
    }

    @NonNull
    public static ViewAnswerFeedbackButtonsBinding bind(@NonNull View view) {
        int i = R.id.btnMoreConcise;
        ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnMoreConcise);
        if (shapeConstraintLayoutFindChildViewById != null) {
            i = R.id.btnMoreDetailed;
            ShapeConstraintLayout shapeConstraintLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.btnMoreDetailed);
            if (shapeConstraintLayoutFindChildViewById2 != null) {
                i = R.id.btnReAnswer;
                ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnReAnswer);
                if (shapeLinearLayoutFindChildViewById != null) {
                    i = R.id.tvMoreConcise;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvMoreConcise);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.tvMoreConciseIcon;
                        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvMoreConciseIcon);
                        if (appCompatImageViewFindChildViewById != null) {
                            i = R.id.tvMoreDetailed;
                            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvMoreDetailed);
                            if (appCompatTextViewFindChildViewById2 != null) {
                                i = R.id.tvMoreDetailedIcon;
                                AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvMoreDetailedIcon);
                                if (appCompatImageViewFindChildViewById2 != null) {
                                    i = R.id.tvReAnswer;
                                    ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvReAnswer);
                                    if (shapeTextViewFindChildViewById != null) {
                                        return new ViewAnswerFeedbackButtonsBinding((HorizontalScrollView) view, shapeConstraintLayoutFindChildViewById, shapeConstraintLayoutFindChildViewById2, shapeLinearLayoutFindChildViewById, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatImageViewFindChildViewById2, shapeTextViewFindChildViewById);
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
    public static ViewAnswerFeedbackButtonsBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewAnswerFeedbackButtonsBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_answer_feedback_buttons, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public HorizontalScrollView getRoot() {
        return this.a;
    }
}
