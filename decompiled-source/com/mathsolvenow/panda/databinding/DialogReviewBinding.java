package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.InterceptScrollEditText;
import com.mathsolvenow.panda.ui.view.StarRatingView;
import com.mathsolvenow.panda.ui.view.TextFlexboxLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogReviewBinding implements ViewBinding {

    @NonNull
    public final NestedScrollView a;

    @NonNull
    public final ShapeTextView actionButton;

    @NonNull
    public final View closeButton;

    @NonNull
    public final AppCompatImageView closeButtonView;

    @NonNull
    public final View emptyPlaceView;

    @NonNull
    public final InterceptScrollEditText etFeedback;

    @NonNull
    public final LinearLayout layoutContent;

    @NonNull
    public final ShapeConstraintLayout layoutDialogReviewContent;

    @NonNull
    public final FrameLayout layoutEdit;

    @NonNull
    public final NestedScrollView layoutFeedBack;

    @NonNull
    public final View layoutReviewRoot;

    @NonNull
    public final StarRatingView layoutStar;

    @NonNull
    public final TextFlexboxLayout tflFeedback;

    @NonNull
    public final TextView titleView;

    public DialogReviewBinding(@NonNull NestedScrollView nestedScrollView, @NonNull ShapeTextView shapeTextView, @NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull View view2, @NonNull InterceptScrollEditText interceptScrollEditText, @NonNull LinearLayout linearLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull FrameLayout frameLayout, @NonNull NestedScrollView nestedScrollView2, @NonNull View view3, @NonNull StarRatingView starRatingView, @NonNull TextFlexboxLayout textFlexboxLayout, @NonNull TextView textView) {
        this.a = nestedScrollView;
        this.actionButton = shapeTextView;
        this.closeButton = view;
        this.closeButtonView = appCompatImageView;
        this.emptyPlaceView = view2;
        this.etFeedback = interceptScrollEditText;
        this.layoutContent = linearLayout;
        this.layoutDialogReviewContent = shapeConstraintLayout;
        this.layoutEdit = frameLayout;
        this.layoutFeedBack = nestedScrollView2;
        this.layoutReviewRoot = view3;
        this.layoutStar = starRatingView;
        this.tflFeedback = textFlexboxLayout;
        this.titleView = textView;
    }

    @NonNull
    public static DialogReviewBinding bind(@NonNull View view) {
        int i = R.id.actionButton;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.actionButton);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.closeButton;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.closeButton);
            if (viewFindChildViewById != null) {
                i = R.id.closeButtonView;
                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.closeButtonView);
                if (appCompatImageViewFindChildViewById != null) {
                    i = R.id.emptyPlaceView;
                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.emptyPlaceView);
                    if (viewFindChildViewById2 != null) {
                        i = R.id.etFeedback;
                        InterceptScrollEditText interceptScrollEditText = (InterceptScrollEditText) ViewBindings.findChildViewById(view, R.id.etFeedback);
                        if (interceptScrollEditText != null) {
                            i = R.id.layoutContent;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.layoutContent);
                            if (linearLayout != null) {
                                i = R.id.layoutDialogReviewContent;
                                ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutDialogReviewContent);
                                if (shapeConstraintLayoutFindChildViewById != null) {
                                    i = R.id.layoutEdit;
                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.layoutEdit);
                                    if (frameLayout != null) {
                                        i = R.id.layoutFeedBack;
                                        NestedScrollView nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutFeedBack);
                                        if (nestedScrollViewFindChildViewById != null) {
                                            i = R.id.layoutReviewRoot;
                                            View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.layoutReviewRoot);
                                            if (viewFindChildViewById3 != null) {
                                                i = R.id.layoutStar;
                                                StarRatingView starRatingView = (StarRatingView) ViewBindings.findChildViewById(view, R.id.layoutStar);
                                                if (starRatingView != null) {
                                                    i = R.id.tflFeedback;
                                                    TextFlexboxLayout textFlexboxLayout = (TextFlexboxLayout) ViewBindings.findChildViewById(view, R.id.tflFeedback);
                                                    if (textFlexboxLayout != null) {
                                                        i = R.id.titleView;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.titleView);
                                                        if (textView != null) {
                                                            return new DialogReviewBinding((NestedScrollView) view, shapeTextViewFindChildViewById, viewFindChildViewById, appCompatImageViewFindChildViewById, viewFindChildViewById2, interceptScrollEditText, linearLayout, shapeConstraintLayoutFindChildViewById, frameLayout, nestedScrollViewFindChildViewById, viewFindChildViewById3, starRatingView, textFlexboxLayout, textView);
                                                        }
                                                    }
                                                }
                                            }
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
    public static DialogReviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_review, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public NestedScrollView getRoot() {
        return this.a;
    }
}
