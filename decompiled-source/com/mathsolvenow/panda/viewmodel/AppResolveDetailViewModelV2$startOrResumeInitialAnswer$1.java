package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1", f = "AppResolveDetailViewModelV2.kt", i = {2, 3}, l = {604, 608, 611, 615}, m = "invokeSuspend", n = {"problem", "attempt0"}, s = {"L$3", "L$3"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1#2:1716\n*E\n"})
public final class AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $curAnswerAIType;
    final /* synthetic */ boolean $isReenter;
    final /* synthetic */ String $questionId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, String str2, boolean z, Continuation<? super AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV2;
        this.$questionId = str;
        this.$curAnswerAIType = str2;
        this.$isReenter = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1 appResolveDetailViewModelV2$startOrResumeInitialAnswer$1 = new AppResolveDetailViewModelV2$startOrResumeInitialAnswer$1(this.this$0, this.$questionId, this.$curAnswerAIType, this.$isReenter, continuation);
        appResolveDetailViewModelV2$startOrResumeInitialAnswer$1.L$0 = obj;
        return appResolveDetailViewModelV2$startOrResumeInitialAnswer$1;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:9:0x0028, B:59:0x0142, B:60:0x0149, B:16:0x004a, B:42:0x00f6, B:44:0x00fe, B:47:0x0105, B:51:0x0114, B:52:0x011b, B:54:0x012b, B:19:0x0065, B:36:0x00db, B:38:0x00df, B:22:0x007d, B:29:0x00b1, B:31:0x00b5, B:33:0x00bb, B:25:0x0092), top: B:72:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x012b A[Catch: all -> 0x002d, TryCatch #0 {all -> 0x002d, blocks: (B:9:0x0028, B:59:0x0142, B:60:0x0149, B:16:0x004a, B:42:0x00f6, B:44:0x00fe, B:47:0x0105, B:51:0x0114, B:52:0x011b, B:54:0x012b, B:19:0x0065, B:36:0x00db, B:38:0x00df, B:22:0x007d, B:29:0x00b1, B:31:0x00b5, B:33:0x00bb, B:25:0x0092), top: B:72:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:56:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x013c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        Throwable th;
        Object byQuestionId;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        boolean z;
        String str;
        String str2;
        SolvedProblem solvedProblem;
        Object byQuestionId2;
        Object objEnsureAttemptZeroExists;
        boolean z2;
        String str3;
        SolvedProblem solvedProblem2;
        AnswerAttemptEntity answerAttemptEntity;
        String streamContent;
        AnswerAttemptEntity answerAttemptEntity2;
        String str4;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    z = this.Z$0;
                    str2 = (String) this.L$2;
                    str = (String) this.L$1;
                    appResolveDetailViewModelV3 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    byQuestionId = obj;
                } else {
                    if (i == 2) {
                        z = this.Z$0;
                        String str5 = (String) this.L$2;
                        String str6 = (String) this.L$1;
                        AppResolveDetailViewModelV2 appResolveDetailViewModelV5 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        appResolveDetailViewModelV3 = appResolveDetailViewModelV5;
                        str = str6;
                        str2 = str5;
                        byQuestionId2 = obj;
                        solvedProblem = (SolvedProblem) byQuestionId2;
                        this.L$0 = appResolveDetailViewModelV3;
                        this.L$1 = str;
                        this.L$2 = str2;
                        this.L$3 = solvedProblem;
                        this.Z$0 = z;
                        this.label = 3;
                        objEnsureAttemptZeroExists = appResolveDetailViewModelV3.ensureAttemptZeroExists(str, "", str2, this);
                        if (objEnsureAttemptZeroExists == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        SolvedProblem solvedProblem3 = solvedProblem;
                        z2 = z;
                        str3 = str2;
                        solvedProblem2 = solvedProblem3;
                        answerAttemptEntity = (AnswerAttemptEntity) objEnsureAttemptZeroExists;
                        streamContent = answerAttemptEntity.getStreamContent();
                        if (streamContent == null) {
                        }
                        if (z2) {
                            this.L$0 = appResolveDetailViewModelV3;
                            this.L$1 = str;
                            this.L$2 = str3;
                            this.L$3 = answerAttemptEntity;
                            this.label = 4;
                            if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            answerAttemptEntity2 = answerAttemptEntity;
                            str4 = str;
                            appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                        }
                        appResolveDetailViewModelV3.L(str, answerAttemptEntity.getAnswerId(), str3);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        appResolveDetailViewModelV2 = this.this$0;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.printStackTrace();
                            String message = th.getMessage();
                            appResolveDetailViewModelV2.K(message != null ? message : "");
                        }
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        boolean z3 = this.Z$0;
                        SolvedProblem solvedProblem4 = (SolvedProblem) this.L$3;
                        String str7 = (String) this.L$2;
                        String str8 = (String) this.L$1;
                        AppResolveDetailViewModelV2 appResolveDetailViewModelV6 = (AppResolveDetailViewModelV2) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        appResolveDetailViewModelV3 = appResolveDetailViewModelV6;
                        str = str8;
                        solvedProblem2 = solvedProblem4;
                        objEnsureAttemptZeroExists = obj;
                        z2 = z3;
                        str3 = str7;
                        answerAttemptEntity = (AnswerAttemptEntity) objEnsureAttemptZeroExists;
                        streamContent = answerAttemptEntity.getStreamContent();
                        if (streamContent == null && streamContent.length() != 0 && answerAttemptEntity.getStatus() == SolvedProblemStatus.SUCCESS.getValue()) {
                            if (solvedProblem2 != null) {
                                appResolveDetailViewModelV3.getSolvedProblem().postValue(solvedProblem2);
                            }
                            AppResolveDetailViewModelV2.ensureActiveAttemptStarted$default(appResolveDetailViewModelV3, str, true, null, Boxing.boxBoolean(true), 4, null);
                        } else {
                            if (z2) {
                                this.L$0 = appResolveDetailViewModelV3;
                                this.L$1 = str;
                                this.L$2 = str3;
                                this.L$3 = answerAttemptEntity;
                                this.label = 4;
                                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                answerAttemptEntity2 = answerAttemptEntity;
                                str4 = str;
                                appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                            }
                            appResolveDetailViewModelV3.L(str, answerAttemptEntity.getAnswerId(), str3);
                        }
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        appResolveDetailViewModelV2 = this.this$0;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.printStackTrace();
                            String message2 = th.getMessage();
                            appResolveDetailViewModelV2.K(message2 != null ? message2 : "");
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    answerAttemptEntity2 = (AnswerAttemptEntity) this.L$3;
                    str3 = (String) this.L$2;
                    str4 = (String) this.L$1;
                    appResolveDetailViewModelV4 = (AppResolveDetailViewModelV2) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                str = str4;
                appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                answerAttemptEntity = answerAttemptEntity2;
                appResolveDetailViewModelV3.L(str, answerAttemptEntity.getAnswerId(), str3);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
                appResolveDetailViewModelV2 = this.this$0;
                th = Result.exceptionOrNull-impl(obj2);
                if (th != null) {
                    th.printStackTrace();
                    String message3 = th.getMessage();
                    appResolveDetailViewModelV2.K(message3 != null ? message3 : "");
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AppResolveDetailViewModelV2 appResolveDetailViewModelV7 = this.this$0;
            String str9 = this.$questionId;
            String str10 = this.$curAnswerAIType;
            boolean z4 = this.$isReenter;
            Result.Companion companion = Result.Companion;
            SolveyRepository solveyRepositoryS = appResolveDetailViewModelV7.s();
            this.L$0 = appResolveDetailViewModelV7;
            this.L$1 = str9;
            this.L$2 = str10;
            this.Z$0 = z4;
            this.label = 1;
            byQuestionId = solveyRepositoryS.getByQuestionId(str9, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            appResolveDetailViewModelV3 = appResolveDetailViewModelV7;
            z = z4;
            str = str9;
            str2 = str10;
            SolvedProblem solvedProblem5 = (SolvedProblem) byQuestionId;
            if (solvedProblem5 != null || appResolveDetailViewModelV3.getQuestionScan() == null) {
                solvedProblem = solvedProblem5;
            } else {
                appResolveDetailViewModelV3.I(String.valueOf(System.currentTimeMillis()));
                SolveyRepository solveyRepositoryS2 = appResolveDetailViewModelV3.s();
                this.L$0 = appResolveDetailViewModelV3;
                this.L$1 = str;
                this.L$2 = str2;
                this.Z$0 = z;
                this.label = 2;
                byQuestionId2 = solveyRepositoryS2.getByQuestionId(str, this);
                if (byQuestionId2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                solvedProblem = (SolvedProblem) byQuestionId2;
            }
            this.L$0 = appResolveDetailViewModelV3;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = solvedProblem;
            this.Z$0 = z;
            this.label = 3;
            objEnsureAttemptZeroExists = appResolveDetailViewModelV3.ensureAttemptZeroExists(str, "", str2, this);
            if (objEnsureAttemptZeroExists == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem6 = solvedProblem;
            z2 = z;
            str3 = str2;
            solvedProblem2 = solvedProblem6;
            answerAttemptEntity = (AnswerAttemptEntity) objEnsureAttemptZeroExists;
            streamContent = answerAttemptEntity.getStreamContent();
            if (streamContent == null) {
            }
            if (z2) {
                this.L$0 = appResolveDetailViewModelV3;
                this.L$1 = str;
                this.L$2 = str3;
                this.L$3 = answerAttemptEntity;
                this.label = 4;
                if (appResolveDetailViewModelV3.P(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerAttemptEntity2 = answerAttemptEntity;
                str4 = str;
                appResolveDetailViewModelV4 = appResolveDetailViewModelV3;
                str = str4;
                appResolveDetailViewModelV3 = appResolveDetailViewModelV4;
                answerAttemptEntity = answerAttemptEntity2;
            }
            appResolveDetailViewModelV3.L(str, answerAttemptEntity.getAnswerId(), str3);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            appResolveDetailViewModelV2 = this.this$0;
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                th.printStackTrace();
                String message4 = th.getMessage();
                appResolveDetailViewModelV2.K(message4 != null ? message4 : "");
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
