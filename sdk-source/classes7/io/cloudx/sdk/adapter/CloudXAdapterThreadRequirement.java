package io.cloudx.sdk.adapter;

import androidx.annotation.RestrictTo;
import com.unity3d.ads.metadata.MediationMetaData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdapterThreadRequirement.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bg\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdapterThreadRequirement {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @NotNull
    static CloudXAdapterThreadRequirement getANY() {
        return INSTANCE.getANY();
    }

    @NotNull
    static CloudXAdapterThreadRequirement getBACKGROUND() {
        return INSTANCE.getBACKGROUND();
    }

    @NotNull
    static CloudXAdapterThreadRequirement getMAIN() {
        return INSTANCE.getMAIN();
    }

    /* JADX INFO: compiled from: CloudXAdapterThreadRequirement.kt */
    @Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR \u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\f\u0010\rR \u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\rR \u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0015\u0010\r¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement$Companion;", "", "<init>", "()V", "", MediationMetaData.KEY_NAME, "io/cloudx/sdk/adapter/CloudXAdapterThreadRequirement$Companion$of$1", "a", "(Ljava/lang/String;)Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement$Companion$of$1;", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "b", "Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getMAIN", "()Lio/cloudx/sdk/adapter/CloudXAdapterThreadRequirement;", "getMAIN$annotations", "MAIN", "c", "getBACKGROUND", "getBACKGROUND$annotations", "BACKGROUND", "d", "getANY", "getANY$annotations", "ANY", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdapterThreadRequirement MAIN;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdapterThreadRequirement BACKGROUND;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdapterThreadRequirement ANY;

        static {
            Companion companion = new Companion();
            a = companion;
            MAIN = companion.a("MAIN");
            BACKGROUND = companion.a("BACKGROUND");
            ANY = companion.a("ANY");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement$Companion$of$1] */
        public final CloudXAdapterThreadRequirement$Companion$of$1 a(final String name) {
            return new CloudXAdapterThreadRequirement() { // from class: io.cloudx.sdk.adapter.CloudXAdapterThreadRequirement$Companion$of$1
                /* JADX INFO: renamed from: toString, reason: from getter */
                public String getA() {
                    return name;
                }
            };
        }

        @NotNull
        public final CloudXAdapterThreadRequirement getANY() {
            return ANY;
        }

        @NotNull
        public final CloudXAdapterThreadRequirement getBACKGROUND() {
            return BACKGROUND;
        }

        @NotNull
        public final CloudXAdapterThreadRequirement getMAIN() {
            return MAIN;
        }

        @JvmStatic
        public static /* synthetic */ void getANY$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getBACKGROUND$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMAIN$annotations() {
        }
    }
}
