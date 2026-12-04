package com.mathsolvenow.panda.app.ad;

import android.util.Log;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AdMobHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.ad.AdMobHandler$reportAdInitTime$1", f = "AdMobHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AdMobHandler$reportAdInitTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $costTime;
    final /* synthetic */ InitializationStatus $initializationStatus;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdMobHandler$reportAdInitTime$1(long j, InitializationStatus initializationStatus, Continuation<? super AdMobHandler$reportAdInitTime$1> continuation) {
        super(2, continuation);
        this.$costTime = j;
        this.$initializationStatus = initializationStatus;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdMobHandler$reportAdInitTime$1(this.$costTime, this.$initializationStatus, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.d("InterstitialAd", "初始化广告服务完成,耗时：" + this.$costTime + ", " + MobileAds.getVersion() + ",thread:" + Thread.currentThread().getName());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map adapterStatusMap = this.$initializationStatus.getAdapterStatusMap();
        Intrinsics.checkNotNullExpressionValue(adapterStatusMap, "getAdapterStatusMap(...)");
        for (String str : adapterStatusMap.keySet()) {
            Intrinsics.checkNotNull(str);
            Integer numBoxInt = null;
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str, ".", (String) null, 2, (Object) null);
            AdapterStatus adapterStatus = (AdapterStatus) adapterStatusMap.get(str);
            LogUtils.INSTANCE.debugInfo("InterstitialAd", "广告适配器名称: " + strSubstringAfterLast$default + ", Description: " + (adapterStatus != null ? adapterStatus.getDescription() : null) + ", Latency: " + (adapterStatus != null ? Boxing.boxInt(adapterStatus.getLatency()) : null));
            String strB = AdMobHandler.INSTANCE.b(adapterStatus != null ? adapterStatus.getDescription() : null);
            if (adapterStatus != null) {
                numBoxInt = Boxing.boxInt(adapterStatus.getLatency());
            }
            linkedHashMap.put(strSubstringAfterLast$default, strB + "," + numBoxInt);
        }
        linkedHashMap.put("time", Boxing.boxLong(this.$costTime));
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Ads_Init_Time, linkedHashMap);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
