package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewTitleBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout a;

    @NonNull
    public final AppCompatImageView backButton;

    @NonNull
    public final RelativeLayout layoutTitle;

    @NonNull
    public final AppCompatTextView rightButton;

    @NonNull
    public final TextView titleTextView;

    @NonNull
    public final View viewBottomLine;

    public ViewTitleBinding(@NonNull RelativeLayout relativeLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull RelativeLayout relativeLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull View view) {
        this.a = relativeLayout;
        this.backButton = appCompatImageView;
        this.layoutTitle = relativeLayout2;
        this.rightButton = appCompatTextView;
        this.titleTextView = textView;
        this.viewBottomLine = view;
    }

    @NonNull
    public static ViewTitleBinding bind(@NonNull View view) {
        int i = R.id.back_button;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.back_button);
        if (appCompatImageViewFindChildViewById != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R.id.right_button;
            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.right_button);
            if (appCompatTextViewFindChildViewById != null) {
                i = R.id.title_text_view;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.title_text_view);
                if (textView != null) {
                    i = R.id.viewBottomLine;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewBottomLine);
                    if (viewFindChildViewById != null) {
                        return new ViewTitleBinding(relativeLayout, appCompatImageViewFindChildViewById, relativeLayout, appCompatTextViewFindChildViewById, textView, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewTitleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewTitleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.a;
    }
}
