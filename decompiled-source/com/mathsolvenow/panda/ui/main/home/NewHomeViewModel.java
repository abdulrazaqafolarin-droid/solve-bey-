package com.mathsolvenow.panda.ui.main.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiServiceKt;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\t\u0018\u0000 X2\u00020\u0001:\u0002XYB\u009b\u0001\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012$\b\u0002\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018B\t\b\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u001e2\b\b\u0002\u0010$\u001a\u00020\u001e¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00132\b\b\u0002\u0010)\u001a\u00020\u001e2\b\b\u0002\u0010*\u001a\u00020\u001e¢\u0006\u0004\b+\u0010&R0\u0010\u0007\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010-R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010.R0\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00100R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00101R\u0016\u00102\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00103R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u0002080;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010J\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00103R\u0018\u0010M\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00105R\u0016\u0010N\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00103R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00050Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010U\u001a\u0010\u0012\f\u0012\n T*\u0004\u0018\u00010\u000f0\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010:R\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000f0;8\u0006¢\u0006\f\n\u0004\bV\u0010=\u001a\u0004\bW\u0010?¨\u0006Z"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "", "load", "Lkotlin/Function0;", "", "currentUid", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningCache;", "cache", "", "now", "cacheDispatcher", "Lkotlin/Function2;", "", "remove", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "deleteAnalytics", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/mathsolvenow/panda/ui/main/home/RecentLearningCache;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/jvm/functions/Function2;Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;)V", "()V", "uid", "f", "(Ljava/lang/String;)V", "record", "", "owns", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;)Z", "deleteRecord", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retainRecords", "reload", "invalidate", "(ZZ)V", "refreshAndAwait", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "force", "showLoading", ToolBar.REFRESH, "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningCache;", "Lkotlin/jvm/functions/Function2;", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "observedMutation", "J", "recordsMutation", "Ljava/lang/Long;", "successfulGeneration", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "mutableRecent", "Landroidx/lifecycle/MutableLiveData;", "Landroidx/lifecycle/LiveData;", "recent", "Landroidx/lifecycle/LiveData;", "getRecent", "()Landroidx/lifecycle/LiveData;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Filter;", "filter", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Filter;", "getFilter", "()Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Filter;", "setFilter", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning$Filter;)V", "ownerUid", "Ljava/lang/String;", "Lkotlinx/coroutines/Job;", "refreshJob", "Lkotlinx/coroutines/Job;", "generation", "lastFetchTime", "cacheLoaded", "Z", "sessionVersion", "", "pendingDeletes", "Ljava/util/Set;", "kotlin.jvm.PlatformType", "mutableRevision", "revision", "getRevision", "Companion", "RecentState", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n*L\n1#1,234:1\n2746#2,3:235\n1#3:238\n1#3:241\n72#4,2:239\n*S KotlinDebug\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel\n*L\n95#1:235,3\n117#1:241\n117#1:239,2\n*E\n"})
public final class NewHomeViewModel extends BaseViewModel {

    @NotNull
    private static final Object cacheLock = new Object();

    @NotNull
    private static final ConcurrentHashMap<String, AtomicLong> mutations = new ConcurrentHashMap<>();

    @Nullable
    private final RecentLearningCache cache;

    @NotNull
    private final CoroutineDispatcher cacheDispatcher;
    private boolean cacheLoaded;

    @NotNull
    private final Function0<String> currentUid;

    @NotNull
    private final RecentDeleteAnalytics deleteAnalytics;

    @NotNull
    private final CoroutineDispatcher dispatcher;

    @NotNull
    private RecentLearning.Filter filter;
    private volatile long generation;

    @Nullable
    private Long lastFetchTime;

    @NotNull
    private final Function1<Continuation<? super List<RecentLearning>>, Object> load;

    @NotNull
    private final MutableLiveData<RecentState> mutableRecent;

    @NotNull
    private final MutableLiveData<Long> mutableRevision;

    @NotNull
    private final Function0<Long> now;
    private long observedMutation;

    @Nullable
    private String ownerUid;

    @NotNull
    private final Set<RecentLearning> pendingDeletes;

    @NotNull
    private final LiveData<RecentState> recent;

    @Nullable
    private Long recordsMutation;

    @Nullable
    private Job refreshJob;

    @NotNull
    private final Function2<RecentLearning, Continuation<? super Unit>, Object> remove;

    @NotNull
    private final LiveData<Long> revision;
    private long sessionVersion;
    private long successfulGeneration;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$2", f = "NewHomeViewModel.kt", i = {}, l = {25}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<RecentLearning, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(RecentLearning recentLearning, Continuation<? super Unit> continuation) {
            return create(recentLearning, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecentLearning recentLearning = (RecentLearning) this.L$0;
                RecentLearningRepository recentLearningRepository = new RecentLearningRepository(FlashcardsApiServiceKt.getFlashcardsApiService());
                this.label = 1;
                if (recentLearningRepository.delete(recentLearning, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$3, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$3", f = "NewHomeViewModel.kt", i = {}, l = {29}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super List<? extends RecentLearning>>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecentLearningRepository recentLearningRepository = new RecentLearningRepository(FlashcardsApiServiceKt.getFlashcardsApiService());
                this.label = 1;
                obj = recentLearningRepository.load(this);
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

        public final Object invoke(Continuation<? super List<RecentLearning>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "", "<init>", "()V", "Loading", "Error", "Ready", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Error;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Loading;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Ready;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class RecentState {

        /* JADX INFO: compiled from: NewHomeViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Error;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Error extends RecentState {

            @NotNull
            public static final Error INSTANCE = new Error();

            public Error() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: NewHomeViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Loading;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Loading extends RecentState {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            public Loading() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: NewHomeViewModel.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Ready;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "records", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState$Ready;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getRecords", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Ready extends RecentState {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<RecentLearning> records;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ready(@NotNull List<RecentLearning> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "records");
                this.records = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ready copy$default(Ready ready, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = ready.records;
                }
                return ready.copy(list);
            }

            @NotNull
            public final List<RecentLearning> component1() {
                return this.records;
            }

            @NotNull
            public final Ready copy(@NotNull List<RecentLearning> records) {
                Intrinsics.checkNotNullParameter(records, "records");
                return new Ready(records);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ready) && Intrinsics.areEqual(this.records, ((Ready) other).records);
            }

            @NotNull
            public final List<RecentLearning> getRecords() {
                return this.records;
            }

            public int hashCode() {
                return this.records.hashCode();
            }

            @NotNull
            public String toString() {
                return "Ready(records=" + this.records + ")";
            }
        }

        public /* synthetic */ RecentState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RecentState() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$deleteRecord$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel", f = "NewHomeViewModel.kt", i = {0, 0, 0, 0, 0}, l = {82}, m = "deleteRecord", n = {"this", "record", "uid", "session", "index"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return NewHomeViewModel.this.deleteRecord(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refreshAndAwait$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel", f = "NewHomeViewModel.kt", i = {0, 0, 0, 0}, l = {144}, m = "refreshAndAwait", n = {"this", "uid", "job", "request"}, s = {"L$0", "L$1", "L$2", "J$0"})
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
            return NewHomeViewModel.this.refreshAndAwait(this);
        }
    }

    public /* synthetic */ NewHomeViewModel(Function1 function1, Function0 function0, CoroutineDispatcher coroutineDispatcher, RecentLearningCache recentLearningCache, Function0 function2, CoroutineDispatcher coroutineDispatcher2, Function2 function3, RecentDeleteAnalytics recentDeleteAnalytics, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function0, (i & 4) != 0 ? Dispatchers.getMain().getImmediate() : coroutineDispatcher, (i & 8) != 0 ? null : recentLearningCache, (i & 16) != 0 ? new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.h0
            public final Object invoke() {
                return Long.valueOf(NewHomeViewModel.d());
            }
        } : function2, (i & 32) != 0 ? Dispatchers.getIO() : coroutineDispatcher2, (i & 64) != 0 ? new AnonymousClass2(null) : function3, (i & 128) != 0 ? new RecentDeleteAnalytics(null, 1, null) : recentDeleteAnalytics);
    }

    public static final long d() {
        return System.nanoTime() / ((long) 1000000);
    }

    public static final String e() {
        String uid;
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null || (uid = currentUser.getUid()) == null) {
            return null;
        }
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isRealLoggedIn()) {
            return null;
        }
        IUserInfoProvider userInfo = userManager.getUserInfo();
        if (Intrinsics.areEqual(uid, userInfo != null ? userInfo.getUserId() : null)) {
            return uid;
        }
        return null;
    }

    public static /* synthetic */ void invalidate$default(NewHomeViewModel newHomeViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        newHomeViewModel.invalidate(z, z2);
    }

    public static /* synthetic */ void refresh$default(NewHomeViewModel newHomeViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        newHomeViewModel.refresh(z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x012d A[Catch: all -> 0x00f2, Exception -> 0x00f5, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00f2, blocks: (B:33:0x00c7, B:35:0x00d3, B:37:0x00db, B:39:0x00e1, B:41:0x00ed, B:50:0x00fe, B:54:0x011e, B:57:0x012d, B:63:0x0138, B:65:0x0144, B:67:0x014c, B:69:0x0152, B:71:0x015e, B:74:0x0166, B:76:0x0170, B:79:0x0176, B:81:0x017c, B:83:0x0183, B:100:0x01c2, B:86:0x018d, B:87:0x0191, B:89:0x0197, B:91:0x01a7, B:93:0x01ad, B:94:0x01b1, B:96:0x01b7, B:97:0x01bb, B:101:0x01dd, B:103:0x01e1, B:104:0x01e6), top: B:109:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final Object deleteRecord(@NotNull RecentLearning recentLearning, @NotNull Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        NewHomeViewModel newHomeViewModel;
        String str;
        long j;
        int iIndexOf;
        NewHomeViewModel newHomeViewModel2;
        NewHomeViewModel newHomeViewModel3;
        Boolean boolBoxBoolean;
        RecentLearning recentLearning2 = recentLearning;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass2 = (AnonymousClass1) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass2;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!recentLearning.getOwned() || !owns(recentLearning)) {
                    return Boxing.boxBoolean(false);
                }
                str = this.ownerUid;
                j = this.sessionVersion;
                Object value = this.mutableRecent.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.mathsolvenow.panda.ui.main.home.NewHomeViewModel.RecentState.Ready");
                List<RecentLearning> records = ((RecentState.Ready) value).getRecords();
                iIndexOf = records.indexOf(recentLearning2);
                this.pendingDeletes.add(recentLearning2);
                this.generation++;
                Job job = this.refreshJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.refreshJob = null;
                this.mutableRecent.setValue(new RecentState.Ready(CollectionsKt.minus(records, recentLearning2)));
                try {
                    Function2<RecentLearning, Continuation<? super Unit>, Object> function2 = this.remove;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = recentLearning2;
                    anonymousClass1.L$2 = str;
                    anonymousClass1.J$0 = j;
                    anonymousClass1.I$0 = iIndexOf;
                    anonymousClass1.label = 1;
                    if (function2.invoke(recentLearning2, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    newHomeViewModel3 = this;
                    if (!Intrinsics.areEqual(str, newHomeViewModel3.currentUid.invoke())) {
                        boolBoxBoolean = Boxing.boxBoolean(false);
                    } else {
                        boolBoxBoolean = Boxing.boxBoolean(false);
                    }
                    newHomeViewModel3.pendingDeletes.remove(recentLearning2);
                    return boolBoxBoolean;
                } catch (Exception e) {
                    e = e;
                    newHomeViewModel2 = this;
                } catch (Throwable th) {
                    th = th;
                    newHomeViewModel = this;
                    newHomeViewModel.pendingDeletes.remove(recentLearning2);
                    throw th;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = anonymousClass1.I$0;
                long j2 = anonymousClass1.J$0;
                str = (String) anonymousClass1.L$2;
                RecentLearning recentLearning3 = (RecentLearning) anonymousClass1.L$1;
                NewHomeViewModel newHomeViewModel4 = (NewHomeViewModel) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    iIndexOf = i3;
                    recentLearning2 = recentLearning3;
                    j = j2;
                    newHomeViewModel3 = newHomeViewModel4;
                    try {
                        if (!Intrinsics.areEqual(str, newHomeViewModel3.currentUid.invoke()) && Intrinsics.areEqual(str, newHomeViewModel3.ownerUid) && j == newHomeViewModel3.sessionVersion) {
                            long j3 = newHomeViewModel3.observedMutation;
                            AtomicLong atomicLong = mutations.get(str);
                            if (j3 != (atomicLong != null ? atomicLong.get() : 0L)) {
                                boolBoxBoolean = Boxing.boxBoolean(false);
                            } else {
                                RecentDeleteAnalytics.result$default(newHomeViewModel3.deleteAnalytics, recentLearning2, true, null, 4, null);
                                newHomeViewModel3.pendingDeletes.remove(recentLearning2);
                                newHomeViewModel3.invalidate(true, recentLearning2.getKind() == RecentLearning.Kind.EXAM_PREP);
                                boolBoxBoolean = Boxing.boxBoolean(true);
                            }
                        } else {
                            boolBoxBoolean = Boxing.boxBoolean(false);
                        }
                        newHomeViewModel3.pendingDeletes.remove(recentLearning2);
                        return boolBoxBoolean;
                    } catch (Exception e2) {
                        e = e2;
                        newHomeViewModel2 = newHomeViewModel3;
                    }
                } catch (Exception e3) {
                    e = e3;
                    iIndexOf = i3;
                    recentLearning2 = recentLearning3;
                    j = j2;
                    newHomeViewModel2 = newHomeViewModel4;
                } catch (Throwable th2) {
                    th = th2;
                    recentLearning2 = recentLearning3;
                    newHomeViewModel = newHomeViewModel4;
                    newHomeViewModel.pendingDeletes.remove(recentLearning2);
                    throw th;
                }
            }
            if (Intrinsics.areEqual(str, newHomeViewModel2.currentUid.invoke()) && Intrinsics.areEqual(str, newHomeViewModel2.ownerUid) && j == newHomeViewModel2.sessionVersion) {
                long j4 = newHomeViewModel2.observedMutation;
                AtomicLong atomicLong2 = mutations.get(str);
                if (j4 == (atomicLong2 != null ? atomicLong2.get() : 0L)) {
                    Object value2 = newHomeViewModel2.mutableRecent.getValue();
                    RecentState.Ready ready = value2 instanceof RecentState.Ready ? (RecentState.Ready) value2 : null;
                    List<RecentLearning> records2 = ready != null ? ready.getRecords() : null;
                    if (records2 != null) {
                        List<RecentLearning> list = records2;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    RecentLearning recentLearning4 = (RecentLearning) it.next();
                                    if (recentLearning4.getKind() == recentLearning2.getKind()) {
                                        String epId = recentLearning4.getEpId();
                                        if (epId == null) {
                                            epId = recentLearning4.getId();
                                        }
                                        String epId2 = recentLearning2.getEpId();
                                        if (epId2 == null) {
                                            epId2 = recentLearning2.getId();
                                        }
                                        if (Intrinsics.areEqual(epId, epId2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        MutableLiveData<RecentState> mutableLiveData = newHomeViewModel2.mutableRecent;
                        List mutableList = CollectionsKt.toMutableList(records2);
                        mutableList.add(RangesKt.coerceAtMost(iIndexOf, mutableList.size()), recentLearning2);
                        mutableLiveData.setValue(new RecentState.Ready(mutableList));
                        break;
                    }
                    if (!(e instanceof CancellationException)) {
                        newHomeViewModel2.deleteAnalytics.result(recentLearning2, false, e);
                    }
                }
            }
            throw e;
        } catch (Throwable th3) {
            th = th3;
            newHomeViewModel = anonymousClass1;
        }
    }

    public final void f(String uid) {
        Object obj;
        RecentLearningCache recentLearningCache = this.cache;
        if (recentLearningCache != null) {
            try {
                Result.Companion companion = Result.Companion;
                synchronized (cacheLock) {
                    recentLearningCache.clear(uid);
                }
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Result.box-impl(obj);
        }
    }

    @NotNull
    public final RecentLearning.Filter getFilter() {
        return this.filter;
    }

    @NotNull
    public final LiveData<RecentState> getRecent() {
        return this.recent;
    }

    @NotNull
    public final LiveData<Long> getRevision() {
        return this.revision;
    }

    public final void invalidate(boolean retainRecords, boolean reload) {
        AtomicLong atomicLongPutIfAbsent;
        if (!retainRecords) {
            this.sessionVersion++;
        }
        MutableLiveData<Long> mutableLiveData = this.mutableRevision;
        Long l = (Long) mutableLiveData.getValue();
        mutableLiveData.setValue(Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        this.generation++;
        Job job = this.refreshJob;
        this.refreshJob = null;
        this.lastFetchTime = null;
        this.cacheLoaded = true;
        String str = (String) this.currentUid.invoke();
        if (str != null) {
            ConcurrentHashMap<String, AtomicLong> concurrentHashMap = mutations;
            AtomicLong atomicLong = concurrentHashMap.get(str);
            if (atomicLong == null && (atomicLongPutIfAbsent = concurrentHashMap.putIfAbsent(str, (atomicLong = new AtomicLong()))) != null) {
                atomicLong = atomicLongPutIfAbsent;
            }
            long jIncrementAndGet = atomicLong.incrementAndGet();
            this.observedMutation = jIncrementAndGet;
            if (retainRecords) {
                Long l2 = this.recordsMutation;
                long j = jIncrementAndGet - 1;
                if (l2 != null && l2.longValue() == j) {
                    this.recordsMutation = Long.valueOf(this.observedMutation);
                }
            }
            f(str);
        }
        if (!retainRecords) {
            this.recordsMutation = null;
            this.mutableRecent.setValue(RecentState.Loading.INSTANCE);
        }
        if (reload) {
            refresh$default(this, false, !retainRecords, 1, null);
        }
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final boolean owns(@NotNull RecentLearning record) {
        List<RecentLearning> records;
        Intrinsics.checkNotNullParameter(record, "record");
        String str = this.ownerUid;
        if (str != null && Intrinsics.areEqual(str, this.currentUid.invoke())) {
            Long l = this.recordsMutation;
            long j = this.observedMutation;
            if (l != null && l.longValue() == j) {
                long j2 = this.observedMutation;
                AtomicLong atomicLong = mutations.get(this.ownerUid);
                if (j2 == (atomicLong != null ? atomicLong.get() : 0L)) {
                    Object value = this.mutableRecent.getValue();
                    RecentState.Ready ready = value instanceof RecentState.Ready ? (RecentState.Ready) value : null;
                    if (ready != null && (records = ready.getRecords()) != null && records.contains(record)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    public final void refresh(boolean force, boolean showLoading) {
        Job job;
        long jLongValue;
        Long l;
        String str = (String) this.currentUid.invoke();
        if (!Intrinsics.areEqual(str, this.ownerUid) || str == null) {
            this.sessionVersion++;
            this.generation++;
            job = this.refreshJob;
            this.refreshJob = null;
            String str2 = this.ownerUid;
            if (str2 != null) {
                f(str2);
            }
            this.ownerUid = str;
            if (str == null) {
                jLongValue = 0;
            } else {
                AtomicLong atomicLong = mutations.get(str);
                Long lValueOf = atomicLong != null ? Long.valueOf(atomicLong.get()) : null;
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = 0;
                }
            }
            this.observedMutation = jLongValue;
            this.lastFetchTime = null;
            this.cacheLoaded = false;
            this.recordsMutation = null;
            this.pendingDeletes.clear();
            this.filter = RecentLearning.Filter.ALL;
            this.mutableRecent.setValue(new RecentState.Ready(CollectionsKt.emptyList()));
        } else {
            job = null;
        }
        if (str == null) {
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                return;
            }
            return;
        }
        AtomicLong atomicLong2 = mutations.get(str);
        long j = atomicLong2 != null ? atomicLong2.get() : 0L;
        if (j != this.observedMutation) {
            this.sessionVersion++;
            this.observedMutation = j;
            this.generation++;
            job = this.refreshJob;
            this.refreshJob = null;
            this.lastFetchTime = null;
            this.cacheLoaded = true;
            MutableLiveData<Long> mutableLiveData = this.mutableRevision;
            Long l2 = (Long) mutableLiveData.getValue();
            mutableLiveData.setValue(Long.valueOf((l2 != null ? l2.longValue() : 0L) + 1));
        }
        Job job2 = job;
        Job job3 = this.refreshJob;
        if (job3 == null || !job3.isActive()) {
            if (!force && (l = this.lastFetchTime) != null) {
                long jLongValue2 = ((Number) this.now.invoke()).longValue() - l.longValue();
                if (0 <= jLongValue2 && jLongValue2 < 10000) {
                    return;
                }
            }
            this.generation++;
            long j2 = this.generation;
            long j3 = this.observedMutation;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object value = this.mutableRecent.getValue();
            objectRef.element = value instanceof RecentState.Ready ? (RecentState.Ready) value : null;
            if (showLoading && this.recordsMutation == null) {
                this.mutableRecent.setValue(RecentState.Loading.INSTANCE);
            }
            Job jobLaunch = BuildersKt.launch(ViewModelKt.getViewModelScope(this), this.dispatcher, CoroutineStart.LAZY, new NewHomeViewModel$refresh$nextJob$1(this, j2, str, j3, objectRef, null));
            this.refreshJob = jobLaunch;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            jobLaunch.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:30:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0070 -> B:26:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object refreshAndAwait(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.mathsolvenow.panda.ui.main.home.NewHomeViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refreshAndAwait$1 r0 = (com.mathsolvenow.panda.ui.main.home.NewHomeViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refreshAndAwait$1 r0 = new com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refreshAndAwait$1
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
            java.lang.Object r2 = r0.L$2
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            java.lang.Object r7 = r0.L$1
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$0
            com.mathsolvenow.panda.ui.main.home.NewHomeViewModel r8 = (com.mathsolvenow.panda.ui.main.home.NewHomeViewModel) r8
            kotlin.ResultKt.throwOnFailure(r10)
            goto L73
        L38:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L40:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.functions.Function0<java.lang.String> r10 = r9.currentUid
            java.lang.Object r10 = r10.invoke()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L52
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r10
        L52:
            r9.refresh(r4, r3)
            r8 = r9
            r7 = r10
        L57:
            kotlinx.coroutines.Job r2 = r8.refreshJob
            if (r2 != 0) goto L60
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r10
        L60:
            long r5 = r8.generation
            r0.L$0 = r8
            r0.L$1 = r7
            r0.L$2 = r2
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r10 = r2.join(r0)
            if (r10 != r1) goto L73
            return r1
        L73:
            kotlinx.coroutines.Job r10 = r8.refreshJob
            if (r2 != r10) goto L57
            boolean r10 = r2.isCancelled()
            if (r10 != 0) goto Laf
            long r0 = r8.successfulGeneration
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r10 != 0) goto Laf
            java.lang.String r10 = r8.ownerUid
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r7)
            if (r10 == 0) goto Laf
            kotlin.jvm.functions.Function0<java.lang.String> r10 = r8.currentUid
            java.lang.Object r10 = r10.invoke()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r10 == 0) goto Laf
            long r0 = r8.observedMutation
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.atomic.AtomicLong> r10 = com.mathsolvenow.panda.ui.main.home.NewHomeViewModel.mutations
            java.lang.Object r10 = r10.get(r7)
            java.util.concurrent.atomic.AtomicLong r10 = (java.util.concurrent.atomic.AtomicLong) r10
            if (r10 == 0) goto La8
            long r5 = r10.get()
            goto Laa
        La8:
            r5 = 0
        Laa:
            int r10 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r10 != 0) goto Laf
            r3 = r4
        Laf:
            java.lang.Boolean r10 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel.refreshAndAwait(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setFilter(@NotNull RecentLearning.Filter filter) {
        Intrinsics.checkNotNullParameter(filter, "<set-?>");
        this.filter = filter;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NewHomeViewModel(@NotNull Function1<? super Continuation<? super List<RecentLearning>>, ? extends Object> function1, @NotNull Function0<String> function0, @NotNull CoroutineDispatcher coroutineDispatcher, @Nullable RecentLearningCache recentLearningCache, @NotNull Function0<Long> function2, @NotNull CoroutineDispatcher coroutineDispatcher2, @NotNull Function2<? super RecentLearning, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull RecentDeleteAnalytics recentDeleteAnalytics) {
        Intrinsics.checkNotNullParameter(function1, "load");
        Intrinsics.checkNotNullParameter(function0, "currentUid");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(function2, "now");
        Intrinsics.checkNotNullParameter(coroutineDispatcher2, "cacheDispatcher");
        Intrinsics.checkNotNullParameter(function3, "remove");
        Intrinsics.checkNotNullParameter(recentDeleteAnalytics, "deleteAnalytics");
        this.load = function1;
        this.currentUid = function0;
        this.dispatcher = coroutineDispatcher;
        this.cache = recentLearningCache;
        this.now = function2;
        this.cacheDispatcher = coroutineDispatcher2;
        this.remove = function3;
        this.deleteAnalytics = recentDeleteAnalytics;
        this.successfulGeneration = -1L;
        MutableLiveData<RecentState> mutableLiveData = new MutableLiveData<>(new RecentState.Ready(CollectionsKt.emptyList()));
        this.mutableRecent = mutableLiveData;
        this.recent = mutableLiveData;
        this.filter = RecentLearning.Filter.ALL;
        this.pendingDeletes = new LinkedHashSet();
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>(0L);
        this.mutableRevision = mutableLiveData2;
        this.revision = mutableLiveData2;
    }

    public NewHomeViewModel() {
        this(new AnonymousClass3(null), new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.g0
            public final Object invoke() {
                return NewHomeViewModel.e();
            }
        }, null, new LocalRecentLearningCache(), null, null, null, null, 244, null);
    }
}
