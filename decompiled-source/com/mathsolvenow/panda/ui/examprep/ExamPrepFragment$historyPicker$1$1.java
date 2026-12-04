package com.mathsolvenow.panda.ui.examprep;

import android.content.Intent;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.mathsolvenow.panda.ui.main.history.HistorySelectionActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$historyPicker$1$1", f = "ExamPrepFragment.kt", i = {}, l = {673}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExamPrepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$historyPicker$1$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,661:1\n84#2,2:662\n154#2,5:664\n161#2:673\n87#2:674\n1#3:669\n1740#4,3:670\n*S KotlinDebug\n*F\n+ 1 ExamPrepFragment.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepFragment$historyPicker$1$1\n*L\n102#1:662,2\n102#1:664,5\n102#1:673\n102#1:674\n110#1:670,3\n*E\n"})
public final class ExamPrepFragment$historyPicker$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ExamPrepFragment.HistorySelectionRequest $request;
    final /* synthetic */ ActivityResult $result;
    int label;
    final /* synthetic */ ExamPrepFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepFragment$historyPicker$1$1(ExamPrepFragment examPrepFragment, ExamPrepFragment.HistorySelectionRequest historySelectionRequest, ActivityResult activityResult, Continuation<? super ExamPrepFragment$historyPicker$1$1> continuation) {
        super(2, continuation);
        this.this$0 = examPrepFragment;
        this.$request = historySelectionRequest;
        this.$result = activityResult;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepFragment$historyPicker$1$1(this.this$0, this.$request, this.$result, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX WARN: Code duplicated, block: B:40:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[RETURN] */
    public final Object invokeSuspend(Object obj) throws LifecycleDestroyedException {
        Function0<Unit> function0;
        ArrayList<String> stringArrayListExtra;
        List listDistinct;
        Intent data;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.this$0.getViewLifecycleOwner().getLifecycle();
            final ExamPrepFragment examPrepFragment = this.this$0;
            final ExamPrepFragment.HistorySelectionRequest historySelectionRequest = this.$request;
            final ActivityResult activityResult = this.$result;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
            if (zIsDispatchNeeded) {
                function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$historyPicker$1$1$invokeSuspend$$inlined$withResumed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
                    public final Unit invoke() {
                        ArrayList<String> stringArrayListExtra2;
                        List listDistinct2;
                        Intent data2;
                        if (Intrinsics.areEqual(examPrepFragment.historySelection, historySelectionRequest)) {
                            JsonElement jsonTree = null;
                            examPrepFragment.historySelection = null;
                            if (Intrinsics.areEqual(examPrepFragment.nonce, historySelectionRequest.getDocument())) {
                                WebView webViewI = examPrepFragment.I();
                                if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, historySelectionRequest.getPage()) && examPrepFragment.G().validSession() && Intrinsics.areEqual(examPrepFragment.G().getUid(), historySelectionRequest.getUid())) {
                                    if (activityResult.getResultCode() != -1) {
                                        stringArrayListExtra2 = null;
                                    } else {
                                        Intent data3 = activityResult.getData();
                                        if (!Intrinsics.areEqual(data3 != null ? data3.getStringExtra(HistorySelectionActivity.EXTRA_UID) : null, historySelectionRequest.getUid()) || (data2 = activityResult.getData()) == null) {
                                            stringArrayListExtra2 = null;
                                        } else {
                                            stringArrayListExtra2 = data2.getStringArrayListExtra(HistorySelectionActivity.EXTRA_QUESTION_IDS);
                                        }
                                    }
                                    if (stringArrayListExtra2 != null) {
                                        int size = stringArrayListExtra2.size();
                                        if (1 > size || size >= 21) {
                                            stringArrayListExtra2 = null;
                                            break;
                                        }
                                        if (!stringArrayListExtra2.isEmpty()) {
                                            for (String str : stringArrayListExtra2) {
                                                Intrinsics.checkNotNull(str);
                                                if (StringsKt.isBlank(str) || str.length() > 200) {
                                                    stringArrayListExtra2 = null;
                                                    break;
                                                }
                                            }
                                        }
                                        if (stringArrayListExtra2 != null && (listDistinct2 = CollectionsKt.distinct(stringArrayListExtra2)) != null) {
                                            jsonTree = new Gson().toJsonTree(listDistinct2);
                                        }
                                    }
                                    ExamPrepFragment.V(examPrepFragment, historySelectionRequest.getId(), jsonTree, null, 4, null);
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    if (Intrinsics.areEqual(examPrepFragment.historySelection, historySelectionRequest)) {
                        JsonElement jsonTree = null;
                        examPrepFragment.historySelection = null;
                        if (Intrinsics.areEqual(examPrepFragment.nonce, historySelectionRequest.getDocument())) {
                            WebView webViewI = examPrepFragment.I();
                            if (Intrinsics.areEqual(webViewI != null ? webViewI.getUrl() : null, historySelectionRequest.getPage()) && examPrepFragment.G().validSession() && Intrinsics.areEqual(examPrepFragment.G().getUid(), historySelectionRequest.getUid())) {
                                if (activityResult.getResultCode() != -1) {
                                    stringArrayListExtra = null;
                                } else {
                                    Intent data2 = activityResult.getData();
                                    if (!Intrinsics.areEqual(data2 != null ? data2.getStringExtra(HistorySelectionActivity.EXTRA_UID) : null, historySelectionRequest.getUid()) || (data = activityResult.getData()) == null) {
                                        stringArrayListExtra = null;
                                    } else {
                                        stringArrayListExtra = data.getStringArrayListExtra(HistorySelectionActivity.EXTRA_QUESTION_IDS);
                                    }
                                }
                                if (stringArrayListExtra != null) {
                                    int size = stringArrayListExtra.size();
                                    if (1 > size || size >= 21) {
                                        stringArrayListExtra = null;
                                        break;
                                    }
                                    if (!stringArrayListExtra.isEmpty()) {
                                        for (String str : stringArrayListExtra) {
                                            Intrinsics.checkNotNull(str);
                                            if (StringsKt.isBlank(str) || str.length() > 200) {
                                                stringArrayListExtra = null;
                                                break;
                                            }
                                        }
                                    }
                                    if (stringArrayListExtra != null && (listDistinct = CollectionsKt.distinct(stringArrayListExtra)) != null) {
                                        jsonTree = new Gson().toJsonTree(listDistinct);
                                    }
                                }
                                ExamPrepFragment.V(examPrepFragment, historySelectionRequest.getId(), jsonTree, null, 4, null);
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepFragment$historyPicker$1$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x0098  */
                        public final Unit invoke() {
                            ArrayList<String> stringArrayListExtra2;
                            List listDistinct2;
                            Intent data3;
                            if (Intrinsics.areEqual(examPrepFragment.historySelection, historySelectionRequest)) {
                                JsonElement jsonTree2 = null;
                                examPrepFragment.historySelection = null;
                                if (Intrinsics.areEqual(examPrepFragment.nonce, historySelectionRequest.getDocument())) {
                                    WebView webViewI2 = examPrepFragment.I();
                                    if (Intrinsics.areEqual(webViewI2 != null ? webViewI2.getUrl() : null, historySelectionRequest.getPage()) && examPrepFragment.G().validSession() && Intrinsics.areEqual(examPrepFragment.G().getUid(), historySelectionRequest.getUid())) {
                                        if (activityResult.getResultCode() != -1) {
                                            stringArrayListExtra2 = null;
                                        } else {
                                            Intent data4 = activityResult.getData();
                                            if (!Intrinsics.areEqual(data4 != null ? data4.getStringExtra(HistorySelectionActivity.EXTRA_UID) : null, historySelectionRequest.getUid()) || (data3 = activityResult.getData()) == null) {
                                                stringArrayListExtra2 = null;
                                            } else {
                                                stringArrayListExtra2 = data3.getStringArrayListExtra(HistorySelectionActivity.EXTRA_QUESTION_IDS);
                                            }
                                        }
                                        if (stringArrayListExtra2 != null) {
                                            int size2 = stringArrayListExtra2.size();
                                            if (1 > size2 || size2 >= 21) {
                                                stringArrayListExtra2 = null;
                                                break;
                                            }
                                            if (!stringArrayListExtra2.isEmpty()) {
                                                for (String str2 : stringArrayListExtra2) {
                                                    Intrinsics.checkNotNull(str2);
                                                    if (StringsKt.isBlank(str2) || str2.length() > 200) {
                                                        stringArrayListExtra2 = null;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (stringArrayListExtra2 != null && (listDistinct2 = CollectionsKt.distinct(stringArrayListExtra2)) != null) {
                                                jsonTree2 = new Gson().toJsonTree(listDistinct2);
                                            }
                                        }
                                        ExamPrepFragment.V(examPrepFragment, historySelectionRequest.getId(), jsonTree2, null, 4, null);
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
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
