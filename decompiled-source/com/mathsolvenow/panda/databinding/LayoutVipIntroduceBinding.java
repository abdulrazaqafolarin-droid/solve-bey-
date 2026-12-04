package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class LayoutVipIntroduceBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatImageView ivBetterAI;

    @NonNull
    public final AppCompatImageView ivNoAds;

    @NonNull
    public final AppCompatImageView ivUnlimited;

    @NonNull
    public final ConstraintLayout layoutVipIntroduce;

    @NonNull
    public final AppCompatTextView tvBetterAI;

    @NonNull
    public final AppCompatTextView tvNoAds;

    @NonNull
    public final AppCompatTextView tvUnlimited;

    public LayoutVipIntroduceBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull AppCompatImageView appCompatImageView3, @NonNull ConstraintLayout constraintLayout2, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatTextView appCompatTextView2, @NonNull AppCompatTextView appCompatTextView3) {
        this.a = constraintLayout;
        this.ivBetterAI = appCompatImageView;
        this.ivNoAds = appCompatImageView2;
        this.ivUnlimited = appCompatImageView3;
        this.layoutVipIntroduce = constraintLayout2;
        this.tvBetterAI = appCompatTextView;
        this.tvNoAds = appCompatTextView2;
        this.tvUnlimited = appCompatTextView3;
    }

    @NonNull
    public static LayoutVipIntroduceBinding bind(@NonNull View view) {
        int i = R.id.ivBetterAI;
        AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.ivBetterAI);
        if (appCompatImageViewFindChildViewById != null) {
            i = R.id.ivNoAds;
            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.ivNoAds);
            if (appCompatImageViewFindChildViewById2 != null) {
                i = R.id.ivUnlimited;
                AppCompatImageView appCompatImageViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.ivUnlimited);
                if (appCompatImageViewFindChildViewById3 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.tvBetterAI;
                    AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvBetterAI);
                    if (appCompatTextViewFindChildViewById != null) {
                        i = R.id.tvNoAds;
                        AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tvNoAds);
                        if (appCompatTextViewFindChildViewById2 != null) {
                            i = R.id.tvUnlimited;
                            AppCompatTextView appCompatTextViewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tvUnlimited);
                            if (appCompatTextViewFindChildViewById3 != null) {
                                return new LayoutVipIntroduceBinding(constraintLayout, appCompatImageViewFindChildViewById, appCompatImageViewFindChildViewById2, appCompatImageViewFindChildViewById3, constraintLayout, appCompatTextViewFindChildViewById, appCompatTextViewFindChildViewById2, appCompatTextViewFindChildViewById3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static LayoutVipIntroduceBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutVipIntroduceBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_vip_introduce, viewGroup, false);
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
