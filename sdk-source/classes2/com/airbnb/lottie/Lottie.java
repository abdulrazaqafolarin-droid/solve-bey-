package com.airbnb.lottie;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Lottie {
    public static void initialize(@NonNull LottieConfig lottieConfig) {
        L.setFetcher(lottieConfig.a);
        L.setCacheProvider(lottieConfig.b);
        L.setTraceEnabled(lottieConfig.c);
        L.setNetworkCacheEnabled(lottieConfig.d);
        L.setNetworkCacheEnabled(lottieConfig.d);
        L.setDisablePathInterpolatorCache(lottieConfig.e);
    }
}
