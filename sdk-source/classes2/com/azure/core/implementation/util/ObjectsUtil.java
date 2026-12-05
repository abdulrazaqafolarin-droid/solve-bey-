package com.azure.core.implementation.util;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ObjectsUtil {
    public static <T> T requireNonNullElse(T t, T t2) {
        if (t != null) {
            return t;
        }
        Objects.requireNonNull(t2, "defaultObj");
        return t2;
    }
}
