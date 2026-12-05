package io.cloudx.sdk.internal.geo;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GeoInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\b\u0018\u0000 '2\u00020\u0001:\u0001'B9\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u001c\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJH\u0010\u0017\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0015R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u000f¨\u0006("}, d2 = {"Lio/cloudx/sdk/internal/geo/GeoInfo;", "", "", "", "processedGeoInfo", "rawGeoInfo", "hashedGeoIp", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)V", "", "isUSUser", "()Z", "isCaliforniaUser", "isEUUser", "getCountry", "()Ljava/lang/String;", "", "getLat", "()Ljava/lang/Float;", "getLon", "component1", "()Ljava/util/Map;", "component3", "copy", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;)Lio/cloudx/sdk/internal/geo/GeoInfo;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "getProcessedGeoInfo", "b", "c", "Ljava/lang/String;", "getHashedGeoIp", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GeoInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final GeoInfo d = new GeoInfo(MapsKt.emptyMap(), MapsKt.emptyMap(), null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> processedGeoInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> rawGeoInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String hashedGeoIp;

    /* JADX INFO: compiled from: GeoInfo.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/geo/GeoInfo$Companion;", "", "<init>", "()V", "EMPTY", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "getEMPTY", "()Lio/cloudx/sdk/internal/geo/GeoInfo;", "HEADER_KEY_LATITUDE", "", "HEADER_KEY_LONGITUDE", "HEADER_KEY_REGION", "HEADER_KEY_COUNTRY", "HEADER_KEY_GDPR_APPLIES", "REGION_CALIFORNIA", "COUNTRY_USA", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GeoInfo getEMPTY() {
            return GeoInfo.d;
        }

        public Companion() {
        }
    }

    public GeoInfo(@NotNull Map<String, String> processedGeoInfo, @NotNull Map<String, String> rawGeoInfo, @Nullable String str) {
        Intrinsics.checkNotNullParameter(processedGeoInfo, "processedGeoInfo");
        Intrinsics.checkNotNullParameter(rawGeoInfo, "rawGeoInfo");
        this.processedGeoInfo = processedGeoInfo;
        this.rawGeoInfo = rawGeoInfo;
        this.hashedGeoIp = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeoInfo copy$default(GeoInfo geoInfo, Map map, Map map2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            map = geoInfo.processedGeoInfo;
        }
        if ((i & 2) != 0) {
            map2 = geoInfo.rawGeoInfo;
        }
        if ((i & 4) != 0) {
            str = geoInfo.hashedGeoIp;
        }
        return geoInfo.copy(map, map2, str);
    }

    @NotNull
    public final Map<String, String> component1() {
        return this.processedGeoInfo;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHashedGeoIp() {
        return this.hashedGeoIp;
    }

    @NotNull
    public final GeoInfo copy(@NotNull Map<String, String> processedGeoInfo, @NotNull Map<String, String> rawGeoInfo, @Nullable String hashedGeoIp) {
        Intrinsics.checkNotNullParameter(processedGeoInfo, "processedGeoInfo");
        Intrinsics.checkNotNullParameter(rawGeoInfo, "rawGeoInfo");
        return new GeoInfo(processedGeoInfo, rawGeoInfo, hashedGeoIp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeoInfo)) {
            return false;
        }
        GeoInfo geoInfo = (GeoInfo) other;
        return Intrinsics.areEqual(this.processedGeoInfo, geoInfo.processedGeoInfo) && Intrinsics.areEqual(this.rawGeoInfo, geoInfo.rawGeoInfo) && Intrinsics.areEqual(this.hashedGeoIp, geoInfo.hashedGeoIp);
    }

    @Nullable
    public final String getCountry() {
        return this.rawGeoInfo.get("cloudfront-viewer-country-iso3");
    }

    @Nullable
    public final String getHashedGeoIp() {
        return this.hashedGeoIp;
    }

    @Nullable
    public final Float getLat() {
        String str = this.rawGeoInfo.get("cloudfront-viewer-latitude");
        if (str != null) {
            return StringsKt.toFloatOrNull(str);
        }
        return null;
    }

    @Nullable
    public final Float getLon() {
        String str = this.rawGeoInfo.get("cloudfront-viewer-longitude");
        if (str != null) {
            return StringsKt.toFloatOrNull(str);
        }
        return null;
    }

    @NotNull
    public final Map<String, String> getProcessedGeoInfo() {
        return this.processedGeoInfo;
    }

    public int hashCode() {
        int iHashCode = ((this.processedGeoInfo.hashCode() * 31) + this.rawGeoInfo.hashCode()) * 31;
        String str = this.hashedGeoIp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isCaliforniaUser() {
        return isUSUser() && StringsKt.equals(this.rawGeoInfo.get("cloudfront-viewer-country-region"), "CA", true);
    }

    public final boolean isEUUser() {
        return StringsKt.equals(this.rawGeoInfo.get("gdpr-applies"), "true", true);
    }

    public final boolean isUSUser() {
        return StringsKt.equals(this.rawGeoInfo.get("cloudfront-viewer-country-iso3"), "USA", true);
    }

    @NotNull
    public String toString() {
        return "GeoInfo(processedGeoInfo=" + this.processedGeoInfo + ", rawGeoInfo=" + this.rawGeoInfo + ", hashedGeoIp=" + this.hashedGeoIp + ')';
    }
}
