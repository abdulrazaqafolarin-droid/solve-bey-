package io.cloudx.sdk.internal.httpclient;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RetryStrategy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "", "<init>", "()V", "maxAttempts", "", "getMaxAttempts", "()I", "Constant", "Exponential", "None", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Constant;", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Exponential;", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy$None;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class RetryStrategy {

    /* JADX INFO: compiled from: RetryStrategy.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\fR\u0014\u0010\"\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\n¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Constant;", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "", "maxRetries", "", "delayMs", "randomizationMs", "<init>", "(IJJ)V", "component1", "()I", "component2", "()J", "component3", "copy", "(IJJ)Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Constant;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMaxRetries", "b", "J", "getDelayMs", "c", "getRandomizationMs", "getMaxAttempts", "maxAttempts", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRetryStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetryStrategy.kt\nio/cloudx/sdk/internal/httpclient/RetryStrategy$Constant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
    public static final /* data */ class Constant extends RetryStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int maxRetries;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long delayMs;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long randomizationMs;

        public /* synthetic */ Constant(int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? 1000L : j, (i2 & 4) != 0 ? 1000L : j2);
        }

        public static /* synthetic */ Constant copy$default(Constant constant, int i, long j, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = constant.maxRetries;
            }
            if ((i2 & 2) != 0) {
                j = constant.delayMs;
            }
            long j3 = j;
            if ((i2 & 4) != 0) {
                j2 = constant.randomizationMs;
            }
            return constant.copy(i, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMaxRetries() {
            return this.maxRetries;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getDelayMs() {
            return this.delayMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getRandomizationMs() {
            return this.randomizationMs;
        }

        @NotNull
        public final Constant copy(int maxRetries, long delayMs, long randomizationMs) {
            return new Constant(maxRetries, delayMs, randomizationMs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Constant)) {
                return false;
            }
            Constant constant = (Constant) other;
            return this.maxRetries == constant.maxRetries && this.delayMs == constant.delayMs && this.randomizationMs == constant.randomizationMs;
        }

        public final long getDelayMs() {
            return this.delayMs;
        }

        @Override // io.cloudx.sdk.internal.httpclient.RetryStrategy
        public int getMaxAttempts() {
            return this.maxRetries + 1;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public final long getRandomizationMs() {
            return this.randomizationMs;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.maxRetries) * 31) + Long.hashCode(this.delayMs)) * 31) + Long.hashCode(this.randomizationMs);
        }

        @NotNull
        public String toString() {
            return "Constant(maxRetries=" + this.maxRetries + ", delayMs=" + this.delayMs + ", randomizationMs=" + this.randomizationMs + ')';
        }

        public Constant(int i, long j, long j2) {
            super(null);
            this.maxRetries = i;
            this.delayMs = j;
            this.randomizationMs = j2;
            if (i < 0) {
                throw new IllegalArgumentException("maxRetries must be >= 0");
            }
        }
    }

    /* JADX INFO: compiled from: RetryStrategy.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\fR\u0014\u0010\"\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\n¨\u0006#"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Exponential;", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "", "maxRetries", "", "baseDelayMs", "maxDelayMs", "<init>", "(IJJ)V", "component1", "()I", "component2", "()J", "component3", "copy", "(IJJ)Lio/cloudx/sdk/internal/httpclient/RetryStrategy$Exponential;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMaxRetries", "b", "J", "getBaseDelayMs", "c", "getMaxDelayMs", "getMaxAttempts", "maxAttempts", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRetryStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetryStrategy.kt\nio/cloudx/sdk/internal/httpclient/RetryStrategy$Exponential\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
    public static final /* data */ class Exponential extends RetryStrategy {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int maxRetries;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final long baseDelayMs;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long maxDelayMs;

        public /* synthetic */ Exponential(int i, long j, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? 1000L : j, (i2 & 4) != 0 ? 30000L : j2);
        }

        public static /* synthetic */ Exponential copy$default(Exponential exponential, int i, long j, long j2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = exponential.maxRetries;
            }
            if ((i2 & 2) != 0) {
                j = exponential.baseDelayMs;
            }
            long j3 = j;
            if ((i2 & 4) != 0) {
                j2 = exponential.maxDelayMs;
            }
            return exponential.copy(i, j3, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getMaxRetries() {
            return this.maxRetries;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBaseDelayMs() {
            return this.baseDelayMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getMaxDelayMs() {
            return this.maxDelayMs;
        }

        @NotNull
        public final Exponential copy(int maxRetries, long baseDelayMs, long maxDelayMs) {
            return new Exponential(maxRetries, baseDelayMs, maxDelayMs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Exponential)) {
                return false;
            }
            Exponential exponential = (Exponential) other;
            return this.maxRetries == exponential.maxRetries && this.baseDelayMs == exponential.baseDelayMs && this.maxDelayMs == exponential.maxDelayMs;
        }

        public final long getBaseDelayMs() {
            return this.baseDelayMs;
        }

        @Override // io.cloudx.sdk.internal.httpclient.RetryStrategy
        public int getMaxAttempts() {
            return this.maxRetries + 1;
        }

        public final long getMaxDelayMs() {
            return this.maxDelayMs;
        }

        public final int getMaxRetries() {
            return this.maxRetries;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.maxRetries) * 31) + Long.hashCode(this.baseDelayMs)) * 31) + Long.hashCode(this.maxDelayMs);
        }

        @NotNull
        public String toString() {
            return "Exponential(maxRetries=" + this.maxRetries + ", baseDelayMs=" + this.baseDelayMs + ", maxDelayMs=" + this.maxDelayMs + ')';
        }

        public Exponential(int i, long j, long j2) {
            super(null);
            this.maxRetries = i;
            this.baseDelayMs = j;
            this.maxDelayMs = j2;
            if (i < 0) {
                throw new IllegalArgumentException("maxRetries must be >= 0");
            }
        }
    }

    /* JADX INFO: compiled from: RetryStrategy.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/RetryStrategy$None;", "Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "<init>", "()V", "maxAttempts", "", "getMaxAttempts", "()I", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class None extends RetryStrategy {

        @NotNull
        public static final None INSTANCE = new None();

        public None() {
            super(null);
        }

        @Override // io.cloudx.sdk.internal.httpclient.RetryStrategy
        public int getMaxAttempts() {
            return 1;
        }
    }

    public /* synthetic */ RetryStrategy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract int getMaxAttempts();

    public RetryStrategy() {
    }
}
