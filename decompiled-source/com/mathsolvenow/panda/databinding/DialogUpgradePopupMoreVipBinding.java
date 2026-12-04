package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogUpgradePopupMoreVipBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final View btnClose;

    @NonNull
    public final AutofitTextView btnUnlock;

    @NonNull
    public final TextView btnWatchAd;

    @NonNull
    public final ShapeFrameLayout layoutUnlock;

    @NonNull
    public final AppCompatTextView tvTitle;

    public DialogUpgradePopupMoreVipBinding(@NonNull FrameLayout frameLayout, @NonNull View view, @NonNull AutofitTextView autofitTextView, @NonNull TextView textView, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull AppCompatTextView appCompatTextView) {
        this.a = frameLayout;
        this.btnClose = view;
        this.btnUnlock = autofitTextView;
        this.btnWatchAd = textView;
        this.layoutUnlock = shapeFrameLayout;
        this.tvTitle = appCompatTextView;
    }

    @NonNull
    public static DialogUpgradePopupMoreVipBinding bind(@NonNull View view) {
        int i = R.id.btnClose;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnClose);
        if (viewFindChildViewById != null) {
            i = R.id.btnUnlock;
            AutofitTextView autofitTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnUnlock);
            if (autofitTextViewFindChildViewById != null) {
                i = R.id.btnWatchAd;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.btnWatchAd);
                if (textView != null) {
                    i = R.id.layoutUnlock;
                    ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutUnlock);
                    if (shapeFrameLayoutFindChildViewById != null) {
                        i = 2131363600;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, 2131363600);
                        if (appCompatTextViewFindChildViewById != null) {
                            return new DialogUpgradePopupMoreVipBinding((FrameLayout) view, viewFindChildViewById, autofitTextViewFindChildViewById, textView, shapeFrameLayoutFindChildViewById, appCompatTextViewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogUpgradePopupMoreVipBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogUpgradePopupMoreVipBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_upgrade_popup_more_vip, viewGroup, false);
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
