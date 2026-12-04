package com.mathsolvenow.panda.ui.detail.v9.media;

import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ImageGalleryFullscreenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository$delegate", "Lkotlin/Lazy;", "updateImageFeedback", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "originalIndex", "", "feedback", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageGalleryFullscreenViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.o
        public final Object invoke() {
            return ImageGalleryFullscreenViewModel.c();
        }
    });

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenViewModel$updateImageFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: ImageGalleryFullscreenViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenViewModel$updateImageFeedback$1", f = "ImageGalleryFullscreenViewModel.kt", i = {0}, l = {33, 41}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nImageGalleryFullscreenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageGalleryFullscreenViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/ImageGalleryFullscreenViewModel$updateImageFeedback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $feedback;
        final /* synthetic */ int $originalIndex;
        final /* synthetic */ String $questionId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$originalIndex = i;
            this.$feedback = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ImageGalleryFullscreenViewModel.this.new AnonymousClass1(this.$questionId, this.$originalIndex, this.$feedback, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) throws JSONException {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SolveyRepository repository = ImageGalleryFullscreenViewModel.this.getRepository();
            String str = this.$questionId;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = repository.getByQuestionId(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (solvedProblem == null) {
                return Unit.INSTANCE;
            }
            try {
                Result.Companion companion = Result.Companion;
                obj2 = Result.constructor-impl(new JSONArray(solvedProblem.getHtmlImages()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            JSONArray jSONArray = (JSONArray) obj2;
            if (jSONArray == null) {
                return Unit.INSTANCE;
            }
            if (this.$originalIndex >= jSONArray.length()) {
                return Unit.INSTANCE;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(this.$originalIndex);
            if (jSONObjectOptJSONObject == null) {
                return Unit.INSTANCE;
            }
            if (jSONObjectOptJSONObject.optInt("feedback", -1) != -1) {
                return Unit.INSTANCE;
            }
            jSONObjectOptJSONObject.put("feedback", this.$feedback);
            solvedProblem.setHtmlImages(jSONArray.toString());
            SolveyRepository repository2 = ImageGalleryFullscreenViewModel.this.getRepository();
            this.L$0 = null;
            this.label = 2;
            if (repository2.update(solvedProblem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final SolveyRepository c() {
        return new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SolveyRepository getRepository() {
        return (SolveyRepository) this.repository.getValue();
    }

    public final void updateImageFeedback(@NotNull String questionId, int originalIndex, int feedback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        if (StringsKt.isBlank(questionId) || originalIndex < 0) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(questionId, originalIndex, feedback, null), 2, (Object) null);
    }
}
