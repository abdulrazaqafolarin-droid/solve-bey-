package com.mathsolvenow.panda.ui.studyset;

import android.graphics.Bitmap;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetCreationActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity$previewPdf$1", f = "StudySetCreationActivity.kt", i = {}, l = {535}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetCreationActivity$previewPdf$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudySetPdfDocument $document;
    final /* synthetic */ int $index;
    int label;
    final /* synthetic */ StudySetCreationActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationActivity$previewPdf$1(StudySetPdfDocument studySetPdfDocument, int i, StudySetCreationActivity studySetCreationActivity, Continuation<? super StudySetCreationActivity$previewPdf$1> continuation) {
        super(2, continuation);
        this.$document = studySetPdfDocument;
        this.$index = i;
        this.this$0 = studySetCreationActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationActivity$previewPdf$1(this.$document, this.$index, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StudySetPdfDocument studySetPdfDocument = this.$document;
                int i2 = this.$index;
                int i3 = this.this$0.getResources().getDisplayMetrics().widthPixels;
                this.label = 1;
                obj = studySetPdfDocument.render(i2, i3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.m0().pdfLargeImage.setImageBitmap((Bitmap) obj);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            ToastUtils.showShort(R.string.ss_create_error);
            this.this$0.h0();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
