package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemExamPrepFilterBinding implements ViewBinding {

    @NonNull
    public final ShapeTextView a;

    public ItemExamPrepFilterBinding(@NonNull ShapeTextView shapeTextView) {
        this.a = shapeTextView;
    }

    @NonNull
    public static ItemExamPrepFilterBinding bind(@NonNull View view) {
        if (view != null) {
            return new ItemExamPrepFilterBinding((ShapeTextView) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static ItemExamPrepFilterBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemExamPrepFilterBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_exam_prep_filter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ShapeTextView getRoot() {
        return this.a;
    }
}
