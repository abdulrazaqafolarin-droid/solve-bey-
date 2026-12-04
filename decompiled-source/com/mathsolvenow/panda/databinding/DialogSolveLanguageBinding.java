package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogSolveLanguageBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final AppCompatImageView btnClose;

    @NonNull
    public final AppCompatEditText etSearch;

    @NonNull
    public final AppCompatImageView ivSearchIcon;

    @NonNull
    public final ItemSolveLanguageCurrentBinding layoutCurrentLanguage;

    @NonNull
    public final ShapeConstraintLayout layoutSearch;

    @NonNull
    public final ConstraintLayout layoutTitle;

    @NonNull
    public final RecyclerView rvOtherLanguages;

    @NonNull
    public final AppCompatTextView tvCurrentLanguageTitle;

    @NonNull
    public final AppCompatTextView tvOtherLanguagesTitle;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogSolveLanguageBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatEditText appCompatEditText, @NonNull AppCompatImageView appCompatImageView2, @NonNull ItemSolveLanguageCurrentBinding itemSolveLanguageCurrentBinding, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = shapeConstraintLayout;
        this.btnClose = appCompatImageView;
        this.etSearch = appCompatEditText;
        this.ivSearchIcon = appCompatImageView2;
        this.layoutCurrentLanguage = itemSolveLanguageCurrentBinding;
        this.layoutSearch = shapeConstraintLayout2;
        this.layoutTitle = constraintLayout;
        this.rvOtherLanguages = recyclerView;
        this.tvCurrentLanguageTitle = appCompatTextView;
        this.tvOtherLanguagesTitle = appCompatTextView2;
        this.tvTitle = appCompatTextView3;
    }

    @NonNull
    public static DialogSolveLanguageBinding bind(@NonNull View view) {
        int i = R.id.btnClose;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnClose);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.etSearch;
            AppCompatEditText appCompatEditTextFindChildViewById = ViewBindings.findChildViewById(view, R.id.etSearch);
            if (appCompatEditTextFindChildViewById != null) {
                i = R.id.ivSearchIcon;
                AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivSearchIcon);
                if (appCompatImageViewFindChildViewById2 != null) {
                    i = R.id.layoutCurrentLanguage;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutCurrentLanguage);
                    if (viewFindChildViewById != null) {
                        ItemSolveLanguageCurrentBinding itemSolveLanguageCurrentBindingBind = ItemSolveLanguageCurrentBinding.bind(viewFindChildViewById);
                        i = R.id.layoutSearch;
                        ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutSearch);
                        if (shapeConstraintLayoutFindChildViewById != null) {
                            i = R.id.layoutTitle;
                            ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutTitle);
                            if (constraintLayoutFindChildViewById != null) {
                                i = R.id.rvOtherLanguages;
                                RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rvOtherLanguages);
                                if (recyclerViewFindChildViewById != null) {
                                    i = R.id.tvCurrentLanguageTitle;
                                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvCurrentLanguageTitle);
                                    if (appCompatTextViewFindChildViewById != null) {
                                        i = R.id.tvOtherLanguagesTitle;
                                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvOtherLanguagesTitle);
                                        if (appCompatTextViewFindChildViewById2 != null) {
                                            i = 2131363600;
                                            AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, 2131363600);
                                            if (appCompatTextViewFindChildViewById3 != null) {
                                                return new DialogSolveLanguageBinding((ShapeConstraintLayout) view, appCompatImageViewFindChildViewById, appCompatEditTextFindChildViewById, appCompatImageViewFindChildViewById2, itemSolveLanguageCurrentBindingBind, shapeConstraintLayoutFindChildViewById, constraintLayoutFindChildViewById, recyclerViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3);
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
    public static DialogSolveLanguageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSolveLanguageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_solve_language, viewGroup, false);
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
