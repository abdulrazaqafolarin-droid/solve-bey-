package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemArtJudgeQuestionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final ShapeTextView tvArtQuestionNumber;

    @NonNull
    public final AppCompatTextView tvQuestion;

    public ItemArtJudgeQuestionBinding(@NonNull LinearLayout linearLayout, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = linearLayout;
        this.tvArtQuestionNumber = shapeTextView;
        this.tvQuestion = appCompatTextView;
    }

    @NonNull
    public static ItemArtJudgeQuestionBinding bind(@NonNull View view) {
        int i = R.id.tvArtQuestionNumber;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvArtQuestionNumber);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.tvQuestion;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvQuestion);
            if (appCompatTextViewFindChildViewById != null) {
                return new ItemArtJudgeQuestionBinding((LinearLayout) view, shapeTextViewFindChildViewById, appCompatTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemArtJudgeQuestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemArtJudgeQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_art_judge_question, viewGroup, false);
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
