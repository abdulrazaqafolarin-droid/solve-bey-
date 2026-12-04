package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolveyStreamDetailItemQuestionBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final ShapeConstraintLayout layoutItem;

    @NonNull
    public final ShapeView layoutQuestionTip;

    @NonNull
    public final AppCompatTextView tvQuestion;

    public SolveyStreamDetailItemQuestionBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull ShapeView shapeView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeConstraintLayout;
        this.layoutItem = shapeConstraintLayout2;
        this.layoutQuestionTip = shapeView;
        this.tvQuestion = appCompatTextView;
    }

    @NonNull
    public static SolveyStreamDetailItemQuestionBinding bind(@NonNull View view) {
        ShapeConstraintLayout shapeConstraintLayout = (ShapeConstraintLayout) view;
        int i = R.id.layoutQuestionTip;
        ShapeView shapeViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutQuestionTip);
        if (shapeViewFindChildViewById != null) {
            i = R.id.tvQuestion;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvQuestion);
            if (appCompatTextViewFindChildViewById != null) {
                return new SolveyStreamDetailItemQuestionBinding(shapeConstraintLayout, shapeConstraintLayout, shapeViewFindChildViewById, appCompatTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static SolveyStreamDetailItemQuestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SolveyStreamDetailItemQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.solvey_stream_detail_item_question, viewGroup, false);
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
