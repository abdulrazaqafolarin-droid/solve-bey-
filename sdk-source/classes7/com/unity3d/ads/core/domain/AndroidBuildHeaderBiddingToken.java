package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.BannerSize;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.TokenCounters;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.extensions.AdFormatExtensions;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.BannerSizeKt;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.HeaderBiddingTokenKt;
import gatewayprotocol.v1.HeaderBiddingTokenOuterClass;
import gatewayprotocol.v1.InitializationDataOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.TestDataOuterClass;
import gatewayprotocol.v1.TokenCountersKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AndroidBuildHeaderBiddingToken.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ+\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010#R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/BuildHeaderBiddingToken;", "generateId", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "getTimestamps", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getLimitedSessionToken", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "getInitializationData", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "tcfRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "testDataInfo", "Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "offerwallManager", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "mediationInfoConverter", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "(Lcom/unity3d/ads/core/domain/GetByteStringId;Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;Lcom/unity3d/ads/core/domain/GetInitializationData;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/repository/TcfRepository;Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/domain/MediationInfoConverter;)V", "invoke", "Lgatewayprotocol/v1/HeaderBiddingTokenOuterClass$HeaderBiddingToken;", "tokenNumber", "", "tokenConfiguration", "Lcom/unity3d/ads/TokenConfiguration;", "scarSignalsCollected", "", "(ILcom/unity3d/ads/TokenConfiguration;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidBuildHeaderBiddingToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidBuildHeaderBiddingToken.kt\ncom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken\n+ 2 HeaderBiddingTokenKt.kt\ngatewayprotocol/v1/HeaderBiddingTokenKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 BannerSizeKt.kt\ngatewayprotocol/v1/BannerSizeKtKt\n+ 5 TokenCountersKt.kt\ngatewayprotocol/v1/TokenCountersKtKt\n*L\n1#1,91:1\n10#2:92\n1#3:93\n1#3:94\n1#3:96\n1#3:98\n10#4:95\n10#5:97\n*S KotlinDebug\n*F\n+ 1 AndroidBuildHeaderBiddingToken.kt\ncom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken\n*L\n41#1:92\n41#1:93\n54#1:96\n84#1:98\n54#1:95\n84#1:97\n*E\n"})
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetByteStringId generateId;

    @NotNull
    private final GetClientInfo getClientInfo;

    @NotNull
    private final GetInitializationData getInitializationData;

    @NotNull
    private final GetLimitedSessionToken getLimitedSessionToken;

    @NotNull
    private final GetSharedDataTimestamps getTimestamps;

    @NotNull
    private final MediationInfoConverter mediationInfoConverter;

    @NotNull
    private final OfferwallManager offerwallManager;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final TcfRepository tcfRepository;

    @NotNull
    private final AndroidTestDataInfo testDataInfo;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidBuildHeaderBiddingToken.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken", f = "AndroidBuildHeaderBiddingToken.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {45, 67, 72, 75, 77}, m = "invoke", n = {"this", "tokenConfiguration", "currentTokenCounters", "sToken", "$this$invoke_u24lambda_u249", "scarSignalsCollected", "this", "currentTokenCounters", "sToken", "$this$invoke_u24lambda_u249", "this", "currentTokenCounters", "$this$invoke_u24lambda_u249", "this", "currentTokenCounters", "$this$invoke_u24lambda_u249", "this", "currentTokenCounters", "$this$invoke_u24lambda_u249"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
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
            return AndroidBuildHeaderBiddingToken.this.invoke(0, null, false, this);
        }
    }

    public AndroidBuildHeaderBiddingToken(@NotNull GetByteStringId generateId, @NotNull GetClientInfo getClientInfo, @NotNull GetSharedDataTimestamps getTimestamps, @NotNull GetLimitedSessionToken getLimitedSessionToken, @NotNull GetInitializationData getInitializationData, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull CampaignRepository campaignRepository, @NotNull TcfRepository tcfRepository, @NotNull AndroidTestDataInfo testDataInfo, @NotNull OfferwallManager offerwallManager, @NotNull MediationInfoConverter mediationInfoConverter) {
        Intrinsics.checkNotNullParameter(generateId, "generateId");
        Intrinsics.checkNotNullParameter(getClientInfo, "getClientInfo");
        Intrinsics.checkNotNullParameter(getTimestamps, "getTimestamps");
        Intrinsics.checkNotNullParameter(getLimitedSessionToken, "getLimitedSessionToken");
        Intrinsics.checkNotNullParameter(getInitializationData, "getInitializationData");
        Intrinsics.checkNotNullParameter(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(campaignRepository, "campaignRepository");
        Intrinsics.checkNotNullParameter(tcfRepository, "tcfRepository");
        Intrinsics.checkNotNullParameter(testDataInfo, "testDataInfo");
        Intrinsics.checkNotNullParameter(offerwallManager, "offerwallManager");
        Intrinsics.checkNotNullParameter(mediationInfoConverter, "mediationInfoConverter");
        this.generateId = generateId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
        this.testDataInfo = testDataInfo;
        this.offerwallManager = offerwallManager;
        this.mediationInfoConverter = mediationInfoConverter;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x023d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x023e  */
    /* JADX WARN: Code duplicated, block: B:66:0x025d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x025e  */
    /* JADX WARN: Code duplicated, block: B:69:0x026c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0286  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    @Nullable
    public Object invoke(int i, @Nullable TokenConfiguration tokenConfiguration, boolean z, @NotNull Continuation<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken> continuation) {
        AnonymousClass1 anonymousClass1;
        TokenCounters tokenCounters;
        HeaderBiddingTokenKt.Dsl dsl_create;
        boolean z2;
        ByteString byteString;
        HeaderBiddingTokenKt.Dsl dsl;
        HeaderBiddingTokenKt.Dsl dsl2;
        TokenConfiguration tokenConfiguration2;
        AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken;
        HeaderBiddingTokenKt.Dsl dsl3;
        AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken2;
        ByteString byteString2;
        String gameId;
        HeaderBiddingTokenKt.Dsl dsl4;
        HeaderBiddingTokenKt.Dsl dsl5;
        HeaderBiddingTokenKt.Dsl dsl6;
        TokenCounters tokenCounters2;
        HeaderBiddingTokenKt.Dsl dsl7;
        HeaderBiddingTokenKt.Dsl dsl8;
        HeaderBiddingTokenKt.Dsl dsl9;
        HeaderBiddingTokenKt.Dsl dsl10;
        TokenCounters tokenCounters3;
        AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken3;
        TestDataOuterClass.TestData testDataInvoke;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objIsConnected = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                boolean z3 = anonymousClass1.Z$0;
                dsl = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$6;
                HeaderBiddingTokenKt.Dsl dsl11 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$5;
                dsl2 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$4;
                byteString = (ByteString) anonymousClass1.L$3;
                tokenCounters = (TokenCounters) anonymousClass1.L$2;
                tokenConfiguration2 = (TokenConfiguration) anonymousClass1.L$1;
                androidBuildHeaderBiddingToken = (AndroidBuildHeaderBiddingToken) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objIsConnected);
                z2 = z3;
                dsl_create = dsl11;
            } else {
                if (i3 == 2) {
                    dsl_create = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$5;
                    dsl3 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$4;
                    HeaderBiddingTokenKt.Dsl dsl12 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$3;
                    byteString2 = (ByteString) anonymousClass1.L$2;
                    TokenCounters tokenCounters4 = (TokenCounters) anonymousClass1.L$1;
                    AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken4 = (AndroidBuildHeaderBiddingToken) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsConnected);
                    tokenCounters = tokenCounters4;
                    dsl2 = dsl12;
                    androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken4;
                    dsl_create.setOfferwallEnabled(((Boolean) objIsConnected).booleanValue());
                    if (byteString2.isEmpty()) {
                        gameId = androidBuildHeaderBiddingToken2.sessionRepository.getGameId();
                        if (gameId != null || gameId.length() <= 0) {
                            GetLimitedSessionToken getLimitedSessionToken = androidBuildHeaderBiddingToken2.getLimitedSessionToken;
                            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                            anonymousClass1.L$1 = tokenCounters;
                            anonymousClass1.L$2 = dsl2;
                            anonymousClass1.L$3 = dsl3;
                            anonymousClass1.L$4 = dsl3;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 4;
                            objIsConnected = getLimitedSessionToken.invoke(anonymousClass1);
                            if (objIsConnected == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dsl4 = dsl3;
                            dsl5 = dsl4;
                            dsl6 = dsl2;
                            tokenCounters2 = tokenCounters;
                            dsl4.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objIsConnected);
                            dsl8 = dsl6;
                            DeviceInfoRepository deviceInfoRepository = androidBuildHeaderBiddingToken2.deviceInfoRepository;
                            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                            anonymousClass1.L$1 = tokenCounters2;
                            anonymousClass1.L$2 = dsl8;
                            anonymousClass1.L$3 = dsl5;
                            anonymousClass1.L$4 = dsl5;
                            anonymousClass1.label = 5;
                            objIsConnected = deviceInfoRepository.staticDeviceInfo(anonymousClass1);
                            if (objIsConnected == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dsl9 = dsl5;
                            dsl10 = dsl9;
                            tokenCounters3 = tokenCounters2;
                            androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken2;
                        } else {
                            GetInitializationData getInitializationData = androidBuildHeaderBiddingToken2.getInitializationData;
                            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                            anonymousClass1.L$1 = tokenCounters;
                            anonymousClass1.L$2 = dsl2;
                            anonymousClass1.L$3 = dsl3;
                            anonymousClass1.L$4 = dsl3;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 3;
                            objIsConnected = getInitializationData.invoke(anonymousClass1);
                            if (objIsConnected == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dsl7 = dsl3;
                            dsl5 = dsl7;
                            dsl6 = dsl2;
                            tokenCounters2 = tokenCounters;
                            dsl7.setInitializationData((InitializationDataOuterClass.InitializationData) objIsConnected);
                            dsl8 = dsl6;
                            DeviceInfoRepository deviceInfoRepository2 = androidBuildHeaderBiddingToken2.deviceInfoRepository;
                            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                            anonymousClass1.L$1 = tokenCounters2;
                            anonymousClass1.L$2 = dsl8;
                            anonymousClass1.L$3 = dsl5;
                            anonymousClass1.L$4 = dsl5;
                            anonymousClass1.label = 5;
                            objIsConnected = deviceInfoRepository2.staticDeviceInfo(anonymousClass1);
                            if (objIsConnected == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dsl9 = dsl5;
                            dsl10 = dsl9;
                            tokenCounters3 = tokenCounters2;
                            androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken2;
                        }
                    } else {
                        dsl3.setSessionToken(androidBuildHeaderBiddingToken2.sessionRepository.getSessionToken());
                        dsl3.setStaticDeviceInfo(androidBuildHeaderBiddingToken2.deviceInfoRepository.cachedStaticDeviceInfo());
                    }
                    testDataInvoke = androidBuildHeaderBiddingToken2.testDataInfo.invoke();
                    if (testDataInvoke != null) {
                        dsl3.setTestData(testDataInvoke);
                    }
                    TokenCountersKt.Dsl.Companion companion = TokenCountersKt.Dsl.INSTANCE;
                    HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
                    Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
                    TokenCountersKt.Dsl dsl_create2 = companion._create(builderNewBuilder);
                    dsl_create2.setSeq(tokenCounters.getSeq());
                    dsl_create2.setWins(tokenCounters.getWins());
                    dsl_create2.setStarts(tokenCounters.getStarts());
                    dsl3.setTokenCounters(dsl_create2._build());
                    return dsl2._build();
                }
                if (i3 == 3) {
                    dsl7 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$4;
                    dsl5 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$3;
                    dsl6 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$2;
                    tokenCounters2 = (TokenCounters) anonymousClass1.L$1;
                    androidBuildHeaderBiddingToken2 = (AndroidBuildHeaderBiddingToken) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsConnected);
                    dsl7.setInitializationData((InitializationDataOuterClass.InitializationData) objIsConnected);
                    dsl8 = dsl6;
                    DeviceInfoRepository deviceInfoRepository3 = androidBuildHeaderBiddingToken2.deviceInfoRepository;
                    anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                    anonymousClass1.L$1 = tokenCounters2;
                    anonymousClass1.L$2 = dsl8;
                    anonymousClass1.L$3 = dsl5;
                    anonymousClass1.L$4 = dsl5;
                    anonymousClass1.label = 5;
                    objIsConnected = deviceInfoRepository3.staticDeviceInfo(anonymousClass1);
                    if (objIsConnected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl9 = dsl5;
                    dsl10 = dsl9;
                    tokenCounters3 = tokenCounters2;
                    androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken2;
                } else if (i3 == 4) {
                    dsl4 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$4;
                    dsl5 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$3;
                    dsl6 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$2;
                    tokenCounters2 = (TokenCounters) anonymousClass1.L$1;
                    androidBuildHeaderBiddingToken2 = (AndroidBuildHeaderBiddingToken) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsConnected);
                    dsl4.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objIsConnected);
                    dsl8 = dsl6;
                    DeviceInfoRepository deviceInfoRepository4 = androidBuildHeaderBiddingToken2.deviceInfoRepository;
                    anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
                    anonymousClass1.L$1 = tokenCounters2;
                    anonymousClass1.L$2 = dsl8;
                    anonymousClass1.L$3 = dsl5;
                    anonymousClass1.L$4 = dsl5;
                    anonymousClass1.label = 5;
                    objIsConnected = deviceInfoRepository4.staticDeviceInfo(anonymousClass1);
                    if (objIsConnected == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl9 = dsl5;
                    dsl10 = dsl9;
                    tokenCounters3 = tokenCounters2;
                    androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken2;
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dsl9 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$4;
                    dsl10 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$3;
                    dsl8 = (HeaderBiddingTokenKt.Dsl) anonymousClass1.L$2;
                    tokenCounters3 = (TokenCounters) anonymousClass1.L$1;
                    androidBuildHeaderBiddingToken3 = (AndroidBuildHeaderBiddingToken) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objIsConnected);
                }
            }
            dsl9.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objIsConnected);
            androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken3;
            dsl3 = dsl10;
            dsl2 = dsl8;
            tokenCounters = tokenCounters3;
            testDataInvoke = androidBuildHeaderBiddingToken2.testDataInfo.invoke();
            if (testDataInvoke != null) {
                dsl3.setTestData(testDataInvoke);
            }
            TokenCountersKt.Dsl.Companion companion2 = TokenCountersKt.Dsl.INSTANCE;
            HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder2 = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
            TokenCountersKt.Dsl dsl_create3 = companion2._create(builderNewBuilder2);
            dsl_create3.setSeq(tokenCounters.getSeq());
            dsl_create3.setWins(tokenCounters.getWins());
            dsl_create3.setStarts(tokenCounters.getStarts());
            dsl3.setTokenCounters(dsl_create3._build());
            return dsl2._build();
        }
        ResultKt.throwOnFailure(objIsConnected);
        tokenCounters = this.sessionRepository.getTokenCounters();
        ByteString sessionToken = this.sessionRepository.getSessionToken();
        this.sessionRepository.incrementTokenSequenceNumber();
        HeaderBiddingTokenKt.Dsl.Companion companion3 = HeaderBiddingTokenKt.Dsl.INSTANCE;
        HeaderBiddingTokenOuterClass.HeaderBiddingToken.Builder builderNewBuilder3 = HeaderBiddingTokenOuterClass.HeaderBiddingToken.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        dsl_create = companion3._create(builderNewBuilder3);
        dsl_create.setTokenId(this.generateId.invoke());
        dsl_create.setTokenNumber(i);
        GetClientInfo getClientInfo = this.getClientInfo;
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = tokenConfiguration;
        anonymousClass1.L$2 = tokenCounters;
        anonymousClass1.L$3 = sessionToken;
        anonymousClass1.L$4 = dsl_create;
        anonymousClass1.L$5 = dsl_create;
        anonymousClass1.L$6 = dsl_create;
        z2 = z;
        anonymousClass1.Z$0 = z2;
        anonymousClass1.label = 1;
        Object objInvoke = getClientInfo.invoke(anonymousClass1);
        if (objInvoke == coroutine_suspended) {
            return coroutine_suspended;
        }
        byteString = sessionToken;
        dsl = dsl_create;
        dsl2 = dsl;
        objIsConnected = objInvoke;
        tokenConfiguration2 = tokenConfiguration;
        androidBuildHeaderBiddingToken = this;
        dsl.setClientInfo((ClientInfoOuterClass.ClientInfo) objIsConnected);
        dsl_create.setTimestamps(androidBuildHeaderBiddingToken.getTimestamps.invoke());
        if (tokenConfiguration2 != null) {
            dsl_create.setAdFormat(AdFormatExtensions.toProtoAdFormat(tokenConfiguration2.getAdFormat()));
            dsl_create.putAllExtras(dsl_create.getExtrasMap(), tokenConfiguration2.getExtras());
            MediationInfo mediationInfo = tokenConfiguration2.get_mediationInfo();
            if (mediationInfo != null) {
                dsl_create.setMediationInfo(androidBuildHeaderBiddingToken.mediationInfoConverter.invoke(mediationInfo));
            }
            String str = tokenConfiguration2.get_placementId();
            if (str != null) {
                dsl_create.setPlacementId(str);
            }
            String str2 = tokenConfiguration2.get_mediationAdUnitId();
            if (str2 != null) {
                dsl_create.setMediationAdUnitId(str2);
            }
            BannerSize bannerSize = tokenConfiguration2.get_bannerSize();
            if (bannerSize != null) {
                BannerSizeKt.Dsl.Companion companion4 = BannerSizeKt.Dsl.INSTANCE;
                AdRequestOuterClass.BannerSize.Builder builderNewBuilder4 = AdRequestOuterClass.BannerSize.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
                BannerSizeKt.Dsl dsl_create4 = companion4._create(builderNewBuilder4);
                dsl_create4.setWidth(bannerSize.getWidth());
                dsl_create4.setHeight(bannerSize.getHeight());
                dsl_create.setBannerSize(dsl_create4._build());
            }
        }
        dsl_create.setSessionCounters(androidBuildHeaderBiddingToken.sessionRepository.getSessionCounters());
        dsl_create.setDynamicDeviceInfo(androidBuildHeaderBiddingToken.deviceInfoRepository.getDynamicDeviceInfo());
        dsl_create.setPii(androidBuildHeaderBiddingToken.deviceInfoRepository.getPiiData());
        dsl_create.setCampaignState(androidBuildHeaderBiddingToken.campaignRepository.getCampaignState());
        String tcfString = androidBuildHeaderBiddingToken.tcfRepository.getTcfString();
        if (tcfString != null) {
            dsl_create.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
        }
        dsl_create.setScarSignalsCollected(z2);
        OfferwallManager offerwallManager = androidBuildHeaderBiddingToken.offerwallManager;
        anonymousClass1.L$0 = androidBuildHeaderBiddingToken;
        anonymousClass1.L$1 = tokenCounters;
        anonymousClass1.L$2 = byteString;
        anonymousClass1.L$3 = dsl2;
        anonymousClass1.L$4 = dsl_create;
        anonymousClass1.L$5 = dsl_create;
        anonymousClass1.L$6 = null;
        anonymousClass1.label = 2;
        objIsConnected = offerwallManager.isConnected(anonymousClass1);
        if (objIsConnected == coroutine_suspended) {
            return coroutine_suspended;
        }
        dsl3 = dsl_create;
        androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken;
        byteString2 = byteString;
        dsl_create.setOfferwallEnabled(((Boolean) objIsConnected).booleanValue());
        if (byteString2.isEmpty()) {
            gameId = androidBuildHeaderBiddingToken2.sessionRepository.getGameId();
            if (gameId != null) {
            }
            GetLimitedSessionToken getLimitedSessionToken2 = androidBuildHeaderBiddingToken2.getLimitedSessionToken;
            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
            anonymousClass1.L$1 = tokenCounters;
            anonymousClass1.L$2 = dsl2;
            anonymousClass1.L$3 = dsl3;
            anonymousClass1.L$4 = dsl3;
            anonymousClass1.L$5 = null;
            anonymousClass1.label = 4;
            objIsConnected = getLimitedSessionToken2.invoke(anonymousClass1);
            if (objIsConnected == coroutine_suspended) {
                return coroutine_suspended;
            }
            dsl4 = dsl3;
            dsl5 = dsl4;
            dsl6 = dsl2;
            tokenCounters2 = tokenCounters;
            dsl4.setLimitedSessionToken((UniversalRequestOuterClass.LimitedSessionToken) objIsConnected);
            dsl8 = dsl6;
            DeviceInfoRepository deviceInfoRepository5 = androidBuildHeaderBiddingToken2.deviceInfoRepository;
            anonymousClass1.L$0 = androidBuildHeaderBiddingToken2;
            anonymousClass1.L$1 = tokenCounters2;
            anonymousClass1.L$2 = dsl8;
            anonymousClass1.L$3 = dsl5;
            anonymousClass1.L$4 = dsl5;
            anonymousClass1.label = 5;
            objIsConnected = deviceInfoRepository5.staticDeviceInfo(anonymousClass1);
            if (objIsConnected == coroutine_suspended) {
                return coroutine_suspended;
            }
            dsl9 = dsl5;
            dsl10 = dsl9;
            tokenCounters3 = tokenCounters2;
            androidBuildHeaderBiddingToken3 = androidBuildHeaderBiddingToken2;
            dsl9.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objIsConnected);
            androidBuildHeaderBiddingToken2 = androidBuildHeaderBiddingToken3;
            dsl3 = dsl10;
            dsl2 = dsl8;
            tokenCounters = tokenCounters3;
        } else {
            dsl3.setSessionToken(androidBuildHeaderBiddingToken2.sessionRepository.getSessionToken());
            dsl3.setStaticDeviceInfo(androidBuildHeaderBiddingToken2.deviceInfoRepository.cachedStaticDeviceInfo());
        }
        testDataInvoke = androidBuildHeaderBiddingToken2.testDataInfo.invoke();
        if (testDataInvoke != null) {
            dsl3.setTestData(testDataInvoke);
        }
        TokenCountersKt.Dsl.Companion companion5 = TokenCountersKt.Dsl.INSTANCE;
        HeaderBiddingTokenOuterClass.TokenCounters.Builder builderNewBuilder5 = HeaderBiddingTokenOuterClass.TokenCounters.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder5, "newBuilder()");
        TokenCountersKt.Dsl dsl_create5 = companion5._create(builderNewBuilder5);
        dsl_create5.setSeq(tokenCounters.getSeq());
        dsl_create5.setWins(tokenCounters.getWins());
        dsl_create5.setStarts(tokenCounters.getStarts());
        dsl3.setTokenCounters(dsl_create5._build());
        return dsl2._build();
    }
}
