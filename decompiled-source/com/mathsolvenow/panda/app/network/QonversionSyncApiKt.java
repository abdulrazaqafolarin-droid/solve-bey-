package com.mathsolvenow.panda.app.network;

import com.google.gson.Gson;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: QonversionSyncApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/network/QonversionSyncApi;", "a", "Lkotlin/Lazy;", "getQonversionSyncApi", "()Lcom/mathsolvenow/panda/app/network/QonversionSyncApi;", "qonversionSyncApi", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQonversionSyncApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QonversionSyncApi.kt\ncom/mathsolvenow/panda/app/network/QonversionSyncApiKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
public final class QonversionSyncApiKt {

    @NotNull
    public static final Lazy a = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.r
        public final Object invoke() {
            return QonversionSyncApiKt.b();
        }
    });

    public static final QonversionSyncApi b() {
        Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getBASE_API_URL(), new char[]{'/'}) + "/");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderCallTimeout = builder.connectTimeout(15L, timeUnit).readTimeout(90L, timeUnit).writeTimeout(15L, timeUnit).callTimeout(120L, timeUnit);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderCallTimeout.dns(dns);
        }
        return (QonversionSyncApi) builderBaseUrl.client(builderCallTimeout.build()).addConverterFactory(GsonConverterFactory.create(new Gson())).build().create(QonversionSyncApi.class);
    }

    @NotNull
    public static final QonversionSyncApi getQonversionSyncApi() {
        Object value = a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (QonversionSyncApi) value;
    }
}
