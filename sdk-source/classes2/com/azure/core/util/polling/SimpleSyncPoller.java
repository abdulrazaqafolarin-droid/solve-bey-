package com.azure.core.util.polling;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.polling.implementation.PollContextRequiredException;
import java.time.Duration;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class SimpleSyncPoller<T, U> implements SyncPoller<T, U> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ClientLogger f1302i = new ClientLogger((Class<?>) SimpleSyncPoller.class);
    public final Function<PollingContext<T>, PollResponse<T>> a;
    public final BiFunction<PollingContext<T>, PollResponse<T>, T> b;
    public final Function<PollingContext<T>, U> c;
    public final PollResponse<T> d;
    public final PollingContext<T> e;
    public final Semaphore f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile PollingContext<T> f1303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Duration f1304h;

    public SimpleSyncPoller(Duration duration, Function<PollingContext<T>, PollResponse<T>> function, Function<PollingContext<T>, PollResponse<T>> function2, BiFunction<PollingContext<T>, PollResponse<T>, T> biFunction, Function<PollingContext<T>, U> function3) {
        PollingContext<T> pollingContext = new PollingContext<>();
        this.e = pollingContext;
        this.f = new Semaphore(1);
        Objects.requireNonNull(duration, "'pollInterval' cannot be null.");
        if (duration.isNegative() || duration.isZero()) {
            throw f1302i.logExceptionAsWarning(new IllegalArgumentException("Negative or zero value for 'defaultPollInterval' is not allowed."));
        }
        this.f1304h = duration;
        Objects.requireNonNull(function, "'syncActivationOperation' cannot be null.");
        Objects.requireNonNull(function2, "'pollOperation' cannot be null.");
        this.a = function2;
        Objects.requireNonNull(biFunction, "'cancelOperation' cannot be null.");
        this.b = biFunction;
        Objects.requireNonNull(function3, "'fetchResultOperation' cannot be null.");
        this.c = function3;
        PollResponse<T> pollResponseApply = function.apply(pollingContext);
        this.d = pollResponseApply;
        pollingContext.c(pollResponseApply);
        pollingContext.b(pollResponseApply);
        if (pollResponseApply.getStatus().isComplete()) {
            this.f1303g = pollingContext;
        }
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public void cancelOperation() {
        PollingContext<T> pollingContextA = this.e.a();
        if (pollingContextA.getActivationResponse() == pollingContextA.getLatestResponse()) {
            this.b.apply(pollingContextA, pollingContextA.getActivationResponse());
            return;
        }
        try {
            this.b.apply(null, this.d);
        } catch (PollContextRequiredException unused) {
            PollingContext<T> pollingContextA2 = this.e.a();
            PollingUtil.w(this.e, null, null, this.a, this.f1304h, false);
            this.b.apply(pollingContextA2, this.d);
        }
    }

    public final U g(Duration duration) {
        PollingContext<T> pollingContext = this.f1303g;
        if (pollingContext != null) {
            return this.c.apply(pollingContext);
        }
        PollingContext<T> pollingContextA = this.e.a();
        PollingUtil.w(pollingContextA, duration, null, this.a, this.f1304h, false);
        this.f1303g = pollingContextA;
        return getFinalResult();
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public U getFinalResult() {
        return g(null);
    }

    public final PollResponse<T> h(Duration duration) {
        PollingContext<T> pollingContext = this.f1303g;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        PollingContext<T> pollingContextA = this.e.a();
        PollResponse<T> pollResponseW = PollingUtil.w(pollingContextA, duration, null, this.a, this.f1304h, false);
        this.f1303g = pollingContextA;
        return pollResponseW;
    }

    public final PollResponse<T> i(Duration duration, LongRunningOperationStatus longRunningOperationStatus) {
        PollingContext<T> pollingContext = this.f1303g;
        if (pollingContext != null) {
            return pollingContext.getLatestResponse();
        }
        PollingContext<T> pollingContextA = this.e.a();
        PollResponse<T> pollResponseW = PollingUtil.w(pollingContextA, duration, longRunningOperationStatus, this.a, this.f1304h, true);
        if (pollResponseW.getStatus().isComplete()) {
            this.f1303g = pollingContextA;
        }
        return pollResponseW;
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> poll() {
        try {
            this.f.acquire();
            try {
                PollResponse<T> pollResponseApply = this.a.apply(this.e);
                this.e.b(pollResponseApply);
                if (pollResponseApply.getStatus().isComplete()) {
                    this.f1303g = this.e.a();
                }
                return pollResponseApply;
            } finally {
                this.f.release();
            }
        } catch (InterruptedException e) {
            throw f1302i.logExceptionAsError(new RuntimeException(e));
        }
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public SyncPoller<T, U> setPollInterval(Duration duration) {
        this.f1304h = PollingUtil.z(duration, f1302i);
        return this;
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitForCompletion() {
        return h(null);
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitUntil(LongRunningOperationStatus longRunningOperationStatus) {
        Objects.requireNonNull(longRunningOperationStatus, "'statusToWaitFor' cannot be null.");
        return i(null, longRunningOperationStatus);
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public U getFinalResult(Duration duration) {
        PollingUtil.A(duration, f1302i);
        return g(duration);
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitForCompletion(Duration duration) {
        PollingUtil.A(duration, f1302i);
        return h(duration);
    }

    @Override // com.azure.core.util.polling.SyncPoller
    public PollResponse<T> waitUntil(Duration duration, LongRunningOperationStatus longRunningOperationStatus) {
        PollingUtil.A(duration, f1302i);
        Objects.requireNonNull(longRunningOperationStatus, "'statusToWaitFor' cannot be null.");
        return i(duration, longRunningOperationStatus);
    }
}
