package com.mathsolvenow.web.enhance.business;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.Request;

/* JADX INFO: compiled from: BusinessHttpCapability.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.web.enhance.business.BusinessHttpCapability$start$1", f = "BusinessHttpCapability.kt", i = {0, 0, 1, 1, 2}, l = {46, 46, 52}, m = "invokeSuspend", n = {"$this$launch", "request", "$this$launch", "request", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nBusinessHttpCapability.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BusinessHttpCapability.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpCapability$start$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,92:1\n1#2:93\n1187#3,2:94\n1261#3,4:96\n*S KotlinDebug\n*F\n+ 1 BusinessHttpCapability.kt\ncom/mathsolvenow/web/enhance/business/BusinessHttpCapability$start$1\n*L\n43#1:94,2\n43#1:96,4\n*E\n"})
public final class BusinessHttpCapability$start$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ JsonObject $payload;
    final /* synthetic */ boolean $streaming;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BusinessHttpCapability this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessHttpCapability$start$1(JsonObject jsonObject, BusinessHttpCapability businessHttpCapability, boolean z, String str, Continuation<? super BusinessHttpCapability$start$1> continuation) {
        super(2, continuation);
        this.$payload = jsonObject;
        this.this$0 = businessHttpCapability;
        this.$streaming = z;
        this.$id = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BusinessHttpCapability$start$1 businessHttpCapability$start$1 = new BusinessHttpCapability$start$1(this.$payload, this.this$0, this.$streaming, this.$id, continuation);
        businessHttpCapability$start$1.L$0 = obj;
        return businessHttpCapability$start$1;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:79:0x016a A[Catch: all -> 0x001b, Exception -> 0x001e, CancellationException -> 0x0021, TryCatch #3 {CancellationException -> 0x0021, Exception -> 0x001e, blocks: (B:8:0x0016, B:86:0x0195, B:19:0x0034, B:76:0x015c, B:77:0x015f, B:79:0x016a, B:81:0x0180, B:22:0x0041, B:70:0x0139, B:72:0x013d, B:25:0x004d, B:28:0x0059, B:33:0x0063, B:35:0x0069, B:37:0x006f, B:38:0x008a, B:40:0x0090, B:42:0x00a7, B:46:0x00b4, B:50:0x00c0, B:52:0x00c4, B:55:0x00cc, B:56:0x00dc, B:57:0x00e1, B:60:0x00e5, B:61:0x00e9, B:63:0x00fe, B:66:0x010c, B:88:0x01af, B:89:0x01b4), top: B:104:0x000a, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0193  */
    public final Object invokeSuspend(Object obj) {
        Map mapEmptyMap;
        Request request;
        CoroutineScope coroutineScope;
        JsonObject asJsonObject;
        Set setEntrySet;
        BusinessHttpResponse businessHttpResponse;
        CoroutineScope coroutineScope2;
        Function3 function3;
        BusinessHttpResponse businessHttpResponse2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        request = (Request) this.L$1;
                        coroutineScope = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i == 2) {
                            request = (Request) this.L$1;
                            coroutineScope2 = (CoroutineScope) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            businessHttpResponse = (BusinessHttpResponse) obj;
                            coroutineScope = coroutineScope2;
                            CoroutineScopeKt.ensureActive(coroutineScope);
                            if (!this.this$0.closed && ((Boolean) this.this$0.identity.getCurrent().invoke()).booleanValue()) {
                                function3 = this.this$0.after;
                                this.L$0 = businessHttpResponse;
                                this.L$1 = null;
                                this.label = 3;
                                if (function3.invoke(request, businessHttpResponse, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                businessHttpResponse2 = businessHttpResponse;
                            }
                            BusinessHttpCapability businessHttpCapability = this.this$0;
                            BusinessHttpCapability.f(businessHttpCapability, this.$id, businessHttpCapability.h(businessHttpResponse), false, 4, null);
                            this.this$0.jobs.remove(this.$id);
                            return Unit.INSTANCE;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        businessHttpResponse2 = (BusinessHttpResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    businessHttpResponse = businessHttpResponse2;
                    BusinessHttpCapability businessHttpCapability2 = this.this$0;
                    BusinessHttpCapability.f(businessHttpCapability2, this.$id, businessHttpCapability2.h(businessHttpResponse), false, 4, null);
                    this.this$0.jobs.remove(this.$id);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                JsonElement jsonElement = this.$payload.get("headers");
                if (jsonElement == null) {
                    mapEmptyMap = null;
                } else {
                    if (!jsonElement.isJsonObject()) {
                        jsonElement = null;
                    }
                    if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (setEntrySet = asJsonObject.entrySet()) == null) {
                        mapEmptyMap = null;
                    } else {
                        Set<Map.Entry> set = setEntrySet;
                        mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                        for (Map.Entry entry : set) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            JsonElement jsonElement2 = (JsonElement) value;
                            if (!Boxing.boxBoolean(jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().isString()).booleanValue()) {
                                value = null;
                            }
                            JsonElement jsonElement3 = (JsonElement) value;
                            String asString = jsonElement3 != null ? jsonElement3.getAsString() : null;
                            if (asString == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            Pair pair = TuplesKt.to(key, asString);
                            mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                        }
                    }
                }
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                BusinessHttpTransport businessHttpTransport = this.this$0.transport;
                String strJ = this.this$0.j(this.$payload, "url");
                if (strJ == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                String strJ2 = this.this$0.j(this.$payload, "method");
                if (strJ2 == null) {
                    strJ2 = "GET";
                }
                request = businessHttpTransport.request(new BusinessHttpRequest(strJ, strJ2, mapEmptyMap, this.this$0.j(this.$payload, TtmlNode.TAG_BODY)), this.this$0.identity);
                Function2 function2 = this.this$0.before;
                this.L$0 = coroutineScope3;
                this.L$1 = request;
                this.label = 1;
                Object objInvoke = function2.invoke(request, this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope3;
                obj = objInvoke;
                businessHttpResponse = (BusinessHttpResponse) obj;
                if (businessHttpResponse == null) {
                    BusinessHttpTransport businessHttpTransport2 = this.this$0.transport;
                    boolean z = this.$streaming;
                    BusinessHttpCapability$start$1$response$1 businessHttpCapability$start$1$response$1 = new BusinessHttpCapability$start$1$response$1(this.this$0, this.$id, null);
                    this.L$0 = coroutineScope;
                    this.L$1 = request;
                    this.label = 2;
                    obj = businessHttpTransport2.execute(request, z, businessHttpCapability$start$1$response$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    businessHttpResponse = (BusinessHttpResponse) obj;
                    coroutineScope = coroutineScope2;
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.closed) {
                        function3 = this.this$0.after;
                        this.L$0 = businessHttpResponse;
                        this.L$1 = null;
                        this.label = 3;
                        if (function3.invoke(request, businessHttpResponse, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        businessHttpResponse2 = businessHttpResponse;
                        businessHttpResponse = businessHttpResponse2;
                    }
                } else {
                    CoroutineScopeKt.ensureActive(coroutineScope);
                    if (!this.this$0.closed) {
                        function3 = this.this$0.after;
                        this.L$0 = businessHttpResponse;
                        this.L$1 = null;
                        this.label = 3;
                        if (function3.invoke(request, businessHttpResponse, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        businessHttpResponse2 = businessHttpResponse;
                        businessHttpResponse = businessHttpResponse2;
                    }
                }
                BusinessHttpCapability businessHttpCapability3 = this.this$0;
                BusinessHttpCapability.f(businessHttpCapability3, this.$id, businessHttpCapability3.h(businessHttpResponse), false, 4, null);
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                this.this$0.g(this.$id, e2 instanceof BusinessHttpAuthException ? ((BusinessHttpAuthException) e2).getCode() : e2 instanceof IllegalArgumentException ? "INVALID_REQUEST" : "NETWORK_ERROR");
            }
            this.this$0.jobs.remove(this.$id);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.jobs.remove(this.$id);
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
