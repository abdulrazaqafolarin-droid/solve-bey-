package com.unity3d.ads.core.domain.scar;

import com.google.protobuf.ByteString;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.manager.ScarManager;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.ads.gmascar.models.BiddingSignals;
import com.vungle.ads.internal.Constants;
import gatewayprotocol.v1.AdFormatOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AndroidFetchSignalsAndSendUseCase.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J+\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lcom/unity3d/ads/core/domain/scar/AndroidFetchSignalsAndSendUseCase;", "Lcom/unity3d/ads/core/domain/scar/FetchSignalsAndSendUseCase;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "scarManager", "Lcom/unity3d/ads/core/data/manager/ScarManager;", "handleGetTokenRequest", "Lcom/unity3d/ads/core/domain/scar/HandleGetTokenRequest;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "scarEligibleEffectiveUseCase", "Lcom/unity3d/ads/core/domain/scar/ScarEligibleEffectiveUseCase;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/unity3d/ads/core/data/manager/ScarManager;Lcom/unity3d/ads/core/domain/scar/HandleGetTokenRequest;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/scar/ScarEligibleEffectiveUseCase;)V", "getTags", "", "", "formats", "", "Lgatewayprotocol/v1/AdFormatOuterClass$AdFormat;", "invoke", "", "tokenNumber", "", "tokenId", "Lcom/google/protobuf/ByteString;", "tokenConfiguration", "Lcom/unity3d/ads/TokenConfiguration;", "(ILcom/google/protobuf/ByteString;Lcom/unity3d/ads/TokenConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFetchSignalsAndSendUseCase implements FetchSignalsAndSendUseCase {

    @NotNull
    private final HandleGetTokenRequest handleGetTokenRequest;

    @NotNull
    private final ScarEligibleEffectiveUseCase scarEligibleEffectiveUseCase;

    @NotNull
    private final ScarManager scarManager;

    @NotNull
    private final CoroutineScope scope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.scar.AndroidFetchSignalsAndSendUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidFetchSignalsAndSendUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.scar.AndroidFetchSignalsAndSendUseCase$invoke$2", f = "AndroidFetchSignalsAndSendUseCase.kt", i = {0, 0, 1, 1}, l = {35, 56}, m = "invokeSuspend", n = {"requestedSignals", "startTime", "requestedSignals", "uploadStartTime"}, s = {"L$0", "J$0", "L$0", "J$0"})
    @SourceDebugExtension({"SMAP\nAndroidFetchSignalsAndSendUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFetchSignalsAndSendUseCase.kt\ncom/unity3d/ads/core/domain/scar/AndroidFetchSignalsAndSendUseCase$invoke$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n*L\n1#1,88:1\n14#2,6:89\n14#2,6:95\n*S KotlinDebug\n*F\n+ 1 AndroidFetchSignalsAndSendUseCase.kt\ncom/unity3d/ads/core/domain/scar/AndroidFetchSignalsAndSendUseCase$invoke$2\n*L\n34#1:89,6\n55#1:95,6\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ ByteString $tokenId;
        final /* synthetic */ int $tokenNumber;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TokenConfiguration tokenConfiguration, int i, ByteString byteString, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tokenConfiguration = tokenConfiguration;
            this.$tokenNumber = i;
            this.$tokenId = byteString;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidFetchSignalsAndSendUseCase.this.new AnonymousClass2(this.$tokenConfiguration, this.$tokenNumber, this.$tokenId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:61:0x012c  */
        /* JADX WARN: Code duplicated, block: B:68:0x013b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            long j;
            List<AdFormatOuterClass.AdFormat> list;
            Object signals;
            Object objM282constructorimpl;
            long j2;
            List<AdFormatOuterClass.AdFormat> list2;
            Object objInvoke;
            Object objM282constructorimpl2;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        long j3 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                        List<AdFormatOuterClass.AdFormat> listInvoke = AndroidFetchSignalsAndSendUseCase.this.scarEligibleEffectiveUseCase.invoke(this.$tokenConfiguration);
                        if (listInvoke.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, "native_scar_signals_collection_started", null, null, null, null, Boxing.boxInt(this.$tokenNumber), 30, null);
                        AndroidFetchSignalsAndSendUseCase androidFetchSignalsAndSendUseCase = AndroidFetchSignalsAndSendUseCase.this;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            ScarManager scarManager = androidFetchSignalsAndSendUseCase.scarManager;
                            this.L$0 = listInvoke;
                            this.J$0 = j3;
                            this.label = 1;
                            signals = scarManager.getSignals(listInvoke, this);
                            if (signals == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j = j3;
                            list = listInvoke;
                        } catch (Throwable th) {
                            th = th;
                            j = j3;
                            list = listInvoke;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j2 = this.J$0;
                            list2 = (List) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                objInvoke = obj;
                                objM282constructorimpl2 = Result.m282constructorimpl(objInvoke);
                            } catch (Throwable th2) {
                                th = th2;
                                Result.Companion companion3 = Result.INSTANCE;
                                objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                            }
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) (Result.m287isFailureimpl(objM282constructorimpl2) ? null : objM282constructorimpl2);
                            if (universalResponse != null || universalResponse.hasError()) {
                                str = "native_scar_signals_upload_failure_time";
                            } else {
                                str = "native_scar_signals_upload_success_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, str, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl(j2))), AndroidFetchSignalsAndSendUseCase.this.getTags(list2), null, null, Boxing.boxInt(this.$tokenNumber), 24, null);
                            return Unit.INSTANCE;
                        }
                        j = this.J$0;
                        list = (List) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            signals = obj;
                        } catch (Throwable th3) {
                            th = th3;
                            Result.Companion companion4 = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    objM282constructorimpl = Result.m282constructorimpl(signals);
                    if (Result.m287isFailureimpl(objM282constructorimpl)) {
                        objM282constructorimpl = null;
                    }
                    BiddingSignals biddingSignals = (BiddingSignals) objM282constructorimpl;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, biddingSignals != null ? "native_scar_signals_collection_success_time" : "native_scar_signals_collection_failure_time", Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl(j))), AndroidFetchSignalsAndSendUseCase.this.getTags(list), null, null, Boxing.boxInt(this.$tokenNumber), 24, null);
                    if (biddingSignals == null) {
                        return Unit.INSTANCE;
                    }
                    long j4 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, "native_scar_signals_upload_started", null, null, null, null, Boxing.boxInt(this.$tokenNumber), 30, null);
                    AndroidFetchSignalsAndSendUseCase androidFetchSignalsAndSendUseCase2 = AndroidFetchSignalsAndSendUseCase.this;
                    ByteString byteString = this.$tokenId;
                    try {
                        HandleGetTokenRequest handleGetTokenRequest = androidFetchSignalsAndSendUseCase2.handleGetTokenRequest;
                        this.L$0 = list;
                        this.J$0 = j4;
                        this.label = 2;
                        objInvoke = handleGetTokenRequest.invoke(byteString, biddingSignals, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = j4;
                        list2 = list;
                        objM282constructorimpl2 = Result.m282constructorimpl(objInvoke);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) (Result.m287isFailureimpl(objM282constructorimpl2) ? null : objM282constructorimpl2);
                        if (universalResponse != null) {
                            str = "native_scar_signals_upload_failure_time";
                        } else {
                            str = "native_scar_signals_upload_failure_time";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidFetchSignalsAndSendUseCase.this.sendDiagnosticEvent, str, Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl(j2))), AndroidFetchSignalsAndSendUseCase.this.getTags(list2), null, null, Boxing.boxInt(this.$tokenNumber), 24, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        j2 = j4;
                        list2 = list;
                        Result.Companion companion5 = Result.INSTANCE;
                        objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            } catch (CancellationException e2) {
                throw e2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AndroidFetchSignalsAndSendUseCase(@NotNull CoroutineScope scope, @NotNull ScarManager scarManager, @NotNull HandleGetTokenRequest handleGetTokenRequest, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ScarEligibleEffectiveUseCase scarEligibleEffectiveUseCase) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(scarManager, "scarManager");
        Intrinsics.checkNotNullParameter(handleGetTokenRequest, "handleGetTokenRequest");
        Intrinsics.checkNotNullParameter(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter(scarEligibleEffectiveUseCase, "scarEligibleEffectiveUseCase");
        this.scope = scope;
        this.scarManager = scarManager;
        this.handleGetTokenRequest = handleGetTokenRequest;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scarEligibleEffectiveUseCase = scarEligibleEffectiveUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getTags(List<? extends AdFormatOuterClass.AdFormat> formats) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (formats.contains(AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER)) {
            linkedHashMap.put("banner", "true");
        }
        if (formats.contains(AdFormatOuterClass.AdFormat.AD_FORMAT_REWARDED)) {
            linkedHashMap.put(Constants.PLACEMENT_TYPE_REWARDED, "true");
        }
        if (formats.contains(AdFormatOuterClass.AdFormat.AD_FORMAT_INTERSTITIAL)) {
            linkedHashMap.put(Constants.PLACEMENT_TYPE_INTERSTITIAL, "true");
        }
        return linkedHashMap;
    }

    @Override // com.unity3d.ads.core.domain.scar.FetchSignalsAndSendUseCase
    @Nullable
    public Object invoke(int i, @NotNull ByteString byteString, @Nullable TokenConfiguration tokenConfiguration, @NotNull Continuation<? super Unit> continuation) {
        BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(tokenConfiguration, i, byteString, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
