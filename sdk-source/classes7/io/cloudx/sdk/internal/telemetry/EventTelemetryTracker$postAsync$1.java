package io.cloudx.sdk.internal.telemetry;

import com.unity3d.services.core.di.ServiceProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventTelemetryTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.telemetry.EventTelemetryTracker$postAsync$1", f = "EventTelemetryTracker.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
public final class EventTelemetryTracker$postAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<JSONObject, Unit> $block;
    final /* synthetic */ Long $clientTrustedTimestamp;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ EventTelemetryTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EventTelemetryTracker$postAsync$1(EventTelemetryTracker eventTelemetryTracker, String str, Long l, Function1<? super JSONObject, Unit> function1, Continuation<? super EventTelemetryTracker$postAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = eventTelemetryTracker;
        this.$url = str;
        this.$clientTrustedTimestamp = l;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EventTelemetryTracker$postAsync$1(this.this$0, this.$url, this.$clientTrustedTimestamp, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            JSONObject jSONObject = new JSONObject();
            Long l = this.$clientTrustedTimestamp;
            EventTelemetryTracker eventTelemetryTracker = this.this$0;
            Function1<JSONObject, Unit> function1 = this.$block;
            jSONObject.put("header", TelemetryUtilsKt.newTelemetryHeader$default(null, 0L, l, 3, null));
            jSONObject.put(ServiceProvider.NAMED_SDK, eventTelemetryTracker.context.toJson());
            if (eventTelemetryTracker.configTelemetryPayload.length() > 0) {
                jSONObject.put("configTelemetryPayload", eventTelemetryTracker.configTelemetryPayload);
            }
            function1.invoke(jSONObject);
            EventTelemetryTracker eventTelemetryTracker2 = this.this$0;
            String str = this.$url;
            List listListOf = CollectionsKt.listOf(jSONObject);
            String str2 = this.$url;
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            List listListOf2 = CollectionsKt.listOf(new PendingTelemetryEvent(str2, string));
            this.label = 1;
            if (eventTelemetryTracker2.m(str, listListOf, listListOf2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EventTelemetryTracker$postAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
