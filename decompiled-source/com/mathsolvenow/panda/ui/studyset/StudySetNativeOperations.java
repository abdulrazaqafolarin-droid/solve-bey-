package com.mathsolvenow.panda.ui.studyset;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetNativeOperations.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0010\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u0004\u0018\u00010\u0007*\u00020(2\u0006\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00102R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00102R\u0014\u00107\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00070A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CRT\u0010J\u001aB\u0012\f\u0012\n F*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n F*\u0004\u0018\u00010G0G F* \u0012\f\u0012\n F*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n F*\u0004\u0018\u00010G0G\u0018\u00010E0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0011\u0010Q\u001a\u00020N8F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations;", "", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "model", "Lkotlin/Function1;", "", "", "send", "Lkotlin/Function2;", "pick", "cancelPick", "<init>", "(Landroid/content/Context;Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Lokhttp3/Request;", "request", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "beforeHttp", "(Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "afterHttp", "(Lokhttp3/Request;Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;)V", "raw", "handle", "(Ljava/lang/String;)V", "id", "Lcom/google/gson/JsonElement;", "value", "result", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "code", "failure", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "Landroid/webkit/WebResourceResponse;", "localResource", "(Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lcom/google/gson/JsonObject;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "key", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)V", "e", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "Lkotlin/jvm/functions/Function1;", "c", "Lkotlin/jvm/functions/Function2;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetTransfer;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetTransfer;", "transfer", "Lkotlinx/coroutines/CoroutineScope;", "f", "Lkotlinx/coroutines/CoroutineScope;", "scope", "", "Lkotlinx/coroutines/Job;", "g", "Ljava/util/Map;", "jobs", "", "h", "Ljava/util/Set;", "seen", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "", "i", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "previewReads", "j", "Z", "closed", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "getMaterials", "()Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "materials", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetNativeOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetNativeOperations.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,116:1\n1#2:117\n295#3,2:118\n*S KotlinDebug\n*F\n+ 1 StudySetNativeOperations.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations\n*L\n88#1:118,2\n*E\n"})
public final class StudySetNativeOperations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final StudySetViewModel model;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> send;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, String, Unit> pick;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> cancelPick;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final StudySetTransfer transfer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Job> jobs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Set<String> seen;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ConcurrentHashMap.KeySetView<String, Boolean> previewReads;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    /* JADX WARN: Multi-variable type inference failed */
    public StudySetNativeOperations(@NotNull Context context, @NotNull StudySetViewModel studySetViewModel, @NotNull Function1<? super String, Unit> function1, @NotNull Function2<? super String, ? super String, Unit> function2, @NotNull Function1<? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(studySetViewModel, "model");
        Intrinsics.checkNotNullParameter(function1, "send");
        Intrinsics.checkNotNullParameter(function2, "pick");
        Intrinsics.checkNotNullParameter(function3, "cancelPick");
        this.model = studySetViewModel;
        this.send = function1;
        this.pick = function2;
        this.cancelPick = function3;
        this.transfer = new StudySetTransfer(context, studySetViewModel, new StudySetNativeOperations$transfer$1(this));
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.jobs = new LinkedHashMap();
        this.seen = new LinkedHashSet();
        this.previewReads = ConcurrentHashMap.newKeySet();
    }

    public static final WebResourceResponse c() {
        LogUtils.INSTANCE.debugInfo("StudySetUpload", "operation=pdf_read stage=denied http=404");
        Map mapEmptyMap = MapsKt.emptyMap();
        byte[] bytes = "".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new WebResourceResponse("text/plain", C.UTF8_NAME, 404, "Not Found", mapEmptyMap, new ByteArrayInputStream(bytes));
    }

    public final void afterHttp(@NotNull Request request, @NotNull BusinessHttpResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        this.transfer.afterHttp(request, response);
    }

    public final void b(String id, String key, JsonElement value) {
        if (this.closed || !this.model.validSession()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("v", 1);
        jsonObject.addProperty("id", id);
        jsonObject.add(key, value);
        this.send.invoke("window.dispatchEvent(new CustomEvent('solvely:study-native',{detail:" + jsonObject + "}));");
    }

    @Nullable
    public final Object beforeHttp(@NotNull Request request, @NotNull Continuation<? super BusinessHttpResponse> continuation) {
        return this.transfer.beforeHttp(request, continuation);
    }

    public final void close() {
        this.closed = true;
        CoroutineScopeKt.cancel$default(this.scope, (CancellationException) null, 1, (Object) null);
        this.jobs.clear();
        this.transfer.close();
    }

    public final void d(String id, JsonObject value) {
        b(id, "progress", value);
    }

    public final String e(JsonObject jsonObject, String str) {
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

    public final void failure(@NotNull String id, @NotNull String code) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(code, "code");
        b(id, "error", new JsonPrimitive(code));
    }

    @NotNull
    public final ExamPrepMaterials getMaterials() {
        return this.transfer.getMaterials();
    }

    public final void handle(@Nullable String raw) {
        Object obj;
        String strE;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        if (this.closed || !this.model.validSession() || raw == null || raw.length() > 262144) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(raw).getAsJsonObject());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject jsonObject = (JsonObject) obj;
        if (jsonObject == null) {
            return;
        }
        JsonElement jsonElement2 = jsonObject.get("v");
        if (!Intrinsics.areEqual(jsonElement2 != null ? jsonElement2.toString() : null, "1") || (strE = e(jsonObject, "method")) == null || (jsonElement = jsonObject.get("params")) == null) {
            return;
        }
        if (!jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
            return;
        }
        if (Intrinsics.areEqual(strE, "cancel")) {
            String strE2 = e(asJsonObject, "requestId");
            if (strE2 != null) {
                this.cancelPick.invoke(strE2);
                Job jobRemove = this.jobs.remove(strE2);
                if (jobRemove != null) {
                    Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                }
                this.transfer.cancel(strE2);
                return;
            }
            return;
        }
        String strE3 = e(jsonObject, "id");
        if (strE3 != null) {
            String str = new Regex("[A-Za-z0-9_.:-]{1,96}").matches(strE3) ? strE3 : null;
            if (str != null && this.seen.add(str)) {
                if (this.seen.size() > 10000 || this.jobs.size() >= 16) {
                    failure(str, "BUSY");
                    return;
                }
                if (!Intrinsics.areEqual(strE, "pick")) {
                    Job jobLaunch$default = BuildersKt.launch$default(this.scope, (CoroutineContext) null, CoroutineStart.LAZY, new StudySetNativeOperations$handle$job$1(strE, this, str, asJsonObject, null), 1, (Object) null);
                    this.jobs.put(str, jobLaunch$default);
                    jobLaunch$default.start();
                } else {
                    Function2<String, String, Unit> function2 = this.pick;
                    String strE4 = e(asJsonObject, "source");
                    if (strE4 == null) {
                        strE4 = "";
                    }
                    function2.invoke(str, strE4);
                }
            }
        }
    }

    @Nullable
    public final WebResourceResponse localResource(@NotNull WebResourceRequest request) throws IOException {
        Object next;
        List groupValues;
        String str;
        Long longOrNull;
        List groupValues2;
        String str2;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(request, "request");
        String path = request.getUrl().getPath();
        if (path == null) {
            path = "";
        }
        if (!StringsKt.startsWith$default(path, "/study-material/", false, 2, (Object) null)) {
            return null;
        }
        Function0 function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.t1
            public final Object invoke() {
                return StudySetNativeOperations.c();
            }
        };
        if (this.closed || !this.model.validSession() || !Intrinsics.areEqual(request.getMethod(), "GET")) {
            return (WebResourceResponse) function0.invoke();
        }
        String strRemovePrefix = StringsKt.removePrefix(path, "/study-material/");
        if (!new Regex("[a-f0-9-]{36}").matches(strRemovePrefix)) {
            return (WebResourceResponse) function0.invoke();
        }
        File file = getMaterials().file(strRemovePrefix);
        if (file == null) {
            return (WebResourceResponse) function0.invoke();
        }
        long length = file.length();
        Iterator<T> it = request.getRequestHeaders().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.equals((String) ((Map.Entry) next).getKey(), Command.HTTP_HEADER_RANGE, true));
        Map.Entry entry = (Map.Entry) next;
        String str3 = entry != null ? (String) entry.getValue() : null;
        MatchResult matchResultMatchEntire = str3 != null ? new Regex("bytes=([0-9]+)-([0-9]*)").matchEntire(str3) : null;
        long jLongValue = (matchResultMatchEntire == null || (groupValues2 = matchResultMatchEntire.getGroupValues()) == null || (str2 = (String) groupValues2.get(1)) == null || (longOrNull2 = StringsKt.toLongOrNull(str2)) == null) ? 0L : longOrNull2.longValue();
        long jCoerceAtMost = (matchResultMatchEntire == null || (groupValues = matchResultMatchEntire.getGroupValues()) == null || (str = (String) groupValues.get(2)) == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) ? length - 1 : RangesKt.coerceAtMost(longOrNull.longValue(), length - 1);
        if ((str3 != null && matchResultMatchEntire == null) || jLongValue < 0 || jCoerceAtMost < jLongValue || jLongValue >= length) {
            return (WebResourceResponse) function0.invoke();
        }
        final FileInputStream fileInputStream = new FileInputStream(file);
        fileInputStream.getChannel().position(jLongValue);
        final long j = jCoerceAtMost;
        final long j2 = jLongValue;
        FilterInputStream filterInputStream = new FilterInputStream(j, j2, fileInputStream) { // from class: com.mathsolvenow.panda.ui.studyset.StudySetNativeOperations$localResource$bounded$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public long remaining;

            {
                super(fileInputStream);
                this.remaining = (j - j2) + 1;
            }

            public final long getRemaining() {
                return this.remaining;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.remaining <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.remaining--;
                }
                return i;
            }

            public final void setRemaining(long j3) {
                this.remaining = j3;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] buffer, int offset, int count) throws IOException {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                if (this.remaining <= 0) {
                    return -1;
                }
                int i = ((FilterInputStream) this).in.read(buffer, offset, (int) Math.min(count, this.remaining));
                if (i > 0) {
                    this.remaining -= (long) i;
                }
                return i;
            }
        };
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("Accept-Ranges", "bytes"), TuplesKt.to("Content-Length", String.valueOf((jCoerceAtMost - jLongValue) + 1)), TuplesKt.to("Cache-Control", "no-store")});
        if (matchResultMatchEntire != null) {
            mapMutableMapOf.put("Content-Range", "bytes " + jLongValue + "-" + jCoerceAtMost + "/" + length);
        }
        if (this.previewReads.add(strRemovePrefix + (matchResultMatchEntire == null ? ":full" : ":range"))) {
            LogUtils.INSTANCE.debugInfo("StudySetUpload", "operation=pdf_read stage=" + (matchResultMatchEntire == null ? "full" : "range") + " http=" + (matchResultMatchEntire == null ? 200 : 206));
        }
        return new WebResourceResponse("application/pdf", null, matchResultMatchEntire == null ? 200 : 206, matchResultMatchEntire == null ? "OK" : "Partial Content", mapMutableMapOf, filterInputStream);
    }

    public final void result(@NotNull String id, @NotNull JsonElement value) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        b(id, "result", value);
    }
}
