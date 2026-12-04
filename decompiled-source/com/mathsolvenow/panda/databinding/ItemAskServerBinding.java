package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemAskServerBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout groupFeedBack;

    @NonNull
    public final Group layoutError;

    @NonNull
    public final View layoutRetry;

    @NonNull
    public final ConstraintLayout layoutServer;

    @NonNull
    public final LottieAnimationView serverLoading;

    @NonNull
    public final AppCompatTextView tvAskServerName;

    @NonNull
    public final TextView tvError;

    @NonNull
    public final AppCompatImageView viewAskServerHead;

    @NonNull
    public final View viewBad;

    @NonNull
    public final View viewCopy;

    @NonNull
    public final AppCompatImageView viewGood;

    @NonNull
    public final View viewReload;

    @NonNull
    public final View viewRetry;

    @NonNull
    public final TeXView webAskServerMsg;

    public ItemAskServerBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull Group group, @NonNull View view, @NonNull ConstraintLayout constraintLayout2, @NonNull LottieAnimationView lottieAnimationView, @NonNull AppCompatTextView appCompatTextView, @NonNull TextView textView, @NonNull AppCompatImageView appCompatImageView, @NonNull View view2, @NonNull View view3, @NonNull AppCompatImageView appCompatImageView2, @NonNull View view4, @NonNull View view5, @NonNull TeXView teXView) {
        this.a = constraintLayout;
        this.groupFeedBack = linearLayout;
        this.layoutError = group;
        this.layoutRetry = view;
        this.layoutServer = constraintLayout2;
        this.serverLoading = lottieAnimationView;
        this.tvAskServerName = appCompatTextView;
        this.tvError = textView;
        this.viewAskServerHead = appCompatImageView;
        this.viewBad = view2;
        this.viewCopy = view3;
        this.viewGood = appCompatImageView2;
        this.viewReload = view4;
        this.viewRetry = view5;
        this.webAskServerMsg = teXView;
    }

    @NonNull
    public static ItemAskServerBinding bind(@NonNull View view) {
        int i = R.id.groupFeedBack;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.groupFeedBack);
        if (linearLayout != null) {
            i = R.id.layoutError;
            Group groupFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutError);
            if (groupFindChildViewById != null) {
                i = R.id.layoutRetry;
                View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutRetry);
                if (viewFindChildViewById != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.serverLoading;
                    LottieAnimationView lottieAnimationViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.serverLoading);
                    if (lottieAnimationViewFindChildViewById != null) {
                        i = R.id.tvAskServerName;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tvAskServerName);
                        if (appCompatTextViewFindChildViewById != null) {
                            i = R.id.tvError;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvError);
                            if (textView != null) {
                                i = R.id.viewAskServerHead;
                                AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewAskServerHead);
                                if (appCompatImageViewFindChildViewById != null) {
                                    i = R.id.viewBad;
                                    View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewBad);
                                    if (viewFindChildViewById2 != null) {
                                        i = R.id.viewCopy;
                                        View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.viewCopy);
                                        if (viewFindChildViewById3 != null) {
                                            i = R.id.viewGood;
                                            AppCompatImageView appCompatImageViewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewGood);
                                            if (appCompatImageViewFindChildViewById2 != null) {
                                                i = R.id.viewReload;
                                                View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.viewReload);
                                                if (viewFindChildViewById4 != null) {
                                                    i = R.id.viewRetry;
                                                    View viewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.viewRetry);
                                                    if (viewFindChildViewById5 != null) {
                                                        i = R.id.webAskServerMsg;
                                                        TeXView teXView = (TeXView) ViewBindings.findChildViewById(view, R.id.webAskServerMsg);
                                                        if (teXView != null) {
                                                            return new ItemAskServerBinding(constraintLayout, linearLayout, groupFindChildViewById, viewFindChildViewById, constraintLayout, lottieAnimationViewFindChildViewById, appCompatTextViewFindChildViewById, textView, appCompatImageViewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, appCompatImageViewFindChildViewById2, viewFindChildViewById4, viewFindChildViewById5, teXView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemAskServerBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemAskServerBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_ask_server, viewGroup, false);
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
