package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mathsolvenow.panda.ui.examprep.ExamPrepHostPolicy;
import com.mathsolvenow.panda.ui.examprep.ExamPrepRoute;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetHostPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003^_`B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\fJ#\u0010\u0011\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\fJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\fJ\u0017\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010&2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u00020\u00172\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0017¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u0010\u0012J\u001f\u00107\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u00106\u001a\u00020\u0017¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0017H\u0002¢\u0006\u0004\b=\u0010.J\u001d\u0010?\u001a\u0004\u0018\u00010\u0006*\u00020\u00172\u0006\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u0004\u0018\u00010A*\u00020\u00172\u0006\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u0010ER\u0014\u0010G\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010ER\u0014\u0010H\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u0010ER\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010MR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010MR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060P8\u0006¢\u0006\f\n\u0004\b:\u0010Q\u001a\u0004\bR\u0010SR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060P8\u0006¢\u0006\f\n\u0004\bU\u0010Q\u001a\u0004\bV\u0010SR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00060X8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\¨\u0006a"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/NetEnvironment;", "environment", "", "env", "(Lcom/mathsolvenow/panda/app/util/NetEnvironment;)Ljava/lang/String;", "url", "", "trustedPage", "(Ljava/lang/String;)Z", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "allowedAsset", "deckId", "entrance", "pageUrl", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "raw", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "parse", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "Lcom/google/gson/JsonObject;", "params", "", "paywallDeckId", "(Lcom/google/gson/JsonObject;)Ljava/lang/Long;", "https", RewardPlus.NAME, "safeFileName", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "call", "examPrepId", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "examPrepRoute", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "", "analyticsParams", "(Lcom/google/gson/JsonObject;)Ljava/util/Map;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Bootstrap;", "input", "bootstrap", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Bootstrap;)Lcom/google/gson/JsonObject;", "documentStartScript", "(Lcom/google/gson/JsonObject;)Ljava/lang/String;", "id", "Lcom/google/gson/JsonElement;", "result", "response", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)Ljava/lang/String;", "code", "failure", DataSchemeDataSource.SCHEME_DATA, "event", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)Ljava/lang/String;", "method", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/google/gson/JsonObject;)Z", "message", "a", "key", "c", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "ORIGIN", "Ljava/lang/String;", "ASSET", "URL", "CHANNEL", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "requestId", "eventName", "", "Ljava/util/Set;", "getRequests", "()Ljava/util/Set;", "requests", "e", "getNotifications", "notifications", "", "f", "Ljava/util/List;", "getCapabilities", "()Ljava/util/List;", "capabilities", "Call", "Parsed", "Bootstrap", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetHostPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetHostPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,186:1\n1#2:187\n1761#3,3:188\n774#3:193\n865#3,2:194\n1193#3,2:196\n1267#3,4:198\n1869#3,2:202\n1855#4,2:191\n*S KotlinDebug\n*F\n+ 1 StudySetHostPolicy.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy\n*L\n91#1:188,3\n137#1:193\n137#1:194,2\n138#1:196,2\n138#1:198,4\n150#1:202,2\n112#1:191,2\n*E\n"})
public final class StudySetHostPolicy {

    @NotNull
    public static final String ASSET = "solvely_h5/study_set/page/study-set.html";

    @NotNull
    public static final String CHANNEL = "SolvelyHostAndroid";

    @NotNull
    public static final String ORIGIN = "https://appassets.androidplatform.net";

    @NotNull
    public static final String URL = "https://appassets.androidplatform.net/assets/solvely_h5/study_set/page/study-set.html";

    @NotNull
    public static final StudySetHostPolicy INSTANCE = new StudySetHostPolicy();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Gson gson = new Gson();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex requestId = new Regex("^[A-Za-z0-9_.:-]{1,64}$");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Regex eventName = new Regex("^[A-Za-z][A-Za-z0-9_]{0,39}$");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> requests = SetsKt.setOf(new String[]{"auth.requireLogin", "nav.open", "paywall.request", "share.system", "share.print", "file.download"});

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> notifications = SetsKt.setOf(new String[]{"nav.close", "analytics.log", "haptic"});

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<String> capabilities = CollectionsKt.listOf(new String[]{"haptic", "studySet.native.v1", "studySet.generateContent.v1"});

    /* JADX INFO: compiled from: StudySetHostPolicy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b\t\u0010\u0011¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Bootstrap;", "", "", FlashcardsHeaders.APP_VERSION, "env", "language", "", "dark", "uid", "isMember", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Z)Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Bootstrap;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAppVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEnv", "c", "getLanguage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "getDark", "e", "getUid", "f", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Bootstrap {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appVersion;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String env;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String language;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean dark;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean isMember;

        public Bootstrap(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4, boolean z2) {
            Intrinsics.checkNotNullParameter(str, FlashcardsHeaders.APP_VERSION);
            Intrinsics.checkNotNullParameter(str2, "env");
            Intrinsics.checkNotNullParameter(str3, "language");
            Intrinsics.checkNotNullParameter(str4, "uid");
            this.appVersion = str;
            this.env = str2;
            this.language = str3;
            this.dark = z;
            this.uid = str4;
            this.isMember = z2;
        }

        public static /* synthetic */ Bootstrap copy$default(Bootstrap bootstrap, String str, String str2, String str3, boolean z, String str4, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bootstrap.appVersion;
            }
            if ((i & 2) != 0) {
                str2 = bootstrap.env;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = bootstrap.language;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                z = bootstrap.dark;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                str4 = bootstrap.uid;
            }
            String str7 = str4;
            if ((i & 32) != 0) {
                z2 = bootstrap.isMember;
            }
            return bootstrap.copy(str, str5, str6, z3, str7, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getEnv() {
            return this.env;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDark() {
            return this.dark;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsMember() {
            return this.isMember;
        }

        @NotNull
        public final Bootstrap copy(@NotNull String appVersion, @NotNull String env, @NotNull String language, boolean dark, @NotNull String uid, boolean isMember) {
            Intrinsics.checkNotNullParameter(appVersion, FlashcardsHeaders.APP_VERSION);
            Intrinsics.checkNotNullParameter(env, "env");
            Intrinsics.checkNotNullParameter(language, "language");
            Intrinsics.checkNotNullParameter(uid, "uid");
            return new Bootstrap(appVersion, env, language, dark, uid, isMember);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bootstrap)) {
                return false;
            }
            Bootstrap bootstrap = (Bootstrap) other;
            return Intrinsics.areEqual(this.appVersion, bootstrap.appVersion) && Intrinsics.areEqual(this.env, bootstrap.env) && Intrinsics.areEqual(this.language, bootstrap.language) && this.dark == bootstrap.dark && Intrinsics.areEqual(this.uid, bootstrap.uid) && this.isMember == bootstrap.isMember;
        }

        @NotNull
        public final String getAppVersion() {
            return this.appVersion;
        }

        public final boolean getDark() {
            return this.dark;
        }

        @NotNull
        public final String getEnv() {
            return this.env;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            return (((((((((this.appVersion.hashCode() * 31) + this.env.hashCode()) * 31) + this.language.hashCode()) * 31) + Boolean.hashCode(this.dark)) * 31) + this.uid.hashCode()) * 31) + Boolean.hashCode(this.isMember);
        }

        public final boolean isMember() {
            return this.isMember;
        }

        @NotNull
        public String toString() {
            return "Bootstrap(appVersion=" + this.appVersion + ", env=" + this.env + ", language=" + this.language + ", dark=" + this.dark + ", uid=" + this.uid + ", isMember=" + this.isMember + ")";
        }
    }

    /* JADX INFO: compiled from: StudySetHostPolicy.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "", "", "id", "method", "Lcom/google/gson/JsonObject;", "params", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/google/gson/JsonObject;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;)Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getMethod", "c", "Lcom/google/gson/JsonObject;", "getParams", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Call {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String method;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final JsonObject params;

        public Call(@Nullable String str, @NotNull String str2, @NotNull JsonObject jsonObject) {
            Intrinsics.checkNotNullParameter(str2, "method");
            Intrinsics.checkNotNullParameter(jsonObject, "params");
            this.id = str;
            this.method = str2;
            this.params = jsonObject;
        }

        public static /* synthetic */ Call copy$default(Call call, String str, String str2, JsonObject jsonObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = call.id;
            }
            if ((i & 2) != 0) {
                str2 = call.method;
            }
            if ((i & 4) != 0) {
                jsonObject = call.params;
            }
            return call.copy(str, str2, jsonObject);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getParams() {
            return this.params;
        }

        @NotNull
        public final Call copy(@Nullable String id, @NotNull String method, @NotNull JsonObject params) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(params, "params");
            return new Call(id, method, params);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Call)) {
                return false;
            }
            Call call = (Call) other;
            return Intrinsics.areEqual(this.id, call.id) && Intrinsics.areEqual(this.method, call.method) && Intrinsics.areEqual(this.params, call.params);
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getMethod() {
            return this.method;
        }

        @NotNull
        public final JsonObject getParams() {
            return this.params;
        }

        public int hashCode() {
            String str = this.id;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.method.hashCode()) * 31) + this.params.hashCode();
        }

        @NotNull
        public String toString() {
            return "Call(id=" + this.id + ", method=" + this.method + ", params=" + this.params + ")";
        }
    }

    /* JADX INFO: compiled from: StudySetHostPolicy.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "", "<init>", "()V", "Ok", "Reject", "Ignore", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Ignore;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Ok;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Reject;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Parsed {

        /* JADX INFO: compiled from: StudySetHostPolicy.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Ignore;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ignore extends Parsed {

            @NotNull
            public static final Ignore INSTANCE = new Ignore();

            public Ignore() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: StudySetHostPolicy.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Ok;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "call", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;)V", "component1", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "copy", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;)Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Ok;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Call;", "getCall", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ok extends Parsed {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Call call;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(@NotNull Call call) {
                super(null);
                Intrinsics.checkNotNullParameter(call, "call");
                this.call = call;
            }

            public static /* synthetic */ Ok copy$default(Ok ok, Call call, int i, Object obj) {
                if ((i & 1) != 0) {
                    call = ok.call;
                }
                return ok.copy(call);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Call getCall() {
                return this.call;
            }

            @NotNull
            public final Ok copy(@NotNull Call call) {
                Intrinsics.checkNotNullParameter(call, "call");
                return new Ok(call);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ok) && Intrinsics.areEqual(this.call, ((Ok) other).call);
            }

            @NotNull
            public final Call getCall() {
                return this.call;
            }

            public int hashCode() {
                return this.call.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ok(call=" + this.call + ")";
            }
        }

        /* JADX INFO: compiled from: StudySetHostPolicy.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Reject;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed;", "", "id", "code", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/studyset/StudySetHostPolicy$Parsed$Reject;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getCode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Reject extends Parsed {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String code;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Reject(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str2, "code");
                this.id = str;
                this.code = str2;
            }

            public static /* synthetic */ Reject copy$default(Reject reject, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = reject.id;
                }
                if ((i & 2) != 0) {
                    str2 = reject.code;
                }
                return reject.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            @NotNull
            public final Reject copy(@NotNull String id, @NotNull String code) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(code, "code");
                return new Reject(id, code);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reject)) {
                    return false;
                }
                Reject reject = (Reject) other;
                return Intrinsics.areEqual(this.id, reject.id) && Intrinsics.areEqual(this.code, reject.code);
            }

            @NotNull
            public final String getCode() {
                return this.code;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.code.hashCode();
            }

            @NotNull
            public String toString() {
                return "Reject(id=" + this.id + ", code=" + this.code + ")";
            }
        }

        public /* synthetic */ Parsed(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Parsed() {
        }
    }

    public static /* synthetic */ String event$default(StudySetHostPolicy studySetHostPolicy, String str, JsonObject jsonObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject();
        }
        return studySetHostPolicy.event(str, jsonObject);
    }

    public static /* synthetic */ String pageUrl$default(StudySetHostPolicy studySetHostPolicy, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return studySetHostPolicy.pageUrl(str, str2);
    }

    public final String a(JsonObject message) {
        return "(function(){ var h = window.SolvelyH5; return !!(h && typeof h.receive === 'function' && h.receive(" + gson.toJson(message) + ") === true); })()";
    }

    public final boolean allowedAsset(@Nullable String path) {
        if (path == null || StringsKt.contains$default(path, "..", false, 2, (Object) null) || StringsKt.contains$default(path, '%', false, 2, (Object) null) || StringsKt.contains$default(path, '\\', false, 2, (Object) null)) {
            return false;
        }
        return StringsKt.startsWith$default(path, "/assets/solvely_h5/study_set/", false, 2, (Object) null) || StringsKt.startsWith$default(path, "/assets/solvely_h5/Shared/", false, 2, (Object) null);
    }

    @NotNull
    public final Map<String, Object> analyticsParams(@NotNull JsonObject params) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(params, "params");
        JsonElement jsonElement = params.get("params");
        Set setEmptySet = null;
        if (jsonElement != null) {
            if (!jsonElement.isJsonObject()) {
                jsonElement = null;
            }
            if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                setEmptySet = asJsonObject.entrySet();
            }
        }
        if (setEmptySet == null) {
            setEmptySet = SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEmptySet) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            if (new Regex("^[A-Za-z][A-Za-z0-9_]{0,39}$").matches((CharSequence) key) && ((JsonElement) entry.getValue()).isJsonPrimitive()) {
                arrayList.add(obj);
            }
        }
        List<Map.Entry> listTake = CollectionsKt.take(arrayList, 25);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTake, 10)), 16));
        for (Map.Entry entry2 : listTake) {
            Object key2 = entry2.getKey();
            String asString = ((JsonElement) entry2.getValue()).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            Pair pair = TuplesKt.to(key2, StringsKt.take(asString, 100));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Integer b(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return null;
        }
        if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isNumber()) {
            jsonElement = null;
        }
        if (jsonElement != null) {
            return Integer.valueOf(jsonElement.getAsInt());
        }
        return null;
    }

    @NotNull
    public final JsonObject bootstrap(@NotNull Bootstrap input) {
        Intrinsics.checkNotNullParameter(input, "input");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("platform", "android");
        jsonObject.addProperty(FlashcardsHeaders.APP_VERSION, input.getAppVersion());
        jsonObject.addProperty("env", input.getEnv());
        jsonObject.addProperty("language", input.getLanguage());
        jsonObject.addProperty("theme", input.getDark() ? "dark" : "light");
        JsonObject jsonObject2 = new JsonObject();
        Iterator it = CollectionsKt.listOf(new String[]{"top", "bottom", TtmlNode.LEFT, TtmlNode.RIGHT}).iterator();
        while (it.hasNext()) {
            jsonObject2.addProperty((String) it.next(), 0);
        }
        Unit unit = Unit.INSTANCE;
        jsonObject.add("safeArea", jsonObject2);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("uid", input.getUid());
        jsonObject3.addProperty("isLoggedIn", Boolean.TRUE);
        jsonObject.add("user", jsonObject3);
        JsonObject jsonObject4 = new JsonObject();
        JsonNull jsonNull = JsonNull.INSTANCE;
        jsonObject4.add("idToken", jsonNull);
        jsonObject4.add("expiresAt", jsonNull);
        jsonObject.add("auth", jsonObject4);
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("isMember", Boolean.valueOf(input.isMember()));
        jsonObject.add("entitlement", jsonObject5);
        jsonObject.add("capabilities", gson.toJsonTree(capabilities));
        return jsonObject;
    }

    public final String c(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return null;
        }
        if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
            jsonElement = null;
        }
        if (jsonElement != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public final boolean d(String method, JsonObject params) {
        String strC;
        switch (method.hashCode()) {
            case -1345850148:
                if (!method.equals("analytics.log")) {
                    return true;
                }
                String strC2 = c(params, RewardPlus.NAME);
                return strC2 != null && eventName.matches(strC2);
            case -1224502633:
                return !method.equals("haptic") || (strC = c(params, TtmlNode.TAG_STYLE)) == null || SetsKt.setOf(new String[]{"light", "medium", "heavy", "selection", "success", "warning", "error"}).contains(strC);
            case -998618146:
                if (!method.equals("share.print")) {
                    return true;
                }
                String strC3 = c(params, "html");
                return (strC3 != null ? strC3.length() : 0) <= 2000000;
            case -799736034:
                if (!method.equals("share.system")) {
                    return true;
                }
                List<String> listListOf = CollectionsKt.listOf(new String[]{CampaignEx.JSON_KEY_TITLE, MimeTypes.BASE_TYPE_TEXT, "url", "fileRef"});
                if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
                    return false;
                }
                for (String str : listListOf) {
                    StudySetHostPolicy studySetHostPolicy = INSTANCE;
                    if (studySetHostPolicy.c(params, str) != null) {
                        String strC4 = c(params, MimeTypes.BASE_TYPE_TEXT);
                        if ((strC4 != null ? strC4.length() : 0) > 16384) {
                            return false;
                        }
                        String strC5 = c(params, "url");
                        return strC5 == null || studySetHostPolicy.https(strC5);
                    }
                }
                return false;
            case 651239187:
                if (!method.equals("paywall.request")) {
                    return true;
                }
                String strC6 = c(params, "source");
                return strC6 != null && new Regex("^[A-Za-z0-9_.-]{1,64}$").matches(strC6);
            case 1525493946:
                if (!method.equals("file.download")) {
                    return true;
                }
                if (!https(c(params, "url"))) {
                    return false;
                }
                String strC7 = c(params, "fileName");
                return strC7 == null || INSTANCE.safeFileName(strC7);
            case 2048259125:
                if (!method.equals("nav.open")) {
                    return true;
                }
                IntRange intRange = new IntRange(1, 64);
                String strC8 = c(params, "target");
                Integer numValueOf = strC8 != null ? Integer.valueOf(strC8.length()) : null;
                return numValueOf != null && intRange.contains(numValueOf.intValue());
            default:
                return true;
        }
    }

    @NotNull
    public final String documentStartScript(@NotNull JsonObject bootstrap) {
        Intrinsics.checkNotNullParameter(bootstrap, "bootstrap");
        Gson gson2 = gson;
        return "if (window.top === window && location.origin + location.pathname === " + gson2.toJson(URL) + ") { window.__SOLVELY_HOST_BOOTSTRAP__ = " + gson2.toJson(bootstrap) + "; }";
    }

    @NotNull
    public final String env(@NotNull NetEnvironment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return environment == NetEnvironment.LOCAL ? "test" : "prod";
    }

    @NotNull
    public final String event(@NotNull String name, @NotNull JsonObject data) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("v", 1);
        jsonObject.addProperty("type", "event");
        jsonObject.addProperty(RewardPlus.NAME, name);
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, data);
        return a(jsonObject);
    }

    @Nullable
    public final String examPrepId(@NotNull Call call) {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        String asString;
        Intrinsics.checkNotNullParameter(call, "call");
        if (!CollectionsKt.contains(SetsKt.setOf(new String[]{"examPrep.detail", "examPrep.generating"}), c(call.getParams(), "target")) || (jsonElement = call.getParams().get("params")) == null) {
            return null;
        }
        if (!jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (jsonElement2 = asJsonObject.get("epId")) == null) {
            return null;
        }
        if (!jsonElement2.isJsonPrimitive()) {
            jsonElement2 = null;
        }
        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null || !new Regex("^[0-9]{1,15}$").matches(asString)) {
            return null;
        }
        return asString;
    }

    @Nullable
    public final ExamPrepRoute examPrepRoute(@NotNull Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (examPrepId(call) == null) {
            return null;
        }
        JsonObject jsonObjectDeepCopy = call.getParams().getAsJsonObject("params").deepCopy();
        JsonElement jsonElement = jsonObjectDeepCopy.get("planTitle");
        if (jsonElement != null) {
            jsonObjectDeepCopy.add(CampaignEx.JSON_KEY_TITLE, jsonElement);
        }
        JsonElement jsonElement2 = jsonObjectDeepCopy.get("examCodeTitle");
        if (jsonElement2 != null) {
            jsonObjectDeepCopy.add("examCode", jsonElement2);
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("entry", "plan");
        jsonObject.add("location", jsonObjectDeepCopy);
        ExamPrepRoute examPrepRoutePageRoute = ExamPrepHostPolicy.INSTANCE.pageRoute(jsonObject);
        if (examPrepRoutePageRoute == null) {
            return null;
        }
        Intrinsics.checkNotNull(jsonObjectDeepCopy);
        String strC = c(jsonObjectDeepCopy, "experimentGroup");
        if (strC == null || !new Regex("[A-Za-z0-9_-]{1,100}").matches(strC)) {
            strC = null;
        }
        return strC == null ? examPrepRoutePageRoute : ExamPrepRoute.copy$default(examPrepRoutePageRoute, null, MapsKt.plus(examPrepRoutePageRoute.getParameters(), TuplesKt.to("experimentGroup", strC)), 1, null);
    }

    @NotNull
    public final String failure(@NotNull String id, @NotNull String code) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("v", 1);
        jsonObject.addProperty("type", "response");
        jsonObject.addProperty("id", id);
        jsonObject.addProperty("ok", Boolean.FALSE);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", code);
        jsonObject2.addProperty("message", code);
        Unit unit = Unit.INSTANCE;
        jsonObject.add("error", jsonObject2);
        return a(jsonObject);
    }

    @NotNull
    public final List<String> getCapabilities() {
        return capabilities;
    }

    @NotNull
    public final Set<String> getNotifications() {
        return notifications;
    }

    @NotNull
    public final Set<String> getRequests() {
        return requests;
    }

    public final boolean https(@Nullable String url) {
        Object obj;
        String host;
        try {
            Result.Companion companion = Result.Companion;
            boolean z = false;
            if (url == null) {
                return false;
            }
            URI uri = new URI(url);
            if (Intrinsics.areEqual(uri.getScheme(), "https") && (host = uri.getHost()) != null && !StringsKt.isBlank(host) && uri.getRawUserInfo() == null) {
                z = true;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }

    @NotNull
    public final String pageUrl(@Nullable String deckId, @Nullable String entrance) {
        if (CollectionsKt.contains(SetsKt.setOf(new String[]{"flashcards", "quiz", "guide"}), entrance)) {
            return "https://appassets.androidplatform.net/assets/solvely_h5/study_set/page/study-set.html?page=create&entrance=" + entrance + "&appScope=ep-home-v1";
        }
        if (deckId == null || !new Regex("^[0-9]{1,15}$").matches(deckId)) {
            return "https://appassets.androidplatform.net/assets/solvely_h5/study_set/page/study-set.html?page=list&appScope=ep-home-v1";
        }
        return "https://appassets.androidplatform.net/assets/solvely_h5/study_set/page/study-set.html?page=detail&deckId=" + deckId + "&entry=home&appScope=ep-home-v1";
    }

    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    @NotNull
    public final Parsed parse(@Nullable String raw) {
        Object obj;
        JsonObject asJsonObject;
        String asString;
        JsonObject jsonObject;
        if (raw == null || raw.length() == 0 || raw.length() > 2100000) {
            return Parsed.Ignore.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonElement jsonElement = (JsonElement) obj;
        if (jsonElement != null) {
            if (!jsonElement.isJsonObject()) {
                jsonElement = null;
            }
            if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                Integer numB = b(asJsonObject, "v");
                if (numB == null || numB.intValue() != 1) {
                    return Parsed.Ignore.INSTANCE;
                }
                JsonElement jsonElement2 = asJsonObject.get("id");
                if (jsonElement2 == null) {
                    asString = null;
                } else {
                    if (!jsonElement2.isJsonPrimitive() || !jsonElement2.getAsJsonPrimitive().isString()) {
                        return Parsed.Ignore.INSTANCE;
                    }
                    asString = jsonElement2.getAsString();
                }
                if (asString != null && !requestId.matches(asString)) {
                    return Parsed.Ignore.INSTANCE;
                }
                String strC = c(asJsonObject, "method");
                if (strC == null) {
                    return Parsed.Ignore.INSTANCE;
                }
                if (!Intrinsics.areEqual(strC, "share.print") && raw.length() > 65536) {
                    return asString != null ? new Parsed.Reject(asString, "invalid_params") : Parsed.Ignore.INSTANCE;
                }
                JsonElement jsonElement3 = asJsonObject.get("params");
                if (jsonElement3 == null) {
                    jsonObject = new JsonObject();
                } else {
                    JsonElement jsonElement4 = jsonElement3.isJsonObject() ? jsonElement3 : null;
                    if (jsonElement4 == null || (jsonObject = jsonElement4.getAsJsonObject()) == null) {
                        jsonObject = new JsonObject();
                    }
                }
                if ((asString == null || !requests.contains(strC)) && !(asString == null && notifications.contains(strC))) {
                    return asString != null ? new Parsed.Reject(asString, "unsupported") : Parsed.Ignore.INSTANCE;
                }
                if (d(strC, jsonObject)) {
                    return new Parsed.Ok(new Call(asString, strC, jsonObject));
                }
                return asString != null ? new Parsed.Reject(asString, "invalid_params") : Parsed.Ignore.INSTANCE;
            }
        }
        return Parsed.Ignore.INSTANCE;
    }

    @Nullable
    public final Long paywallDeckId(@NotNull JsonObject params) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(params, "params");
        JsonElement jsonElement2 = params.get("extra");
        if (jsonElement2 == null) {
            return null;
        }
        if (!jsonElement2.isJsonObject()) {
            jsonElement2 = null;
        }
        if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("deckId")) == null) {
            return null;
        }
        if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isNumber()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        if (!new Regex("[0-9]{1,15}").matches(asString)) {
            asString = null;
        }
        if (asString == null || (longOrNull = StringsKt.toLongOrNull(asString)) == null || longOrNull.longValue() <= 0) {
            return null;
        }
        return longOrNull;
    }

    @NotNull
    public final String response(@NotNull String id, @Nullable JsonElement result) {
        Intrinsics.checkNotNullParameter(id, "id");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("v", 1);
        jsonObject.addProperty("type", "response");
        jsonObject.addProperty("id", id);
        jsonObject.addProperty("ok", Boolean.TRUE);
        if (result == null) {
            result = JsonNull.INSTANCE;
        }
        jsonObject.add("result", result);
        return a(jsonObject);
    }

    public final boolean safeFileName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        int length = name.length();
        if (1 > length || length >= 129 || !Intrinsics.areEqual(name, StringsKt.trim(name).toString()) || StringsKt.startsWith$default(name, '.', false, 2, (Object) null)) {
            return false;
        }
        for (int i = 0; i < name.length(); i++) {
            char cCharAt = name.charAt(i);
            if (cCharAt < ' ' || StringsKt.contains$default("/\\<>:\"|?*", cCharAt, false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean trustedPage(@Nullable String url) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            boolean z = false;
            if (url == null) {
                return false;
            }
            URI uri = new URI(url);
            if (Intrinsics.areEqual(uri.getScheme(), "https") && Intrinsics.areEqual(uri.getHost(), "appassets.androidplatform.net") && uri.getPort() == -1 && uri.getRawUserInfo() == null && Intrinsics.areEqual(uri.getRawPath(), "/assets/solvely_h5/study_set/page/study-set.html")) {
                z = true;
            }
            obj = Result.constructor-impl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        return ((Boolean) obj).booleanValue();
    }
}
