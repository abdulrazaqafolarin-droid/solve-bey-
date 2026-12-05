package com.azure.core.util.polling;

import com.azure.core.util.logging.ClientLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PollingContext<T> {
    public static final ClientLogger d = new ClientLogger((Class<?>) PollingContext.class);
    public final Map<String, String> a;
    public volatile PollResponse<T> b;
    public volatile PollResponse<T> c;

    public PollingContext() {
        this.a = new HashMap();
    }

    public PollingContext<T> a() {
        return new PollingContext<>(this.b, this.c, new HashMap(this.a));
    }

    public void b(PollResponse<T> pollResponse) {
        Objects.requireNonNull(pollResponse, "'latestResponse' is required.");
        this.c = pollResponse;
    }

    public void c(PollResponse<T> pollResponse) {
        if (this.b != null) {
            throw d.logExceptionAsError(new IllegalStateException("setOnetimeActivationResponse can be called only once."));
        }
        this.b = pollResponse;
        this.c = this.b;
    }

    public PollResponse<T> getActivationResponse() {
        return this.b;
    }

    public String getData(String str) {
        return this.a.get(str);
    }

    public PollResponse<T> getLatestResponse() {
        return this.c;
    }

    public PollingContext<T> setData(String str, String str2) {
        this.a.put(str, str2);
        return this;
    }

    public PollingContext(PollResponse<T> pollResponse, PollResponse<T> pollResponse2, Map<String, String> map) {
        Objects.requireNonNull(pollResponse, "'activationResponse' cannot be null.");
        this.b = pollResponse;
        Objects.requireNonNull(pollResponse2, "'latestResponse' cannot be null.");
        this.c = pollResponse2;
        this.a = map;
    }
}
