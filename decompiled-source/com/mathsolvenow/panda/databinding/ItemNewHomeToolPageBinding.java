package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemNewHomeToolPageBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final ItemNewHomeToolBinding tool0;

    @NonNull
    public final ItemNewHomeToolBinding tool1;

    @NonNull
    public final ItemNewHomeToolBinding tool2;

    @NonNull
    public final ItemNewHomeToolBinding tool3;

    @NonNull
    public final ItemNewHomeToolBinding tool4;

    @NonNull
    public final ItemNewHomeToolBinding tool5;

    public ItemNewHomeToolPageBinding(@NonNull LinearLayout linearLayout, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding2, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding3, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding4, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding5, @NonNull ItemNewHomeToolBinding itemNewHomeToolBinding6) {
        this.a = linearLayout;
        this.tool0 = itemNewHomeToolBinding;
        this.tool1 = itemNewHomeToolBinding2;
        this.tool2 = itemNewHomeToolBinding3;
        this.tool3 = itemNewHomeToolBinding4;
        this.tool4 = itemNewHomeToolBinding5;
        this.tool5 = itemNewHomeToolBinding6;
    }

    @NonNull
    public static ItemNewHomeToolPageBinding bind(@NonNull View view) {
        int i = R.id.tool0;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, R.id.tool0);
        if (viewFindChildViewById != null) {
            ItemNewHomeToolBinding itemNewHomeToolBindingBind = ItemNewHomeToolBinding.bind(viewFindChildViewById);
            i = R.id.tool1;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.tool1);
            if (viewFindChildViewById2 != null) {
                ItemNewHomeToolBinding itemNewHomeToolBindingBind2 = ItemNewHomeToolBinding.bind(viewFindChildViewById2);
                i = R.id.tool2;
                View viewFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.tool2);
                if (viewFindChildViewById3 != null) {
                    ItemNewHomeToolBinding itemNewHomeToolBindingBind3 = ItemNewHomeToolBinding.bind(viewFindChildViewById3);
                    i = R.id.tool3;
                    View viewFindChildViewById4 = ViewBindings.findChildViewById(view, R.id.tool3);
                    if (viewFindChildViewById4 != null) {
                        ItemNewHomeToolBinding itemNewHomeToolBindingBind4 = ItemNewHomeToolBinding.bind(viewFindChildViewById4);
                        i = R.id.tool4;
                        View viewFindChildViewById5 = ViewBindings.findChildViewById(view, R.id.tool4);
                        if (viewFindChildViewById5 != null) {
                            ItemNewHomeToolBinding itemNewHomeToolBindingBind5 = ItemNewHomeToolBinding.bind(viewFindChildViewById5);
                            i = R.id.tool5;
                            View viewFindChildViewById6 = ViewBindings.findChildViewById(view, R.id.tool5);
                            if (viewFindChildViewById6 != null) {
                                return new ItemNewHomeToolPageBinding((LinearLayout) view, itemNewHomeToolBindingBind, itemNewHomeToolBindingBind2, itemNewHomeToolBindingBind3, itemNewHomeToolBindingBind4, itemNewHomeToolBindingBind5, ItemNewHomeToolBinding.bind(viewFindChildViewById6));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemNewHomeToolPageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNewHomeToolPageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_new_home_tool_page, viewGroup, false);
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
