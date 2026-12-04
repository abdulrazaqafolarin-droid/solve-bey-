package com.mathsolvenow.panda.app.network;

import ai.solvely.bugtags.Bugtags;
import com.google.gson.GsonBuilder;
import com.mathsolvenow.libbase.network.interceptor.logging.LogInterceptor;
import com.mathsolvenow.libbaseimpl.network.TokenOutInterceptor;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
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

/* JADX INFO: compiled from: PurchaseInfoApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u001b\u0010\b\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\r\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/app/network/PurchaseInfoApiService;", "a", "Lkotlin/Lazy;", "getPurchaseInfoApiService", "()Lcom/mathsolvenow/panda/app/network/PurchaseInfoApiService;", "purchaseInfoApiService", "Lokhttp3/OkHttpClient;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lokhttp3/OkHttpClient;", "purchaseInfoOkHttpClient", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPurchaseInfoApiService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseInfoApiService.kt\ncom/mathsolvenow/panda/app/network/PurchaseInfoApiServiceKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
public final class PurchaseInfoApiServiceKt {

    @NotNull
    public static final Lazy a;

    @NotNull
    public static final Lazy b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        a = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.mathsolvenow.panda.app.network.p
            public final Object invoke() {
                return PurchaseInfoApiServiceKt.e();
            }
        });
        b = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.mathsolvenow.panda.app.network.q
            public final Object invoke() {
                return PurchaseInfoApiServiceKt.f();
            }
        });
    }

    public static final String c(String str) {
        if (StringsKt.endsWith$default(str, "/", false, 2, (Object) null)) {
            return str;
        }
        return str + "/";
    }

    public static final OkHttpClient d() {
        return (OkHttpClient) b.getValue();
    }

    public static final PurchaseInfoApiService e() {
        return (PurchaseInfoApiService) new Retrofit.Builder().baseUrl(c(AppUrlConfig.INSTANCE.getPURCHASE_INFO_API_URL())).client(d()).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().create())).build().create(PurchaseInfoApiService.class);
    }

    public static final OkHttpClient f() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().cache((Cache) null).cookieJar(NetworkApi.INSTANCE.getINSTANCE().getCookieJar()).addInterceptor(new V9HeaderInterceptor()).addInterceptor(new TokenOutInterceptor()).addInterceptor(new LogInterceptor()).addInterceptor(Bugtags.okHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builderAddInterceptor.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderWriteTimeout.dns(dns);
        }
        return builderWriteTimeout.build();
    }

    @NotNull
    public static final PurchaseInfoApiService getPurchaseInfoApiService() {
        Object value = a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PurchaseInfoApiService) value;
    }
}
