package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeConstraintLayout;
import com.makeramen.roundedimageview.RoundedImageView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemRoleBinding implements ViewBinding {

    @NonNull
    public final ShapeConstraintLayout a;

    @NonNull
    public final RoundedImageView ivRoleIcon;

    @NonNull
    public final ShapeConstraintLayout layoutItemRole;

    @NonNull
    public final TextView tvRoleName;

    public ItemRoleBinding(@NonNull ShapeConstraintLayout shapeConstraintLayout, @NonNull RoundedImageView roundedImageView, @NonNull ShapeConstraintLayout shapeConstraintLayout2, @NonNull TextView textView) {
        this.a = shapeConstraintLayout;
        this.ivRoleIcon = roundedImageView;
        this.layoutItemRole = shapeConstraintLayout2;
        this.tvRoleName = textView;
    }

    @NonNull
    public static ItemRoleBinding bind(@NonNull View view) {
        int i = R.id.ivRoleIcon;
        RoundedImageView roundedImageView = (RoundedImageView) ViewBindings.findChildViewById(view, R.id.ivRoleIcon);
        if (roundedImageView != null) {
            ShapeConstraintLayout shapeConstraintLayout = (ShapeConstraintLayout) view;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvRoleName);
            if (textView != null) {
                return new ItemRoleBinding(shapeConstraintLayout, roundedImageView, shapeConstraintLayout, textView);
            }
            i = 2131363571;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemRoleBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemRoleBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_role, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeConstraintLayout getRoot() {
        return this.a;
    }
}
