package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import com.unity3d.ads.core.data.model.exception.NetworkTimeoutException;
import com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.unity3d.services.UnityAdsConstants;
import gatewayprotocol.v1.AdFormatOuterClass;
import gatewayprotocol.v1.AdPlayerConfigResponseOuterClass;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import gatewayprotocol.v1.UniversalResponseOuterClass;
import gatewayprotocol.v1.WebviewConfiguration;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationUnit;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AndroidLoad.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J0\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eH\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eH\u0002JC\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u0010!\u001a\u00020\"H\u0096Bø\u0001\u0000¢\u0006\u0002\u00103R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidLoad;", "Lcom/unity3d/ads/core/domain/Load;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getAdRequest", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "getAdPlayerConfigRequest", "Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;", "getRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "handleGatewayAdResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "gatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "adRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "validateExtrasSize", "Lcom/unity3d/ads/core/domain/ValidateExtrasSize;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/GetAdRequest;Lcom/unity3d/ads/core/domain/GetAdPlayerConfigRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/data/repository/AdRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lcom/unity3d/ads/core/domain/ValidateExtrasSize;)V", "getTmpAdObject", "Lcom/unity3d/ads/core/data/model/AdObject;", "opportunityId", "Lcom/google/protobuf/ByteString;", "placement", "", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "", "adType", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticAdType;", HandleInvocationsFromAdViewer.KEY_LOAD_OPTIONS, "Lcom/unity3d/ads/UnityAdsLoadOptions;", "handleGatewayException", "Lcom/unity3d/ads/core/data/model/LoadResult$Failure;", "e", "Lcom/unity3d/ads/core/data/model/exception/UnityAdsNetworkException;", "incrementLoadRequestAdmCount", "", "isBanner", "incrementLoadRequestCount", "invoke", "Lcom/unity3d/ads/core/data/model/LoadResult;", "context", "Landroid/content/Context;", "headerBiddingAdMarkup", "Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;", "bannerSize", "Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;", "(Landroid/content/Context;Ljava/lang/String;Lcom/google/protobuf/ByteString;Lgatewayprotocol/v1/HeaderBiddingAdMarkupOuterClass$HeaderBiddingAdMarkup;Lgatewayprotocol/v1/AdRequestOuterClass$BannerSize;Lcom/unity3d/ads/UnityAdsLoadOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidLoad implements Load {

    @NotNull
    private final AdRepository adRepository;

    @NotNull
    private final CoroutineDispatcher defaultDispatcher;

    @NotNull
    private final GatewayClient gatewayClient;

    @NotNull
    private final GetAdPlayerConfigRequest getAdPlayerConfigRequest;

    @NotNull
    private final GetAdRequest getAdRequest;

    @NotNull
    private final GetRequestPolicy getRequestPolicy;

    @NotNull
    private final HandleGatewayAdResponse handleGatewayAdResponse;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final ValidateExtrasSize validateExtrasSize;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidLoad$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidLoad.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/LoadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidLoad$invoke$2", f = "AndroidLoad.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {88, 92, 109, 113, 152}, m = "invokeSuspend", n = {"$this$withContext", "adType", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "adType", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "mark$iv$iv", "$this$withContext", "adType", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "adType", "tmpAdObject", HandleInvocationsFromAdViewer.KEY_IS_HEADER_BIDDING, "mark$iv$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "J$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "J$0"})
    @SourceDebugExtension({"SMAP\nAndroidLoad.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidLoad.kt\ncom/unity3d/ads/core/domain/AndroidLoad$invoke$2\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AdResponseKt.kt\ngatewayprotocol/v1/AdResponseKtKt\n*L\n1#1,224:1\n79#2,5:225\n113#2,7:230\n79#2,5:238\n113#2,7:243\n1#3:237\n1#3:251\n10#4:250\n*S KotlinDebug\n*F\n+ 1 AndroidLoad.kt\ncom/unity3d/ads/core/domain/AndroidLoad$invoke$2\n*L\n90#1:225,5\n90#1:230,7\n111#1:238,5\n111#1:243,7\n134#1:251\n134#1:250\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LoadResult>, Object> {
        final /* synthetic */ AdRequestOuterClass.BannerSize $bannerSize;
        final /* synthetic */ Context $context;
        final /* synthetic */ HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup $headerBiddingAdMarkup;
        final /* synthetic */ UnityAdsLoadOptions $loadOptions;
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ String $placement;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AdRequestOuterClass.BannerSize bannerSize, HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, ByteString byteString, String str, UnityAdsLoadOptions unityAdsLoadOptions, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bannerSize = bannerSize;
            this.$headerBiddingAdMarkup = headerBiddingAdMarkup;
            this.$opportunityId = byteString;
            this.$placement = str;
            this.$loadOptions = unityAdsLoadOptions;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AndroidLoad.this.new AnonymousClass2(this.$bannerSize, this.$headerBiddingAdMarkup, this.$opportunityId, this.$placement, this.$loadOptions, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02f7  */
        /* JADX WARN: Code duplicated, block: B:103:0x0325 A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:105:0x033e A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:109:0x0348  */
        /* JADX WARN: Code duplicated, block: B:112:0x0365 A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x03ce A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:117:0x03e7 A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:121:0x0412  */
        /* JADX WARN: Code duplicated, block: B:122:0x0415  */
        /* JADX WARN: Code duplicated, block: B:125:0x0428 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:128:0x042f A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:130:0x043d A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:131:0x0450 A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:132:0x0457 A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x045b  */
        /* JADX WARN: Code duplicated, block: B:135:0x045c A[Catch: UnityAdsNetworkException -> 0x0026, TryCatch #6 {UnityAdsNetworkException -> 0x0026, blocks: (B:9:0x001f, B:126:0x0429, B:128:0x042f, B:130:0x043d, B:131:0x0450, B:132:0x0457, B:135:0x045c, B:136:0x0461, B:97:0x02cd, B:101:0x02f9, B:103:0x0325, B:105:0x033e, B:110:0x034b, B:112:0x0365, B:114:0x03ce, B:115:0x03da, B:117:0x03e7, B:118:0x03f8, B:119:0x03fd, B:123:0x0416, B:96:0x02c2, B:21:0x0061, B:81:0x0259, B:68:0x01b7, B:72:0x01e3, B:67:0x01ac, B:29:0x009a, B:52:0x0150, B:32:0x00ae, B:34:0x00ba, B:36:0x00d2, B:41:0x00db, B:44:0x00e2, B:46:0x010c, B:48:0x011d, B:73:0x0215, B:75:0x0237, B:77:0x023b, B:43:0x00df), top: B:151:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x018c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x018d  */
        /* JADX WARN: Code duplicated, block: B:70:0x01de  */
        /* JADX WARN: Code duplicated, block: B:71:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:86:0x029c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:87:0x029d  */
        /* JADX WARN: Code duplicated, block: B:99:0x02f4  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v1, types: [int] */
        /* JADX WARN: Type inference failed for: r15v2, types: [int] */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r15v8 */
        /* JADX WARN: Type inference failed for: r3v10 */
        /* JADX WARN: Type inference failed for: r3v11 */
        /* JADX WARN: Type inference failed for: r3v12 */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v17 */
        /* JADX WARN: Type inference failed for: r3v18 */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        /* JADX WARN: Type inference failed for: r3v21 */
        /* JADX WARN: Type inference failed for: r3v24 */
        /* JADX WARN: Type inference failed for: r3v31 */
        /* JADX WARN: Type inference failed for: r3v35, types: [int] */
        /* JADX WARN: Type inference failed for: r3v38, types: [int] */
        /* JADX WARN: Type inference failed for: r3v39 */
        /* JADX WARN: Type inference failed for: r3v40 */
        /* JADX WARN: Type inference failed for: r3v41 */
        /* JADX WARN: Type inference failed for: r3v42 */
        /* JADX WARN: Type inference failed for: r3v43 */
        /* JADX WARN: Type inference failed for: r3v44 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /* JADX WARN: Type inference failed for: r3v46 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DefaultConstructorMarker defaultConstructorMarker;
            Object objInvoke;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType;
            AdObject adObject;
            DefaultConstructorMarker defaultConstructorMarker2;
            Object objInvoke2;
            AdObject adObject2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2;
            ?? r15;
            long j;
            long j2;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType3;
            AdObject adObject3;
            ?? r3;
            long j3;
            Object objRequest$default;
            Object objM282constructorimpl;
            ?? r4;
            Object value;
            String str;
            AdResponseOuterClass.AdResponse response;
            DefaultConstructorMarker defaultConstructorMarker3;
            ?? r16;
            long j4;
            String str2;
            AdObject adObject4;
            ?? r5;
            long j5;
            DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType4;
            Object objRequest$default2;
            Object objM282constructorimpl2;
            ?? r6;
            boolean z;
            Object objInvoke3;
            ?? r7;
            Object value2;
            String str3;
            UniversalResponseOuterClass.UniversalResponse universalResponse;
            AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse adPlayerConfigResponse;
            AdResponseKt.Dsl dsl_create;
            ByteString adData;
            ErrorOuterClass.PublicErrorCode errorCode;
            String loadErrorMsg;
            LoadResult loadResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z2 = true;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    if (!AndroidLoad.this.sessionRepository.isSdkInitialized()) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, false, 52, null);
                    }
                    boolean z3 = this.$bannerSize != null;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType5 = z3 ? DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_BANNER : DiagnosticEventRequestOuterClass.DiagnosticAdType.DIAGNOSTIC_AD_TYPE_FULLSCREEN;
                    boolean zIsEmpty = this.$headerBiddingAdMarkup.getAdData().isEmpty();
                    boolean z4 = !zIsEmpty;
                    AdObject tmpAdObject = AndroidLoad.this.getTmpAdObject(this.$opportunityId, this.$placement, z4, diagnosticAdType5, this.$loadOptions);
                    LoadConfigurationInternal loadConfigurationInternal = this.$loadOptions.loadConfiguration;
                    if (loadConfigurationInternal != null) {
                        AndroidLoad.this.validateExtrasSize.invoke(loadConfigurationInternal.getExtras(), "load", tmpAdObject);
                    }
                    if (zIsEmpty) {
                        AndroidLoad.this.incrementLoadRequestCount(z3);
                        GetAdRequest getAdRequest = AndroidLoad.this.getAdRequest;
                        String str4 = this.$placement;
                        ByteString byteString = this.$opportunityId;
                        AdRequestOuterClass.BannerSize bannerSize = this.$bannerSize;
                        LoadConfigurationInternal loadConfigurationInternal2 = this.$loadOptions.loadConfiguration;
                        this.L$0 = coroutineScope;
                        this.L$1 = diagnosticAdType5;
                        this.L$2 = tmpAdObject;
                        this.I$0 = z4 ? 1 : 0;
                        this.label = 1;
                        defaultConstructorMarker2 = null;
                        objInvoke2 = getAdRequest.invoke(str4, byteString, bannerSize, loadConfigurationInternal2, this);
                        if (objInvoke2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        adObject2 = tmpAdObject;
                        diagnosticAdType2 = diagnosticAdType5;
                        r15 = z4;
                        UniversalRequestOuterClass.UniversalRequest universalRequest = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                        RequestPolicy requestPolicyInvoke = AndroidLoad.this.getRequestPolicy.invoke();
                        AndroidLoad androidLoad = AndroidLoad.this;
                        j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                        Result.Companion companion = Result.INSTANCE;
                        GatewayClient gatewayClient = androidLoad.gatewayClient;
                        OperationType operationType = OperationType.LOAD;
                        this.L$0 = diagnosticAdType2;
                        this.L$1 = adObject2;
                        this.L$2 = defaultConstructorMarker2;
                        this.I$0 = r15;
                        this.J$0 = j;
                        this.label = 2;
                        j2 = j;
                        diagnosticAdType3 = diagnosticAdType2;
                        objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient, null, universalRequest, requestPolicyInvoke, operationType, this, 1, null);
                        if (objRequest$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        adObject3 = adObject2;
                        r3 = r15;
                        j3 = j2;
                        diagnosticAdType = diagnosticAdType3;
                        objM282constructorimpl = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                        r4 = r3;
                        AdObject adObject5 = adObject3;
                        TimedValue timedValue = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j3), defaultConstructorMarker2);
                        AndroidLoad androidLoad2 = AndroidLoad.this;
                        value = ((Result) timedValue.component1()).getValue();
                        long j6 = timedValue.component2-UwyO8pc();
                        SendDiagnosticEvent sendDiagnosticEvent = androidLoad2.sendDiagnosticEvent;
                        if (Result.m288isSuccessimpl(value)) {
                            str = "native_load_config_success_time";
                        } else {
                            str = "native_load_config_failure_time";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, str, Boxing.boxDouble(Duration.toDouble-impl(j6, DurationUnit.MILLISECONDS)), null, null, adObject5, null, 44, null);
                        Object value3 = ((Result) timedValue.getValue()).getValue();
                        ResultKt.throwOnFailure(value3);
                        response = ((UniversalResponseOuterClass.UniversalResponse) value3).getPayload().getAdResponse();
                        defaultConstructorMarker3 = defaultConstructorMarker2;
                        r6 = r4;
                        HandleGatewayAdResponse handleGatewayAdResponse = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                        ByteString byteString2 = this.$opportunityId;
                        Intrinsics.checkNotNullExpressionValue(response, "response");
                        Context context = this.$context;
                        String str5 = this.$placement;
                        if (r6 != 0) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        this.L$0 = defaultConstructorMarker3;
                        this.L$1 = defaultConstructorMarker3;
                        this.L$2 = defaultConstructorMarker3;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse.invoke(unityAdsLoadOptions, byteString2, response, context, str5, diagnosticAdType, z, this);
                        if (objInvoke3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        AndroidLoad.this.incrementLoadRequestAdmCount(z3);
                        GetAdPlayerConfigRequest getAdPlayerConfigRequest = AndroidLoad.this.getAdPlayerConfigRequest;
                        String str6 = this.$placement;
                        ByteString byteString3 = this.$opportunityId;
                        ByteString configurationToken = this.$headerBiddingAdMarkup.getConfigurationToken();
                        Intrinsics.checkNotNullExpressionValue(configurationToken, "headerBiddingAdMarkup.configurationToken");
                        AdFormatOuterClass.AdFormat adFormat = this.$bannerSize != null ? AdFormatOuterClass.AdFormat.AD_FORMAT_BANNER : null;
                        LoadConfigurationInternal loadConfigurationInternal3 = this.$loadOptions.loadConfiguration;
                        this.L$0 = coroutineScope;
                        this.L$1 = diagnosticAdType5;
                        this.L$2 = tmpAdObject;
                        this.I$0 = z4 ? 1 : 0;
                        this.label = 3;
                        defaultConstructorMarker = null;
                        objInvoke = getAdPlayerConfigRequest.invoke(str6, byteString3, configurationToken, adFormat, loadConfigurationInternal3, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        diagnosticAdType = diagnosticAdType5;
                        adObject = tmpAdObject;
                        r16 = z4;
                        UniversalRequestOuterClass.UniversalRequest universalRequest2 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                        RequestPolicy requestPolicyInvoke2 = AndroidLoad.this.getRequestPolicy.invoke();
                        AndroidLoad androidLoad3 = AndroidLoad.this;
                        j4 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                        Result.Companion companion2 = Result.INSTANCE;
                        GatewayClient gatewayClient2 = androidLoad3.gatewayClient;
                        OperationType operationType2 = OperationType.LOAD_HEADER_BIDDING;
                        this.L$0 = diagnosticAdType;
                        this.L$1 = adObject;
                        this.L$2 = defaultConstructorMarker;
                        this.I$0 = r16;
                        this.J$0 = j4;
                        this.label = 4;
                        diagnosticAdType4 = diagnosticAdType;
                        str2 = "native_load_config_failure_time";
                        defaultConstructorMarker3 = defaultConstructorMarker;
                        objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient2, null, universalRequest2, requestPolicyInvoke2, operationType2, this, 1, null);
                        if (objRequest$default2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        adObject4 = adObject;
                        r5 = r16;
                        j5 = j4;
                        diagnosticAdType = diagnosticAdType4;
                        objM282constructorimpl2 = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                        r7 = r5;
                        AdObject adObject6 = adObject4;
                        TimedValue timedValue2 = new TimedValue(Result.m281boximpl(objM282constructorimpl2), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j5), defaultConstructorMarker3);
                        AndroidLoad androidLoad4 = AndroidLoad.this;
                        value2 = ((Result) timedValue2.component1()).getValue();
                        long j7 = timedValue2.component2-UwyO8pc();
                        SendDiagnosticEvent sendDiagnosticEvent2 = androidLoad4.sendDiagnosticEvent;
                        if (Result.m288isSuccessimpl(value2)) {
                            str3 = "native_load_config_success_time";
                        } else {
                            str3 = str2;
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, str3, Boxing.boxDouble(Duration.toDouble-impl(j7, DurationUnit.MILLISECONDS)), null, null, adObject6, null, 44, null);
                        Object value4 = ((Result) timedValue2.getValue()).getValue();
                        ResultKt.throwOnFailure(value4);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) value4;
                        if (universalResponse.hasError()) {
                            ErrorOuterClass.PublicErrorCode errorCode2 = universalResponse.getError().getErrorCode();
                            Intrinsics.checkNotNullExpressionValue(errorCode2, "gatewayAdPlayerConfigResponse.error.errorCode");
                            errorCode = universalResponse.getError().getErrorCode();
                            if (errorCode != null) {
                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                            } else {
                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                            }
                            return new LoadResult.Failure(errorCode2, loadErrorMsg, null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                        }
                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup = this.$headerBiddingAdMarkup;
                        AdResponseKt.Dsl.Companion companion3 = AdResponseKt.Dsl.INSTANCE;
                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder = AdResponseOuterClass.AdResponse.newBuilder();
                        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
                        dsl_create = companion3._create(builderNewBuilder);
                        ByteString adData2 = headerBiddingAdMarkup.getAdData();
                        Intrinsics.checkNotNullExpressionValue(adData2, "headerBiddingAdMarkup.adData");
                        dsl_create.setAdData(adData2);
                        dsl_create.setAdDataVersion(headerBiddingAdMarkup.getAdDataVersion());
                        ByteString trackingToken = adPlayerConfigResponse.getTrackingToken();
                        Intrinsics.checkNotNullExpressionValue(trackingToken, "response.trackingToken");
                        dsl_create.setTrackingToken(trackingToken);
                        ByteString impressionConfiguration = adPlayerConfigResponse.getImpressionConfiguration();
                        Intrinsics.checkNotNullExpressionValue(impressionConfiguration, "response.impressionConfiguration");
                        dsl_create.setImpressionConfiguration(impressionConfiguration);
                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                        WebviewConfiguration.WebViewConfiguration webviewConfiguration = adPlayerConfigResponse.getWebviewConfiguration();
                        Intrinsics.checkNotNullExpressionValue(webviewConfiguration, "response.webviewConfiguration");
                        dsl_create.setWebviewConfiguration(webviewConfiguration);
                        ByteString adDataRefreshToken = adPlayerConfigResponse.getAdDataRefreshToken();
                        Intrinsics.checkNotNullExpressionValue(adDataRefreshToken, "response.adDataRefreshToken");
                        dsl_create.setAdDataRefreshToken(adDataRefreshToken);
                        if (adPlayerConfigResponse.hasError()) {
                            ErrorOuterClass.Error error = adPlayerConfigResponse.getError();
                            Intrinsics.checkNotNullExpressionValue(error, "response.error");
                            dsl_create.setError(error);
                        }
                        adData = adPlayerConfigResponse.getAdData();
                        Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                        if (ByteStringsKt.isNotEmpty(adData)) {
                            ByteString adData3 = adPlayerConfigResponse.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData3, "response.adData");
                            dsl_create.setAdData(adData3);
                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                        }
                        response = dsl_create._build();
                        r6 = r7;
                        HandleGatewayAdResponse handleGatewayAdResponse2 = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
                        ByteString byteString4 = this.$opportunityId;
                        Intrinsics.checkNotNullExpressionValue(response, "response");
                        Context context2 = this.$context;
                        String str7 = this.$placement;
                        if (r6 != 0) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        this.L$0 = defaultConstructorMarker3;
                        this.L$1 = defaultConstructorMarker3;
                        this.L$2 = defaultConstructorMarker3;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse2.invoke(unityAdsLoadOptions2, byteString4, response, context2, str7, diagnosticAdType, z, this);
                        if (objInvoke3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else if (i == 1) {
                    int i2 = this.I$0;
                    AdObject adObject7 = (AdObject) this.L$2;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType6 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    r15 = i2;
                    adObject2 = adObject7;
                    diagnosticAdType2 = diagnosticAdType6;
                    defaultConstructorMarker2 = null;
                    objInvoke2 = obj;
                    UniversalRequestOuterClass.UniversalRequest universalRequest3 = (UniversalRequestOuterClass.UniversalRequest) objInvoke2;
                    RequestPolicy requestPolicyInvoke3 = AndroidLoad.this.getRequestPolicy.invoke();
                    AndroidLoad androidLoad5 = AndroidLoad.this;
                    j = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    try {
                        Result.Companion companion4 = Result.INSTANCE;
                        GatewayClient gatewayClient3 = androidLoad5.gatewayClient;
                        OperationType operationType3 = OperationType.LOAD;
                        this.L$0 = diagnosticAdType2;
                        this.L$1 = adObject2;
                        this.L$2 = defaultConstructorMarker2;
                        this.I$0 = r15;
                        this.J$0 = j;
                        this.label = 2;
                        j2 = j;
                        diagnosticAdType3 = diagnosticAdType2;
                        try {
                            objRequest$default = GatewayClient.DefaultImpls.request$default(gatewayClient3, null, universalRequest3, requestPolicyInvoke3, operationType3, this, 1, null);
                            if (objRequest$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            adObject3 = adObject2;
                            r3 = r15;
                            j3 = j2;
                            diagnosticAdType = diagnosticAdType3;
                            objM282constructorimpl = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                            r4 = r3;
                            AdObject adObject8 = adObject3;
                            TimedValue timedValue3 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j3), defaultConstructorMarker2);
                            AndroidLoad androidLoad6 = AndroidLoad.this;
                            value = ((Result) timedValue3.component1()).getValue();
                            long j8 = timedValue3.component2-UwyO8pc();
                            SendDiagnosticEvent sendDiagnosticEvent3 = androidLoad6.sendDiagnosticEvent;
                            if (Result.m288isSuccessimpl(value)) {
                                str = "native_load_config_success_time";
                            } else {
                                str = "native_load_config_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent3, str, Boxing.boxDouble(Duration.toDouble-impl(j8, DurationUnit.MILLISECONDS)), null, null, adObject8, null, 44, null);
                            Object value5 = ((Result) timedValue3.getValue()).getValue();
                            ResultKt.throwOnFailure(value5);
                            response = ((UniversalResponseOuterClass.UniversalResponse) value5).getPayload().getAdResponse();
                            defaultConstructorMarker3 = defaultConstructorMarker2;
                            r6 = r4;
                            HandleGatewayAdResponse handleGatewayAdResponse3 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
                            ByteString byteString5 = this.$opportunityId;
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            Context context3 = this.$context;
                            String str8 = this.$placement;
                            if (r6 != 0) {
                                z = z2;
                            } else {
                                z = false;
                            }
                            this.L$0 = defaultConstructorMarker3;
                            this.L$1 = defaultConstructorMarker3;
                            this.L$2 = defaultConstructorMarker3;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse3.invoke(unityAdsLoadOptions3, byteString5, response, context3, str8, diagnosticAdType, z, this);
                            if (objInvoke3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th) {
                            th = th;
                            adObject3 = adObject2;
                            r3 = r15;
                            j3 = j2;
                            diagnosticAdType = diagnosticAdType3;
                            Result.Companion companion5 = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                            r4 = r3;
                            AdObject adObject9 = adObject3;
                            TimedValue timedValue4 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j3), defaultConstructorMarker2);
                            AndroidLoad androidLoad7 = AndroidLoad.this;
                            value = ((Result) timedValue4.component1()).getValue();
                            long j9 = timedValue4.component2-UwyO8pc();
                            SendDiagnosticEvent sendDiagnosticEvent4 = androidLoad7.sendDiagnosticEvent;
                            if (Result.m288isSuccessimpl(value)) {
                                str = "native_load_config_success_time";
                            } else {
                                str = "native_load_config_failure_time";
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent4, str, Boxing.boxDouble(Duration.toDouble-impl(j9, DurationUnit.MILLISECONDS)), null, null, adObject9, null, 44, null);
                            Object value6 = ((Result) timedValue4.getValue()).getValue();
                            ResultKt.throwOnFailure(value6);
                            response = ((UniversalResponseOuterClass.UniversalResponse) value6).getPayload().getAdResponse();
                            defaultConstructorMarker3 = defaultConstructorMarker2;
                            r6 = r4;
                            HandleGatewayAdResponse handleGatewayAdResponse4 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions4 = this.$loadOptions;
                            ByteString byteString6 = this.$opportunityId;
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            Context context4 = this.$context;
                            String str9 = this.$placement;
                            if (r6 != 0) {
                                z = z2;
                            } else {
                                z = false;
                            }
                            this.L$0 = defaultConstructorMarker3;
                            this.L$1 = defaultConstructorMarker3;
                            this.L$2 = defaultConstructorMarker3;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse4.invoke(unityAdsLoadOptions4, byteString6, response, context4, str9, diagnosticAdType, z, this);
                            if (objInvoke3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            loadResult = (LoadResult) objInvoke3;
                            if (loadResult instanceof LoadResult.Success) {
                                AdObject ad = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                if (ad == null) {
                                }
                            }
                            if (loadResult instanceof LoadResult.Failure) {
                                return loadResult;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = j;
                        diagnosticAdType3 = diagnosticAdType2;
                    }
                } else if (i == 2) {
                    j3 = this.J$0;
                    r3 = this.I$0;
                    adObject3 = (AdObject) this.L$1;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objRequest$default = obj;
                        z2 = true;
                        defaultConstructorMarker2 = null;
                        r3 = r3;
                        try {
                            objM282constructorimpl = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default);
                            r4 = r3;
                        } catch (Throwable th3) {
                            th = th3;
                            Result.Companion companion6 = Result.INSTANCE;
                            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                            r4 = r3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z2 = true;
                        defaultConstructorMarker2 = null;
                        Result.Companion companion7 = Result.INSTANCE;
                        objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th));
                        r4 = r3;
                        AdObject adObject10 = adObject3;
                        TimedValue timedValue5 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j3), defaultConstructorMarker2);
                        AndroidLoad androidLoad8 = AndroidLoad.this;
                        value = ((Result) timedValue5.component1()).getValue();
                        long j10 = timedValue5.component2-UwyO8pc();
                        SendDiagnosticEvent sendDiagnosticEvent5 = androidLoad8.sendDiagnosticEvent;
                        if (Result.m288isSuccessimpl(value)) {
                            str = "native_load_config_success_time";
                        } else {
                            str = "native_load_config_failure_time";
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent5, str, Boxing.boxDouble(Duration.toDouble-impl(j10, DurationUnit.MILLISECONDS)), null, null, adObject10, null, 44, null);
                        Object value7 = ((Result) timedValue5.getValue()).getValue();
                        ResultKt.throwOnFailure(value7);
                        response = ((UniversalResponseOuterClass.UniversalResponse) value7).getPayload().getAdResponse();
                        defaultConstructorMarker3 = defaultConstructorMarker2;
                        r6 = r4;
                        HandleGatewayAdResponse handleGatewayAdResponse5 = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions5 = this.$loadOptions;
                        ByteString byteString7 = this.$opportunityId;
                        Intrinsics.checkNotNullExpressionValue(response, "response");
                        Context context5 = this.$context;
                        String str10 = this.$placement;
                        if (r6 != 0) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        this.L$0 = defaultConstructorMarker3;
                        this.L$1 = defaultConstructorMarker3;
                        this.L$2 = defaultConstructorMarker3;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse5.invoke(unityAdsLoadOptions5, byteString7, response, context5, str10, diagnosticAdType, z, this);
                        if (objInvoke3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loadResult = (LoadResult) objInvoke3;
                        if (loadResult instanceof LoadResult.Success) {
                            AdObject ad2 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                            if (ad2 == null) {
                            }
                        }
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdObject adObject11 = adObject3;
                    TimedValue timedValue6 = new TimedValue(Result.m281boximpl(objM282constructorimpl), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j3), defaultConstructorMarker2);
                    AndroidLoad androidLoad9 = AndroidLoad.this;
                    value = ((Result) timedValue6.component1()).getValue();
                    long j11 = timedValue6.component2-UwyO8pc();
                    SendDiagnosticEvent sendDiagnosticEvent6 = androidLoad9.sendDiagnosticEvent;
                    if (Result.m288isSuccessimpl(value)) {
                        str = "native_load_config_success_time";
                    } else {
                        str = "native_load_config_failure_time";
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent6, str, Boxing.boxDouble(Duration.toDouble-impl(j11, DurationUnit.MILLISECONDS)), null, null, adObject11, null, 44, null);
                    Object value8 = ((Result) timedValue6.getValue()).getValue();
                    ResultKt.throwOnFailure(value8);
                    response = ((UniversalResponseOuterClass.UniversalResponse) value8).getPayload().getAdResponse();
                    defaultConstructorMarker3 = defaultConstructorMarker2;
                    r6 = r4;
                    HandleGatewayAdResponse handleGatewayAdResponse6 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions6 = this.$loadOptions;
                    ByteString byteString8 = this.$opportunityId;
                    Intrinsics.checkNotNullExpressionValue(response, "response");
                    Context context6 = this.$context;
                    String str11 = this.$placement;
                    if (r6 != 0) {
                        z = z2;
                    } else {
                        z = false;
                    }
                    this.L$0 = defaultConstructorMarker3;
                    this.L$1 = defaultConstructorMarker3;
                    this.L$2 = defaultConstructorMarker3;
                    this.label = 5;
                    objInvoke3 = handleGatewayAdResponse6.invoke(unityAdsLoadOptions6, byteString8, response, context6, str11, diagnosticAdType, z, this);
                    if (objInvoke3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i == 3) {
                    int i3 = this.I$0;
                    AdObject adObject12 = (AdObject) this.L$2;
                    DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType7 = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    r16 = i3;
                    adObject = adObject12;
                    diagnosticAdType = diagnosticAdType7;
                    defaultConstructorMarker = null;
                    objInvoke = obj;
                    UniversalRequestOuterClass.UniversalRequest universalRequest4 = (UniversalRequestOuterClass.UniversalRequest) objInvoke;
                    RequestPolicy requestPolicyInvoke4 = AndroidLoad.this.getRequestPolicy.invoke();
                    AndroidLoad androidLoad10 = AndroidLoad.this;
                    j4 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
                    try {
                        Result.Companion companion8 = Result.INSTANCE;
                        GatewayClient gatewayClient4 = androidLoad10.gatewayClient;
                        OperationType operationType4 = OperationType.LOAD_HEADER_BIDDING;
                        this.L$0 = diagnosticAdType;
                        this.L$1 = adObject;
                        this.L$2 = defaultConstructorMarker;
                        this.I$0 = r16;
                        this.J$0 = j4;
                        this.label = 4;
                        diagnosticAdType4 = diagnosticAdType;
                        str2 = "native_load_config_failure_time";
                        defaultConstructorMarker3 = defaultConstructorMarker;
                        try {
                            objRequest$default2 = GatewayClient.DefaultImpls.request$default(gatewayClient4, null, universalRequest4, requestPolicyInvoke4, operationType4, this, 1, null);
                            if (objRequest$default2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            adObject4 = adObject;
                            r5 = r16;
                            j5 = j4;
                            diagnosticAdType = diagnosticAdType4;
                            objM282constructorimpl2 = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                            r7 = r5;
                            AdObject adObject13 = adObject4;
                            TimedValue timedValue7 = new TimedValue(Result.m281boximpl(objM282constructorimpl2), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j5), defaultConstructorMarker3);
                            AndroidLoad androidLoad11 = AndroidLoad.this;
                            value2 = ((Result) timedValue7.component1()).getValue();
                            long j12 = timedValue7.component2-UwyO8pc();
                            SendDiagnosticEvent sendDiagnosticEvent7 = androidLoad11.sendDiagnosticEvent;
                            if (Result.m288isSuccessimpl(value2)) {
                                str3 = "native_load_config_success_time";
                            } else {
                                str3 = str2;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent7, str3, Boxing.boxDouble(Duration.toDouble-impl(j12, DurationUnit.MILLISECONDS)), null, null, adObject13, null, 44, null);
                            Object value9 = ((Result) timedValue7.getValue()).getValue();
                            ResultKt.throwOnFailure(value9);
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) value9;
                            if (universalResponse.hasError()) {
                                ErrorOuterClass.PublicErrorCode errorCode3 = universalResponse.getError().getErrorCode();
                                Intrinsics.checkNotNullExpressionValue(errorCode3, "gatewayAdPlayerConfigResponse.error.errorCode");
                                errorCode = universalResponse.getError().getErrorCode();
                                if (errorCode != null) {
                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                } else {
                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                }
                                return new LoadResult.Failure(errorCode3, loadErrorMsg, null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                            }
                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = this.$headerBiddingAdMarkup;
                            AdResponseKt.Dsl.Companion companion9 = AdResponseKt.Dsl.INSTANCE;
                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder2 = AdResponseOuterClass.AdResponse.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
                            dsl_create = companion9._create(builderNewBuilder2);
                            ByteString adData4 = headerBiddingAdMarkup2.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData4, "headerBiddingAdMarkup.adData");
                            dsl_create.setAdData(adData4);
                            dsl_create.setAdDataVersion(headerBiddingAdMarkup2.getAdDataVersion());
                            ByteString trackingToken2 = adPlayerConfigResponse.getTrackingToken();
                            Intrinsics.checkNotNullExpressionValue(trackingToken2, "response.trackingToken");
                            dsl_create.setTrackingToken(trackingToken2);
                            ByteString impressionConfiguration2 = adPlayerConfigResponse.getImpressionConfiguration();
                            Intrinsics.checkNotNullExpressionValue(impressionConfiguration2, "response.impressionConfiguration");
                            dsl_create.setImpressionConfiguration(impressionConfiguration2);
                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                            WebviewConfiguration.WebViewConfiguration webviewConfiguration2 = adPlayerConfigResponse.getWebviewConfiguration();
                            Intrinsics.checkNotNullExpressionValue(webviewConfiguration2, "response.webviewConfiguration");
                            dsl_create.setWebviewConfiguration(webviewConfiguration2);
                            ByteString adDataRefreshToken2 = adPlayerConfigResponse.getAdDataRefreshToken();
                            Intrinsics.checkNotNullExpressionValue(adDataRefreshToken2, "response.adDataRefreshToken");
                            dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
                            if (adPlayerConfigResponse.hasError()) {
                                ErrorOuterClass.Error error2 = adPlayerConfigResponse.getError();
                                Intrinsics.checkNotNullExpressionValue(error2, "response.error");
                                dsl_create.setError(error2);
                            }
                            adData = adPlayerConfigResponse.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                            if (ByteStringsKt.isNotEmpty(adData)) {
                                ByteString adData5 = adPlayerConfigResponse.getAdData();
                                Intrinsics.checkNotNullExpressionValue(adData5, "response.adData");
                                dsl_create.setAdData(adData5);
                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                            }
                            response = dsl_create._build();
                            r6 = r7;
                            HandleGatewayAdResponse handleGatewayAdResponse7 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions7 = this.$loadOptions;
                            ByteString byteString9 = this.$opportunityId;
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            Context context7 = this.$context;
                            String str12 = this.$placement;
                            if (r6 != 0) {
                                z = z2;
                            } else {
                                z = false;
                            }
                            this.L$0 = defaultConstructorMarker3;
                            this.L$1 = defaultConstructorMarker3;
                            this.L$2 = defaultConstructorMarker3;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse7.invoke(unityAdsLoadOptions7, byteString9, response, context7, str12, diagnosticAdType, z, this);
                            if (objInvoke3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            adObject4 = adObject;
                            r5 = r16;
                            j5 = j4;
                            diagnosticAdType = diagnosticAdType4;
                            Result.Companion companion10 = Result.INSTANCE;
                            objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                            r7 = r5;
                            AdObject adObject14 = adObject4;
                            TimedValue timedValue8 = new TimedValue(Result.m281boximpl(objM282constructorimpl2), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j5), defaultConstructorMarker3);
                            AndroidLoad androidLoad12 = AndroidLoad.this;
                            value2 = ((Result) timedValue8.component1()).getValue();
                            long j13 = timedValue8.component2-UwyO8pc();
                            SendDiagnosticEvent sendDiagnosticEvent8 = androidLoad12.sendDiagnosticEvent;
                            if (Result.m288isSuccessimpl(value2)) {
                                str3 = "native_load_config_success_time";
                            } else {
                                str3 = str2;
                            }
                            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent8, str3, Boxing.boxDouble(Duration.toDouble-impl(j13, DurationUnit.MILLISECONDS)), null, null, adObject14, null, 44, null);
                            Object value10 = ((Result) timedValue8.getValue()).getValue();
                            ResultKt.throwOnFailure(value10);
                            universalResponse = (UniversalResponseOuterClass.UniversalResponse) value10;
                            if (universalResponse.hasError()) {
                                ErrorOuterClass.PublicErrorCode errorCode4 = universalResponse.getError().getErrorCode();
                                Intrinsics.checkNotNullExpressionValue(errorCode4, "gatewayAdPlayerConfigResponse.error.errorCode");
                                errorCode = universalResponse.getError().getErrorCode();
                                if (errorCode != null) {
                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                } else {
                                    loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                                }
                                return new LoadResult.Failure(errorCode4, loadErrorMsg, null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                            }
                            adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                            HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = this.$headerBiddingAdMarkup;
                            AdResponseKt.Dsl.Companion companion11 = AdResponseKt.Dsl.INSTANCE;
                            AdResponseOuterClass.AdResponse.Builder builderNewBuilder3 = AdResponseOuterClass.AdResponse.newBuilder();
                            Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
                            dsl_create = companion11._create(builderNewBuilder3);
                            ByteString adData6 = headerBiddingAdMarkup3.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData6, "headerBiddingAdMarkup.adData");
                            dsl_create.setAdData(adData6);
                            dsl_create.setAdDataVersion(headerBiddingAdMarkup3.getAdDataVersion());
                            ByteString trackingToken3 = adPlayerConfigResponse.getTrackingToken();
                            Intrinsics.checkNotNullExpressionValue(trackingToken3, "response.trackingToken");
                            dsl_create.setTrackingToken(trackingToken3);
                            ByteString impressionConfiguration3 = adPlayerConfigResponse.getImpressionConfiguration();
                            Intrinsics.checkNotNullExpressionValue(impressionConfiguration3, "response.impressionConfiguration");
                            dsl_create.setImpressionConfiguration(impressionConfiguration3);
                            dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                            WebviewConfiguration.WebViewConfiguration webviewConfiguration3 = adPlayerConfigResponse.getWebviewConfiguration();
                            Intrinsics.checkNotNullExpressionValue(webviewConfiguration3, "response.webviewConfiguration");
                            dsl_create.setWebviewConfiguration(webviewConfiguration3);
                            ByteString adDataRefreshToken3 = adPlayerConfigResponse.getAdDataRefreshToken();
                            Intrinsics.checkNotNullExpressionValue(adDataRefreshToken3, "response.adDataRefreshToken");
                            dsl_create.setAdDataRefreshToken(adDataRefreshToken3);
                            if (adPlayerConfigResponse.hasError()) {
                                ErrorOuterClass.Error error3 = adPlayerConfigResponse.getError();
                                Intrinsics.checkNotNullExpressionValue(error3, "response.error");
                                dsl_create.setError(error3);
                            }
                            adData = adPlayerConfigResponse.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                            if (ByteStringsKt.isNotEmpty(adData)) {
                                ByteString adData7 = adPlayerConfigResponse.getAdData();
                                Intrinsics.checkNotNullExpressionValue(adData7, "response.adData");
                                dsl_create.setAdData(adData7);
                                dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                            }
                            response = dsl_create._build();
                            r6 = r7;
                            HandleGatewayAdResponse handleGatewayAdResponse8 = AndroidLoad.this.handleGatewayAdResponse;
                            UnityAdsLoadOptions unityAdsLoadOptions8 = this.$loadOptions;
                            ByteString byteString10 = this.$opportunityId;
                            Intrinsics.checkNotNullExpressionValue(response, "response");
                            Context context8 = this.$context;
                            String str13 = this.$placement;
                            if (r6 != 0) {
                                z = z2;
                            } else {
                                z = false;
                            }
                            this.L$0 = defaultConstructorMarker3;
                            this.L$1 = defaultConstructorMarker3;
                            this.L$2 = defaultConstructorMarker3;
                            this.label = 5;
                            objInvoke3 = handleGatewayAdResponse8.invoke(unityAdsLoadOptions8, byteString10, response, context8, str13, diagnosticAdType, z, this);
                            if (objInvoke3 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            loadResult = (LoadResult) objInvoke3;
                            if (loadResult instanceof LoadResult.Success) {
                                AdObject ad3 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                                if (ad3 == null) {
                                }
                            }
                            if (loadResult instanceof LoadResult.Failure) {
                                return loadResult;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str2 = "native_load_config_failure_time";
                        defaultConstructorMarker3 = defaultConstructorMarker;
                        adObject4 = adObject;
                        r5 = r16;
                        j5 = j4;
                    }
                } else if (i == 4) {
                    j5 = this.J$0;
                    r5 = this.I$0;
                    adObject4 = (AdObject) this.L$1;
                    diagnosticAdType = (DiagnosticEventRequestOuterClass.DiagnosticAdType) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objRequest$default2 = obj;
                        z2 = true;
                        str2 = "native_load_config_failure_time";
                        defaultConstructorMarker3 = null;
                        r5 = r5;
                        try {
                            objM282constructorimpl2 = Result.m282constructorimpl((UniversalResponseOuterClass.UniversalResponse) objRequest$default2);
                            r7 = r5;
                        } catch (Throwable th7) {
                            th = th7;
                            Result.Companion companion12 = Result.INSTANCE;
                            objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                            r7 = r5;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        z2 = true;
                        str2 = "native_load_config_failure_time";
                        defaultConstructorMarker3 = null;
                        Result.Companion companion13 = Result.INSTANCE;
                        objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                        r7 = r5;
                        AdObject adObject15 = adObject4;
                        TimedValue timedValue9 = new TimedValue(Result.m281boximpl(objM282constructorimpl2), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j5), defaultConstructorMarker3);
                        AndroidLoad androidLoad13 = AndroidLoad.this;
                        value2 = ((Result) timedValue9.component1()).getValue();
                        long j14 = timedValue9.component2-UwyO8pc();
                        SendDiagnosticEvent sendDiagnosticEvent9 = androidLoad13.sendDiagnosticEvent;
                        if (Result.m288isSuccessimpl(value2)) {
                            str3 = "native_load_config_success_time";
                        } else {
                            str3 = str2;
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent9, str3, Boxing.boxDouble(Duration.toDouble-impl(j14, DurationUnit.MILLISECONDS)), null, null, adObject15, null, 44, null);
                        Object value11 = ((Result) timedValue9.getValue()).getValue();
                        ResultKt.throwOnFailure(value11);
                        universalResponse = (UniversalResponseOuterClass.UniversalResponse) value11;
                        if (universalResponse.hasError()) {
                            ErrorOuterClass.PublicErrorCode errorCode5 = universalResponse.getError().getErrorCode();
                            Intrinsics.checkNotNullExpressionValue(errorCode5, "gatewayAdPlayerConfigResponse.error.errorCode");
                            errorCode = universalResponse.getError().getErrorCode();
                            if (errorCode != null) {
                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                            } else {
                                loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                            }
                            return new LoadResult.Failure(errorCode5, loadErrorMsg, null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                        }
                        adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup4 = this.$headerBiddingAdMarkup;
                        AdResponseKt.Dsl.Companion companion14 = AdResponseKt.Dsl.INSTANCE;
                        AdResponseOuterClass.AdResponse.Builder builderNewBuilder4 = AdResponseOuterClass.AdResponse.newBuilder();
                        Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
                        dsl_create = companion14._create(builderNewBuilder4);
                        ByteString adData8 = headerBiddingAdMarkup4.getAdData();
                        Intrinsics.checkNotNullExpressionValue(adData8, "headerBiddingAdMarkup.adData");
                        dsl_create.setAdData(adData8);
                        dsl_create.setAdDataVersion(headerBiddingAdMarkup4.getAdDataVersion());
                        ByteString trackingToken4 = adPlayerConfigResponse.getTrackingToken();
                        Intrinsics.checkNotNullExpressionValue(trackingToken4, "response.trackingToken");
                        dsl_create.setTrackingToken(trackingToken4);
                        ByteString impressionConfiguration4 = adPlayerConfigResponse.getImpressionConfiguration();
                        Intrinsics.checkNotNullExpressionValue(impressionConfiguration4, "response.impressionConfiguration");
                        dsl_create.setImpressionConfiguration(impressionConfiguration4);
                        dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                        WebviewConfiguration.WebViewConfiguration webviewConfiguration4 = adPlayerConfigResponse.getWebviewConfiguration();
                        Intrinsics.checkNotNullExpressionValue(webviewConfiguration4, "response.webviewConfiguration");
                        dsl_create.setWebviewConfiguration(webviewConfiguration4);
                        ByteString adDataRefreshToken4 = adPlayerConfigResponse.getAdDataRefreshToken();
                        Intrinsics.checkNotNullExpressionValue(adDataRefreshToken4, "response.adDataRefreshToken");
                        dsl_create.setAdDataRefreshToken(adDataRefreshToken4);
                        if (adPlayerConfigResponse.hasError()) {
                            ErrorOuterClass.Error error4 = adPlayerConfigResponse.getError();
                            Intrinsics.checkNotNullExpressionValue(error4, "response.error");
                            dsl_create.setError(error4);
                        }
                        adData = adPlayerConfigResponse.getAdData();
                        Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                        if (ByteStringsKt.isNotEmpty(adData)) {
                            ByteString adData9 = adPlayerConfigResponse.getAdData();
                            Intrinsics.checkNotNullExpressionValue(adData9, "response.adData");
                            dsl_create.setAdData(adData9);
                            dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                        }
                        response = dsl_create._build();
                        r6 = r7;
                        HandleGatewayAdResponse handleGatewayAdResponse9 = AndroidLoad.this.handleGatewayAdResponse;
                        UnityAdsLoadOptions unityAdsLoadOptions9 = this.$loadOptions;
                        ByteString byteString11 = this.$opportunityId;
                        Intrinsics.checkNotNullExpressionValue(response, "response");
                        Context context9 = this.$context;
                        String str14 = this.$placement;
                        if (r6 != 0) {
                            z = z2;
                        } else {
                            z = false;
                        }
                        this.L$0 = defaultConstructorMarker3;
                        this.L$1 = defaultConstructorMarker3;
                        this.L$2 = defaultConstructorMarker3;
                        this.label = 5;
                        objInvoke3 = handleGatewayAdResponse9.invoke(unityAdsLoadOptions9, byteString11, response, context9, str14, diagnosticAdType, z, this);
                        if (objInvoke3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        loadResult = (LoadResult) objInvoke3;
                        if (loadResult instanceof LoadResult.Success) {
                            AdObject ad4 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                            return ad4 == null ? new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_AD_OBJECT, null, "ad_object_not_found", null, false, 52, null) : new LoadResult.Success(ad4);
                        }
                        if (loadResult instanceof LoadResult.Failure) {
                            return loadResult;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    AdObject adObject16 = adObject4;
                    TimedValue timedValue10 = new TimedValue(Result.m281boximpl(objM282constructorimpl2), TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j5), defaultConstructorMarker3);
                    AndroidLoad androidLoad14 = AndroidLoad.this;
                    value2 = ((Result) timedValue10.component1()).getValue();
                    long j15 = timedValue10.component2-UwyO8pc();
                    SendDiagnosticEvent sendDiagnosticEvent10 = androidLoad14.sendDiagnosticEvent;
                    if (Result.m288isSuccessimpl(value2)) {
                        str3 = "native_load_config_success_time";
                    } else {
                        str3 = str2;
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent10, str3, Boxing.boxDouble(Duration.toDouble-impl(j15, DurationUnit.MILLISECONDS)), null, null, adObject16, null, 44, null);
                    Object value12 = ((Result) timedValue10.getValue()).getValue();
                    ResultKt.throwOnFailure(value12);
                    universalResponse = (UniversalResponseOuterClass.UniversalResponse) value12;
                    if (universalResponse.hasError()) {
                        ErrorOuterClass.PublicErrorCode errorCode6 = universalResponse.getError().getErrorCode();
                        Intrinsics.checkNotNullExpressionValue(errorCode6, "gatewayAdPlayerConfigResponse.error.errorCode");
                        errorCode = universalResponse.getError().getErrorCode();
                        if (errorCode != null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode)) == null) {
                            loadErrorMsg = UnityAdsConstants.Messages.MSG_INTERNAL_ERROR;
                        }
                        return new LoadResult.Failure(errorCode6, loadErrorMsg, null, "gateway", universalResponse.getError().getErrorText(), false, 36, null);
                    }
                    adPlayerConfigResponse = universalResponse.getPayload().getAdPlayerConfigResponse();
                    HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup5 = this.$headerBiddingAdMarkup;
                    AdResponseKt.Dsl.Companion companion15 = AdResponseKt.Dsl.INSTANCE;
                    AdResponseOuterClass.AdResponse.Builder builderNewBuilder5 = AdResponseOuterClass.AdResponse.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(builderNewBuilder5, "newBuilder()");
                    dsl_create = companion15._create(builderNewBuilder5);
                    ByteString adData10 = headerBiddingAdMarkup5.getAdData();
                    Intrinsics.checkNotNullExpressionValue(adData10, "headerBiddingAdMarkup.adData");
                    dsl_create.setAdData(adData10);
                    dsl_create.setAdDataVersion(headerBiddingAdMarkup5.getAdDataVersion());
                    ByteString trackingToken5 = adPlayerConfigResponse.getTrackingToken();
                    Intrinsics.checkNotNullExpressionValue(trackingToken5, "response.trackingToken");
                    dsl_create.setTrackingToken(trackingToken5);
                    ByteString impressionConfiguration5 = adPlayerConfigResponse.getImpressionConfiguration();
                    Intrinsics.checkNotNullExpressionValue(impressionConfiguration5, "response.impressionConfiguration");
                    dsl_create.setImpressionConfiguration(impressionConfiguration5);
                    dsl_create.setImpressionConfigurationVersion(adPlayerConfigResponse.getImpressionConfigurationVersion());
                    WebviewConfiguration.WebViewConfiguration webviewConfiguration5 = adPlayerConfigResponse.getWebviewConfiguration();
                    Intrinsics.checkNotNullExpressionValue(webviewConfiguration5, "response.webviewConfiguration");
                    dsl_create.setWebviewConfiguration(webviewConfiguration5);
                    ByteString adDataRefreshToken5 = adPlayerConfigResponse.getAdDataRefreshToken();
                    Intrinsics.checkNotNullExpressionValue(adDataRefreshToken5, "response.adDataRefreshToken");
                    dsl_create.setAdDataRefreshToken(adDataRefreshToken5);
                    if (adPlayerConfigResponse.hasError()) {
                        ErrorOuterClass.Error error5 = adPlayerConfigResponse.getError();
                        Intrinsics.checkNotNullExpressionValue(error5, "response.error");
                        dsl_create.setError(error5);
                    }
                    adData = adPlayerConfigResponse.getAdData();
                    Intrinsics.checkNotNullExpressionValue(adData, "response.adData");
                    if (ByteStringsKt.isNotEmpty(adData)) {
                        ByteString adData11 = adPlayerConfigResponse.getAdData();
                        Intrinsics.checkNotNullExpressionValue(adData11, "response.adData");
                        dsl_create.setAdData(adData11);
                        dsl_create.setAdDataVersion(adPlayerConfigResponse.getAdDataVersion());
                    }
                    response = dsl_create._build();
                    r6 = r7;
                    HandleGatewayAdResponse handleGatewayAdResponse10 = AndroidLoad.this.handleGatewayAdResponse;
                    UnityAdsLoadOptions unityAdsLoadOptions10 = this.$loadOptions;
                    ByteString byteString12 = this.$opportunityId;
                    Intrinsics.checkNotNullExpressionValue(response, "response");
                    Context context10 = this.$context;
                    String str15 = this.$placement;
                    if (r6 != 0) {
                        z = z2;
                    } else {
                        z = false;
                    }
                    this.L$0 = defaultConstructorMarker3;
                    this.L$1 = defaultConstructorMarker3;
                    this.L$2 = defaultConstructorMarker3;
                    this.label = 5;
                    objInvoke3 = handleGatewayAdResponse10.invoke(unityAdsLoadOptions10, byteString12, response, context10, str15, diagnosticAdType, z, this);
                    if (objInvoke3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objInvoke3 = obj;
                }
                loadResult = (LoadResult) objInvoke3;
                if (loadResult instanceof LoadResult.Success) {
                    AdObject ad5 = AndroidLoad.this.adRepository.getAd(this.$opportunityId);
                    if (ad5 == null) {
                    }
                }
                if (loadResult instanceof LoadResult.Failure) {
                    return loadResult;
                }
                throw new NoWhenBranchMatchedException();
            } catch (UnityAdsNetworkException e) {
                return AndroidLoad.this.handleGatewayException(e);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super LoadResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AndroidLoad(@NotNull CoroutineDispatcher defaultDispatcher, @NotNull GetAdRequest getAdRequest, @NotNull GetAdPlayerConfigRequest getAdPlayerConfigRequest, @NotNull GetRequestPolicy getRequestPolicy, @NotNull HandleGatewayAdResponse handleGatewayAdResponse, @NotNull SessionRepository sessionRepository, @NotNull GatewayClient gatewayClient, @NotNull AdRepository adRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ValidateExtrasSize validateExtrasSize) {
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(getAdRequest, "getAdRequest");
        Intrinsics.checkNotNullParameter(getAdPlayerConfigRequest, "getAdPlayerConfigRequest");
        Intrinsics.checkNotNullParameter(getRequestPolicy, "getRequestPolicy");
        Intrinsics.checkNotNullParameter(handleGatewayAdResponse, "handleGatewayAdResponse");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(gatewayClient, "gatewayClient");
        Intrinsics.checkNotNullParameter(adRepository, "adRepository");
        Intrinsics.checkNotNullParameter(sendDiagnosticEvent, "sendDiagnosticEvent");
        Intrinsics.checkNotNullParameter(validateExtrasSize, "validateExtrasSize");
        this.defaultDispatcher = defaultDispatcher;
        this.getAdRequest = getAdRequest;
        this.getAdPlayerConfigRequest = getAdPlayerConfigRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.handleGatewayAdResponse = handleGatewayAdResponse;
        this.sessionRepository = sessionRepository;
        this.gatewayClient = gatewayClient;
        this.adRepository = adRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.validateExtrasSize = validateExtrasSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getTmpAdObject(ByteString opportunityId, String placement, boolean isHeaderBidding, DiagnosticEventRequestOuterClass.DiagnosticAdType adType, UnityAdsLoadOptions loadOptions) {
        ByteString EMPTY = ByteString.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return new AdObject(opportunityId, placement, EMPTY, false, null, null, null, false, null, null, null, loadOptions, isHeaderBidding, adType, null, null, null, null, null, 509432, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LoadResult.Failure handleGatewayException(UnityAdsNetworkException e) {
        ErrorOuterClass.PublicErrorCode errorCode;
        String loadErrorMsg;
        ErrorOuterClass.PublicErrorCode errorCode2;
        boolean z = e instanceof NetworkTimeoutException;
        if (z) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT;
        } else if (!(e instanceof GatewayException) || (errorCode = ((GatewayException) e).getErrorCode()) == null) {
            errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK;
        }
        ErrorOuterClass.PublicErrorCode publicErrorCode = errorCode;
        if (z) {
            loadErrorMsg = UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT;
        } else if (!(e instanceof GatewayException) || (errorCode2 = ((GatewayException) e).getErrorCode()) == null || (loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(errorCode2)) == null) {
            loadErrorMsg = UnityAdsErrorKt.getLoadErrorMsg(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NETWORK);
        }
        return new LoadResult.Failure(publicErrorCode, loadErrorMsg, e, z ? "timeout" : "gateway", e.getMessage(), false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestAdmCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestAdmCount();
        } else {
            this.sessionRepository.incrementLoadRequestAdmCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void incrementLoadRequestCount(boolean isBanner) {
        if (isBanner) {
            this.sessionRepository.incrementBannerLoadRequestCount();
        } else {
            this.sessionRepository.incrementLoadRequestCount();
        }
    }

    @Override // com.unity3d.ads.core.domain.Load
    @Nullable
    public Object invoke(@NotNull Context context, @NotNull String str, @NotNull ByteString byteString, @NotNull HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup, @Nullable AdRequestOuterClass.BannerSize bannerSize, @NotNull UnityAdsLoadOptions unityAdsLoadOptions, @NotNull Continuation<? super LoadResult> continuation) {
        return BuildersKt.withContext(this.defaultDispatcher, new AnonymousClass2(bannerSize, headerBiddingAdMarkup, byteString, str, unityAdsLoadOptions, context, null), continuation);
    }
}
