package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewUpgradeVipBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final AppCompatTextView btnUpgrade;

    @NonNull
    public final ShapeConstraintLayout layoutUpgrade;

    @NonNull
    public final TextView tvUpgradeText;

    public ViewUpgradeVipBinding(@NonNull ConstraintLayout constraintLayout, @NonNull AppCompatTextView appCompatTextView, @NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull TextView textView) {
        this.a = constraintLayout;
        this.btnUpgrade = appCompatTextView;
        this.layoutUpgrade = shapeConstraintLayout;
        this.tvUpgradeText = textView;
    }

    @NonNull
    public static ViewUpgradeVipBinding bind(@NonNull View view) {
        int i = R.id.btnUpgrade;
        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnUpgrade);
        if (appCompatTextViewFindChildViewById != null) {
            i = R.id.layoutUpgrade;
            ShapeConstraintLayout shapeConstraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.layoutUpgrade);
            if (shapeConstraintLayoutFindChildViewById != null) {
                i = R.id.tvUpgradeText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvUpgradeText);
                if (textView != null) {
                    return new ViewUpgradeVipBinding((ConstraintLayout) view, appCompatTextViewFindChildViewById, shapeConstraintLayoutFindChildViewById, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewUpgradeVipBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ViewUpgradeVipBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_upgrade_vip, viewGroup, false);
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
