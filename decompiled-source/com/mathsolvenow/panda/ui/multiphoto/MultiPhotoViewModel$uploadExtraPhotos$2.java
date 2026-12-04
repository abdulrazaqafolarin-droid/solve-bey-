package com.mathsolvenow.panda.ui.multiphoto;

import android.app.Application;
import com.blankj.utilcode.util.FileUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.ImageCompressManager;
import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlBean;
import com.mathsolvenow.panda.data.model.bean.QuestionUploadUrlResultBean;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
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
import kotlin.coroutines.jvm.internal.Boxing;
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

/* JADX INFO: compiled from: MultiPhotoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$uploadExtraPhotos$2", f = "MultiPhotoViewModel.kt", i = {0, 1, 1, 2, 2}, l = {549, 579, 593}, m = "invokeSuspend", n = {"$this$withContext", "compressedPaths", "md5ByName", "compressedPaths", "cdnByName"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nMultiPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$uploadExtraPhotos$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,682:1\n1563#2:683\n1634#2,3:684\n1193#2,2:687\n1267#2,4:689\n1563#2:693\n1634#2,3:694\n774#2:697\n865#2,2:698\n1193#2,2:700\n1267#2,4:702\n1617#2,9:706\n1869#2:715\n1870#2:717\n1626#2:718\n1#3:716\n*S KotlinDebug\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$uploadExtraPhotos$2\n*L\n561#1:683\n561#1:684,3\n575#1:687,2\n575#1:689,4\n585#1:693\n585#1:694,3\n586#1:697\n586#1:698,2\n587#1:700,2\n587#1:702,4\n609#1:706,9\n609#1:715\n609#1:717\n609#1:718\n609#1:716\n*E\n"})
public final class MultiPhotoViewModel$uploadExtraPhotos$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ List<String> $filePaths;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MultiPhotoViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$uploadExtraPhotos$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: MultiPhotoViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$uploadExtraPhotos$2$1", f = "MultiPhotoViewModel.kt", i = {}, l = {605}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nMultiPhotoViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$uploadExtraPhotos$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,682:1\n1563#2:683\n1634#2,3:684\n*S KotlinDebug\n*F\n+ 1 MultiPhotoViewModel.kt\ncom/mathsolvenow/panda/ui/multiphoto/MultiPhotoViewModel$uploadExtraPhotos$2$1\n*L\n594#1:683\n594#1:684,3\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object> {
        final /* synthetic */ ConcurrentHashMap<String, String> $cdnByName;
        final /* synthetic */ List<QuestionUploadUrlResultBean> $items;
        final /* synthetic */ Map<String, String> $md5ByName;
        final /* synthetic */ Map<String, File> $nameToFile;
        final /* synthetic */ Semaphore $semaphore;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MultiPhotoViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<QuestionUploadUrlResultBean> list, Semaphore semaphore, Map<String, ? extends File> map, MultiPhotoViewModel multiPhotoViewModel, Map<String, String> map2, ConcurrentHashMap<String, String> concurrentHashMap, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$items = list;
            this.$semaphore = semaphore;
            this.$nameToFile = map;
            this.this$0 = multiPhotoViewModel;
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
            MultiPhotoViewModel multiPhotoViewModel = this.this$0;
            Map<String, String> map2 = this.$md5ByName;
            ConcurrentHashMap<String, String> concurrentHashMap = this.$cdnByName;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(BuildersKt.async$default(coroutineScope, Dispatchers.getIO(), (CoroutineStart) null, new MultiPhotoViewModel$uploadExtraPhotos$2$1$1$1(semaphore, map, (QuestionUploadUrlResultBean) it.next(), multiPhotoViewModel, map2, concurrentHashMap, null), 2, (Object) null));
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
    public MultiPhotoViewModel$uploadExtraPhotos$2(List<String> list, MultiPhotoViewModel multiPhotoViewModel, Continuation<? super MultiPhotoViewModel$uploadExtraPhotos$2> continuation) {
        super(2, continuation);
        this.$filePaths = list;
        this.this$0 = multiPhotoViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiPhotoViewModel$uploadExtraPhotos$2 multiPhotoViewModel$uploadExtraPhotos$2 = new MultiPhotoViewModel$uploadExtraPhotos$2(this.$filePaths, this.this$0, continuation);
        multiPhotoViewModel$uploadExtraPhotos$2.L$0 = obj;
        return multiPhotoViewModel$uploadExtraPhotos$2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a4 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01af A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ca A[Catch: Exception -> 0x0026, LOOP:1: B:64:0x01c4->B:66:0x01ca, LOOP_END, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ec A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x022c A[Catch: Exception -> 0x0026, LOOP:3: B:76:0x0226->B:78:0x022c, LOOP_END, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0276 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0277  */
    /* JADX WARN: Code duplicated, block: B:86:0x028a A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:8:0x0021, B:83:0x0279, B:84:0x0284, B:86:0x028a, B:88:0x02a1, B:15:0x0039, B:56:0x019a, B:58:0x01a4, B:59:0x01a8, B:61:0x01af, B:63:0x01b4, B:64:0x01c4, B:66:0x01ca, B:67:0x01dd, B:68:0x01e6, B:70:0x01ec, B:72:0x01ff, B:74:0x020d, B:75:0x0211, B:76:0x0226, B:78:0x022c, B:79:0x0250, B:18:0x0045, B:28:0x00b5, B:29:0x00c6, B:31:0x00cc, B:32:0x00da, B:34:0x00e0, B:36:0x00e5, B:37:0x00ee, B:39:0x00f4, B:41:0x010c, B:43:0x0114, B:44:0x012d, B:46:0x0133, B:48:0x0138, B:49:0x014d, B:51:0x0153, B:52:0x0171, B:21:0x0052, B:23:0x0061, B:25:0x0066), top: B:98:0x0011 }] */
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineScope coroutineScope;
        Object objCompressPaths;
        Object objBuildPreUploadUrl;
        List list;
        Map map;
        List listEmptyList;
        List list2;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        ConcurrentHashMap concurrentHashMap;
        AnonymousClass1 anonymousClass1;
        ConcurrentHashMap concurrentHashMap2;
        List list3;
        Pair pair;
        ArrayList arrayList2;
        Iterator it;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objCompressPaths = obj;
                } else if (i == 2) {
                    Map map2 = (Map) this.L$1;
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    map = map2;
                    objBuildPreUploadUrl = obj;
                    listEmptyList = (List) ((ApiResponse) objBuildPreUploadUrl).getData();
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    list2 = listEmptyList;
                    if (list2.isEmpty()) {
                        return CollectionsKt.emptyList();
                    }
                    List<String> list4 = list;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    for (String str2 : list4) {
                        arrayList.add(TuplesKt.to(str2, new File(str2)));
                    }
                    ArrayList<Pair> arrayList3 = new ArrayList();
                    for (Object obj2 : arrayList) {
                        pair = (Pair) obj2;
                        if (!((File) pair.getSecond()).exists() && ((File) pair.getSecond()).length() > 0) {
                            arrayList3.add(obj2);
                        }
                    }
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList3, 10)), 16));
                    for (Pair pair2 : arrayList3) {
                        Pair pair3 = TuplesKt.to(((File) pair2.getSecond()).getName(), pair2.getSecond());
                        linkedHashMap.put(pair3.getFirst(), pair3.getSecond());
                    }
                    Semaphore semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(3, 0, 2, (Object) null);
                    concurrentHashMap = new ConcurrentHashMap();
                    anonymousClass1 = new AnonymousClass1(list2, semaphoreSemaphore$default, linkedHashMap, this.this$0, map, concurrentHashMap, null);
                    this.L$0 = list;
                    this.L$1 = concurrentHashMap;
                    this.label = 3;
                    if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    concurrentHashMap2 = concurrentHashMap;
                    list3 = list;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    concurrentHashMap2 = (ConcurrentHashMap) this.L$1;
                    list3 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                arrayList2 = new ArrayList();
                it = list3.iterator();
                while (it.hasNext()) {
                    str = (String) concurrentHashMap2.get(new File((String) it.next()).getName());
                    if (str != null) {
                        arrayList2.add(str);
                    }
                }
                return arrayList2;
            }
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            if (this.$filePaths.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ImageCompressManager imageCompressManager = ImageCompressManager.INSTANCE;
            Application appContext = KtxKt.getAppContext();
            List<String> list5 = this.$filePaths;
            CompressOptions compressOptions = new CompressOptions(1600, 1600, 819200L, CollectionsKt.listOf(new Integer[]{Boxing.boxInt(85), Boxing.boxInt(80), Boxing.boxInt(75), Boxing.boxInt(70)}), 102400L, 3, null, null, PsExtractor.AUDIO_STREAM, null);
            this.L$0 = coroutineScope;
            this.label = 1;
            objCompressPaths = imageCompressManager.compressPaths(appContext, list5, compressOptions, this);
            if (objCompressPaths == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list6 = (List) objCompressPaths;
            ArrayList<String> arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
            Iterator it2 = list6.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((File) it2.next()).getAbsolutePath());
            }
            if (arrayList4.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList<QuestionUploadUrlBean> arrayList5 = new ArrayList();
            for (String str3 : arrayList4) {
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                File file = new File(str3);
                if (file.exists() && file.length() > 0) {
                    String fileMD5ToString = FileUtils.getFileMD5ToString(file);
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    Intrinsics.checkNotNull(fileMD5ToString);
                    arrayList5.add(new QuestionUploadUrlBean(name, fileMD5ToString));
                }
            }
            if (arrayList5.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList5, 10)), 16));
            for (QuestionUploadUrlBean questionUploadUrlBean : arrayList5) {
                Pair pair4 = TuplesKt.to(questionUploadUrlBean.getFileName(), questionUploadUrlBean.getContentMD5());
                linkedHashMap2.put(pair4.getFirst(), pair4.getSecond());
            }
            JobKt.ensureActive(coroutineScope.getCoroutineContext());
            ApiService apiService = ApiServiceKt.getApiService();
            Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(TuplesKt.to("files", arrayList5)));
            this.L$0 = arrayList4;
            this.L$1 = linkedHashMap2;
            this.label = 2;
            objBuildPreUploadUrl = apiService.buildPreUploadUrl(mapAddCommonParts, this);
            if (objBuildPreUploadUrl == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList4;
            map = linkedHashMap2;
            listEmptyList = (List) ((ApiResponse) objBuildPreUploadUrl).getData();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            list2 = listEmptyList;
            if (list2.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            List<String> list7 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
            while (r2.hasNext()) {
                arrayList.add(TuplesKt.to(str2, new File(str2)));
            }
            ArrayList<Pair> arrayList6 = new ArrayList();
            while (r7.hasNext()) {
                pair = (Pair) obj2;
                if (!((File) pair.getSecond()).exists()) {
                }
            }
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList6, 10)), 16));
            while (r2.hasNext()) {
                Pair pair5 = TuplesKt.to(((File) pair2.getSecond()).getName(), pair2.getSecond());
                linkedHashMap.put(pair5.getFirst(), pair5.getSecond());
            }
            Semaphore semaphoreSemaphore$default2 = SemaphoreKt.Semaphore$default(3, 0, 2, (Object) null);
            concurrentHashMap = new ConcurrentHashMap();
            anonymousClass1 = new AnonymousClass1(list2, semaphoreSemaphore$default2, linkedHashMap, this.this$0, map, concurrentHashMap, null);
            this.L$0 = list;
            this.L$1 = concurrentHashMap;
            this.label = 3;
            if (CoroutineScopeKt.coroutineScope(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            concurrentHashMap2 = concurrentHashMap;
            list3 = list;
            arrayList2 = new ArrayList();
            it = list3.iterator();
            while (it.hasNext()) {
                str = (String) concurrentHashMap2.get(new File((String) it.next()).getName());
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            return arrayList2;
        } catch (Exception e) {
            if (e instanceof CancellationException) {
                throw e;
            }
            LogUtils.INSTANCE.debugInfo("MultiPhotoViewModel", "上传额外图片失败: " + e.getMessage());
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            firebaseLogger.logEvent("multi_photo_upload_error", MapsKt.mapOf(TuplesKt.to("error", message)));
            return CollectionsKt.emptyList();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
