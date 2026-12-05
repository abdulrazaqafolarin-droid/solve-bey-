package io.cloudx.sdk.internal.tracker;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TrackingFieldResolver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.tracker.TrackingFieldResolver$resolveField$bidObj$1", f = "TrackingFieldResolver.kt", i = {0, 0, 0, 0}, l = {105}, m = "invokeSuspend", n = {"$this$sequence", "bids", "i", "j"}, s = {"L$0", "L$1", "I$0", "I$2"})
public final class TrackingFieldResolver$resolveField$bidObj$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super JSONObject>, Continuation<? super Unit>, Object> {
    final /* synthetic */ JSONArray $seatbid;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingFieldResolver$resolveField$bidObj$1(JSONArray jSONArray, Continuation<? super TrackingFieldResolver$resolveField$bidObj$1> continuation) {
        super(2, continuation);
        this.$seatbid = jSONArray;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrackingFieldResolver$resolveField$bidObj$1 trackingFieldResolver$resolveField$bidObj$1 = new TrackingFieldResolver$resolveField$bidObj$1(this.$seatbid, continuation);
        trackingFieldResolver$resolveField$bidObj$1.L$0 = obj;
        return trackingFieldResolver$resolveField$bidObj$1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0071 A[PHI: r1 r4 r10
  0x0071: PHI (r1v5 int) = (r1v3 int), (r1v7 int) binds: [B:11:0x0044, B:19:0x006e] A[DONT_GENERATE, DONT_INLINE]
  0x0071: PHI (r4v3 int) = (r4v1 int), (r4v6 int) binds: [B:11:0x0044, B:19:0x006e] A[DONT_GENERATE, DONT_INLINE]
  0x0071: PHI (r10v5 kotlin.sequences.SequenceScope) = (r10v3 kotlin.sequences.SequenceScope), (r10v6 kotlin.sequences.SequenceScope) binds: [B:11:0x0044, B:19:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0044 -> B:20:0x0071). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0047 -> B:14:0x0051). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0069 -> B:18:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 != r3) goto L20
            int r1 = r9.I$3
            int r4 = r9.I$2
            int r5 = r9.I$1
            int r6 = r9.I$0
            java.lang.Object r7 = r9.L$1
            org.json.JSONArray r7 = (org.json.JSONArray) r7
            java.lang.Object r8 = r9.L$0
            kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6c
        L20:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L28:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.L$0
            kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
            org.json.JSONArray r1 = r9.$seatbid
            int r1 = r1.length()
            r4 = r2
        L36:
            if (r4 >= r1) goto L73
            org.json.JSONArray r5 = r9.$seatbid
            org.json.JSONObject r5 = r5.getJSONObject(r4)
            java.lang.String r6 = "bid"
            org.json.JSONArray r5 = r5.optJSONArray(r6)
            if (r5 != 0) goto L47
            goto L71
        L47:
            int r6 = r5.length()
            r8 = r10
            r7 = r5
            r5 = r1
            r1 = r6
            r6 = r4
            r4 = r2
        L51:
            if (r4 >= r1) goto L6e
            org.json.JSONObject r10 = r7.getJSONObject(r4)
            r9.L$0 = r8
            r9.L$1 = r7
            r9.I$0 = r6
            r9.I$1 = r5
            r9.I$2 = r4
            r9.I$3 = r1
            r9.label = r3
            java.lang.Object r10 = r8.yield(r10, r9)
            if (r10 != r0) goto L6c
            return r0
        L6c:
            int r4 = r4 + r3
            goto L51
        L6e:
            r1 = r5
            r4 = r6
            r10 = r8
        L71:
            int r4 = r4 + r3
            goto L36
        L73:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.tracker.TrackingFieldResolver$resolveField$bidObj$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SequenceScope<? super JSONObject> sequenceScope, Continuation<? super Unit> continuation) {
        return ((TrackingFieldResolver$resolveField$bidObj$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
