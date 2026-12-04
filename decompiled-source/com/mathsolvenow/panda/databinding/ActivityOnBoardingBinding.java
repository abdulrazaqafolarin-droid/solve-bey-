package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityOnBoardingBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final ShapeTextView btnStart;

    @NonNull
    public final Group groupRoleViews;

    @NonNull
    public final Group groupViewPager;

    @NonNull
    public final ShapeLinearLayout linearProgressIndicator;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final ViewPager2 pager;

    @NonNull
    public final RecyclerView rvRoles;

    @NonNull
    public final TabLayout tabIndicator;

    @NonNull
    public final TextView tvRoleSubtitle;

    @NonNull
    public final TextView tvRoleTitle;

    @NonNull
    public final TextView tvSkip;

    public ActivityOnBoardingBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ShapeTextView shapeTextView, @NonNull Group group, @NonNull Group group2, @NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull ViewPager2 viewPager2, @NonNull RecyclerView recyclerView, @NonNull TabLayout tabLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = constraintLayout;
        this.btnStart = shapeTextView;
        this.groupRoleViews = group;
        this.groupViewPager = group2;
        this.linearProgressIndicator = shapeLinearLayout;
        this.main = constraintLayout2;
        this.pager = viewPager2;
        this.rvRoles = recyclerView;
        this.tabIndicator = tabLayout;
        this.tvRoleSubtitle = textView;
        this.tvRoleTitle = textView2;
        this.tvSkip = textView3;
    }

    @NonNull
    public static ActivityOnBoardingBinding bind(@NonNull View view) {
        int i = R.id.btnStart;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.btnStart);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.groupRoleViews;
            Group groupFindChildViewById = ViewBindings.findChildViewById(view, R.id.groupRoleViews);
            if (groupFindChildViewById != null) {
                i = R.id.groupViewPager;
                Group groupFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.groupViewPager);
                if (groupFindChildViewById2 != null) {
                    i = R.id.linearProgressIndicator;
                    ShapeLinearLayout shapeLinearLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.linearProgressIndicator);
                    if (shapeLinearLayoutFindChildViewById != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i = R.id.pager;
                        ViewPager2 viewPager2FindChildViewById = ViewBindings.findChildViewById(view, R.id.pager);
                        if (viewPager2FindChildViewById != null) {
                            i = R.id.rvRoles;
                            RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.rvRoles);
                            if (recyclerViewFindChildViewById != null) {
                                i = R.id.tabIndicator;
                                TabLayout tabLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.tabIndicator);
                                if (tabLayoutFindChildViewById != null) {
                                    i = R.id.tvRoleSubtitle;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.tvRoleSubtitle);
                                    if (textView != null) {
                                        i = R.id.tvRoleTitle;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.tvRoleTitle);
                                        if (textView2 != null) {
                                            i = R.id.tvSkip;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.tvSkip);
                                            if (textView3 != null) {
                                                return new ActivityOnBoardingBinding(constraintLayout, shapeTextViewFindChildViewById, groupFindChildViewById, groupFindChildViewById2, shapeLinearLayoutFindChildViewById, constraintLayout, viewPager2FindChildViewById, recyclerViewFindChildViewById, tabLayoutFindChildViewById, textView, textView2, textView3);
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
    public static ActivityOnBoardingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityOnBoardingBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_on_boarding, viewGroup, false);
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
