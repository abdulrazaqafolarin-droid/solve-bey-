package io.cloudx.sdk.internal;

import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.Constants;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/AdType;", "", "", MediationMetaData.KEY_NAME, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Interstitial", "Rewarded", "Native", "Banner", "Lio/cloudx/sdk/internal/AdType$Banner;", "Lio/cloudx/sdk/internal/AdType$Interstitial;", "Lio/cloudx/sdk/internal/AdType$Native;", "Lio/cloudx/sdk/internal/AdType$Rewarded;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AdType {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: compiled from: AdType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\f\rB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Banner;", "Lio/cloudx/sdk/internal/AdType;", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "size", "", MediationMetaData.KEY_NAME, "<init>", "(Lio/cloudx/sdk/adapter/CloudXAdViewSize;Ljava/lang/String;)V", "b", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "getSize", "()Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "Standard", "MREC", "Lio/cloudx/sdk/internal/AdType$Banner$MREC;", "Lio/cloudx/sdk/internal/AdType$Banner$Standard;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Banner extends AdType {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final CloudXAdViewSize size;

        /* JADX INFO: compiled from: AdType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Banner$MREC;", "Lio/cloudx/sdk/internal/AdType$Banner;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class MREC extends Banner {

            @NotNull
            public static final MREC INSTANCE = new MREC();

            public MREC() {
                super(CloudXAdViewSize.INSTANCE.getMREC(), "mrec", null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof MREC);
            }

            public int hashCode() {
                return 2120260590;
            }

            @NotNull
            public String toString() {
                return "MREC";
            }
        }

        /* JADX INFO: compiled from: AdType.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Banner$Standard;", "Lio/cloudx/sdk/internal/AdType$Banner;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Standard extends Banner {

            @NotNull
            public static final Standard INSTANCE = new Standard();

            public Standard() {
                super(CloudXAdViewSize.INSTANCE.getStandard(), "banner", null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof Standard);
            }

            public int hashCode() {
                return -1947962296;
            }

            @NotNull
            public String toString() {
                return "Standard";
            }
        }

        public /* synthetic */ Banner(CloudXAdViewSize cloudXAdViewSize, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(cloudXAdViewSize, str);
        }

        @NotNull
        public final CloudXAdViewSize getSize() {
            return this.size;
        }

        public Banner(CloudXAdViewSize cloudXAdViewSize, String str) {
            super(str, null);
            this.size = cloudXAdViewSize;
        }
    }

    /* JADX INFO: compiled from: AdType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Interstitial;", "Lio/cloudx/sdk/internal/AdType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Interstitial extends AdType {

        @NotNull
        public static final Interstitial INSTANCE = new Interstitial();

        public Interstitial() {
            super(Constants.PLACEMENT_TYPE_INTERSTITIAL, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Interstitial);
        }

        public int hashCode() {
            return -1965061405;
        }

        @NotNull
        public String toString() {
            return "Interstitial";
        }
    }

    /* JADX INFO: compiled from: AdType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Native;", "Lio/cloudx/sdk/internal/AdType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Native extends AdType {

        @NotNull
        public static final Native INSTANCE = new Native();

        public Native() {
            super("native", null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Native);
        }

        public int hashCode() {
            return -737326834;
        }

        @NotNull
        public String toString() {
            return "Native";
        }
    }

    /* JADX INFO: compiled from: AdType.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/internal/AdType$Rewarded;", "Lio/cloudx/sdk/internal/AdType;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rewarded extends AdType {

        @NotNull
        public static final Rewarded INSTANCE = new Rewarded();

        public Rewarded() {
            super(Constants.PLACEMENT_TYPE_REWARDED, null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Rewarded);
        }

        public int hashCode() {
            return 2108220229;
        }

        @NotNull
        public String toString() {
            return "Rewarded";
        }
    }

    public /* synthetic */ AdType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public AdType(String str) {
        this.name = str;
    }
}
