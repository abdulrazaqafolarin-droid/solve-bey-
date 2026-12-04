package com.mathsolvenow.panda.ui.appweb;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mathsolvenow.web.bridge.BridgeRuntime;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebBridge.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002TUB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001e2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 J9\u0010&\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b)\u0010*J'\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00105\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00106\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b6\u00104R\u0014\u00108\u001a\u0002078\u0006X\u0086T¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u0002078\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001c\u0010C\u001a\n @*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010=R\u0014\u0010G\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010=R6\u0010L\u001a$\u0012\u0004\u0012\u00020\u0006\u0012\u001a\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\r0I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u0002078\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u00109R\u0014\u0010O\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010=R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00060P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge;", "", "<init>", "()V", "Lcom/google/gson/JsonObject;", "envelope", "", "documentNonce", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "E", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", TtmlNode.TAG_BODY, "id", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "F", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "params", "G", "key", "H", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "raw", "parse", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "parseRequest", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "base64", "", "decodeFile", "(Ljava/lang/String;)[B", "Lkotlin/Pair;", "decodeImage", "(Ljava/lang/String;)Lkotlin/Pair;", "requestId", "Lcom/google/gson/JsonElement;", "result", "errorCode", "errorMessage", "replyScript", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "method", "nativeRequestScript", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)Ljava/lang/String;", "request", "Lcom/mathsolvenow/web/bridge/BridgeRuntime;", "runtime", "", "generation", "", "routeRuntimeMessage", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;Lcom/mathsolvenow/web/bridge/BridgeRuntime;J)Z", "HANDLER_NAME", "Ljava/lang/String;", "LISTENER_NAME", "METHOD_OPEN_PAYWALL", "", "PROTOCOL_VERSION", "I", "MAX_FILE_BYTES", "Lkotlin/text/Regex;", "a", "Lkotlin/text/Regex;", "fileMimePattern", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/Gson;", "gson", "c", "requestIdPattern", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "documentNoncePattern", "", "Lkotlin/Function2;", "e", "Ljava/util/Map;", "methods", "MAX_IMAGE_BYTES", "f", "experimentPattern", "", "g", "Ljava/util/Set;", "largePayloadMethods", "Message", "Request", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebBridge.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebBridge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,288:1\n1#2:289\n1088#3,2:290\n1088#3,2:292\n1088#3,2:294\n*S KotlinDebug\n*F\n+ 1 AppWebBridge.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebBridge\n*L\n205#1:290,2\n210#1:292,2\n211#1:294,2\n*E\n"})
public final class AppWebBridge {

    @NotNull
    public static final String HANDLER_NAME = "pocHybridCall";

    @NotNull
    public static final AppWebBridge INSTANCE;

    @NotNull
    public static final String LISTENER_NAME = "pocHybridCall";
    public static final int MAX_FILE_BYTES = 10485760;
    public static final int MAX_IMAGE_BYTES = 10485760;

    @NotNull
    public static final String METHOD_OPEN_PAYWALL = "openPaywall";
    public static final int PROTOCOL_VERSION = 1;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Regex fileMimePattern;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Gson gson;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Regex requestIdPattern;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Regex documentNoncePattern;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, Function2<JsonObject, String, Message>> methods;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Regex experimentPattern;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> largePayloadMethods;

    /* JADX INFO: compiled from: AppWebBridge.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0014\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0014\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "<init>", "()V", "OpenPaywall", "TutorPaywall", "TutorVoice", "OpenWindow", "BridgeReady", "PageReady", "AuthExpired", "Close", "GoBack", "SaveFile", "NativeResponse", "CloseTutor", "ResolveTutorBack", "SaveImage", "PickTutorImages", "OpenExternalUrl", "CopyText", "MarkExperimentReported", "Unsupported", "Invalid", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$AuthExpired;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$BridgeReady;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Close;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CloseTutor;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CopyText;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$GoBack;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Invalid;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$MarkExperimentReported;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$NativeResponse;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenExternalUrl;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenPaywall;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenWindow;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$PageReady;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$PickTutorImages;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$ResolveTutorBack;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveFile;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveImage;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorPaywall;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Unsupported;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Message {

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$AuthExpired;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class AuthExpired extends Message {

            @NotNull
            public static final AuthExpired INSTANCE = new AuthExpired();

            public AuthExpired() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$BridgeReady;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class BridgeReady extends Message {

            @NotNull
            public static final BridgeReady INSTANCE = new BridgeReady();

            public BridgeReady() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Close;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Close extends Message {

            @NotNull
            public static final Close INSTANCE = new Close();

            public Close() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CloseTutor;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CloseTutor;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CloseTutor extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String requestId;

            public CloseTutor(@Nullable String str) {
                super(null);
                this.requestId = str;
            }

            public static /* synthetic */ CloseTutor copy$default(CloseTutor closeTutor, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = closeTutor.requestId;
                }
                return closeTutor.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final CloseTutor copy(@Nullable String requestId) {
                return new CloseTutor(requestId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CloseTutor) && Intrinsics.areEqual(this.requestId, ((CloseTutor) other).requestId);
            }

            @Nullable
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                String str = this.requestId;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "CloseTutor(requestId=" + this.requestId + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CopyText;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", MimeTypes.BASE_TYPE_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$CopyText;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getText", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class CopyText extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public CopyText(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, MimeTypes.BASE_TYPE_TEXT);
                this.requestId = str;
                this.text = str2;
            }

            public static /* synthetic */ CopyText copy$default(CopyText copyText, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = copyText.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = copyText.text;
                }
                return copyText.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getText() {
                return this.text;
            }

            @NotNull
            public final CopyText copy(@NotNull String requestId, @NotNull String text) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(text, MimeTypes.BASE_TYPE_TEXT);
                return new CopyText(requestId, text);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CopyText)) {
                    return false;
                }
                CopyText copyText = (CopyText) other;
                return Intrinsics.areEqual(this.requestId, copyText.requestId) && Intrinsics.areEqual(this.text, copyText.text);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getText() {
                return this.text;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.text.hashCode();
            }

            @NotNull
            public String toString() {
                return "CopyText(requestId=" + this.requestId + ", text=" + this.text + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$GoBack;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class GoBack extends Message {

            @NotNull
            public static final GoBack INSTANCE = new GoBack();

            public GoBack() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Invalid;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Invalid extends Message {

            @NotNull
            public static final Invalid INSTANCE = new Invalid();

            public Invalid() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$MarkExperimentReported;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", RewardPlus.NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$MarkExperimentReported;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getName", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class MarkExperimentReported extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String name;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MarkExperimentReported(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, RewardPlus.NAME);
                this.requestId = str;
                this.name = str2;
            }

            public static /* synthetic */ MarkExperimentReported copy$default(MarkExperimentReported markExperimentReported, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = markExperimentReported.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = markExperimentReported.name;
                }
                return markExperimentReported.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final MarkExperimentReported copy(@NotNull String requestId, @NotNull String name) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
                return new MarkExperimentReported(requestId, name);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MarkExperimentReported)) {
                    return false;
                }
                MarkExperimentReported markExperimentReported = (MarkExperimentReported) other;
                return Intrinsics.areEqual(this.requestId, markExperimentReported.requestId) && Intrinsics.areEqual(this.name, markExperimentReported.name);
            }

            @NotNull
            public final String getName() {
                return this.name;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.name.hashCode();
            }

            @NotNull
            public String toString() {
                return "MarkExperimentReported(requestId=" + this.requestId + ", name=" + this.name + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$NativeResponse;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "id", "Lcom/google/gson/JsonElement;", "result", "errorCode", "<init>", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/google/gson/JsonElement;", "component3", "copy", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$NativeResponse;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/JsonElement;", "getResult", "c", "getErrorCode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NativeResponse extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final JsonElement result;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @Nullable
            public final String errorCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NativeResponse(@NotNull String str, @Nullable JsonElement jsonElement, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                this.id = str;
                this.result = jsonElement;
                this.errorCode = str2;
            }

            public static /* synthetic */ NativeResponse copy$default(NativeResponse nativeResponse, String str, JsonElement jsonElement, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = nativeResponse.id;
                }
                if ((i & 2) != 0) {
                    jsonElement = nativeResponse.result;
                }
                if ((i & 4) != 0) {
                    str2 = nativeResponse.errorCode;
                }
                return nativeResponse.copy(str, jsonElement, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final JsonElement getResult() {
                return this.result;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getErrorCode() {
                return this.errorCode;
            }

            @NotNull
            public final NativeResponse copy(@NotNull String id, @Nullable JsonElement result, @Nullable String errorCode) {
                Intrinsics.checkNotNullParameter(id, "id");
                return new NativeResponse(id, result, errorCode);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NativeResponse)) {
                    return false;
                }
                NativeResponse nativeResponse = (NativeResponse) other;
                return Intrinsics.areEqual(this.id, nativeResponse.id) && Intrinsics.areEqual(this.result, nativeResponse.result) && Intrinsics.areEqual(this.errorCode, nativeResponse.errorCode);
            }

            @Nullable
            public final String getErrorCode() {
                return this.errorCode;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            @Nullable
            public final JsonElement getResult() {
                return this.result;
            }

            public int hashCode() {
                int iHashCode = this.id.hashCode() * 31;
                JsonElement jsonElement = this.result;
                int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
                String str = this.errorCode;
                return iHashCode2 + (str != null ? str.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "NativeResponse(id=" + this.id + ", result=" + this.result + ", errorCode=" + this.errorCode + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenExternalUrl;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenExternalUrl;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenExternalUrl extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenExternalUrl(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "url");
                this.requestId = str;
                this.url = str2;
            }

            public static /* synthetic */ OpenExternalUrl copy$default(OpenExternalUrl openExternalUrl, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openExternalUrl.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = openExternalUrl.url;
                }
                return openExternalUrl.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenExternalUrl copy(@NotNull String requestId, @NotNull String url) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenExternalUrl(requestId, url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OpenExternalUrl)) {
                    return false;
                }
                OpenExternalUrl openExternalUrl = (OpenExternalUrl) other;
                return Intrinsics.areEqual(this.requestId, openExternalUrl.requestId) && Intrinsics.areEqual(this.url, openExternalUrl.url);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.url.hashCode();
            }

            @NotNull
            public String toString() {
                return "OpenExternalUrl(requestId=" + this.requestId + ", url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenPaywall;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class OpenPaywall extends Message {

            @NotNull
            public static final OpenPaywall INSTANCE = new OpenPaywall();

            public OpenPaywall() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenWindow;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$OpenWindow;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUrl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OpenWindow extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OpenWindow(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public static /* synthetic */ OpenWindow copy$default(OpenWindow openWindow, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = openWindow.url;
                }
                return openWindow.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            @NotNull
            public final OpenWindow copy(@NotNull String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new OpenWindow(url);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OpenWindow) && Intrinsics.areEqual(this.url, ((OpenWindow) other).url);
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
                return "OpenWindow(url=" + this.url + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$PageReady;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PageReady extends Message {

            @NotNull
            public static final PageReady INSTANCE = new PageReady();

            public PageReady() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$PickTutorImages;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "", "maxCount", "", "camera", "<init>", "(Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Z", "copy", "(Ljava/lang/String;IZ)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$PickTutorImages;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getMaxCount", "c", "Z", "getCamera", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PickTutorImages extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int maxCount;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean camera;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PickTutorImages(@NotNull String str, int i, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                this.requestId = str;
                this.maxCount = i;
                this.camera = z;
            }

            public static /* synthetic */ PickTutorImages copy$default(PickTutorImages pickTutorImages, String str, int i, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = pickTutorImages.requestId;
                }
                if ((i2 & 2) != 0) {
                    i = pickTutorImages.maxCount;
                }
                if ((i2 & 4) != 0) {
                    z = pickTutorImages.camera;
                }
                return pickTutorImages.copy(str, i, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getMaxCount() {
                return this.maxCount;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getCamera() {
                return this.camera;
            }

            @NotNull
            public final PickTutorImages copy(@NotNull String requestId, int maxCount, boolean camera) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                return new PickTutorImages(requestId, maxCount, camera);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PickTutorImages)) {
                    return false;
                }
                PickTutorImages pickTutorImages = (PickTutorImages) other;
                return Intrinsics.areEqual(this.requestId, pickTutorImages.requestId) && this.maxCount == pickTutorImages.maxCount && this.camera == pickTutorImages.camera;
            }

            public final boolean getCamera() {
                return this.camera;
            }

            public final int getMaxCount() {
                return this.maxCount;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (((this.requestId.hashCode() * 31) + Integer.hashCode(this.maxCount)) * 31) + Boolean.hashCode(this.camera);
            }

            @NotNull
            public String toString() {
                return "PickTutorImages(requestId=" + this.requestId + ", maxCount=" + this.maxCount + ", camera=" + this.camera + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$ResolveTutorBack;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "backId", "", "handled", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$ResolveTutorBack;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getBackId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getHandled", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ResolveTutorBack extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String backId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean handled;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ResolveTutorBack(@NotNull String str, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "backId");
                this.backId = str;
                this.handled = z;
            }

            public static /* synthetic */ ResolveTutorBack copy$default(ResolveTutorBack resolveTutorBack, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resolveTutorBack.backId;
                }
                if ((i & 2) != 0) {
                    z = resolveTutorBack.handled;
                }
                return resolveTutorBack.copy(str, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBackId() {
                return this.backId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getHandled() {
                return this.handled;
            }

            @NotNull
            public final ResolveTutorBack copy(@NotNull String backId, boolean handled) {
                Intrinsics.checkNotNullParameter(backId, "backId");
                return new ResolveTutorBack(backId, handled);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ResolveTutorBack)) {
                    return false;
                }
                ResolveTutorBack resolveTutorBack = (ResolveTutorBack) other;
                return Intrinsics.areEqual(this.backId, resolveTutorBack.backId) && this.handled == resolveTutorBack.handled;
            }

            @NotNull
            public final String getBackId() {
                return this.backId;
            }

            public final boolean getHandled() {
                return this.handled;
            }

            public int hashCode() {
                return (this.backId.hashCode() * 31) + Boolean.hashCode(this.handled);
            }

            @NotNull
            public String toString() {
                return "ResolveTutorBack(backId=" + this.backId + ", handled=" + this.handled + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\n¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveFile;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "fileName", "mimeType", "base64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveFile;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getFileName", "c", "getMimeType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getBase64", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SaveFile extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fileName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String mimeType;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            @NotNull
            public final String base64;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveFile(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "fileName");
                Intrinsics.checkNotNullParameter(str3, "mimeType");
                Intrinsics.checkNotNullParameter(str4, "base64");
                this.requestId = str;
                this.fileName = str2;
                this.mimeType = str3;
                this.base64 = str4;
            }

            public static /* synthetic */ SaveFile copy$default(SaveFile saveFile, String str, String str2, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saveFile.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = saveFile.fileName;
                }
                if ((i & 4) != 0) {
                    str3 = saveFile.mimeType;
                }
                if ((i & 8) != 0) {
                    str4 = saveFile.base64;
                }
                return saveFile.copy(str, str2, str3, str4);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getMimeType() {
                return this.mimeType;
            }

            @NotNull
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final SaveFile copy(@Nullable String requestId, @NotNull String fileName, @NotNull String mimeType, @NotNull String base64) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(mimeType, "mimeType");
                Intrinsics.checkNotNullParameter(base64, "base64");
                return new SaveFile(requestId, fileName, mimeType, base64);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SaveFile)) {
                    return false;
                }
                SaveFile saveFile = (SaveFile) other;
                return Intrinsics.areEqual(this.requestId, saveFile.requestId) && Intrinsics.areEqual(this.fileName, saveFile.fileName) && Intrinsics.areEqual(this.mimeType, saveFile.mimeType) && Intrinsics.areEqual(this.base64, saveFile.base64);
            }

            @NotNull
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final String getFileName() {
                return this.fileName;
            }

            @NotNull
            public final String getMimeType() {
                return this.mimeType;
            }

            @Nullable
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                String str = this.requestId;
                return ((((((str == null ? 0 : str.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.base64.hashCode();
            }

            @NotNull
            public String toString() {
                return "SaveFile(requestId=" + this.requestId + ", fileName=" + this.fileName + ", mimeType=" + this.mimeType + ", base64=" + this.base64 + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveImage;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "base64", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$SaveImage;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBase64", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SaveImage extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String base64;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SaveImage(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "base64");
                this.requestId = str;
                this.base64 = str2;
            }

            public static /* synthetic */ SaveImage copy$default(SaveImage saveImage, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = saveImage.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = saveImage.base64;
                }
                return saveImage.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final SaveImage copy(@NotNull String requestId, @NotNull String base64) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(base64, "base64");
                return new SaveImage(requestId, base64);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SaveImage)) {
                    return false;
                }
                SaveImage saveImage = (SaveImage) other;
                return Intrinsics.areEqual(this.requestId, saveImage.requestId) && Intrinsics.areEqual(this.base64, saveImage.base64);
            }

            @NotNull
            public final String getBase64() {
                return this.base64;
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.base64.hashCode();
            }

            @NotNull
            public String toString() {
                return "SaveImage(requestId=" + this.requestId + ", base64=" + this.base64 + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorPaywall;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "requestId", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorPaywall;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getRequestId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSource", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TutorPaywall extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String requestId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String source;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TutorPaywall(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "requestId");
                Intrinsics.checkNotNullParameter(str2, "source");
                this.requestId = str;
                this.source = str2;
            }

            public static /* synthetic */ TutorPaywall copy$default(TutorPaywall tutorPaywall, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = tutorPaywall.requestId;
                }
                if ((i & 2) != 0) {
                    str2 = tutorPaywall.source;
                }
                return tutorPaywall.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSource() {
                return this.source;
            }

            @NotNull
            public final TutorPaywall copy(@NotNull String requestId, @NotNull String source) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(source, "source");
                return new TutorPaywall(requestId, source);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TutorPaywall)) {
                    return false;
                }
                TutorPaywall tutorPaywall = (TutorPaywall) other;
                return Intrinsics.areEqual(this.requestId, tutorPaywall.requestId) && Intrinsics.areEqual(this.source, tutorPaywall.source);
            }

            @NotNull
            public final String getRequestId() {
                return this.requestId;
            }

            @NotNull
            public final String getSource() {
                return this.source;
            }

            public int hashCode() {
                return (this.requestId.hashCode() * 31) + this.source.hashCode();
            }

            @NotNull
            public String toString() {
                return "TutorPaywall(requestId=" + this.requestId + ", source=" + this.source + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "id", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$TutorVoice;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAction", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class TutorVoice extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String id;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String action;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TutorVoice(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "id");
                Intrinsics.checkNotNullParameter(str2, "action");
                this.id = str;
                this.action = str2;
            }

            public static /* synthetic */ TutorVoice copy$default(TutorVoice tutorVoice, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = tutorVoice.id;
                }
                if ((i & 2) != 0) {
                    str2 = tutorVoice.action;
                }
                return tutorVoice.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getId() {
                return this.id;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getAction() {
                return this.action;
            }

            @NotNull
            public final TutorVoice copy(@NotNull String id, @NotNull String action) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(action, "action");
                return new TutorVoice(id, action);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TutorVoice)) {
                    return false;
                }
                TutorVoice tutorVoice = (TutorVoice) other;
                return Intrinsics.areEqual(this.id, tutorVoice.id) && Intrinsics.areEqual(this.action, tutorVoice.action);
            }

            @NotNull
            public final String getAction() {
                return this.action;
            }

            @NotNull
            public final String getId() {
                return this.id;
            }

            public int hashCode() {
                return (this.id.hashCode() * 31) + this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "TutorVoice(id=" + this.id + ", action=" + this.action + ")";
            }
        }

        /* JADX INFO: compiled from: AppWebBridge.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Unsupported;", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "", "method", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message$Unsupported;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getMethod", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unsupported extends Message {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String method;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unsupported(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "method");
                this.method = str;
            }

            public static /* synthetic */ Unsupported copy$default(Unsupported unsupported, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unsupported.method;
                }
                return unsupported.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMethod() {
                return this.method;
            }

            @NotNull
            public final Unsupported copy(@NotNull String method) {
                Intrinsics.checkNotNullParameter(method, "method");
                return new Unsupported(method);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unsupported) && Intrinsics.areEqual(this.method, ((Unsupported) other).method);
            }

            @NotNull
            public final String getMethod() {
                return this.method;
            }

            public int hashCode() {
                return this.method.hashCode();
            }

            @NotNull
            public String toString() {
                return "Unsupported(method=" + this.method + ")";
            }
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Message() {
        }
    }

    /* JADX INFO: compiled from: AppWebBridge.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ>\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u000b¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "", "", "id", "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "message", "method", "documentNonce", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Request;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/appweb/AppWebBridge$Message;", "getMessage", "c", "getMethod", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDocumentNonce", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Request {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Message message;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String method;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String documentNonce;

        public Request(@Nullable String str, @NotNull Message message, @Nullable String str2, @Nullable String str3) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.id = str;
            this.message = message;
            this.method = str2;
            this.documentNonce = str3;
        }

        public static /* synthetic */ Request copy$default(Request request, String str, Message message, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = request.id;
            }
            if ((i & 2) != 0) {
                message = request.message;
            }
            if ((i & 4) != 0) {
                str2 = request.method;
            }
            if ((i & 8) != 0) {
                str3 = request.documentNonce;
            }
            return request.copy(str, message, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Message getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMethod() {
            return this.method;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDocumentNonce() {
            return this.documentNonce;
        }

        @NotNull
        public final Request copy(@Nullable String id, @NotNull Message message, @Nullable String method, @Nullable String documentNonce) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new Request(id, message, method, documentNonce);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            Request request = (Request) other;
            return Intrinsics.areEqual(this.id, request.id) && Intrinsics.areEqual(this.message, request.message) && Intrinsics.areEqual(this.method, request.method) && Intrinsics.areEqual(this.documentNonce, request.documentNonce);
        }

        @Nullable
        public final String getDocumentNonce() {
            return this.documentNonce;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final Message getMessage() {
            return this.message;
        }

        @Nullable
        public final String getMethod() {
            return this.method;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.message.hashCode()) * 31;
            String str2 = this.method;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.documentNonce;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Request(id=" + this.id + ", message=" + this.message + ", method=" + this.method + ", documentNonce=" + this.documentNonce + ")";
        }

        public /* synthetic */ Request(String str, Message message, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, message, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3);
        }
    }

    static {
        AppWebBridge appWebBridge = new AppWebBridge();
        INSTANCE = appWebBridge;
        fileMimePattern = new Regex("^[a-z0-9!#$%&'*+.^_`{|}~-]+/[a-z0-9!#$%&'*+.^_`{|}~-]+$");
        gson = new GsonBuilder().serializeNulls().create();
        requestIdPattern = new Regex("^[A-Za-z0-9_.:-]{1,128}$");
        documentNoncePattern = new Regex("^[a-f0-9]{32}$");
        methods = MapsKt.mapOf(new Pair[]{TuplesKt.to(METHOD_OPEN_PAYWALL, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.l
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.p((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("tutorVoice", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.w
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.q((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("bridgeReady", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.x
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.x((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("pageReady", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.y
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.y((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("authExpired", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.z
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.z((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to(CampaignEx.JSON_NATIVE_VIDEO_CLOSE, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.m
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.A((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("goBack", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.n
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.B((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("saveFile", new AppWebBridge$methods$8(appWebBridge)), TuplesKt.to("closeTutor", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.o
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.C((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("pickTutorImages", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.p
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.D((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("takeTutorPhoto", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.q
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.r((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("resolveTutorBack", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.r
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.s((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("saveImage", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.s
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.t((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("openExternalUrl", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.t
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.u((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("copyText", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.u
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.v((JsonObject) obj, (String) obj2);
            }
        }), TuplesKt.to("markExperimentReported", new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.v
            public final Object invoke(Object obj, Object obj2) {
                return AppWebBridge.w((JsonObject) obj, (String) obj2);
            }
        })});
        experimentPattern = new Regex("^TEST_[A-Za-z0-9_]{1,64}$");
        largePayloadMethods = SetsKt.setOf(new String[]{"saveFile", "saveImage"});
    }

    public static final Message A(JsonObject jsonObject, String str) {
        return Message.Close.INSTANCE;
    }

    public static final Message B(JsonObject jsonObject, String str) {
        return Message.GoBack.INSTANCE;
    }

    public static final Message C(JsonObject jsonObject, String str) {
        return new Message.CloseTutor(str);
    }

    public static final Message D(JsonObject jsonObject, String str) {
        JsonElement jsonElement;
        String asString;
        Integer intOrNull = null;
        if (jsonObject != null && (jsonElement = jsonObject.get("maxCount")) != null) {
            if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isNumber()) {
                jsonElement = null;
            }
            if (jsonElement != null && (asString = jsonElement.getAsString()) != null) {
                intOrNull = StringsKt.toIntOrNull(asString);
            }
        }
        return (str == null || intOrNull == null || !new IntRange(1, 10).contains(intOrNull.intValue())) ? Message.Invalid.INSTANCE : new Message.PickTutorImages(str, intOrNull.intValue(), false);
    }

    public static /* synthetic */ String nativeRequestScript$default(AppWebBridge appWebBridge, String str, String str2, JsonElement jsonElement, int i, Object obj) {
        if ((i & 4) != 0) {
            jsonElement = null;
        }
        return appWebBridge.nativeRequestScript(str, str2, jsonElement);
    }

    public static final Message p(JsonObject jsonObject, String str) {
        String strH = jsonObject != null ? INSTANCE.H(jsonObject, "source") : null;
        if (strH == null && (jsonObject == null || !jsonObject.has("source"))) {
            return Message.OpenPaywall.INSTANCE;
        }
        if (str == null || !CollectionsKt.contains(SetsKt.setOf(new String[]{"tutor_daily_free_limit", "tutor_pdf_export"}), strH)) {
            return Message.Invalid.INSTANCE;
        }
        Intrinsics.checkNotNull(strH);
        return new Message.TutorPaywall(str, strH);
    }

    public static final Message q(JsonObject jsonObject, String str) {
        String strH = jsonObject != null ? INSTANCE.H(jsonObject, "id") : null;
        String strH2 = jsonObject != null ? INSTANCE.H(jsonObject, "type") : null;
        if (strH == null || !requestIdPattern.matches(strH) || !CollectionsKt.contains(SetsKt.setOf(new String[]{"startRecording", "stopRecording", "cancelRecording"}), strH2)) {
            return Message.Invalid.INSTANCE;
        }
        Intrinsics.checkNotNull(strH2);
        return new Message.TutorVoice(strH, strH2);
    }

    public static final Message r(JsonObject jsonObject, String str) {
        return str != null ? new Message.PickTutorImages(str, 1, true) : Message.Invalid.INSTANCE;
    }

    public static /* synthetic */ String replyScript$default(AppWebBridge appWebBridge, String str, JsonElement jsonElement, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonElement = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return appWebBridge.replyScript(str, jsonElement, str2, str3);
    }

    public static /* synthetic */ boolean routeRuntimeMessage$default(AppWebBridge appWebBridge, Request request, BridgeRuntime bridgeRuntime, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = bridgeRuntime.getGeneration();
        }
        return appWebBridge.routeRuntimeMessage(request, bridgeRuntime, j);
    }

    public static final Message s(JsonObject jsonObject, String str) {
        String strH;
        JsonElement jsonElement;
        Boolean boolValueOf = null;
        if (jsonObject == null || (strH = INSTANCE.H(jsonObject, "requestId")) == null || !requestIdPattern.matches(strH)) {
            strH = null;
        }
        if (jsonObject != null && (jsonElement = jsonObject.get("handled")) != null) {
            if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isBoolean()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
            }
        }
        return (strH == null || boolValueOf == null) ? Message.Invalid.INSTANCE : new Message.ResolveTutorBack(strH, boolValueOf.booleanValue());
    }

    public static final Message t(JsonObject jsonObject, String str) {
        String strH = jsonObject != null ? INSTANCE.H(jsonObject, "base64") : null;
        return (str == null || strH == null || strH.length() == 0 || strH.length() > 13981080) ? Message.Invalid.INSTANCE : new Message.SaveImage(str, strH);
    }

    public static final Message u(JsonObject jsonObject, String str) {
        String strH;
        String str2 = null;
        if (jsonObject != null && (strH = INSTANCE.H(jsonObject, "url")) != null && strH.length() <= 8192) {
            str2 = strH;
        }
        return (str == null || str2 == null || !CollectionsKt.contains(SetsKt.setOf(new String[]{"https", "http", "mailto"}), AppWebUrls.INSTANCE.scheme(str2))) ? Message.Invalid.INSTANCE : new Message.OpenExternalUrl(str, str2);
    }

    public static final Message v(JsonObject jsonObject, String str) {
        String strH = jsonObject != null ? INSTANCE.H(jsonObject, MimeTypes.BASE_TYPE_TEXT) : null;
        if (str != null && strH != null && strH.length() != 0) {
            byte[] bytes = strH.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= 16384) {
                return new Message.CopyText(str, strH);
            }
        }
        return Message.Invalid.INSTANCE;
    }

    public static final Message w(JsonObject jsonObject, String str) {
        String strH = jsonObject != null ? INSTANCE.H(jsonObject, RewardPlus.NAME) : null;
        return (str == null || strH == null || !experimentPattern.matches(strH)) ? Message.Invalid.INSTANCE : new Message.MarkExperimentReported(str, strH);
    }

    public static final Message x(JsonObject jsonObject, String str) {
        return Message.BridgeReady.INSTANCE;
    }

    public static final Message y(JsonObject jsonObject, String str) {
        return Message.PageReady.INSTANCE;
    }

    public static final Message z(JsonObject jsonObject, String str) {
        return Message.AuthExpired.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b8, code lost:
    
        if (r10 == null) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.mathsolvenow.panda.ui.appweb.AppWebBridge.Request E(com.google.gson.JsonObject r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.appweb.AppWebBridge.E(com.google.gson.JsonObject, java.lang.String):com.mathsolvenow.panda.ui.appweb.AppWebBridge$Request");
    }

    public final Message F(JsonObject body, String id) {
        String strH = H(body, "method");
        if (strH == null) {
            return Message.Invalid.INSTANCE;
        }
        JsonObject jsonObject = body.get("params");
        if (jsonObject != null && !jsonObject.isJsonObject()) {
            return Message.Invalid.INSTANCE;
        }
        Function2<JsonObject, String, Message> function2 = methods.get(strH);
        if (function2 != null) {
            Message message = (Message) function2.invoke(jsonObject instanceof JsonObject ? jsonObject : null, id);
            if (message != null) {
                return message;
            }
        }
        return new Message.Unsupported(strH);
    }

    public final Message G(JsonObject params, String id) {
        String strH;
        if (params == null || (strH = H(params, "fileName")) == null) {
            return Message.Invalid.INSTANCE;
        }
        String strH2 = H(params, "mimeType");
        if (strH2 == null) {
            strH2 = "";
        }
        String string = StringsKt.trim(StringsKt.substringBefore$default(strH2, ';', (String) null, 2, (Object) null)).toString();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 255 || StringsKt.contains$default(lowerCase, '*', false, 2, (Object) null) || !fileMimePattern.matches(lowerCase)) {
            lowerCase = null;
        }
        if (lowerCase == null) {
            lowerCase = "application/octet-stream";
        }
        String strH3 = H(params, "base64");
        if (strH3 == null) {
            return Message.Invalid.INSTANCE;
        }
        int length = strH.length();
        if (1 <= length && length < 129 && Intrinsics.areEqual(strH, StringsKt.trim(strH).toString()) && !StringsKt.startsWith$default(strH, '.', false, 2, (Object) null)) {
            for (int i = 0; i < strH.length(); i++) {
                char cCharAt = strH.charAt(i);
                if (cCharAt >= ' ' && cCharAt != 127 && !StringsKt.contains$default("/\\<>:\"|?*", cCharAt, false, 2, (Object) null)) {
                }
            }
            if (strH3.length() > 13981016 || strH3.length() % 4 != 0) {
                return Message.Invalid.INSTANCE;
            }
            Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(strH3, '=', 0, false, 6, (Object) null));
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            int iIntValue = num != null ? num.intValue() : strH3.length();
            int length2 = strH3.length() - iIntValue;
            if (length2 <= 2 && ((strH3.length() / 4) * 3) - length2 <= 10485760) {
                String strSubstring = strH3.substring(iIntValue);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                for (int i2 = 0; i2 < strSubstring.length(); i2++) {
                    if (strSubstring.charAt(i2) == '=') {
                    }
                }
                for (int i3 = 0; i3 < strH3.length(); i3++) {
                    char cCharAt2 = strH3.charAt(i3);
                    if (cCharAt2 == '=' || (('A' <= cCharAt2 && cCharAt2 < '[') || (('a' <= cCharAt2 && cCharAt2 < '{') || (('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '+' || cCharAt2 == '/')))) {
                    }
                }
                return new Message.SaveFile(id, strH, lowerCase, strH3);
            }
            return Message.Invalid.INSTANCE;
        }
        return Message.Invalid.INSTANCE;
    }

    public final String H(JsonObject jsonObject, String str) {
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

    @Nullable
    public final byte[] decodeFile(@NotNull String base64) {
        Intrinsics.checkNotNullParameter(base64, "base64");
        if (base64.length() > 13981016 || base64.length() % 4 != 0) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(base64);
            if (bArrDecode.length <= 10485760) {
                return bArrDecode;
            }
            return null;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    public final Pair<byte[], String> decodeImage(@NotNull String base64) {
        String str;
        Intrinsics.checkNotNullParameter(base64, "base64");
        try {
            byte[] bArrDecode = Base64.getMimeDecoder().decode(StringsKt.substringAfter(base64, "base64,", base64));
            int length = bArrDecode.length;
            if (12 <= length && length < 10485761) {
                if (bArrDecode[0] == -1 && bArrDecode[1] == -40) {
                    str = "image/jpeg";
                } else {
                    Intrinsics.checkNotNull(bArrDecode);
                    if (Arrays.equals(ArraysKt.copyOfRange(bArrDecode, 0, 8), new byte[]{-119, 80, 78, 71, 13, 10, 26, 10})) {
                        str = "image/png";
                    } else {
                        Charset charset = Charsets.UTF_8;
                        if (Intrinsics.areEqual(new String(bArrDecode, 0, 4, charset), "RIFF") && Intrinsics.areEqual(new String(bArrDecode, 8, 4, charset), "WEBP")) {
                            str = "image/webp";
                        } else if (Intrinsics.areEqual(new String(bArrDecode, 0, 4, charset), "GIF8")) {
                            str = "image/gif";
                        }
                    }
                }
                return TuplesKt.to(bArrDecode, str);
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    @NotNull
    public final String nativeRequestScript(@NotNull String id, @NotNull String method, @Nullable JsonElement params) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(method, "method");
        if (!requestIdPattern.matches(id) || StringsKt.isBlank(method)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", id);
        jsonObject.addProperty("method", method);
        if (params == null) {
            params = JsonNull.INSTANCE;
        }
        jsonObject.add("params", params);
        return "typeof window.__solvelyNativeRequest === 'function' && window.__solvelyNativeRequest(" + gson.toJson(jsonObject) + ");";
    }

    @NotNull
    public final Message parse(@Nullable String raw) {
        return parseRequest(raw).getMessage();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009e  */
    @NotNull
    public final Request parseRequest(@Nullable String raw) {
        JsonObject jsonObject;
        Message openWindow;
        Request request = new Request(null, Message.Invalid.INSTANCE, null, null, 12, null);
        if (raw == null || StringsKt.isBlank(raw) || raw.length() > Math.max(13981016, 13981080) + 8192) {
            return request;
        }
        try {
            Object objFromJson = gson.fromJson(raw, JsonElement.class);
            jsonObject = objFromJson instanceof JsonObject ? (JsonObject) objFromJson : null;
        } catch (Exception unused) {
        }
        if (jsonObject == null) {
            return request;
        }
        String strH = H(jsonObject, "documentNonce");
        if (jsonObject.has("documentNonce") && (strH == null || !documentNoncePattern.matches(strH))) {
            return request;
        }
        if (Intrinsics.areEqual(H(jsonObject, "channel"), "nativeResponse")) {
            return raw.length() > 8192 ? request : E(jsonObject, strH);
        }
        if (Intrinsics.areEqual(H(jsonObject, "channel"), "openWindow")) {
            if (raw.length() > 8192) {
                return request;
            }
            String strH2 = H(jsonObject, "url");
            if (strH2 == null) {
                openWindow = Message.Invalid.INSTANCE;
            } else {
                if (StringsKt.isBlank(strH2)) {
                    strH2 = null;
                }
                if (strH2 != null) {
                    openWindow = new Message.OpenWindow(strH2);
                } else {
                    openWindow = Message.Invalid.INSTANCE;
                }
            }
            return new Request(null, openWindow, "openWindow", strH);
        }
        if (!Intrinsics.areEqual(H(jsonObject, "channel"), "pocHybridCall")) {
            return request;
        }
        JsonElement jsonElement = jsonObject.get(TtmlNode.TAG_BODY);
        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        if (jsonObject2 == null || jsonObject2.has("id")) {
            return request;
        }
        String strH3 = H(jsonObject2, "requestId");
        if (!jsonObject2.has("requestId") || (strH3 != null && requestIdPattern.matches(strH3))) {
            return (raw.length() <= 8192 || CollectionsKt.contains(largePayloadMethods, H(jsonObject2, "method"))) ? new Request(strH3, F(jsonObject2, strH3), H(jsonObject2, "method"), strH) : new Request(strH3, Message.Invalid.INSTANCE, H(jsonObject2, "method"), strH);
        }
        return request;
    }

    @NotNull
    public final String replyScript(@NotNull String requestId, @Nullable JsonElement result, @Nullable String errorCode, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", Boolean.valueOf(errorCode == null));
        if (errorCode == null) {
            if (result == null) {
                result = JsonNull.INSTANCE;
            }
            jsonObject.add(DataSchemeDataSource.SCHEME_DATA, result);
        } else {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("code", errorCode);
            if (errorMessage != null) {
                errorCode = errorMessage;
            }
            jsonObject2.addProperty("message", errorCode);
            Unit unit = Unit.INSTANCE;
            jsonObject.add("error", jsonObject2);
        }
        Gson gson2 = gson;
        return "typeof window.__solvelyNativeResolve === 'function' && window.__solvelyNativeResolve(" + gson2.toJson(requestId) + ", " + gson2.toJson(jsonObject) + ");";
    }

    public final boolean routeRuntimeMessage(@NotNull Request request, @NotNull BridgeRuntime runtime, long generation) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Message message = request.getMessage();
        if (Intrinsics.areEqual(message, Message.BridgeReady.INSTANCE)) {
            runtime.markBridgeReady(generation);
            return true;
        }
        if (Intrinsics.areEqual(message, Message.PageReady.INSTANCE)) {
            runtime.markPageReady(generation);
            return true;
        }
        if (!(message instanceof Message.NativeResponse)) {
            return false;
        }
        Message.NativeResponse nativeResponse = (Message.NativeResponse) message;
        String id = nativeResponse.getId();
        JsonElement result = nativeResponse.getResult();
        runtime.resolve(generation, id, result != null ? result.toString() : null, nativeResponse.getErrorCode());
        return true;
    }
}
