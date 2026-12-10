package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebUrls.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001LB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0011J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u000eJ'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001a\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001f\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b$\u0010%J)\u0010(\u001a\u0004\u0018\u00010\u00062\b\u0010&\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u000f¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\u001b\u0010/\u001a\u0004\u0018\u00010,2\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u0006012\u0006\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u000eJ%\u00107\u001a\u00020\u00062\u0006\u00100\u001a\u00020,2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000601H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002092\u0006\u00100\u001a\u00020,H\u0002¢\u0006\u0004\b:\u0010;R\u0014\u0010<\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010>\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u0010=R\u0014\u0010?\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010=R\u0014\u0010@\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010=R\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u0010=R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u0010=R\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u0010=R\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010=R\u0014\u0010E\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010=R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010J¨\u0006M"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "environment", "", "h5Origin", "(Lcom/mathsolvenow/panda/app/util/NetEnvironment;)Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "pageUrl", "(Lcom/mathsolvenow/panda/app/util/NetEnvironment;Ljava/lang/String;)Ljava/lang/String;", "url", "scheme", "(Ljava/lang/String;)Ljava/lang/String;", "", "isTrustedHttpsUrl", "(Ljava/lang/String;)Z", TtmlNode.ATTR_TTS_ORIGIN, "isSameOrigin", "(Ljava/lang/String;Ljava/lang/String;)Z", "isDebugTestPage", "host", "isTrustedHost", "withAppContainer", "embeddedInTab", "requiresAppData", "withAppPresentation", "(Ljava/lang/String;ZZ)Ljava/lang/String;", "tutor", "writingTab", "webOwnsTopInset", "(Ljava/lang/String;Ljava/lang/String;ZZ)Z", "darkTheme", "", "safeAreaTop", "withAppAppearance", "(Ljava/lang/String;ZFZ)Ljava/lang/String;", "currentUrl", "gainedMembership", "paymentResumeUrl", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;", "restorableUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;", "parse$Solvely_v3_0_6_11_27_00_41_release", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;", "parse", "parsed", "", "c", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;)Ljava/util/List;", "param", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "params", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;Ljava/util/List;)Ljava/lang/String;", "", "a", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;)I", "H5_ORIGIN_PROD", "Ljava/lang/String;", "H5_ORIGIN_DEV", "TRUSTED_SITE", "APP_CONTAINER_PARAM", "APP_CONTAINER_ANDROID", "APP_PRESENTATION_PARAM", "APP_BOOTSTRAP_PARAM", "DEBUG_TEST_PAGE_PATH", "DEBUG_TEST_PAGE_ASSET", "", "Ljava/util/Set;", "WRITING_TOOL_PATHS", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "URL_PATTERN", "ParsedUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebUrls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebUrls.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebUrls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n1#2:205\n774#3:206\n865#3,2:207\n774#3:209\n865#3,2:210\n774#3:212\n865#3,2:213\n774#3:215\n865#3,2:216\n774#3:218\n865#3,2:219\n774#3:221\n865#3,2:222\n*S KotlinDebug\n*F\n+ 1 AppWebUrls.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebUrls\n*L\n104#1:206\n104#1:207,2\n113#1:209\n113#1:210,2\n127#1:212\n127#1:213,2\n144#1:215\n144#1:216,2\n146#1:218\n146#1:219,2\n183#1:221\n183#1:222,2\n*E\n"})
public final class AppWebUrls {

    @NotNull
    public static final String APP_BOOTSTRAP_PARAM = "app_bootstrap";

    @NotNull
    public static final String APP_CONTAINER_ANDROID = "android_app";

    @NotNull
    public static final String APP_CONTAINER_PARAM = "app_container";

    @NotNull
    public static final String APP_PRESENTATION_PARAM = "app_presentation";

    @NotNull
    public static final String DEBUG_TEST_PAGE_ASSET = "appweb/injection_test.html";

    @NotNull
    public static final String DEBUG_TEST_PAGE_PATH = "__app_web_test__/injection.html";

    @NotNull
    public static final String H5_ORIGIN_DEV = "https://dev.solvely.ai";

    @NotNull
    public static final String H5_ORIGIN_PROD = "https://solvely.ai";

    @NotNull
    public static final String TRUSTED_SITE = "solvely.ai";

    @NotNull
    public static final AppWebUrls INSTANCE = new AppWebUrls();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> WRITING_TOOL_PATHS = SetsKt.setOf(new String[]{"/home/ai-humanizer", "/home/ai-detector", "/home/ai-paraphraser", "/home/plagiarism-checker"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex URL_PATTERN = new Regex("^([a-zA-Z][a-zA-Z0-9+.\\-]*):(?://([^/?#]*))?([^?#]*)(?:\\?([^#]*))?(?:#(.*))?$");

    /* JADX INFO: compiled from: AppWebUrls.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ^\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0012J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b-\u0010\u000e¨\u0006."}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;", "", "", "scheme", "authority", "host", "", "port", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, MBridgeConstans.DYNAMIC_VIEW_WX_QUERY, "fragment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebUrls$ParsedUrl;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getScheme", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAuthority", "c", "getHost", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getPort", "e", "getPath", "f", "getQuery", "g", "getFragment", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParsedUrl {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String scheme;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String authority;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String host;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final int port;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String path;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String query;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String fragment;

        public ParsedUrl(@NotNull String str, @Nullable String str2, @Nullable String str3, int i, @NotNull String str4, @Nullable String str5, @Nullable String str6) {
            Intrinsics.checkNotNullParameter(str, "scheme");
            Intrinsics.checkNotNullParameter(str4, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            this.scheme = str;
            this.authority = str2;
            this.host = str3;
            this.port = i;
            this.path = str4;
            this.query = str5;
            this.fragment = str6;
        }

        public static /* synthetic */ ParsedUrl copy$default(ParsedUrl parsedUrl, String str, String str2, String str3, int i, String str4, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = parsedUrl.scheme;
            }
            if ((i2 & 2) != 0) {
                str2 = parsedUrl.authority;
            }
            String str7 = str2;
            if ((i2 & 4) != 0) {
                str3 = parsedUrl.host;
            }
            String str8 = str3;
            if ((i2 & 8) != 0) {
                i = parsedUrl.port;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str4 = parsedUrl.path;
            }
            String str9 = str4;
            if ((i2 & 32) != 0) {
                str5 = parsedUrl.query;
            }
            String str10 = str5;
            if ((i2 & 64) != 0) {
                str6 = parsedUrl.fragment;
            }
            return parsedUrl.copy(str, str7, str8, i3, str9, str10, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScheme() {
            return this.scheme;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAuthority() {
            return this.authority;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getQuery() {
            return this.query;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getFragment() {
            return this.fragment;
        }

        @NotNull
        public final ParsedUrl copy(@NotNull String scheme, @Nullable String authority, @Nullable String host, int port, @NotNull String path, @Nullable String query, @Nullable String fragment) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            return new ParsedUrl(scheme, authority, host, port, path, query, fragment);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedUrl)) {
                return false;
            }
            ParsedUrl parsedUrl = (ParsedUrl) other;
            return Intrinsics.areEqual(this.scheme, parsedUrl.scheme) && Intrinsics.areEqual(this.authority, parsedUrl.authority) && Intrinsics.areEqual(this.host, parsedUrl.host) && this.port == parsedUrl.port && Intrinsics.areEqual(this.path, parsedUrl.path) && Intrinsics.areEqual(this.query, parsedUrl.query) && Intrinsics.areEqual(this.fragment, parsedUrl.fragment);
        }

        @Nullable
        public final String getAuthority() {
            return this.authority;
        }

        @Nullable
        public final String getFragment() {
            return this.fragment;
        }

        @Nullable
        public final String getHost() {
            return this.host;
        }

        @NotNull
        public final String getPath() {
            return this.path;
        }

        public final int getPort() {
            return this.port;
        }

        @Nullable
        public final String getQuery() {
            return this.query;
        }

        @NotNull
        public final String getScheme() {
            return this.scheme;
        }

        public int hashCode() {
            int iHashCode = this.scheme.hashCode() * 31;
            String str = this.authority;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.host;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.port)) * 31) + this.path.hashCode()) * 31;
            String str3 = this.query;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.fragment;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ParsedUrl(scheme=" + this.scheme + ", authority=" + this.authority + ", host=" + this.host + ", port=" + this.port + ", path=" + this.path + ", query=" + this.query + ", fragment=" + this.fragment + ")";
        }
    }

    /* JADX INFO: compiled from: AppWebUrls.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetEnvironment.values().length];
            try {
                iArr[NetEnvironment.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetEnvironment.RELEASE_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetEnvironment.RELEASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ String withAppPresentation$default(AppWebUrls appWebUrls, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        return appWebUrls.withAppPresentation(str, z, z2);
    }

    public final int a(ParsedUrl parsed) {
        if (parsed.getPort() != -1) {
            return parsed.getPort();
        }
        if (Intrinsics.areEqual(parsed.getScheme(), "https")) {
            return 443;
        }
        return Intrinsics.areEqual(parsed.getScheme(), "http") ? 80 : -1;
    }

    public final String b(String param) {
        Object obj;
        String strSubstringBefore$default = StringsKt.substringBefore$default(param, '=', (String) null, 2, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(URLDecoder.decode(strSubstringBefore$default, C.UTF8_NAME));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = strSubstringBefore$default;
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    public final List<String> c(ParsedUrl parsed) {
        String query = parsed.getQuery();
        if (query == null) {
            query = "";
        }
        List listSplit$default = StringsKt.split$default(query, new char[]{'&'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String d(ParsedUrl parsed, List<String> params) {
        String str;
        String strJoinToString$default = params.isEmpty() ? "" : CollectionsKt.joinToString$default(params, "&", "?", (CharSequence) null, 0, (CharSequence) null, (Function1) null, 60, (Object) null);
        String fragment = parsed.getFragment();
        if (fragment != null) {
            str = "#" + fragment;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        String scheme = parsed.getScheme();
        String authority = parsed.getAuthority();
        return scheme + "://" + (authority != null ? authority : "") + parsed.getPath() + strJoinToString$default + str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String h5Origin(@NotNull NetEnvironment environment) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(environment, "environment");
        int i = WhenMappings.$EnumSwitchMapping$0[environment.ordinal()];
        if (i == 1) {
            return H5_ORIGIN_DEV;
        }
        if (i == 2 || i == 3) {
            return H5_ORIGIN_PROD;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean isDebugTestPage(@Nullable String url, @NotNull String origin) {
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        if (isSameOrigin(url, origin)) {
            ParsedUrl parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(url);
            if (Intrinsics.areEqual(parsedUrl != null ? parsedUrl.getPath() : null, "/__app_web_test__/injection.html")) {
                return true;
            }
        }
        return false;
    }

    public final boolean isSameOrigin(@Nullable String url, @NotNull String origin) {
        ParsedUrl parsedUrl;
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        ParsedUrl parsedUrl2 = parse$Solvely_v3_0_6_11_27_00_41_release(url);
        return (parsedUrl2 == null || (parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(origin)) == null || parsedUrl2.getHost() == null || parsedUrl.getHost() == null || !Intrinsics.areEqual(parsedUrl2.getScheme(), parsedUrl.getScheme()) || !Intrinsics.areEqual(parsedUrl2.getHost(), parsedUrl.getHost()) || a(parsedUrl2) != a(parsedUrl)) ? false : true;
    }

    public final boolean isTrustedHost(@Nullable String host) {
        String strTrimEnd;
        if (host != null) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = host.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null && (strTrimEnd = StringsKt.trimEnd(lowerCase, new char[]{'.'})) != null) {
                return Intrinsics.areEqual(strTrimEnd, TRUSTED_SITE) || StringsKt.endsWith$default(strTrimEnd, ".solvely.ai", false, 2, (Object) null);
            }
        }
        return false;
    }

    public final boolean isTrustedHttpsUrl(@Nullable String url) {
        ParsedUrl parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(url);
        return parsedUrl != null && Intrinsics.areEqual(parsedUrl.getScheme(), "https") && isTrustedHost(parsedUrl.getHost());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String pageUrl(@NotNull NetEnvironment environment, @NotNull String path) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return h5Origin(environment) + "/" + StringsKt.trimStart(path, new char[]{'/'});
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e4 A[PHI: r7
  0x00e4: PHI (r7v3 int) = (r7v2 int), (r7v6 int) binds: [B:20:0x0052, B:49:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    @Nullable
    public final ParsedUrl parse$Solvely_v3_0_6_11_27_00_41_release(@Nullable String url) {
        String string;
        MatchResult matchResultMatchEntire;
        String strTrimEnd;
        String strSubstringAfter$default;
        String strSubstring;
        if (url != null && (string = StringsKt.trim(url).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null || (matchResultMatchEntire = URL_PATTERN.matchEntire(string)) == null) {
                return null;
            }
            String str = (String) matchResultMatchEntire.getGroupValues().get(1);
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            MatchGroup matchGroup = matchResultMatchEntire.getGroups().get(2);
            String value = matchGroup != null ? matchGroup.getValue() : null;
            int iIntValue = -1;
            if (value == null) {
                strTrimEnd = null;
            } else {
                if (StringsKt.contains$default(value, '\\', false, 2, (Object) null)) {
                    return null;
                }
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(value, '@', (String) null, 2, (Object) null);
                if (StringsKt.startsWith$default(strSubstringAfterLast$default, "[", false, 2, (Object) null)) {
                    int iIndexOf$default = StringsKt.indexOf$default(strSubstringAfterLast$default, ']', 0, false, 6, (Object) null);
                    if (iIndexOf$default < 0) {
                        return null;
                    }
                    int i = iIndexOf$default + 1;
                    strSubstring = strSubstringAfterLast$default.substring(0, i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = strSubstringAfterLast$default.substring(i);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    strSubstringAfter$default = StringsKt.removePrefix(strSubstring2, ":");
                } else {
                    String strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfterLast$default, ':', (String) null, 2, (Object) null);
                    strSubstringAfter$default = StringsKt.contains$default(strSubstringAfterLast$default, ':', false, 2, (Object) null) ? StringsKt.substringAfter$default(strSubstringAfterLast$default, ':', (String) null, 2, (Object) null) : "";
                    strSubstring = strSubstringBefore$default;
                }
                if (strSubstringAfter$default.length() > 0) {
                    Integer intOrNull = StringsKt.toIntOrNull(strSubstringAfter$default);
                    if (intOrNull != null) {
                        int iIntValue2 = intOrNull.intValue();
                        if (iIntValue2 < 0 || iIntValue2 >= 65536) {
                            intOrNull = null;
                        }
                        iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
                    }
                    return null;
                }
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase2 = strSubstring.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                strTrimEnd = StringsKt.trimEnd(lowerCase2, new char[]{'.'});
                if (strTrimEnd.length() <= 0) {
                    strTrimEnd = null;
                }
            }
            int i2 = iIntValue;
            String str2 = (String) matchResultMatchEntire.getGroupValues().get(3);
            MatchGroup matchGroup2 = matchResultMatchEntire.getGroups().get(4);
            String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
            MatchGroup matchGroup3 = matchResultMatchEntire.getGroups().get(5);
            return new ParsedUrl(lowerCase, value, strTrimEnd, i2, str2, value2, matchGroup3 != null ? matchGroup3.getValue() : null);
        }
        return null;
    }

    @Nullable
    public final String paymentResumeUrl(@Nullable String currentUrl, @NotNull String origin, boolean gainedMembership) {
        ParsedUrl parsedUrl;
        List<String> listPlus;
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        if (!isSameOrigin(currentUrl, origin) || (parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(currentUrl)) == null || !WRITING_TOOL_PATHS.contains(StringsKt.trimEnd(parsedUrl.getPath(), new char[]{'/'}))) {
            return null;
        }
        List<String> listC = c(parsedUrl);
        if (gainedMembership) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listC) {
                if (!Intrinsics.areEqual(INSTANCE.b((String) obj), "from")) {
                    arrayList.add(obj);
                }
            }
            listPlus = CollectionsKt.plus(arrayList, "from=resumed");
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listC) {
                if (!Intrinsics.areEqual((String) obj2, "from=resumed")) {
                    arrayList2.add(obj2);
                }
            }
            listPlus = arrayList2;
        }
        return d(parsedUrl, listPlus);
    }

    @NotNull
    public final String restorableUrl(@NotNull String url, @NotNull String origin) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        String strPaymentResumeUrl = paymentResumeUrl(url, origin, false);
        return strPaymentResumeUrl == null ? url : strPaymentResumeUrl;
    }

    @Nullable
    public final String scheme(@Nullable String url) {
        ParsedUrl parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(url);
        if (parsedUrl != null) {
            return parsedUrl.getScheme();
        }
        return null;
    }

    public final boolean webOwnsTopInset(@Nullable String url, @NotNull String origin, boolean tutor, boolean writingTab) {
        Intrinsics.checkNotNullParameter(origin, TtmlNode.ATTR_TTS_ORIGIN);
        return (tutor || writingTab) && isSameOrigin(url, origin);
    }

    @NotNull
    public final String withAppAppearance(@NotNull String url, boolean darkTheme, float safeAreaTop, boolean webOwnsTopInset) {
        ParsedUrl parsedUrl;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!isTrustedHttpsUrl(url) || (parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(url)) == null) {
            return url;
        }
        List<String> listC = c(parsedUrl);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!SetsKt.setOf(new String[]{"uiTheme", "safeAreaTop", "topInsetOwner"}).contains(INSTANCE.b((String) obj))) {
                arrayList.add(obj);
            }
        }
        Float fValueOf = Float.valueOf(safeAreaTop);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue < 0.0f) {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        return d(parsedUrl, CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(arrayList, "uiTheme=" + (darkTheme ? "dark" : "light")), "safeAreaTop=" + fFloatValue2), "topInsetOwner=" + (webOwnsTopInset ? "web" : "native")));
    }

    @NotNull
    public final String withAppContainer(@NotNull String url) {
        ParsedUrl parsedUrl;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!isTrustedHttpsUrl(url) || (parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(url)) == null) {
            return url;
        }
        if (parsedUrl.getAuthority() == null) {
            parsedUrl = null;
        }
        if (parsedUrl == null) {
            return url;
        }
        List<String> listC = c(parsedUrl);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!Intrinsics.areEqual(INSTANCE.b((String) obj), APP_CONTAINER_PARAM)) {
                arrayList.add(obj);
            }
        }
        return d(parsedUrl, CollectionsKt.plus(arrayList, "app_container=android_app"));
    }

    @NotNull
    public final String withAppPresentation(@NotNull String url, boolean embeddedInTab, boolean requiresAppData) {
        ParsedUrl parsedUrl;
        Intrinsics.checkNotNullParameter(url, "url");
        String strWithAppContainer = withAppContainer(url);
        if (!isTrustedHttpsUrl(strWithAppContainer) || (parsedUrl = parse$Solvely_v3_0_6_11_27_00_41_release(strWithAppContainer)) == null) {
            return strWithAppContainer;
        }
        List<String> listC = c(parsedUrl);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!SetsKt.setOf(new String[]{APP_PRESENTATION_PARAM, APP_BOOTSTRAP_PARAM}).contains(INSTANCE.b((String) obj))) {
                arrayList.add(obj);
            }
        }
        String str = embeddedInTab ? "tab" : AppWebPayload.PRESENTATION_PAGE;
        return d(parsedUrl, CollectionsKt.plus(CollectionsKt.plus(arrayList, "app_presentation=" + str), requiresAppData ? CollectionsKt.listOf("app_bootstrap=1") : CollectionsKt.emptyList()));
    }
}
