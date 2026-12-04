package com.mathsolvenow.panda.app.manager;

import com.blankj.utilcode.util.DeviceUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.PurchaseInfoApiService;
import com.mathsolvenow.panda.app.network.PurchaseInfoApiServiceKt;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.PurchaseInfoRequest;
import com.mathsolvenow.panda.data.model.bean.PurchaseInfoV2;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJB\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\bJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR&\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/app/manager/RemotePurchaseInfoManager;", "", "<init>", "()V", "", "reason", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "refreshPurchaseInfo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "", "includeExam", "backendOnly", "Lkotlin/Function0;", "current", "confirmedMembership", "(Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "refreshPurchaseInfoResult", "", "clearPurchaseInfo", "(Ljava/lang/String;)V", "a", "Ljava/lang/Object;", "refreshLock", "Ljava/util/concurrent/atomic/AtomicLong;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/concurrent/atomic/AtomicLong;", "generation", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/CompletableDeferred;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "runningRefreshes", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemotePurchaseInfoManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemotePurchaseInfoManager.kt\ncom/mathsolvenow/panda/app/manager/RemotePurchaseInfoManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public final class RemotePurchaseInfoManager {

    @NotNull
    public static final RemotePurchaseInfoManager INSTANCE = new RemotePurchaseInfoManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Object refreshLock = new Object();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicLong generation = new AtomicLong();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, CompletableDeferred<PurchaseInfoRefreshResult>> runningRefreshes = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager$confirmedMembership$2, reason: invalid class name */
    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager$confirmedMembership$2", f = "RemotePurchaseInfoManager.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ boolean $backendOnly;
        final /* synthetic */ Function0<Boolean> $current;
        final /* synthetic */ boolean $includeExam;
        final /* synthetic */ String $reason;
        final /* synthetic */ String $uid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Function0<Boolean> function0, String str2, boolean z, boolean z2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$reason = str;
            this.$current = function0;
            this.$uid = str2;
            this.$backendOnly = z;
            this.$includeExam = z2;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$reason, this.$current, this.$uid, this.$backendOnly, this.$includeExam, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
                String str = this.$reason;
                this.label = 1;
                obj = remotePurchaseInfoManager.refreshPurchaseInfoResult(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PurchaseInfoRefreshResult purchaseInfoRefreshResult = (PurchaseInfoRefreshResult) obj;
            if (((Boolean) this.$current.invoke()).booleanValue()) {
                return Boxing.boxBoolean(RemotePurchaseInfoManagerKt.confirmedMembershipAccess(purchaseInfoRefreshResult, this.$uid, !this.$backendOnly && CacheUtil.INSTANCE.isQonversionPlusUser(), this.$includeExam, this.$backendOnly));
            }
            throw new IllegalStateException("Check failed.");
        }

        public final Object invoke(Continuation<? super Boolean> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager$refreshPurchaseInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager", f = "RemotePurchaseInfoManager.kt", i = {}, l = {46}, m = "refreshPurchaseInfo", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePurchaseInfoManager.this.refreshPurchaseInfo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager$refreshPurchaseInfoResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager", f = "RemotePurchaseInfoManager.kt", i = {1, 1, 1, 1, 1, 2, 2, 2}, l = {70, 72, 76}, m = "refreshPurchaseInfoResult", n = {"reason", "uid", "key", "deferred", "epoch", "reason", "key", "deferred"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RemotePurchaseInfoManager.this.refreshPurchaseInfoResult(null, this);
        }
    }

    public final void a() {
        LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).post(Boolean.valueOf(CacheUtil.INSTANCE.isPlusUser()));
    }

    public final void clearPurchaseInfo(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        generation.incrementAndGet();
        CacheUtil.INSTANCE.setBackendSubscriptionInfo(null);
        a();
        LogUtils.INSTANCE.debugInfo("RemotePurchaseInfoManager", "clear backend purchase info, reason=" + reason);
    }

    @Nullable
    public final Object confirmedMembership(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull Function0<Boolean> function0, @NotNull Continuation<? super Boolean> continuation) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            return RemotePurchaseInfoManagerKt.queryConfirmedMembership(new AnonymousClass2(str2, function0, str, z2, z, null), continuation);
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object refreshPurchaseInfo(@NotNull String str, @NotNull Continuation<? super SubscriptionInfo> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRefreshPurchaseInfoResult = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRefreshPurchaseInfoResult);
            anonymousClass1.label = 1;
            objRefreshPurchaseInfoResult = refreshPurchaseInfoResult(str, anonymousClass1);
            if (objRefreshPurchaseInfoResult == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRefreshPurchaseInfoResult);
        }
        PurchaseInfoRefreshResult.Success success = objRefreshPurchaseInfoResult instanceof PurchaseInfoRefreshResult.Success ? (PurchaseInfoRefreshResult.Success) objRefreshPurchaseInfoResult : null;
        if (success != null) {
            return success.getInfo();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01e9 A[Catch: all -> 0x01ed, TryCatch #6 {all -> 0x01ed, blocks: (B:115:0x01e1, B:117:0x01e9, B:120:0x01ef), top: B:136:0x01e1 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x01e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[Catch: all -> 0x00ea, TRY_LEAVE, TryCatch #3 {all -> 0x00ea, blocks: (B:48:0x00ca, B:50:0x00d4, B:55:0x00de, B:60:0x00ed), top: B:130:0x00ca }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x018a A[Catch: all -> 0x018e, TryCatch #7 {all -> 0x018e, blocks: (B:81:0x0182, B:83:0x018a, B:86:0x0190), top: B:138:0x0182 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Nullable
    public final Object refreshPurchaseInfoResult(@NotNull String str, @NotNull Continuation<? super PurchaseInfoRefreshResult> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ConcurrentHashMap<String, CompletableDeferred<PurchaseInfoRefreshResult>> concurrentHashMap;
        Pair pair;
        CompletableDeferred<PurchaseInfoRefreshResult> completableDeferred;
        String str2;
        String str3;
        long j;
        ?? r9;
        CompletableDeferred<PurchaseInfoRefreshResult> completableDeferred2;
        ConcurrentHashMap<String, CompletableDeferred<PurchaseInfoRefreshResult>> concurrentHashMap2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objPurchaseInfo = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = anonymousClass1.label;
        try {
            if (r4 == 0) {
                ResultKt.throwOnFailure(objPurchaseInfo);
                UserManager userManager = UserManager.INSTANCE;
                if (!userManager.isRealLoggedIn()) {
                    return PurchaseInfoRefreshResult.Skipped.INSTANCE;
                }
                IUserInfoProvider userInfo = userManager.getUserInfo();
                String userId = userInfo != null ? userInfo.getUserId() : null;
                if (userId == null) {
                    userId = "";
                }
                String str4 = userId;
                if (StringsKt.isBlank(str4)) {
                    return PurchaseInfoRefreshResult.Skipped.INSTANCE;
                }
                long j2 = generation.get();
                r4 = str4 + ":" + j2;
                synchronized (refreshLock) {
                    try {
                        ConcurrentHashMap<String, CompletableDeferred<PurchaseInfoRefreshResult>> concurrentHashMap3 = runningRefreshes;
                        CompletableDeferred<PurchaseInfoRefreshResult> completableDeferred3 = concurrentHashMap3.get(r4);
                        if (completableDeferred3 == null) {
                            CompletableDeferred<PurchaseInfoRefreshResult> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                            concurrentHashMap3.put((String) r4, completableDeferredCompletableDeferred$default);
                            pair = TuplesKt.to(completableDeferredCompletableDeferred$default, Boxing.boxBoolean(true));
                        } else {
                            if (!completableDeferred3.isActive()) {
                                completableDeferred3 = null;
                            }
                            if (completableDeferred3 == null || (pair = TuplesKt.to(completableDeferred3, Boxing.boxBoolean(false))) == null) {
                                CompletableDeferred<PurchaseInfoRefreshResult> completableDeferredCompletableDeferred$default2 = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                                concurrentHashMap3.put((String) r4, completableDeferredCompletableDeferred$default2);
                                pair = TuplesKt.to(completableDeferredCompletableDeferred$default2, Boxing.boxBoolean(true));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                CompletableDeferred<PurchaseInfoRefreshResult> completableDeferred4 = (CompletableDeferred) pair.component1();
                if (!((Boolean) pair.component2()).booleanValue()) {
                    anonymousClass1.label = 1;
                    objPurchaseInfo = completableDeferred4.await(anonymousClass1);
                    return objPurchaseInfo == coroutine_suspended ? coroutine_suspended : objPurchaseInfo;
                }
                try {
                    try {
                        PurchaseInfoApiService purchaseInfoApiService = PurchaseInfoApiServiceKt.getPurchaseInfoApiService();
                        String androidID = DeviceUtils.getAndroidID();
                        Intrinsics.checkNotNullExpressionValue(androidID, "getAndroidID(...)");
                        PurchaseInfoRequest purchaseInfoRequest = new PurchaseInfoRequest(str4, androidID, ABTest.INSTANCE.getABTestParams());
                        str2 = str;
                        try {
                            anonymousClass1.L$0 = str2;
                            anonymousClass1.L$1 = str4;
                            anonymousClass1.L$2 = r4;
                            anonymousClass1.L$3 = completableDeferred4;
                            anonymousClass1.J$0 = j2;
                            anonymousClass1.label = 2;
                            objPurchaseInfo = purchaseInfoApiService.purchaseInfo(purchaseInfoRequest, anonymousClass1);
                            if (objPurchaseInfo == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str3 = str4;
                            j = j2;
                            r9 = r4;
                            completableDeferred2 = completableDeferred4;
                            ApiResponse apiResponse = (ApiResponse) objPurchaseInfo;
                            PurchaseInfoV2 purchaseInfoV2 = (PurchaseInfoV2) apiResponse.getData();
                            MainCoroutineDispatcher main = Dispatchers.getMain();
                            RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1 remotePurchaseInfoManager$refreshPurchaseInfoResult$result$1 = new RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1(apiResponse, purchaseInfoV2, j, str3, null);
                            anonymousClass1.L$0 = str2;
                            anonymousClass1.L$1 = r9;
                            anonymousClass1.L$2 = completableDeferred2;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.label = 3;
                            objPurchaseInfo = BuildersKt.withContext(main, remotePurchaseInfoManager$refreshPurchaseInfoResult$result$1, anonymousClass1);
                            if (objPurchaseInfo == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            completableDeferred = completableDeferred2;
                            r4 = r9;
                            PurchaseInfoRefreshResult purchaseInfoRefreshResult = (PurchaseInfoRefreshResult) objPurchaseInfo;
                            completableDeferred.complete(purchaseInfoRefreshResult);
                            synchronized (refreshLock) {
                                concurrentHashMap2 = runningRefreshes;
                                if (concurrentHashMap2.get(r4) == completableDeferred) {
                                    concurrentHashMap2.remove(r4);
                                }
                                Unit unit = Unit.INSTANCE;
                                return purchaseInfoRefreshResult;
                            }
                        } catch (Exception unused) {
                            completableDeferred = completableDeferred4;
                        }
                    } catch (Exception unused2) {
                        str2 = str;
                    }
                } catch (CancellationException e) {
                    e = e;
                    completableDeferred = completableDeferred4;
                    completableDeferred.complete(PurchaseInfoRefreshResult.Skipped.INSTANCE);
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    coroutine_suspended = completableDeferred4;
                    synchronized (refreshLock) {
                        concurrentHashMap = runningRefreshes;
                        if (concurrentHashMap.get(r4) == coroutine_suspended) {
                            concurrentHashMap.remove(r4);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        throw th;
                    }
                }
            } else {
                if (r4 == 1) {
                    ResultKt.throwOnFailure(objPurchaseInfo);
                }
                if (r4 == 2) {
                    long j3 = anonymousClass1.J$0;
                    completableDeferred2 = (CompletableDeferred) anonymousClass1.L$3;
                    r9 = (String) anonymousClass1.L$2;
                    String str5 = (String) anonymousClass1.L$1;
                    String str6 = (String) anonymousClass1.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(objPurchaseInfo);
                            j = j3;
                            str3 = str5;
                            str2 = str6;
                            r9 = r9;
                            try {
                                ApiResponse apiResponse2 = (ApiResponse) objPurchaseInfo;
                                PurchaseInfoV2 purchaseInfoV3 = (PurchaseInfoV2) apiResponse2.getData();
                                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                                RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1 remotePurchaseInfoManager$refreshPurchaseInfoResult$result$2 = new RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1(apiResponse2, purchaseInfoV3, j, str3, null);
                                anonymousClass1.L$0 = str2;
                                anonymousClass1.L$1 = r9;
                                anonymousClass1.L$2 = completableDeferred2;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.label = 3;
                                objPurchaseInfo = BuildersKt.withContext(main2, remotePurchaseInfoManager$refreshPurchaseInfoResult$result$2, anonymousClass1);
                                if (objPurchaseInfo == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                completableDeferred = completableDeferred2;
                                r4 = r9;
                                PurchaseInfoRefreshResult purchaseInfoRefreshResult2 = (PurchaseInfoRefreshResult) objPurchaseInfo;
                                completableDeferred.complete(purchaseInfoRefreshResult2);
                                synchronized (refreshLock) {
                                    concurrentHashMap2 = runningRefreshes;
                                    if (concurrentHashMap2.get(r4) == completableDeferred) {
                                        concurrentHashMap2.remove(r4);
                                    }
                                    Unit unit3 = Unit.INSTANCE;
                                    return purchaseInfoRefreshResult2;
                                }
                            } catch (Exception unused3) {
                                completableDeferred = completableDeferred2;
                                r4 = r9;
                            }
                        } catch (Exception unused4) {
                            completableDeferred = completableDeferred2;
                            r4 = r9;
                            str2 = str6;
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        completableDeferred = completableDeferred2;
                        completableDeferred.complete(PurchaseInfoRefreshResult.Skipped.INSTANCE);
                        throw e;
                    } catch (Throwable th3) {
                        th = th3;
                        coroutine_suspended = completableDeferred2;
                        r4 = r9;
                        synchronized (refreshLock) {
                            try {
                                concurrentHashMap = runningRefreshes;
                                if (concurrentHashMap.get(r4) == coroutine_suspended) {
                                    concurrentHashMap.remove(r4);
                                }
                                Unit unit4 = Unit.INSTANCE;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        throw th;
                    }
                } else {
                    if (r4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    completableDeferred = (CompletableDeferred) anonymousClass1.L$2;
                    r4 = (String) anonymousClass1.L$1;
                    String str7 = (String) anonymousClass1.L$0;
                    try {
                        try {
                            ResultKt.throwOnFailure(objPurchaseInfo);
                            str2 = str7;
                            r4 = r4;
                            try {
                                PurchaseInfoRefreshResult purchaseInfoRefreshResult3 = (PurchaseInfoRefreshResult) objPurchaseInfo;
                                completableDeferred.complete(purchaseInfoRefreshResult3);
                                synchronized (refreshLock) {
                                    try {
                                        concurrentHashMap2 = runningRefreshes;
                                        if (concurrentHashMap2.get(r4) == completableDeferred) {
                                            concurrentHashMap2.remove(r4);
                                        }
                                        Unit unit5 = Unit.INSTANCE;
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                return purchaseInfoRefreshResult3;
                            } catch (Exception unused5) {
                            }
                        } catch (Exception unused6) {
                            str2 = str7;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        completableDeferred.complete(PurchaseInfoRefreshResult.Skipped.INSTANCE);
                        throw e;
                    }
                }
            }
            LogUtils.INSTANCE.debugInfo("RemotePurchaseInfoManager", "refresh failed, reason=" + str2);
            PurchaseInfoRefreshResult.Failed failed = PurchaseInfoRefreshResult.Failed.INSTANCE;
            completableDeferred.complete(failed);
            synchronized (refreshLock) {
                try {
                    ConcurrentHashMap<String, CompletableDeferred<PurchaseInfoRefreshResult>> concurrentHashMap4 = runningRefreshes;
                    if (concurrentHashMap4.get(r4) == completableDeferred) {
                        concurrentHashMap4.remove(r4);
                    }
                    Unit unit6 = Unit.INSTANCE;
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            return failed;
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
