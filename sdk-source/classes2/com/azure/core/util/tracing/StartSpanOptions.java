package com.azure.core.util.tracing;

import com.azure.core.util.Context;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class StartSpanOptions {
    public final SpanKind a;
    public Map<String, Object> b;
    public List<TracingLink> c;
    public Instant d;
    public Context e;

    public StartSpanOptions(SpanKind spanKind) {
        Objects.requireNonNull(spanKind, "'kind' cannot be null.");
        this.a = spanKind;
        this.b = null;
        this.d = null;
        this.e = null;
    }

    public StartSpanOptions addLink(TracingLink tracingLink) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(tracingLink);
        return this;
    }

    public Map<String, Object> getAttributes() {
        return this.b;
    }

    public List<TracingLink> getLinks() {
        return this.c;
    }

    public Context getRemoteParent() {
        return this.e;
    }

    public SpanKind getSpanKind() {
        return this.a;
    }

    public Instant getStartTimestamp() {
        return this.d;
    }

    public StartSpanOptions setAttribute(String str, Object obj) {
        if (this.b == null) {
            this.b = new HashMap();
        }
        this.b.put(str, obj);
        return this;
    }

    public StartSpanOptions setRemoteParent(Context context) {
        this.e = context;
        return this;
    }

    public StartSpanOptions setStartTimestamp(Instant instant) {
        this.d = instant;
        return this;
    }
}
