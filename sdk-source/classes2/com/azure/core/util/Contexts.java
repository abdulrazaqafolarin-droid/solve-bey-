package com.azure.core.util;

import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class Contexts {
    public Context a;

    public static final class Keys {
    }

    public Contexts(Context context) {
        Objects.requireNonNull(context, "'context' must not be null");
        this.a = context;
    }

    public static Contexts empty() {
        return with(Context.NONE);
    }

    public static Contexts with(Context context) {
        return new Contexts(context);
    }

    public Context getContext() {
        return this.a;
    }

    public ProgressReporter getHttpRequestProgressReporter() {
        return (ProgressReporter) this.a.getData("com.azure.core.http.request.progress.reporter").orElse(null);
    }

    public Contexts setHttpRequestProgressReporter(ProgressReporter progressReporter) {
        this.a = this.a.addData("com.azure.core.http.request.progress.reporter", progressReporter);
        return this;
    }
}
