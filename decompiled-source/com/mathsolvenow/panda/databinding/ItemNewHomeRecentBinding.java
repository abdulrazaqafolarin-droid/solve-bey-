package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemNewHomeRecentBinding implements ViewBinding {

    @NonNull
    public final ShapeFrameLayout a;

    @NonNull
    public final ShapeTextView failedTag;

    @NonNull
    public final ShapeFrameLayout iconBackground;

    @NonNull
    public final ShapeFrameLayout progress;

    @NonNull
    public final ShapeView progressFill;

    @NonNull
    public final AppCompatTextView subtitle;

    @NonNull
    public final AppCompatImageView thumbnail;

    @NonNull
    public final AppCompatTextView title;

    public ItemNewHomeRecentBinding(@NonNull ShapeFrameLayout shapeFrameLayout, @NonNull ShapeTextView shapeTextView, @NonNull ShapeFrameLayout shapeFrameLayout2, @NonNull ShapeFrameLayout shapeFrameLayout3, @NonNull ShapeView shapeView, @NonNull AppCompatTextView appCompatTextView, @NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatTextView appCompatTextView2) {
        this.a = shapeFrameLayout;
        this.failedTag = shapeTextView;
        this.iconBackground = shapeFrameLayout2;
        this.progress = shapeFrameLayout3;
        this.progressFill = shapeView;
        this.subtitle = appCompatTextView;
        this.thumbnail = appCompatImageView;
        this.title = appCompatTextView2;
    }

    @NonNull
    public static ItemNewHomeRecentBinding bind(@NonNull View view) {
        int i = R.id.failedTag;
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.failedTag);
        if (shapeTextViewFindChildViewById != null) {
            i = R.id.iconBackground;
            ShapeFrameLayout shapeFrameLayoutFindChildViewById = ViewBindings.findChildViewById(view, R.id.iconBackground);
            if (shapeFrameLayoutFindChildViewById != null) {
                i = R.id.progress;
                ShapeFrameLayout shapeFrameLayoutFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.progress);
                if (shapeFrameLayoutFindChildViewById2 != null) {
                    i = R.id.progressFill;
                    ShapeView shapeViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.progressFill);
                    if (shapeViewFindChildViewById != null) {
                        i = R.id.subtitle;
                        AppCompatTextView appCompatTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.subtitle);
                        if (appCompatTextViewFindChildViewById != null) {
                            i = R.id.thumbnail;
                            AppCompatImageView appCompatImageViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.thumbnail);
                            if (appCompatImageViewFindChildViewById != null) {
                                i = 2131363429;
                                AppCompatTextView appCompatTextViewFindChildViewById2 = ViewBindings.findChildViewById(view, 2131363429);
                                if (appCompatTextViewFindChildViewById2 != null) {
                                    return new ItemNewHomeRecentBinding((ShapeFrameLayout) view, shapeTextViewFindChildViewById, shapeFrameLayoutFindChildViewById, shapeFrameLayoutFindChildViewById2, shapeViewFindChildViewById, appCompatTextViewFindChildViewById, appCompatImageViewFindChildViewById, appCompatTextViewFindChildViewById2);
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
    public static ItemNewHomeRecentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemNewHomeRecentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_new_home_recent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeFrameLayout getRoot() {
        return this.a;
    }
}
