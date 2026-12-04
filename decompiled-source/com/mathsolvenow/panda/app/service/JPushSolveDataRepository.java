package com.mathsolvenow.panda.app.service;

import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationItem;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationParser;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushSolveDataRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\bJ0\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0018\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\bJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\bR\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/app/service/JPushSolveDataRepository;", "", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getProblem", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "problem", "", "updateProblem", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "loadAttempts", "", V9EventType.ContentSection.QUESTION_TYPE, "attemptNo", "fromAnswerId", "createAttempt", "(Ljava/lang/String;IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerId", "status", "updateAnswerStatus", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldSuppressVisualAnnotationBanner", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "message", "Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "buildVisualAnnotationBannerPayload", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isQuestionVideoReady", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "a", "Lkotlin/Lazy;", "e", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "problemRepository", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JPushSolveDataRepository {

    @NotNull
    public static final JPushSolveDataRepository INSTANCE = new JPushSolveDataRepository();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy problemRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.service.f
        public final Object invoke() {
            return JPushSolveDataRepository.f();
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy attemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.service.g
        public final Object invoke() {
            return JPushSolveDataRepository.c();
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$buildVisualAnnotationBannerPayload$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/app/service/VisualAnnotationBannerPayload;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$buildVisualAnnotationBannerPayload$2", f = "JPushSolveDataRepository.kt", i = {0, 0, 1, 1, 1}, l = {87, 88}, m = "invokeSuspend", n = {ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "problem"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nJPushSolveDataRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JPushSolveDataRepository.kt\ncom/mathsolvenow/panda/app/service/JPushSolveDataRepository$buildVisualAnnotationBannerPayload$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VisualAnnotationBannerPayload>, Object> {
        final /* synthetic */ JPushMessageBean $message;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JPushMessageBean jPushMessageBean, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$message = jPushMessageBean;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$message, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:30:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
        public final Object invokeSuspend(Object obj) {
            String answerId;
            String str;
            SolvedProblem solvedProblem;
            String str2;
            String str3;
            AnswerAttemptEntity answerAttemptEntity;
            VisualAnnotationItem visualAnnotationItem;
            String id;
            String str4;
            String imagePath;
            String pictureKey;
            String str5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    answerId = (String) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    solvedProblem = (SolvedProblem) this.L$2;
                    String str6 = (String) this.L$1;
                    String str7 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    str2 = str6;
                    str3 = str7;
                }
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                if (answerAttemptEntity != null || CommonGenerationState.INSTANCE.fromRaw(answerAttemptEntity.getVisualAnnotationsStatus()) != CommonGenerationState.SUCCESS) {
                    return null;
                }
                visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(VisualAnnotationParser.INSTANCE.parse(answerAttemptEntity.getVisualAnnotations(), 0));
                if (visualAnnotationItem != null) {
                    id = visualAnnotationItem.getId();
                } else {
                    id = null;
                }
                if (id == null) {
                    str4 = "";
                } else {
                    str4 = id;
                }
                imagePath = solvedProblem.getImagePath();
                if (imagePath == null) {
                    pictureKey = solvedProblem.getPictureKey();
                    if (pictureKey != null || StringsKt.isBlank(pictureKey)) {
                        pictureKey = null;
                    }
                    if (pictureKey == null) {
                        str5 = "";
                    } else {
                        str5 = pictureKey;
                    }
                } else {
                    if (StringsKt.isBlank(imagePath)) {
                        imagePath = null;
                    }
                    if (imagePath == null) {
                        pictureKey = solvedProblem.getPictureKey();
                        if (pictureKey != null) {
                            pictureKey = null;
                        } else {
                            pictureKey = null;
                        }
                        if (pictureKey == null) {
                            str5 = "";
                        } else {
                            str5 = pictureKey;
                        }
                    } else {
                        str5 = imagePath;
                    }
                }
                if (!StringsKt.isBlank(str5) || StringsKt.isBlank(str4)) {
                    return null;
                }
                return new VisualAnnotationBannerPayload(str3, str2, str5, answerAttemptEntity.getVisualAnnotations(), str4);
            }
            ResultKt.throwOnFailure(obj);
            String questionId = this.$message.getExtras().getQuestionId();
            answerId = this.$message.getExtras().getAnswerId();
            SolveyRepository solveyRepositoryE = JPushSolveDataRepository.INSTANCE.e();
            this.L$0 = questionId;
            this.L$1 = answerId;
            this.label = 1;
            Object byQuestionId = solveyRepositoryE.getByQuestionId(questionId, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = questionId;
            obj = byQuestionId;
            SolvedProblem solvedProblem2 = (SolvedProblem) obj;
            if (solvedProblem2 == null) {
                return null;
            }
            AnswerAttemptRepository answerAttemptRepositoryD = JPushSolveDataRepository.INSTANCE.d();
            this.L$0 = str;
            this.L$1 = answerId;
            this.L$2 = solvedProblem2;
            this.label = 2;
            Object byAnswerId = answerAttemptRepositoryD.getByAnswerId(answerId, this);
            if (byAnswerId == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = solvedProblem2;
            str2 = answerId;
            obj = byAnswerId;
            str3 = str;
            answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null) {
                return null;
            }
            visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(VisualAnnotationParser.INSTANCE.parse(answerAttemptEntity.getVisualAnnotations(), 0));
            if (visualAnnotationItem != null) {
                id = visualAnnotationItem.getId();
            } else {
                id = null;
            }
            if (id == null) {
                str4 = "";
            } else {
                str4 = id;
            }
            imagePath = solvedProblem.getImagePath();
            if (imagePath == null) {
                pictureKey = solvedProblem.getPictureKey();
                if (pictureKey != null) {
                    pictureKey = null;
                } else {
                    pictureKey = null;
                }
                if (pictureKey == null) {
                    str5 = "";
                } else {
                    str5 = pictureKey;
                }
            } else {
                if (StringsKt.isBlank(imagePath)) {
                    imagePath = null;
                }
                if (imagePath == null) {
                    pictureKey = solvedProblem.getPictureKey();
                    if (pictureKey != null) {
                        pictureKey = null;
                    } else {
                        pictureKey = null;
                    }
                    if (pictureKey == null) {
                        str5 = "";
                    } else {
                        str5 = pictureKey;
                    }
                } else {
                    str5 = imagePath;
                }
            }
            if (StringsKt.isBlank(str5)) {
            }
            return null;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VisualAnnotationBannerPayload> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$createAttempt$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$createAttempt$2", f = "JPushSolveDataRepository.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnswerAttemptEntity>, Object> {
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $fromAnswerId;
        final /* synthetic */ String $questionId;
        final /* synthetic */ int $questionType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, int i, int i2, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$questionType = i;
            this.$attemptNo = i2;
            this.$fromAnswerId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$questionId, this.$questionType, this.$attemptNo, this.$fromAnswerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryD = JPushSolveDataRepository.INSTANCE.d();
                String str = this.$questionId;
                int i2 = this.$questionType;
                int i3 = this.$attemptNo;
                String str2 = this.$fromAnswerId;
                this.label = 1;
                obj = answerAttemptRepositoryD.createAttempt(str, i2, i3, str2, (48 & 16) != 0 ? MoreAIType.Solvely.getValue() : null, (48 & 32) != 0 ? null : null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AnswerAttemptEntity> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$getProblem$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$getProblem$2", f = "JPushSolveDataRepository.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SolvedProblem>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository solveyRepositoryE = JPushSolveDataRepository.INSTANCE.e();
                String str = this.$questionId;
                this.label = 1;
                obj = solveyRepositoryE.getByQuestionId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SolvedProblem> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$isQuestionVideoReady$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$isQuestionVideoReady$2", f = "JPushSolveDataRepository.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository solveyRepositoryE = JPushSolveDataRepository.INSTANCE.e();
                String str = this.$questionId;
                this.label = 1;
                obj = solveyRepositoryE.getByQuestionId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (solvedProblem == null) {
                return Boxing.boxBoolean(false);
            }
            return Boxing.boxBoolean(Intrinsics.areEqual(solvedProblem.getHtmlVideoStatus(), "success") && !StringsKt.isBlank(solvedProblem.getHtmlVideoUrl()));
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$loadAttempts$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$loadAttempts$2", f = "JPushSolveDataRepository.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AnswerAttemptEntity>>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryD = JPushSolveDataRepository.INSTANCE.d();
                String str = this.$questionId;
                this.label = 1;
                obj = answerAttemptRepositoryD.loadAttempts(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<AnswerAttemptEntity>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$updateAnswerStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$updateAnswerStatus$2", f = "JPushSolveDataRepository.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$status = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$answerId, this.$status, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryD = JPushSolveDataRepository.INSTANCE.d();
                String str = this.$answerId;
                int i2 = this.$status;
                this.label = 1;
                if (answerAttemptRepositoryD.updateAnswerStatus(str, i2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushSolveDataRepository$updateProblem$2, reason: invalid class name */
    /* JADX INFO: compiled from: JPushSolveDataRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushSolveDataRepository$updateProblem$2", f = "JPushSolveDataRepository.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SolvedProblem $problem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SolvedProblem solvedProblem, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$problem = solvedProblem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$problem, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository solveyRepositoryE = JPushSolveDataRepository.INSTANCE.e();
                SolvedProblem solvedProblem = this.$problem;
                this.label = 1;
                if (solveyRepositoryE.update(solvedProblem, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final AnswerAttemptRepository c() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    public static final SolveyRepository f() {
        return new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
    }

    @Nullable
    public final Object buildVisualAnnotationBannerPayload(@NotNull JPushMessageBean jPushMessageBean, @NotNull Continuation<? super VisualAnnotationBannerPayload> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(jPushMessageBean, null), continuation);
    }

    @Nullable
    public final Object createAttempt(@NotNull String str, int i, int i2, @NotNull String str2, @NotNull Continuation<? super AnswerAttemptEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, i, i2, str2, null), continuation);
    }

    public final AnswerAttemptRepository d() {
        return (AnswerAttemptRepository) attemptRepository.getValue();
    }

    public final SolveyRepository e() {
        return (SolveyRepository) problemRepository.getValue();
    }

    @Nullable
    public final Object getProblem(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object isQuestionVideoReady(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object loadAttempts(@NotNull String str, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object shouldSuppressVisualAnnotationBanner(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(VisualAnnotationAutoTriggerTracker.INSTANCE.isAutoTriggered(str));
    }

    @Nullable
    public final Object updateAnswerStatus(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, i, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateProblem(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(solvedProblem, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
