package com.mathsolvenow.panda.app.service;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.task.JPushTask;
import com.mathsolvenow.panda.app.util.RemoteABTest;
import com.mathsolvenow.panda.data.model.bean.Answer;
import com.mathsolvenow.panda.data.model.bean.AnswerDeserializer;
import com.mathsolvenow.panda.data.model.bean.Extras;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FirebaseFCMService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/app/service/FirebaseFCMService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "", BidResponsed.KEY_TOKEN, "", "onNewToken", "(Ljava/lang/String;)V", "Lcom/google/firebase/messaging/RemoteMessage;", "message", "onMessageReceived", "(Lcom/google/firebase/messaging/RemoteMessage;)V", "onDeletedMessages", "onDestroy", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "TAG", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/Gson;", "gson", "", "c", "Lkotlin/Lazy;", "e", "()I", "pushTag", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FirebaseFCMService extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "FirebaseFCMService";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Gson gson = new GsonBuilder().disableHtmlEscaping().registerTypeAdapter(Answer.class, new AnswerDeserializer()).create();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy pushTag = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.service.a
        public final Object invoke() {
            return Integer.valueOf(FirebaseFCMService.f());
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.FirebaseFCMService$onMessageReceived$1, reason: invalid class name */
    /* JADX INFO: compiled from: FirebaseFCMService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.FirebaseFCMService$onMessageReceived$1", f = "FirebaseFCMService.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$content = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FirebaseFCMService.this.new AnonymousClass1(this.$content, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    FirebaseFCMService firebaseFCMService = FirebaseFCMService.this;
                    String str = this.$content;
                    Result.Companion companion = Result.Companion;
                    JPushMessageBean jPushMessageBean = (JPushMessageBean) firebaseFCMService.gson.fromJson(str, JPushMessageBean.class);
                    JPushMessageDispatcher jPushMessageDispatcher = JPushMessageDispatcher.INSTANCE;
                    Intrinsics.checkNotNull(jPushMessageBean);
                    this.label = 1;
                    if (jPushMessageDispatcher.dispatch(jPushMessageBean, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            FirebaseFCMService firebaseFCMService2 = FirebaseFCMService.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                LogUtils.INSTANCE.debugInfo(firebaseFCMService2.TAG, "FCM 消息解析失败:" + th2.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final int f() {
        return RemoteABTest.INSTANCE.getCurrentGroup("pushChannelMigrationV1");
    }

    public final String d(String content) {
        Object obj;
        Extras extras;
        try {
            Result.Companion companion = Result.Companion;
            JPushMessageBean jPushMessageBean = (JPushMessageBean) this.gson.fromJson(content, JPushMessageBean.class);
            String pushProvider = (jPushMessageBean == null || (extras = jPushMessageBean.getExtras()) == null) ? null : extras.getPushProvider();
            if (pushProvider == null) {
                pushProvider = "";
            }
            obj = Result.constructor-impl(pushProvider);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (String) (Result.isFailure-impl(obj) ? "" : obj);
    }

    public final int e() {
        return ((Number) this.pushTag.getValue()).intValue();
    }

    public void onDeletedMessages() {
        super.onDeletedMessages();
        LogUtils.INSTANCE.debugInfo(this.TAG, "onDeletedMessages 调用");
    }

    public void onDestroy() {
        super/*com.google.firebase.messaging.EnhancedIntentService*/.onDestroy();
        LogUtils.INSTANCE.debugInfo(this.TAG, "onDestroy 调用");
    }

    public void onMessageReceived(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.onMessageReceived(message);
        LogUtils.INSTANCE.debugInfo(this.TAG, "FCM onMessageReceived 收到消息:" + message.getData());
        String str = (String) message.getData().get("content");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Pair pair = TuplesKt.to("channel", "fcm");
        Pair pair2 = TuplesKt.to("entry", "firebase_fcm_service");
        Pair pair3 = TuplesKt.to("abGroup", Integer.valueOf(e()));
        Pair pair4 = TuplesKt.to("pushProvider", d(str));
        String messageId = message.getMessageId();
        if (messageId == null) {
            messageId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.Push_Message_Received, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("messageId", messageId)}));
        if (str == null) {
            return;
        }
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(str, null), 3, (Object) null);
    }

    public void onNewToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, BidResponsed.KEY_TOKEN);
        super.onNewToken(token);
        JPushTask.Companion companion = JPushTask.INSTANCE;
        companion.saveFcmToken(token);
        companion.uploadPushToken();
        LogUtils.INSTANCE.debugInfo(this.TAG, "onNewToken 调用");
    }
}
