package com.mathsolvenow.panda.app.task;

import android.text.TextUtils;
import cn.jiguang.api.JCoreInterface;
import cn.jpush.android.api.JPushInterface;
import com.alibaba.android.alpha.Task;
import com.blankj.utilcode.util.EncryptUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.TimeMonitorUtil;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: JPushTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/app/task/JPushTask;", "Lcom/alibaba/android/alpha/Task;", "<init>", "()V", "run", "", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JPushTask extends Task {

    @NotNull
    public static final String FCM_TOKEN_KEY = "fcm_token";
    public static int n;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String k = "JPush";

    @NotNull
    public static final String l = "saveJPushTag";

    @NotNull
    public static final String m = "utc_offset_";

    /* JADX INFO: compiled from: JPushTask.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J#\u0010\r\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/app/task/JPushTask$Companion;", "", "<init>", "()V", "", "uploadPushToken", "", BidResponsed.KEY_TOKEN, "saveFcmToken", "(Ljava/lang/String;)V", "c", "jpushToken", "fcmToken", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "JPUSH_KEY_SAVE_TAG", "Ljava/lang/String;", "getJPUSH_KEY_SAVE_TAG", "()Ljava/lang/String;", "JPUSH_UTC_TAG_START", "getJPUSH_UTC_TAG_START", "", "saveUtcTagSequence", "I", "getSaveUtcTagSequence", "()I", "setSaveUtcTagSequence", "(I)V", "TAG", "FCM_TOKEN_KEY", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void d(com.google.android.gms.tasks.Task task) {
            Intrinsics.checkNotNullParameter(task, "task");
            try {
                if (task.isSuccessful()) {
                    Companion companion = JPushTask.INSTANCE;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    companion.saveFcmToken((String) result);
                    LogUtils.INSTANCE.debugInfo(JPushTask.k, "获取 FCM 注册令牌成功");
                } else {
                    LogUtils.INSTANCE.debugInfo(JPushTask.k, "获取 FCM 注册令牌失败,错误信息：" + task.getException());
                }
                JPushTask.INSTANCE.uploadPushToken();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static final Unit f(ApiResponse apiResponse) {
            Intrinsics.checkNotNullParameter(apiResponse, "result");
            LogUtils.INSTANCE.debugInfo(JPushTask.k, "双通道推送 token 上报完成 result:" + apiResponse);
            return Unit.INSTANCE;
        }

        public final void c() {
            FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: com.mathsolvenow.panda.app.task.g
                public final void onComplete(com.google.android.gms.tasks.Task task) {
                    JPushTask.Companion.d(task);
                }
            });
        }

        public final void e(String jpushToken, String fcmToken) {
            if (jpushToken == null || jpushToken.length() == 0 || fcmToken == null || fcmToken.length() == 0) {
                return;
            }
            Preferences preferences = Preferences.INSTANCE;
            String string = preferences.getGlobal().getString("reportJPushMsg", "");
            String str = jpushToken + "_" + EncryptUtils.encryptMD5ToString(fcmToken);
            if (Intrinsics.areEqual(string, str)) {
                return;
            }
            preferences.getGlobal().putString("reportJPushMsg", str);
            FirebaseLogger.INSTANCE.logEvent("jpush_init_token", MapsKt.mapOf(TuplesKt.to("isLossFcmToken", Boolean.FALSE)));
        }

        @NotNull
        public final String getJPUSH_KEY_SAVE_TAG() {
            return JPushTask.l;
        }

        @NotNull
        public final String getJPUSH_UTC_TAG_START() {
            return JPushTask.m;
        }

        public final int getSaveUtcTagSequence() {
            return JPushTask.n;
        }

        public final void saveFcmToken(@NotNull String token) {
            Intrinsics.checkNotNullParameter(token, BidResponsed.KEY_TOKEN);
            if (StringsKt.isBlank(token)) {
                return;
            }
            Preferences.INSTANCE.getGlobal().putString(JPushTask.FCM_TOKEN_KEY, token);
        }

        public final void setSaveUtcTagSequence(int i) {
            JPushTask.n = i;
        }

        public final void uploadPushToken() {
            try {
                App.Companion companion = App.INSTANCE;
                String registrationID = JPushInterface.getRegistrationID(companion.getInstance());
                String string = Preferences.INSTANCE.getGlobal().getString(JPushTask.FCM_TOKEN_KEY, "");
                if (UserManager.INSTANCE.isLoggedIn()) {
                    if (TextUtils.isEmpty(registrationID) && TextUtils.isEmpty(string)) {
                        return;
                    }
                    companion.getFlutterMethodViewModel().uploadPushToken(registrationID, string, new Function1() { // from class: com.mathsolvenow.panda.app.task.f
                        public final Object invoke(Object obj) {
                            return JPushTask.Companion.f((ApiResponse) obj);
                        }
                    });
                    e(registrationID, string);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public Companion() {
        }
    }

    public JPushTask() {
        super("jPush");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n() {
        JPushInterface.init(KtxKt.getAppContext());
        if (AppConstantInfo.INSTANCE.isDebug()) {
            JCoreInterface.testCountryCode(KtxKt.getAppContext(), "us");
        }
        INSTANCE.c();
        return Unit.INSTANCE;
    }

    public void run() {
        TimeMonitorUtil.INSTANCE.measureTime("极光推送初始化时间", new Function0() { // from class: com.mathsolvenow.panda.app.task.e
            public final Object invoke() {
                return JPushTask.n();
            }
        });
    }
}
