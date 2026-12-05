package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import com.airbnb.lottie.network.DefaultLottieNetworkFetcher;
import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class L {
    public static boolean DBG = false;
    public static final String TAG = "LOTTIE";
    public static boolean a = false;
    public static boolean b = true;
    public static boolean c = true;
    public static String[] d;
    public static long[] e;
    public static int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static LottieNetworkFetcher f490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static LottieNetworkCacheProvider f491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile NetworkFetcher f492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile NetworkCache f493k;

    public static void beginSection(String str) {
        if (a) {
            int i2 = f;
            if (i2 == 20) {
                f489g++;
                return;
            }
            d[i2] = str;
            e[i2] = System.nanoTime();
            TraceCompat.beginSection(str);
            f++;
        }
    }

    public static float endSection(String str) {
        int i2 = f489g;
        if (i2 > 0) {
            f489g = i2 - 1;
            return 0.0f;
        }
        if (!a) {
            return 0.0f;
        }
        int i3 = f - 1;
        f = i3;
        if (i3 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(d[i3])) {
            TraceCompat.endSection();
            return (System.nanoTime() - e[f]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + d[f] + ".");
    }

    public static boolean getDisablePathInterpolatorCache() {
        return c;
    }

    @Nullable
    public static NetworkCache networkCache(@NonNull Context context) {
        if (!b) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache = f493k;
        if (networkCache == null) {
            synchronized (NetworkCache.class) {
                try {
                    networkCache = f493k;
                    if (networkCache == null) {
                        LottieNetworkCacheProvider lottieNetworkCacheProvider = f491i;
                        if (lottieNetworkCacheProvider == null) {
                            lottieNetworkCacheProvider = new LottieNetworkCacheProvider() { // from class: com.airbnb.lottie.L.1
                                @Override // com.airbnb.lottie.network.LottieNetworkCacheProvider
                                @NonNull
                                public File getCacheDir() {
                                    return new File(applicationContext.getCacheDir(), "lottie_network_cache");
                                }
                            };
                        }
                        networkCache = new NetworkCache(lottieNetworkCacheProvider);
                        f493k = networkCache;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkCache;
    }

    @NonNull
    public static NetworkFetcher networkFetcher(@NonNull Context context) {
        NetworkFetcher networkFetcher = f492j;
        if (networkFetcher == null) {
            synchronized (NetworkFetcher.class) {
                try {
                    networkFetcher = f492j;
                    if (networkFetcher == null) {
                        NetworkCache networkCache = networkCache(context);
                        LottieNetworkFetcher defaultLottieNetworkFetcher = f490h;
                        if (defaultLottieNetworkFetcher == null) {
                            defaultLottieNetworkFetcher = new DefaultLottieNetworkFetcher();
                        }
                        networkFetcher = new NetworkFetcher(networkCache, defaultLottieNetworkFetcher);
                        f492j = networkFetcher;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return networkFetcher;
    }

    public static void setCacheProvider(LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        f491i = lottieNetworkCacheProvider;
    }

    public static void setDisablePathInterpolatorCache(boolean z) {
        c = z;
    }

    public static void setFetcher(LottieNetworkFetcher lottieNetworkFetcher) {
        f490h = lottieNetworkFetcher;
    }

    public static void setNetworkCacheEnabled(boolean z) {
        b = z;
    }

    public static void setTraceEnabled(boolean z) {
        if (a == z) {
            return;
        }
        a = z;
        if (z) {
            d = new String[20];
            e = new long[20];
        }
    }
}
