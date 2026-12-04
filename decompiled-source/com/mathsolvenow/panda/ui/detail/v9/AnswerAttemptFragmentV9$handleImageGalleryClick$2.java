package com.mathsolvenow.panda.ui.detail.v9;

import android.content.Context;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryFullscreenActivity;
import com.mathsolvenow.panda.ui.detail.v9.media.ImageGalleryItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$handleImageGalleryClick$2", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2168, 2175}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAnswerAttemptFragmentV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$handleImageGalleryClick$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3507:1\n360#2,7:3508\n360#2,7:3516\n1#3:3515\n*S KotlinDebug\n*F\n+ 1 AnswerAttemptFragmentV9.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptFragmentV9$handleImageGalleryClick$2\n*L\n2170#1:3508,7\n2172#1:3516,7\n*E\n"})
public final class AnswerAttemptFragmentV9$handleImageGalleryClick$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$handleImageGalleryClick$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$handleImageGalleryClick$2$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ImageGalleryItem> $images;
        final /* synthetic */ Integer $openIndex;
        int label;
        final /* synthetic */ AnswerAttemptFragmentV9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Integer num, List<ImageGalleryItem> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = answerAttemptFragmentV9;
            this.$openIndex = num;
            this.$images = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$openIndex, this.$images, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.isActive() || this.$openIndex == null || this.$images.isEmpty()) {
                return Unit.INSTANCE;
            }
            ImageGalleryFullscreenActivity.Companion companion = ImageGalleryFullscreenActivity.INSTANCE;
            Context contextRequireContext = this.this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            companion.start(contextRequireContext, this.$images, this.$openIndex.intValue(), this.this$0.H0(), this.this$0.A0());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$handleImageGalleryClick$2(AnswerAttemptFragmentV9 answerAttemptFragmentV9, int i, String str, Continuation<? super AnswerAttemptFragmentV9$handleImageGalleryClick$2> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
        this.$index = i;
        this.$url = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$handleImageGalleryClick$2(this.this$0, this.$index, this.$url, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        int i;
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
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
        SolvedProblem solvedProblem = (SolvedProblem) obj;
        AnswerAttemptFragmentV9 answerAttemptFragmentV9 = this.this$0;
        String htmlImages = solvedProblem != null ? solvedProblem.getHtmlImages() : null;
        if (htmlImages == null) {
            htmlImages = "";
        }
        List listD1 = answerAttemptFragmentV9.D1(htmlImages);
        int i3 = this.$index;
        Iterator it = listD1.iterator();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i5 = -1;
                break;
            }
            if (((ImageGalleryItem) it.next()).getOriginalIndex() == i3) {
                break;
            }
            i5++;
        }
        Integer numBoxInt = Boxing.boxInt(i5);
        if (numBoxInt.intValue() < 0) {
            numBoxInt = null;
        }
        if (numBoxInt == null) {
            String str = this.$url;
            Iterator it2 = listD1.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((ImageGalleryItem) it2.next()).getImageUrl(), str)) {
                    i = i4;
                    break;
                }
                i4++;
            }
            numBoxInt = Boxing.boxInt(i);
            if (numBoxInt.intValue() < 0) {
                numBoxInt = null;
            }
            if (numBoxInt == null && ((iIntValue = (numBoxInt = Boxing.boxInt(this.$index)).intValue()) < 0 || iIntValue >= listD1.size())) {
                numBoxInt = null;
            }
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, numBoxInt, listD1, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
