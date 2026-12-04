package com.mathsolvenow.libbase.network;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: BaseNetworkApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ'\u0010\u000b\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u00072\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0011H&R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/libbase/network/BaseNetworkApi;", "", "<init>", "()V", "getApi", "T", "serviceClass", "Ljava/lang/Class;", "baseUrl", "", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "getEncryptApi", "setHttpClientBuilder", "Lokhttp3/OkHttpClient$Builder;", "builder", "setEncryptHttpClientBuilder", "setRetrofitBuilder", "Lretrofit2/Retrofit$Builder;", "okHttpClient", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "okHttpClient$delegate", "Lkotlin/Lazy;", "okHttpEncryptClient", "getOkHttpEncryptClient", "okHttpEncryptClient$delegate", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseNetworkApi {

    /* JADX INFO: renamed from: okHttpClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy okHttpClient = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.network.a
        public final Object invoke() {
            return BaseNetworkApi.okHttpClient_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: okHttpEncryptClient$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy okHttpEncryptClient = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.network.b
        public final Object invoke() {
            return BaseNetworkApi.okHttpEncryptClient_delegate$lambda$1(this.a);
        }
    });

    private final OkHttpClient getOkHttpEncryptClient() {
        Object value = this.okHttpEncryptClient.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OkHttpClient) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient okHttpClient_delegate$lambda$0(BaseNetworkApi baseNetworkApi) {
        OkHttpClient.Builder builderWith = RetrofitUrlManager.getInstance().with(new OkHttpClient.Builder());
        Intrinsics.checkNotNull(builderWith);
        return baseNetworkApi.setHttpClientBuilder(builderWith).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient okHttpEncryptClient_delegate$lambda$1(BaseNetworkApi baseNetworkApi) {
        OkHttpClient.Builder builderWith = RetrofitUrlManager.getInstance().with(new OkHttpClient.Builder());
        Intrinsics.checkNotNull(builderWith);
        return baseNetworkApi.setEncryptHttpClientBuilder(builderWith).build();
    }

    public final <T> T getApi(@NotNull Class<T> serviceClass, @NotNull String baseUrl) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Retrofit.Builder builderClient = new Retrofit.Builder().baseUrl(baseUrl).client(getOkHttpClient());
        Intrinsics.checkNotNull(builderClient);
        return (T) setRetrofitBuilder(builderClient).build().create(serviceClass);
    }

    public final <T> T getEncryptApi(@NotNull Class<T> serviceClass, @NotNull String baseUrl) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Retrofit.Builder builderClient = new Retrofit.Builder().baseUrl(baseUrl).client(getOkHttpEncryptClient());
        Intrinsics.checkNotNull(builderClient);
        return (T) setRetrofitBuilder(builderClient).build().create(serviceClass);
    }

    @NotNull
    public final OkHttpClient getOkHttpClient() {
        Object value = this.okHttpClient.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (OkHttpClient) value;
    }

    @NotNull
    public abstract OkHttpClient.Builder setEncryptHttpClientBuilder(@NotNull OkHttpClient.Builder builder);

    @NotNull
    public abstract OkHttpClient.Builder setHttpClientBuilder(@NotNull OkHttpClient.Builder builder);

    @NotNull
    public abstract Retrofit.Builder setRetrofitBuilder(@NotNull Retrofit.Builder builder);
}
