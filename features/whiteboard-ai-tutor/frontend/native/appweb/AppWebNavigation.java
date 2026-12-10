package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebNavigation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation;", "", "<init>", "()V", "", "url", "", "isMainFrame", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "forNavigation", "(Ljava/lang/String;Z)Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "forNewWindow", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "forDownload", "", "a", "Ljava/util/Set;", "SYSTEM_SCHEMES", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "WEB_SCHEMES", "c", "INLINE_SCHEMES", "Decision", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebNavigation {

    @NotNull
    public static final AppWebNavigation INSTANCE = new AppWebNavigation();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> SYSTEM_SCHEMES = SetsKt.setOf(new String[]{"mailto", "tel", "sms", "market"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> WEB_SCHEMES = SetsKt.setOf(new String[]{"http", "https"});

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> INLINE_SCHEMES = SetsKt.setOf(new String[]{"about", DataSchemeDataSource.SCHEME_DATA, "blob"});

    /* JADX INFO: compiled from: AppWebNavigation.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "", "<init>", "()V", "Allow", "OpenInApp", "OpenExternal", "Block", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$Allow;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$Block;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenExternal;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenInApp;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Decision {

        /* JADX INFO: compiled from: AppWebNavigation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$Allow;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Allow extends Decision {

            @NotNull
            public static final Allow INSTANCE = new Allow();

            public Allow() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebNavigation.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$Block;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Block extends Decision {

            @NotNull
            public static final Block INSTANCE = new Block();

            public Block() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebNavigation.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenExternal;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenExternal;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenExternal extends Decision {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenExternal(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public static /* synthetic */ OpenExternal copy$default(OpenExternal openExternal, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openExternal.url;
                }
                return openExternal.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenExternal copy(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenExternal(url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenExternal) && Intrinsics.areEqual(this.url, ((OpenExternal) other).url);
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenExternal(url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebNavigation.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenInApp;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebNavigation$Decision$OpenInApp;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenInApp extends Decision {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenInApp(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public static /* synthetic */ OpenInApp copy$default(OpenInApp openInApp, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openInApp.url;
                }
                return openInApp.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenInApp copy(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenInApp(url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenInApp) && Intrinsics.areEqual(this.url, ((OpenInApp) other).url);
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenInApp(url=" + this.url + ")";
            }
        }

        public /* synthetic */ Decision(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Decision() {
        }
    }

    @NotNull
    public final Decision forDownload(@Nullable String url) {
        String string = url != null ? StringsKt.trim(url).toString() : null;
        if (string == null) {
            string = "";
        }
        return CollectionsKt.contains(WEB_SCHEMES, AppWebUrls.INSTANCE.scheme(string)) ? new Decision.OpenExternal(string) : Decision.Block.INSTANCE;
    }

    @NotNull
    public final Decision forNavigation(@Nullable String url, boolean isMainFrame) {
        Decision.OpenExternal openExternal;
        String string = url != null ? StringsKt.trim(url).toString() : null;
        if (string == null) {
            string = "";
        }
        AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
        String strScheme = appWebUrls.scheme(string);
        if (strScheme == null) {
            return Decision.Block.INSTANCE;
        }
        if (INLINE_SCHEMES.contains(strScheme)) {
            return isMainFrame ? Decision.Block.INSTANCE : Decision.Allow.INSTANCE;
        }
        if (appWebUrls.isTrustedHttpsUrl(string)) {
            return Decision.Allow.INSTANCE;
        }
        if (WEB_SCHEMES.contains(strScheme)) {
            if (!isMainFrame) {
                return Decision.Allow.INSTANCE;
            }
            openExternal = new Decision.OpenExternal(string);
        } else {
            if (!SYSTEM_SCHEMES.contains(strScheme) || !isMainFrame) {
                return Decision.Block.INSTANCE;
            }
            openExternal = new Decision.OpenExternal(string);
        }
        return openExternal;
    }

    @NotNull
    public final Decision forNewWindow(@Nullable String url) {
        String string = url != null ? StringsKt.trim(url).toString() : null;
        if (string == null) {
            string = "";
        }
        AppWebUrls appWebUrls = AppWebUrls.INSTANCE;
        if (appWebUrls.isTrustedHttpsUrl(string)) {
            return new Decision.OpenInApp(appWebUrls.withAppContainer(string));
        }
        return CollectionsKt.contains(WEB_SCHEMES, appWebUrls.scheme(string)) ? new Decision.OpenExternal(string) : Decision.Block.INSTANCE;
    }
}
