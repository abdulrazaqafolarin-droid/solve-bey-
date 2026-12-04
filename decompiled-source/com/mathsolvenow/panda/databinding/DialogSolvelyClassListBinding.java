package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class DialogSolvelyClassListBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final TextView btnClose;

    @NonNull
    public final TextView btnMore;

    @NonNull
    public final RecyclerView recyclerview;

    public DialogSolvelyClassListBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView) {
        this.a = linearLayout;
        this.btnClose = textView;
        this.btnMore = textView2;
        this.recyclerview = recyclerView;
    }

    @NonNull
    public static DialogSolvelyClassListBinding bind(@NonNull View view) {
        int i = R.id.btn_close;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.btn_close);
        if (textView != null) {
            i = R.id.btn_more;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.btn_more);
            if (textView2 != null) {
                i = R.id.recyclerview;
                RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.recyclerview);
                if (recyclerViewFindChildViewById != null) {
                    return new DialogSolvelyClassListBinding((LinearLayout) view, textView, textView2, recyclerViewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static DialogSolvelyClassListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static DialogSolvelyClassListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_solvely_class_list, viewGroup, false);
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
