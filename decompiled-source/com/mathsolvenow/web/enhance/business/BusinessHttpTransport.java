package com.mathsolvenow.web.enhance.business;

import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BusinessHttpTransport.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJH\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2$\b\u0002\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/BusinessHttpTransport;", "", "Lokhttp3/OkHttpClient;", "client", "<init>", "(Lokhttp3/OkHttpClient;)V", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpRequest;", "input", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;", "identity", "Lokhttp3/Request;", "request", "(Lcom/mathsolvenow/web/enhance/business/BusinessHttpRequest;Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;)Lokhttp3/Request;", "", "stream", "Lkotlin/Function2;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "Lkotlin/coroutines/Continuation;", "", "progress", "execute", "(Lokhttp3/Request;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lokhttp3/Request;)V", "Lokhttp3/OkHttpClient;", "Companion", "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBusinessHttpTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,98:1\n216#2,2:99\n*S KotlinDebug\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport\n*L\n31#1:99,2\n*E\n"})
public final class BusinessHttpTransport {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient client;

    /* JADX INFO: compiled from: BusinessHttpTransport.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/BusinessHttpTransport$Companion;", "", "<init>", "()V", "protectedHeader", "", RewardPlus.NAME, "", "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean protectedHeader(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return SetsKt.setOf(new String[]{"authorization", "cookie", "host", "connection", "content-length", "transfer-encoding", "accept-encoding", "proxy-authorization", "deviceid", "adid", "packagename", "timestamp", "sign", "system", "appversion", FlashcardsHeaders.PLATFORM, "accept-language"}).contains(lowerCase) || StringsKt.startsWith$default(lowerCase, "x-solvely-", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "solvely-note-", false, 2, (Object) null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: BusinessHttpTransport.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$2", f = "BusinessHttpTransport.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<BusinessHttpResponse, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(BusinessHttpResponse businessHttpResponse, Continuation<? super Unit> continuation) {
            return create(businessHttpResponse, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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

    /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$3, reason: invalid class name */
    /* JADX INFO: compiled from: BusinessHttpTransport.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$3", f = "BusinessHttpTransport.kt", i = {0, 0}, l = {50}, m = "invokeSuspend", n = {"call", "cancellation"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nBusinessHttpTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport$execute$3\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,98:1\n329#2:99\n*S KotlinDebug\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport$execute$3\n*L\n77#1:99\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BusinessHttpResponse>, Object> {
        final /* synthetic */ Function2<BusinessHttpResponse, Continuation<? super Unit>, Object> $progress;
        final /* synthetic */ Request $request;
        final /* synthetic */ boolean $stream;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: BusinessHttpTransport.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpTransport$execute$3$1", f = "BusinessHttpTransport.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {58, 69}, m = "invokeSuspend", n = {"$this$withContext", "response", TtmlNode.TAG_METADATA, "streaming", "$this$withContext", TtmlNode.TAG_METADATA, MimeTypes.BASE_TYPE_TEXT, "reader", "buffer", "streaming", "total"}, s = {"L$0", "L$5", "L$6", "I$0", "L$0", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1"})
        @SourceDebugExtension({"SMAP\nBusinessHttpTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport$execute$3$1\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n487#2,7:99\n462#2:106\n412#2:107\n1246#3,4:108\n1#4:112\n*S KotlinDebug\n*F\n+ 1 BusinessHttpTransport.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpTransport$execute$3$1\n*L\n54#1:99,7\n55#1:106\n55#1:107\n55#1:108,4\n*E\n"})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BusinessHttpResponse>, Object> {
            final /* synthetic */ Call $call;
            final /* synthetic */ Function2<BusinessHttpResponse, Continuation<? super Unit>, Object> $progress;
            final /* synthetic */ Request $request;
            final /* synthetic */ boolean $stream;
            int I$0;
            int I$1;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
            Object L$7;
            Object L$8;
            int label;
            final /* synthetic */ BusinessHttpTransport this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(BusinessHttpTransport businessHttpTransport, Request request, Call call, boolean z, Function2<? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = businessHttpTransport;
                this.$request = request;
                this.$call = call;
                this.$stream = z;
                this.$progress = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$request, this.$call, this.$stream, this.$progress, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX WARN: Code duplicated, block: B:102:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:57:0x019b A[Catch: all -> 0x01f9, TryCatch #6 {all -> 0x01f9, blocks: (B:55:0x018f, B:57:0x019b, B:60:0x01a4), top: B:102:0x018f }] */
            /* JADX WARN: Code duplicated, block: B:59:0x01a2 A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:60:0x01a4 A[Catch: all -> 0x01f9, TRY_LEAVE, TryCatch #6 {all -> 0x01f9, blocks: (B:55:0x018f, B:57:0x019b, B:60:0x01a4), top: B:102:0x018f }] */
            /* JADX WARN: Code duplicated, block: B:66:0x01ea A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:67:0x01eb  */
            /* JADX WARN: Code duplicated, block: B:77:0x020e A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:64:0x01cb, B:76:0x01fd, B:77:0x020e, B:78:0x0216), top: B:91:0x01cb }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01eb -> B:68:0x01ed). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01fd -> B:69:0x01ef). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r31) {
                /*
                    Method dump skipped, instruction units count: 573
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.web.enhance.business.BusinessHttpTransport.AnonymousClass3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BusinessHttpResponse> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Request request, boolean z, Function2<? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$request = request;
            this.$stream = z;
            this.$progress = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = BusinessHttpTransport.this.new AnonymousClass3(this.$request, this.$stream, this.$progress, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, okhttp3.Call] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            IOException e;
            Job job;
            Call call;
            Job coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Call callNewCall = this.label;
            try {
                if (callNewCall == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    callNewCall = BusinessHttpTransport.this.client.newCall(this.$request);
                    callNewCall.timeout().timeout(this.$stream ? 600L : 60L, TimeUnit.SECONDS);
                    Job jobLaunch = BuildersKt.launch(coroutineScope, Dispatchers.getUnconfined(), CoroutineStart.UNDISPATCHED, new BusinessHttpTransport$execute$3$cancellation$1(callNewCall, null));
                    try {
                        CoroutineDispatcher io = Dispatchers.getIO();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(BusinessHttpTransport.this, this.$request, callNewCall, this.$stream, this.$progress, null);
                        this.L$0 = callNewCall;
                        this.L$1 = jobLaunch;
                        this.label = 1;
                        Object objWithContext = BuildersKt.withContext(io, anonymousClass1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        job = jobLaunch;
                        obj = objWithContext;
                        call = callNewCall;
                    } catch (IOException e2) {
                        e = e2;
                        JobKt.ensureActive(getContext());
                        throw e;
                    } catch (Throwable th) {
                        coroutine_suspended = jobLaunch;
                        th = th;
                        Job.DefaultImpls.cancel$default(coroutine_suspended, (CancellationException) null, 1, (Object) null);
                        callNewCall.cancel();
                        throw th;
                    }
                } else {
                    if (callNewCall != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    job = (Job) this.L$1;
                    Call call2 = (Call) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        call = call2;
                    } catch (IOException e3) {
                        e = e3;
                        JobKt.ensureActive(getContext());
                        throw e;
                    }
                }
                BusinessHttpResponse businessHttpResponse = (BusinessHttpResponse) obj;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                call.cancel();
                return businessHttpResponse;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super BusinessHttpResponse> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public BusinessHttpTransport(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        this.client = okHttpClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object execute$default(BusinessHttpTransport businessHttpTransport, Request request, boolean z, Function2 function2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function2 = new AnonymousClass2(null);
        }
        return businessHttpTransport.execute(request, z, function2, continuation);
    }

    public final void a(Request request) throws IOException {
        Function0<Boolean> current;
        BusinessHttpIdentity businessHttpIdentity = (BusinessHttpIdentity) request.tag(BusinessHttpIdentity.class);
        if (businessHttpIdentity == null || (current = businessHttpIdentity.getCurrent()) == null || !((Boolean) current.invoke()).booleanValue()) {
            throw new IOException("SESSION_EXPIRED");
        }
    }

    @Nullable
    public final Object execute(@NotNull Request request, boolean z, @NotNull Function2<? super BusinessHttpResponse, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super BusinessHttpResponse> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass3(request, z, function2, null), continuation);
    }

    @NotNull
    public final Request request(@NotNull BusinessHttpRequest input, @NotNull BusinessHttpIdentity identity) {
        RequestBody requestBodyCreate;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(identity, "identity");
        HttpUrl httpUrl = HttpUrl.Companion.get(input.getUrl());
        if (!httpUrl.isHttps() || httpUrl.username().length() != 0 || httpUrl.password().length() != 0 || httpUrl.fragment() != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (input.getUrl().length() > 8192 || input.getHeaders().size() > 64) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (input.getBody() != null) {
            byte[] bytes = input.getBody().getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length > 1048576) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        if (!SetsKt.setOf(new String[]{"GET", "HEAD", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"}).contains(input.getMethod())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Request.Builder builderTag = new Request.Builder().url(httpUrl).tag(BusinessHttpIdentity.class, identity);
        for (Map.Entry<String, String> entry : input.getHeaders().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key.length() > 128 || value.length() > 8192) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!INSTANCE.protectedHeader(key)) {
                builderTag.header(key, value);
            }
        }
        if (SetsKt.setOf(new String[]{"GET", "HEAD"}).contains(input.getMethod())) {
            requestBodyCreate = null;
        } else {
            RequestBody.Companion companion = RequestBody.Companion;
            String body = input.getBody();
            if (body == null) {
                body = "";
            }
            MediaType.Companion companion2 = MediaType.Companion;
            String strHeader = builderTag.build().header("Content-Type");
            if (strHeader == null) {
                strHeader = "application/json; charset=utf-8";
            }
            requestBodyCreate = companion.create(body, companion2.get(strHeader));
        }
        return builderTag.method(input.getMethod(), requestBodyCreate).build();
    }
}
