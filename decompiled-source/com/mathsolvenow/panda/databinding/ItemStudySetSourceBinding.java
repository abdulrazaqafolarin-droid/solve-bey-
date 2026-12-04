package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemStudySetSourceBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final AppCompatImageView icon;

    @NonNull
    public final AppCompatTextView subtitle;

    @NonNull
    public final AppCompatTextView title;

    public ItemStudySetSourceBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = shapeLinearLayout;
        this.icon = appCompatImageView;
        this.subtitle = appCompatTextView;
        this.title = appCompatTextView2;
    }

    @NonNull
    public static ItemStudySetSourceBinding bind(@NonNull View view) {
        int i = 2131362427;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, 2131362427);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.subtitle;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.subtitle);
            if (appCompatTextViewFindChildViewById != null) {
                i = 2131363429;
                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363429);
                if (appCompatTextViewFindChildViewById2 != null) {
                    return new ItemStudySetSourceBinding((ShapeLinearLayout) view, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemStudySetSourceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemStudySetSourceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_study_set_source, viewGroup, false);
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
