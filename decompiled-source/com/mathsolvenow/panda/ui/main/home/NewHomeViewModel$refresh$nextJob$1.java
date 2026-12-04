package com.mathsolvenow.panda.ui.main.home;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NewHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refresh$nextJob$1", f = "NewHomeViewModel.kt", i = {}, l = {195, 206, 215}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNewHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$refresh$nextJob$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,234:1\n827#2:235\n855#2:236\n1761#2,3:237\n856#2:240\n*S KotlinDebug\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$refresh$nextJob$1\n*L\n206#1:235\n206#1:236\n206#1:237,3\n206#1:240\n*E\n"})
public final class NewHomeViewModel$refresh$nextJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<NewHomeViewModel.RecentState.Ready> $previous;
    final /* synthetic */ long $request;
    final /* synthetic */ long $snapshotVersion;
    final /* synthetic */ String $uid;
    int label;
    final /* synthetic */ NewHomeViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refresh$nextJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refresh$nextJob$1$1", f = "NewHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nNewHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$refresh$nextJob$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ List<RecentLearning> $records;
        final /* synthetic */ long $request;
        final /* synthetic */ long $snapshotVersion;
        final /* synthetic */ String $uid;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ NewHomeViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, NewHomeViewModel newHomeViewModel, String str, long j2, List<RecentLearning> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$request = j;
            this.this$0 = newHomeViewModel;
            this.$uid = str;
            this.$snapshotVersion = j2;
            this.$records = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$request, this.this$0, this.$uid, this.$snapshotVersion, this.$records, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long j = this.$request;
            NewHomeViewModel newHomeViewModel = this.this$0;
            String str = this.$uid;
            long j2 = this.$snapshotVersion;
            List<RecentLearning> list = this.$records;
            try {
                Result.Companion companion = Result.Companion;
                synchronized (NewHomeViewModel.cacheLock) {
                    try {
                        if (j == newHomeViewModel.generation && Intrinsics.areEqual(str, newHomeViewModel.currentUid.invoke())) {
                            AtomicLong atomicLong = (AtomicLong) NewHomeViewModel.mutations.get(str);
                            if (j2 == (atomicLong != null ? atomicLong.get() : 0L)) {
                                newHomeViewModel.cache.write(str, list);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            return Result.box-impl(obj2);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHomeViewModel$refresh$nextJob$1(NewHomeViewModel newHomeViewModel, long j, String str, long j2, Ref.ObjectRef<NewHomeViewModel.RecentState.Ready> objectRef, Continuation<? super NewHomeViewModel$refresh$nextJob$1> continuation) {
        super(2, continuation);
        this.this$0 = newHomeViewModel;
        this.$request = j;
        this.$uid = str;
        this.$snapshotVersion = j2;
        this.$previous = objectRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewHomeViewModel$refresh$nextJob$1(this.this$0, this.$request, this.$uid, this.$snapshotVersion, this.$previous, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0118 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0108 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x011e A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0143 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0165 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x016f A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6 A[Catch: CancellationException -> 0x001a, Exception -> 0x01c4, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x001a, Exception -> 0x01c4, blocks: (B:7:0x0015, B:13:0x0025, B:42:0x00d0, B:43:0x00dd, B:45:0x00e3, B:47:0x00f4, B:64:0x0133, B:50:0x00fe, B:51:0x0102, B:53:0x0108, B:55:0x0118, B:57:0x011e, B:58:0x0122, B:60:0x0128, B:61:0x012c, B:65:0x0137, B:67:0x0143, B:69:0x0155, B:71:0x0165, B:75:0x016f, B:77:0x01a6, B:14:0x002c, B:24:0x0063, B:26:0x0071, B:28:0x0083, B:30:0x0093, B:36:0x00a0, B:39:0x00c1, B:37:0x00be, B:17:0x0035, B:19:0x003d, B:21:0x0045), top: B:99:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objWithContext;
        Object objInvoke;
        NewHomeViewModel newHomeViewModel;
        ArrayList arrayList;
        long j;
        AtomicLong atomicLong;
        long j2;
        CoroutineDispatcher coroutineDispatcher;
        AnonymousClass1 anonymousClass1;
        RecentLearning recentLearning;
        Set set;
        Iterator it;
        RecentLearning recentLearning2;
        String epId;
        String epId2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objWithContext = obj;
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                    newHomeViewModel = this.this$0;
                    arrayList = new ArrayList();
                    for (Object obj2 : (Iterable) objInvoke) {
                        recentLearning = (RecentLearning) obj2;
                        set = newHomeViewModel.pendingDeletes;
                        if ((set instanceof Collection) || !set.isEmpty()) {
                            it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    recentLearning2 = (RecentLearning) it.next();
                                    if (recentLearning2.getKind() == recentLearning.getKind()) {
                                        epId = recentLearning2.getEpId();
                                        if (epId == null) {
                                            epId = recentLearning2.getId();
                                        }
                                        epId2 = recentLearning.getEpId();
                                        if (epId2 == null) {
                                            epId2 = recentLearning.getId();
                                        }
                                        if (Intrinsics.areEqual(epId, epId2)) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        arrayList.add(obj2);
                        break;
                    }
                    if (this.$request == this.this$0.generation && Intrinsics.areEqual(this.$uid, this.this$0.currentUid.invoke())) {
                        j = this.$snapshotVersion;
                        atomicLong = (AtomicLong) NewHomeViewModel.mutations.get(this.$uid);
                        if (atomicLong != null) {
                            j2 = atomicLong.get();
                        } else {
                            j2 = 0;
                        }
                        if (j == j2) {
                            NewHomeViewModel newHomeViewModel2 = this.this$0;
                            newHomeViewModel2.lastFetchTime = (Long) newHomeViewModel2.now.invoke();
                            this.this$0.successfulGeneration = this.$request;
                            this.this$0.recordsMutation = Boxing.boxLong(this.$snapshotVersion);
                            this.this$0.mutableRecent.setValue(new NewHomeViewModel.RecentState.Ready(arrayList));
                            if (this.this$0.cache != null) {
                                coroutineDispatcher = this.this$0.cacheDispatcher;
                                anonymousClass1 = new AnonymousClass1(this.$request, this.this$0, this.$uid, this.$snapshotVersion, arrayList, null);
                                this.label = 3;
                                if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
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
            if (!this.this$0.cacheLoaded && this.this$0.cache != null) {
                this.this$0.cacheLoaded = true;
                CoroutineDispatcher coroutineDispatcher2 = this.this$0.cacheDispatcher;
                NewHomeViewModel$refresh$nextJob$1$cached$1 newHomeViewModel$refresh$nextJob$1$cached$1 = new NewHomeViewModel$refresh$nextJob$1$cached$1(this.this$0, this.$uid, null);
                this.label = 1;
                objWithContext = BuildersKt.withContext(coroutineDispatcher2, newHomeViewModel$refresh$nextJob$1$cached$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Function1 function1 = this.this$0.load;
            this.label = 2;
            objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            newHomeViewModel = this.this$0;
            arrayList = new ArrayList();
            while (r2.hasNext()) {
                recentLearning = (RecentLearning) obj2;
                set = newHomeViewModel.pendingDeletes;
                if (set instanceof Collection) {
                    it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                            break;
                        }
                        recentLearning2 = (RecentLearning) it.next();
                        if (recentLearning2.getKind() == recentLearning.getKind()) {
                            epId = recentLearning2.getEpId();
                            if (epId == null) {
                                epId = recentLearning2.getId();
                            }
                            epId2 = recentLearning.getEpId();
                            if (epId2 == null) {
                                epId2 = recentLearning.getId();
                            }
                            if (Intrinsics.areEqual(epId, epId2)) {
                                break;
                                break;
                            }
                        }
                    }
                } else {
                    it = set.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            arrayList.add(obj2);
                            break;
                        }
                        recentLearning2 = (RecentLearning) it.next();
                        if (recentLearning2.getKind() == recentLearning.getKind()) {
                            epId = recentLearning2.getEpId();
                            if (epId == null) {
                                epId = recentLearning2.getId();
                            }
                            epId2 = recentLearning.getEpId();
                            if (epId2 == null) {
                                epId2 = recentLearning.getId();
                            }
                            if (Intrinsics.areEqual(epId, epId2)) {
                                break;
                                break;
                            }
                        }
                    }
                }
            }
            if (this.$request == this.this$0.generation) {
                j = this.$snapshotVersion;
                atomicLong = (AtomicLong) NewHomeViewModel.mutations.get(this.$uid);
                if (atomicLong != null) {
                    j2 = atomicLong.get();
                } else {
                    j2 = 0;
                }
                if (j == j2) {
                    NewHomeViewModel newHomeViewModel3 = this.this$0;
                    newHomeViewModel3.lastFetchTime = (Long) newHomeViewModel3.now.invoke();
                    this.this$0.successfulGeneration = this.$request;
                    this.this$0.recordsMutation = Boxing.boxLong(this.$snapshotVersion);
                    this.this$0.mutableRecent.setValue(new NewHomeViewModel.RecentState.Ready(arrayList));
                    if (this.this$0.cache != null) {
                        coroutineDispatcher = this.this$0.cacheDispatcher;
                        anonymousClass1 = new AnonymousClass1(this.$request, this.this$0, this.$uid, this.$snapshotVersion, arrayList, null);
                        this.label = 3;
                        if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
            List list = (List) objWithContext;
            if (this.$request == this.this$0.generation && Intrinsics.areEqual(this.$uid, this.this$0.currentUid.invoke())) {
                long j3 = this.$snapshotVersion;
                AtomicLong atomicLong2 = (AtomicLong) NewHomeViewModel.mutations.get(this.$uid);
                if (j3 == (atomicLong2 != null ? atomicLong2.get() : 0L)) {
                    if (list != null) {
                        this.this$0.recordsMutation = Boxing.boxLong(this.$snapshotVersion);
                        NewHomeViewModel.RecentState.Ready ready = new NewHomeViewModel.RecentState.Ready(list);
                        this.$previous.element = ready;
                        this.this$0.mutableRecent.setValue(ready);
                    }
                    Function1 function2 = this.this$0.load;
                    this.label = 2;
                    objInvoke = function2.invoke(this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    newHomeViewModel = this.this$0;
                    arrayList = new ArrayList();
                    while (r2.hasNext()) {
                        recentLearning = (RecentLearning) obj2;
                        set = newHomeViewModel.pendingDeletes;
                        if (set instanceof Collection) {
                            it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    arrayList.add(obj2);
                                    break;
                                    break;
                                }
                                recentLearning2 = (RecentLearning) it.next();
                                if (recentLearning2.getKind() == recentLearning.getKind()) {
                                    epId = recentLearning2.getEpId();
                                    if (epId == null) {
                                        epId = recentLearning2.getId();
                                    }
                                    epId2 = recentLearning.getEpId();
                                    if (epId2 == null) {
                                        epId2 = recentLearning.getId();
                                    }
                                    if (Intrinsics.areEqual(epId, epId2)) {
                                        break;
                                        break;
                                    }
                                }
                            }
                        } else {
                            it = set.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    arrayList.add(obj2);
                                    break;
                                    break;
                                }
                                recentLearning2 = (RecentLearning) it.next();
                                if (recentLearning2.getKind() == recentLearning.getKind()) {
                                    epId = recentLearning2.getEpId();
                                    if (epId == null) {
                                        epId = recentLearning2.getId();
                                    }
                                    epId2 = recentLearning.getEpId();
                                    if (epId2 == null) {
                                        epId2 = recentLearning.getId();
                                    }
                                    if (Intrinsics.areEqual(epId, epId2)) {
                                        break;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (this.$request == this.this$0.generation) {
                        j = this.$snapshotVersion;
                        atomicLong = (AtomicLong) NewHomeViewModel.mutations.get(this.$uid);
                        if (atomicLong != null) {
                            j2 = atomicLong.get();
                        } else {
                            j2 = 0;
                        }
                        if (j == j2) {
                            NewHomeViewModel newHomeViewModel4 = this.this$0;
                            newHomeViewModel4.lastFetchTime = (Long) newHomeViewModel4.now.invoke();
                            this.this$0.successfulGeneration = this.$request;
                            this.this$0.recordsMutation = Boxing.boxLong(this.$snapshotVersion);
                            this.this$0.mutableRecent.setValue(new NewHomeViewModel.RecentState.Ready(arrayList));
                            if (this.this$0.cache != null) {
                                coroutineDispatcher = this.this$0.cacheDispatcher;
                                anonymousClass1 = new AnonymousClass1(this.$request, this.this$0, this.$uid, this.$snapshotVersion, arrayList, null);
                                this.label = 3;
                                if (BuildersKt.withContext(coroutineDispatcher, anonymousClass1, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            if (this.$request == this.this$0.generation && Intrinsics.areEqual(this.$uid, this.this$0.currentUid.invoke())) {
                long j4 = this.$snapshotVersion;
                AtomicLong atomicLong3 = (AtomicLong) NewHomeViewModel.mutations.get(this.$uid);
                if (j4 == (atomicLong3 != null ? atomicLong3.get() : 0L)) {
                    this.this$0.mutableRecent.setValue((this.$previous.element == null || this.this$0.recordsMutation == null) ? NewHomeViewModel.RecentState.Error.INSTANCE : (NewHomeViewModel.RecentState) this.$previous.element);
                }
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
