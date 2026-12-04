package com.mathsolvenow.panda.viewmodel;

import com.blankj.utilcode.util.FileUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlBean;
import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlResultBean;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$uploadImages$2", f = "AppResolveDetailViewModelV2.kt", i = {0, 1}, l = {458, 473}, m = "invokeSuspend", n = {"md5ByName", "cdnByName"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1193#2,2:1716\n1267#2,4:1718\n1563#2:1722\n1634#2,3:1723\n774#2:1726\n865#2,2:1727\n1193#2,2:1729\n1267#2,4:1731\n1617#2,9:1735\n1869#2:1744\n1870#2:1746\n1626#2:1747\n1#3:1745\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2\n*L\n454#1:1716,2\n454#1:1718,4\n465#1:1722\n465#1:1723,3\n466#1:1726\n466#1:1727,2\n467#1:1729,2\n467#1:1731,4\n489#1:1735,9\n489#1:1744\n489#1:1746\n489#1:1747\n489#1:1745\n*E\n"})
public final class AppResolveDetailViewModelV2$uploadImages$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ List<String> $compressedFilePaths;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$uploadImages$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$uploadImages$2$1", f = "AppResolveDetailViewModelV2.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1715:1\n1563#2:1716\n1634#2,3:1717\n*S KotlinDebug\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadImages$2$1\n*L\n474#1:1716\n474#1:1717,3\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, String> $cdnByName;
        final /* synthetic */ List<QuestionUploadUrlResultBean> $items;
        final /* synthetic */ Map<String, String> $md5ByName;
        final /* synthetic */ Map<String, File> $nameToFile;
        final /* synthetic */ Semaphore $semaphore;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AppResolveDetailViewModelV2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<QuestionUploadUrlResultBean> list, Semaphore semaphore, Map<String, ? extends File> map, AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Map<String, String> map2, ConcurrentHashMap<String, String> concurrentHashMap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$items = list;
            this.$semaphore = semaphore;
            this.$nameToFile = map;
            this.this$0 = appResolveDetailViewModelV2;
            this.$md5ByName = map2;
            this.$cdnByName = concurrentHashMap;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$items, this.$semaphore, this.$nameToFile, this.this$0, this.$md5ByName, this.$cdnByName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            List<QuestionUploadUrlResultBean> list = this.$items;
            Semaphore semaphore = this.$semaphore;
            Map<String, File> map = this.$nameToFile;
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = this.this$0;
            Map<String, String> map2 = this.$md5ByName;
            ConcurrentHashMap<String, String> concurrentHashMap = this.$cdnByName;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt.async$default(coroutineScope, Dispatchers.getIO(), (CoroutineStart) null, new AppResolveDetailViewModelV2$uploadImages$2$1$1$1(semaphore, map, (QuestionUploadUrlResultBean) it.next(), appResolveDetailViewModelV2, map2, concurrentHashMap, null), 2, (Object) null));
                arrayList = arrayList2;
                map2 = map2;
                i2 = 1;
            }
            this.label = i2;
            Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
            return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Unit>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$uploadImages$2(List<String> list, AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Continuation<? super AppResolveDetailViewModelV2$uploadImages$2> continuation) {
        super(2, continuation);
        this.$compressedFilePaths = list;
        this.this$0 = appResolveDetailViewModelV2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$uploadImages$2 appResolveDetailViewModelV2$uploadImages$2 = new AppResolveDetailViewModelV2$uploadImages$2(this.$compressedFilePaths, this.this$0, continuation);
        appResolveDetailViewModelV2$uploadImages$2.L$0 = obj;
        return appResolveDetailViewModelV2$uploadImages$2;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01e6 A[Catch: Exception -> 0x001f, TryCatch #0 {Exception -> 0x001f, blocks: (B:7:0x001a, B:64:0x01d3, B:65:0x01e0, B:67:0x01e6, B:69:0x01fd, B:14:0x002e, B:37:0x00f9, B:39:0x0103, B:40:0x0107, B:42:0x010e, B:44:0x0113, B:45:0x0124, B:47:0x012a, B:48:0x013d, B:49:0x0146, B:51:0x014c, B:53:0x015f, B:55:0x016d, B:56:0x0171, B:57:0x0186, B:59:0x018c, B:60:0x01b0, B:17:0x003d, B:19:0x004c, B:21:0x0051, B:22:0x005c, B:24:0x0062, B:26:0x007a, B:28:0x0082, B:29:0x009b, B:30:0x00b0, B:32:0x00b6, B:33:0x00d4), top: B:79:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e0 A[SYNTHETIC] */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object objBuildPreUploadUrl;
        Map map;
        ConcurrentHashMap concurrentHashMap;
        ArrayList arrayList;
        Iterator<T> it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    Map map2 = (Map) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    map = map2;
                    objBuildPreUploadUrl = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    concurrentHashMap = (ConcurrentHashMap) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                List<String> list = this.$compressedFilePaths;
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    str = (String) concurrentHashMap.get(new File((String) it.next()).getName());
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                return arrayList;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            if (this.$compressedFilePaths.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList<QuestionUploadUrlBean> arrayList2 = new ArrayList();
            for (String str2 : this.$compressedFilePaths) {
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                File file = new File(str2);
                if (file.exists() && file.length() > 0) {
                    String fileMD5ToString = FileUtils.getFileMD5ToString(file);
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    Intrinsics.checkNotNull(fileMD5ToString);
                    arrayList2.add(new QuestionUploadUrlBean(name, fileMD5ToString));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (QuestionUploadUrlBean questionUploadUrlBean : arrayList2) {
                Pair pair = TuplesKt.to(questionUploadUrlBean.getFileName(), questionUploadUrlBean.getContentMD5());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            ApiService apiService = ApiServiceKt.getApiService();
            Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(TuplesKt.to("files", arrayList2)));
            this.L$0 = linkedHashMap;
            this.label = 1;
            objBuildPreUploadUrl = apiService.buildPreUploadUrl(mapAddCommonParts, this);
            if (objBuildPreUploadUrl == coroutine_suspended) {
                return coroutine_suspended;
            }
            map = linkedHashMap;
            List listEmptyList = (List) ((ApiResponse) objBuildPreUploadUrl).getData();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList;
            if (list2.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List<String> list3 = this.$compressedFilePaths;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (String str3 : list3) {
                arrayList3.add(TuplesKt.to(str3, new File(str3)));
            }
            ArrayList<Pair> arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                Pair pair2 = (Pair) obj2;
                if (((File) pair2.getSecond()).exists() && ((File) pair2.getSecond()).length() > 0) {
                    arrayList4.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList4, 10)), 16));
            for (Pair pair3 : arrayList4) {
                Pair pair4 = TuplesKt.to(((File) pair3.getSecond()).getName(), pair3.getSecond());
                linkedHashMap2.put(pair4.getFirst(), pair4.getSecond());
            }
            Semaphore semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(3, 0, 2, (Object) null);
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(list2, semaphoreSemaphore$default, linkedHashMap2, this.this$0, map, concurrentHashMap2, null);
            this.L$0 = concurrentHashMap2;
            this.label = 2;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            concurrentHashMap = concurrentHashMap2;
            List<String> list4 = this.$compressedFilePaths;
            arrayList = new ArrayList();
            it = list4.iterator();
            while (it.hasNext()) {
                str = (String) concurrentHashMap.get(new File((String) it.next()).getName());
                if (str != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            firebaseLogger.logEvent("image_upload_error", MapsKt.mapOf(TuplesKt.to("error", message)));
            return CollectionsKt.emptyList();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
