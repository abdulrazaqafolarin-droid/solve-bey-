package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogDoubleSelectBinding implements ViewBinding {

    @NonNull
    public final ShapeFrameLayout a;

    @NonNull
    public final AppCompatTextView btnCancel;

    @NonNull
    public final AppCompatTextView btnConfirm;

    @NonNull
    public final AppCompatTextView tvContent;

    @NonNull
    public final TextView tvTitle;

    public DialogDoubleSelectBinding(@NonNull ShapeFrameLayout shapeFrameLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3, @NonNull TextView textView) {
        this.a = shapeFrameLayout;
        this.btnCancel = appCompatTextView;
        this.btnConfirm = appCompatTextView2;
        this.tvContent = appCompatTextView3;
        this.tvTitle = textView;
    }

    @NonNull
    public static DialogDoubleSelectBinding bind(@NonNull View view) {
        int i = R.id.btnCancel;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnCancel);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.btnConfirm;
            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.btnConfirm);
            if (appCompatTextViewFindChildViewById2 != null) {
                i = R.id.tvContent;
                AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tvContent);
                if (appCompatTextViewFindChildViewById3 != null) {
                    i = 2131363600;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, 2131363600);
                    if (textView != null) {
                        return new DialogDoubleSelectBinding((ShapeFrameLayout) view, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogDoubleSelectBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogDoubleSelectBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_double_select, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeFrameLayout getRoot() {
        return this.a;
    }
}
