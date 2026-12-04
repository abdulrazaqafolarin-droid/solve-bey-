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
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogChangeAppearanceBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivClose;

    @NonNull
    public final AppCompatTextView title;

    @NonNull
    public final ShapeTextView txtAuto;

    @NonNull
    public final ShapeTextView txtDark;

    @NonNull
    public final ShapeTextView txtLight;

    @NonNull
    public final View viewClose;

    public DialogChangeAppearanceBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeTextView shapeTextView, @NonNull ShapeTextView shapeTextView2, @NonNull ShapeTextView shapeTextView3, @NonNull View view) {
        this.a = shapeConstraintLayout;
        this.ivClose = appCompatImageView;
        this.title = appCompatTextView;
        this.txtAuto = shapeTextView;
        this.txtDark = shapeTextView2;
        this.txtLight = shapeTextView3;
        this.viewClose = view;
    }

    @NonNull
    public static DialogChangeAppearanceBinding bind(@NonNull View view) {
        int i = R.id.ivClose;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivClose);
        if (appCompatImageViewFindChildViewById != null) {
            i = 2131363429;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363429);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.txtAuto;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.txtAuto);
                if (shapeTextViewFindChildViewById != null) {
                    i = R.id.txtDark;
                    ShapeTextView shapeTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.txtDark);
                    if (shapeTextViewFindChildViewById2 != null) {
                        i = R.id.txtLight;
                        ShapeTextView shapeTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.txtLight);
                        if (shapeTextViewFindChildViewById3 != null) {
                            i = R.id.viewClose;
                            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewClose);
                            if (viewFindChildViewById != null) {
                                return new DialogChangeAppearanceBinding((ShapeConstraintLayout) view, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById, shapeTextViewFindChildViewById, shapeTextViewFindChildViewById2, shapeTextViewFindChildViewById3, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogChangeAppearanceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogChangeAppearanceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_appearance, viewGroup, false);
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
