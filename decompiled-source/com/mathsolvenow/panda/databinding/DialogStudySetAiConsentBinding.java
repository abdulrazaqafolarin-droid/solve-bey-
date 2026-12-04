package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogStudySetAiConsentBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatTextView allowButton;

    @NonNull
    public final AppCompatTextView declineButton;

    @NonNull
    public final View firstDivider;

    @NonNull
    public final AppCompatTextView message;

    @NonNull
    public final View secondDivider;

    @NonNull
    public final AppCompatTextView title;

    public DialogStudySetAiConsentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull View view, @NonNull AppCompatTextView appCompatTextView3, @NonNull View view2, @NonNull AppCompatTextView appCompatTextView4) {
        this.a = constraintLayout;
        this.allowButton = appCompatTextView;
        this.declineButton = appCompatTextView2;
        this.firstDivider = view;
        this.message = appCompatTextView3;
        this.secondDivider = view2;
        this.title = appCompatTextView4;
    }

    @NonNull
    public static DialogStudySetAiConsentBinding bind(@NonNull View view) {
        int i = R.id.allowButton;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.allowButton);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.declineButton;
            AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.declineButton);
            if (appCompatTextViewFindChildViewById2 != null) {
                i = R.id.firstDivider;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.firstDivider);
                if (viewFindChildViewById != null) {
                    i = 2131362959;
                    AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, 2131362959);
                    if (appCompatTextViewFindChildViewById3 != null) {
                        i = R.id.secondDivider;
                        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.secondDivider);
                        if (viewFindChildViewById2 != null) {
                            i = 2131363429;
                            AppCompatTextView appCompatTextViewFindChildViewById4 = ViewBindings.findChildViewById(view, 2131363429);
                            if (appCompatTextViewFindChildViewById4 != null) {
                                return new DialogStudySetAiConsentBinding((ConstraintLayout) view, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, viewFindChildViewById, appCompatTextViewFindChildViewById3, viewFindChildViewById2, appCompatTextViewFindChildViewById4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogStudySetAiConsentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogStudySetAiConsentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_study_set_ai_consent, viewGroup, false);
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
