package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewLoginSubjectTypewriterBinding implements ViewBinding {

    @NonNull
    public final View a;

    @NonNull
    public final AppCompatTextView tvSubject;

    @NonNull
    public final View viewCursor;

    public ViewLoginSubjectTypewriterBinding(@NonNull View view, @NonNull AppCompatTextView appCompatTextView, @NonNull View view2) {
        this.a = view;
        this.tvSubject = appCompatTextView;
        this.viewCursor = view2;
    }

    @NonNull
    public static ViewLoginSubjectTypewriterBinding bind(@NonNull View view) {
        int i = R.id.tvSubject;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvSubject);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.viewCursor;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewCursor);
            if (viewFindChildViewById != null) {
                return new ViewLoginSubjectTypewriterBinding(view, appCompatTextViewFindChildViewById, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewLoginSubjectTypewriterBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_login_subject_typewriter, viewGroup);
        return bind(viewGroup);
    }

    @NonNull
    public View getRoot() {
        return this.a;
    }
}
