package io.cloudx.sdk.adapter;

import androidx.annotation.RestrictTo;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdViewSize.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bg\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "", "w", "", "getW", "()I", "h", "getH", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface CloudXAdViewSize {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.a;

    @NotNull
    static CloudXAdViewSize getMREC() {
        return INSTANCE.getMREC();
    }

    @NotNull
    static CloudXAdViewSize getStandard() {
        return INSTANCE.getStandard();
    }

    int getH();

    int getW();

    /* JADX INFO: compiled from: CloudXAdViewSize.kt */
    @Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0012\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u000e\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/adapter/CloudXAdViewSize$Companion;", "", "<init>", "()V", "", "w", "h", "", MediationMetaData.KEY_NAME, "io/cloudx/sdk/adapter/CloudXAdViewSize$Companion$of$1", "a", "(IILjava/lang/String;)Lio/cloudx/sdk/adapter/CloudXAdViewSize$Companion$of$1;", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "b", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "getStandard", "()Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "getStandard$annotations", "Standard", "c", "getMREC", "getMREC$annotations", "MREC", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdViewSize Standard;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final CloudXAdViewSize MREC;

        static {
            Companion companion = new Companion();
            a = companion;
            Standard = companion.a(Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50, "Standard");
            MREC = companion.a(300, 250, "MREC");
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [io.cloudx.sdk.adapter.CloudXAdViewSize$Companion$of$1] */
        public final CloudXAdViewSize$Companion$of$1 a(final int w, final int h, final String name) {
            return new CloudXAdViewSize(w, h, name) { // from class: io.cloudx.sdk.adapter.CloudXAdViewSize$Companion$of$1

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final int w;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                public final int h;
                public final /* synthetic */ String c;

                {
                    this.c = name;
                    this.w = w;
                    this.h = h;
                }

                @Override // io.cloudx.sdk.adapter.CloudXAdViewSize
                public int getH() {
                    return this.h;
                }

                @Override // io.cloudx.sdk.adapter.CloudXAdViewSize
                public int getW() {
                    return this.w;
                }

                /* JADX INFO: renamed from: toString, reason: from getter */
                public String getC() {
                    return this.c;
                }
            };
        }

        @NotNull
        public final CloudXAdViewSize getMREC() {
            return MREC;
        }

        @NotNull
        public final CloudXAdViewSize getStandard() {
            return Standard;
        }

        @JvmStatic
        public static /* synthetic */ void getMREC$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getStandard$annotations() {
        }
    }
}
