package io.cloudx.sdk;

import com.unity3d.ads.metadata.MediationMetaData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdFormat.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/CloudXAdFormat;", "", MediationMetaData.KEY_NAME, "", "getName", "()Ljava/lang/String;", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXAdFormat {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @NotNull
    static CloudXAdFormat getBANNER() {
        return INSTANCE.getBANNER();
    }

    @NotNull
    static CloudXAdFormat getINTERSTITIAL() {
        return INSTANCE.getINTERSTITIAL();
    }

    @NotNull
    static CloudXAdFormat getMREC() {
        return INSTANCE.getMREC();
    }

    @NotNull
    static CloudXAdFormat getNATIVE() {
        return INSTANCE.getNATIVE();
    }

    @NotNull
    static CloudXAdFormat getREWARDED() {
        return INSTANCE.getREWARDED();
    }

    @NotNull
    String getName();

    /* JADX INFO: compiled from: CloudXAdFormat.kt */
    @Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017*\u0001\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\rR \u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0015\u0010\rR \u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u000b\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\rR \u0010\u001f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u000b\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\r¨\u0006 "}, d2 = {"Lio/cloudx/sdk/CloudXAdFormat$Companion;", "", "<init>", "()V", "", MediationMetaData.KEY_NAME, "io/cloudx/sdk/CloudXAdFormat$Companion$of$1", "a", "(Ljava/lang/String;)Lio/cloudx/sdk/CloudXAdFormat$Companion$of$1;", "Lio/cloudx/sdk/CloudXAdFormat;", "b", "Lio/cloudx/sdk/CloudXAdFormat;", "getBANNER", "()Lio/cloudx/sdk/CloudXAdFormat;", "getBANNER$annotations", "BANNER", "c", "getMREC", "getMREC$annotations", "MREC", "d", "getINTERSTITIAL", "getINTERSTITIAL$annotations", "INTERSTITIAL", "e", "getREWARDED", "getREWARDED$annotations", "REWARDED", "f", "getNATIVE", "getNATIVE$annotations", "NATIVE", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdFormat BANNER;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdFormat MREC;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdFormat INTERSTITIAL;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdFormat REWARDED;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdFormat NATIVE;

        static {
            Companion companion = new Companion();
            a = companion;
            BANNER = companion.a("BANNER");
            MREC = companion.a("MREC");
            INTERSTITIAL = companion.a("INTERSTITIAL");
            REWARDED = companion.a("REWARDED");
            NATIVE = companion.a("NATIVE");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.CloudXAdFormat$Companion$of$1] */
        public final CloudXAdFormat$Companion$of$1 a(final String name) {
            return new CloudXAdFormat(name) { // from class: io.cloudx.sdk.CloudXAdFormat$Companion$of$1

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final String name;
                public final /* synthetic */ String b;

                {
                    this.b = name;
                    this.name = name;
                }

                @Override // io.cloudx.sdk.CloudXAdFormat
                public String getName() {
                    return this.name;
                }

                /* JADX INFO: renamed from: toString, reason: from getter */
                public String getB() {
                    return this.b;
                }
            };
        }

        @NotNull
        public final CloudXAdFormat getBANNER() {
            return BANNER;
        }

        @NotNull
        public final CloudXAdFormat getINTERSTITIAL() {
            return INTERSTITIAL;
        }

        @NotNull
        public final CloudXAdFormat getMREC() {
            return MREC;
        }

        @NotNull
        public final CloudXAdFormat getNATIVE() {
            return NATIVE;
        }

        @NotNull
        public final CloudXAdFormat getREWARDED() {
            return REWARDED;
        }

        @JvmStatic
        public static /* synthetic */ void getBANNER$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getINTERSTITIAL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMREC$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getNATIVE$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getREWARDED$annotations() {
        }
    }
}
