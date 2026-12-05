package io.cloudx.sdk.internal.config;

import android.content.Context;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdData;
import io.cloudx.sdk.internal.advertisingid.AdvertisingIdProvider;
import io.cloudx.sdk.internal.appinfo.AppInfo;
import io.cloudx.sdk.internal.appinfo.AppInfoProvider;
import io.cloudx.sdk.internal.deviceinfo.AndroidIdProvider;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfo;
import io.cloudx.sdk.internal.deviceinfo.DeviceInfoProvider;
import io.cloudx.sdk.internal.initialization.AdapterMetadataResolver;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigRequest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a^\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0080@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"createConfigRequest", "Lio/cloudx/sdk/internal/config/ConfigRequest;", "context", "Landroid/content/Context;", "pluginVersion", "", "sdkVersion", "appInfoProvider", "Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;", "deviceInfoProvider", "Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;", "advertisingIdProvider", "Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;", "androidIdProvider", "Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;", "adapterMetadataResolver", "Lio/cloudx/sdk/internal/initialization/AdapterMetadataResolver;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lio/cloudx/sdk/internal/appinfo/AppInfoProvider;Lio/cloudx/sdk/internal/deviceinfo/DeviceInfoProvider;Lio/cloudx/sdk/internal/advertisingid/AdvertisingIdProvider;Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;Lio/cloudx/sdk/internal/initialization/AdapterMetadataResolver;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfigRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigRequest.kt\nio/cloudx/sdk/internal/config/ConfigRequestKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class ConfigRequestKt {

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.config.ConfigRequestKt$createConfigRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.config.ConfigRequestKt", f = "ConfigRequest.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {53, 55}, m = "createConfigRequest", n = {"pluginVersion", "sdkVersion", "deviceInfoProvider", "advertisingIdProvider", "androidIdProvider", "adapterMetadataResolver", "pluginVersion", "sdkVersion", "androidIdProvider", "adapterMetadataResolver", "appInfo", "deviceInfo"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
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
            return ConfigRequestKt.createConfigRequest(null, null, null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public static final Object createConfigRequest(@NotNull Context context, @Nullable String str, @NotNull String str2, @NotNull AppInfoProvider appInfoProvider, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull AdvertisingIdProvider advertisingIdProvider, @NotNull AndroidIdProvider androidIdProvider, @NotNull AdapterMetadataResolver adapterMetadataResolver, @NotNull Continuation<? super ConfigRequest> continuation) {
        AnonymousClass1 anonymousClass1;
        String str3;
        AndroidIdProvider androidIdProvider2;
        String str4;
        AdapterMetadataResolver adapterMetadataResolver2;
        DeviceInfoProvider deviceInfoProvider2;
        AdvertisingIdProvider advertisingIdProvider2;
        AdapterMetadataResolver adapterMetadataResolver3;
        DeviceInfo deviceInfo;
        String str5;
        String str6;
        AppInfo appInfo;
        AdvertisingIdData advertisingIdData;
        String androidId;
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
                adapterMetadataResolver2 = (AdapterMetadataResolver) anonymousClass1.L$5;
                androidIdProvider2 = (AndroidIdProvider) anonymousClass1.L$4;
                advertisingIdProvider2 = (AdvertisingIdProvider) anonymousClass1.L$3;
                deviceInfoProvider2 = (DeviceInfoProvider) anonymousClass1.L$2;
                str4 = (String) anonymousClass1.L$1;
                str3 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                deviceInfo = (DeviceInfo) anonymousClass1.L$5;
                appInfo = (AppInfo) anonymousClass1.L$4;
                adapterMetadataResolver3 = (AdapterMetadataResolver) anonymousClass1.L$3;
                androidIdProvider2 = (AndroidIdProvider) anonymousClass1.L$2;
                String str7 = (String) anonymousClass1.L$1;
                String str8 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                str6 = str8;
                str5 = str7;
            }
            advertisingIdData = (AdvertisingIdData) obj;
            String packageName = appInfo.getPackageName();
            String os = deviceInfo.getOs();
            String osVersion = deviceInfo.getOsVersion();
            String model = deviceInfo.getModel();
            String manufacturer = deviceInfo.getManufacturer();
            String advertisingId = advertisingIdData.getAdvertisingId();
            androidId = androidIdProvider2.getAndroidId();
            if (advertisingIdData.isLimitAdTrackingEnabled()) {
                androidId = null;
            }
            return new ConfigRequest(packageName, os, osVersion, model, manufacturer, str5, str6, advertisingId, androidId, advertisingIdData.isLimitAdTrackingEnabled(), adapterMetadataResolver3.resolve());
        }
        ResultKt.throwOnFailure(obj);
        anonymousClass1.L$0 = str;
        anonymousClass1.L$1 = str2;
        anonymousClass1.L$2 = deviceInfoProvider;
        anonymousClass1.L$3 = advertisingIdProvider;
        anonymousClass1.L$4 = androidIdProvider;
        anonymousClass1.L$5 = adapterMetadataResolver;
        anonymousClass1.label = 1;
        Object appInfo2 = appInfoProvider.getAppInfo(anonymousClass1);
        if (appInfo2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        str3 = str;
        obj = appInfo2;
        androidIdProvider2 = androidIdProvider;
        str4 = str2;
        adapterMetadataResolver2 = adapterMetadataResolver;
        deviceInfoProvider2 = deviceInfoProvider;
        advertisingIdProvider2 = advertisingIdProvider;
        AppInfo appInfo3 = (AppInfo) obj;
        DeviceInfo deviceInfo2 = deviceInfoProvider2.getDeviceInfo();
        anonymousClass1.L$0 = str3;
        anonymousClass1.L$1 = str4;
        anonymousClass1.L$2 = androidIdProvider2;
        anonymousClass1.L$3 = adapterMetadataResolver2;
        anonymousClass1.L$4 = appInfo3;
        anonymousClass1.L$5 = deviceInfo2;
        anonymousClass1.label = 2;
        Object advertisingId2 = advertisingIdProvider2.getAdvertisingId(anonymousClass1);
        if (advertisingId2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        adapterMetadataResolver3 = adapterMetadataResolver2;
        deviceInfo = deviceInfo2;
        str5 = str4;
        str6 = str3;
        appInfo = appInfo3;
        obj = advertisingId2;
        advertisingIdData = (AdvertisingIdData) obj;
        String packageName2 = appInfo.getPackageName();
        String os2 = deviceInfo.getOs();
        String osVersion2 = deviceInfo.getOsVersion();
        String model2 = deviceInfo.getModel();
        String manufacturer2 = deviceInfo.getManufacturer();
        String advertisingId3 = advertisingIdData.getAdvertisingId();
        androidId = androidIdProvider2.getAndroidId();
        if (advertisingIdData.isLimitAdTrackingEnabled()) {
            androidId = null;
        }
        return new ConfigRequest(packageName2, os2, osVersion2, model2, manufacturer2, str5, str6, advertisingId3, androidId, advertisingIdData.isLimitAdTrackingEnabled(), adapterMetadataResolver3.resolve());
    }
}
