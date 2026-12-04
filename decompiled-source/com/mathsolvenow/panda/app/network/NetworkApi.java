package com.mathsolvenow.panda.app.network;

import ai.solvely.bugtags.Bugtags;
import com.franmontiel.persistentcookiejar.PersistentCookieJar;
import com.franmontiel.persistentcookiejar.cache.SetCookieCache;
import com.franmontiel.persistentcookiejar.persistence.SharedPrefsCookiePersistor;
import com.google.gson.GsonBuilder;
import com.mathsolvenow.libbase.network.BaseNetworkApi;
import com.mathsolvenow.libbase.network.interceptor.logging.LogInterceptor;
import com.mathsolvenow.libbaseimpl.network.TokenOutInterceptor;
import com.mathsolvenow.panda.app.App;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: NetworkApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/app/network/NetworkApi;", "Lcom/mathsolvenow/libbase/network/BaseNetworkApi;", "<init>", "()V", "Lokhttp3/OkHttpClient$Builder;", "builder", "setHttpClientBuilder", "(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;", "setEncryptHttpClientBuilder", "Lretrofit2/Retrofit$Builder;", "setRetrofitBuilder", "(Lretrofit2/Retrofit$Builder;)Lretrofit2/Retrofit$Builder;", "Lcom/franmontiel/persistentcookiejar/PersistentCookieJar;", "a", "Lkotlin/Lazy;", "getCookieJar", "()Lcom/franmontiel/persistentcookiejar/PersistentCookieJar;", "cookieJar", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNetworkApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkApi.kt\ncom/mathsolvenow/panda/app/network/NetworkApi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class NetworkApi extends BaseNetworkApi {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<NetworkApi> b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: com.mathsolvenow.panda.app.network.o
        public final Object invoke() {
            return NetworkApi.e();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cookieJar = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.n
        public final Object invoke() {
            return NetworkApi.f();
        }
    });

    /* JADX INFO: compiled from: NetworkApi.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/network/NetworkApi$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/mathsolvenow/panda/app/network/NetworkApi;", "getINSTANCE", "()Lcom/mathsolvenow/panda/app/network/NetworkApi;", "INSTANCE$delegate", "Lkotlin/Lazy;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NetworkApi getINSTANCE() {
            return (NetworkApi) NetworkApi.b.getValue();
        }

        public Companion() {
        }
    }

    public static final NetworkApi e() {
        return new NetworkApi();
    }

    public static final PersistentCookieJar f() {
        return new PersistentCookieJar(new SetCookieCache(), new SharedPrefsCookiePersistor(App.INSTANCE.getInstance()));
    }

    @NotNull
    public final PersistentCookieJar getCookieJar() {
        return (PersistentCookieJar) this.cookieJar.getValue();
    }

    @Override // com.mathsolvenow.libbase.network.BaseNetworkApi
    @NotNull
    public OkHttpClient.Builder setEncryptHttpClientBuilder(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.cache((Cache) null);
        builder.cookieJar(getCookieJar());
        builder.addInterceptor(new HeadInterceptor());
        builder.addInterceptor(new TokenOutInterceptor());
        builder.addInterceptor(new LogInterceptor());
        builder.addInterceptor(new SignInterceptor());
        builder.addInterceptor(Bugtags.okHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(30L, timeUnit);
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builder.dns(dns);
        }
        return builder;
    }

    @Override // com.mathsolvenow.libbase.network.BaseNetworkApi
    @NotNull
    public OkHttpClient.Builder setHttpClientBuilder(@NotNull OkHttpClient.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        OkHttpClient.Builder builderCookieJar = builder.cache((Cache) null).cookieJar(getCookieJar());
        AppBusinessNetwork appBusinessNetwork = AppBusinessNetwork.INSTANCE;
        OkHttpClient.Builder builderAddInterceptor = builderCookieJar.addInterceptor(appBusinessNetwork.legacy(new HeadInterceptor(), true)).addInterceptor(AppBusinessNetwork.legacy$default(appBusinessNetwork, new TokenOutInterceptor(), false, 2, null)).addInterceptor(appBusinessNetwork.legacy(new V9HeaderInterceptor(), true)).addInterceptor(appBusinessNetwork.getAuthentication()).addInterceptor(appBusinessNetwork.logging(new LogInterceptor())).addInterceptor(Bugtags.okHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builderAddInterceptor.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderWriteTimeout.dns(dns);
        }
        return builderWriteTimeout;
    }

    @Override // com.mathsolvenow.libbase.network.BaseNetworkApi
    @NotNull
    public Retrofit.Builder setRetrofitBuilder(@NotNull Retrofit.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.addConverterFactory(GsonConverterFactory.create(new GsonBuilder().create()));
        return builder;
    }
}
