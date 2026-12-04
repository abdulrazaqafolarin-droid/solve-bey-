package com.mathsolvenow.panda.app.task;

import android.os.Build;
import com.blankj.utilcode.util.SDCardUtils;
import com.google.firebase.crashlytics.FirebaseCrashlyticsKt;
import com.google.firebase.crashlytics.KeyValueBuilder;
import com.google.firebase.ktx.Firebase;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2Kt;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CrashParamsTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.task.CrashParamsTask$initCrashParams$1", f = "CrashParamsTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class CrashParamsTask$initCrashParams$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public CrashParamsTask$initCrashParams$1(Continuation<? super CrashParamsTask$initCrashParams$1> continuation) {
        super(2, continuation);
    }

    public static final Unit c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, KeyValueBuilder keyValueBuilder) {
        String userId;
        String str11 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(str11, "MODEL");
        keyValueBuilder.key("device_model", str11);
        String str12 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str12, "BRAND");
        keyValueBuilder.key("device_brand", str12);
        String str13 = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(str13, "MANUFACTURER");
        keyValueBuilder.key("device_manufacturer", str13);
        String str14 = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(str14, "RELEASE");
        keyValueBuilder.key("android_version", str14);
        keyValueBuilder.key("android_sdk", String.valueOf(Build.VERSION.SDK_INT));
        keyValueBuilder.key("app_version", BuildConfig.VERSION_NAME);
        keyValueBuilder.key("app_version_code", "126");
        keyValueBuilder.key(str, str2);
        keyValueBuilder.key(str3, str4);
        keyValueBuilder.key(str5, str6);
        keyValueBuilder.key(str7, str8);
        keyValueBuilder.key(str9, str10);
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        keyValueBuilder.key("device_id", userId);
        keyValueBuilder.key(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE, Preferences.INSTANCE.getGlobal().getInt(SolveyStreamDetailActivityV2Kt.GL_MAX_SIZE));
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CrashParamsTask$initCrashParams$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            Pair<String, String> deviceMemoryInfo = DeviceUtil.INSTANCE.getDeviceMemoryInfo(KtxKt.getAppContext());
            final String str = "device_total_memory";
            final String str2 = (String) deviceMemoryInfo.getFirst();
            final String str3 = "device_avail_memory";
            final String str4 = (String) deviceMemoryInfo.getSecond();
            final String str5 = "device_storage";
            long j = 1073741824;
            final String str6 = (SDCardUtils.getExternalTotalSize() / j) + "GB";
            final String str7 = "device_available_storage";
            final String str8 = (SDCardUtils.getExternalAvailableSize() / j) + "GB";
            final String str9 = "device_cpu_abi";
            String[] strArr = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
            final String strJoinToString$default = ArraysKt.joinToString$default(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            FirebaseCrashlyticsKt.setCustomKeys(com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE), new Function1() { // from class: com.mathsolvenow.panda.app.task.d
                public final Object invoke(Object obj2) {
                    return CrashParamsTask$initCrashParams$1.c(str, str2, str3, str4, str5, str6, str7, str8, str9, strJoinToString$default, (KeyValueBuilder) obj2);
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
