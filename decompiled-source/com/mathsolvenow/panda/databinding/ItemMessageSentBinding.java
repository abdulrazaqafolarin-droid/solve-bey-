package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ItemMessageSentBinding implements ViewBinding {

    @NonNull
    public final RelativeLayout a;

    @NonNull
    public final ShapeTextView textSend;

    public ItemMessageSentBinding(@NonNull RelativeLayout relativeLayout, @NonNull ShapeTextView shapeTextView) {
        this.a = relativeLayout;
        this.textSend = shapeTextView;
    }

    @NonNull
    public static ItemMessageSentBinding bind(@NonNull View view) {
        ShapeTextView shapeTextViewFindChildViewById = ViewBindings.findChildViewById(view, R.id.text_send);
        if (shapeTextViewFindChildViewById != null) {
            return new ItemMessageSentBinding((RelativeLayout) view, shapeTextViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.text_send)));
    }

    @NonNull
    public static ItemMessageSentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItemMessageSentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_message_sent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public RelativeLayout getRoot() {
        return this.a;
    }
}
