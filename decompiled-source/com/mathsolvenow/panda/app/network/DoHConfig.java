package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DoHDnsProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0082\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u001bB+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/app/network/DoHConfig;", "", "", "skipCountryFilter", "", "cacheTtlMinutes", "", "", "targetCountries", "<init>", "(ZILjava/util/Set;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Ljava/util/Set;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/util/Set;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class DoHConfig {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Set<String> e = SetsKt.setOf(new String[]{"ET", "CI", "KE", "PG", "NP", "CM", "AO", "HK"});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean skipCountryFilter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int cacheTtlMinutes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Set<String> targetCountries;

    /* JADX INFO: compiled from: DoHDnsProvider.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/app/network/DoHConfig$Companion;", "", "<init>", "()V", "DEFAULT_TARGET_COUNTRIES", "", "", "fromRemoteConfig", "Lcom/mathsolvenow/panda/app/network/DoHConfig;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDoHDnsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHConfig$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,403:1\n1634#2,3:404\n*S KotlinDebug\n*F\n+ 1 DoHDnsProvider.kt\ncom/mathsolvenow/panda/app/network/DoHConfig$Companion\n*L\n47#1:404,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DoHConfig fromRemoteConfig() {
            Set linkedHashSet;
            try {
                String string = FirebaseConfigManager.INSTANCE.getString("doh_config");
                if (StringsKt.isBlank(string)) {
                    return new DoHConfig(false, 0, null, 7, null);
                }
                JSONObject jSONObject = new JSONObject(string);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("targetCountries");
                if (jSONArrayOptJSONArray != null) {
                    IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                    linkedHashSet = new LinkedHashSet();
                    IntIterator it = intRangeUntil.iterator();
                    while (it.hasNext()) {
                        linkedHashSet.add(jSONArrayOptJSONArray.getString(it.nextInt()));
                    }
                } else {
                    linkedHashSet = DoHConfig.e;
                }
                return new DoHConfig(jSONObject.optBoolean("skipCountryFilter", false), jSONObject.optInt("cacheTtlMinutes", 10), linkedHashSet);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("DoHDns", "parse doh_config failed: " + e.getMessage());
                return new DoHConfig(false, 0, null, 7, null);
            }
        }

        public Companion() {
        }
    }

    public DoHConfig() {
        this(false, 0, null, 7, null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCacheTtlMinutes() {
        return this.cacheTtlMinutes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getSkipCountryFilter() {
        return this.skipCountryFilter;
    }

    @NotNull
    public final Set<String> d() {
        return this.targetCountries;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DoHConfig)) {
            return false;
        }
        DoHConfig doHConfig = (DoHConfig) other;
        return this.skipCountryFilter == doHConfig.skipCountryFilter && this.cacheTtlMinutes == doHConfig.cacheTtlMinutes && Intrinsics.areEqual(this.targetCountries, doHConfig.targetCountries);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.skipCountryFilter) * 31) + Integer.hashCode(this.cacheTtlMinutes)) * 31) + this.targetCountries.hashCode();
    }

    @NotNull
    public String toString() {
        return "DoHConfig(skipCountryFilter=" + this.skipCountryFilter + ", cacheTtlMinutes=" + this.cacheTtlMinutes + ", targetCountries=" + this.targetCountries + ")";
    }

    public DoHConfig(boolean z, int i, @NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "targetCountries");
        this.skipCountryFilter = z;
        this.cacheTtlMinutes = i;
        this.targetCountries = set;
    }

    public /* synthetic */ DoHConfig(boolean z, int i, Set set, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 10 : i, (i2 & 4) != 0 ? e : set);
    }
}
