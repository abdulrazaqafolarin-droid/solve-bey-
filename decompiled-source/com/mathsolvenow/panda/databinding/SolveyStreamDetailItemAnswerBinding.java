package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.ui.detail.ReAnswerEntryView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolveyStreamDetailItemAnswerBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final TeXView answerWebView;

    @NonNull
    public final ShapeView breathingLightView;

    @NonNull
    public final ReAnswerEntryView detailReAnswerEntry;

    @NonNull
    public final ShapeView layoutFATip;

    @NonNull
    public final ShapeConstraintLayout layoutItem;

    @NonNull
    public final LottieAnimationView lottieFinalAnswer;

    @NonNull
    public final AppCompatTextView tvFinalAnswer;

    public SolveyStreamDetailItemAnswerBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull TeXView teXView, @NonNull ShapeView shapeView, @NonNull ReAnswerEntryView reAnswerEntryView, @NonNull ShapeView shapeView2, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull LottieAnimationView lottieAnimationView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeConstraintLayout;
        this.answerWebView = teXView;
        this.breathingLightView = shapeView;
        this.detailReAnswerEntry = reAnswerEntryView;
        this.layoutFATip = shapeView2;
        this.layoutItem = shapeConstraintLayout2;
        this.lottieFinalAnswer = lottieAnimationView;
        this.tvFinalAnswer = appCompatTextView;
    }

    @NonNull
    public static SolveyStreamDetailItemAnswerBinding bind(@NonNull View view) {
        int i = R.id.answerWebView;
        TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.answerWebView);
        if (teXView != null) {
            i = R.id.breathingLightView;
            ShapeView shapeViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.breathingLightView);
            if (shapeViewFindChildViewById != null) {
                i = R.id.detailReAnswerEntry;
                ReAnswerEntryView reAnswerEntryView = (ReAnswerEntryView) ViewBindings.findChildViewById(view, R.id.detailReAnswerEntry);
                if (reAnswerEntryView != null) {
                    i = R.id.layoutFATip;
                    ShapeView shapeViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.layoutFATip);
                    if (shapeViewFindChildViewById2 != null) {
                        ShapeConstraintLayout shapeConstraintLayout = (ShapeConstraintLayout) view;
                        i = R.id.lottieFinalAnswer;
                        LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.lottieFinalAnswer);
                        if (lottieAnimationViewFindChildViewById != null) {
                            i = R.id.tvFinalAnswer;
                            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvFinalAnswer);
                            if (appCompatTextViewFindChildViewById != null) {
                                return new SolveyStreamDetailItemAnswerBinding(shapeConstraintLayout, teXView, shapeViewFindChildViewById, reAnswerEntryView, shapeViewFindChildViewById2, shapeConstraintLayout, lottieAnimationViewFindChildViewById, appCompatTextViewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SolveyStreamDetailItemAnswerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SolveyStreamDetailItemAnswerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.solvey_stream_detail_item_answer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
