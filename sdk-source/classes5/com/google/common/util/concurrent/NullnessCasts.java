package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
final class NullnessCasts {
    @ParametricNullness
    public static <T> T b() {
        return null;
    }

    @ParametricNullness
    public static <T> T a(@CheckForNull T t) {
        return t;
    }
}
