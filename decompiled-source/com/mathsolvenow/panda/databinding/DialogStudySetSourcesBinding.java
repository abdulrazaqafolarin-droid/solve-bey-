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
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogStudySetSourcesBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final LinearLayout sources;

    @NonNull
    public final AppCompatTextView title;

    public DialogStudySetSourcesBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull LinearLayout linearLayout, @NonNull AppCompatTextView appCompatTextView) {
        this.a = shapeLinearLayout;
        this.sources = linearLayout;
        this.title = appCompatTextView;
    }

    @NonNull
    public static DialogStudySetSourcesBinding bind(@NonNull View view) {
        int i = R.id.sources;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.sources);
        if (linearLayout != null) {
            i = 2131363429;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363429);
            if (appCompatTextViewFindChildViewById != null) {
                return new DialogStudySetSourcesBinding((ShapeLinearLayout) view, linearLayout, appCompatTextViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogStudySetSourcesBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogStudySetSourcesBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_study_set_sources, viewGroup, false);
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
