package com.mathsolvenow.libbaseimpl.ext;

import android.content.res.Resources;
import kotlin.Metadata;

/* JADX INFO: compiled from: NumberExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"dp", "", "getDp", "(I)I", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NumberExtKt {
    public static final int getDp(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }
}
