package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemTabBinding implements ViewBinding {

    @NonNull
    public final FrameLayout a;

    @NonNull
    public final View viewSelected;

    @NonNull
    public final View viewUnselected;

    public ItemTabBinding(@NonNull FrameLayout frameLayout, @NonNull View view, @NonNull View view2) {
        this.a = frameLayout;
        this.viewSelected = view;
        this.viewUnselected = view2;
    }

    @NonNull
    public static ItemTabBinding bind(@NonNull View view) {
        int i = R.id.viewSelected;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.viewSelected);
        if (viewFindChildViewById != null) {
            i = R.id.viewUnselected;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewUnselected);
            if (viewFindChildViewById2 != null) {
                return new ItemTabBinding((FrameLayout) view, viewFindChildViewById, viewFindChildViewById2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemTabBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemTabBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_tab, viewGroup, false);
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
