package com.hjq.shape.span;

import android.text.Layout;
import android.text.style.AlignmentSpan;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import com.hjq.shape.config.ITextViewAttribute;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public abstract class AlignmentReplacementSpan extends ReplacementSpan implements AlignmentSpan {

    @NonNull
    public final ITextViewAttribute a;

    public AlignmentReplacementSpan(@NonNull ITextViewAttribute iTextViewAttribute) {
        this.a = iTextViewAttribute;
    }

    @Override // android.text.style.AlignmentSpan
    public Layout.Alignment getAlignment() {
        int textGravity = this.a.getTextGravity();
        boolean z = this.a.getLayoutDirection() == 1;
        if (hasFlag(textGravity, 3)) {
            return z ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        if (hasFlag(textGravity, 5)) {
            return z ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (hasFlag(textGravity, 8388611)) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (hasFlag(textGravity, 8388613)) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return (hasFlag(textGravity, 17) || hasFlag(textGravity, 1)) ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL;
    }

    @NonNull
    public ITextViewAttribute getTextAttribute() {
        return this.a;
    }

    public boolean hasFlag(int i, int i2) {
        return (i & i2) == i2;
    }
}
