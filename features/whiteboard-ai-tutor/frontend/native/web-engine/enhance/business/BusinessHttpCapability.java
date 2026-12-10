package com.mathsolvenow.web.enhance.business;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.web.bridge.CapabilityRegistry;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BusinessHttpCapability.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012&\b\u0002\u0010\u0010\u001a \b\u0001\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012*\b\u0002\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\t2\b\b\u0002\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\t*\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\u0004\u0018\u00010\u001a*\u00020\t2\u0006\u0010+\u001a\u00020\u001aH\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R2\u0010\u0010\u001a \b\u0001\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00106R6\u0010\u0012\u001a$\b\u0001\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R,\u0010<\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\t0:\u0012\u0004\u0012\u00020\u001f098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010;R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001f0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001a0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010AR\u0016\u0010D\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010C¨\u0006E"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/BusinessHttpCapability;", "", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpTransport;", "transport", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;", "identity", "Lkotlin/Function1;", "Lcom/google/gson/JsonObject;", "", "send", "Lkotlin/Function2;", "Lokhttp3/Request;", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "before", "Lkotlin/Function3;", "after", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/mathsolvenow/web/enhance/business/BusinessHttpTransport;Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "message", "accept", "(Lcom/google/gson/JsonObject;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "", "id", "payload", "", "streaming", "Lkotlinx/coroutines/Job;", "i", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Z)Lkotlinx/coroutines/Job;", "value", "progress", "e", "(Ljava/lang/String;Lcom/google/gson/JsonObject;Z)V", "code", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "h", "(Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;)Lcom/google/gson/JsonObject;", "key", "j", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/web/enhance/business/BusinessHttpTransport;", "c", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "f", "Lkotlin/jvm/functions/Function3;", "Lcom/mathsolvenow/web/bridge/CapabilityRegistry;", "Lkotlin/Pair;", "Lcom/mathsolvenow/web/bridge/CapabilityRegistry;", "registry", "", "Ljava/util/Map;", "jobs", "", "Ljava/util/Set;", "seen", "Z", "closed", "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBusinessHttpCapability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHttpCapability.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpCapability\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n1#2:93\n1863#3,2:94\n216#4,2:96\n*S KotlinDebug\n*F\n+ 1 BusinessHttpCapability.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpCapability\n*L\n82#1:94,2\n87#1:96,2\n*E\n"})
public final class BusinessHttpCapability {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BusinessHttpTransport transport;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final BusinessHttpIdentity identity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<JsonObject, Unit> send;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Request, Continuation<? super BusinessHttpResponse>, Object> before;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> after;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CapabilityRegistry<Pair<String, JsonObject>, Job> registry;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Job> jobs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Set<String> seen;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpCapability$1, reason: invalid class name */
    /* JADX INFO: compiled from: BusinessHttpCapability.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lokhttp3/Request;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpCapability$1", f = "BusinessHttpCapability.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Request, Continuation, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, Continuation continuation) {
            return create(request, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpCapability$2, reason: invalid class name */
    /* JADX INFO: compiled from: BusinessHttpCapability.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lokhttp3/Request;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpCapability$2", f = "BusinessHttpCapability.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function3<Request, BusinessHttpResponse, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Request request, BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
            return new AnonymousClass2(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public BusinessHttpCapability(@NotNull CoroutineScope coroutineScope, @NotNull BusinessHttpTransport businessHttpTransport, @NotNull BusinessHttpIdentity businessHttpIdentity, @NotNull Function1<? super JsonObject, Unit> function1, @NotNull Function2<? super Request, ? super Continuation<? super BusinessHttpResponse>, ? extends Object> function2, @NotNull Function3<? super Request, ? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(businessHttpTransport, "transport");
        Intrinsics.checkNotNullParameter(businessHttpIdentity, "identity");
        Intrinsics.checkNotNullParameter(function1, "send");
        Intrinsics.checkNotNullParameter(function2, "before");
        Intrinsics.checkNotNullParameter(function3, "after");
        this.scope = coroutineScope;
        this.transport = businessHttpTransport;
        this.identity = businessHttpIdentity;
        this.send = function1;
        this.before = function2;
        this.after = function3;
        CapabilityRegistry<Pair<String, JsonObject>, Job> capabilityRegistry = new CapabilityRegistry<>();
        this.registry = capabilityRegistry;
        this.jobs = new LinkedHashMap();
        this.seen = new LinkedHashSet();
        capabilityRegistry.register("http.request", new Function1() { // from class: com.mathsolvenow.web.enhance.business.a
            public final Object invoke(Object obj) {
                return BusinessHttpCapability.c(this.a, (Pair) obj);
            }
        });
        capabilityRegistry.register("http.stream", new Function1() { // from class: com.mathsolvenow.web.enhance.business.b
            public final Object invoke(Object obj) {
                return BusinessHttpCapability.d(this.a, (Pair) obj);
            }
        });
    }

    public static final Job c(BusinessHttpCapability businessHttpCapability, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return businessHttpCapability.i((String) pair.component1(), (JsonObject) pair.component2(), false);
    }

    public static final Job d(BusinessHttpCapability businessHttpCapability, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        return businessHttpCapability.i((String) pair.component1(), (JsonObject) pair.component2(), true);
    }

    public static /* synthetic */ void f(BusinessHttpCapability businessHttpCapability, String str, JsonObject jsonObject, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        businessHttpCapability.e(str, jsonObject, z);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a8  */
    public final void accept(@NotNull JsonObject message) {
        String strJ;
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.closed || !((Boolean) this.identity.getCurrent().invoke()).booleanValue() || (strJ = j(message, "requestId")) == null) {
            return;
        }
        if (!new Regex("[A-Za-z0-9_-]{1,120}").matches(strJ)) {
            strJ = null;
        }
        if (strJ == null) {
            return;
        }
        if (Intrinsics.areEqual(j(message, "type"), "cancelRequest")) {
            Job jobRemove = this.jobs.remove(strJ);
            if (jobRemove != null) {
                Job.DefaultImpls.cancel$default(jobRemove, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(j(message, "type"), "request") || this.seen.contains(strJ)) {
            return;
        }
        if (this.seen.size() >= 4096 || this.jobs.size() >= 16) {
            g(strJ, "BUSY");
            return;
        }
        this.seen.add(strJ);
        String strJ2 = j(message, "operation");
        if (strJ2 == null) {
            return;
        }
        JsonElement jsonElement = message.get("payload");
        if (jsonElement == null) {
            jsonObject = new JsonObject();
        } else {
            JsonElement jsonElement2 = jsonElement.isJsonObject() ? jsonElement : null;
            if (jsonElement2 == null || (jsonObject = jsonElement2.getAsJsonObject()) == null) {
                jsonObject = new JsonObject();
            }
        }
        Job jobDispatch = this.registry.dispatch(strJ2, TuplesKt.to(strJ, jsonObject));
        if (jobDispatch == null) {
            g(strJ, "UNSUPPORTED_OPERATION");
        } else {
            this.jobs.put(strJ, jobDispatch);
            jobDispatch.start();
        }
    }

    public final void close() {
        this.closed = true;
        Iterator it = CollectionsKt.toList(this.jobs.values()).iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        this.jobs.clear();
    }

    public final void e(String id, JsonObject value, boolean progress) {
        if (this.closed || !((Boolean) this.identity.getCurrent().invoke()).booleanValue()) {
            return;
        }
        Function1<JsonObject, Unit> function1 = this.send;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", id);
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("success", bool);
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, value);
        if (progress) {
            jsonObject.addProperty("progress", bool);
        }
        function1.invoke(jsonObject);
    }

    public final void g(String id, String code) {
        if (this.closed || !((Boolean) this.identity.getCurrent().invoke()).booleanValue()) {
            return;
        }
        Function1<JsonObject, Unit> function1 = this.send;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", id);
        jsonObject.addProperty("success", Boolean.FALSE);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", code);
        jsonObject2.addProperty("message", code);
        Unit unit = Unit.INSTANCE;
        jsonObject.add("error", jsonObject2);
        function1.invoke(jsonObject);
    }

    public final JsonObject h(BusinessHttpResponse businessHttpResponse) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("status", Integer.valueOf(businessHttpResponse.getStatus()));
        jsonObject.addProperty(TtmlNode.TAG_BODY, businessHttpResponse.getBody());
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : businessHttpResponse.getHeaders().entrySet()) {
            jsonObject2.addProperty(entry.getKey(), entry.getValue());
        }
        Unit unit = Unit.INSTANCE;
        jsonObject.add("headers", jsonObject2);
        return jsonObject;
    }

    public final Job i(String id, JsonObject payload, boolean streaming) {
        return BuildersKt.launch$default(this.scope, (CoroutineContext) null, CoroutineStart.LAZY, new BusinessHttpCapability$start$1(payload, this, streaming, id, null), 1, (Object) null);
    }

    public final String j(JsonObject jsonObject, String str) {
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

    public /* synthetic */ BusinessHttpCapability(CoroutineScope coroutineScope, BusinessHttpTransport businessHttpTransport, BusinessHttpIdentity businessHttpIdentity, Function1 function1, Function2 function2, Function3 function3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, businessHttpTransport, businessHttpIdentity, function1, (i & 16) != 0 ? new AnonymousClass1(null) : function2, (i & 32) != 0 ? new AnonymousClass2(null) : function3);
    }
}
