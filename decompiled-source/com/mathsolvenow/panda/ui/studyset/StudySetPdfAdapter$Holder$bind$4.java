package com.mathsolvenow.panda.ui.studyset;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.mathsolvenow.panda.R;
import java.util.concurrent.CancellationException;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetPdfAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetPdfAdapter$Holder$bind$4", f = "StudySetPdfAdapter.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetPdfAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder$bind$4\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,96:1\n256#2,2:97\n256#2,2:99\n*S KotlinDebug\n*F\n+ 1 StudySetPdfAdapter.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetPdfAdapter$Holder$bind$4\n*L\n82#1:97,2\n85#1:99,2\n*E\n"})
public final class StudySetPdfAdapter$Holder$bind$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ StudySetPdfDocument $source;
    int label;
    final /* synthetic */ StudySetPdfAdapter.Holder this$0;
    final /* synthetic */ StudySetPdfAdapter this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetPdfAdapter$Holder$bind$4(StudySetPdfDocument studySetPdfDocument, int i, StudySetPdfAdapter.Holder holder, StudySetPdfAdapter studySetPdfAdapter, Continuation<? super StudySetPdfAdapter$Holder$bind$4> continuation) {
        super(2, continuation);
        this.$source = studySetPdfDocument;
        this.$index = i;
        this.this$0 = holder;
        this.this$1 = studySetPdfAdapter;
    }

    public static final void c(StudySetPdfAdapter.Holder holder, int i, View view) {
        holder.bind(i);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetPdfAdapter$Holder$bind$4(this.$source, this.$index, this.this$0, this.this$1, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StudySetPdfDocument studySetPdfDocument = this.$source;
                int i2 = this.$index;
                int i3 = (int) (100 * this.this$0.binding.getRoot().getResources().getDisplayMetrics().density);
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
            Bitmap bitmap = (Bitmap) obj;
            if (this.this$1.com.mathsolvenow.panda.ui.vip.VipBuySheet.DOCUMENT_KEY java.lang.String != this.$source) {
                return Unit.INSTANCE;
            }
            put(Boxing.boxInt(this.$index), bitmap);
            this.this$0.binding.image.setImageBitmap(bitmap);
            ProgressBar progressBar = this.this$0.binding.loading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
            progressBar.setVisibility(8);
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            ProgressBar progressBar2 = this.this$0.binding.loading;
            Intrinsics.checkNotNullExpressionValue(progressBar2, "loading");
            progressBar2.setVisibility(8);
            this.this$0.binding.number.setText(R.string.try_again);
            LinearLayout root = this.this$0.binding.getRoot();
            final StudySetPdfAdapter.Holder holder = this.this$0;
            final int i4 = this.$index;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.w1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudySetPdfAdapter$Holder$bind$4.c(holder, i4, view);
                }
            });
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
