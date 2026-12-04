package com.mathsolvenow.panda.ui.examprep;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refresh$nextJob$1", f = "ExamPrepHomeViewModel.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExamPrepHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHomeViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$refresh$nextJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,98:1\n774#2:99\n865#2,2:100\n1869#2,2:102\n*S KotlinDebug\n*F\n+ 1 ExamPrepHomeViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$refresh$nextJob$1\n*L\n84#1:99\n84#1:100,2\n84#1:102,2\n*E\n"})
public final class ExamPrepHomeViewModel$refresh$nextJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExamPrepViewModel $network;
    final /* synthetic */ long $request;
    int label;
    final /* synthetic */ ExamPrepHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepHomeViewModel$refresh$nextJob$1(ExamPrepViewModel examPrepViewModel, ExamPrepHomeViewModel examPrepHomeViewModel, long j, Continuation<? super ExamPrepHomeViewModel$refresh$nextJob$1> continuation) {
        super(2, continuation);
        this.$network = examPrepViewModel;
        this.this$0 = examPrepHomeViewModel;
        this.$request = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepHomeViewModel$refresh$nextJob$1(this.$network, this.this$0, this.$request, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExamPrepViewModel examPrepViewModel = this.$network;
                this.label = 1;
                obj = examPrepViewModel.catalog(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            if (this.this$0.sequence == this.$request && this.$network.validSession()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((ExamPrepCourse) obj2).getLocation() != null) {
                        arrayList.add(obj2);
                    }
                }
                ExamPrepHomeViewModel examPrepHomeViewModel = this.this$0;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    examPrepHomeViewModel.uncertainPackages.remove(((ExamPrepCourse) it.next()).getPackageId());
                }
                this.this$0.getState().setValue(new ExamPrepHomeViewModel.State(list, false, false, 4, null));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            if (this.this$0.sequence == this.$request) {
                MutableLiveData<ExamPrepHomeViewModel.State> state = this.this$0.getState();
                ExamPrepHomeViewModel.State state2 = (ExamPrepHomeViewModel.State) this.this$0.getState().getValue();
                List<ExamPrepCourse> courses = state2 != null ? state2.getCourses() : null;
                if (courses == null) {
                    courses = CollectionsKt.emptyList();
                }
                state.setValue(new ExamPrepHomeViewModel.State(courses, false, true));
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
