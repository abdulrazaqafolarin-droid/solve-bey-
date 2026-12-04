package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityStudySetQaBinding implements ViewBinding {

    @NonNull
    public final ScrollView a;

    @NonNull
    public final AppCompatButton btnArmCancel;

    @NonNull
    public final AppCompatButton btnArmLost;

    @NonNull
    public final AppCompatButton btnArmRejected;

    @NonNull
    public final AppCompatButton btnDisarm;

    @NonNull
    public final AppCompatButton btnReadCounts;

    @NonNull
    public final ScrollView layoutRoot;

    @NonNull
    public final AppCompatTextView tvStatus;

    public ActivityStudySetQaBinding(@NonNull ScrollView scrollView, @NonNull AppCompatButton appCompatButton, @NonNull AppCompatButton appCompatButton2, @NonNull AppCompatButton appCompatButton3, @NonNull AppCompatButton appCompatButton4, @NonNull AppCompatButton appCompatButton5, @NonNull ScrollView scrollView2, @NonNull AppCompatTextView appCompatTextView) {
        this.a = scrollView;
        this.btnArmCancel = appCompatButton;
        this.btnArmLost = appCompatButton2;
        this.btnArmRejected = appCompatButton3;
        this.btnDisarm = appCompatButton4;
        this.btnReadCounts = appCompatButton5;
        this.layoutRoot = scrollView2;
        this.tvStatus = appCompatTextView;
    }

    @NonNull
    public static ActivityStudySetQaBinding bind(@NonNull View view) {
        int i = R.id.btnArmCancel;
        AppCompatButton appCompatButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnArmCancel);
        if (appCompatButtonFindChildViewById != null) {
            i = R.id.btnArmLost;
            AppCompatButton appCompatButtonFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.btnArmLost);
            if (appCompatButtonFindChildViewById2 != null) {
                i = R.id.btnArmRejected;
                AppCompatButton appCompatButtonFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.btnArmRejected);
                if (appCompatButtonFindChildViewById3 != null) {
                    i = R.id.btnDisarm;
                    AppCompatButton appCompatButtonFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.btnDisarm);
                    if (appCompatButtonFindChildViewById4 != null) {
                        i = R.id.btnReadCounts;
                        AppCompatButton appCompatButtonFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.btnReadCounts);
                        if (appCompatButtonFindChildViewById5 != null) {
                            ScrollView scrollView = (ScrollView) view;
                            i = R.id.tvStatus;
                            AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvStatus);
                            if (appCompatTextViewFindChildViewById != null) {
                                return new ActivityStudySetQaBinding(scrollView, appCompatButtonFindChildViewById, appCompatButtonFindChildViewById2, appCompatButtonFindChildViewById3, appCompatButtonFindChildViewById4, appCompatButtonFindChildViewById5, scrollView, appCompatTextViewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityStudySetQaBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityStudySetQaBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_study_set_qa, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ScrollView getRoot() {
        return this.a;
    }
}
