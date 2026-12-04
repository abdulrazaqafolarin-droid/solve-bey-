package com.mathsolvenow.panda.ui.studyset;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.network.AppBusinessNetwork;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials;
import com.mathsolvenow.web.enhance.business.BusinessHttpAuthException;
import com.mathsolvenow.web.enhance.business.BusinessHttpIdentity;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.Reader;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetTransfer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b$\u0010\u001eJ\u001d\u0010&\u001a\u0004\u0018\u00010\u0007*\u00020\b2\u0006\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R&\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u00100\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b.\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00102R \u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetTransfer;", "", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "model", "Lkotlin/Function2;", "", "Lcom/google/gson/JsonObject;", "", "progress", "<init>", "(Landroid/content/Context;Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;Lkotlin/jvm/functions/Function2;)V", "id", "params", "Lkotlin/Function0;", "beforeSend", HeadInterceptorKt.KEY_API, "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/Request;", "request", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "beforeHttp", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "afterHttp", "(Lokhttp3/Request;Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;)V", "upload", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "(Ljava/lang/String;)V", "releaseCall", "cancelAll", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "raw", "c", "key", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function2;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "getMaterials", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "materials", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Ljava/util/concurrent/ConcurrentHashMap;", "Lokhttp3/Call;", "e", "Ljava/util/concurrent/ConcurrentHashMap;", "calls", "f", "grants", "Ljava/util/concurrent/atomic/AtomicInteger;", "g", "Ljava/util/concurrent/atomic/AtomicInteger;", "uploadSequence", "", "h", "Z", "closed", "Lokhttp3/OkHttpClient;", "i", "Lokhttp3/OkHttpClient;", "client", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetTransfer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetTransfer.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetTransfer\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,224:1\n375#2:225\n375#2:227\n375#2:230\n1#3:226\n1869#4,2:228\n1869#4,2:231\n*S KotlinDebug\n*F\n+ 1 StudySetTransfer.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetTransfer\n*L\n41#1:225\n129#1:227\n205#1:230\n145#1:228,2\n218#1:231,2\n*E\n"})
public final class StudySetTransfer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final StudySetViewModel model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, JsonObject, Unit> progress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ExamPrepMaterials materials;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Call> calls;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, String> grants;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final AtomicInteger uploadSequence;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public volatile boolean closed;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient client;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$api$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetTransfer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer", f = "StudySetTransfer.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {40, 59, 68}, m = HeadInterceptorKt.KEY_API, n = {"this", "id", "params", "beforeSend", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "method", "generatingContent", "this", "id", "params", "beforeSend", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "method", "operation"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetTransfer.this.api(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$api$7, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetTransfer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer$api$7", f = "StudySetTransfer.kt", i = {0, 0, 1, 1, 1, 1}, l = {86, 93}, m = "invokeSuspend", n = {"$this$withContext", "responseBody", "$this$withContext", "reader", "buffer", "total"}, s = {"L$0", "L$4", "L$0", "L$4", "L$5", "I$0"})
    @SourceDebugExtension({"SMAP\nStudySetTransfer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetTransfer.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetTransfer$api$7\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
    public static final class AnonymousClass7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ Function0<Unit> $beforeSend;
        final /* synthetic */ String $id;
        final /* synthetic */ String $method;
        final /* synthetic */ String $operation;
        final /* synthetic */ String $path;
        final /* synthetic */ Request.Builder $request;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(Function0<Unit> function0, String str, String str2, Request.Builder builder, String str3, String str4, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$beforeSend = function0;
            this.$method = str;
            this.$path = str2;
            this.$request = builder;
            this.$id = str3;
            this.$operation = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass7 anonymousClass7 = StudySetTransfer.this.new AnonymousClass7(this.$beforeSend, this.$method, this.$path, this.$request, this.$id, this.$operation, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        /* JADX WARN: Code duplicated, block: B:104:0x0261  */
        /* JADX WARN: Code duplicated, block: B:107:0x029e A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:27:0x00f2, B:29:0x00f8, B:34:0x0107, B:36:0x010d, B:38:0x011b, B:58:0x01ab, B:59:0x01b8, B:61:0x01c1, B:63:0x01ca, B:64:0x01cf, B:65:0x01d4, B:71:0x01f5, B:74:0x01fc, B:85:0x0224, B:88:0x022b, B:102:0x025b, B:105:0x0262, B:107:0x029e, B:109:0x02a2, B:111:0x02a8, B:112:0x02c0, B:114:0x02c8, B:116:0x02cc, B:118:0x02d2, B:101:0x0251, B:84:0x021a, B:119:0x02ea, B:121:0x02f4, B:123:0x02fa, B:124:0x0307, B:70:0x01eb, B:127:0x032c, B:128:0x0333, B:76:0x0201, B:78:0x0209, B:82:0x0215, B:91:0x0232, B:93:0x0238, B:95:0x0240, B:99:0x024c, B:67:0x01d7), top: B:139:0x00f2, inners: #0, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x02a2 A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:27:0x00f2, B:29:0x00f8, B:34:0x0107, B:36:0x010d, B:38:0x011b, B:58:0x01ab, B:59:0x01b8, B:61:0x01c1, B:63:0x01ca, B:64:0x01cf, B:65:0x01d4, B:71:0x01f5, B:74:0x01fc, B:85:0x0224, B:88:0x022b, B:102:0x025b, B:105:0x0262, B:107:0x029e, B:109:0x02a2, B:111:0x02a8, B:112:0x02c0, B:114:0x02c8, B:116:0x02cc, B:118:0x02d2, B:101:0x0251, B:84:0x021a, B:119:0x02ea, B:121:0x02f4, B:123:0x02fa, B:124:0x0307, B:70:0x01eb, B:127:0x032c, B:128:0x0333, B:76:0x0201, B:78:0x0209, B:82:0x0215, B:91:0x0232, B:93:0x0238, B:95:0x0240, B:99:0x024c, B:67:0x01d7), top: B:139:0x00f2, inners: #0, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:110:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:114:0x02c8 A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:27:0x00f2, B:29:0x00f8, B:34:0x0107, B:36:0x010d, B:38:0x011b, B:58:0x01ab, B:59:0x01b8, B:61:0x01c1, B:63:0x01ca, B:64:0x01cf, B:65:0x01d4, B:71:0x01f5, B:74:0x01fc, B:85:0x0224, B:88:0x022b, B:102:0x025b, B:105:0x0262, B:107:0x029e, B:109:0x02a2, B:111:0x02a8, B:112:0x02c0, B:114:0x02c8, B:116:0x02cc, B:118:0x02d2, B:101:0x0251, B:84:0x021a, B:119:0x02ea, B:121:0x02f4, B:123:0x02fa, B:124:0x0307, B:70:0x01eb, B:127:0x032c, B:128:0x0333, B:76:0x0201, B:78:0x0209, B:82:0x0215, B:91:0x0232, B:93:0x0238, B:95:0x0240, B:99:0x024c, B:67:0x01d7), top: B:139:0x00f2, inners: #0, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x02cc A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:27:0x00f2, B:29:0x00f8, B:34:0x0107, B:36:0x010d, B:38:0x011b, B:58:0x01ab, B:59:0x01b8, B:61:0x01c1, B:63:0x01ca, B:64:0x01cf, B:65:0x01d4, B:71:0x01f5, B:74:0x01fc, B:85:0x0224, B:88:0x022b, B:102:0x025b, B:105:0x0262, B:107:0x029e, B:109:0x02a2, B:111:0x02a8, B:112:0x02c0, B:114:0x02c8, B:116:0x02cc, B:118:0x02d2, B:101:0x0251, B:84:0x021a, B:119:0x02ea, B:121:0x02f4, B:123:0x02fa, B:124:0x0307, B:70:0x01eb, B:127:0x032c, B:128:0x0333, B:76:0x0201, B:78:0x0209, B:82:0x0215, B:91:0x0232, B:93:0x0238, B:95:0x0240, B:99:0x024c, B:67:0x01d7), top: B:139:0x00f2, inners: #0, #5, #6 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x02d1  */
        /* JADX WARN: Code duplicated, block: B:145:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:149:0x0193 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:151:0x01a1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:152:0x0199 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:0x0162 A[Catch: all -> 0x0034, TryCatch #3 {all -> 0x0034, blocks: (B:7:0x002f, B:43:0x0155, B:45:0x0162, B:47:0x0168, B:49:0x016d, B:52:0x0193, B:53:0x0198, B:54:0x0199, B:55:0x01a1, B:56:0x01a6, B:14:0x0055, B:42:0x0147), top: B:142:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0168 A[Catch: all -> 0x0034, TryCatch #3 {all -> 0x0034, blocks: (B:7:0x002f, B:43:0x0155, B:45:0x0162, B:47:0x0168, B:49:0x016d, B:52:0x0193, B:53:0x0198, B:54:0x0199, B:55:0x01a1, B:56:0x01a6, B:14:0x0055, B:42:0x0147), top: B:142:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:49:0x016d A[Catch: all -> 0x0034, TryCatch #3 {all -> 0x0034, blocks: (B:7:0x002f, B:43:0x0155, B:45:0x0162, B:47:0x0168, B:49:0x016d, B:52:0x0193, B:53:0x0198, B:54:0x0199, B:55:0x01a1, B:56:0x01a6, B:14:0x0055, B:42:0x0147), top: B:142:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0214  */
        /* JADX WARN: Code duplicated, block: B:87:0x022a  */
        /* JADX WARN: Code duplicated, block: B:98:0x024b  */
        public final Object invokeSuspend(Object obj) throws StudySetCreationError {
            CoroutineScope coroutineScope;
            Closeable closeableExecute;
            StudySetTransfer studySetTransfer;
            Object obj2;
            Integer numBoxInt;
            Object obj3;
            Integer num;
            JsonObject asJsonObject;
            JsonArray asJsonArray;
            Integer numBoxInt2;
            Object obj4;
            LogUtils logUtils;
            JsonElement jsonElement;
            JsonElement jsonElement2;
            JsonObject jsonObject;
            Closeable closeable;
            ResponseBody responseBody;
            String str;
            char[] cArr;
            CoroutineScope coroutineScope2;
            StudySetTransfer studySetTransfer2;
            String str2;
            Reader readerCharStream;
            int i;
            int i2;
            MainCoroutineDispatcher main;
            StudySetTransfer$api$7$2$2 studySetTransfer$api$7$2$2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 != 0) {
                    if (i3 == 1) {
                        responseBody = (ResponseBody) this.L$4;
                        str = (String) this.L$3;
                        studySetTransfer = (StudySetTransfer) this.L$2;
                        closeable = (Closeable) this.L$1;
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = this.I$0;
                        cArr = (char[]) this.L$5;
                        readerCharStream = (Reader) this.L$4;
                        str2 = (String) this.L$3;
                        studySetTransfer2 = (StudySetTransfer) this.L$2;
                        closeable = (Closeable) this.L$1;
                        coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    do {
                        CoroutineScopeKt.ensureActive(coroutineScope2);
                        if (studySetTransfer2.model.validSession()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        i2 = readerCharStream.read(cArr);
                        if (i2 >= 0) {
                            jsonObject = new JsonObject();
                            closeableExecute = closeable;
                            CloseableKt.closeFinally(closeableExecute, (Throwable) null);
                            return jsonObject;
                        }
                        i += i2;
                        if (i <= 8388608) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        String str3 = new String(cArr, 0, i2);
                        main = Dispatchers.getMain();
                        studySetTransfer$api$7$2$2 = new StudySetTransfer$api$7$2$2(studySetTransfer2, str2, str3, null);
                        this.L$0 = coroutineScope2;
                        this.L$1 = closeable;
                        this.L$2 = studySetTransfer2;
                        this.L$3 = str2;
                        this.L$4 = readerCharStream;
                        this.L$5 = cArr;
                        this.I$0 = i;
                        this.label = 2;
                    } while (BuildersKt.withContext(main, studySetTransfer$api$7$2$2, this) != coroutine_suspended);
                    return coroutine_suspended;
                }
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                CoroutineScopeKt.ensureActive(coroutineScope);
                if (!StudySetTransfer.this.model.validSession()) {
                    throw new IllegalStateException("Check failed.");
                }
                this.$beforeSend.invoke();
                Interceptor interceptorInterceptorFor = StudySetQaFaults.INSTANCE.interceptorFor(this.$method, this.$path, StudySetTransfer.this.model.getUid());
                Call callNewCall = (interceptorInterceptorFor == null ? StudySetTransfer.this.client : StudySetTransfer.this.client.newBuilder().addInterceptor(interceptorInterceptorFor).build()).newCall(this.$request.build());
                StudySetTransfer.this.calls.put(this.$id, callNewCall);
                callNewCall.timeout().timeout(10L, TimeUnit.MINUTES);
                String str4 = this.$operation;
                if (str4 != null) {
                    LogUtils.INSTANCE.debugInfo("StudySetRequest", "operation=" + str4 + " stage=send");
                }
                try {
                    closeableExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                    studySetTransfer = StudySetTransfer.this;
                    String str5 = this.$operation;
                    String str6 = this.$path;
                    String str7 = this.$id;
                    try {
                        ResponseBody responseBodyBody = closeableExecute.body();
                        if (responseBodyBody == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        String strHeader$default = Response.header$default(closeableExecute, "Content-Type", (String) null, 2, (Object) null);
                        if (strHeader$default == null) {
                            strHeader$default = "";
                        }
                        if (!closeableExecute.isSuccessful() || !StringsKt.contains$default(strHeader$default, "text/event-stream", false, 2, (Object) null)) {
                            Reader readerCharStream2 = responseBodyBody.charStream();
                            StringBuilder sb = new StringBuilder();
                            char[] cArr2 = new char[8192];
                            while (true) {
                                CoroutineScopeKt.ensureActive(coroutineScope);
                                int i4 = readerCharStream2.read(cArr2);
                                if (i4 < 0) {
                                    if (str5 != null) {
                                        try {
                                            Result.Companion companion = Result.Companion;
                                            obj2 = Result.constructor-impl(JsonParser.parseString(sb.toString()).getAsJsonObject());
                                        } catch (Throwable th) {
                                            Result.Companion companion2 = Result.Companion;
                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                        if (Result.isFailure-impl(obj2)) {
                                            obj2 = null;
                                        }
                                        JsonObject jsonObject2 = (JsonObject) obj2;
                                        if (jsonObject2 != null) {
                                            try {
                                                JsonElement jsonElement3 = jsonObject2.get("code");
                                                if (jsonElement3 != null) {
                                                    numBoxInt = Boxing.boxInt(jsonElement3.getAsInt());
                                                } else {
                                                    numBoxInt = null;
                                                }
                                                obj3 = Result.constructor-impl(numBoxInt);
                                            } catch (Throwable th2) {
                                                Result.Companion companion3 = Result.Companion;
                                                obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                                            }
                                            if (Result.isFailure-impl(obj3)) {
                                                obj3 = null;
                                            }
                                            num = (Integer) obj3;
                                            if (jsonObject2 != null) {
                                                try {
                                                    asJsonObject = jsonObject2.getAsJsonObject(DataSchemeDataSource.SCHEME_DATA);
                                                    if (asJsonObject != null || (asJsonArray = asJsonObject.getAsJsonArray("cards")) == null) {
                                                        numBoxInt2 = null;
                                                    } else {
                                                        numBoxInt2 = Boxing.boxInt(asJsonArray.size());
                                                    }
                                                    obj4 = Result.constructor-impl(numBoxInt2);
                                                } catch (Throwable th3) {
                                                    Result.Companion companion4 = Result.Companion;
                                                    obj4 = Result.constructor-impl(ResultKt.createFailure(th3));
                                                }
                                                if (Result.isFailure-impl(obj4)) {
                                                    obj4 = null;
                                                }
                                                logUtils = LogUtils.INSTANCE;
                                                logUtils.debugInfo("StudySetRequest", "operation=" + str5 + " stage=response http=" + closeableExecute.code() + " code=" + num + " cards=" + ((Integer) obj4));
                                                if (Intrinsics.areEqual(str5, "deck_detail")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement2 = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement2 = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=deck_detail stage=generation " + studySetGenerationDiagnostics.summary(jsonElement2));
                                                }
                                                if (Intrinsics.areEqual(str5, "resource_status")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics2 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=resource_status stage=generation " + studySetGenerationDiagnostics2.extensions(jsonElement));
                                                }
                                            } else {
                                                numBoxInt2 = null;
                                                obj4 = Result.constructor-impl(numBoxInt2);
                                                if (Result.isFailure-impl(obj4)) {
                                                    obj4 = null;
                                                }
                                                logUtils = LogUtils.INSTANCE;
                                                logUtils.debugInfo("StudySetRequest", "operation=" + str5 + " stage=response http=" + closeableExecute.code() + " code=" + num + " cards=" + ((Integer) obj4));
                                                if (Intrinsics.areEqual(str5, "deck_detail")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics3 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement2 = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement2 = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=deck_detail stage=generation " + studySetGenerationDiagnostics3.summary(jsonElement2));
                                                }
                                                if (Intrinsics.areEqual(str5, "resource_status")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics4 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=resource_status stage=generation " + studySetGenerationDiagnostics4.extensions(jsonElement));
                                                }
                                            }
                                        } else {
                                            numBoxInt = null;
                                            obj3 = Result.constructor-impl(numBoxInt);
                                            if (Result.isFailure-impl(obj3)) {
                                                obj3 = null;
                                            }
                                            num = (Integer) obj3;
                                            if (jsonObject2 != null) {
                                                asJsonObject = jsonObject2.getAsJsonObject(DataSchemeDataSource.SCHEME_DATA);
                                                if (asJsonObject != null) {
                                                    numBoxInt2 = null;
                                                } else {
                                                    numBoxInt2 = null;
                                                }
                                                obj4 = Result.constructor-impl(numBoxInt2);
                                                if (Result.isFailure-impl(obj4)) {
                                                    obj4 = null;
                                                }
                                                logUtils = LogUtils.INSTANCE;
                                                logUtils.debugInfo("StudySetRequest", "operation=" + str5 + " stage=response http=" + closeableExecute.code() + " code=" + num + " cards=" + ((Integer) obj4));
                                                if (Intrinsics.areEqual(str5, "deck_detail")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics5 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement2 = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement2 = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=deck_detail stage=generation " + studySetGenerationDiagnostics5.summary(jsonElement2));
                                                }
                                                if (Intrinsics.areEqual(str5, "resource_status")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics6 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=resource_status stage=generation " + studySetGenerationDiagnostics6.extensions(jsonElement));
                                                }
                                            } else {
                                                numBoxInt2 = null;
                                                obj4 = Result.constructor-impl(numBoxInt2);
                                                if (Result.isFailure-impl(obj4)) {
                                                    obj4 = null;
                                                }
                                                logUtils = LogUtils.INSTANCE;
                                                logUtils.debugInfo("StudySetRequest", "operation=" + str5 + " stage=response http=" + closeableExecute.code() + " code=" + num + " cards=" + ((Integer) obj4));
                                                if (Intrinsics.areEqual(str5, "deck_detail")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics7 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement2 = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement2 = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=deck_detail stage=generation " + studySetGenerationDiagnostics7.summary(jsonElement2));
                                                }
                                                if (Intrinsics.areEqual(str5, "resource_status")) {
                                                    StudySetGenerationDiagnostics studySetGenerationDiagnostics8 = StudySetGenerationDiagnostics.INSTANCE;
                                                    if (jsonObject2 != null) {
                                                        jsonElement = jsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
                                                    } else {
                                                        jsonElement = null;
                                                    }
                                                    logUtils.debugInfo("StudySetRequest", "operation=resource_status stage=generation " + studySetGenerationDiagnostics8.extensions(jsonElement));
                                                }
                                            }
                                        }
                                    }
                                    if (Intrinsics.areEqual(str6, "/v1/upload/batch-presigned-url") && closeableExecute.isSuccessful()) {
                                        String string = sb.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        studySetTransfer.c(string);
                                    }
                                    jsonObject = new JsonObject();
                                    jsonObject.addProperty("status", Boxing.boxInt(closeableExecute.code()));
                                    jsonObject.addProperty("contentType", strHeader$default);
                                    jsonObject.addProperty(TtmlNode.TAG_BODY, sb.toString());
                                    break;
                                }
                                if (sb.length() + i4 > 8388608) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                sb.append(cArr2, 0, i4);
                            }
                        } else {
                            MainCoroutineDispatcher main2 = Dispatchers.getMain();
                            StudySetTransfer$api$7$2$1 studySetTransfer$api$7$2$1 = new StudySetTransfer$api$7$2$1(studySetTransfer, str7, closeableExecute, strHeader$default, null);
                            this.L$0 = coroutineScope;
                            this.L$1 = closeableExecute;
                            this.L$2 = studySetTransfer;
                            this.L$3 = str7;
                            this.L$4 = responseBodyBody;
                            this.label = 1;
                            if (BuildersKt.withContext(main2, studySetTransfer$api$7$2$1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            closeable = closeableExecute;
                            responseBody = responseBodyBody;
                            str = str7;
                        }
                        CloseableKt.closeFinally(closeableExecute, (Throwable) null);
                        return jsonObject;
                    } catch (Throwable th4) {
                        th = th4;
                        Throwable th5 = th;
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            CloseableKt.closeFinally(closeableExecute, th5);
                            throw th6;
                        }
                    }
                } catch (BusinessHttpAuthException unused) {
                    throw new StudySetCreationError("UNAUTHORIZED", true);
                }
                cArr = new char[8192];
                coroutineScope2 = coroutineScope;
                studySetTransfer2 = studySetTransfer;
                str2 = str;
                readerCharStream = responseBody.charStream();
                i = 0;
                do {
                    CoroutineScopeKt.ensureActive(coroutineScope2);
                    if (studySetTransfer2.model.validSession()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    i2 = readerCharStream.read(cArr);
                    if (i2 >= 0) {
                        jsonObject = new JsonObject();
                        closeableExecute = closeable;
                        CloseableKt.closeFinally(closeableExecute, (Throwable) null);
                        return jsonObject;
                    }
                    i += i2;
                    if (i <= 8388608) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String str8 = new String(cArr, 0, i2);
                    main = Dispatchers.getMain();
                    studySetTransfer$api$7$2$2 = new StudySetTransfer$api$7$2$2(studySetTransfer2, str2, str8, null);
                    this.L$0 = coroutineScope2;
                    this.L$1 = closeable;
                    this.L$2 = studySetTransfer2;
                    this.L$3 = str2;
                    this.L$4 = readerCharStream;
                    this.L$5 = cArr;
                    this.I$0 = i;
                    this.label = 2;
                } while (BuildersKt.withContext(main, studySetTransfer$api$7$2$2, this) != coroutine_suspended);
                return coroutine_suspended;
            } catch (Throwable th7) {
                th = th7;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$beforeHttp$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetTransfer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer", f = "StudySetTransfer.kt", i = {0}, l = {128}, m = "beforeHttp", n = {"this"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetTransfer.this.beforeHttp(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$upload$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetTransfer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer", f = "StudySetTransfer.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {161, 162}, m = "upload", n = {"this", "id", "stage", "responseStatus", "url", "fileUrl", "attempt", "this", "stage", "responseStatus", "attempt"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetTransfer.this.upload(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$upload$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetTransfer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer$upload$2", f = "StudySetTransfer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nStudySetTransfer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetTransfer.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetTransfer$upload$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonObject>, Object> {
        final /* synthetic */ int $attempt;
        final /* synthetic */ File $file;
        final /* synthetic */ String $fileUrl;
        final /* synthetic */ String $id;
        final /* synthetic */ String $mime;
        final /* synthetic */ Ref.ObjectRef<Integer> $responseStatus;
        final /* synthetic */ Ref.ObjectRef<String> $stage;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StudySetTransfer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<String> objectRef, int i, StudySetTransfer studySetTransfer, String str, String str2, String str3, File file, Ref.ObjectRef<Integer> objectRef2, String str4, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$stage = objectRef;
            this.$attempt = i;
            this.this$0 = studySetTransfer;
            this.$url = str;
            this.$id = str2;
            this.$mime = str3;
            this.$file = file;
            this.$responseStatus = objectRef2;
            this.$fileUrl = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$stage, this.$attempt, this.this$0, this.$url, this.$id, this.$mime, this.$file, this.$responseStatus, this.$fileUrl, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$stage.element = "write";
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("StudySetUpload", "attempt=" + this.$attempt + " operation=put stage=send");
            final String str = this.$mime;
            final File file = this.$file;
            final Ref.ObjectRef<String> objectRef = this.$stage;
            final int i = this.$attempt;
            final StudySetTransfer studySetTransfer = this.this$0;
            final String str2 = this.$id;
            Call callNewCall = this.this$0.client.newCall(new Request.Builder().url(this.$url).put(new RequestBody() { // from class: com.mathsolvenow.panda.ui.studyset.StudySetTransfer$upload$2$body$1
                public long contentLength() {
                    return file.length();
                }

                public MediaType contentType() {
                    return MediaType.Companion.get(str);
                }

                public void writeTo(BufferedSink sink) {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    FileInputStream fileInputStream = new FileInputStream(file);
                    StudySetTransfer studySetTransfer2 = studySetTransfer;
                    File file2 = file;
                    String str3 = str2;
                    try {
                        byte[] bArr = new byte[C.DEFAULT_BUFFER_SEGMENT_SIZE];
                        long j = 0;
                        long j2 = 0;
                        while (!studySetTransfer2.closed && studySetTransfer2.model.validSession()) {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 < 0) {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                objectRef.element = "await_response";
                                LogUtils.INSTANCE.debugInfo("StudySetUpload", "attempt=" + i + " operation=put stage=bytes_written");
                                return;
                            }
                            sink.write(bArr, 0, i2);
                            j += (long) i2;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - j2 > 150 || j == file2.length()) {
                                BuildersKt.launch$default(studySetTransfer2.scope, (CoroutineContext) null, (CoroutineStart) null, new StudySetTransfer$upload$2$body$1$writeTo$1$1(studySetTransfer2, str3, j, file2, null), 3, (Object) null);
                                j2 = jCurrentTimeMillis;
                            }
                        }
                        throw new IllegalStateException("Check failed.");
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileInputStream, th);
                            throw th2;
                        }
                    }
                }
            }).tag(BusinessHttpIdentity.class, new BusinessHttpIdentity(this.this$0.model.getUid(), new StudySetTransfer$upload$2$call$1(this.this$0.model))).build());
            this.this$0.calls.put(this.$id, callNewCall);
            callNewCall.timeout().timeout(10L, TimeUnit.MINUTES);
            Response responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
            Ref.ObjectRef<Integer> objectRef2 = this.$responseStatus;
            Ref.ObjectRef<String> objectRef3 = this.$stage;
            int i2 = this.$attempt;
            try {
                objectRef2.element = Boxing.boxInt(responseExecute.code());
                objectRef3.element = "response";
                logUtils.debugInfo("StudySetUpload", "attempt=" + i2 + " operation=put stage=response http=" + responseExecute.code());
                if (!responseExecute.isSuccessful()) {
                    try {
                        Result.Companion companion = Result.Companion;
                        obj2 = Result.constructor-impl(StudySetUploadDiagnostics.INSTANCE.storageCode(responseExecute.peekBody(4096L).string()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = "UNKNOWN";
                    }
                    LogUtils.INSTANCE.debugInfo("StudySetUpload", "attempt=" + i2 + " operation=put stage=rejected http=" + responseExecute.code() + " code=" + ((String) obj2));
                }
                if (!responseExecute.isSuccessful()) {
                    throw new IllegalStateException("Check failed.");
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(responseExecute, (Throwable) null);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("fileUrl", this.$fileUrl);
                return jsonObject;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(responseExecute, th2);
                    throw th3;
                }
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonObject> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StudySetTransfer(@NotNull Context context, @NotNull StudySetViewModel studySetViewModel, @NotNull Function2<? super String, ? super JsonObject, Unit> function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(studySetViewModel, "model");
        Intrinsics.checkNotNullParameter(function2, "progress");
        this.model = studySetViewModel;
        this.progress = function2;
        this.materials = new ExamPrepMaterials(context, true);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.calls = new ConcurrentHashMap<>();
        this.grants = new ConcurrentHashMap<>();
        this.uploadSequence = new AtomicInteger();
        this.client = AppBusinessNetwork.INSTANCE.getClient();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object api$default(StudySetTransfer studySetTransfer, String str, JsonObject jsonObject, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.e2
                public final Object invoke() {
                    return StudySetTransfer.b();
                }
            };
        }
        return studySetTransfer.api(str, jsonObject, function0, continuation);
    }

    public static final Unit b() {
        return Unit.INSTANCE;
    }

    public final void afterHttp(@NotNull Request request, @NotNull BusinessHttpResponse response) {
        int status;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!this.model.validSession() || !Intrinsics.areEqual(request.method(), "POST") || 200 > (status = response.getStatus()) || status >= 300) {
            return;
        }
        if (Intrinsics.areEqual(StringsKt.substringBefore$default(request.url().toString(), '?', (String) null, 2, (Object) null), StringsKt.trimEnd(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL(), new char[]{'/'}) + "/v1/upload/batch-presigned-url")) {
            c(response.getBody());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0274  */
    /* JADX WARN: Code duplicated, block: B:103:0x0277  */
    /* JADX WARN: Code duplicated, block: B:106:0x02a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x02a9 A[PHI: r2
  0x02a9: PHI (r2v33 java.lang.Object) = (r2v27 java.lang.Object), (r2v1 java.lang.Object) binds: [B:105:0x02a6, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:108:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:48:0x0143  */
    /* JADX WARN: Code duplicated, block: B:51:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x014f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x015b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164  */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:66:0x017d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0192  */
    /* JADX WARN: Code duplicated, block: B:70:0x0194  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x0246  */
    /* JADX WARN: Code duplicated, block: B:93:0x024a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0198, please report this as an issue */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object api(@org.jetbrains.annotations.NotNull java.lang.String r28, @org.jetbrains.annotations.NotNull com.google.gson.JsonObject r29, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r30, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.google.gson.JsonObject> r31) throws com.mathsolvenow.panda.ui.studyset.StudySetCreationError {
        /*
            Method dump skipped, instruction units count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.studyset.StudySetTransfer.api(java.lang.String, com.google.gson.JsonObject, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object beforeHttp(@NotNull Request request, @NotNull Continuation<? super BusinessHttpResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        StudySetTransfer studySetTransfer;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRefreshMembership = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshMembership);
            HttpUrl httpUrl = HttpUrl.Companion.get(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL());
            if (!Intrinsics.areEqual(request.url().scheme(), httpUrl.scheme()) || !Intrinsics.areEqual(request.url().host(), httpUrl.host()) || request.url().port() != httpUrl.port() || !StudySetNetworkPolicy.INSTANCE.requiresMembership(request.method(), request.url().encodedPath()) || this.model.canBypassStudySetMembership(request.method(), request.url().encodedPath())) {
                return null;
            }
            StudySetViewModel studySetViewModel = this.model;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objRefreshMembership = studySetViewModel.refreshMembership(true, anonymousClass1);
            if (objRefreshMembership == coroutine_suspended) {
                return coroutine_suspended;
            }
            studySetTransfer = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            studySetTransfer = (StudySetTransfer) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRefreshMembership);
        }
        boolean zBooleanValue = ((Boolean) objRefreshMembership).booleanValue();
        JobKt.ensureActive(anonymousClass1.getContext());
        if (!studySetTransfer.model.validSession()) {
            throw new IllegalStateException("Check failed.");
        }
        if (zBooleanValue) {
            return null;
        }
        return new BusinessHttpResponse(403, MapsKt.mapOf(TuplesKt.to("content-type", "application/json")), "{\"code\":403,\"message\":\"Membership required\"}");
    }

    public final void c(String raw) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(raw).getAsJsonObject().getAsJsonObject(DataSchemeDataSource.SCHEME_DATA).getAsJsonArray("urls"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonArray jsonArray = (JsonArray) obj;
        if (jsonArray != null) {
            Iterator it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
                Intrinsics.checkNotNull(asJsonObject);
                String strD = d(asJsonObject, "uploadUrl");
                String strD2 = d(asJsonObject, "fileUrl");
                if (strD != null && strD2 != null && StudySetNetworkPolicy.INSTANCE.uploadUrl(strD)) {
                    this.grants.put(strD, strD2);
                }
            }
        }
    }

    public final void cancel(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Call callRemove = this.calls.remove(id);
        if (callRemove != null) {
            callRemove.cancel();
        }
    }

    public final void cancelAll() {
        Collection<Call> collectionValues = this.calls.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((Call) it.next()).cancel();
        }
        this.calls.clear();
    }

    public final void close() {
        this.closed = true;
        cancelAll();
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.grants.clear();
        this.materials.close();
    }

    public final String d(JsonObject jsonObject, String str) {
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

    @NotNull
    public final ExamPrepMaterials getMaterials() {
        return this.materials;
    }

    public final void releaseCall(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.calls.remove(id);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x012b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x012c A[PHI: r2
  0x012c: PHI (r2v21 java.lang.Object) = (r2v8 java.lang.Object), (r2v1 java.lang.Object) binds: [B:36:0x0129, B:13:0x0045] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0183  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Nullable
    public final Object upload(@NotNull String str, @NotNull JsonObject jsonObject, @NotNull Continuation<? super JsonObject> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        StudySetTransfer studySetTransfer;
        int i;
        Ref.ObjectRef objectRef3;
        String str2;
        String str3;
        String str4;
        StudySetTransfer studySetTransfer2;
        String strFailure;
        Integer num;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = anonymousClass1.I$0;
                String str5 = (String) anonymousClass1.L$5;
                String str6 = (String) anonymousClass1.L$4;
                objectRef2 = (Ref.ObjectRef) anonymousClass1.L$3;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) anonymousClass1.L$2;
                String str7 = (String) anonymousClass1.L$1;
                StudySetTransfer studySetTransfer3 = (StudySetTransfer) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    str3 = str5;
                    str2 = str6;
                    objectRef = objectRef4;
                    str4 = str7;
                    studySetTransfer2 = studySetTransfer3;
                    try {
                        Pair pair = (Pair) objWithContext;
                        File file = (File) pair.component1();
                        String str8 = (String) pair.component2();
                        CoroutineDispatcher io = Dispatchers.getIO();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(objectRef, i, studySetTransfer2, str2, str4, str8, file, objectRef2, str3, null);
                        anonymousClass1.L$0 = studySetTransfer2;
                        anonymousClass1.L$1 = objectRef;
                        anonymousClass1.L$2 = objectRef2;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.label = 2;
                        objWithContext = BuildersKt.withContext(io, anonymousClass2, anonymousClass1);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWithContext;
                    } catch (Exception e) {
                        e = e;
                        objectRef3 = objectRef2;
                        studySetTransfer = studySetTransfer2;
                    }
                } catch (Exception e2) {
                    e = e2;
                    objectRef3 = objectRef2;
                    objectRef = objectRef4;
                    studySetTransfer = studySetTransfer3;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = anonymousClass1.I$0;
                objectRef3 = (Ref.ObjectRef) anonymousClass1.L$2;
                objectRef = (Ref.ObjectRef) anonymousClass1.L$1;
                studySetTransfer = (StudySetTransfer) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    return objWithContext;
                } catch (Exception e3) {
                    e = e3;
                }
            }
            boolean zIsActive = JobKt.isActive(anonymousClass1.getContext());
            boolean z = false;
            boolean z2 = (zIsActive && !studySetTransfer.closed && studySetTransfer.model.validSession()) ? false : true;
            if (z2 || (num = (Integer) objectRef3.element) == null) {
                strFailure = StudySetUploadDiagnostics.INSTANCE.failure(e, z2);
            } else {
                int iIntValue = num.intValue();
                if (200 <= iIntValue && iIntValue < 300) {
                    z = true;
                }
                if (!z) {
                    strFailure = "HTTP_REJECTED";
                } else {
                    strFailure = StudySetUploadDiagnostics.INSTANCE.failure(e, z2);
                }
            }
            LogUtils.INSTANCE.debugInfo("StudySetUpload", "attempt=" + i + " operation=put stage=" + objectRef.element + " outcome=error http=" + objectRef3.element + " code=" + strFailure);
            throw e;
        }
        ResultKt.throwOnFailure(objWithContext);
        int iIncrementAndGet = this.uploadSequence.incrementAndGet();
        objectRef = new Ref.ObjectRef();
        objectRef.element = "prepare";
        objectRef2 = new Ref.ObjectRef();
        LogUtils.INSTANCE.debugInfo("StudySetUpload", "attempt=" + iIncrementAndGet + " operation=put stage=prepare");
        try {
            String strD = d(jsonObject, "uploadUrl");
            if (strD == null) {
                throw new IllegalStateException("url");
            }
            String str9 = this.grants.get(strD);
            if (str9 == null) {
                throw new IllegalStateException("grant");
            }
            String strD2 = d(jsonObject, "handle");
            if (strD2 == null) {
                throw new IllegalStateException("handle");
            }
            ExamPrepMaterials examPrepMaterials = this.materials;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.L$2 = objectRef;
            anonymousClass1.L$3 = objectRef2;
            anonymousClass1.L$4 = strD;
            anonymousClass1.L$5 = str9;
            anonymousClass1.I$0 = iIncrementAndGet;
            anonymousClass1.label = 1;
            Object objUploadFile = examPrepMaterials.uploadFile(strD2, anonymousClass1);
            if (objUploadFile == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = iIncrementAndGet;
            str2 = strD;
            str3 = str9;
            str4 = str;
            objWithContext = objUploadFile;
            studySetTransfer2 = this;
            Pair pair2 = (Pair) objWithContext;
            File file2 = (File) pair2.component1();
            String str10 = (String) pair2.component2();
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AnonymousClass2 anonymousClass3 = new AnonymousClass2(objectRef, i, studySetTransfer2, str2, str4, str10, file2, objectRef2, str3, null);
            anonymousClass1.L$0 = studySetTransfer2;
            anonymousClass1.L$1 = objectRef;
            anonymousClass1.L$2 = objectRef2;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.L$5 = null;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 2;
            objWithContext = BuildersKt.withContext(io2, anonymousClass3, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            return objWithContext;
        } catch (Exception e4) {
            e = e4;
            studySetTransfer = this;
            i = iIncrementAndGet;
            objectRef3 = objectRef2;
        }
    }
}
