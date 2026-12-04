package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemExamPrepGroupBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final RecyclerView courses;

    @NonNull
    public final TextView empty;

    @NonNull
    public final HorizontalScrollView filterScroll;

    @NonNull
    public final LinearLayout filters;

    @NonNull
    public final TextView title;

    public ItemExamPrepGroupBinding(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull HorizontalScrollView horizontalScrollView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2) {
        this.a = linearLayout;
        this.courses = recyclerView;
        this.empty = textView;
        this.filterScroll = horizontalScrollView;
        this.filters = linearLayout2;
        this.title = textView2;
    }

    @NonNull
    public static ItemExamPrepGroupBinding bind(@NonNull View view) {
        int i = R.id.courses;
        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.courses);
        if (recyclerViewFindChildViewById != null) {
            i = R.id.empty;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.empty);
            if (textView != null) {
                i = R.id.filterScroll;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) ViewBindings.findChildViewById(view, R.id.filterScroll);
                if (horizontalScrollView != null) {
                    i = R.id.filters;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.filters);
                    if (linearLayout != null) {
                        i = 2131363429;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131363429);
                        if (textView2 != null) {
                            return new ItemExamPrepGroupBinding((LinearLayout) view, recyclerViewFindChildViewById, textView, horizontalScrollView, linearLayout, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemExamPrepGroupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemExamPrepGroupBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_exam_prep_group, viewGroup, false);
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
