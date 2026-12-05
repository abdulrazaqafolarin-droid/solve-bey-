package io.cloudx.sdk.internal;

import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.BuildConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdNetwork.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \n2\u00020\u0001:\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\b\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork;", "", "", "networkName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getNetworkName", "()Ljava/lang/String;", "Companion", "CloudX", "InMobi", "Magnite", "Meta", "Mintegral", "UnityAds", BuildConfig.OMSDK_PARTNER_NAME, "Unknown", "Lio/cloudx/sdk/internal/AdNetwork$CloudX;", "Lio/cloudx/sdk/internal/AdNetwork$InMobi;", "Lio/cloudx/sdk/internal/AdNetwork$Magnite;", "Lio/cloudx/sdk/internal/AdNetwork$Meta;", "Lio/cloudx/sdk/internal/AdNetwork$Mintegral;", "Lio/cloudx/sdk/internal/AdNetwork$UnityAds;", "Lio/cloudx/sdk/internal/AdNetwork$Unknown;", "Lio/cloudx/sdk/internal/AdNetwork$Vungle;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AdNetwork {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<List<AdNetwork>> b = LazyKt.lazy(new Function0() { // from class: io.cloudx.sdk.internal.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AdNetwork.b();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String networkName;

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$CloudX;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CloudX extends AdNetwork {

        @NotNull
        public static final CloudX INSTANCE = new CloudX();

        public CloudX() {
            super("CloudX", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof CloudX);
        }

        public int hashCode() {
            return -1775075808;
        }

        @NotNull
        public String toString() {
            return "CloudX";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Companion;", "", "<init>", "()V", "entries", "", "Lio/cloudx/sdk/internal/AdNetwork;", "getEntries", "()Ljava/util/List;", "entries$delegate", "Lkotlin/Lazy;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<AdNetwork> getEntries() {
            return (List) AdNetwork.b.getValue();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$InMobi;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InMobi extends AdNetwork {

        @NotNull
        public static final InMobi INSTANCE = new InMobi();

        public InMobi() {
            super("InMobi", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof InMobi);
        }

        public int hashCode() {
            return -1602472565;
        }

        @NotNull
        public String toString() {
            return "InMobi";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Magnite;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Magnite extends AdNetwork {

        @NotNull
        public static final Magnite INSTANCE = new Magnite();

        public Magnite() {
            super("Magnite", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Magnite);
        }

        public int hashCode() {
            return 769815426;
        }

        @NotNull
        public String toString() {
            return "Magnite";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Meta;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Meta extends AdNetwork {

        @NotNull
        public static final Meta INSTANCE = new Meta();

        public Meta() {
            super("Meta", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Meta);
        }

        public int hashCode() {
            return -113287518;
        }

        @NotNull
        public String toString() {
            return "Meta";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Mintegral;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Mintegral extends AdNetwork {

        @NotNull
        public static final Mintegral INSTANCE = new Mintegral();

        public Mintegral() {
            super("Mintegral", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Mintegral);
        }

        public int hashCode() {
            return -93869412;
        }

        @NotNull
        public String toString() {
            return "Mintegral";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$UnityAds;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class UnityAds extends AdNetwork {

        @NotNull
        public static final UnityAds INSTANCE = new UnityAds();

        public UnityAds() {
            super("Unity Ads", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof UnityAds);
        }

        public int hashCode() {
            return -2132071656;
        }

        @NotNull
        public String toString() {
            return "UnityAds";
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Unknown;", "Lio/cloudx/sdk/internal/AdNetwork;", "", MediationMetaData.KEY_NAME, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/AdNetwork$Unknown;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "Ljava/lang/String;", "getName", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unknown extends AdNetwork {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(@NotNull String name) {
            super(name, null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static /* synthetic */ Unknown copy$default(Unknown unknown, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = unknown.name;
            }
            return unknown.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Unknown copy(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Unknown(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Unknown) && Intrinsics.areEqual(this.name, ((Unknown) other).name);
        }

        @NotNull
        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "Unknown(name=" + this.name + ')';
        }
    }

    /* JADX INFO: compiled from: AdNetwork.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdNetwork$Vungle;", "Lio/cloudx/sdk/internal/AdNetwork;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Vungle extends AdNetwork {

        @NotNull
        public static final Vungle INSTANCE = new Vungle();

        public Vungle() {
            super(BuildConfig.OMSDK_PARTNER_NAME, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Vungle);
        }

        public int hashCode() {
            return -1222853234;
        }

        @NotNull
        public String toString() {
            return BuildConfig.OMSDK_PARTNER_NAME;
        }
    }

    public /* synthetic */ AdNetwork(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public static final List b() {
        return CollectionsKt.listOf((Object[]) new AdNetwork[]{CloudX.INSTANCE, InMobi.INSTANCE, Magnite.INSTANCE, Meta.INSTANCE, Mintegral.INSTANCE, UnityAds.INSTANCE, Vungle.INSTANCE});
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    public AdNetwork(String str) {
        this.networkName = str;
    }
}
