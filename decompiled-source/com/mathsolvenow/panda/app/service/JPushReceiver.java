package com.mathsolvenow.panda.app.service;

import android.content.Context;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.service.JPushMessageReceiver;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.task.JPushTask;
import com.mathsolvenow.panda.app.util.RemoteABTest;
import com.mathsolvenow.panda.data.model.bean.Answer;
import com.mathsolvenow.panda.data.model.bean.AnswerDeserializer;
import com.mathsolvenow.panda.data.model.bean.Extras;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.user.manager.UserManager;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushReceiver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001c\u0010\u0016\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001c\u0010\u0018\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019H\u0016J\u001c\u0010\u001a\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0005H\u0002J\u001c\u0010!\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00132\b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/app/service/JPushReceiver;", "Lcn/jpush/android/service/JPushMessageReceiver;", "<init>", "()V", "TAG", "", "pushTag", "", "getPushTag", "()I", "pushTag$delegate", "Lkotlin/Lazy;", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "Lcom/google/gson/Gson;", "onNotifyMessageArrived", "", "p0", "Landroid/content/Context;", "message", "Lcn/jpush/android/api/NotificationMessage;", "onNotifyMessageOpened", "context", "onAliasOperatorResult", "Lcn/jpush/android/api/JPushMessage;", "onTagOperatorResult", "onMessage", "customMessage", "Lcn/jpush/android/api/CustomMessage;", "extractPushProvider", "handlerMsgData", "extra", "onRegister", "registrationId", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJPushReceiver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JPushReceiver.kt\ncom/mathsolvenow/panda/app/service/JPushReceiver\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,221:1\n183#2,2:222\n*S KotlinDebug\n*F\n+ 1 JPushReceiver.kt\ncom/mathsolvenow/panda/app/service/JPushReceiver\n*L\n136#1:222,2\n*E\n"})
public final class JPushReceiver extends JPushMessageReceiver {

    @NotNull
    private static final String KEY_LAST_PRE_LOAD_AD_TIME = "key_last_pre_load_ad_time";
    private static final int LOAD_PRE_MAX_COUNT = 4;
    private static final long LOAD_PRE_WAIT_TIME = 3000;

    @NotNull
    private final String TAG = "JPush";

    /* JADX INFO: renamed from: pushTag$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pushTag = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.service.b
        public final Object invoke() {
            return Integer.valueOf(JPushReceiver.pushTag_delegate$lambda$0());
        }
    });
    private final Gson gson = new GsonBuilder().disableHtmlEscaping().registerTypeAdapter(Answer.class, new AnswerDeserializer()).create();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushReceiver$onMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: JPushReceiver.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushReceiver$onMessage$1", f = "JPushReceiver.kt", i = {0}, l = {113}, m = "invokeSuspend", n = {"it"}, s = {"L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CustomMessage $customMessage;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CustomMessage customMessage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$customMessage = customMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return JPushReceiver.this.new AnonymousClass1(this.$customMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            JPushReceiver jPushReceiver;
            String str;
            Exception e;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    LogUtils logUtils = LogUtils.INSTANCE;
                    String str2 = JPushReceiver.this.TAG;
                    CustomMessage customMessage = this.$customMessage;
                    logUtils.debugInfo(str2, "onMessage 自定义消息回调,message: " + customMessage.message + " extra: " + customMessage.extra + " ");
                    String str3 = this.$customMessage.message;
                    if (str3 != null) {
                        jPushReceiver = JPushReceiver.this;
                        try {
                            JPushMessageBean jPushMessageBean = (JPushMessageBean) jPushReceiver.gson.fromJson(str3, JPushMessageBean.class);
                            JPushMessageDispatcher jPushMessageDispatcher = JPushMessageDispatcher.INSTANCE;
                            Intrinsics.checkNotNull(jPushMessageBean);
                            this.L$0 = jPushReceiver;
                            this.L$1 = str3;
                            this.label = 1;
                            if (jPushMessageDispatcher.dispatch(jPushMessageBean, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str = str3;
                            jPushReceiver.handlerMsgData(str);
                        } catch (Exception e2) {
                            str = str3;
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                jPushReceiver = (JPushReceiver) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                }
                jPushReceiver.handlerMsgData(str);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final String extractPushProvider(CustomMessage customMessage) {
        Object next;
        Iterator it = SequencesKt.mapNotNull(SequencesKt.filterNot(CollectionsKt.asSequence(CollectionsKt.listOf(new String[]{customMessage.extra, customMessage.message})), new Function1() { // from class: com.mathsolvenow.panda.app.service.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(JPushReceiver.extractPushProvider$lambda$2((String) obj));
            }
        }), new Function1() { // from class: com.mathsolvenow.panda.app.service.d
            public final Object invoke(Object obj) {
                return JPushReceiver.extractPushProvider$lambda$4(this.a, (String) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (StringsKt.isBlank((String) next));
        String str = (String) next;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean extractPushProvider$lambda$2(String str) {
        return str == null || StringsKt.isBlank(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String extractPushProvider$lambda$4(JPushReceiver jPushReceiver, String str) {
        Object obj;
        Extras extras;
        try {
            Result.Companion companion = Result.Companion;
            JPushMessageBean jPushMessageBean = (JPushMessageBean) jPushReceiver.gson.fromJson(str, JPushMessageBean.class);
            obj = Result.constructor-impl((jPushMessageBean == null || (extras = jPushMessageBean.getExtras()) == null) ? null : extras.getPushProvider());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final int getPushTag() {
        return ((Number) this.pushTag.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlerMsgData(String extra) {
        try {
            LogUtils.INSTANCE.debugInfo(this.TAG, "处理其他信息 handlerMsgData");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onRegister$lambda$7$lambda$6(ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "result");
        LogUtils.INSTANCE.debugInfo("jpush获取到id，更新服务器id完成 result : " + apiResponse);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int pushTag_delegate$lambda$0() {
        return RemoteABTest.INSTANCE.getCurrentGroup("pushChannelMigrationV1");
    }

    public void onAliasOperatorResult(@Nullable Context p2, @Nullable JPushMessage message) {
        super.onAliasOperatorResult(p2, message);
        LogUtils.INSTANCE.debugInfo(this.TAG, "onAliasOperatorResult 别名操作回调: " + message);
    }

    public void onMessage(@NotNull Context context, @NotNull CustomMessage customMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("channel", "jpush");
        Pair pair2 = TuplesKt.to("entry", "jpush_receiver");
        Pair pair3 = TuplesKt.to("abGroup", Integer.valueOf(getPushTag()));
        Pair pair4 = TuplesKt.to("pushProvider", extractPushProvider(customMessage));
        String str = customMessage.messageId;
        if (str == null) {
            str = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Push_Message_Received, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("messageId", str)}));
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(customMessage, null), 3, (Object) null);
    }

    public void onNotifyMessageArrived(@Nullable Context p2, @Nullable NotificationMessage message) {
        super.onNotifyMessageArrived(p2, message);
        LogUtils.INSTANCE.debugInfo(this.TAG, "onNotifyMessageArrived 收到通知消息回调: " + message);
    }

    public void onNotifyMessageOpened(@Nullable Context context, @Nullable NotificationMessage message) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "onNotifyMessageOpened 点击通知消息: " + message);
        if (context != null) {
            MainActivity.INSTANCE.start(context, 0);
        }
    }

    public void onRegister(@Nullable Context context, @Nullable String registrationId) {
        UserInfo userInfoData;
        super.onRegister(context, registrationId);
        LogUtils.INSTANCE.debugInfo(this.TAG, "获取到jpush注册成功回调,id:" + registrationId + ",pushID:" + JPushInterface.getRegistrationID(App.INSTANCE.getInstance()));
        String string = Preferences.INSTANCE.getGlobal().getString(FirebaseEvent.JPUSH_TOKEN, "");
        UserManager userManager = UserManager.INSTANCE;
        if (userManager.isLoggedIn() && registrationId != null && !Intrinsics.areEqual(string, registrationId) && (userInfoData = userManager.getUserInfoData()) != null) {
            AppKt.getFlutterMethodViewModel().postUserInfo(userInfoData, registrationId, new Function1() { // from class: com.mathsolvenow.panda.app.service.e
                public final Object invoke(Object obj) {
                    return JPushReceiver.onRegister$lambda$7$lambda$6((ApiResponse) obj);
                }
            });
        }
        JPushTask.INSTANCE.uploadPushToken();
    }

    public void onTagOperatorResult(@Nullable Context p2, @Nullable JPushMessage message) {
        super.onTagOperatorResult(p2, message);
        LogUtils.INSTANCE.debugInfo(this.TAG, "onTagOperatorResult 标签操作回调，tags: " + (message != null ? message.getTags() : null));
    }
}
