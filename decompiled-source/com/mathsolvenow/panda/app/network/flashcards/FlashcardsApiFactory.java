package com.mathsolvenow.panda.app.network.flashcards;

import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: FlashcardsApiService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiFactory;", "", "<init>", "()V", "create", "Lcom/mathsolvenow/panda/app/network/flashcards/FlashcardsApiService;", "baseUrl", "", "client", "Lokhttp3/OkHttpClient;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlashcardsApiFactory {

    @NotNull
    public static final FlashcardsApiFactory INSTANCE = new FlashcardsApiFactory();

    @NotNull
    public final FlashcardsApiService create(@NotNull String baseUrl, @NotNull OkHttpClient client) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(client, "client");
        Object objCreate = new Retrofit.Builder().baseUrl(baseUrl).client(client).addConverterFactory(GsonConverterFactory.create(new GsonBuilder().create())).build().create(FlashcardsApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FlashcardsApiService) objCreate;
    }
}
