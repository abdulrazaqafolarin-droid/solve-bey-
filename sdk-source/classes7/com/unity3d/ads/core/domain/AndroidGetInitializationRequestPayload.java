package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.configuration.MediationInitBlobMetadataReader;
import com.unity3d.ads.core.data.datasource.InstallReferrerDataSource;
import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.InitializationDeviceInfoKt;
import gatewayprotocol.v1.InitializationRequestKt;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AndroidGetInitializationRequestPayload.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\u0010H\u0096Bø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetInitializationRequestPayload;", "Lcom/unity3d/ads/core/domain/GetInitializationRequestPayload;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "legacyUserConsentRepository", "Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;", "mediationInitBlobMetadataReader", "Lcom/unity3d/ads/core/configuration/MediationInitBlobMetadataReader;", "installReferrerDataSource", "Lcom/unity3d/ads/core/data/datasource/InstallReferrerDataSource;", "(Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;Lcom/unity3d/ads/core/configuration/MediationInitBlobMetadataReader;Lcom/unity3d/ads/core/data/datasource/InstallReferrerDataSource;)V", "invoke", "Lgatewayprotocol/v1/InitializationRequestOuterClass$InitializationRequest;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidGetInitializationRequestPayload.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGetInitializationRequestPayload.kt\ncom/unity3d/ads/core/domain/AndroidGetInitializationRequestPayload\n+ 2 InitializationRequestKt.kt\ngatewayprotocol/v1/InitializationRequestKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InitializationDeviceInfoKt.kt\ngatewayprotocol/v1/InitializationDeviceInfoKtKt\n+ 5 MetadataReader.kt\ncom/unity3d/ads/core/configuration/MetadataReader\n*L\n1#1,116:1\n10#2:117\n1#3:118\n1#3:119\n1#3:121\n10#4:120\n7#5,7:122\n*S KotlinDebug\n*F\n+ 1 AndroidGetInitializationRequestPayload.kt\ncom/unity3d/ads/core/domain/AndroidGetInitializationRequestPayload\n*L\n26#1:117\n26#1:118\n34#1:121\n34#1:120\n99#1:122,7\n*E\n"})
public final class AndroidGetInitializationRequestPayload implements GetInitializationRequestPayload {

    @NotNull
    private static final String BLOB_EXTRA_KEY = "uads_init_blob";

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final GetClientInfo getClientInfo;

    @NotNull
    private final InstallReferrerDataSource installReferrerDataSource;

    @NotNull
    private final LegacyUserConsentRepository legacyUserConsentRepository;

    @NotNull
    private final MediationInitBlobMetadataReader mediationInitBlobMetadataReader;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidGetInitializationRequestPayload.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload", f = "AndroidGetInitializationRequestPayload.kt", i = {0, 0, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9}, l = {30, 31, 39, 40, 51, 56, 61, 66, 81, 105}, m = "invoke", n = {"this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "$this$invoke_u24lambda_u2412_u24lambda_u242", "this", "$this$invoke_u24lambda_u2412", "$this$invoke_u24lambda_u2412_u24lambda_u242", "this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "this", "$this$invoke_u24lambda_u2412", "$this$invoke_u24lambda_u2412"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$5", "L$0", "L$2", "L$5", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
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
            return AndroidGetInitializationRequestPayload.this.invoke(this);
        }
    }

    public AndroidGetInitializationRequestPayload(@NotNull GetClientInfo getClientInfo, @NotNull SessionRepository sessionRepository, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull LegacyUserConsentRepository legacyUserConsentRepository, @NotNull MediationInitBlobMetadataReader mediationInitBlobMetadataReader, @NotNull InstallReferrerDataSource installReferrerDataSource) {
        Intrinsics.checkNotNullParameter(getClientInfo, "getClientInfo");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        Intrinsics.checkNotNullParameter(deviceInfoRepository, "deviceInfoRepository");
        Intrinsics.checkNotNullParameter(legacyUserConsentRepository, "legacyUserConsentRepository");
        Intrinsics.checkNotNullParameter(mediationInitBlobMetadataReader, "mediationInitBlobMetadataReader");
        Intrinsics.checkNotNullParameter(installReferrerDataSource, "installReferrerDataSource");
        this.getClientInfo = getClientInfo;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.legacyUserConsentRepository = legacyUserConsentRepository;
        this.mediationInitBlobMetadataReader = mediationInitBlobMetadataReader;
        this.installReferrerDataSource = installReferrerDataSource;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0353  */
    /* JADX WARN: Code duplicated, block: B:102:0x0359  */
    /* JADX WARN: Code duplicated, block: B:105:0x035d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0362  */
    /* JADX WARN: Code duplicated, block: B:111:0x036d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0383  */
    /* JADX WARN: Code duplicated, block: B:123:0x039e  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:130:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:133:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:138:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:141:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0140  */
    /* JADX WARN: Code duplicated, block: B:42:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0174  */
    /* JADX WARN: Code duplicated, block: B:46:0x0184  */
    /* JADX WARN: Code duplicated, block: B:49:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x01db  */
    /* JADX WARN: Code duplicated, block: B:53:0x0201 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0202  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x02af  */
    /* JADX WARN: Code duplicated, block: B:64:0x02c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x02e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0306 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x030f  */
    /* JADX WARN: Code duplicated, block: B:88:0x031a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0325  */
    /* JADX WARN: Code duplicated, block: B:94:0x0334  */
    /* JADX WARN: Code duplicated, block: B:97:0x034d A[RETURN] */
    @Override // com.unity3d.ads.core.domain.GetInitializationRequestPayload
    @Nullable
    public Object invoke(@NotNull Continuation<? super InitializationRequestOuterClass.InitializationRequest> continuation) {
        AnonymousClass1 anonymousClass1;
        InitializationRequestKt.Dsl dsl_create;
        boolean z;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload;
        InitializationRequestKt.Dsl dsl;
        InitializationRequestKt.Dsl dsl2;
        InitializationRequestKt.Dsl dsl3;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload2;
        String analyticsUserId;
        InitializationDeviceInfoKt.Dsl dsl_create2;
        InitializationDeviceInfoKt.Dsl dsl4;
        InitializationRequestKt.Dsl dsl5;
        InitializationRequestKt.Dsl dsl6;
        InitializationDeviceInfoKt.Dsl dsl7;
        InitializationDeviceInfoKt.Dsl dsl8;
        AndroidGetInitializationRequestPayload androidGetInitializationRequestPayload3;
        InitializationRequestKt.Dsl dsl9;
        InitializationRequestKt.Dsl dsl10;
        final InitializationRequestKt.Dsl dsl11;
        InitializationRequestKt.Dsl dsl12;
        ByteString byteString;
        String str;
        boolean z2;
        ByteString byteString2;
        ByteString byteString3;
        String legacyFlowUserConsent;
        String unityInstallationId;
        String unityMegaSessionId;
        String str2;
        String str3;
        InitializationConfigurationInternal initializationConfiguration;
        InitializationRequestKt.Dsl dsl13;
        InitializationRequestKt.Dsl dsl14;
        Object obj;
        String str4;
        ByteString byteStringUtf8;
        Map<String, String> extras;
        Map mutableMap;
        String str5;
        ByteString byteStringUtf9;
        String userIdentifier;
        InitializationRequestOuterClass.InstallReferrer installReferrer;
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
                InitializationRequestKt.Dsl.Companion companion = InitializationRequestKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationRequest.Builder builderNewBuilder = InitializationRequestOuterClass.InitializationRequest.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
                dsl_create = companion._create(builderNewBuilder);
                Storage storage = StorageManager.getStorage(StorageManager.StorageType.PRIVATE);
                if (storage.readStorage()) {
                    Object obj2 = storage.get("configuration.hasInitialized");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    if (bool != null ? bool.booleanValue() : false) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                dsl_create.setIsFirstInit(!z);
                GetClientInfo getClientInfo = this.getClientInfo;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = dsl_create;
                anonymousClass1.L$2 = dsl_create;
                anonymousClass1.L$3 = dsl_create;
                anonymousClass1.label = 1;
                objInvoke = getClientInfo.invoke(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidGetInitializationRequestPayload = this;
                dsl = dsl_create;
                dsl2 = dsl;
                dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke);
                DeviceInfoRepository deviceInfoRepository = androidGetInitializationRequestPayload.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload;
                anonymousClass1.L$1 = dsl2;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.L$3 = dsl;
                anonymousClass1.label = 2;
                objInvoke = deviceInfoRepository.getIdfi(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl3 = dsl;
                androidGetInitializationRequestPayload2 = androidGetInitializationRequestPayload;
                dsl3.setIdfi((String) objInvoke);
                analyticsUserId = androidGetInitializationRequestPayload2.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(androidGetInitializationRequestPayload2.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion2 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder2 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
                dsl_create2 = companion2._create(builderNewBuilder2);
                dsl_create2.setBundleId(androidGetInitializationRequestPayload2.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(androidGetInitializationRequestPayload2.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(androidGetInitializationRequestPayload2.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(androidGetInitializationRequestPayload2.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository2 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl2;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.L$3 = dsl_create2;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl_create2;
                anonymousClass1.L$6 = dsl_create2;
                anonymousClass1.label = 3;
                objInvoke = deviceInfoRepository2.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl4 = dsl_create2;
                dsl5 = dsl;
                dsl6 = dsl2;
                dsl7 = dsl4;
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository3 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl6;
                anonymousClass1.L$2 = dsl5;
                anonymousClass1.L$3 = dsl7;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl4;
                anonymousClass1.L$6 = dsl4;
                anonymousClass1.label = 4;
                objInvoke = deviceInfoRepository3.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl8 = dsl4;
                InitializationDeviceInfoKt.Dsl dsl15 = dsl7;
                InitializationRequestKt.Dsl dsl16 = dsl;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                dsl9 = dsl6;
                dsl10 = dsl5;
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(androidGetInitializationRequestPayload3.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl4.setNetworkOperator(networkOperator);
                dsl4.setBatteryLevel(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(androidGetInitializationRequestPayload3.deviceInfoRepository.getSystemBootTime());
                String language = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl4.setLanguage(language);
                dsl4.setLocalList(CollectionsKt.joinToString$default(androidGetInitializationRequestPayload3.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(androidGetInitializationRequestPayload3.deviceInfoRepository.getConnectionTypeStr());
                dsl16.setDeviceInfo(dsl15._build());
                DeviceInfoRepository deviceInfoRepository4 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.L$2 = dsl10;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository4.getAuidByteString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl11 = dsl10;
                dsl12 = dsl9;
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository5 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository5.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null || str.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository2 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository2.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository6 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository6.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null && (extras = initializationConfiguration.getExtras()) != null && (mutableMap = MapsKt.toMutableMap(extras)) != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null && (byteStringUtf9 = ByteStringsKt.toByteStringUtf8(str5)) != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader.getJsonStorage().get(mediationInitBlobMetadataReader.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null && (byteStringUtf8 = ByteStringsKt.toByteStringUtf8(str4)) != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 1:
                dsl_create = (InitializationRequestKt.Dsl) anonymousClass1.L$3;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl_create.setClientInfo((ClientInfoOuterClass.ClientInfo) objInvoke);
                DeviceInfoRepository deviceInfoRepository7 = androidGetInitializationRequestPayload.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload;
                anonymousClass1.L$1 = dsl2;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.L$3 = dsl;
                anonymousClass1.label = 2;
                objInvoke = deviceInfoRepository7.getIdfi(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl3 = dsl;
                androidGetInitializationRequestPayload2 = androidGetInitializationRequestPayload;
                dsl3.setIdfi((String) objInvoke);
                analyticsUserId = androidGetInitializationRequestPayload2.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(androidGetInitializationRequestPayload2.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion3 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder3 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
                dsl_create2 = companion3._create(builderNewBuilder3);
                dsl_create2.setBundleId(androidGetInitializationRequestPayload2.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(androidGetInitializationRequestPayload2.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(androidGetInitializationRequestPayload2.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(androidGetInitializationRequestPayload2.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository8 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl2;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.L$3 = dsl_create2;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl_create2;
                anonymousClass1.L$6 = dsl_create2;
                anonymousClass1.label = 3;
                objInvoke = deviceInfoRepository8.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl4 = dsl_create2;
                dsl5 = dsl;
                dsl6 = dsl2;
                dsl7 = dsl4;
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository9 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl6;
                anonymousClass1.L$2 = dsl5;
                anonymousClass1.L$3 = dsl7;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl4;
                anonymousClass1.L$6 = dsl4;
                anonymousClass1.label = 4;
                objInvoke = deviceInfoRepository9.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl8 = dsl4;
                InitializationDeviceInfoKt.Dsl dsl17 = dsl7;
                InitializationRequestKt.Dsl dsl18 = dsl;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                dsl9 = dsl6;
                dsl10 = dsl5;
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(androidGetInitializationRequestPayload3.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator2 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator2, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl4.setNetworkOperator(networkOperator2);
                dsl4.setBatteryLevel(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(androidGetInitializationRequestPayload3.deviceInfoRepository.getSystemBootTime());
                String language2 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language2, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl4.setLanguage(language2);
                dsl4.setLocalList(CollectionsKt.joinToString$default(androidGetInitializationRequestPayload3.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(androidGetInitializationRequestPayload3.deviceInfoRepository.getConnectionTypeStr());
                dsl18.setDeviceInfo(dsl17._build());
                DeviceInfoRepository deviceInfoRepository10 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.L$2 = dsl10;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository10.getAuidByteString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl11 = dsl10;
                dsl12 = dsl9;
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository11 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository11.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository3 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository3.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository4 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository4.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository12 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository12.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader2 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader2.getJsonStorage().get(mediationInitBlobMetadataReader2.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource2 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource2.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 2:
                dsl3 = (InitializationRequestKt.Dsl) anonymousClass1.L$3;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl2 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                androidGetInitializationRequestPayload2 = androidGetInitializationRequestPayload;
                dsl3.setIdfi((String) objInvoke);
                analyticsUserId = androidGetInitializationRequestPayload2.deviceInfoRepository.getAnalyticsUserId();
                if (analyticsUserId != null) {
                    dsl.setAnalyticsUserId(analyticsUserId);
                }
                dsl.setSessionId(androidGetInitializationRequestPayload2.sessionRepository.getSessionId());
                InitializationDeviceInfoKt.Dsl.Companion companion4 = InitializationDeviceInfoKt.Dsl.INSTANCE;
                InitializationRequestOuterClass.InitializationDeviceInfo.Builder builderNewBuilder4 = InitializationRequestOuterClass.InitializationDeviceInfo.newBuilder();
                Intrinsics.checkNotNullExpressionValue(builderNewBuilder4, "newBuilder()");
                dsl_create2 = companion4._create(builderNewBuilder4);
                dsl_create2.setBundleId(androidGetInitializationRequestPayload2.deviceInfoRepository.getAppName());
                dsl_create2.setDeviceModel(androidGetInitializationRequestPayload2.deviceInfoRepository.getModel());
                dsl_create2.setDeviceMake(androidGetInitializationRequestPayload2.deviceInfoRepository.getManufacturer());
                dsl_create2.setOsVersion(androidGetInitializationRequestPayload2.deviceInfoRepository.getOsVersion());
                DeviceInfoRepository deviceInfoRepository13 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl2;
                anonymousClass1.L$2 = dsl;
                anonymousClass1.L$3 = dsl_create2;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl_create2;
                anonymousClass1.L$6 = dsl_create2;
                anonymousClass1.label = 3;
                objInvoke = deviceInfoRepository13.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl4 = dsl_create2;
                dsl5 = dsl;
                dsl6 = dsl2;
                dsl7 = dsl4;
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository14 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl6;
                anonymousClass1.L$2 = dsl5;
                anonymousClass1.L$3 = dsl7;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl4;
                anonymousClass1.L$6 = dsl4;
                anonymousClass1.label = 4;
                objInvoke = deviceInfoRepository14.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl8 = dsl4;
                InitializationDeviceInfoKt.Dsl dsl19 = dsl7;
                InitializationRequestKt.Dsl dsl110 = dsl;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                dsl9 = dsl6;
                dsl10 = dsl5;
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(androidGetInitializationRequestPayload3.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator3 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator3, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl4.setNetworkOperator(networkOperator3);
                dsl4.setBatteryLevel(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(androidGetInitializationRequestPayload3.deviceInfoRepository.getSystemBootTime());
                String language3 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language3, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl4.setLanguage(language3);
                dsl4.setLocalList(CollectionsKt.joinToString$default(androidGetInitializationRequestPayload3.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(androidGetInitializationRequestPayload3.deviceInfoRepository.getConnectionTypeStr());
                dsl110.setDeviceInfo(dsl19._build());
                DeviceInfoRepository deviceInfoRepository15 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.L$2 = dsl10;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository15.getAuidByteString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl11 = dsl10;
                dsl12 = dsl9;
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository16 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository16.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository5 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository5.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository6 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository6.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository17 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository17.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader3 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader3.getJsonStorage().get(mediationInitBlobMetadataReader3.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource3 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource3.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 3:
                dsl_create2 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$6;
                dsl4 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$5;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$4;
                dsl7 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$3;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl6 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload2 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                dsl_create2.setTotalDiskSpace(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalDiskSpace());
                DeviceInfoRepository deviceInfoRepository18 = androidGetInitializationRequestPayload2.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload2;
                anonymousClass1.L$1 = dsl6;
                anonymousClass1.L$2 = dsl5;
                anonymousClass1.L$3 = dsl7;
                anonymousClass1.L$4 = dsl;
                anonymousClass1.L$5 = dsl4;
                anonymousClass1.L$6 = dsl4;
                anonymousClass1.label = 4;
                objInvoke = deviceInfoRepository18.staticDeviceInfo(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl8 = dsl4;
                InitializationDeviceInfoKt.Dsl dsl111 = dsl7;
                InitializationRequestKt.Dsl dsl112 = dsl;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                dsl9 = dsl6;
                dsl10 = dsl5;
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(androidGetInitializationRequestPayload3.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator4 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator4, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl4.setNetworkOperator(networkOperator4);
                dsl4.setBatteryLevel(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(androidGetInitializationRequestPayload3.deviceInfoRepository.getSystemBootTime());
                String language4 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language4, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl4.setLanguage(language4);
                dsl4.setLocalList(CollectionsKt.joinToString$default(androidGetInitializationRequestPayload3.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(androidGetInitializationRequestPayload3.deviceInfoRepository.getConnectionTypeStr());
                dsl112.setDeviceInfo(dsl111._build());
                DeviceInfoRepository deviceInfoRepository19 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.L$2 = dsl10;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository19.getAuidByteString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl11 = dsl10;
                dsl12 = dsl9;
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository110 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository110.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository7 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository7.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository8 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository8.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository111 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository111.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader4 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader4.getJsonStorage().get(mediationInitBlobMetadataReader4.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource4 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource4.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 4:
                dsl8 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$6;
                dsl4 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$5;
                dsl = (InitializationRequestKt.Dsl) anonymousClass1.L$4;
                dsl7 = (InitializationDeviceInfoKt.Dsl) anonymousClass1.L$3;
                dsl5 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl6 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload2 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                InitializationDeviceInfoKt.Dsl dsl113 = dsl7;
                InitializationRequestKt.Dsl dsl114 = dsl;
                androidGetInitializationRequestPayload3 = androidGetInitializationRequestPayload2;
                dsl9 = dsl6;
                dsl10 = dsl5;
                dsl8.setTotalRamMemory(((StaticDeviceInfoOuterClass.StaticDeviceInfo) objInvoke).getTotalRamMemory());
                dsl4.setCurrentUiTheme(androidGetInitializationRequestPayload3.deviceInfoRepository.getCurrentUiTheme());
                String networkOperator5 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getNetworkOperator();
                Intrinsics.checkNotNullExpressionValue(networkOperator5, "deviceInfoRepository.dyn…eviceInfo.networkOperator");
                dsl4.setNetworkOperator(networkOperator5);
                dsl4.setBatteryLevel(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryLevel());
                dsl4.setBatteryStatus(androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getBatteryStatus());
                dsl4.setSystemBootTime(androidGetInitializationRequestPayload3.deviceInfoRepository.getSystemBootTime());
                String language5 = androidGetInitializationRequestPayload3.deviceInfoRepository.getDynamicDeviceInfo().getLanguage();
                Intrinsics.checkNotNullExpressionValue(language5, "deviceInfoRepository.dynamicDeviceInfo.language");
                dsl4.setLanguage(language5);
                dsl4.setLocalList(CollectionsKt.joinToString$default(androidGetInitializationRequestPayload3.deviceInfoRepository.getLocaleList(), ",", null, null, 0, null, null, 62, null));
                dsl4.setConnectionType(androidGetInitializationRequestPayload3.deviceInfoRepository.getConnectionTypeStr());
                dsl114.setDeviceInfo(dsl113._build());
                DeviceInfoRepository deviceInfoRepository112 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl9;
                anonymousClass1.L$2 = dsl10;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.label = 5;
                objInvoke = deviceInfoRepository112.getAuidByteString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dsl11 = dsl10;
                dsl12 = dsl9;
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository113 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository113.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository9 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository9.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository10 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository10.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository114 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository114.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader5 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader5.getJsonStorage().get(mediationInitBlobMetadataReader5.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource5 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource5.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 5:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString = (ByteString) objInvoke;
                if (byteString != null) {
                    dsl11.setAuid(byteString);
                }
                DeviceInfoRepository deviceInfoRepository115 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 6;
                objInvoke = deviceInfoRepository115.getAuidString(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository11 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository11.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository12 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository12.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository116 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository116.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader6 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader6.getJsonStorage().get(mediationInitBlobMetadataReader6.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource6 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource6.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 6:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                str = (String) objInvoke;
                if (str != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    dsl11.setAuidString(str);
                }
                SessionRepository sessionRepository13 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 7;
                objInvoke = sessionRepository13.getPrivacy(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository14 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository14.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository117 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository117.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader7 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader7.getJsonStorage().get(mediationInitBlobMetadataReader7.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource7 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource7.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 7:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString2 = (ByteString) objInvoke;
                if (!byteString2.isEmpty()) {
                    dsl11.setPrivacy(byteString2);
                }
                SessionRepository sessionRepository15 = androidGetInitializationRequestPayload3.sessionRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 8;
                objInvoke = sessionRepository15.getGatewayCache(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository118 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository118.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader8 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader8.getJsonStorage().get(mediationInitBlobMetadataReader8.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource8 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource8.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 8:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                byteString3 = (ByteString) objInvoke;
                if (!byteString3.isEmpty()) {
                    dsl11.setCache(byteString3);
                }
                legacyFlowUserConsent = androidGetInitializationRequestPayload3.legacyUserConsentRepository.getLegacyFlowUserConsent();
                if (legacyFlowUserConsent != null) {
                    dsl11.setLegacyFlowUserConsent(legacyFlowUserConsent);
                }
                unityInstallationId = androidGetInitializationRequestPayload3.sessionRepository.getUnityInstallationId();
                if (unityInstallationId != null) {
                    dsl11.setUnityInstallationId(ByteStringsKt.toByteStringUtf8(unityInstallationId));
                }
                unityMegaSessionId = androidGetInitializationRequestPayload3.sessionRepository.getUnityMegaSessionId();
                if (unityMegaSessionId != null) {
                    dsl11.setUnityMegaSessionId(ByteStringsKt.toByteStringUtf8(unityMegaSessionId));
                }
                DeviceInfoRepository deviceInfoRepository119 = androidGetInitializationRequestPayload3.deviceInfoRepository;
                anonymousClass1.L$0 = androidGetInitializationRequestPayload3;
                anonymousClass1.L$1 = dsl12;
                anonymousClass1.L$2 = dsl11;
                anonymousClass1.label = 9;
                objInvoke = deviceInfoRepository119.getUnityBuildGuid(anonymousClass1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader9 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader9.getJsonStorage().get(mediationInitBlobMetadataReader9.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource9 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource9.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 9:
                dsl11 = (InitializationRequestKt.Dsl) anonymousClass1.L$2;
                dsl12 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                androidGetInitializationRequestPayload3 = (AndroidGetInitializationRequestPayload) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                str2 = (String) objInvoke;
                if (str2 != null || str2.length() == 0) {
                    objInvoke = null;
                }
                str3 = (String) objInvoke;
                if (str3 != null) {
                    dsl11.setUnityBuildGuid(str3);
                }
                initializationConfiguration = androidGetInitializationRequestPayload3.sessionRepository.getInitializationConfiguration();
                if (initializationConfiguration != null) {
                    str5 = (String) mutableMap.remove(BLOB_EXTRA_KEY);
                    if (str5 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$9$2
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf9);
                    }
                    dsl11.putAllExtras(dsl11.getExtrasMap(), mutableMap);
                }
                if (!dsl11.hasUadsInitBlob()) {
                    MediationInitBlobMetadataReader mediationInitBlobMetadataReader10 = androidGetInitializationRequestPayload3.mediationInitBlobMetadataReader;
                    obj = mediationInitBlobMetadataReader10.getJsonStorage().get(mediationInitBlobMetadataReader10.getKey());
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "get(key)");
                        if (!(obj instanceof String)) {
                            obj = null;
                        }
                        if (obj == null) {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    str4 = (String) obj;
                    if (str4 != null) {
                        new MutablePropertyReference0Impl(dsl11) { // from class: com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload$invoke$2$11
                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                            @Nullable
                            public Object get() {
                                return ((InitializationRequestKt.Dsl) this.receiver).getUadsInitBlob();
                            }

                            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                            public void set(@Nullable Object obj3) {
                                ((InitializationRequestKt.Dsl) this.receiver).setUadsInitBlob((ByteString) obj3);
                            }
                        }.set(byteStringUtf8);
                    }
                }
                if (dsl11.getIsFirstInit()) {
                    InstallReferrerDataSource installReferrerDataSource10 = androidGetInitializationRequestPayload3.installReferrerDataSource;
                    anonymousClass1.L$0 = dsl12;
                    anonymousClass1.L$1 = dsl11;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 10;
                    objInvoke = installReferrerDataSource10.invoke(anonymousClass1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    dsl13 = dsl11;
                    dsl14 = dsl12;
                    installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                    if (installReferrer != null) {
                        dsl13.setInstallReferrer(installReferrer);
                    }
                    dsl12 = dsl14;
                    dsl11 = dsl13;
                }
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            case 10:
                dsl13 = (InitializationRequestKt.Dsl) anonymousClass1.L$1;
                dsl14 = (InitializationRequestKt.Dsl) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                installReferrer = (InitializationRequestOuterClass.InstallReferrer) objInvoke;
                if (installReferrer != null) {
                    dsl13.setInstallReferrer(installReferrer);
                }
                dsl12 = dsl14;
                dsl11 = dsl13;
                userIdentifier = UnityAds.getUserIdentifier();
                if (userIdentifier != null) {
                    dsl11.setExternalUserIdentifier(userIdentifier);
                }
                return dsl12._build();
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
