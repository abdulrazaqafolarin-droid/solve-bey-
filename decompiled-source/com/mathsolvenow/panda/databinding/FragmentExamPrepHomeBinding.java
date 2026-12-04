package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class FragmentExamPrepHomeBinding implements ViewBinding {

    @NonNull
    public final LinearLayout a;

    @NonNull
    public final LinearLayout catalog;

    @NonNull
    public final LinearLayout catalogSkeleton;

    @NonNull
    public final TextView catalogStatus;

    @NonNull
    public final TextView catalogSubtitle;

    @NonNull
    public final TextView catalogTitle;

    @NonNull
    public final ShapeTextView create;

    @NonNull
    public final ShapeLinearLayout createFirst;

    @NonNull
    public final LinearLayout listSkeleton;

    @NonNull
    public final TextView listStatus;

    @NonNull
    public final LinearLayout myPrepHeader;

    @NonNull
    public final LinearLayout myPrepRows;

    @NonNull
    public final SwipeRefreshLayout refreshLayout;

    @NonNull
    public final NestedScrollView scroll;

    @NonNull
    public final TextView seeAll;

    public FragmentExamPrepHomeBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ShapeTextView shapeTextView, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull LinearLayout linearLayout4, @NonNull TextView textView4, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull SwipeRefreshLayout swipeRefreshLayout, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView5) {
        this.a = linearLayout;
        this.catalog = linearLayout2;
        this.catalogSkeleton = linearLayout3;
        this.catalogStatus = textView;
        this.catalogSubtitle = textView2;
        this.catalogTitle = textView3;
        this.create = shapeTextView;
        this.createFirst = shapeLinearLayout;
        this.listSkeleton = linearLayout4;
        this.listStatus = textView4;
        this.myPrepHeader = linearLayout5;
        this.myPrepRows = linearLayout6;
        this.refreshLayout = swipeRefreshLayout;
        this.scroll = nestedScrollView;
        this.seeAll = textView5;
    }

    @NonNull
    public static FragmentExamPrepHomeBinding bind(@NonNull View view) {
        int i = R.id.catalog;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.catalog);
        if (linearLayout != null) {
            i = R.id.catalogSkeleton;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.catalogSkeleton);
            if (linearLayout2 != null) {
                i = R.id.catalogStatus;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.catalogStatus);
                if (textView != null) {
                    i = R.id.catalogSubtitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.catalogSubtitle);
                    if (textView2 != null) {
                        i = R.id.catalogTitle;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.catalogTitle);
                        if (textView3 != null) {
                            i = R.id.create;
                            ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.create);
                            if (shapeTextViewFindChildViewById != null) {
                                i = R.id.createFirst;
                                ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.createFirst);
                                if (shapeLinearLayoutFindChildViewById != null) {
                                    i = R.id.listSkeleton;
                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.listSkeleton);
                                    if (linearLayout3 != null) {
                                        i = R.id.listStatus;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.listStatus);
                                        if (textView4 != null) {
                                            i = R.id.myPrepHeader;
                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.myPrepHeader);
                                            if (linearLayout4 != null) {
                                                i = R.id.myPrepRows;
                                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.myPrepRows);
                                                if (linearLayout5 != null) {
                                                    i = R.id.refreshLayout;
                                                    SwipeRefreshLayout swipeRefreshLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.refreshLayout);
                                                    if (swipeRefreshLayoutFindChildViewById != null) {
                                                        i = R.id.scroll;
                                                        NestedScrollView nestedScrollViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.scroll);
                                                        if (nestedScrollViewFindChildViewById != null) {
                                                            i = R.id.seeAll;
                                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, R.id.seeAll);
                                                            if (textView5 != null) {
                                                                return new FragmentExamPrepHomeBinding((LinearLayout) view, linearLayout, linearLayout2, textView, textView2, textView3, shapeTextViewFindChildViewById, shapeLinearLayoutFindChildViewById, linearLayout3, textView4, linearLayout4, linearLayout5, swipeRefreshLayoutFindChildViewById, nestedScrollViewFindChildViewById, textView5);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static FragmentExamPrepHomeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FragmentExamPrepHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_exam_prep_home, viewGroup, false);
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
