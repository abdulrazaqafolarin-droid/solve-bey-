package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemExamPrepCourseBinding implements ViewBinding {

    @NonNull
    public final ShapeLinearLayout a;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final TextView summary;

    @NonNull
    public final TextView title;

    @NonNull
    public final TextView year;

    public ItemExamPrepCourseBinding(@NonNull ShapeLinearLayout shapeLinearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.a = shapeLinearLayout;
        this.icon = imageView;
        this.summary = textView;
        this.title = textView2;
        this.year = textView3;
    }

    @NonNull
    public static ItemExamPrepCourseBinding bind(@NonNull View view) {
        int i = 2131362427;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, 2131362427);
        if (imageView != null) {
            i = R.id.summary;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.summary);
            if (textView != null) {
                i = 2131363429;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, 2131363429);
                if (textView2 != null) {
                    i = R.id.year;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.year);
                    if (textView3 != null) {
                        return new ItemExamPrepCourseBinding((ShapeLinearLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ItemExamPrepCourseBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemExamPrepCourseBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_exam_prep_course, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeLinearLayout getRoot() {
        return this.a;
    }
}
