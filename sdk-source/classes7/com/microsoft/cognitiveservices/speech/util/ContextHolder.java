package com.microsoft.cognitiveservices.speech.util;

import android.content.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ContextHolder {
    public static volatile ContextHolder b;
    public Context a;

    public static synchronized ContextHolder getInstance() {
        try {
            if (b == null) {
                b = new ContextHolder();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public Context getContext() {
        return this.a;
    }

    public void setContext(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
    }
}
