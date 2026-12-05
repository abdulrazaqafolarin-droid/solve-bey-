package io.cloudx.sdk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXInitializationConfiguration.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \r2\u00020\u0001:\u0002\u000e\rB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/CloudXInitializationConfiguration;", "", "", "appKey", "pluginVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "getAppKey", "()Ljava/lang/String;", "b", "getPluginVersion", "Companion", "Builder", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXInitializationConfiguration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final String pluginVersion;

    /* JADX INFO: compiled from: CloudXInitializationConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/CloudXInitializationConfiguration$Builder;", "", "", "appKey", "<init>", "(Ljava/lang/String;)V", "pluginVersion", "setPluginVersion", "(Ljava/lang/String;)Lio/cloudx/sdk/CloudXInitializationConfiguration$Builder;", "Lio/cloudx/sdk/CloudXInitializationConfiguration;", "build", "()Lio/cloudx/sdk/CloudXInitializationConfiguration;", "a", "Ljava/lang/String;", "b", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCloudXInitializationConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudXInitializationConfiguration.kt\nio/cloudx/sdk/CloudXInitializationConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String appKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public String pluginVersion;

        public Builder(@NotNull String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.appKey = appKey;
        }

        @NotNull
        public final CloudXInitializationConfiguration build() {
            return new CloudXInitializationConfiguration(this.appKey, this.pluginVersion, null);
        }

        @NotNull
        public final Builder setPluginVersion(@NotNull String pluginVersion) {
            Intrinsics.checkNotNullParameter(pluginVersion, "pluginVersion");
            this.pluginVersion = pluginVersion;
            return this;
        }
    }

    /* JADX INFO: compiled from: CloudXInitializationConfiguration.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/CloudXInitializationConfiguration$Companion;", "", "<init>", "()V", "builder", "Lio/cloudx/sdk/CloudXInitializationConfiguration$Builder;", "appKey", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            return new Builder(appKey);
        }

        public Companion() {
        }
    }

    public /* synthetic */ CloudXInitializationConfiguration(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull String str) {
        return INSTANCE.builder(str);
    }

    @NotNull
    public final String getAppKey() {
        return this.appKey;
    }

    @Nullable
    public final String getPluginVersion() {
        return this.pluginVersion;
    }

    public CloudXInitializationConfiguration(String str, String str2) {
        this.appKey = str;
        this.pluginVersion = str2;
    }
}
