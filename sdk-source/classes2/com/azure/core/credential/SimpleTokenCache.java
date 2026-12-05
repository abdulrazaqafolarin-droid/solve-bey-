package com.azure.core.credential;

import androidx.camera.view.q;
import com.azure.core.credential.AccessToken;
import com.azure.core.credential.SimpleTokenCache;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.logging.LoggingEventBuilder;
import i.i;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.temporal.TemporalAmount;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Signal;
import reactor.core.publisher.Sinks;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SimpleTokenCache {
    public static final Duration f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f1179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Duration f1180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ClientLogger f1181i;
    public volatile AccessToken b;
    public final Supplier<Mono<AccessToken>> d;
    public volatile OffsetDateTime c = OffsetDateTime.now();
    public final AtomicReference<Sinks.One<AccessToken>> a = new AtomicReference<>();
    public final Predicate<AccessToken> e = new Predicate() { // from class: i.b
        @Override // java.util.function.Predicate
        public final boolean test(Object obj) {
            return SimpleTokenCache.q((AccessToken) obj);
        }
    };

    static {
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        f = durationOfSeconds;
        f1179g = String.valueOf(durationOfSeconds.getSeconds());
        f1180h = Duration.ofMinutes(5L);
        f1181i = new ClientLogger((Class<?>) SimpleTokenCache.class);
    }

    public SimpleTokenCache(Supplier<Mono<AccessToken>> supplier) {
        this.d = supplier;
    }

    public static LoggingEventBuilder i(LogLevel logLevel, AccessToken accessToken, OffsetDateTime offsetDateTime) {
        ClientLogger clientLogger = f1181i;
        LoggingEventBuilder loggingEventBuilderAtLevel = clientLogger.atLevel(logLevel);
        if (accessToken == null || !clientLogger.canLogAtLevel(logLevel)) {
            return loggingEventBuilderAtLevel;
        }
        Duration durationBetween = Duration.between(offsetDateTime, accessToken.getExpiresAt());
        return loggingEventBuilderAtLevel.addKeyValue("expiresAt", accessToken.getExpiresAt()).addKeyValue("tteSeconds", String.valueOf(durationBetween.abs().getSeconds())).addKeyValue("retryAfterSeconds", f1179g).addKeyValue("expired", durationBetween.isNegative());
    }

    public static /* synthetic */ boolean q(AccessToken accessToken) {
        return OffsetDateTime.now().isAfter(accessToken.getExpiresAt().minus((TemporalAmount) f1180h));
    }

    public Mono<AccessToken> getToken() {
        return Mono.defer(new Supplier() { // from class: i.c
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.p();
            }
        });
    }

    public final /* synthetic */ AtomicReference j() throws Exception {
        return this.a;
    }

    public final /* synthetic */ Mono l(OffsetDateTime offsetDateTime, Sinks.One one, Mono mono, Signal signal) {
        AccessToken accessToken = (AccessToken) signal.get();
        final Throwable throwable = signal.getThrowable();
        if (signal.isOnNext() && accessToken != null) {
            i(LogLevel.INFORMATIONAL, this.b, offsetDateTime).log("Acquired a new access token");
            this.b = accessToken;
            one.tryEmitValue(accessToken);
            this.c = OffsetDateTime.now().plus((TemporalAmount) f);
            return Mono.just(accessToken);
        }
        if (!signal.isOnError() || throwable == null) {
            one.tryEmitEmpty();
            return mono;
        }
        i(LogLevel.ERROR, this.b, offsetDateTime).log("Failed to acquire a new access token");
        this.c = OffsetDateTime.now().plus((TemporalAmount) f);
        return mono.switchIfEmpty(Mono.error(new Supplier() { // from class: i.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return SimpleTokenCache.k(throwable);
            }
        }));
    }

    public final /* synthetic */ Mono m(Mono mono, final OffsetDateTime offsetDateTime, final Sinks.One one, final Mono mono2, AtomicReference atomicReference) {
        Mono monoFlatMap = mono.materialize().flatMap(new Function() { // from class: i.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.l(offsetDateTime, one, mono2, (Signal) obj);
            }
        });
        Objects.requireNonNull(one);
        return monoFlatMap.doOnError(new i(one));
    }

    public final /* synthetic */ AccessToken o() {
        return this.b;
    }

    public final /* synthetic */ Mono p() {
        Mono monoDefer;
        Mono monoEmpty;
        try {
            if (!q.a(this.a, (Object) null, Sinks.one())) {
                if (this.b != null && !this.b.isExpired()) {
                    return Mono.just(this.b);
                }
                Sinks.One<AccessToken> one = this.a.get();
                return one == null ? Mono.just(this.b) : one.asMono().switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: i.g
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.a.o();
                    }
                }));
            }
            final Sinks.One<AccessToken> one2 = this.a.get();
            final OffsetDateTime offsetDateTimeNow = OffsetDateTime.now();
            if (this.b != null && !this.e.test(this.b)) {
                monoDefer = Mono.empty();
                monoEmpty = Mono.just(this.b);
            } else if (this.b == null || this.b.isExpired()) {
                monoDefer = offsetDateTimeNow.isAfter(this.c) ? Mono.defer(this.d) : Mono.defer(this.d).delaySubscription(Duration.between(offsetDateTimeNow, this.c));
                monoEmpty = Mono.empty();
            } else {
                monoDefer = offsetDateTimeNow.isAfter(this.c) ? Mono.defer(this.d) : Mono.empty();
                monoEmpty = Mono.just(this.b);
            }
            final Mono mono = monoDefer;
            final Mono mono2 = monoEmpty;
            return Mono.using(new Callable() { // from class: i.d
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.j();
                }
            }, new Function() { // from class: i.e
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.m(mono, offsetDateTimeNow, one2, mono2, (AtomicReference) obj);
                }
            }, new Consumer() { // from class: i.f
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((AtomicReference) obj).set(null);
                }
            });
        } catch (Exception e) {
            return Mono.error(e);
        }
    }

    public static /* synthetic */ Throwable k(Throwable th) {
        return th;
    }
}
