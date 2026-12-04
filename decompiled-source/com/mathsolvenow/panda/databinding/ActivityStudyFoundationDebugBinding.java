package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityStudyFoundationDebugBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final AppCompatButton btnDeckList;

    @NonNull
    public final AppCompatButton btnGate;

    @NonNull
    public final AppCompatButton btnIdToken;

    @NonNull
    public final AppCompatButton btnLoadBridgeDemo;

    @NonNull
    public final LinearLayout layoutRoot;

    @NonNull
    public final AppCompatTextView tvStatus;

    @NonNull
    public final FrameLayout webBridgeDemo;

    public ActivityStudyFoundationDebugBinding(@NonNull LinearLayout linearLayout, @NonNull AppCompatButton appCompatButton, @NonNull AppCompatButton appCompatButton2, @NonNull AppCompatButton appCompatButton3, @NonNull AppCompatButton appCompatButton4, @NonNull LinearLayout linearLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull FrameLayout frameLayout) {
        this.a = linearLayout;
        this.btnDeckList = appCompatButton;
        this.btnGate = appCompatButton2;
        this.btnIdToken = appCompatButton3;
        this.btnLoadBridgeDemo = appCompatButton4;
        this.layoutRoot = linearLayout2;
        this.tvStatus = appCompatTextView;
        this.webBridgeDemo = frameLayout;
    }

    @NonNull
    public static ActivityStudyFoundationDebugBinding bind(@NonNull View view) {
        int i = R.id.btnDeckList;
        AppCompatButton appCompatButtonFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnDeckList);
        if (appCompatButtonFindChildViewById != null) {
            i = R.id.btnGate;
            AppCompatButton appCompatButtonFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.btnGate);
            if (appCompatButtonFindChildViewById2 != null) {
                i = R.id.btnIdToken;
                AppCompatButton appCompatButtonFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.btnIdToken);
                if (appCompatButtonFindChildViewById3 != null) {
                    i = R.id.btnLoadBridgeDemo;
                    AppCompatButton appCompatButtonFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.btnLoadBridgeDemo);
                    if (appCompatButtonFindChildViewById4 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i = R.id.tvStatus;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvStatus);
                        if (appCompatTextViewFindChildViewById != null) {
                            i = R.id.webBridgeDemo;
                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.webBridgeDemo);
                            if (frameLayout != null) {
                                return new ActivityStudyFoundationDebugBinding(linearLayout, appCompatButtonFindChildViewById, appCompatButtonFindChildViewById2, appCompatButtonFindChildViewById3, appCompatButtonFindChildViewById4, linearLayout, appCompatTextViewFindChildViewById, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityStudyFoundationDebugBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityStudyFoundationDebugBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_study_foundation_debug, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public LinearLayout getRoot() {
        return this.a;
    }
}
