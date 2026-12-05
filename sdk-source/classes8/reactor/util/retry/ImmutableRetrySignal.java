package reactor.util.retry;

import kotlin.reflect.json.internal.AbstractJsonLexerKt;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ImmutableRetrySignal implements Retry.RetrySignal {
    public final long a;
    public final long b;
    public final Throwable c;
    public final ContextView d;

    public ImmutableRetrySignal(long j, long j2, Throwable th, ContextView contextView) {
        this.a = j;
        this.b = j2;
        this.c = th;
        this.d = contextView;
    }

    @Override // reactor.util.retry.Retry.RetrySignal
    public Throwable failure() {
        return this.c;
    }

    @Override // reactor.util.retry.Retry.RetrySignal
    public ContextView retryContextView() {
        return this.d;
    }

    public String toString() {
        return "attempt #" + (this.a + 1) + " (" + (this.b + 1) + " in a row), last failure={" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // reactor.util.retry.Retry.RetrySignal
    public long totalRetries() {
        return this.a;
    }

    @Override // reactor.util.retry.Retry.RetrySignal
    public long totalRetriesInARow() {
        return this.b;
    }

    @Override // reactor.util.retry.Retry.RetrySignal
    public Retry.RetrySignal copy() {
        return this;
    }
}
