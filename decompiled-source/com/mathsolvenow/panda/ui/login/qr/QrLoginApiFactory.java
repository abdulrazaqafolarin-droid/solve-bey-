package com.mathsolvenow.panda.ui.login.qr;

import com.mathsolvenow.panda.app.network.DoHDnsProvider;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.network.V9HeaderInterceptor;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: QrLoginApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginApiFactory;", "", "<init>", "()V", "", "baseUrl", "Lokhttp3/OkHttpClient;", "client", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginApi;", "create", "(Ljava/lang/String;Lokhttp3/OkHttpClient;)Lcom/mathsolvenow/panda/ui/login/qr/QrLoginApi;", "a", "Lkotlin/Lazy;", "getApi", "()Lcom/mathsolvenow/panda/ui/login/qr/QrLoginApi;", HeadInterceptorKt.KEY_API, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQrLoginApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QrLoginApi.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginApiFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n1#2:45\n*E\n"})
public final class QrLoginApiFactory {

    @NotNull
    public static final QrLoginApiFactory INSTANCE = new QrLoginApiFactory();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy api = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.login.qr.n
        public final Object invoke() {
            return QrLoginApiFactory.b();
        }
    });

    public static final QrLoginApi b() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().cache((Cache) null).followRedirects(false).followSslRedirects(false).addInterceptor(new V9HeaderInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderCallTimeout = builderAddInterceptor.connectTimeout(15L, timeUnit).readTimeout(15L, timeUnit).callTimeout(20L, timeUnit);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderCallTimeout.dns(dns);
        }
        return INSTANCE.create(AppUrlConfig.INSTANCE.getPURCHASE_INFO_API_URL(), builderCallTimeout.build());
    }

    @NotNull
    public final QrLoginApi create(@NotNull String baseUrl, @NotNull OkHttpClient client) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(client, "client");
        Object objCreate = new Retrofit.Builder().baseUrl(StringsKt.trimEnd(baseUrl, new char[]{'/'}) + "/").client(client).addConverterFactory(GsonConverterFactory.create()).build().create(QrLoginApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (QrLoginApi) objCreate;
    }

    @NotNull
    public final QrLoginApi getApi() {
        return (QrLoginApi) api.getValue();
    }
}
