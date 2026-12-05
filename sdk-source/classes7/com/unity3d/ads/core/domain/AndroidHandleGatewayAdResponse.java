package com.unity3d.ads.core.domain;

import android.content.Context;
import android.util.Base64;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AdPlayerScope;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.Invocation;
import com.unity3d.ads.adplayer.WebViewBridge;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.AllowedPiiOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.OperativeEventErrorDataKt;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import java.net.URI;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ3\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010%JI\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0096Bø\u0001\u0000¢\u0006\u0002\u00102R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse;", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "getWebViewContainerUseCase", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "getWebViewBridge", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "getHandleInvocationsFromAdViewer", "Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "getLatestWebViewConfiguration", "Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;", "adPlayerScope", "Lcom/unity3d/ads/adplayer/AdPlayerScope;", "getAdPlayer", "Lcom/unity3d/ads/core/domain/GetAdPlayer;", "cacheWebViewAssets", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "(Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/domain/HandleInvocationsFromAdViewer;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;Lcom/unity3d/ads/core/domain/GetLatestWebViewConfiguration;Lcom/unity3d/ads/adplayer/AdPlayerScope;Lcom/unity3d/ads/core/domain/GetAdPlayer;Lcom/unity3d/ads/core/domain/CacheWebViewAssets;)V", "cleanup", "", "t", "", "opportunityId", "Lcom/google/protobuf/ByteString;", "response", "Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;", "adPlayer", "Lcom/unity3d/ads/adplayer/AdPlayer;", "(Ljava/lang/Throwable;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Lcom/unity3d/ads/adplayer/AdPlayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "context", "Landroid/content/Context;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "", "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "", "(Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/AdResponseOuterClass$AdResponse;Landroid/content/Context;Ljava/lang/String;Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidHandleGatewayAdResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidHandleGatewayAdResponse.kt\ncom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 4 OperativeEventErrorDataKt.kt\ngatewayprotocol/v1/OperativeEventErrorDataKtKt\n*L\n1#1,246:1\n1#2:247\n1#2:261\n79#3,5:248\n113#3,7:253\n10#4:260\n*S KotlinDebug\n*F\n+ 1 AndroidHandleGatewayAdResponse.kt\ncom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse\n*L\n232#1:261\n145#1:248,5\n145#1:253,7\n232#1:260\n*E\n"})
public final class AndroidHandleGatewayAdResponse implements HandleGatewayAdResponse {

    @NotNull
    private final AdPlayerScope adPlayerScope;

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CacheWebViewAssets cacheWebViewAssets;

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetAdPlayer getAdPlayer;

    @NotNull
    private final HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer;

    @NotNull
    private final GetLatestWebViewConfiguration getLatestWebViewConfiguration;

    @NotNull
    private final GetOperativeEventApi getOperativeEventApi;

    @NotNull
    private final GetWebViewBridgeUseCase getWebViewBridge;

    @NotNull
    private final AndroidGetWebViewContainerUseCase getWebViewContainerUseCase;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", i = {0}, l = {237, 243}, m = "cleanup", n = {"adPlayer"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.cleanup(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse", f = "AndroidHandleGatewayAdResponse.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5}, l = {98, 115, 146, 189, 193, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE}, m = "invoke", n = {"this", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "this", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", "webviewConfiguration", "tmpAdObject", "this", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adType", "adPlayer", "tmpAdObject", "webViewUrl", "base64ImpressionConfiguration", "mark$iv$iv", "this", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "opportunityId", "response", HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID, "adPlayer", "adObject", "loadAdViewerStartedTime", "this", "opportunityId", "response", "adPlayer", "adObject", "loadEvent", "t"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return AndroidHandleGatewayAdResponse.this.invoke(null, null, null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lgatewayprotocol/v1/AllowedPiiOuterClass$AllowedPii;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$2", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {163}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<AllowedPiiOuterClass.AllowedPii, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$adPlayer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull AllowedPiiOuterClass.AllowedPii allowedPii, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(allowedPii, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AllowedPiiOuterClass.AllowedPii allowedPii = (AllowedPiiOuterClass.AllowedPii) this.L$0;
                AdPlayer adPlayer = this.$adPlayer.element;
                byte[] byteArray = allowedPii.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "it.toByteArray()");
                this.label = 1;
                if (adPlayer.onAllowedPiiChange(byteArray, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$3", f = "AndroidHandleGatewayAdResponse.kt", i = {0}, l = {177}, m = "invokeSuspend", n = {"mark$iv$iv"}, s = {"J$0"})
    @SourceDebugExtension({"SMAP\nAndroidHandleGatewayAdResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidHandleGatewayAdResponse.kt\ncom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse$invoke$3\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n79#2,5:247\n113#2,6:252\n119#2:259\n1#3:258\n*S KotlinDebug\n*F\n+ 1 AndroidHandleGatewayAdResponse.kt\ncom/unity3d/ads/core/domain/AndroidHandleGatewayAdResponse$invoke$3\n*L\n176#1:247,5\n176#1:252,6\n176#1:259\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ AdObject $tmpAdObject;
        final /* synthetic */ String $webViewUrl;
        final /* synthetic */ AndroidWebViewContainer $webviewContainer;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AndroidWebViewContainer androidWebViewContainer, String str, AdObject adObject, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$webviewContainer = androidWebViewContainer;
            this.$webViewUrl = str;
            this.$tmpAdObject = adObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass3(this.$webviewContainer, this.$webViewUrl, this.$tmpAdObject, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            long j;
            Object objM282constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidWebViewContainer androidWebViewContainer = this.$webviewContainer;
                String str = this.$webViewUrl;
                long j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.J$0 = j2;
                    this.label = 1;
                    if (androidWebViewContainer.loadUrl(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    j = j2;
                } catch (Throwable th) {
                    th = th;
                    j = j2;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                }
            }
            objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
            TimedValue timedValue = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
            AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
            AdObject adObject = this.$tmpAdObject;
            Object value = ((Result) timedValue.component1()).getValue();
            SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse.sendDiagnosticEvent, Result.m288isSuccessimpl(value) ? "native_load_file_task_success_time" : "native_load_file_task_failure_time", Boxing.boxDouble(Duration.toDouble-impl(timedValue.component2-UwyO8pc(), DurationUnit.MILLISECONDS)), null, null, adObject, null, 44, null);
            ResultKt.throwOnFailure(value);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$4", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ LoadEvent $loadEvent;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(LoadEvent loadEvent, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$loadEvent = loadEvent;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass4(this.$loadEvent, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                Error error = new Error(((LoadEvent.Error) this.$loadEvent).getMessage());
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = this.$adPlayer.element;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(error, byteString, adResponse, adPlayer, this) == coroutine_suspended) {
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
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidHandleGatewayAdResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse$invoke$5", f = "AndroidHandleGatewayAdResponse.kt", i = {}, l = {Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<AdPlayer> $adPlayer;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ AdResponseOuterClass.AdResponse $response;
        final /* synthetic */ CancellationException $t;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(CancellationException cancellationException, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, Ref.ObjectRef<AdPlayer> objectRef, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$t = cancellationException;
            this.$opportunityId = byteString;
            this.$response = adResponse;
            this.$adPlayer = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidHandleGatewayAdResponse.this.new AnonymousClass5(this.$t, this.$opportunityId, this.$response, this.$adPlayer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse = AndroidHandleGatewayAdResponse.this;
                CancellationException cancellationException = this.$t;
                ByteString byteString = this.$opportunityId;
                AdResponseOuterClass.AdResponse adResponse = this.$response;
                AdPlayer adPlayer = this.$adPlayer.element;
                this.label = 1;
                if (androidHandleGatewayAdResponse.cleanup(cancellationException, byteString, adResponse, adPlayer, this) == coroutine_suspended) {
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
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AndroidHandleGatewayAdResponse(@NotNull AdRepository adRepository, @NotNull AndroidGetWebViewContainerUseCase getWebViewContainerUseCase, @NotNull GetWebViewBridgeUseCase getWebViewBridge, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull HandleInvocationsFromAdViewer getHandleInvocationsFromAdViewer, @NotNull CampaignRepository campaignRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull GetOperativeEventApi getOperativeEventApi, @NotNull GetLatestWebViewConfiguration getLatestWebViewConfiguration, @NotNull AdPlayerScope adPlayerScope, @NotNull GetAdPlayer getAdPlayer, @NotNull CacheWebViewAssets cacheWebViewAssets) {
        Intrinsics.checkNotNullParameter(adRepository, "adRepository");
        Intrinsics.checkNotNullParameter(getWebViewContainerUseCase, "getWebViewContainerUseCase");
        Intrinsics.checkNotNullParameter(getWebViewBridge, "getWebViewBridge");
        Intrinsics.checkNotNullParameter(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.checkNotNullParameter(getHandleInvocationsFromAdViewer, "getHandleInvocationsFromAdViewer");
        Intrinsics.checkNotNullParameter(campaignRepository, "campaignRepository");
        Intrinsics.checkNotNullParameter(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter(getOperativeEventApi, "getOperativeEventApi");
        Intrinsics.checkNotNullParameter(getLatestWebViewConfiguration, "getLatestWebViewConfiguration");
        Intrinsics.checkNotNullParameter(adPlayerScope, "adPlayerScope");
        Intrinsics.checkNotNullParameter(getAdPlayer, "getAdPlayer");
        Intrinsics.checkNotNullParameter(cacheWebViewAssets, "cacheWebViewAssets");
        this.adRepository = adRepository;
        this.getWebViewContainerUseCase = getWebViewContainerUseCase;
        this.getWebViewBridge = getWebViewBridge;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getHandleInvocationsFromAdViewer = getHandleInvocationsFromAdViewer;
        this.campaignRepository = campaignRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getOperativeEventApi = getOperativeEventApi;
        this.getLatestWebViewConfiguration = getLatestWebViewConfiguration;
        this.adPlayerScope = adPlayerScope;
        this.getAdPlayer = getAdPlayer;
        this.cacheWebViewAssets = cacheWebViewAssets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public final Object cleanup(Throwable th, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, AdPlayer adPlayer, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String message;
        AdPlayer adPlayer2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                AdPlayer adPlayer3 = (AdPlayer) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                adPlayer2 = adPlayer3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        OperativeEventErrorDataKt.Dsl.Companion companion = OperativeEventErrorDataKt.Dsl.INSTANCE;
        OperativeEventRequestOuterClass.OperativeEventErrorData.Builder builderNewBuilder = OperativeEventRequestOuterClass.OperativeEventErrorData.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        OperativeEventErrorDataKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setErrorType(OperativeEventRequestOuterClass.OperativeEventErrorType.OPERATIVE_EVENT_ERROR_TYPE_UNSPECIFIED);
        Throwable cause = th.getCause();
        if ((cause == null || (message = cause.getMessage()) == null) && (message = th.getMessage()) == null) {
            message = "";
        }
        dsl_create.setMessage(message);
        OperativeEventRequestOuterClass.OperativeEventErrorData operativeEventErrorData_build = dsl_create._build();
        GetOperativeEventApi getOperativeEventApi = this.getOperativeEventApi;
        OperativeEventRequestOuterClass.OperativeEventType operativeEventType = OperativeEventRequestOuterClass.OperativeEventType.OPERATIVE_EVENT_TYPE_LOAD_ERROR;
        ByteString trackingToken = adResponse.getTrackingToken();
        Intrinsics.checkNotNullExpressionValue(trackingToken, "response.trackingToken");
        ByteString byteString2 = operativeEventErrorData_build.toByteString();
        Intrinsics.checkNotNullExpressionValue(byteString2, "operativeEventErrorData.toByteString()");
        adPlayer2 = adPlayer;
        anonymousClass1.L$0 = adPlayer2;
        anonymousClass1.label = 1;
        if (getOperativeEventApi.invoke(operativeEventType, byteString, trackingToken, byteString2, (48 & 16) != 0 ? null : null, (48 & 32) != 0 ? null : null, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (adPlayer2 == null) {
            return Unit.INSTANCE;
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        if (adPlayer2.destroy(anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x037c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0386  */
    /* JADX WARN: Code duplicated, block: B:113:0x04b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:117:0x04c2 A[Catch: CancellationException -> 0x0537, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0537, blocks: (B:115:0x04bc, B:117:0x04c2, B:131:0x053a), top: B:173:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:121:0x050c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x050d  */
    /* JADX WARN: Code duplicated, block: B:131:0x053a A[Catch: CancellationException -> 0x0537, TRY_ENTER, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0537, blocks: (B:115:0x04bc, B:117:0x04c2, B:131:0x053a), top: B:173:0x04bc }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0568 A[Catch: CancellationException -> 0x0532, TryCatch #10 {CancellationException -> 0x0532, blocks: (B:119:0x04db, B:133:0x0555, B:135:0x0568, B:142:0x0581, B:137:0x056e, B:139:0x0574, B:141:0x057c), top: B:184:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x056e A[Catch: CancellationException -> 0x0532, TryCatch #10 {CancellationException -> 0x0532, blocks: (B:119:0x04db, B:133:0x0555, B:135:0x0568, B:142:0x0581, B:137:0x056e, B:139:0x0574, B:141:0x057c), top: B:184:0x04c0 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x05eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:160:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:164:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x025f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0260  */
    /* JADX WARN: Code duplicated, block: B:74:0x026c A[Catch: CancellationException -> 0x012b, TryCatch #11 {CancellationException -> 0x012b, blocks: (B:99:0x0340, B:72:0x0262, B:74:0x026c, B:76:0x0284, B:81:0x029c, B:83:0x02a5, B:86:0x02c3, B:36:0x0122, B:68:0x0206), top: B:185:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0284 A[Catch: CancellationException -> 0x012b, TryCatch #11 {CancellationException -> 0x012b, blocks: (B:99:0x0340, B:72:0x0262, B:74:0x026c, B:76:0x0284, B:81:0x029c, B:83:0x02a5, B:86:0x02c3, B:36:0x0122, B:68:0x0206), top: B:185:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0298  */
    /* JADX WARN: Code duplicated, block: B:79:0x0299  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x029c A[Catch: CancellationException -> 0x012b, TRY_LEAVE, TryCatch #11 {CancellationException -> 0x012b, blocks: (B:99:0x0340, B:72:0x0262, B:74:0x026c, B:76:0x0284, B:81:0x029c, B:83:0x02a5, B:86:0x02c3, B:36:0x0122, B:68:0x0206), top: B:185:0x0122 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:91:0x031c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x031d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [T, com.unity3d.ads.adplayer.AdPlayer] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v25, types: [long] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r55v2, types: [com.unity3d.ads.core.domain.AndroidHandleGatewayAdResponse] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v39 */
    @Override // com.unity3d.ads.core.domain.HandleGatewayAdResponse
    @Nullable
    public Object invoke(@NotNull UnityAdsLoadOptions unityAdsLoadOptions, @NotNull ByteString byteString, @NotNull AdResponseOuterClass.AdResponse adResponse, @NotNull Context context, @NotNull String str, @NotNull DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z, @NotNull Continuation<? super LoadResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ByteString byteString2;
        AdResponseOuterClass.AdResponse adResponse2;
        ?? r6;
        Ref.ObjectRef objectRef;
        ByteString byteString3;
        AdResponseOuterClass.AdResponse adResponse3;
        String str2;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
        boolean z2;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse;
        String errorText;
        ErrorOuterClass.PublicErrorCode errorCode;
        WebViewConfiguration webViewConfiguration;
        AdObject adObject;
        CacheWebViewAssets cacheWebViewAssets;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
        String it;
        String query;
        String str3;
        String strEncodeToString;
        AdObject adObject2;
        long j;
        String str4;
        Throwable th;
        String str5;
        AdResponseOuterClass.AdResponse adResponse4;
        AdObject adObject3;
        ByteString byteString4;
        Ref.ObjectRef objectRef2;
        String str6;
        AdObject adObject4;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse2;
        String base64ImpressionConfiguration;
        Object objM282constructorimpl;
        String str7;
        String str8;
        UnityAdsLoadOptions unityAdsLoadOptions4;
        Object value;
        String str9;
        AdObject adObjectCopy;
        long j2;
        UnityAdsLoadOptions unityAdsLoadOptions5;
        String str10;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse3;
        UnityAdsLoadOptions unityAdsLoadOptions6;
        String str11;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse4;
        Ref.ObjectRef objectRef3;
        AdObject adObject5;
        ?? r3;
        LoadEvent loadEvent;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse5;
        String str12;
        String objectId;
        JSONObject data;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse6;
        NonCancellable nonCancellable;
        AnonymousClass4 anonymousClass4;
        AdObject adObject6;
        AdResponseOuterClass.AdResponse adResponse5;
        ByteString byteString5;
        AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse7;
        LoadEvent loadEvent2;
        NonCancellable nonCancellable2;
        AnonymousClass5 anonymousClass5;
        CancellationException cancellationException;
        Throwable cause;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objInvoke = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objInvoke);
                Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                try {
                    try {
                        if (adResponse.hasError()) {
                            ErrorOuterClass.PublicErrorCode errorCode2 = adResponse.getError().getErrorCode();
                            Intrinsics.checkNotNullExpressionValue(errorCode2, "response.error.errorCode");
                            ErrorOuterClass.Error error = adResponse.getError();
                            if (error == null || (errorCode = error.getErrorCode()) == null || (errorText = UnityAdsErrorKt.getLoadErrorMsg(errorCode)) == null) {
                                errorText = adResponse.getError().getErrorText();
                            }
                            return new LoadResult.Failure(errorCode2, errorText, null, "gateway", adResponse.getError().getErrorText(), false, 36, null);
                        }
                        if (adResponse.getAdData().isEmpty()) {
                            return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_NO_FILL, null, "no_fill", null, false, 52, null);
                        }
                        GetLatestWebViewConfiguration getLatestWebViewConfiguration = this.getLatestWebViewConfiguration;
                        String entryPoint = adResponse.getWebviewConfiguration().getEntryPoint();
                        Integer numBoxInt = Boxing.boxInt(adResponse.getWebviewConfiguration().getVersion());
                        List<String> additionalFilesList = adResponse.getWebviewConfiguration().getAdditionalFilesList();
                        String type = adResponse.getWebviewConfiguration().getType();
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = unityAdsLoadOptions;
                        byteString2 = byteString;
                        try {
                            anonymousClass1.L$2 = byteString2;
                            adResponse2 = adResponse;
                            try {
                                anonymousClass1.L$3 = adResponse2;
                                str2 = str;
                                anonymousClass1.L$4 = str2;
                                diagnosticAdType2 = diagnosticAdType;
                                anonymousClass1.L$5 = diagnosticAdType2;
                                anonymousClass1.L$6 = objectRef4;
                                anonymousClass1.Z$0 = z;
                                anonymousClass1.label = 1;
                                Object objInvoke2 = getLatestWebViewConfiguration.invoke(entryPoint, numBoxInt, additionalFilesList, type, anonymousClass1);
                                if (objInvoke2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                z2 = z;
                                objectRef = objectRef4;
                                byteString3 = byteString2;
                                adResponse3 = adResponse2;
                                unityAdsLoadOptions2 = unityAdsLoadOptions;
                                androidHandleGatewayAdResponse = this;
                                objInvoke = objInvoke2;
                                webViewConfiguration = (WebViewConfiguration) objInvoke;
                                ByteString trackingToken = adResponse3.getTrackingToken();
                                Intrinsics.checkNotNullExpressionValue(trackingToken, "trackingToken");
                                adObject = new AdObject(byteString3, str2, trackingToken, false, null, null, null, false, null, null, null, unityAdsLoadOptions2, z2, diagnosticAdType2, null, null, null, null, null, 509944, null);
                                cacheWebViewAssets = androidHandleGatewayAdResponse.cacheWebViewAssets;
                                anonymousClass1.L$0 = androidHandleGatewayAdResponse;
                                anonymousClass1.L$1 = unityAdsLoadOptions2;
                                anonymousClass1.L$2 = byteString3;
                                anonymousClass1.L$3 = adResponse3;
                                anonymousClass1.L$4 = str2;
                                anonymousClass1.L$5 = diagnosticAdType2;
                                anonymousClass1.L$6 = objectRef;
                                anonymousClass1.L$7 = webViewConfiguration;
                                anonymousClass1.L$8 = adObject;
                                anonymousClass1.label = 2;
                                if (cacheWebViewAssets.invoke(webViewConfiguration, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                unityAdsLoadOptions3 = unityAdsLoadOptions2;
                                diagnosticAdType3 = diagnosticAdType2;
                                if (webViewConfiguration.getEntryPoint().length() == 0) {
                                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "no_webview_entry_point", null, false, 52, null);
                                }
                                it = SdkProperties.getConfigUrl();
                                Intrinsics.checkNotNullExpressionValue(it, "it");
                                if (!StringsKt.endsWith$default(it, ".html", false, 2, (Object) null)) {
                                    it = null;
                                }
                                if (it == null) {
                                    it = webViewConfiguration.getEntryPoint();
                                }
                                try {
                                    URI uri = new URI(it);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("?platform=android&mode=ad-viewer&webviewType=");
                                    sb.append(webViewConfiguration.getType());
                                    sb.append('&');
                                    query = uri.getQuery();
                                    if (query == null) {
                                        query = "";
                                    }
                                    sb.append(query);
                                    str3 = StringsKt.substringBeforeLast$default(it, "?", (String) null, 2, (Object) null) + sb.toString();
                                    strEncodeToString = Base64.encodeToString(adResponse3.getImpressionConfiguration().toByteArray(), 2);
                                    adObject2 = adObject;
                                    j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase = androidHandleGatewayAdResponse.getWebViewContainerUseCase;
                                        AdPlayerScope adPlayerScope = androidHandleGatewayAdResponse.adPlayerScope;
                                        anonymousClass1.L$0 = androidHandleGatewayAdResponse;
                                        anonymousClass1.L$1 = unityAdsLoadOptions3;
                                        anonymousClass1.L$2 = byteString3;
                                        anonymousClass1.L$3 = adResponse3;
                                        anonymousClass1.L$4 = str2;
                                        anonymousClass1.L$5 = diagnosticAdType3;
                                        anonymousClass1.L$6 = objectRef;
                                        anonymousClass1.L$7 = adObject2;
                                        anonymousClass1.L$8 = str3;
                                        anonymousClass1.L$9 = strEncodeToString;
                                        anonymousClass1.J$0 = j;
                                        str4 = strEncodeToString;
                                        try {
                                            anonymousClass1.label = 3;
                                            objInvoke = androidGetWebViewContainerUseCase.invoke(adPlayerScope, adObject2, anonymousClass1);
                                            if (objInvoke == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            adResponse4 = adResponse3;
                                            adObject3 = adObject2;
                                            byteString4 = byteString3;
                                            objectRef2 = objectRef;
                                            str6 = str4;
                                            objM282constructorimpl = Result.m282constructorimpl((AndroidWebViewContainer) objInvoke);
                                            base64ImpressionConfiguration = str6;
                                            adObject4 = adObject3;
                                            objectRef = objectRef2;
                                            byteString3 = byteString4;
                                            adResponse3 = adResponse4;
                                            androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                                            UnityAdsLoadOptions unityAdsLoadOptions7 = unityAdsLoadOptions3;
                                            str7 = str3;
                                            str8 = str2;
                                            unityAdsLoadOptions4 = unityAdsLoadOptions7;
                                            try {
                                                TimedValue timedValue = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
                                                value = ((Result) timedValue.component1()).getValue();
                                                long j3 = timedValue.component2-UwyO8pc();
                                                SendDiagnosticEvent sendDiagnosticEvent = androidHandleGatewayAdResponse2.sendDiagnosticEvent;
                                                if (Result.m288isSuccessimpl(value)) {
                                                    str9 = "native_webview_success_time";
                                                } else {
                                                    str9 = "native_webview_failure_time";
                                                }
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str9, Boxing.boxDouble(Duration.toDouble-impl(j3, DurationUnit.MILLISECONDS)), null, null, adObject4, null, 44, null);
                                                Object value2 = ((Result) timedValue.getValue()).getValue();
                                                ResultKt.throwOnFailure(value2);
                                                AndroidWebViewContainer androidWebViewContainer = (AndroidWebViewContainer) value2;
                                                WebViewBridge webViewBridgeInvoke = androidHandleGatewayAdResponse2.getWebViewBridge.invoke(androidWebViewContainer, androidHandleGatewayAdResponse2.adPlayerScope);
                                                ?? Invoke = androidHandleGatewayAdResponse2.getAdPlayer.invoke(webViewBridgeInvoke, androidWebViewContainer, byteString3, diagnosticAdType3);
                                                objectRef.element = Invoke;
                                                AdObject adObject7 = adObject4;
                                                adObjectCopy = adObject7.copy((523775 & 1) != 0 ? adObject7.opportunityId : null, (523775 & 2) != 0 ? adObject7.placementId : null, (523775 & 4) != 0 ? adObject7.trackingToken : null, (523775 & 8) != 0 ? adObject7.isScarAd : false, (523775 & 16) != 0 ? adObject7.scarQueryId : null, (523775 & 32) != 0 ? adObject7.scarAdUnitId : null, (523775 & 64) != 0 ? adObject7.scarAdString : null, (523775 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? adObject7.isOfferwallAd : false, (523775 & 256) != 0 ? adObject7.offerwallPlacementName : null, (523775 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? adObject7.adPlayer : (AdPlayer) Invoke, (523775 & 1024) != 0 ? adObject7.playerServerId : null, (523775 & 2048) != 0 ? adObject7.loadOptions : null, (523775 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? adObject7.isHeaderBidding : false, (523775 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? adObject7.adType : null, (523775 & 16384) != 0 ? adObject7.ttl : null, (523775 & 32768) != 0 ? adObject7.state : null, (523775 & 65536) != 0 ? adObject7.loadConfiguration : null, (523775 & 131072) != 0 ? adObject7.showConfiguration : null, (523775 & 262144) != 0 ? adObject7.activity : null);
                                                FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse2.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef, null)), ((AdPlayer) objectRef.element).getScope());
                                                j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                                                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse2.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy, null, 46, null);
                                                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer = androidHandleGatewayAdResponse2.getHandleInvocationsFromAdViewer;
                                                SharedFlow<Invocation> onInvocation = webViewBridgeInvoke.getOnInvocation();
                                                ByteString adData = adResponse3.getAdData();
                                                Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                                                unityAdsLoadOptions5 = unityAdsLoadOptions4;
                                                String base64$default = ProtobufExtensionsKt.toBase64$default(adData, false, 1, null);
                                                ByteString adDataRefreshToken = adResponse3.getAdDataRefreshToken();
                                                Intrinsics.checkNotNullExpressionValue(adDataRefreshToken, "response.adDataRefreshToken");
                                                String base64$default2 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken, false, 1, null);
                                                Intrinsics.checkNotNullExpressionValue(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                                                str10 = str8;
                                                androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse2;
                                                try {
                                                    FlowKt.launchIn(handleInvocationsFromAdViewer.invoke(onInvocation, base64$default, base64$default2, base64ImpressionConfiguration, adObjectCopy, androidHandleGatewayAdResponse2.new AnonymousClass3(androidWebViewContainer, str7, adObject4, null)), ((AdPlayer) objectRef.element).getScope());
                                                    Flow<LoadEvent> onLoadEvent = ((AdPlayer) objectRef.element).getOnLoadEvent();
                                                    anonymousClass1.L$0 = androidHandleGatewayAdResponse3;
                                                    anonymousClass1.L$1 = unityAdsLoadOptions5;
                                                    anonymousClass1.L$2 = byteString3;
                                                    anonymousClass1.L$3 = adResponse3;
                                                    anonymousClass1.L$4 = str10;
                                                    anonymousClass1.L$5 = objectRef;
                                                    anonymousClass1.L$6 = adObjectCopy;
                                                    anonymousClass1.L$7 = null;
                                                    anonymousClass1.L$8 = null;
                                                    anonymousClass1.L$9 = null;
                                                    anonymousClass1.J$0 = j2;
                                                    anonymousClass1.label = 4;
                                                    objInvoke = FlowKt.single(onLoadEvent, anonymousClass1);
                                                    coroutine_suspended = coroutine_suspended;
                                                    if (objInvoke == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    unityAdsLoadOptions6 = unityAdsLoadOptions5;
                                                    str11 = str10;
                                                    androidHandleGatewayAdResponse4 = androidHandleGatewayAdResponse3;
                                                    objectRef3 = objectRef;
                                                    adObject5 = adObjectCopy;
                                                    r3 = j2;
                                                    try {
                                                        loadEvent = (LoadEvent) objInvoke;
                                                        try {
                                                            if (!(loadEvent instanceof LoadEvent.Error)) {
                                                                SendDiagnosticEvent sendDiagnosticEvent2 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                                                                Double dBoxDouble = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                                                                androidHandleGatewayAdResponse5 = androidHandleGatewayAdResponse4;
                                                                str12 = str11;
                                                                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, "native_create_ad_object_success_time", dBoxDouble, null, null, adObject5, null, 44, null);
                                                                androidHandleGatewayAdResponse5.campaignRepository.setLoadTimestamp(byteString3);
                                                                androidHandleGatewayAdResponse5.adRepository.addAd(byteString3, adObject5);
                                                                objectId = unityAdsLoadOptions6.getObjectId();
                                                                if ((objectId != null || StringsKt.isBlank(objectId)) && (data = unityAdsLoadOptions6.getData()) != null && !data.has(LegacyLoadUseCase.KEY_AD_MARKUP)) {
                                                                    androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                                                                }
                                                                return new LoadResult.Success(adObject5);
                                                            }
                                                            SendDiagnosticEvent sendDiagnosticEvent3 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                                                            Double dBoxDouble2 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                                                            androidHandleGatewayAdResponse6 = androidHandleGatewayAdResponse4;
                                                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, "native_create_ad_object_failure_time", dBoxDouble2, null, null, adObject5, null, 44, null);
                                                            nonCancellable = NonCancellable.INSTANCE;
                                                            anonymousClass4 = androidHandleGatewayAdResponse6.new AnonymousClass4(loadEvent, byteString3, adResponse3, objectRef3, null);
                                                            anonymousClass1.L$0 = androidHandleGatewayAdResponse6;
                                                            anonymousClass1.L$1 = byteString3;
                                                            anonymousClass1.L$2 = adResponse3;
                                                            anonymousClass1.L$3 = objectRef3;
                                                            anonymousClass1.L$4 = adObject5;
                                                            anonymousClass1.L$5 = loadEvent;
                                                            anonymousClass1.L$6 = null;
                                                            anonymousClass1.label = 5;
                                                            if (BuildersKt.withContext(nonCancellable, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            adObject6 = adObject5;
                                                            objectRef = objectRef3;
                                                            adResponse5 = adResponse3;
                                                            byteString5 = byteString3;
                                                            androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse6;
                                                            loadEvent2 = loadEvent;
                                                            try {
                                                                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
                                                            } catch (CancellationException e) {
                                                                e = e;
                                                                ByteString byteString6 = byteString5;
                                                                adResponse3 = adResponse5;
                                                                r6 = androidHandleGatewayAdResponse7;
                                                                byteString3 = byteString6;
                                                                nonCancellable2 = NonCancellable.INSTANCE;
                                                                anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                                                                anonymousClass1.L$0 = e;
                                                                anonymousClass1.L$1 = null;
                                                                anonymousClass1.L$2 = null;
                                                                anonymousClass1.L$3 = null;
                                                                anonymousClass1.L$4 = null;
                                                                anonymousClass1.L$5 = null;
                                                                anonymousClass1.L$6 = null;
                                                                anonymousClass1.L$7 = null;
                                                                anonymousClass1.L$8 = null;
                                                                anonymousClass1.L$9 = null;
                                                                anonymousClass1.label = 6;
                                                                if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                                                                    return coroutine_suspended;
                                                                }
                                                                cancellationException = e;
                                                                cause = cancellationException.getCause();
                                                                if (cause == null) {
                                                                    throw cancellationException;
                                                                }
                                                                throw cause;
                                                            }
                                                        } catch (CancellationException e2) {
                                                            e = e2;
                                                            objectRef = objectRef3;
                                                            r6 = r3;
                                                            nonCancellable2 = NonCancellable.INSTANCE;
                                                            anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                                                            anonymousClass1.L$0 = e;
                                                            anonymousClass1.L$1 = null;
                                                            anonymousClass1.L$2 = null;
                                                            anonymousClass1.L$3 = null;
                                                            anonymousClass1.L$4 = null;
                                                            anonymousClass1.L$5 = null;
                                                            anonymousClass1.L$6 = null;
                                                            anonymousClass1.L$7 = null;
                                                            anonymousClass1.L$8 = null;
                                                            anonymousClass1.L$9 = null;
                                                            anonymousClass1.label = 6;
                                                            if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            cancellationException = e;
                                                            cause = cancellationException.getCause();
                                                            if (cause == null) {
                                                                throw cancellationException;
                                                            }
                                                            throw cause;
                                                        }
                                                    } catch (CancellationException e3) {
                                                        e = e3;
                                                        r3 = androidHandleGatewayAdResponse4;
                                                    }
                                                } catch (CancellationException e4) {
                                                    e = e4;
                                                    coroutine_suspended = coroutine_suspended;
                                                    r6 = androidHandleGatewayAdResponse3;
                                                }
                                            } catch (CancellationException e5) {
                                                e = e5;
                                                coroutine_suspended = coroutine_suspended;
                                                r6 = androidHandleGatewayAdResponse2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th = th;
                                            str5 = str4;
                                            Result.Companion companion2 = Result.INSTANCE;
                                            Object objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                                            adObject4 = adObject2;
                                            androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                                            base64ImpressionConfiguration = str5;
                                            objM282constructorimpl = objM282constructorimpl2;
                                            UnityAdsLoadOptions unityAdsLoadOptions8 = unityAdsLoadOptions3;
                                            str7 = str3;
                                            str8 = str2;
                                            unityAdsLoadOptions4 = unityAdsLoadOptions8;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str4 = strEncodeToString;
                                    }
                                } catch (Throwable unused) {
                                    try {
                                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "invalid_url", it, false, 36, null);
                                    } catch (CancellationException e6) {
                                        e = e6;
                                        r6 = androidHandleGatewayAdResponse;
                                        nonCancellable2 = NonCancellable.INSTANCE;
                                        anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                                        anonymousClass1.L$0 = e;
                                        anonymousClass1.L$1 = null;
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.L$4 = null;
                                        anonymousClass1.L$5 = null;
                                        anonymousClass1.L$6 = null;
                                        anonymousClass1.L$7 = null;
                                        anonymousClass1.L$8 = null;
                                        anonymousClass1.L$9 = null;
                                        anonymousClass1.label = 6;
                                        if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        cancellationException = e;
                                        cause = cancellationException.getCause();
                                        if (cause == null) {
                                            throw cancellationException;
                                        }
                                        throw cause;
                                    }
                                }
                            } catch (CancellationException e7) {
                                e = e7;
                                coroutine_suspended = coroutine_suspended;
                                r6 = this;
                                objectRef = objectRef4;
                                byteString3 = byteString2;
                                adResponse3 = adResponse2;
                            }
                        } catch (CancellationException e8) {
                            e = e8;
                            adResponse2 = adResponse;
                        }
                    } catch (CancellationException e9) {
                        e = e9;
                        byteString3 = byteString;
                        adResponse3 = adResponse;
                        r6 = this;
                        coroutine_suspended = coroutine_suspended;
                        objectRef = objectRef4;
                    }
                } catch (CancellationException e10) {
                    e = e10;
                    byteString2 = byteString;
                }
                adResponse2 = adResponse;
                coroutine_suspended = coroutine_suspended;
                r6 = this;
                objectRef = objectRef4;
                byteString3 = byteString2;
                adResponse3 = adResponse2;
                nonCancellable2 = NonCancellable.INSTANCE;
                anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                anonymousClass1.L$0 = e;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.L$8 = null;
                anonymousClass1.L$9 = null;
                anonymousClass1.label = 6;
                if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                cancellationException = e;
                cause = cancellationException.getCause();
                if (cause == null) {
                    throw cancellationException;
                }
                throw cause;
            case 1:
                boolean z3 = anonymousClass1.Z$0;
                objectRef = (Ref.ObjectRef) anonymousClass1.L$6;
                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass1.L$5;
                String str13 = (String) anonymousClass1.L$4;
                adResponse3 = (AdResponseOuterClass.AdResponse) anonymousClass1.L$3;
                byteString3 = (ByteString) anonymousClass1.L$2;
                unityAdsLoadOptions2 = (UnityAdsLoadOptions) anonymousClass1.L$1;
                androidHandleGatewayAdResponse = (AndroidHandleGatewayAdResponse) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    z2 = z3;
                    diagnosticAdType2 = diagnosticAdType4;
                    str2 = str13;
                    webViewConfiguration = (WebViewConfiguration) objInvoke;
                    ByteString trackingToken2 = adResponse3.getTrackingToken();
                    Intrinsics.checkNotNullExpressionValue(trackingToken2, "trackingToken");
                    adObject = new AdObject(byteString3, str2, trackingToken2, false, null, null, null, false, null, null, null, unityAdsLoadOptions2, z2, diagnosticAdType2, null, null, null, null, null, 509944, null);
                    cacheWebViewAssets = androidHandleGatewayAdResponse.cacheWebViewAssets;
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse;
                    anonymousClass1.L$1 = unityAdsLoadOptions2;
                    anonymousClass1.L$2 = byteString3;
                    anonymousClass1.L$3 = adResponse3;
                    anonymousClass1.L$4 = str2;
                    anonymousClass1.L$5 = diagnosticAdType2;
                    anonymousClass1.L$6 = objectRef;
                    anonymousClass1.L$7 = webViewConfiguration;
                    anonymousClass1.L$8 = adObject;
                    anonymousClass1.label = 2;
                    if (cacheWebViewAssets.invoke(webViewConfiguration, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unityAdsLoadOptions3 = unityAdsLoadOptions2;
                    diagnosticAdType3 = diagnosticAdType2;
                    if (webViewConfiguration.getEntryPoint().length() == 0) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "no_webview_entry_point", null, false, 52, null);
                    }
                    it = SdkProperties.getConfigUrl();
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (!StringsKt.endsWith$default(it, ".html", false, 2, (Object) null)) {
                        it = null;
                    }
                    if (it == null) {
                        it = webViewConfiguration.getEntryPoint();
                    }
                    URI uri2 = new URI(it);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("?platform=android&mode=ad-viewer&webviewType=");
                    sb2.append(webViewConfiguration.getType());
                    sb2.append('&');
                    query = uri2.getQuery();
                    if (query == null) {
                        query = "";
                    }
                    sb2.append(query);
                    str3 = StringsKt.substringBeforeLast$default(it, "?", (String) null, 2, (Object) null) + sb2.toString();
                    strEncodeToString = Base64.encodeToString(adResponse3.getImpressionConfiguration().toByteArray(), 2);
                    adObject2 = adObject;
                    j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    Result.Companion companion3 = Result.INSTANCE;
                    AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase2 = androidHandleGatewayAdResponse.getWebViewContainerUseCase;
                    AdPlayerScope adPlayerScope2 = androidHandleGatewayAdResponse.adPlayerScope;
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse;
                    anonymousClass1.L$1 = unityAdsLoadOptions3;
                    anonymousClass1.L$2 = byteString3;
                    anonymousClass1.L$3 = adResponse3;
                    anonymousClass1.L$4 = str2;
                    anonymousClass1.L$5 = diagnosticAdType3;
                    anonymousClass1.L$6 = objectRef;
                    anonymousClass1.L$7 = adObject2;
                    anonymousClass1.L$8 = str3;
                    anonymousClass1.L$9 = strEncodeToString;
                    anonymousClass1.J$0 = j;
                    str4 = strEncodeToString;
                    anonymousClass1.label = 3;
                    objInvoke = androidGetWebViewContainerUseCase2.invoke(adPlayerScope2, adObject2, anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adResponse4 = adResponse3;
                    adObject3 = adObject2;
                    byteString4 = byteString3;
                    objectRef2 = objectRef;
                    str6 = str4;
                    objM282constructorimpl = Result.m282constructorimpl((AndroidWebViewContainer) objInvoke);
                    base64ImpressionConfiguration = str6;
                    adObject4 = adObject3;
                    objectRef = objectRef2;
                    byteString3 = byteString4;
                    adResponse3 = adResponse4;
                    androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions9 = unityAdsLoadOptions3;
                    str7 = str3;
                    str8 = str2;
                    unityAdsLoadOptions4 = unityAdsLoadOptions9;
                    TimedValue timedValue2 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
                    value = ((Result) timedValue2.component1()).getValue();
                    long j4 = timedValue2.component2-UwyO8pc();
                    SendDiagnosticEvent sendDiagnosticEvent4 = androidHandleGatewayAdResponse2.sendDiagnosticEvent;
                    if (Result.m288isSuccessimpl(value)) {
                        str9 = "native_webview_success_time";
                    } else {
                        str9 = "native_webview_failure_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str9, Boxing.boxDouble(Duration.toDouble-impl(j4, DurationUnit.MILLISECONDS)), null, null, adObject4, null, 44, null);
                    Object value3 = ((Result) timedValue2.getValue()).getValue();
                    ResultKt.throwOnFailure(value3);
                    AndroidWebViewContainer androidWebViewContainer2 = (AndroidWebViewContainer) value3;
                    WebViewBridge webViewBridgeInvoke2 = androidHandleGatewayAdResponse2.getWebViewBridge.invoke(androidWebViewContainer2, androidHandleGatewayAdResponse2.adPlayerScope);
                    ?? Invoke2 = androidHandleGatewayAdResponse2.getAdPlayer.invoke(webViewBridgeInvoke2, androidWebViewContainer2, byteString3, diagnosticAdType3);
                    objectRef.element = Invoke2;
                    AdObject adObject8 = adObject4;
                    adObjectCopy = adObject8.copy((523775 & 1) != 0 ? adObject8.opportunityId : null, (523775 & 2) != 0 ? adObject8.placementId : null, (523775 & 4) != 0 ? adObject8.trackingToken : null, (523775 & 8) != 0 ? adObject8.isScarAd : false, (523775 & 16) != 0 ? adObject8.scarQueryId : null, (523775 & 32) != 0 ? adObject8.scarAdUnitId : null, (523775 & 64) != 0 ? adObject8.scarAdString : null, (523775 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? adObject8.isOfferwallAd : false, (523775 & 256) != 0 ? adObject8.offerwallPlacementName : null, (523775 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? adObject8.adPlayer : (AdPlayer) Invoke2, (523775 & 1024) != 0 ? adObject8.playerServerId : null, (523775 & 2048) != 0 ? adObject8.loadOptions : null, (523775 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? adObject8.isHeaderBidding : false, (523775 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? adObject8.adType : null, (523775 & 16384) != 0 ? adObject8.ttl : null, (523775 & 32768) != 0 ? adObject8.state : null, (523775 & 65536) != 0 ? adObject8.loadConfiguration : null, (523775 & 131072) != 0 ? adObject8.showConfiguration : null, (523775 & 262144) != 0 ? adObject8.activity : null);
                    FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse2.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef, null)), ((AdPlayer) objectRef.element).getScope());
                    j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse2.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy, null, 46, null);
                    HandleInvocationsFromAdViewer handleInvocationsFromAdViewer2 = androidHandleGatewayAdResponse2.getHandleInvocationsFromAdViewer;
                    SharedFlow<Invocation> onInvocation2 = webViewBridgeInvoke2.getOnInvocation();
                    ByteString adData2 = adResponse3.getAdData();
                    Intrinsics.checkNotNullExpressionValue(adData2, "response.adData");
                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                    String base64$default3 = ProtobufExtensionsKt.toBase64$default(adData2, false, 1, null);
                    ByteString adDataRefreshToken2 = adResponse3.getAdDataRefreshToken();
                    Intrinsics.checkNotNullExpressionValue(adDataRefreshToken2, "response.adDataRefreshToken");
                    String base64$default4 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken2, false, 1, null);
                    Intrinsics.checkNotNullExpressionValue(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                    str10 = str8;
                    androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse2;
                    FlowKt.launchIn(handleInvocationsFromAdViewer2.invoke(onInvocation2, base64$default3, base64$default4, base64ImpressionConfiguration, adObjectCopy, androidHandleGatewayAdResponse2.new AnonymousClass3(androidWebViewContainer2, str7, adObject4, null)), ((AdPlayer) objectRef.element).getScope());
                    Flow<LoadEvent> onLoadEvent2 = ((AdPlayer) objectRef.element).getOnLoadEvent();
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse3;
                    anonymousClass1.L$1 = unityAdsLoadOptions5;
                    anonymousClass1.L$2 = byteString3;
                    anonymousClass1.L$3 = adResponse3;
                    anonymousClass1.L$4 = str10;
                    anonymousClass1.L$5 = objectRef;
                    anonymousClass1.L$6 = adObjectCopy;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.label = 4;
                    objInvoke = FlowKt.single(onLoadEvent2, anonymousClass1);
                    coroutine_suspended = coroutine_suspended;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unityAdsLoadOptions6 = unityAdsLoadOptions5;
                    str11 = str10;
                    androidHandleGatewayAdResponse4 = androidHandleGatewayAdResponse3;
                    objectRef3 = objectRef;
                    adObject5 = adObjectCopy;
                    r3 = j2;
                    loadEvent = (LoadEvent) objInvoke;
                    if (!(loadEvent instanceof LoadEvent.Error)) {
                        SendDiagnosticEvent sendDiagnosticEvent5 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                        Double dBoxDouble3 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                        androidHandleGatewayAdResponse5 = androidHandleGatewayAdResponse4;
                        str12 = str11;
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent5, "native_create_ad_object_success_time", dBoxDouble3, null, null, adObject5, null, 44, null);
                        androidHandleGatewayAdResponse5.campaignRepository.setLoadTimestamp(byteString3);
                        androidHandleGatewayAdResponse5.adRepository.addAd(byteString3, adObject5);
                        objectId = unityAdsLoadOptions6.getObjectId();
                        if (objectId != null) {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        } else {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        }
                        return new LoadResult.Success(adObject5);
                    }
                    SendDiagnosticEvent sendDiagnosticEvent6 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                    Double dBoxDouble4 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                    androidHandleGatewayAdResponse6 = androidHandleGatewayAdResponse4;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent6, "native_create_ad_object_failure_time", dBoxDouble4, null, null, adObject5, null, 44, null);
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass4 = androidHandleGatewayAdResponse6.new AnonymousClass4(loadEvent, byteString3, adResponse3, objectRef3, null);
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse6;
                    anonymousClass1.L$1 = byteString3;
                    anonymousClass1.L$2 = adResponse3;
                    anonymousClass1.L$3 = objectRef3;
                    anonymousClass1.L$4 = adObject5;
                    anonymousClass1.L$5 = loadEvent;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adObject6 = adObject5;
                    objectRef = objectRef3;
                    adResponse5 = adResponse3;
                    byteString5 = byteString3;
                    androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse6;
                    loadEvent2 = loadEvent;
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
                } catch (CancellationException e11) {
                    e = e11;
                    r6 = androidHandleGatewayAdResponse;
                    nonCancellable2 = NonCancellable.INSTANCE;
                    anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                    anonymousClass1.L$0 = e;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.label = 6;
                    if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cancellationException = e;
                    cause = cancellationException.getCause();
                    if (cause == null) {
                        throw cancellationException;
                    }
                    throw cause;
                }
            case 2:
                adObject = (AdObject) anonymousClass1.L$8;
                webViewConfiguration = (WebViewConfiguration) anonymousClass1.L$7;
                objectRef = (Ref.ObjectRef) anonymousClass1.L$6;
                DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass1.L$5;
                String str14 = (String) anonymousClass1.L$4;
                AdResponseOuterClass.AdResponse adResponse6 = (AdResponseOuterClass.AdResponse) anonymousClass1.L$3;
                ByteString byteString7 = (ByteString) anonymousClass1.L$2;
                UnityAdsLoadOptions unityAdsLoadOptions10 = (UnityAdsLoadOptions) anonymousClass1.L$1;
                AndroidHandleGatewayAdResponse androidHandleGatewayAdResponse8 = (AndroidHandleGatewayAdResponse) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    diagnosticAdType3 = diagnosticAdType5;
                    str2 = str14;
                    adResponse3 = adResponse6;
                    byteString3 = byteString7;
                    unityAdsLoadOptions3 = unityAdsLoadOptions10;
                    androidHandleGatewayAdResponse = androidHandleGatewayAdResponse8;
                    if (webViewConfiguration.getEntryPoint().length() == 0) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "no_webview_entry_point", null, false, 52, null);
                    }
                    it = SdkProperties.getConfigUrl();
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (!StringsKt.endsWith$default(it, ".html", false, 2, (Object) null)) {
                        it = null;
                    }
                    if (it == null) {
                        it = webViewConfiguration.getEntryPoint();
                    }
                    URI uri3 = new URI(it);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("?platform=android&mode=ad-viewer&webviewType=");
                    sb3.append(webViewConfiguration.getType());
                    sb3.append('&');
                    query = uri3.getQuery();
                    if (query == null) {
                        query = "";
                    }
                    sb3.append(query);
                    str3 = StringsKt.substringBeforeLast$default(it, "?", (String) null, 2, (Object) null) + sb3.toString();
                    strEncodeToString = Base64.encodeToString(adResponse3.getImpressionConfiguration().toByteArray(), 2);
                    adObject2 = adObject;
                    j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    Result.Companion companion4 = Result.INSTANCE;
                    AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase3 = androidHandleGatewayAdResponse.getWebViewContainerUseCase;
                    AdPlayerScope adPlayerScope3 = androidHandleGatewayAdResponse.adPlayerScope;
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse;
                    anonymousClass1.L$1 = unityAdsLoadOptions3;
                    anonymousClass1.L$2 = byteString3;
                    anonymousClass1.L$3 = adResponse3;
                    anonymousClass1.L$4 = str2;
                    anonymousClass1.L$5 = diagnosticAdType3;
                    anonymousClass1.L$6 = objectRef;
                    anonymousClass1.L$7 = adObject2;
                    anonymousClass1.L$8 = str3;
                    anonymousClass1.L$9 = strEncodeToString;
                    anonymousClass1.J$0 = j;
                    str4 = strEncodeToString;
                    anonymousClass1.label = 3;
                    objInvoke = androidGetWebViewContainerUseCase3.invoke(adPlayerScope3, adObject2, anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adResponse4 = adResponse3;
                    adObject3 = adObject2;
                    byteString4 = byteString3;
                    objectRef2 = objectRef;
                    str6 = str4;
                    objM282constructorimpl = Result.m282constructorimpl((AndroidWebViewContainer) objInvoke);
                    base64ImpressionConfiguration = str6;
                    adObject4 = adObject3;
                    objectRef = objectRef2;
                    byteString3 = byteString4;
                    adResponse3 = adResponse4;
                    androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions11 = unityAdsLoadOptions3;
                    str7 = str3;
                    str8 = str2;
                    unityAdsLoadOptions4 = unityAdsLoadOptions11;
                    TimedValue timedValue3 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
                    value = ((Result) timedValue3.component1()).getValue();
                    long j5 = timedValue3.component2-UwyO8pc();
                    SendDiagnosticEvent sendDiagnosticEvent7 = androidHandleGatewayAdResponse2.sendDiagnosticEvent;
                    if (Result.m288isSuccessimpl(value)) {
                        str9 = "native_webview_success_time";
                    } else {
                        str9 = "native_webview_failure_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent7, str9, Boxing.boxDouble(Duration.toDouble-impl(j5, DurationUnit.MILLISECONDS)), null, null, adObject4, null, 44, null);
                    Object value4 = ((Result) timedValue3.getValue()).getValue();
                    ResultKt.throwOnFailure(value4);
                    AndroidWebViewContainer androidWebViewContainer3 = (AndroidWebViewContainer) value4;
                    WebViewBridge webViewBridgeInvoke3 = androidHandleGatewayAdResponse2.getWebViewBridge.invoke(androidWebViewContainer3, androidHandleGatewayAdResponse2.adPlayerScope);
                    ?? Invoke3 = androidHandleGatewayAdResponse2.getAdPlayer.invoke(webViewBridgeInvoke3, androidWebViewContainer3, byteString3, diagnosticAdType3);
                    objectRef.element = Invoke3;
                    AdObject adObject9 = adObject4;
                    adObjectCopy = adObject9.copy((523775 & 1) != 0 ? adObject9.opportunityId : null, (523775 & 2) != 0 ? adObject9.placementId : null, (523775 & 4) != 0 ? adObject9.trackingToken : null, (523775 & 8) != 0 ? adObject9.isScarAd : false, (523775 & 16) != 0 ? adObject9.scarQueryId : null, (523775 & 32) != 0 ? adObject9.scarAdUnitId : null, (523775 & 64) != 0 ? adObject9.scarAdString : null, (523775 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? adObject9.isOfferwallAd : false, (523775 & 256) != 0 ? adObject9.offerwallPlacementName : null, (523775 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? adObject9.adPlayer : (AdPlayer) Invoke3, (523775 & 1024) != 0 ? adObject9.playerServerId : null, (523775 & 2048) != 0 ? adObject9.loadOptions : null, (523775 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? adObject9.isHeaderBidding : false, (523775 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? adObject9.adType : null, (523775 & 16384) != 0 ? adObject9.ttl : null, (523775 & 32768) != 0 ? adObject9.state : null, (523775 & 65536) != 0 ? adObject9.loadConfiguration : null, (523775 & 131072) != 0 ? adObject9.showConfiguration : null, (523775 & 262144) != 0 ? adObject9.activity : null);
                    FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse2.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef, null)), ((AdPlayer) objectRef.element).getScope());
                    j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse2.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy, null, 46, null);
                    HandleInvocationsFromAdViewer handleInvocationsFromAdViewer3 = androidHandleGatewayAdResponse2.getHandleInvocationsFromAdViewer;
                    SharedFlow<Invocation> onInvocation3 = webViewBridgeInvoke3.getOnInvocation();
                    ByteString adData3 = adResponse3.getAdData();
                    Intrinsics.checkNotNullExpressionValue(adData3, "response.adData");
                    unityAdsLoadOptions5 = unityAdsLoadOptions4;
                    String base64$default5 = ProtobufExtensionsKt.toBase64$default(adData3, false, 1, null);
                    ByteString adDataRefreshToken3 = adResponse3.getAdDataRefreshToken();
                    Intrinsics.checkNotNullExpressionValue(adDataRefreshToken3, "response.adDataRefreshToken");
                    String base64$default6 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken3, false, 1, null);
                    Intrinsics.checkNotNullExpressionValue(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                    str10 = str8;
                    androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse2;
                    FlowKt.launchIn(handleInvocationsFromAdViewer3.invoke(onInvocation3, base64$default5, base64$default6, base64ImpressionConfiguration, adObjectCopy, androidHandleGatewayAdResponse2.new AnonymousClass3(androidWebViewContainer3, str7, adObject4, null)), ((AdPlayer) objectRef.element).getScope());
                    Flow<LoadEvent> onLoadEvent3 = ((AdPlayer) objectRef.element).getOnLoadEvent();
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse3;
                    anonymousClass1.L$1 = unityAdsLoadOptions5;
                    anonymousClass1.L$2 = byteString3;
                    anonymousClass1.L$3 = adResponse3;
                    anonymousClass1.L$4 = str10;
                    anonymousClass1.L$5 = objectRef;
                    anonymousClass1.L$6 = adObjectCopy;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.J$0 = j2;
                    anonymousClass1.label = 4;
                    objInvoke = FlowKt.single(onLoadEvent3, anonymousClass1);
                    coroutine_suspended = coroutine_suspended;
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    unityAdsLoadOptions6 = unityAdsLoadOptions5;
                    str11 = str10;
                    androidHandleGatewayAdResponse4 = androidHandleGatewayAdResponse3;
                    objectRef3 = objectRef;
                    adObject5 = adObjectCopy;
                    r3 = j2;
                    loadEvent = (LoadEvent) objInvoke;
                    if (!(loadEvent instanceof LoadEvent.Error)) {
                        SendDiagnosticEvent sendDiagnosticEvent8 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                        Double dBoxDouble5 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                        androidHandleGatewayAdResponse5 = androidHandleGatewayAdResponse4;
                        str12 = str11;
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent8, "native_create_ad_object_success_time", dBoxDouble5, null, null, adObject5, null, 44, null);
                        androidHandleGatewayAdResponse5.campaignRepository.setLoadTimestamp(byteString3);
                        androidHandleGatewayAdResponse5.adRepository.addAd(byteString3, adObject5);
                        objectId = unityAdsLoadOptions6.getObjectId();
                        if (objectId != null) {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        } else {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        }
                        return new LoadResult.Success(adObject5);
                    }
                    SendDiagnosticEvent sendDiagnosticEvent9 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                    Double dBoxDouble6 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                    androidHandleGatewayAdResponse6 = androidHandleGatewayAdResponse4;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent9, "native_create_ad_object_failure_time", dBoxDouble6, null, null, adObject5, null, 44, null);
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass4 = androidHandleGatewayAdResponse6.new AnonymousClass4(loadEvent, byteString3, adResponse3, objectRef3, null);
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse6;
                    anonymousClass1.L$1 = byteString3;
                    anonymousClass1.L$2 = adResponse3;
                    anonymousClass1.L$3 = objectRef3;
                    anonymousClass1.L$4 = adObject5;
                    anonymousClass1.L$5 = loadEvent;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adObject6 = adObject5;
                    objectRef = objectRef3;
                    adResponse5 = adResponse3;
                    byteString5 = byteString3;
                    androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse6;
                    loadEvent2 = loadEvent;
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
                } catch (CancellationException e12) {
                    e = e12;
                    adResponse3 = adResponse6;
                    coroutine_suspended = coroutine_suspended;
                    byteString3 = byteString7;
                    r6 = androidHandleGatewayAdResponse8;
                }
                break;
            case 3:
                j = anonymousClass1.J$0;
                str6 = (String) anonymousClass1.L$9;
                str3 = (String) anonymousClass1.L$8;
                adObject3 = (AdObject) anonymousClass1.L$7;
                objectRef2 = (Ref.ObjectRef) anonymousClass1.L$6;
                diagnosticAdType3 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) anonymousClass1.L$5;
                str2 = (String) anonymousClass1.L$4;
                adResponse4 = (AdResponseOuterClass.AdResponse) anonymousClass1.L$3;
                byteString4 = (ByteString) anonymousClass1.L$2;
                unityAdsLoadOptions3 = (UnityAdsLoadOptions) anonymousClass1.L$1;
                androidHandleGatewayAdResponse = (AndroidHandleGatewayAdResponse) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    objM282constructorimpl = Result.m282constructorimpl((AndroidWebViewContainer) objInvoke);
                    base64ImpressionConfiguration = str6;
                    adObject4 = adObject3;
                    objectRef = objectRef2;
                    byteString3 = byteString4;
                    adResponse3 = adResponse4;
                    androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions12 = unityAdsLoadOptions3;
                    str7 = str3;
                    str8 = str2;
                    unityAdsLoadOptions4 = unityAdsLoadOptions12;
                } catch (Throwable th4) {
                    th = th4;
                    str5 = str6;
                    objectRef = objectRef2;
                    byteString3 = byteString4;
                    adObject2 = adObject3;
                    adResponse3 = adResponse4;
                    Result.Companion companion5 = Result.INSTANCE;
                    Object objM282constructorimpl3 = Result.m282constructorimpl(ResultKt.createFailure(th));
                    adObject4 = adObject2;
                    androidHandleGatewayAdResponse2 = androidHandleGatewayAdResponse;
                    base64ImpressionConfiguration = str5;
                    objM282constructorimpl = objM282constructorimpl3;
                    UnityAdsLoadOptions unityAdsLoadOptions13 = unityAdsLoadOptions3;
                    str7 = str3;
                    str8 = str2;
                    unityAdsLoadOptions4 = unityAdsLoadOptions13;
                }
                TimedValue timedValue4 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
                value = ((Result) timedValue4.component1()).getValue();
                long j6 = timedValue4.component2-UwyO8pc();
                SendDiagnosticEvent sendDiagnosticEvent10 = androidHandleGatewayAdResponse2.sendDiagnosticEvent;
                if (Result.m288isSuccessimpl(value)) {
                    str9 = "native_webview_success_time";
                } else {
                    str9 = "native_webview_failure_time";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent10, str9, Boxing.boxDouble(Duration.toDouble-impl(j6, DurationUnit.MILLISECONDS)), null, null, adObject4, null, 44, null);
                Object value5 = ((Result) timedValue4.getValue()).getValue();
                ResultKt.throwOnFailure(value5);
                AndroidWebViewContainer androidWebViewContainer4 = (AndroidWebViewContainer) value5;
                WebViewBridge webViewBridgeInvoke4 = androidHandleGatewayAdResponse2.getWebViewBridge.invoke(androidWebViewContainer4, androidHandleGatewayAdResponse2.adPlayerScope);
                ?? Invoke4 = androidHandleGatewayAdResponse2.getAdPlayer.invoke(webViewBridgeInvoke4, androidWebViewContainer4, byteString3, diagnosticAdType3);
                objectRef.element = Invoke4;
                AdObject adObject10 = adObject4;
                adObjectCopy = adObject10.copy((523775 & 1) != 0 ? adObject10.opportunityId : null, (523775 & 2) != 0 ? adObject10.placementId : null, (523775 & 4) != 0 ? adObject10.trackingToken : null, (523775 & 8) != 0 ? adObject10.isScarAd : false, (523775 & 16) != 0 ? adObject10.scarQueryId : null, (523775 & 32) != 0 ? adObject10.scarAdUnitId : null, (523775 & 64) != 0 ? adObject10.scarAdString : null, (523775 & Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE) != 0 ? adObject10.isOfferwallAd : false, (523775 & 256) != 0 ? adObject10.offerwallPlacementName : null, (523775 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? adObject10.adPlayer : (AdPlayer) Invoke4, (523775 & 1024) != 0 ? adObject10.playerServerId : null, (523775 & 2048) != 0 ? adObject10.loadOptions : null, (523775 & ConstantsKt.DEFAULT_BLOCK_SIZE) != 0 ? adObject10.isHeaderBidding : false, (523775 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? adObject10.adType : null, (523775 & 16384) != 0 ? adObject10.ttl : null, (523775 & 32768) != 0 ? adObject10.state : null, (523775 & 65536) != 0 ? adObject10.loadConfiguration : null, (523775 & 131072) != 0 ? adObject10.showConfiguration : null, (523775 & 262144) != 0 ? adObject10.activity : null);
                FlowKt.launchIn(FlowKt.onEach(androidHandleGatewayAdResponse2.deviceInfoRepository.getAllowedPii(), new AnonymousClass2(objectRef, null)), ((AdPlayer) objectRef.element).getScope());
                j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                SendDiagnosticEvent.DefaultImpls.invoke$default(androidHandleGatewayAdResponse2.sendDiagnosticEvent, "native_load_started_ad_viewer", null, null, null, adObjectCopy, null, 46, null);
                HandleInvocationsFromAdViewer handleInvocationsFromAdViewer4 = androidHandleGatewayAdResponse2.getHandleInvocationsFromAdViewer;
                SharedFlow<Invocation> onInvocation4 = webViewBridgeInvoke4.getOnInvocation();
                ByteString adData4 = adResponse3.getAdData();
                Intrinsics.checkNotNullExpressionValue(adData4, "response.adData");
                unityAdsLoadOptions5 = unityAdsLoadOptions4;
                String base64$default7 = ProtobufExtensionsKt.toBase64$default(adData4, false, 1, null);
                ByteString adDataRefreshToken4 = adResponse3.getAdDataRefreshToken();
                Intrinsics.checkNotNullExpressionValue(adDataRefreshToken4, "response.adDataRefreshToken");
                String base64$default8 = ProtobufExtensionsKt.toBase64$default(adDataRefreshToken4, false, 1, null);
                Intrinsics.checkNotNullExpressionValue(base64ImpressionConfiguration, "base64ImpressionConfiguration");
                str10 = str8;
                androidHandleGatewayAdResponse3 = androidHandleGatewayAdResponse2;
                FlowKt.launchIn(handleInvocationsFromAdViewer4.invoke(onInvocation4, base64$default7, base64$default8, base64ImpressionConfiguration, adObjectCopy, androidHandleGatewayAdResponse2.new AnonymousClass3(androidWebViewContainer4, str7, adObject4, null)), ((AdPlayer) objectRef.element).getScope());
                Flow<LoadEvent> onLoadEvent4 = ((AdPlayer) objectRef.element).getOnLoadEvent();
                anonymousClass1.L$0 = androidHandleGatewayAdResponse3;
                anonymousClass1.L$1 = unityAdsLoadOptions5;
                anonymousClass1.L$2 = byteString3;
                anonymousClass1.L$3 = adResponse3;
                anonymousClass1.L$4 = str10;
                anonymousClass1.L$5 = objectRef;
                anonymousClass1.L$6 = adObjectCopy;
                anonymousClass1.L$7 = null;
                anonymousClass1.L$8 = null;
                anonymousClass1.L$9 = null;
                anonymousClass1.J$0 = j2;
                anonymousClass1.label = 4;
                objInvoke = FlowKt.single(onLoadEvent4, anonymousClass1);
                coroutine_suspended = coroutine_suspended;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                unityAdsLoadOptions6 = unityAdsLoadOptions5;
                str11 = str10;
                androidHandleGatewayAdResponse4 = androidHandleGatewayAdResponse3;
                objectRef3 = objectRef;
                adObject5 = adObjectCopy;
                r3 = j2;
                loadEvent = (LoadEvent) objInvoke;
                if (!(loadEvent instanceof LoadEvent.Error)) {
                    SendDiagnosticEvent sendDiagnosticEvent11 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                    Double dBoxDouble7 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                    androidHandleGatewayAdResponse5 = androidHandleGatewayAdResponse4;
                    str12 = str11;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent11, "native_create_ad_object_success_time", dBoxDouble7, null, null, adObject5, null, 44, null);
                    androidHandleGatewayAdResponse5.campaignRepository.setLoadTimestamp(byteString3);
                    androidHandleGatewayAdResponse5.adRepository.addAd(byteString3, adObject5);
                    objectId = unityAdsLoadOptions6.getObjectId();
                    if (objectId != null) {
                        androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                    } else {
                        androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                    }
                    return new LoadResult.Success(adObject5);
                }
                SendDiagnosticEvent sendDiagnosticEvent12 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                Double dBoxDouble8 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                androidHandleGatewayAdResponse6 = androidHandleGatewayAdResponse4;
                SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent12, "native_create_ad_object_failure_time", dBoxDouble8, null, null, adObject5, null, 44, null);
                nonCancellable = NonCancellable.INSTANCE;
                anonymousClass4 = androidHandleGatewayAdResponse6.new AnonymousClass4(loadEvent, byteString3, adResponse3, objectRef3, null);
                anonymousClass1.L$0 = androidHandleGatewayAdResponse6;
                anonymousClass1.L$1 = byteString3;
                anonymousClass1.L$2 = adResponse3;
                anonymousClass1.L$3 = objectRef3;
                anonymousClass1.L$4 = adObject5;
                anonymousClass1.L$5 = loadEvent;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                if (BuildersKt.withContext(nonCancellable, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                adObject6 = adObject5;
                objectRef = objectRef3;
                adResponse5 = adResponse3;
                byteString5 = byteString3;
                androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse6;
                loadEvent2 = loadEvent;
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
            case 4:
                long j7 = anonymousClass1.J$0;
                adObject5 = (AdObject) anonymousClass1.L$6;
                objectRef3 = (Ref.ObjectRef) anonymousClass1.L$5;
                String str15 = (String) anonymousClass1.L$4;
                AdResponseOuterClass.AdResponse adResponse7 = (AdResponseOuterClass.AdResponse) anonymousClass1.L$3;
                ByteString byteString8 = (ByteString) anonymousClass1.L$2;
                UnityAdsLoadOptions unityAdsLoadOptions14 = (UnityAdsLoadOptions) anonymousClass1.L$1;
                androidHandleGatewayAdResponse = (AndroidHandleGatewayAdResponse) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    str11 = str15;
                    adResponse3 = adResponse7;
                    coroutine_suspended = coroutine_suspended;
                    byteString3 = byteString8;
                    unityAdsLoadOptions6 = unityAdsLoadOptions14;
                    androidHandleGatewayAdResponse4 = androidHandleGatewayAdResponse;
                    r3 = j7;
                    loadEvent = (LoadEvent) objInvoke;
                    if (!(loadEvent instanceof LoadEvent.Error)) {
                        SendDiagnosticEvent sendDiagnosticEvent13 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                        Double dBoxDouble9 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                        androidHandleGatewayAdResponse5 = androidHandleGatewayAdResponse4;
                        str12 = str11;
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent13, "native_create_ad_object_success_time", dBoxDouble9, null, null, adObject5, null, 44, null);
                        androidHandleGatewayAdResponse5.campaignRepository.setLoadTimestamp(byteString3);
                        androidHandleGatewayAdResponse5.adRepository.addAd(byteString3, adObject5);
                        objectId = unityAdsLoadOptions6.getObjectId();
                        if (objectId != null) {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        } else {
                            androidHandleGatewayAdResponse5.adRepository.enqueueOpportunityForPlacement(str12, byteString3);
                        }
                        return new LoadResult.Success(adObject5);
                    }
                    SendDiagnosticEvent sendDiagnosticEvent14 = androidHandleGatewayAdResponse4.sendDiagnosticEvent;
                    Double dBoxDouble10 = Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(TimeSource.Monotonic.ValueTimeMark.box-impl((long) r3)));
                    androidHandleGatewayAdResponse6 = androidHandleGatewayAdResponse4;
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent14, "native_create_ad_object_failure_time", dBoxDouble10, null, null, adObject5, null, 44, null);
                    nonCancellable = NonCancellable.INSTANCE;
                    anonymousClass4 = androidHandleGatewayAdResponse6.new AnonymousClass4(loadEvent, byteString3, adResponse3, objectRef3, null);
                    anonymousClass1.L$0 = androidHandleGatewayAdResponse6;
                    anonymousClass1.L$1 = byteString3;
                    anonymousClass1.L$2 = adResponse3;
                    anonymousClass1.L$3 = objectRef3;
                    anonymousClass1.L$4 = adObject5;
                    anonymousClass1.L$5 = loadEvent;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.label = 5;
                    if (BuildersKt.withContext(nonCancellable, anonymousClass4, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    adObject6 = adObject5;
                    objectRef = objectRef3;
                    adResponse5 = adResponse3;
                    byteString5 = byteString3;
                    androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse6;
                    loadEvent2 = loadEvent;
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
                } catch (CancellationException e13) {
                    e = e13;
                    objectRef = objectRef3;
                    adResponse3 = adResponse7;
                    byteString3 = byteString8;
                    r6 = androidHandleGatewayAdResponse;
                }
                break;
            case 5:
                loadEvent2 = (LoadEvent) anonymousClass1.L$5;
                adObject6 = (AdObject) anonymousClass1.L$4;
                objectRef = (Ref.ObjectRef) anonymousClass1.L$3;
                adResponse5 = (AdResponseOuterClass.AdResponse) anonymousClass1.L$2;
                byteString5 = (ByteString) anonymousClass1.L$1;
                androidHandleGatewayAdResponse7 = (AndroidHandleGatewayAdResponse) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objInvoke);
                    coroutine_suspended = coroutine_suspended;
                    androidHandleGatewayAdResponse7 = androidHandleGatewayAdResponse7;
                    return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, UnityAdsConstants.Messages.MSG_INTERNAL_ERROR, null, "adviewer", ((LoadEvent.Error) loadEvent2).getMessage(), adObject6.isScarAd(), 4, null);
                } catch (CancellationException e14) {
                    e = e14;
                    coroutine_suspended = coroutine_suspended;
                    ByteString byteString9 = byteString5;
                    adResponse3 = adResponse5;
                    r6 = androidHandleGatewayAdResponse7;
                    byteString3 = byteString9;
                    nonCancellable2 = NonCancellable.INSTANCE;
                    anonymousClass5 = new AnonymousClass5(e, byteString3, adResponse3, objectRef, null);
                    anonymousClass1.L$0 = e;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.L$9 = null;
                    anonymousClass1.label = 6;
                    if (BuildersKt.withContext(nonCancellable2, anonymousClass5, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    cancellationException = e;
                    cause = cancellationException.getCause();
                    if (cause == null) {
                        throw cancellationException;
                    }
                    throw cause;
                }
            case 6:
                cancellationException = (CancellationException) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                cause = cancellationException.getCause();
                if (cause == null) {
                    throw cancellationException;
                }
                throw cause;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
