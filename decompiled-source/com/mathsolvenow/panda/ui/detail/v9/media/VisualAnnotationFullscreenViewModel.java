package com.mathsolvenow.panda.ui.detail.v9.media;

import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualAnnotationFullscreenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "answerId", "", "darkMode", "language", "", "containerWidth", "initialSelectedAnnoId", "Lorg/json/JSONObject;", "buildAnnotationSolveContent", "(Ljava/lang/String;ZLjava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository$delegate", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VisualAnnotationFullscreenViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: attemptRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy attemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.d1
        public final Object invoke() {
            return VisualAnnotationFullscreenViewModel.c();
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenViewModel$buildAnnotationSolveContent$2, reason: invalid class name */
    /* JADX INFO: compiled from: VisualAnnotationFullscreenViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenViewModel$buildAnnotationSolveContent$2", f = "VisualAnnotationFullscreenViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVisualAnnotationFullscreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationFullscreenViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenViewModel$buildAnnotationSolveContent$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $containerWidth;
        final /* synthetic */ boolean $darkMode;
        final /* synthetic */ String $initialSelectedAnnoId;
        final /* synthetic */ String $language;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, String str2, int i, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
            this.$darkMode = z;
            this.$language = str2;
            this.$containerWidth = i;
            this.$initialSelectedAnnoId = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VisualAnnotationFullscreenViewModel.this.new AnonymousClass2(this.$answerId, this.$darkMode, this.$language, this.$containerWidth, this.$initialSelectedAnnoId, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0056  */
        public final Object invokeSuspend(Object obj) {
            String str;
            String solveLanguage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryD = VisualAnnotationFullscreenViewModel.this.d();
                String str2 = this.$answerId;
                this.label = 1;
                obj = answerAttemptRepositoryD.getByAnswerId(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            VisualAnnotationSolveContentBuilder visualAnnotationSolveContentBuilder = VisualAnnotationSolveContentBuilder.INSTANCE;
            String answerJsonWithReferences = answerAttemptEntity != null ? answerAttemptEntity.getAnswerJsonWithReferences() : null;
            String streamContent = answerAttemptEntity != null ? answerAttemptEntity.getStreamContent() : null;
            boolean z = this.$darkMode;
            if (answerAttemptEntity == null || (solveLanguage = answerAttemptEntity.getSolveLanguage()) == null) {
                str = this.$language;
            } else {
                String str3 = StringsKt.isBlank(solveLanguage) ? null : solveLanguage;
                if (str3 == null) {
                    str = this.$language;
                } else {
                    str = str3;
                }
            }
            return visualAnnotationSolveContentBuilder.build(answerJsonWithReferences, streamContent, z, str, this.$containerWidth, this.$initialSelectedAnnoId);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnswerAttemptRepository c() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnswerAttemptRepository d() {
        return (AnswerAttemptRepository) this.attemptRepository.getValue();
    }

    @Nullable
    public final Object buildAnnotationSolveContent(@NotNull String str, boolean z, @NotNull String str2, int i, @Nullable String str3, @NotNull Continuation<? super JSONObject> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, z, str2, i, str3, null), continuation);
    }
}
