package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\t\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\b\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/app/network/ApiService;", "a", "Lkotlin/Lazy;", "getApiService", "()Lcom/mathsolvenow/panda/app/network/ApiService;", "apiService", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEntryApiService", "entryApiService", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApiServiceKt {

    @NotNull
    public static final Lazy a;

    @NotNull
    public static final Lazy b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        a = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.mathsolvenow.panda.app.network.a
            public final Object invoke() {
                return ApiServiceKt.c();
            }
        });
        b = LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.mathsolvenow.panda.app.network.b
            public final Object invoke() {
                return ApiServiceKt.d();
            }
        });
    }

    public static final ApiService c() {
        return (ApiService) NetworkApi.INSTANCE.getINSTANCE().getApi(ApiService.class, AppUrlConfig.INSTANCE.getBASE_API_URL());
    }

    public static final ApiService d() {
        return (ApiService) NetworkApi.INSTANCE.getINSTANCE().getEncryptApi(ApiService.class, AppUrlConfig.INSTANCE.getBASE_API_URL());
    }

    @NotNull
    public static final ApiService getApiService() {
        return (ApiService) a.getValue();
    }

    @NotNull
    public static final ApiService getEntryApiService() {
        return (ApiService) b.getValue();
    }
}
