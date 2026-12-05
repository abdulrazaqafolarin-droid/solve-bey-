package io.cloudx.sdk.internal.httpclient;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RetryStrategy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0080@¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a8\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001e¨\u0006 "}, d2 = {"Lokhttp3/OkHttpClient;", "Lokhttp3/Request;", AdActivity.REQUEST_KEY_EXTRA, "Lio/cloudx/sdk/internal/httpclient/RetryStrategy;", "retry", "", "timeoutMs", "Lokhttp3/Response;", "executeWithRetry", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Lio/cloudx/sdk/internal/httpclient/RetryStrategy;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lokhttp3/OkHttpClient;Lokhttp3/Request;Ljava/lang/Long;)Lokhttp3/Response;", "", "attempt", "responseCode", "retryAfterMs", "", "b", "(Lio/cloudx/sdk/internal/httpclient/RetryStrategy;ILjava/lang/Integer;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusCode", "", "f", "(I)Z", "strategy", "a", "(Lio/cloudx/sdk/internal/httpclient/RetryStrategy;ILjava/lang/Long;)J", "response", "e", "(Lokhttp3/Response;)Ljava/lang/Long;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetryStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetryStrategy.kt\nio/cloudx/sdk/internal/httpclient/RetryStrategyKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,233:1\n1#2:234\n*E\n"})
public final class RetryStrategyKt {

    @NotNull
    public static final CloudXLogger a = CXLogger.INSTANCE.forComponent("HttpRetry");

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.httpclient.RetryStrategyKt$executeWithRetry$2, reason: invalid class name */
    /* JADX INFO: compiled from: RetryStrategy.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lokhttp3/Response;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.httpclient.RetryStrategyKt$executeWithRetry$2", f = "RetryStrategy.kt", i = {0, 0, 0, 1, 1}, l = {143, 150}, m = "invokeSuspend", n = {"lastException", "attempt", "isLastAttempt", "lastException", "attempt"}, s = {"L$0", "I$0", "I$2", "L$0", "I$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Response>, Object> {
        final /* synthetic */ Request $request;
        final /* synthetic */ RetryStrategy $retry;
        final /* synthetic */ OkHttpClient $this_executeWithRetry;
        final /* synthetic */ Long $timeoutMs;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RetryStrategy retryStrategy, OkHttpClient okHttpClient, Request request, Long l, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$retry = retryStrategy;
            this.$this_executeWithRetry = okHttpClient;
            this.$request = request;
            this.$timeoutMs = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$retry, this.$this_executeWithRetry, this.$request, this.$timeoutMs, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x004c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0055  */
        /* JADX WARN: Code duplicated, block: B:21:0x0057  */
        /* JADX WARN: Code duplicated, block: B:24:0x006c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:28:0x0090 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x008e -> B:37:0x00b9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ad -> B:35:0x00af). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b6 -> B:37:0x00b9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.httpclient.RetryStrategyKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Response> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final long a(RetryStrategy retryStrategy, int i, Long l) {
        long jMin;
        long jNextLong;
        if (l != null) {
            return l.longValue();
        }
        if (retryStrategy instanceof RetryStrategy.Constant) {
            RetryStrategy.Constant constant = (RetryStrategy.Constant) retryStrategy;
            jNextLong = constant.getRandomizationMs() > 0 ? Random.INSTANCE.nextLong(constant.getRandomizationMs()) : 0L;
            jMin = constant.getDelayMs();
        } else {
            if (!(retryStrategy instanceof RetryStrategy.Exponential)) {
                if (retryStrategy instanceof RetryStrategy.None) {
                    return 0L;
                }
                throw new NoWhenBranchMatchedException();
            }
            RetryStrategy.Exponential exponential = (RetryStrategy.Exponential) retryStrategy;
            jMin = Math.min(exponential.getBaseDelayMs() * ((long) Math.pow(2.0d, i)), exponential.getMaxDelayMs());
            jNextLong = Random.INSTANCE.nextLong((jMin / ((long) 10)) + 1);
        }
        return jNextLong + jMin;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001d  */
    public static final Object b(RetryStrategy retryStrategy, int i, Integer num, Long l, Continuation<? super Unit> continuation) {
        String str;
        long jA = a(retryStrategy, i, l);
        if (num != null) {
            str = "HTTP " + num.intValue();
            if (str == null) {
                str = MRAIDPresenter.ERROR;
            }
        } else {
            str = MRAIDPresenter.ERROR;
        }
        CloudXLogger.DefaultImpls.d$default(a, "Attempt " + (i + 2) + '/' + retryStrategy.getMaxAttempts() + " after " + str + ", waiting " + jA + "ms", null, 2, null);
        Object objDelay = DelayKt.delay(jA, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    public static /* synthetic */ Object c(RetryStrategy retryStrategy, int i, Integer num, Long l, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            l = null;
        }
        return b(retryStrategy, i, num, l, continuation);
    }

    public static final Response d(OkHttpClient okHttpClient, Request request, Long l) {
        Call callNewCall = okHttpClient.newCall(request);
        if (l != null) {
            callNewCall.timeout().timeout(l.longValue(), TimeUnit.MILLISECONDS);
        }
        return FirebasePerfOkHttpClient.execute(callNewCall);
    }

    public static final Long e(Response response) {
        String strHeader$default = Response.header$default(response, CommonGatewayClient.HEADER_RETRY_AFTER, (String) null, 2, (Object) null);
        if (strHeader$default == null) {
            return null;
        }
        Long longOrNull = StringsKt.toLongOrNull(strHeader$default);
        Long lValueOf = longOrNull != null ? Long.valueOf(RangesKt.coerceAtMost(longOrNull.longValue() * ((long) UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT), 30000L)) : null;
        if (lValueOf != null) {
            CloudXLogger.DefaultImpls.d$default(a, "Using Retry-After header: " + strHeader$default + 's', null, 2, null);
        } else {
            CloudXLogger.DefaultImpls.d$default(a, "Ignoring unparseable Retry-After: " + strHeader$default, null, 2, null);
        }
        return lValueOf;
    }

    @Nullable
    public static final Object executeWithRetry(@NotNull OkHttpClient okHttpClient, @NotNull Request request, @NotNull RetryStrategy retryStrategy, @Nullable Long l, @NotNull Continuation<? super Response> continuation) {
        return ThreadUtilsKt.withIOContext(new AnonymousClass2(retryStrategy, okHttpClient, request, l, null), continuation);
    }

    public static /* synthetic */ Object executeWithRetry$default(OkHttpClient okHttpClient, Request request, RetryStrategy retryStrategy, Long l, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            retryStrategy = RetryStrategy.None.INSTANCE;
        }
        if ((i & 4) != 0) {
            l = null;
        }
        return executeWithRetry(okHttpClient, request, retryStrategy, l, continuation);
    }

    public static final boolean f(int i) {
        return (500 <= i && i < 600) || i == 429 || i == 408;
    }
}
