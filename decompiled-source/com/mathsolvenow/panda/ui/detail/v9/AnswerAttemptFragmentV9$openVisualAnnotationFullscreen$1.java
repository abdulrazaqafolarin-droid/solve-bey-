package com.mathsolvenow.panda.ui.detail.v9;

import android.content.Context;
import androidx.activity.result.ActivityResultLauncher;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationItem;
import com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationParser;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1", f = "AnswerAttemptFragmentV9.kt", i = {1}, l = {2288, 2289, 2296}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3507:1\n1#2:3508\n1761#3,3:3509\n*S KotlinDebug\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1\n*L\n2294#1:3509,3\n*E\n"})
public final class AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $initialAnnotationId;
    Object L$0;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<VisualAnnotationItem> $annotations;
        final /* synthetic */ String $annotationsJson;
        final /* synthetic */ String $imagePath;
        final /* synthetic */ String $resolvedInitialAnnotationId;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, List<VisualAnnotationItem> list, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$imagePath = str;
            this.$annotations = list;
            this.$annotationsJson = str2;
            this.$resolvedInitialAnnotationId = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$imagePath, this.$annotations, this.$annotationsJson, this.$resolvedInitialAnnotationId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive()) {
                return Unit.INSTANCE;
            }
            if (StringsKt.isBlank(this.$imagePath) || this.$annotations.isEmpty()) {
                ToastUtils.showShort(R.string.annotation_null);
                return Unit.INSTANCE;
            }
            ActivityResultLauncher activityResultLauncher = this.this$0.visualAnnotationLauncher;
            VisualAnnotationFullscreenActivity.Companion companion = VisualAnnotationFullscreenActivity.INSTANCE;
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            activityResultLauncher.launch(companion.createIntent(contextRequireContext, this.$imagePath, this.$annotationsJson, this.this$0.H0(), this.this$0.A0(), this.$resolvedInitialAnnotationId));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, String str, Continuation<? super AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$initialAnnotationId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$openVisualAnnotationFullscreen$1(this.this$0, this.$initialAnnotationId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[PHI: r12
  0x00b2: PHI (r12v22 java.lang.String) = (r12v19 java.lang.String), (r12v23 java.lang.String) binds: [B:42:0x00bc, B:38:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00af A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        SolvedProblem solvedProblem;
        AnswerAttemptEntity answerAttemptEntity;
        String visualAnnotations;
        List<VisualAnnotationItem> list;
        String id;
        VisualAnnotationItem visualAnnotationItem;
        String str;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        List<VisualAnnotationItem> list2;
        Iterator<T> it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                solvedProblem = (SolvedProblem) this.L$0;
                ResultKt.throwOnFailure(obj);
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                String strZ1 = this.this$0.Z1(solvedProblem);
                if (answerAttemptEntity != null) {
                    visualAnnotations = answerAttemptEntity.getVisualAnnotations();
                } else {
                    visualAnnotations = null;
                }
                if (visualAnnotations == null) {
                    visualAnnotations = "";
                }
                String str2 = visualAnnotations;
                list = VisualAnnotationParser.INSTANCE.parse(str2, 0);
                id = this.$initialAnnotationId;
                if (id != null) {
                    list2 = list;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        id = null;
                        break;
                    }
                    it = list2.iterator();
                    do {
                        if (!it.hasNext()) {
                            id = null;
                            break;
                        }
                    } while (!Intrinsics.areEqual(((VisualAnnotationItem) it.next()).getId(), id));
                    if (id != null) {
                        str = id;
                    } else {
                        visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(list);
                        if (visualAnnotationItem != null) {
                            id = visualAnnotationItem.getId();
                            str = id;
                        } else {
                            str = null;
                        }
                    }
                } else {
                    visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(list);
                    if (visualAnnotationItem != null) {
                        id = visualAnnotationItem.getId();
                        str = id;
                    } else {
                        str = null;
                    }
                }
                main = Dispatchers.getMain();
                anonymousClass1 = new AnonymousClass1(this.this$0, strZ1, list, str2, str, null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
        String strH0 = this.this$0.H0();
        this.label = 1;
        obj = answerAttemptV9ViewModel.getProblem(strH0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        solvedProblem = (SolvedProblem) obj;
        AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
        String strA0 = this.this$0.A0();
        this.L$0 = solvedProblem;
        this.label = 2;
        obj = answerAttemptDao.getByAnswerId(strA0, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        answerAttemptEntity = (AnswerAttemptEntity) obj;
        String strZ2 = this.this$0.Z1(solvedProblem);
        if (answerAttemptEntity != null) {
            visualAnnotations = answerAttemptEntity.getVisualAnnotations();
        } else {
            visualAnnotations = null;
        }
        if (visualAnnotations == null) {
            visualAnnotations = "";
        }
        String str3 = visualAnnotations;
        list = VisualAnnotationParser.INSTANCE.parse(str3, 0);
        id = this.$initialAnnotationId;
        if (id != null) {
            list2 = list;
            if (list2 instanceof Collection) {
                it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        id = null;
                        break;
                    }
                } while (!Intrinsics.areEqual(((VisualAnnotationItem) it.next()).getId(), id));
            } else {
                it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        id = null;
                        break;
                    }
                } while (!Intrinsics.areEqual(((VisualAnnotationItem) it.next()).getId(), id));
            }
            if (id != null) {
                str = id;
            } else {
                visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(list);
                if (visualAnnotationItem != null) {
                    id = visualAnnotationItem.getId();
                    str = id;
                } else {
                    str = null;
                }
            }
        } else {
            visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(list);
            if (visualAnnotationItem != null) {
                id = visualAnnotationItem.getId();
                str = id;
            } else {
                str = null;
            }
        }
        main = Dispatchers.getMain();
        anonymousClass1 = new AnonymousClass1(this.this$0, strZ2, list, str3, str, null);
        this.L$0 = null;
        this.label = 3;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
