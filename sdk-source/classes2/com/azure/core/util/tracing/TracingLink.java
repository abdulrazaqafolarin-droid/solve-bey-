package com.azure.core.util.tracing;

import com.azure.core.util.Context;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class TracingLink {
    public final Context a;
    public final Map<String, Object> b;

    public TracingLink(Context context) {
        this.a = context;
        this.b = null;
    }

    public Map<String, Object> getAttributes() {
        return this.b;
    }

    public Context getContext() {
        return this.a;
    }

    public TracingLink(Context context, Map<String, Object> map) {
        this.a = context;
        this.b = map;
    }
}
