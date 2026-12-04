package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.InterceptScrollEditText;
import com.mathsolvenow.panda.ui.view.TextFlexboxLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogReAnswerBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final View btnClose;

    @NonNull
    public final AppCompatImageView btnCloseView;

    @NonNull
    public final ShapeTextView btnPrimary;

    @NonNull
    public final InterceptScrollEditText etInput;

    @NonNull
    public final AppCompatImageView ivAddImg;

    @NonNull
    public final NestedScrollView layoutReasons;

    @NonNull
    public final FrameLayout layoutRoot;

    @NonNull
    public final RecyclerView rvImages;

    @NonNull
    public final ShapeConstraintLayout sheetRoot;

    @NonNull
    public final AppCompatTextView tvSubmit;

    @NonNull
    public final TextView tvTitle;

    @NonNull
    public final TextFlexboxLayout viewReasons;

    public DialogReAnswerBinding(@NonNull FrameLayout frameLayout, @NonNull View view, @NonNull AppCompatImageView appCompatImageView, @NonNull ShapeTextView shapeTextView, @NonNull InterceptScrollEditText interceptScrollEditText, @NonNull AppCompatImageView appCompatImageView2, @NonNull NestedScrollView nestedScrollView, @NonNull FrameLayout frameLayout2, @NonNull RecyclerView recyclerView, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull TextFlexboxLayout textFlexboxLayout) {
        this.a = frameLayout;
        this.btnClose = view;
        this.btnCloseView = appCompatImageView;
        this.btnPrimary = shapeTextView;
        this.etInput = interceptScrollEditText;
        this.ivAddImg = appCompatImageView2;
        this.layoutReasons = nestedScrollView;
        this.layoutRoot = frameLayout2;
        this.rvImages = recyclerView;
        this.sheetRoot = shapeConstraintLayout;
        this.tvSubmit = appCompatTextView;
        this.tvTitle = textView;
        this.viewReasons = textFlexboxLayout;
    }

    @NonNull
    public static DialogReAnswerBinding bind(@NonNull View view) {
        int i = R.id.btnClose;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnClose);
        if (viewFindChildViewById != null) {
            i = R.id.btnCloseView;
            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnCloseView);
            if (appCompatImageViewFindChildViewById != null) {
                i = R.id.btnPrimary;
                ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnPrimary);
                if (shapeTextViewFindChildViewById != null) {
                    i = R.id.etInput;
                    InterceptScrollEditText interceptScrollEditText = (InterceptScrollEditText) ViewBindings.findChildViewById(view, R.id.etInput);
                    if (interceptScrollEditText != null) {
                        i = R.id.ivAddImg;
                        AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivAddImg);
                        if (appCompatImageViewFindChildViewById2 != null) {
                            i = R.id.layoutReasons;
                            NestedScrollView nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutReasons);
                            if (nestedScrollViewFindChildViewById != null) {
                                FrameLayout frameLayout = (FrameLayout) view;
                                i = R.id.rvImages;
                                RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rvImages);
                                if (recyclerViewFindChildViewById != null) {
                                    i = R.id.sheetRoot;
                                    ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.sheetRoot);
                                    if (shapeConstraintLayoutFindChildViewById != null) {
                                        i = R.id.tvSubmit;
                                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvSubmit);
                                        if (appCompatTextViewFindChildViewById != null) {
                                            i = 2131363600;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131363600);
                                            if (textView != null) {
                                                i = R.id.viewReasons;
                                                TextFlexboxLayout textFlexboxLayout = (TextFlexboxLayout) ViewBindings.findChildViewById(view, R.id.viewReasons);
                                                if (textFlexboxLayout != null) {
                                                    return new DialogReAnswerBinding(frameLayout, viewFindChildViewById, appCompatImageViewFindChildViewById, shapeTextViewFindChildViewById, interceptScrollEditText, appCompatImageViewFindChildViewById2, nestedScrollViewFindChildViewById, frameLayout, recyclerViewFindChildViewById, shapeConstraintLayoutFindChildViewById, appCompatTextViewFindChildViewById, textView, textFlexboxLayout);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogReAnswerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogReAnswerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_re_answer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public FrameLayout getRoot() {
        return this.a;
    }
}
