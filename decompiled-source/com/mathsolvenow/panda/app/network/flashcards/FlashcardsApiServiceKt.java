package com.mathsolvenow.panda.app.network.flashcards;

import com.mathsolvenow.panda.app.network.AppBusinessNetwork;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiServiceKt;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FlashcardsApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\u00020\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0014\u0010\t\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", "a", "Lkotlin/Lazy;", "getFlashcardsApiService", "()Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", "flashcardsApiService", "Lokhttp3/OkHttpClient;", "c", "()Lokhttp3/OkHttpClient;", "flashcardsOkHttpClient", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FlashcardsApiServiceKt {

    @NotNull
    public static final Lazy a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: y0.a
        public final Object invoke() {
            return FlashcardsApiServiceKt.b();
        }
    });

    public static final FlashcardsApiService b() {
        return FlashcardsApiFactory.INSTANCE.create(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL(), c());
    }

    public static final OkHttpClient c() {
        return AppBusinessNetwork.INSTANCE.getClient();
    }

    @NotNull
    public static final FlashcardsApiService getFlashcardsApiService() {
        return (FlashcardsApiService) a.getValue();
    }
}
