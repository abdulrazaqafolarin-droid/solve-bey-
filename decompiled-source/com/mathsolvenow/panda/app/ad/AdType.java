package com.mathsolvenow.panda.app.ad;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdLocal.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/app/ad/AdType;", "", "typeName", "", "retryInterval", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;J)V", "getTypeName", "()Ljava/lang/String;", "getRetryInterval", "()J", "REWARDED", "INTERSTITIAL", "APP_OPEN", "NATIVE_AD", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum AdType {
    REWARDED("RewardedAd", 3300000),
    INTERSTITIAL("InterstitialAd", 3300000),
    APP_OPEN("AppOpenAd", 14100000),
    NATIVE_AD("NativeAd", 3300000);

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());
    private final long retryInterval;

    @NotNull
    private final String typeName;

    AdType(String str, long j) {
        this.typeName = str;
        this.retryInterval = j;
    }

    @NotNull
    public static EnumEntries<AdType> getEntries() {
        return b;
    }

    public final long getRetryInterval() {
        return this.retryInterval;
    }

    @NotNull
    public final String getTypeName() {
        return this.typeName;
    }
}
