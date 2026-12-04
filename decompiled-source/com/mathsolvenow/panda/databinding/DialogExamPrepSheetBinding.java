package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogExamPrepSheetBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ShapeFrameLayout close;

    @NonNull
    public final LinearLayout rows;

    @NonNull
    public final NestedScrollView scroll;

    @NonNull
    public final AppCompatTextView status;

    public DialogExamPrepSheetBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull LinearLayout linearLayout, @NonNull NestedScrollView nestedScrollView, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeLinearLayout;
        this.close = shapeFrameLayout;
        this.rows = linearLayout;
        this.scroll = nestedScrollView;
        this.status = appCompatTextView;
    }

    @NonNull
    public static DialogExamPrepSheetBinding bind(@NonNull View view) {
        int i = R.id.close;
        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.close);
        if (shapeFrameLayoutFindChildViewById != null) {
            i = R.id.rows;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.rows);
            if (linearLayout != null) {
                i = R.id.scroll;
                NestedScrollView nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.scroll);
                if (nestedScrollViewFindChildViewById != null) {
                    i = R.id.status;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.status);
                    if (appCompatTextViewFindChildViewById != null) {
                        return new DialogExamPrepSheetBinding((ShapeLinearLayout) view, shapeFrameLayoutFindChildViewById, linearLayout, nestedScrollViewFindChildViewById, appCompatTextViewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogExamPrepSheetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogExamPrepSheetBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_exam_prep_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
