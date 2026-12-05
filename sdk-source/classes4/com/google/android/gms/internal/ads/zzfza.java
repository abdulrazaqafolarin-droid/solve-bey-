package com.google.android.gms.internal.ads;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfza {

    @NotNull
    private final zzfyw zza;

    @PublishedApi
    public final /* synthetic */ zzfyy zza() {
        zzibr zzibrVarZzbu = this.zza.zzbu();
        Intrinsics.checkNotNullExpressionValue(zzibrVarZzbu, "build(...)");
        return (zzfyy) zzibrVarZzbu;
    }

    @JvmName(name = "getQueryIdToAdQualityDataMapMap")
    public final /* synthetic */ zziev zzb() {
        Map mapZzb = this.zza.zzb();
        Intrinsics.checkNotNullExpressionValue(mapZzb, "getQueryIdToAdQualityDataMapMap(...)");
        return new zziev(mapZzb);
    }

    @JvmName(name = "putQueryIdToAdQualityDataMap")
    public final void zzc(@NotNull zziev zzievVar, @NotNull String str, @NotNull zzfyu zzfyuVar) {
        Intrinsics.checkNotNullParameter(zzievVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(zzfyuVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.zza.zzc(str, zzfyuVar);
    }

    @JvmName(name = "removeQueryIdToAdQualityDataMap")
    public final /* synthetic */ void zzd(zziev zzievVar, String str) {
        Intrinsics.checkNotNullParameter(zzievVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "key");
        this.zza.zza(str);
    }
}
