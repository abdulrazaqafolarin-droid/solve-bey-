package com.mathsolvenow.panda.app.service;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FacebookLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvePushHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0014\u0010\bJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/app/service/SolvePushHandler;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "message", "", "handle", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldSuppressBanner", "a", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "answerId", "g", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eventKey", "f", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;)V", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;)Z", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "solvedProblem", "", V9EventType.ContentSection.QUESTION_TYPE, "answerPosition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Ljava/lang/String;II)V", "e", "c", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolvePushHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolvePushHandler.kt\ncom/mathsolvenow/panda/app/service/SolvePushHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,263:1\n774#2:264\n865#2,2:265\n1999#2,14:267\n1869#2,2:281\n*S KotlinDebug\n*F\n+ 1 SolvePushHandler.kt\ncom/mathsolvenow/panda/app/service/SolvePushHandler\n*L\n92#1:264\n92#1:265,2\n93#1:267,14\n106#1:281,2\n*E\n"})
public final class SolvePushHandler {

    @NotNull
    public static final SolvePushHandler INSTANCE = new SolvePushHandler();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.SolvePushHandler$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolvePushHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.SolvePushHandler", f = "SolvePushHandler.kt", i = {0, 0, 1, 1, 1, 2, 3}, l = {33, 37, 39, 44}, m = "handle", n = {"this", "message", "this", "message", "shouldSuppressVisualAnnotationBanner", "message", "message"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolvePushHandler.this.handle(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(JPushMessageBean jPushMessageBean, boolean z, Continuation<? super Unit> continuation) {
        SolvePushHandler$handleVisualAnnotationMessage$1 solvePushHandler$handleVisualAnnotationMessage$1;
        if (continuation instanceof SolvePushHandler$handleVisualAnnotationMessage$1) {
            solvePushHandler$handleVisualAnnotationMessage$1 = (SolvePushHandler$handleVisualAnnotationMessage$1) continuation;
            int i = solvePushHandler$handleVisualAnnotationMessage$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                solvePushHandler$handleVisualAnnotationMessage$1.label = i - Integer.MIN_VALUE;
            } else {
                solvePushHandler$handleVisualAnnotationMessage$1 = new SolvePushHandler$handleVisualAnnotationMessage$1(this, continuation);
            }
        } else {
            solvePushHandler$handleVisualAnnotationMessage$1 = new SolvePushHandler$handleVisualAnnotationMessage$1(this, continuation);
        }
        Object objBuildVisualAnnotationBannerPayload = solvePushHandler$handleVisualAnnotationMessage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = solvePushHandler$handleVisualAnnotationMessage$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objBuildVisualAnnotationBannerPayload);
            JPushSolveDataRepository jPushSolveDataRepository = JPushSolveDataRepository.INSTANCE;
            solvePushHandler$handleVisualAnnotationMessage$1.Z$0 = z;
            solvePushHandler$handleVisualAnnotationMessage$1.label = 1;
            objBuildVisualAnnotationBannerPayload = jPushSolveDataRepository.buildVisualAnnotationBannerPayload(jPushMessageBean, solvePushHandler$handleVisualAnnotationMessage$1);
            if (objBuildVisualAnnotationBannerPayload == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = solvePushHandler$handleVisualAnnotationMessage$1.Z$0;
            ResultKt.throwOnFailure(objBuildVisualAnnotationBannerPayload);
        }
        VisualAnnotationBannerPayload visualAnnotationBannerPayload = (VisualAnnotationBannerPayload) objBuildVisualAnnotationBannerPayload;
        if (z || visualAnnotationBannerPayload == null) {
            return Unit.INSTANCE;
        }
        PushBannerPresenter.INSTANCE.showVisualAnnotationBanner(visualAnnotationBannerPayload);
        return Unit.INSTANCE;
    }

    public final boolean b(JPushMessageBean message) {
        return SetsKt.setOf(new Integer[]{Integer.valueOf(CustomMessageType.questionVideo.getValue()), Integer.valueOf(CustomMessageType.questionVideoCover.getValue()), Integer.valueOf(CustomMessageType.questionVisuals.getValue()), Integer.valueOf(CustomMessageType.answerVisualAnnotation.getValue())}).contains(Integer.valueOf(message.getExtras().getMessageType()));
    }

    public final boolean c() {
        try {
            if (Preferences.INSTANCE.getGlobal().getBoolean(FirebaseEvent.D2_Three_Solve_Success, false)) {
                return false;
            }
            CacheUtil cacheUtil = CacheUtil.INSTANCE;
            Long longOrNull = StringsKt.toLongOrNull(cacheUtil.getFirstInstallTime());
            if (longOrNull == null) {
                return false;
            }
            long jLongValue = longOrNull.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - jLongValue;
            boolean z = j <= 604800000;
            int globalUniqueQuestionCount = cacheUtil.getGlobalUniqueQuestionCount();
            boolean z2 = globalUniqueQuestionCount >= 3;
            LogUtils.INSTANCE.debugInfo("SolveyStreamDetailActivityV2", "安装时间: " + jLongValue + ", 当前时间: " + jCurrentTimeMillis + ", 时间差(天): " + (j / 8.64E7d) + ", 是否在3天内: " + z + ", 题目数量: " + globalUniqueQuestionCount + ", 是否第三题: " + z2);
            return z && z2;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("SolveyStreamDetailActivityV2", "判断用户安装时间和题目数量时发生异常: " + e.getMessage());
            return false;
        }
    }

    public final void d(JPushMessageBean message, SolvedProblem solvedProblem, String answerId, int questionType, int answerPosition) {
        if (message.getExtras().getRequestStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
            e(message, solvedProblem, answerId, questionType, answerPosition);
        } else if (message.getExtras().getRequestStatus() == SolvedProblemStatus.FAIL.getValue() || message.getExtras().getRequestStatus() == SolvedProblemStatus.REFUND.getValue()) {
            SNAnalytics.solveFailWithGPTTimeOut$default(SNAnalytics.INSTANCE, null, null, 3, null);
        }
    }

    public final void e(JPushMessageBean message, SolvedProblem solvedProblem, String answerId, int questionType, int answerPosition) {
        String questionCategory;
        String realSubject;
        String string;
        String subject;
        Boolean boolIsImageSolve;
        String string2;
        List<String> subType;
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        int sendFirstSolveState = cacheUtil.getSendFirstSolveState();
        Pair pair = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, message.getExtras().getQuestionId());
        String str = "";
        if (solvedProblem == null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
            questionCategory = "";
        }
        Pair pair2 = TuplesKt.to("questionCategory", questionCategory);
        if (solvedProblem == null || (realSubject = solvedProblem.getRealSubject()) == null) {
            realSubject = "";
        }
        Pair pair3 = TuplesKt.to("realSubject", realSubject);
        if (solvedProblem == null || (subType = solvedProblem.getSubType()) == null || (string = subType.toString()) == null) {
            string = "";
        }
        Pair pair4 = TuplesKt.to("subType", string);
        Pair pair5 = TuplesKt.to("answerId", answerId);
        if (solvedProblem == null || (subject = solvedProblem.getSubject()) == null) {
            subject = "";
        }
        Pair pair6 = TuplesKt.to("subject", subject);
        if (solvedProblem != null && (boolIsImageSolve = solvedProblem.isImageSolve()) != null && (string2 = boolIsImageSolve.toString()) != null) {
            str = string2;
        }
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("isImageSolve", str), TuplesKt.to("answerPosition", String.valueOf(answerPosition)), TuplesKt.to(V9EventType.ContentSection.QUESTION_TYPE, String.valueOf(questionType))});
        if (sendFirstSolveState == 1) {
            cacheUtil.updateSendFirstSolveState(2);
            SNAnalytics.INSTANCE.logEvent(FirebaseEvent.Solve_Success_UV, AdjustLogger.Solve_Success_UV, mapMapOf);
            FacebookLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Success_UV);
        }
        SNAnalytics sNAnalytics = SNAnalytics.INSTANCE;
        sNAnalytics.logEvent(FirebaseEvent.Solve_Success_PV, AdjustLogger.Solve_Success_PV, mapMapOf);
        FacebookLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Success_PV);
        if (c()) {
            Preferences.INSTANCE.getGlobal().putBoolean(FirebaseEvent.D2_Three_Solve_Success, true);
            sNAnalytics.logEvent(FirebaseEvent.D2_Three_Solve_Success, AdjustLogger.soleve3Day3quesion);
        }
        Long answerStartTime = Intrinsics.areEqual(solvedProblem != null ? solvedProblem.getApiVersion() : null, "v9") ? App.INSTANCE.getSolveVMV3().getAnswerStartTime(answerId) : App.INSTANCE.getAppResolveDetailViewModelV2().getAnswerStartTime(answerId);
        if (answerStartTime != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - answerStartTime.longValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapMapOf);
            linkedHashMap.put("use_time", Long.valueOf(jCurrentTimeMillis));
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_time, linkedHashMap);
            cacheUtil.removeQuestionAnswer(message.getExtras().getQuestionId());
        }
    }

    public final void f(String eventKey, JPushMessageBean message) {
        LiveEventBus.get(eventKey, JPushMessageBean.class).post(message);
    }

    public final Object g(String str, Continuation<? super Boolean> continuation) {
        return JPushSolveDataRepository.INSTANCE.shouldSuppressVisualAnnotationBanner(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0327 A[Catch: Exception -> 0x0256, TryCatch #6 {Exception -> 0x0256, blocks: (B:136:0x03db, B:114:0x0321, B:116:0x0327, B:118:0x033d, B:102:0x02a9, B:104:0x02cc, B:108:0x02d5, B:113:0x0312, B:91:0x024b, B:95:0x025c, B:97:0x0266, B:98:0x026c), top: B:175:0x024b }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0367 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x0368  */
    /* JADX WARN: Code duplicated, block: B:124:0x0380 A[Catch: Exception -> 0x03ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x03ac, blocks: (B:122:0x0372, B:124:0x0380), top: B:169:0x0372 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:182:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[LOOP:0: B:114:0x0321->B:184:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00f7: MOVE (r4 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:38:0x00f7 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x006c: MOVE (r4 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:22:0x006b */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v56, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0368 -> B:169:0x0372). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(com.mathsolvenow.panda.data.model.bean.JPushMessageBean r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 1266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.app.service.SolvePushHandler.h(com.mathsolvenow.panda.data.model.bean.JPushMessageBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc A[PHI: r12
  0x00dc: PHI (r12v7 com.mathsolvenow.panda.data.model.bean.JPushMessageBean) = 
  (r12v6 com.mathsolvenow.panda.data.model.bean.JPushMessageBean)
  (r12v8 com.mathsolvenow.panda.data.model.bean.JPushMessageBean)
 binds: [B:33:0x00bd, B:39:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Nullable
    public final Object handle(@NotNull JPushMessageBean jPushMessageBean, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SolvePushHandler solvePushHandler;
        JPushMessageBean jPushMessageBean2;
        ?? r12;
        SolvePushHandler solvePushHandler2;
        ?? r13;
        JPushMessageBean jPushMessageBean3;
        boolean z;
        PushBannerPresenter pushBannerPresenter;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objG = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            if (jPushMessageBean.getExtras().getMessageType() == CustomMessageType.answerVisualAnnotation.getValue()) {
                String answerId = jPushMessageBean.getExtras().getAnswerId();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = jPushMessageBean;
                anonymousClass1.label = 1;
                objG = g(answerId, anonymousClass1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvePushHandler = this;
            } else {
                solvePushHandler = this;
                jPushMessageBean2 = jPushMessageBean;
                r12 = 0;
            }
            anonymousClass1.L$0 = solvePushHandler;
            anonymousClass1.L$1 = jPushMessageBean2;
            anonymousClass1.I$0 = r12;
            anonymousClass1.label = 2;
            if (solvePushHandler.h(jPushMessageBean2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvePushHandler2 = solvePushHandler;
            JPushMessageBean jPushMessageBean4 = jPushMessageBean2;
            r13 = r12;
            jPushMessageBean3 = jPushMessageBean4;
            if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.answerVisualAnnotation.getValue()) {
                if (r13 != 0) {
                }
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                if (solvePushHandler2.a(jPushMessageBean3, z, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                VisualAnnotationAutoTriggerTracker.INSTANCE.consume(jPushMessageBean3.getExtras().getAnswerId());
                if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                    pushBannerPresenter = PushBannerPresenter.INSTANCE;
                    anonymousClass1.L$0 = jPushMessageBean3;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 4;
                    if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                pushBannerPresenter = PushBannerPresenter.INSTANCE;
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 4;
                if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.refreshData.getValue()) {
                PushBannerPresenter.INSTANCE.handleRefreshReason(jPushMessageBean3);
            }
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            jPushMessageBean = (JPushMessageBean) anonymousClass1.L$1;
            solvePushHandler = (SolvePushHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objG);
        } else if (i2 == 2) {
            int i3 = anonymousClass1.I$0;
            JPushMessageBean jPushMessageBean5 = (JPushMessageBean) anonymousClass1.L$1;
            solvePushHandler2 = (SolvePushHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objG);
            r13 = i3;
            jPushMessageBean3 = jPushMessageBean5;
            if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.answerVisualAnnotation.getValue()) {
                z = r13 != 0;
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                if (solvePushHandler2.a(jPushMessageBean3, z, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                VisualAnnotationAutoTriggerTracker.INSTANCE.consume(jPushMessageBean3.getExtras().getAnswerId());
                if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                    pushBannerPresenter = PushBannerPresenter.INSTANCE;
                    anonymousClass1.L$0 = jPushMessageBean3;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 4;
                    if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                pushBannerPresenter = PushBannerPresenter.INSTANCE;
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 4;
                if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i2 == 3) {
            jPushMessageBean3 = (JPushMessageBean) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objG);
            VisualAnnotationAutoTriggerTracker.INSTANCE.consume(jPushMessageBean3.getExtras().getAnswerId());
            if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                pushBannerPresenter = PushBannerPresenter.INSTANCE;
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 4;
                if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jPushMessageBean3 = (JPushMessageBean) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objG);
        }
        if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.refreshData.getValue()) {
            PushBannerPresenter.INSTANCE.handleRefreshReason(jPushMessageBean3);
        }
        return Unit.INSTANCE;
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        jPushMessageBean2 = jPushMessageBean;
        r12 = zBooleanValue;
        anonymousClass1.L$0 = solvePushHandler;
        anonymousClass1.L$1 = jPushMessageBean2;
        anonymousClass1.I$0 = r12;
        anonymousClass1.label = 2;
        if (solvePushHandler.h(jPushMessageBean2, anonymousClass1) == coroutine_suspended) {
            return coroutine_suspended;
        }
        solvePushHandler2 = solvePushHandler;
        JPushMessageBean jPushMessageBean6 = jPushMessageBean2;
        r13 = r12;
        jPushMessageBean3 = jPushMessageBean6;
        if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.answerVisualAnnotation.getValue()) {
            if (r13 != 0) {
            }
            anonymousClass1.L$0 = jPushMessageBean3;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
            if (solvePushHandler2.a(jPushMessageBean3, z, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            VisualAnnotationAutoTriggerTracker.INSTANCE.consume(jPushMessageBean3.getExtras().getAnswerId());
            if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
                pushBannerPresenter = PushBannerPresenter.INSTANCE;
                anonymousClass1.L$0 = jPushMessageBean3;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 4;
                if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.questionVideo.getValue()) {
            pushBannerPresenter = PushBannerPresenter.INSTANCE;
            anonymousClass1.L$0 = jPushMessageBean3;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 4;
            if (pushBannerPresenter.showQuestionVideoBannerIfReady(jPushMessageBean3, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (jPushMessageBean3.getExtras().getMessageType() == CustomMessageType.refreshData.getValue()) {
            PushBannerPresenter.INSTANCE.handleRefreshReason(jPushMessageBean3);
        }
        return Unit.INSTANCE;
    }
}
