package com.mathsolvenow.panda.ui.examprep;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.callback.livedata.event.EventLiveData;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00015B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010$\u001a\u00020!2\u001c\u0010%\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0'\u0012\u0006\u0012\u0004\u0018\u00010(0&2\u001c\u0010)\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0'\u0012\u0006\u0012\u0004\u0018\u00010(0&¢\u0006\u0002\u0010*J\u0016\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0086@¢\u0006\u0002\u0010.J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0018\u00103\u001a\u00020!2\u0006\u0010,\u001a\u00020-2\b\b\u0002\u00104\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0006\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u001a0\u001a0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "state", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;", "kotlin.jvm.PlatformType", "getState", "()Landroidx/lifecycle/MutableLiveData;", "subject", "", "getSubject", "()Ljava/lang/String;", "setSubject", "(Ljava/lang/String;)V", "sequence", "", "job", "Lkotlinx/coroutines/Job;", "uncertainPackages", "", "pullRefreshJob", "mutableRefreshing", "", "refreshing", "Landroidx/lifecycle/LiveData;", "getRefreshing", "()Landroidx/lifecycle/LiveData;", "refreshFailed", "Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "", "getRefreshFailed", "()Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "refreshAll", "recent", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "catalog", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "refreshAndAwait", "network", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "courseRoute", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "course", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", ToolBar.REFRESH, "force", "State", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepHomeViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class ExamPrepHomeViewModel extends BaseViewModel {

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @Nullable
    private Job job;

    @NotNull
    private final MutableLiveData<Boolean> mutableRefreshing;

    @Nullable
    private Job pullRefreshJob;

    @NotNull
    private final EventLiveData<Unit> refreshFailed;

    @NotNull
    private final LiveData<Boolean> refreshing;
    private long sequence;

    @NotNull
    private final MutableLiveData<State> state;

    @NotNull
    private String subject;

    @NotNull
    private final Set<String> uncertainPackages;

    /* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ4\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;", "", "", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", "courses", "", "loading", "failed", "<init>", "(Ljava/util/List;ZZ)V", "component1", "()Ljava/util/List;", "component2", "()Z", "component3", "copy", "(Ljava/util/List;ZZ)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHomeViewModel$State;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getCourses", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getLoading", "c", "getFailed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ExamPrepCourse> courses;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean loading;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean failed;

        public State() {
            this(null, false, false, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, List list, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = state.courses;
            }
            if ((i & 2) != 0) {
                z = state.loading;
            }
            if ((i & 4) != 0) {
                z2 = state.failed;
            }
            return state.copy(list, z, z2);
        }

        @NotNull
        public final List<ExamPrepCourse> component1() {
            return this.courses;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getFailed() {
            return this.failed;
        }

        @NotNull
        public final State copy(@NotNull List<ExamPrepCourse> courses, boolean loading, boolean failed) {
            Intrinsics.checkNotNullParameter(courses, "courses");
            return new State(courses, loading, failed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.courses, state.courses) && this.loading == state.loading && this.failed == state.failed;
        }

        @NotNull
        public final List<ExamPrepCourse> getCourses() {
            return this.courses;
        }

        public final boolean getFailed() {
            return this.failed;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public int hashCode() {
            return (((this.courses.hashCode() * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.failed);
        }

        @NotNull
        public String toString() {
            return "State(courses=" + this.courses + ", loading=" + this.loading + ", failed=" + this.failed + ")";
        }

        public State(@NotNull List<ExamPrepCourse> list, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(list, "courses");
            this.courses = list;
            this.loading = z;
            this.failed = z2;
        }

        public /* synthetic */ State(List list, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAll$1", f = "ExamPrepHomeViewModel.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $catalog;
        final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $recent;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAll$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAll$1$1", f = "ExamPrepHomeViewModel.kt", i = {0, 1}, l = {39, 40}, m = "invokeSuspend", n = {"catalogResult", "recentSucceeded"}, s = {"L$0", "Z$0"})
        public static final class C00441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $catalog;
            final /* synthetic */ Function1<Continuation<? super Boolean>, Object> $recent;
            private /* synthetic */ Object L$0;
            boolean Z$0;
            int label;
            final /* synthetic */ ExamPrepHomeViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00441(ExamPrepHomeViewModel examPrepHomeViewModel, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super C00441> continuation) {
                super(2, continuation);
                this.this$0 = examPrepHomeViewModel;
                this.$recent = function1;
                this.$catalog = function2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00441 c00441 = new C00441(this.this$0, this.$recent, this.$catalog, continuation);
                c00441.L$0 = obj;
                return c00441;
            }

            /* JADX WARN: Code duplicated, block: B:21:0x0075  */
            public final Object invokeSuspend(Object obj) {
                Deferred deferred;
                boolean z;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        deferred = (Deferred) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    if (z || !zBooleanValue) {
                        this.this$0.getRefreshFailed().setValue(Unit.INSTANCE);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                Deferred deferredAsync$default = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ExamPrepHomeViewModel$refreshAll$1$1$recentResult$1(this.$recent, null), 3, (Object) null);
                Deferred deferredAsync$default2 = BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new ExamPrepHomeViewModel$refreshAll$1$1$catalogResult$1(this.$catalog, null), 3, (Object) null);
                this.L$0 = deferredAsync$default2;
                this.label = 1;
                Object objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deferred = deferredAsync$default2;
                obj = objAwait;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                this.L$0 = null;
                this.Z$0 = zBooleanValue2;
                this.label = 2;
                Object objAwait2 = deferred.await(this);
                if (objAwait2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = zBooleanValue2;
                obj = objAwait2;
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                if (z) {
                    this.this$0.getRefreshFailed().setValue(Unit.INSTANCE);
                } else {
                    this.this$0.getRefreshFailed().setValue(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Function1<? super Continuation<? super Boolean>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$recent = function1;
            this.$catalog = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepHomeViewModel.this.new AnonymousClass1(this.$recent, this.$catalog, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            C00441 c00441 = new C00441(ExamPrepHomeViewModel.this, this.$recent, this.$catalog, null);
                            this.label = 1;
                            if (CoroutineScopeKt.coroutineScope(c00441, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (CancellationException e) {
                        throw e;
                    }
                } catch (Exception unused) {
                    ExamPrepHomeViewModel.this.getRefreshFailed().setValue(Unit.INSTANCE);
                }
                ExamPrepHomeViewModel.this.mutableRefreshing.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                ExamPrepHomeViewModel.this.mutableRefreshing.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAndAwait$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepHomeViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel", f = "ExamPrepHomeViewModel.kt", i = {0, 0, 0, 0}, l = {59}, m = "refreshAndAwait", n = {"this", "network", "currentJob", "request"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExamPrepHomeViewModel.this.refreshAndAwait(null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExamPrepHomeViewModel() {
        CoroutineDispatcher coroutineDispatcher = null;
        this(coroutineDispatcher, 1, coroutineDispatcher);
    }

    public static /* synthetic */ void refresh$default(ExamPrepHomeViewModel examPrepHomeViewModel, ExamPrepViewModel examPrepViewModel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        examPrepHomeViewModel.refresh(examPrepViewModel, z);
    }

    @NotNull
    public final ExamPrepRoute courseRoute(@NotNull ExamPrepCourse course) {
        Intrinsics.checkNotNullParameter(course, "course");
        ExamPrepRoute examPrepRouteRoute = course.route();
        if (course.getLocation() == null) {
            return !this.uncertainPackages.add(course.getPackageId()) ? ExamPrepRoute.copy$default(examPrepRouteRoute, null, MapsKt.plus(examPrepRouteRoute.getParameters(), TuplesKt.to("recheckOwnership", "1")), 1, null) : examPrepRouteRoute;
        }
        this.uncertainPackages.remove(course.getPackageId());
        return examPrepRouteRoute;
    }

    @NotNull
    public final EventLiveData<Unit> getRefreshFailed() {
        return this.refreshFailed;
    }

    @NotNull
    public final LiveData<Boolean> getRefreshing() {
        return this.refreshing;
    }

    @NotNull
    public final MutableLiveData<State> getState() {
        return this.state;
    }

    @NotNull
    public final String getSubject() {
        return this.subject;
    }

    public final void refresh(@NotNull ExamPrepViewModel network, boolean force) {
        Job job;
        Intrinsics.checkNotNullParameter(network, "network");
        if (force || (job = this.job) == null || !job.isActive()) {
            long j = this.sequence + 1;
            this.sequence = j;
            Job job2 = this.job;
            MutableLiveData<State> mutableLiveData = this.state;
            State state = (State) mutableLiveData.getValue();
            List<ExamPrepCourse> courses = state != null ? state.getCourses() : null;
            if (courses == null) {
                courses = CollectionsKt.emptyList();
            }
            mutableLiveData.setValue(new State(courses, false, false, 6, null));
            Job jobLaunch = BuildersKt.launch(ViewModelKt.getViewModelScope(this), this.dispatcher, CoroutineStart.LAZY, new ExamPrepHomeViewModel$refresh$nextJob$1(network, this, j, null));
            this.job = jobLaunch;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            jobLaunch.start();
        }
    }

    public final void refreshAll(@NotNull Function1<? super Continuation<? super Boolean>, ? extends Object> recent, @NotNull Function1<? super Continuation<? super Boolean>, ? extends Object> catalog) {
        Intrinsics.checkNotNullParameter(recent, "recent");
        Intrinsics.checkNotNullParameter(catalog, "catalog");
        Job job = this.pullRefreshJob;
        if (job == null || !job.isActive()) {
            this.mutableRefreshing.setValue(Boolean.TRUE);
            this.pullRefreshJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.dispatcher, (CoroutineStart) null, new AnonymousClass1(recent, catalog, null), 2, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0065 -> B:23:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object refreshAndAwait(@org.jetbrains.annotations.NotNull com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAndAwait$1 r0 = (com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAndAwait$1 r0 = new com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$refreshAndAwait$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 != r4) goto L38
            long r5 = r0.J$0
            java.lang.Object r9 = r0.L$2
            kotlinx.coroutines.Job r9 = (kotlinx.coroutines.Job) r9
            java.lang.Object r2 = r0.L$1
            com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel r2 = (com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel) r2
            java.lang.Object r7 = r0.L$0
            com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel r7 = (com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 2
            r2 = 0
            refresh$default(r8, r9, r3, r10, r2)
            r7 = r8
        L49:
            kotlinx.coroutines.Job r10 = r7.job
            if (r10 != 0) goto L52
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L52:
            long r5 = r7.sequence
            r0.L$0 = r7
            r0.L$1 = r9
            r0.L$2 = r10
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r2 = r10.join(r0)
            if (r2 != r1) goto L65
            return r1
        L65:
            r2 = r9
            r9 = r10
        L67:
            kotlinx.coroutines.Job r10 = r7.job
            if (r9 != r10) goto L99
            boolean r9 = r9.isCancelled()
            if (r9 != 0) goto L94
            long r9 = r7.sequence
            int r9 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r9 != 0) goto L94
            boolean r9 = r2.validSession()
            if (r9 == 0) goto L94
            androidx.lifecycle.MutableLiveData<com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$State> r9 = r7.state
            java.lang.Object r9 = r9.getValue()
            com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel$State r9 = (com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel.State) r9
            if (r9 == 0) goto L94
            boolean r10 = r9.getLoading()
            if (r10 != 0) goto L94
            boolean r9 = r9.getFailed()
            if (r9 != 0) goto L94
            r3 = r4
        L94:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r9
        L99:
            r9 = r2
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.examprep.ExamPrepHomeViewModel.refreshAndAwait(com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setSubject(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subject = str;
    }

    public ExamPrepHomeViewModel(@NotNull CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        this.dispatcher = coroutineDispatcher;
        this.state = new MutableLiveData<>(new State(null, false, false, 7, null));
        this.subject = "all";
        this.uncertainPackages = new LinkedHashSet();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(Boolean.FALSE);
        this.mutableRefreshing = mutableLiveData;
        this.refreshing = mutableLiveData;
        this.refreshFailed = new EventLiveData<>();
    }

    public /* synthetic */ ExamPrepHomeViewModel(CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dispatchers.getMain().getImmediate() : coroutineDispatcher);
    }
}
