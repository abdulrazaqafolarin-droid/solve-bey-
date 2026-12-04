package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlResultBean;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$uploadImages$2$1$1$1", f = "AppResolveDetailViewModelV2.kt", i = {0, 0, 1}, l = {1716, 481}, m = "invokeSuspend", n = {"$this$async", "$this$withPermit$iv", "$this$withPermit$iv"}, s = {"L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2$1$1$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n81#2,3:1716\n85#2,2:1720\n1#3:1719\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2$1$1$1\n*L\n476#1:1716,3\n476#1:1720,2\n*E\n"})
public final class AppResolveDetailViewModelV2$uploadImages$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConcurrentHashMap<String, String> $cdnByName;
    final /* synthetic */ QuestionUploadUrlResultBean $item;
    final /* synthetic */ Map<String, String> $md5ByName;
    final /* synthetic */ Map<String, File> $nameToFile;
    final /* synthetic */ Semaphore $semaphore;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AppResolveDetailViewModelV2$uploadImages$2$1$1$1(Semaphore semaphore, Map<String, ? extends File> map, QuestionUploadUrlResultBean questionUploadUrlResultBean, AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Map<String, String> map2, ConcurrentHashMap<String, String> concurrentHashMap, Continuation<? super AppResolveDetailViewModelV2$uploadImages$2$1$1$1> continuation) {
        super(2, continuation);
        this.$semaphore = semaphore;
        this.$nameToFile = map;
        this.$item = questionUploadUrlResultBean;
        this.this$0 = appResolveDetailViewModelV2;
        this.$md5ByName = map2;
        this.$cdnByName = concurrentHashMap;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$uploadImages$2$1$1$1 appResolveDetailViewModelV2$uploadImages$2$1$1$1 = new AppResolveDetailViewModelV2$uploadImages$2$1$1$1(this.$semaphore, this.$nameToFile, this.$item, this.this$0, this.$md5ByName, this.$cdnByName, continuation);
        appResolveDetailViewModelV2$uploadImages$2$1$1$1.L$0 = obj;
        return appResolveDetailViewModelV2$uploadImages$2$1$1$1;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e7 A[Catch: all -> 0x001f, TryCatch #1 {all -> 0x001f, blocks: (B:7:0x001a, B:34:0x00df, B:36:0x00e7, B:37:0x00f2), top: B:44:0x001a }] */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineScope coroutineScope;
        Semaphore semaphore;
        Map<String, File> map;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
        Map<String, String> map2;
        QuestionUploadUrlResultBean questionUploadUrlResultBean;
        ConcurrentHashMap<String, String> concurrentHashMap;
        Map<String, File> map3;
        AppResolveDetailViewModelV2 appResolveDetailViewModelV3;
        Semaphore semaphore2;
        Throwable th;
        ConcurrentHashMap<String, String> concurrentHashMap2;
        QuestionUploadUrlResultBean questionUploadUrlResultBean2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                semaphore = this.$semaphore;
                map = this.$nameToFile;
                QuestionUploadUrlResultBean questionUploadUrlResultBean3 = this.$item;
                appResolveDetailViewModelV2 = this.this$0;
                Map<String, String> map4 = this.$md5ByName;
                ConcurrentHashMap<String, String> concurrentHashMap3 = this.$cdnByName;
                this.L$0 = coroutineScope;
                this.L$1 = semaphore;
                this.L$2 = map;
                this.L$3 = questionUploadUrlResultBean3;
                this.L$4 = appResolveDetailViewModelV2;
                this.L$5 = map4;
                this.L$6 = concurrentHashMap3;
                this.label = 1;
                if (semaphore.acquire(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map2 = map4;
                questionUploadUrlResultBean = questionUploadUrlResultBean3;
                concurrentHashMap = concurrentHashMap3;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    concurrentHashMap2 = (ConcurrentHashMap) this.L$2;
                    questionUploadUrlResultBean2 = (QuestionUploadUrlResultBean) this.L$1;
                    semaphore2 = (Semaphore) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) obj).booleanValue()) {
                            concurrentHashMap2.put(questionUploadUrlResultBean2.getFileName(), questionUploadUrlResultBean2.getCdnUrl());
                        }
                        Unit unit = Unit.INSTANCE;
                        semaphore2.release();
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        semaphore2.release();
                        throw th;
                    }
                }
                concurrentHashMap = (ConcurrentHashMap) this.L$6;
                map2 = (Map) this.L$5;
                appResolveDetailViewModelV2 = (AppResolveDetailViewModelV2) this.L$4;
                questionUploadUrlResultBean = (QuestionUploadUrlResultBean) this.L$3;
                map = (Map) this.L$2;
                Semaphore semaphore3 = (Semaphore) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                semaphore = semaphore3;
            }
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            File file = map3.get(questionUploadUrlResultBean.getFileName());
            if (file != null) {
                String cdnUrl = questionUploadUrlResultBean.getCdnUrl();
                if (cdnUrl.length() == 0) {
                    cdnUrl = file.getName();
                }
                Intrinsics.checkNotNullExpressionValue(cdnUrl, "ifEmpty(...)");
                String strU = appResolveDetailViewModelV3.u(cdnUrl);
                String str = map2.get(questionUploadUrlResultBean.getFileName());
                if (str != null) {
                    String url = questionUploadUrlResultBean.getUrl();
                    this.L$0 = semaphore;
                    this.L$1 = questionUploadUrlResultBean;
                    this.L$2 = concurrentHashMap;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 2;
                    Object objT = appResolveDetailViewModelV3.T(file, url, strU, str, this);
                    if (objT == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    concurrentHashMap2 = concurrentHashMap;
                    questionUploadUrlResultBean2 = questionUploadUrlResultBean;
                    semaphore2 = semaphore;
                    obj = objT;
                    if (((Boolean) obj).booleanValue()) {
                        concurrentHashMap2.put(questionUploadUrlResultBean2.getFileName(), questionUploadUrlResultBean2.getCdnUrl());
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                semaphore2.release();
                return Unit.INSTANCE;
            }
            semaphore2 = semaphore;
            Unit unit3 = Unit.INSTANCE;
            semaphore2.release();
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            semaphore2 = semaphore;
            th = th3;
            semaphore2.release();
            throw th;
        }
        map3 = map;
        appResolveDetailViewModelV3 = appResolveDetailViewModelV2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
