package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class FragmentNewHomeBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final ShapeFrameLayout calculator;

    @NonNull
    public final RecyclerView learningList;

    public FragmentNewHomeBinding(@NonNull LinearLayout linearLayout, @NonNull ShapeFrameLayout shapeFrameLayout, @NonNull RecyclerView recyclerView) {
        this.a = linearLayout;
        this.calculator = shapeFrameLayout;
        this.learningList = recyclerView;
    }

    @NonNull
    public static FragmentNewHomeBinding bind(@NonNull View view) {
        int i = R.id.calculator;
        ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.calculator);
        if (shapeFrameLayoutFindChildViewById != null) {
            i = R.id.learningList;
            RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.learningList);
            if (recyclerViewFindChildViewById != null) {
                return new FragmentNewHomeBinding((LinearLayout) view, shapeFrameLayoutFindChildViewById, recyclerViewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentNewHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentNewHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_new_home, viewGroup, false);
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
