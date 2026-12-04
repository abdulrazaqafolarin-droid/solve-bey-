package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mathsolvenow.web.enhance.business.BusinessHttpIdentity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ExamPrepRequests.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\b\b\u0000\u0018\u0000 72\u00020\u0001:\u00017BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0006008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRequests;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lokhttp3/OkHttpClient;", "client", "", "solvingBase", "uid", "Lkotlin/Function0;", "", "current", "Lkotlin/Function1;", "", "send", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "materials", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lokhttp3/OkHttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;)V", "Lcom/google/gson/JsonObject;", "message", "accept", "(Lcom/google/gson/JsonObject;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", TtmlNode.TAG_BODY, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "id", "payload", "Lcom/google/gson/JsonElement;", "a", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineScope;", "Lokhttp3/OkHttpClient;", "c", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "Lkotlin/jvm/functions/Function0;", "f", "Lkotlin/jvm/functions/Function1;", "g", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "", "Lkotlinx/coroutines/Job;", "h", "Ljava/util/Map;", "jobs", "", "i", "Ljava/util/Set;", "seen", "j", "Z", "closed", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepRequests.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRequests\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1#2:121\n1740#3,3:122\n1869#3,2:125\n*S KotlinDebug\n*F\n+ 1 ExamPrepRequests.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRequests\n*L\n63#1:122,3\n117#1:125,2\n*E\n"})
public final class ExamPrepRequests {

    @NotNull
    public static final String HANDLER = "SolvelyEPRequests";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient client;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String solvingBase;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String uid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> current;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> send;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ExamPrepMaterials materials;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Job> jobs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Set<String> seen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    /* JADX WARN: Multi-variable type inference failed */
    public ExamPrepRequests(@NotNull CoroutineScope coroutineScope, @NotNull OkHttpClient okHttpClient, @NotNull String str, @NotNull String str2, @NotNull Function0<Boolean> function0, @NotNull Function1<? super String, Unit> function1, @NotNull ExamPrepMaterials examPrepMaterials) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        Intrinsics.checkNotNullParameter(str, "solvingBase");
        Intrinsics.checkNotNullParameter(str2, "uid");
        Intrinsics.checkNotNullParameter(function0, "current");
        Intrinsics.checkNotNullParameter(function1, "send");
        Intrinsics.checkNotNullParameter(examPrepMaterials, "materials");
        this.scope = coroutineScope;
        this.client = okHttpClient;
        this.solvingBase = str;
        this.uid = str2;
        this.current = function0;
        this.send = function1;
        this.materials = examPrepMaterials;
        this.jobs = new LinkedHashMap();
        this.seen = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object a(final String str, JsonObject jsonObject, Continuation<? super JsonElement> continuation) {
        ExamPrepRequests$execute$1 examPrepRequests$execute$1;
        final ExamPrepRequests examPrepRequests;
        if (continuation instanceof ExamPrepRequests$execute$1) {
            examPrepRequests$execute$1 = (ExamPrepRequests$execute$1) continuation;
            int i = examPrepRequests$execute$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                examPrepRequests$execute$1.label = i - Integer.MIN_VALUE;
            } else {
                examPrepRequests$execute$1 = new ExamPrepRequests$execute$1(this, continuation);
            }
        } else {
            examPrepRequests$execute$1 = new ExamPrepRequests$execute$1(this, continuation);
        }
        Object objBody = examPrepRequests$execute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = examPrepRequests$execute$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) examPrepRequests$execute$1.L$1;
                examPrepRequests = (ExamPrepRequests) examPrepRequests$execute$1.L$0;
                ResultKt.throwOnFailure(objBody);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objBody);
            }
        }
        ResultKt.throwOnFailure(objBody);
        if (!((Boolean) this.current.invoke()).booleanValue() || this.closed) {
            throw new IllegalStateException("Check failed.");
        }
        Set setKeySet = jsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        Set set = setKeySet;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual((String) it.next(), "handle")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        ExamPrepMaterials examPrepMaterials = this.materials;
        examPrepRequests$execute$1.L$0 = this;
        examPrepRequests$execute$1.L$1 = str;
        examPrepRequests$execute$1.label = 1;
        objBody = examPrepMaterials.body(jsonObject, examPrepRequests$execute$1);
        if (objBody == coroutine_suspended) {
            return coroutine_suspended;
        }
        examPrepRequests = this;
        final RequestBody requestBody = (RequestBody) objBody;
        Call callNewCall = examPrepRequests.client.newCall(new Request.Builder().url(StringsKt.trimEnd(examPrepRequests.solvingBase, new char[]{'/'}) + "/common/files/upload").tag(BusinessHttpIdentity.class, new BusinessHttpIdentity(examPrepRequests.uid, examPrepRequests.current)).post(new RequestBody() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$requestBody$1
            public long contentLength() {
                return requestBody.contentLength();
            }

            public MediaType contentType() {
                return requestBody.contentType();
            }

            public void writeTo(final BufferedSink sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                final Ref.LongRef longRef = new Ref.LongRef();
                final Ref.LongRef longRef2 = new Ref.LongRef();
                final long jContentLength = contentLength();
                final ExamPrepRequests examPrepRequests2 = examPrepRequests;
                final String str2 = str;
                BufferedSink bufferedSinkBuffer = Okio.buffer(new ForwardingSink(sink) { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1
                    public void write(Buffer source, long byteCount) {
                        Intrinsics.checkNotNullParameter(source, "source");
                        super.write(source, byteCount);
                        longRef.element += byteCount;
                        long jNanoTime = System.nanoTime();
                        Ref.LongRef longRef3 = longRef;
                        if (longRef3.element == jContentLength || jNanoTime - longRef2.element >= 100000000) {
                            longRef2.element = jNanoTime;
                            BuildersKt.launch$default(examPrepRequests2.scope, Dispatchers.getMain(), (CoroutineStart) null, new ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1(examPrepRequests2, str2, longRef3.element, jContentLength, null), 2, (Object) null);
                        }
                    }
                });
                requestBody.writeTo(bufferedSinkBuffer);
                bufferedSinkBuffer.flush();
            }
        }).build());
        callNewCall.timeout().timeout(60L, TimeUnit.SECONDS);
        ExamPrepRequests$execute$3 examPrepRequests$execute$3 = new ExamPrepRequests$execute$3(callNewCall, examPrepRequests, null);
        examPrepRequests$execute$1.L$0 = null;
        examPrepRequests$execute$1.L$1 = null;
        examPrepRequests$execute$1.label = 2;
        objBody = CoroutineScopeKt.coroutineScope(examPrepRequests$execute$3, examPrepRequests$execute$1);
        return objBody == coroutine_suspended ? coroutine_suspended : objBody;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x010f  */
    public final void accept(@NotNull JsonObject message) {
        Object obj;
        Object obj2;
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(message.get("requestId").getAsString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null && new Regex("[A-Za-z0-9_-]{1,120}").matches(str) && !this.closed && ((Boolean) this.current.invoke()).booleanValue()) {
            JsonElement jsonElement = message.get("type");
            if (Intrinsics.areEqual(jsonElement != null ? jsonElement.getAsString() : null, "cancelRequest")) {
                Job jobRemove = this.jobs.remove(str);
                if (jobRemove != null) {
                    Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                    return;
                }
                return;
            }
            JsonElement jsonElement2 = message.get("type");
            if (!Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.getAsString() : null, "request") || this.seen.contains(str)) {
                return;
            }
            if (this.seen.size() >= 4096 || this.jobs.size() >= 16) {
                b(WebkitBridgeScripts.INSTANCE.failure(str, "BUSY", "Too many requests"));
                return;
            }
            this.seen.add(str);
            try {
                obj2 = Result.constructor-impl(message.get("operation").getAsString());
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            String str2 = (String) obj2;
            if (!CollectionsKt.contains(SetsKt.setOf(new String[]{"uploadMaterial", "releaseMaterials"}), str2)) {
                b(WebkitBridgeScripts.INSTANCE.failure(str, "UNSUPPORTED_OPERATION", "Unsupported material operation"));
                return;
            }
            JsonElement jsonElement3 = message.get("payload");
            if (jsonElement3 == null) {
                jsonObject = new JsonObject();
            } else {
                JsonElement jsonElement4 = jsonElement3.isJsonObject() ? jsonElement3 : null;
                if (jsonElement4 == null || (jsonObject = jsonElement4.getAsJsonObject()) == null) {
                    jsonObject = new JsonObject();
                }
            }
            Job jobLaunch$default = BuildersKt.launch$default(this.scope, (CoroutineContext) null, CoroutineStart.LAZY, new ExamPrepRequests$accept$job$1(str2, this, jsonObject, str, null), 1, (Object) null);
            this.jobs.put(str, jobLaunch$default);
            jobLaunch$default.start();
        }
    }

    public final void b(JsonObject body) {
        if (this.closed || !((Boolean) this.current.invoke()).booleanValue()) {
            return;
        }
        this.send.invoke(WebkitBridgeScripts.INSTANCE.resolverCall(HANDLER, body));
    }

    public final void close() {
        this.closed = true;
        Iterator it = CollectionsKt.toList(this.jobs.values()).iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        this.jobs.clear();
        this.materials.close();
    }
}
