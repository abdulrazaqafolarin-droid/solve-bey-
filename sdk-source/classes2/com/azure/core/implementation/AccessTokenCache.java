package com.azure.core.implementation;

import com.azure.core.credential.AccessToken;
import com.azure.core.credential.TokenCredential;
import com.azure.core.credential.TokenRequestContext;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import com.azure.core.util.logging.LoggingEventBuilder;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.temporal.TemporalAmount;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Signal;
import reactor.core.publisher.Sinks;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AccessTokenCache {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Duration f1202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f1203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Duration f1204k;
    public static final ClientLogger l;
    public final AtomicReference<Sinks.One<AccessToken>> a;
    public final AtomicReference<AccessTokenCacheInfo> b;
    public final TokenCredential c;
    public TokenRequestContext d;
    public final Supplier<Mono<AccessToken>> e;
    public final Supplier<AccessToken> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Predicate<AccessToken> f1205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lock f1206h;

    static {
        Duration durationOfSeconds = Duration.ofSeconds(30L);
        f1202i = durationOfSeconds;
        f1203j = String.valueOf(durationOfSeconds.getSeconds());
        f1204k = Duration.ofMinutes(5L);
        l = new ClientLogger((Class<?>) AccessTokenCache.class);
    }

    public AccessTokenCache(final TokenCredential tokenCredential) {
        Objects.requireNonNull(tokenCredential, "The token credential cannot be null");
        this.a = new AtomicReference<>();
        this.c = tokenCredential;
        this.b = new AtomicReference<>(new AccessTokenCacheInfo(null, OffsetDateTime.now()));
        this.f1205g = new Predicate() { // from class: com.azure.core.implementation.e
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return AccessTokenCache.r((AccessToken) obj);
            }
        };
        this.e = new Supplier() { // from class: com.azure.core.implementation.f
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.s(tokenCredential);
            }
        };
        this.f = new Supplier() { // from class: com.azure.core.implementation.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.t(tokenCredential);
            }
        };
        this.f1206h = new ReentrantLock();
    }

    public static LoggingEventBuilder n(LogLevel logLevel, AccessToken accessToken, OffsetDateTime offsetDateTime) {
        ClientLogger clientLogger = l;
        LoggingEventBuilder loggingEventBuilderAtLevel = clientLogger.atLevel(logLevel);
        if (accessToken == null || !clientLogger.canLogAtLevel(logLevel)) {
            return loggingEventBuilderAtLevel;
        }
        Duration durationBetween = Duration.between(offsetDateTime, accessToken.getExpiresAt());
        return loggingEventBuilderAtLevel.addKeyValue("expiresAt", accessToken.getExpiresAt()).addKeyValue("tteSeconds", String.valueOf(durationBetween.abs().getSeconds())).addKeyValue("retryAfterSeconds", f1203j).addKeyValue("expired", durationBetween.isNegative());
    }

    public static /* synthetic */ Publisher p(Long l2) {
        return Flux.just(Boolean.TRUE).delayElements(Duration.ofMillis(500L));
    }

    public static /* synthetic */ Publisher q(Flux flux) {
        return flux.concatMap(new Function() { // from class: com.azure.core.implementation.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AccessTokenCache.p((Long) obj);
            }
        });
    }

    public static /* synthetic */ boolean r(AccessToken accessToken) {
        return OffsetDateTime.now().isAfter(accessToken.getRefreshAt() == null ? accessToken.getExpiresAt().minus((TemporalAmount) f1204k) : accessToken.getRefreshAt());
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final /* synthetic */ AccessToken B(TokenRequestContext tokenRequestContext, boolean z) {
        Supplier<AccessToken> supplier;
        AccessToken accessToken;
        if (tokenRequestContext == null) {
            throw l.logExceptionAsError(new IllegalArgumentException("The token request context input cannot be null."));
        }
        AccessTokenCacheInfo accessTokenCacheInfo = this.b.get();
        AccessToken cachedAccessToken = accessTokenCacheInfo.getCachedAccessToken();
        OffsetDateTime offsetDateTimeNow = OffsetDateTime.now();
        Supplier<AccessToken> supplier2 = null;
        if ((!z || !o(tokenRequestContext)) && this.d != null) {
            if (cachedAccessToken == null || this.f1205g.test(cachedAccessToken)) {
                if (cachedAccessToken == null || cachedAccessToken.isExpired()) {
                    supplier = this.f;
                } else if (offsetDateTimeNow.isAfter(accessTokenCacheInfo.getNextTokenRefresh())) {
                    supplier2 = this.f;
                }
            }
            accessToken = cachedAccessToken;
            if (supplier2 != null) {
                return accessToken;
            }
            try {
                AccessToken accessToken2 = supplier2.get();
                n(LogLevel.INFORMATIONAL, cachedAccessToken, offsetDateTimeNow).log("Acquired a new access token.");
                this.b.set(new AccessTokenCacheInfo(accessToken2, OffsetDateTime.now().plus((TemporalAmount) f1202i)));
                return accessToken2;
            } catch (Throwable th) {
                n(LogLevel.ERROR, cachedAccessToken, offsetDateTimeNow).log("Failed to acquire a new access token.", th);
                this.b.set(new AccessTokenCacheInfo(cachedAccessToken, OffsetDateTime.now()));
                if (accessToken != null) {
                    return accessToken;
                }
                throw th;
            }
        }
        this.d = tokenRequestContext;
        supplier = this.f;
        supplier2 = supplier;
        accessToken = null;
        if (supplier2 != null) {
            return accessToken;
        }
        AccessToken accessToken3 = supplier2.get();
        n(LogLevel.INFORMATIONAL, cachedAccessToken, offsetDateTimeNow).log("Acquired a new access token.");
        this.b.set(new AccessTokenCacheInfo(accessToken3, OffsetDateTime.now().plus((TemporalAmount) f1202i)));
        return accessToken3;
    }

    public final Function<Signal<AccessToken>, Mono<? extends AccessToken>> C(final Sinks.One<AccessToken> one, final OffsetDateTime offsetDateTime, final Mono<AccessToken> mono) {
        return new Function() { // from class: com.azure.core.implementation.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.u(offsetDateTime, one, mono, (Signal) obj);
            }
        };
    }

    public final Supplier<Mono<? extends AccessToken>> D(final TokenRequestContext tokenRequestContext, final boolean z) {
        return new Supplier() { // from class: com.azure.core.implementation.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.v(tokenRequestContext, z);
            }
        };
    }

    public final Supplier<AccessToken> E(final TokenRequestContext tokenRequestContext, final boolean z) {
        return new Supplier() { // from class: com.azure.core.implementation.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.B(tokenRequestContext, z);
            }
        };
    }

    public Mono<AccessToken> getToken(TokenRequestContext tokenRequestContext, boolean z) {
        return Mono.defer(D(tokenRequestContext, z)).repeatWhenEmpty(new Function() { // from class: com.azure.core.implementation.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AccessTokenCache.q((Flux) obj);
            }
        });
    }

    public AccessToken getTokenSync(TokenRequestContext tokenRequestContext, boolean z) {
        this.f1206h.lock();
        try {
            return E(tokenRequestContext, z).get();
        } finally {
            this.f1206h.unlock();
        }
    }

    public final boolean o(TokenRequestContext tokenRequestContext) {
        TokenRequestContext tokenRequestContext2 = this.d;
        return tokenRequestContext2 == null || (tokenRequestContext2.getClaims() != null ? !(tokenRequestContext.getClaims() != null && tokenRequestContext.getClaims().equals(this.d.getClaims())) : tokenRequestContext.getClaims() != null) || !this.d.getScopes().equals(tokenRequestContext.getScopes());
    }

    public final /* synthetic */ Mono s(TokenCredential tokenCredential) {
        return tokenCredential.getToken(this.d);
    }

    public final /* synthetic */ AccessToken t(TokenCredential tokenCredential) {
        return tokenCredential.getTokenSync(this.d);
    }

    public final /* synthetic */ Mono u(OffsetDateTime offsetDateTime, Sinks.One one, Mono mono, Signal signal) {
        AccessToken accessToken = (AccessToken) signal.get();
        Throwable throwable = signal.getThrowable();
        AccessToken cachedAccessToken = this.b.get().getCachedAccessToken();
        if (signal.isOnNext() && accessToken != null) {
            n(LogLevel.INFORMATIONAL, cachedAccessToken, offsetDateTime).log("Acquired a new access token.");
            one.tryEmitValue(accessToken);
            this.b.set(new AccessTokenCacheInfo(accessToken, OffsetDateTime.now().plus((TemporalAmount) f1202i)));
            return Mono.just(accessToken);
        }
        if (!signal.isOnError() || throwable == null) {
            one.tryEmitEmpty();
            return mono;
        }
        n(LogLevel.ERROR, cachedAccessToken, offsetDateTime).log("Failed to acquire a new access token.", throwable);
        this.b.set(new AccessTokenCacheInfo(cachedAccessToken, OffsetDateTime.now()));
        return mono.switchIfEmpty(Mono.error(throwable));
    }

    public final /* synthetic */ Mono v(TokenRequestContext tokenRequestContext, boolean z) {
        Mono monoDefer;
        Mono monoEmpty;
        try {
            if (tokenRequestContext == null) {
                return Mono.error(l.logExceptionAsError(new IllegalArgumentException("The token request context input cannot be null.")));
            }
            AccessTokenCacheInfo accessTokenCacheInfo = this.b.get();
            final AccessToken cachedAccessToken = accessTokenCacheInfo.getCachedAccessToken();
            if (!androidx.camera.view.q.a(this.a, (Object) null, Sinks.one())) {
                if (cachedAccessToken != null && !cachedAccessToken.isExpired() && !z) {
                    return Mono.just(cachedAccessToken);
                }
                if (z) {
                    return Mono.empty();
                }
                Sinks.One<AccessToken> one = this.a.get();
                return one == null ? Mono.just(cachedAccessToken) : one.asMono().switchIfEmpty(Mono.fromSupplier(new Supplier() { // from class: com.azure.core.implementation.c
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return AccessTokenCache.A(cachedAccessToken);
                    }
                }));
            }
            final Sinks.One<AccessToken> one2 = this.a.get();
            final OffsetDateTime offsetDateTimeNow = OffsetDateTime.now();
            if ((z && o(tokenRequestContext)) || this.d == null) {
                this.d = tokenRequestContext;
                monoDefer = Mono.defer(new Supplier() { // from class: com.azure.core.implementation.k
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return this.a.w();
                    }
                });
                monoEmpty = Mono.empty();
            } else if (cachedAccessToken != null && !this.f1205g.test(cachedAccessToken)) {
                monoDefer = Mono.empty();
                monoEmpty = Mono.just(cachedAccessToken);
            } else if (cachedAccessToken == null || cachedAccessToken.isExpired()) {
                monoDefer = Mono.defer(this.e);
                monoEmpty = Mono.empty();
            } else {
                monoDefer = offsetDateTimeNow.isAfter(accessTokenCacheInfo.getNextTokenRefresh()) ? Mono.defer(this.e) : Mono.empty();
                monoEmpty = Mono.just(cachedAccessToken);
            }
            final Mono mono = monoDefer;
            final Mono mono2 = monoEmpty;
            return Mono.using(new Callable() { // from class: com.azure.core.implementation.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.x();
                }
            }, new Function() { // from class: com.azure.core.implementation.m
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.a.y(mono, one2, offsetDateTimeNow, mono2, (AtomicReference) obj);
                }
            }, new Consumer() { // from class: com.azure.core.implementation.b
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((AtomicReference) obj).set(null);
                }
            });
        } catch (Exception e) {
            return Mono.error(e);
        }
    }

    public final /* synthetic */ Mono w() {
        return this.c.getToken(this.d);
    }

    public final /* synthetic */ AtomicReference x() throws Exception {
        return this.a;
    }

    public final /* synthetic */ Mono y(Mono mono, Sinks.One one, OffsetDateTime offsetDateTime, Mono mono2, AtomicReference atomicReference) {
        Mono monoFlatMap = mono.materialize().flatMap(C(one, offsetDateTime, mono2));
        Objects.requireNonNull(one);
        return monoFlatMap.doOnError(new i.i(one));
    }

    public static /* synthetic */ AccessToken A(AccessToken accessToken) {
        return accessToken;
    }
}
