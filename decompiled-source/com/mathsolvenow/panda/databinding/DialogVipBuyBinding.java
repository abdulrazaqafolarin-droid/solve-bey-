package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TopRoundedClipLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogVipBuyBinding implements ViewBinding {

    @NonNull
    public final TopRoundedClipLayout a;

    @NonNull
    public final FragmentContainerView paywallContainer;

    public DialogVipBuyBinding(@NonNull TopRoundedClipLayout topRoundedClipLayout, @NonNull FragmentContainerView fragmentContainerView) {
        this.a = topRoundedClipLayout;
        this.paywallContainer = fragmentContainerView;
    }

    @NonNull
    public static DialogVipBuyBinding bind(@NonNull View view) {
        FragmentContainerView fragmentContainerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.paywallContainer);
        if (fragmentContainerViewFindChildViewById != null) {
            return new DialogVipBuyBinding((TopRoundedClipLayout) view, fragmentContainerViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.paywallContainer)));
    }

    @NonNull
    public static DialogVipBuyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogVipBuyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_vip_buy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public TopRoundedClipLayout getRoot() {
        return this.a;
    }
}
