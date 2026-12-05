package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import io.cloudx.sdk.internal.appinfo.AppInfo;
import io.cloudx.sdk.internal.appinfo.AppInfoProvider;
import io.cloudx.sdk.internal.buildinfo.VirtualDeviceDetector;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.geo.GeoInfo;
import io.cloudx.sdk.internal.telemetry.TelemetrySdkContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: InitializationService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/telemetry/TelemetrySdkContext;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.InitializationService$initialize$telemetrySdkContext$1", f = "InitializationService.kt", i = {0, 0, 0, 1, 1, 2}, l = {201, Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"advertisingId", "appSetId", "appDistribution", "appSetId", "appDistribution", "appDistribution"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0"})
public final class InitializationService$initialize$telemetrySdkContext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TelemetrySdkContext>, Object> {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ AppInfoProvider $appInfoProvider;
    final /* synthetic */ DeviceInfo $deviceInfo;
    final /* synthetic */ GeoInfo $geoInfo;
    final /* synthetic */ String $pluginVersion;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializationService$initialize$telemetrySdkContext$1(AppInfoProvider appInfoProvider, DeviceInfo deviceInfo, GeoInfo geoInfo, String str, Context context, Continuation<? super InitializationService$initialize$telemetrySdkContext$1> continuation) {
        super(2, continuation);
        this.$appInfoProvider = appInfoProvider;
        this.$deviceInfo = deviceInfo;
        this.$geoInfo = geoInfo;
        this.$pluginVersion = str;
        this.$appContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InitializationService$initialize$telemetrySdkContext$1 initializationService$initialize$telemetrySdkContext$1 = new InitializationService$initialize$telemetrySdkContext$1(this.$appInfoProvider, this.$deviceInfo, this.$geoInfo, this.$pluginVersion, this.$appContext, continuation);
        initializationService$initialize$telemetrySdkContext$1.L$0 = obj;
        return initializationService$initialize$telemetrySdkContext$1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x013c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x013d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0166  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        TelemetrySdkContext.Companion companion;
        Object appInfo;
        Deferred deferred;
        Deferred deferred2;
        AppInfo appInfo2;
        DeviceInfo deviceInfo;
        Object objAwait;
        Deferred deferred3;
        GeoInfo geoInfo;
        String str;
        String str2;
        String str3;
        Object objAwait2;
        TelemetrySdkContext.Companion companion2;
        DeviceInfo deviceInfo2;
        Deferred deferred4;
        AppInfo appInfo3;
        GeoInfo geoInfo2;
        String str4;
        String str5;
        boolean zIsVirtualDevice;
        Object objAwait3;
        String str6;
        String str7;
        TelemetrySdkContext.Companion companion3;
        String str8;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                TelemetrySdkContext.Companion companion4 = (TelemetrySdkContext.Companion) this.L$3;
                Deferred deferred5 = (Deferred) this.L$2;
                Deferred deferred6 = (Deferred) this.L$1;
                deferred = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                deferred2 = deferred6;
                companion = companion4;
                deferredAsync$default = deferred5;
                appInfo = obj;
            } else if (i == 2) {
                geoInfo = (GeoInfo) this.L$5;
                DeviceInfo deviceInfo3 = (DeviceInfo) this.L$4;
                appInfo2 = (AppInfo) this.L$3;
                companion = (TelemetrySdkContext.Companion) this.L$2;
                deferred3 = (Deferred) this.L$1;
                deferred2 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                deviceInfo = deviceInfo3;
                objAwait = obj;
                str = (String) objAwait;
                str2 = this.$pluginVersion;
                this.L$0 = deferred3;
                this.L$1 = companion;
                this.L$2 = appInfo2;
                this.L$3 = deviceInfo;
                this.L$4 = geoInfo;
                this.L$5 = str;
                str3 = "3.2.0";
                this.L$6 = "3.2.0";
                this.L$7 = str2;
                this.label = 3;
                objAwait2 = deferred2.await(this);
                if (objAwait2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                companion2 = companion;
                deviceInfo2 = deviceInfo;
                deferred4 = deferred3;
                appInfo3 = appInfo2;
                geoInfo2 = geoInfo;
                str4 = str2;
                str5 = (String) objAwait2;
                zIsVirtualDevice = VirtualDeviceDetector.INSTANCE.isVirtualDevice();
                this.L$0 = companion2;
                this.L$1 = appInfo3;
                this.L$2 = deviceInfo2;
                this.L$3 = geoInfo2;
                this.L$4 = str;
                this.L$5 = str3;
                this.L$6 = str4;
                this.L$7 = str5;
                this.Z$0 = zIsVirtualDevice;
                this.label = 4;
                objAwait3 = deferred4.await(this);
                if (objAwait3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = str4;
                str7 = str5;
                companion3 = companion2;
                str8 = str3;
                z = zIsVirtualDevice;
            } else if (i == 3) {
                str4 = (String) this.L$7;
                String str9 = (String) this.L$6;
                str = (String) this.L$5;
                geoInfo2 = (GeoInfo) this.L$4;
                deviceInfo2 = (DeviceInfo) this.L$3;
                appInfo3 = (AppInfo) this.L$2;
                companion2 = (TelemetrySdkContext.Companion) this.L$1;
                deferred4 = (Deferred) this.L$0;
                ResultKt.throwOnFailure(obj);
                str3 = str9;
                objAwait2 = obj;
                str5 = (String) objAwait2;
                zIsVirtualDevice = VirtualDeviceDetector.INSTANCE.isVirtualDevice();
                this.L$0 = companion2;
                this.L$1 = appInfo3;
                this.L$2 = deviceInfo2;
                this.L$3 = geoInfo2;
                this.L$4 = str;
                this.L$5 = str3;
                this.L$6 = str4;
                this.L$7 = str5;
                this.Z$0 = zIsVirtualDevice;
                this.label = 4;
                objAwait3 = deferred4.await(this);
                if (objAwait3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str6 = str4;
                str7 = str5;
                companion3 = companion2;
                str8 = str3;
                z = zIsVirtualDevice;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = this.Z$0;
                String str10 = (String) this.L$7;
                String str11 = (String) this.L$6;
                String str12 = (String) this.L$5;
                str = (String) this.L$4;
                geoInfo2 = (GeoInfo) this.L$3;
                deviceInfo2 = (DeviceInfo) this.L$2;
                appInfo3 = (AppInfo) this.L$1;
                TelemetrySdkContext.Companion companion5 = (TelemetrySdkContext.Companion) this.L$0;
                ResultKt.throwOnFailure(obj);
                z = z2;
                str7 = str10;
                str6 = str11;
                objAwait3 = obj;
                str8 = str12;
                companion3 = companion5;
            }
            return companion3.create(appInfo3, deviceInfo2, geoInfo2, str, str8, str6, str7, z, (String) objAwait3);
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Deferred deferredAsync$default2 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InitializationService$initialize$telemetrySdkContext$1$advertisingId$1(this.$appContext, null), 3, (Object) null);
        Deferred deferredAsync$default3 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InitializationService$initialize$telemetrySdkContext$1$appSetId$1(this.$appContext, null), 3, (Object) null);
        deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new InitializationService$initialize$telemetrySdkContext$1$appDistribution$1(this.$appContext, null), 3, (Object) null);
        companion = TelemetrySdkContext.INSTANCE;
        AppInfoProvider appInfoProvider = this.$appInfoProvider;
        this.L$0 = deferredAsync$default2;
        this.L$1 = deferredAsync$default3;
        this.L$2 = deferredAsync$default;
        this.L$3 = companion;
        this.label = 1;
        appInfo = appInfoProvider.getAppInfo(this);
        if (appInfo == coroutine_suspended) {
            return coroutine_suspended;
        }
        deferred = deferredAsync$default2;
        deferred2 = deferredAsync$default3;
        appInfo2 = (AppInfo) appInfo;
        deviceInfo = this.$deviceInfo;
        GeoInfo geoInfo3 = this.$geoInfo;
        this.L$0 = deferred2;
        this.L$1 = deferredAsync$default;
        this.L$2 = companion;
        this.L$3 = appInfo2;
        this.L$4 = deviceInfo;
        this.L$5 = geoInfo3;
        this.label = 2;
        objAwait = deferred.await(this);
        if (objAwait == coroutine_suspended) {
            return coroutine_suspended;
        }
        deferred3 = deferredAsync$default;
        geoInfo = geoInfo3;
        str = (String) objAwait;
        str2 = this.$pluginVersion;
        this.L$0 = deferred3;
        this.L$1 = companion;
        this.L$2 = appInfo2;
        this.L$3 = deviceInfo;
        this.L$4 = geoInfo;
        this.L$5 = str;
        str3 = "3.2.0";
        this.L$6 = "3.2.0";
        this.L$7 = str2;
        this.label = 3;
        objAwait2 = deferred2.await(this);
        if (objAwait2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        companion2 = companion;
        deviceInfo2 = deviceInfo;
        deferred4 = deferred3;
        appInfo3 = appInfo2;
        geoInfo2 = geoInfo;
        str4 = str2;
        str5 = (String) objAwait2;
        zIsVirtualDevice = VirtualDeviceDetector.INSTANCE.isVirtualDevice();
        this.L$0 = companion2;
        this.L$1 = appInfo3;
        this.L$2 = deviceInfo2;
        this.L$3 = geoInfo2;
        this.L$4 = str;
        this.L$5 = str3;
        this.L$6 = str4;
        this.L$7 = str5;
        this.Z$0 = zIsVirtualDevice;
        this.label = 4;
        objAwait3 = deferred4.await(this);
        if (objAwait3 == coroutine_suspended) {
            return coroutine_suspended;
        }
        str6 = str4;
        str7 = str5;
        companion3 = companion2;
        str8 = str3;
        z = zIsVirtualDevice;
        return companion3.create(appInfo3, deviceInfo2, geoInfo2, str, str8, str6, str7, z, (String) objAwait3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TelemetrySdkContext> continuation) {
        return ((InitializationService$initialize$telemetrySdkContext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
