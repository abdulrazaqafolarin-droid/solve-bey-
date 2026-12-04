package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemHistorySelectionQuestionBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatTextView followupText;

    @NonNull
    public final ShapeFrameLayout imageContainer;

    @NonNull
    public final RoundCornerImageView previewImage;

    @NonNull
    public final ShapeTextView questionText;

    @NonNull
    public final AppCompatCheckBox selected;

    public ItemHistorySelectionQuestionBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull RoundCornerImageView roundCornerImageView, @NonNull ShapeTextView shapeTextView, @NonNull AppCompatCheckBox appCompatCheckBox) {
        this.a = linearLayout;
        this.followupText = appCompatTextView;
        this.imageContainer = shapeFrameLayout;
        this.previewImage = roundCornerImageView;
        this.questionText = shapeTextView;
        this.selected = appCompatCheckBox;
    }

    @NonNull
    public static ItemHistorySelectionQuestionBinding bind(@NonNull View view) {
        int i = R.id.followupText;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.followupText);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.imageContainer;
            ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.imageContainer);
            if (shapeFrameLayoutFindChildViewById != null) {
                i = R.id.previewImage;
                RoundCornerImageView roundCornerImageView = (RoundCornerImageView) ViewBindings.findChildViewById(view, R.id.previewImage);
                if (roundCornerImageView != null) {
                    i = R.id.questionText;
                    ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.questionText);
                    if (shapeTextViewFindChildViewById != null) {
                        i = 2131363272;
                        AppCompatCheckBox appCompatCheckBoxFindChildViewById = ViewBindings.findChildViewById(view, 2131363272);
                        if (appCompatCheckBoxFindChildViewById != null) {
                            return new ItemHistorySelectionQuestionBinding((LinearLayout) view, appCompatTextViewFindChildViewById, shapeFrameLayoutFindChildViewById, roundCornerImageView, shapeTextViewFindChildViewById, appCompatCheckBoxFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemHistorySelectionQuestionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemHistorySelectionQuestionBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_history_selection_question, viewGroup, false);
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
