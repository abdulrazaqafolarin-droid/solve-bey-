package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ViewRecentSwipeBinding implements ViewBinding {

    @NonNull
    public final View a;

    @NonNull
    public final ItemNewHomeRecentBinding card;

    @NonNull
    public final ShapeFrameLayout deleteAction;

    public ViewRecentSwipeBinding(@NonNull View view, @NonNull ItemNewHomeRecentBinding itemNewHomeRecentBinding, @NonNull ShapeFrameLayout shapeFrameLayout) {
        this.a = view;
        this.card = itemNewHomeRecentBinding;
        this.deleteAction = shapeFrameLayout;
    }

    @NonNull
    public static ViewRecentSwipeBinding bind(@NonNull View view) {
        int i = R.id.card;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.card);
        if (viewFindChildViewById != null) {
            ItemNewHomeRecentBinding itemNewHomeRecentBindingBind = ItemNewHomeRecentBinding.bind(viewFindChildViewById);
            ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.deleteAction);
            if (shapeFrameLayoutFindChildViewById != null) {
                return new ViewRecentSwipeBinding(view, itemNewHomeRecentBindingBind, shapeFrameLayoutFindChildViewById);
            }
            i = 2131362215;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ViewRecentSwipeBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.view_recent_swipe, viewGroup);
        return bind(viewGroup);
    }

    @NonNull
    public View getRoot() {
        return this.a;
    }
}
