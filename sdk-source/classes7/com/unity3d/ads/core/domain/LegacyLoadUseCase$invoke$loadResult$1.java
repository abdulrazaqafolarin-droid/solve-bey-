package com.unity3d.ads.core.domain;

import android.content.Context;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsErrorKt;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.model.exception.InitializationException;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import gatewayprotocol.v1.HeaderBiddingAdMarkupOuterClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LegacyLoadUseCase.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/LoadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.unity3d.ads.core.domain.LegacyLoadUseCase$invoke$loadResult$1", f = "LegacyLoadUseCase.kt", i = {1, 1}, l = {123, 141, 142}, m = "invokeSuspend", n = {"opportunityIdByteString", "headerBiddingAdMarkup"}, s = {"L$0", "L$1"})
public final class LegacyLoadUseCase$invoke$loadResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LoadResult>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdRequestOuterClass.BannerSize $gatewayBannerSize;
    final /* synthetic */ UnityAdsLoadOptions $loadOptions;
    final /* synthetic */ String $opportunityId;
    final /* synthetic */ String $placement;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LegacyLoadUseCase this$0;

    /* JADX INFO: compiled from: LegacyLoadUseCase.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitializationState.values().length];
            try {
                iArr[InitializationState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitializationState.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitializationState.NOT_INITIALIZED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InitializationState.INITIALIZING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyLoadUseCase$invoke$loadResult$1(String str, LegacyLoadUseCase legacyLoadUseCase, Context context, String str2, AdRequestOuterClass.BannerSize bannerSize, UnityAdsLoadOptions unityAdsLoadOptions, Continuation<? super LegacyLoadUseCase$invoke$loadResult$1> continuation) {
        super(2, continuation);
        this.$opportunityId = str;
        this.this$0 = legacyLoadUseCase;
        this.$context = context;
        this.$placement = str2;
        this.$gatewayBannerSize = bannerSize;
        this.$loadOptions = unityAdsLoadOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LegacyLoadUseCase$invoke$loadResult$1(this.$opportunityId, this.this$0, this.$context, this.$placement, this.$gatewayBannerSize, this.$loadOptions, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:38:0x0107  */
    /* JADX WARN: Code duplicated, block: B:40:0x010f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:44:0x0141  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0160 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objInvoke;
        LoadResult.Failure failure;
        Object objInvoke$default;
        ByteString byteString;
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup;
        InitializationState initializationState;
        int i;
        String str;
        Object objInvoke2;
        InitializationException initializationError;
        ErrorOuterClass.PublicErrorCode errorCode;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
                objInvoke = obj;
                return (LoadResult) objInvoke;
            }
            if (i2 == 2) {
                HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup2 = (HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup) this.L$1;
                ByteString byteString2 = (ByteString) this.L$0;
                ResultKt.throwOnFailure(obj);
                headerBiddingAdMarkup = headerBiddingAdMarkup2;
                byteString = byteString2;
                objInvoke$default = obj;
                initializationState = (InitializationState) objInvoke$default;
                if (initializationState == null) {
                    i = -1;
                } else {
                    i = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
                }
                if (i == 1) {
                    if (i != 2) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT, null, "timeout_initialization", null, false, 52, null);
                    }
                    initializationError = this.this$0.sessionRepository.getInitializationError();
                    if (initializationError != null) {
                        return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, false, 52, null);
                    }
                    errorCode = initializationError.getErrorCode();
                    if (errorCode == null) {
                        errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED;
                    }
                    failure = new LoadResult.Failure(errorCode, initializationError.getMessage(), null, initializationError.getReason(), null, false, 52, null);
                    return failure;
                }
                Load load = this.this$0.load;
                Context context = this.$context;
                str = this.$placement;
                if (str == null) {
                    str = "";
                }
                AdRequestOuterClass.BannerSize bannerSize = this.$gatewayBannerSize;
                UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objInvoke2 = load.invoke(context, str, byteString, headerBiddingAdMarkup, bannerSize, unityAdsLoadOptions, this);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objInvoke2 = obj;
            }
            return (LoadResult) objInvoke2;
        }
        ResultKt.throwOnFailure(obj);
        UUID uuidFromString = UUID.fromString(this.$opportunityId);
        Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(opportunityId)");
        ByteString byteString3 = ProtobufExtensionsKt.toByteString(uuidFromString);
        this.this$0.opportunity = byteString3;
        if (this.this$0.adRepository.hasOpportunityId(byteString3)) {
            new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED, LoadResult.MSG_OPPORTUNITY_ID_USED, null, "opportunity_id_used", null, false, 52, null);
        }
        LegacyLoadUseCase legacyLoadUseCase = this.this$0;
        HeaderBiddingAdMarkupOuterClass.HeaderBiddingAdMarkup headerBiddingAdMarkup3 = legacyLoadUseCase.getHeaderBiddingAdMarkup(legacyLoadUseCase.adMarkup);
        if (headerBiddingAdMarkup3 == null) {
            ErrorOuterClass.PublicErrorCode publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_ADVIEWER;
            return new LoadResult.Failure(publicErrorCode, UnityAdsErrorKt.getLoadErrorMsg(publicErrorCode), null, "invalid_admarkup", null, false, 52, null);
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[GetInitializationState.DefaultImpls.invoke$default(this.this$0.getInitializationState, false, 1, null).ordinal()];
        if (i3 == 1) {
            Load load2 = this.this$0.load;
            Context context2 = this.$context;
            String str2 = this.$placement;
            if (str2 == null) {
                str2 = "";
            }
            AdRequestOuterClass.BannerSize bannerSize2 = this.$gatewayBannerSize;
            UnityAdsLoadOptions unityAdsLoadOptions2 = this.$loadOptions;
            this.label = 1;
            objInvoke = load2.invoke(context2, str2, byteString3, headerBiddingAdMarkup3, bannerSize2, unityAdsLoadOptions2, this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (LoadResult) objInvoke;
        }
        if (i3 == 2) {
            InitializationException initializationError2 = this.this$0.sessionRepository.getInitializationError();
            if (initializationError2 == null) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, false, 52, null);
            }
            ErrorOuterClass.PublicErrorCode errorCode2 = initializationError2.getErrorCode();
            if (errorCode2 == null) {
                errorCode2 = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED;
            }
            failure = new LoadResult.Failure(errorCode2, initializationError2.getMessage(), null, initializationError2.getReason(), null, false, 52, null);
        } else {
            if (i3 == 3) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, false, 52, null);
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            AwaitInitialization awaitInitialization = this.this$0.awaitInitialization;
            this.L$0 = byteString3;
            this.L$1 = headerBiddingAdMarkup3;
            this.label = 2;
            objInvoke$default = AwaitInitialization.DefaultImpls.invoke$default(awaitInitialization, 0L, this, 1, null);
            if (objInvoke$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            byteString = byteString3;
            headerBiddingAdMarkup = headerBiddingAdMarkup3;
            initializationState = (InitializationState) objInvoke$default;
            if (initializationState == null) {
                i = -1;
            } else {
                i = WhenMappings.$EnumSwitchMapping$0[initializationState.ordinal()];
            }
            if (i == 1) {
                Load load3 = this.this$0.load;
                Context context3 = this.$context;
                str = this.$placement;
                if (str == null) {
                    str = "";
                }
                AdRequestOuterClass.BannerSize bannerSize3 = this.$gatewayBannerSize;
                UnityAdsLoadOptions unityAdsLoadOptions3 = this.$loadOptions;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                objInvoke2 = load3.invoke(context3, str, byteString, headerBiddingAdMarkup, bannerSize3, unityAdsLoadOptions3, this);
                if (objInvoke2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (LoadResult) objInvoke2;
            }
            if (i != 2) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_TIMEOUT, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_TIME_OUT, null, "timeout_initialization", null, false, 52, null);
            }
            initializationError = this.this$0.sessionRepository.getInitializationError();
            if (initializationError != null) {
                return new LoadResult.Failure(ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NOT_INITIALIZED, UnityAdsErrorKt.MSG_BOLD_LOAD_FAIL_SDK_NOT_INITIALIZED, null, "not_initialized", null, false, 52, null);
            }
            errorCode = initializationError.getErrorCode();
            if (errorCode == null) {
                errorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_UNSPECIFIED;
            }
            failure = new LoadResult.Failure(errorCode, initializationError.getMessage(), null, initializationError.getReason(), null, false, 52, null);
        }
        return failure;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super LoadResult> continuation) {
        return ((LegacyLoadUseCase$invoke$loadResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
