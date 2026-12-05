package com.blankj.utilcode.util;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class CloneUtils {
    public CloneUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static <T> T deepClone(T t2, Type type) {
        try {
            return (T) UtilsBridge.H(UtilsBridge.a1(t2), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
