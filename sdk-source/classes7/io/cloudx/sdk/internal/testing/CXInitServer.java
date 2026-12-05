package io.cloudx.sdk.internal.testing;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CXDebugConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Deprecated(message = "Internal use only. Do not use.")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXInitServer;", "", "", "url", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Production", "Development", "Staging", "Custom", "Lio/cloudx/sdk/internal/testing/CXInitServer$Custom;", "Lio/cloudx/sdk/internal/testing/CXInitServer$Development;", "Lio/cloudx/sdk/internal/testing/CXInitServer$Production;", "Lio/cloudx/sdk/internal/testing/CXInitServer$Staging;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@CXInternalTestingApi
public abstract class CXInitServer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: compiled from: CXDebugConfig.kt */
    @Deprecated(message = "Internal use only. Do not use.")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXInitServer$Custom;", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "url", "", "<init>", "(Ljava/lang/String;)V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Custom extends CXInitServer {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(@NotNull String url) {
            super(url, null);
            Intrinsics.checkNotNullParameter(url, "url");
        }
    }

    /* JADX INFO: compiled from: CXDebugConfig.kt */
    @Deprecated(message = "Internal use only. Do not use.")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXInitServer$Development;", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Development extends CXInitServer {

        @NotNull
        public static final Development INSTANCE = new Development();

        public Development() {
            super("https://provisioning-dev.cloudx.io/sdk", null);
        }
    }

    /* JADX INFO: compiled from: CXDebugConfig.kt */
    @Deprecated(message = "Internal use only. Do not use.")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXInitServer$Production;", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Production extends CXInitServer {

        @NotNull
        public static final Production INSTANCE = new Production();

        public Production() {
            super("https://pro.cloudx.io/sdk", null);
        }
    }

    /* JADX INFO: compiled from: CXDebugConfig.kt */
    @Deprecated(message = "Internal use only. Do not use.")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/cloudx/sdk/internal/testing/CXInitServer$Staging;", "Lio/cloudx/sdk/internal/testing/CXInitServer;", "<init>", "()V", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Staging extends CXInitServer {

        @NotNull
        public static final Staging INSTANCE = new Staging();

        public Staging() {
            super("https://provisioning-stage.cloudx.io/sdk", null);
        }
    }

    public /* synthetic */ CXInitServer(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public CXInitServer(String str) {
        this.url = str;
    }
}
