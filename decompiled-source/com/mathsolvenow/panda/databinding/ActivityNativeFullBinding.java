package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.ads.nativetemplates.TemplateView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityNativeFullBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final ConstraintLayout layoutMain;

    @NonNull
    public final TemplateView template;

    @NonNull
    public final View viewClose;

    public ActivityNativeFullBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TemplateView templateView, @NonNull View view) {
        this.a = constraintLayout;
        this.ivClose = appCompatImageView;
        this.layoutMain = constraintLayout2;
        this.template = templateView;
        this.viewClose = view;
    }

    @NonNull
    public static ActivityNativeFullBinding bind(@NonNull View view) {
        int i = R.id.ivClose;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
        if (appCompatImageViewFindChildViewById != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.template;
            TemplateView templateViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.template);
            if (templateViewFindChildViewById != null) {
                i = R.id.viewClose;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewClose);
                if (viewFindChildViewById != null) {
                    return new ActivityNativeFullBinding(constraintLayout, appCompatImageViewFindChildViewById, constraintLayout, templateViewFindChildViewById, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityNativeFullBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityNativeFullBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_native_full, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
