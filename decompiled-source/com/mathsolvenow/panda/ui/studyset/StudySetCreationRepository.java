package com.mathsolvenow.panda.ui.studyset;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J \u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0086@¢\u0006\u0004\b\u001a\u0010\u0011J$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0086@¢\u0006\u0004\b\u001c\u0010\u0011J&\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0086@¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u0004\u0018\u00010!2\u0006\u0010%\u001a\u00020$H\u0086@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010)J$\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\fH\u0082@¢\u0006\u0004\b,\u0010\u0011J<\u00102\u001a\u0002012\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010+2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u001fH\u0082@¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00070:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u001b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010<R\u0014\u0010A\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010@¨\u0006B"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository;", "", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "identity", "Lkotlin/Function1;", "", "", "onProgress", "<init>", "(Landroid/content/Context;Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;Lkotlin/jvm/functions/Function1;)V", "", "Landroid/net/Uri;", "uris", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "register", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material", "Ljava/io/File;", "file", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;)Ljava/io/File;", "edited", "stagePhoto", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "materials", "exportPhotos", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "upload", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "input", "Lkotlin/Function0;", "beforeSend", "", "create", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "attempt", "reconcile", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "Lcom/google/gson/JsonObject;", "e", "", "method", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, TtmlNode.TAG_BODY, "Lcom/google/gson/JsonElement;", "f", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "c", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/ConcurrentHashMap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/concurrent/ConcurrentHashMap;", "progresses", "uploaded", "Lcom/mathsolvenow/panda/ui/studyset/StudySetTransfer;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetTransfer;", "transfer", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetCreationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n37#2:196\n36#2,3:197\n1563#3:200\n1634#3,3:201\n1869#3,2:204\n1563#3:207\n1634#3,3:208\n1563#3:211\n1634#3,3:212\n774#3:215\n865#3,2:216\n1#4:206\n*S KotlinDebug\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository\n*L\n53#1:196\n53#1:197,3\n53#1:200\n53#1:201,3\n129#1:204,2\n136#1:207\n136#1:208,3\n155#1:211\n155#1:212,3\n155#1:215\n155#1:216,2\n*E\n"})
public final class StudySetCreationRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final StudySetViewModel identity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Unit> onProgress;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Float> progresses;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, StudySetCreationResource> uploaded;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final StudySetTransfer transfer;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$create$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository", f = "StudySetCreationRepository.kt", i = {}, l = {143}, m = "create", n = {}, s = {})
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
            return StudySetCreationRepository.this.create(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$exportPhotos$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$exportPhotos$2", f = "StudySetCreationRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nStudySetCreationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$exportPhotos$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,195:1\n1740#2,3:196\n1869#2,2:203\n1573#2:205\n1604#2,3:206\n1607#2:211\n1#3:199\n3829#4:200\n4344#4,2:201\n375#5:209\n375#5:210\n*S KotlinDebug\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$exportPhotos$2\n*L\n72#1:196,3\n76#1:203,2\n79#1:205\n79#1:206,3\n79#1:211\n75#1:200\n75#1:201,2\n80#1:209\n86#1:210\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Uri>>, Object> {
        final /* synthetic */ List<StudySetCreationMaterial> $materials;
        int label;
        final /* synthetic */ StudySetCreationRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<StudySetCreationMaterial> list, StudySetCreationRepository studySetCreationRepository, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$materials = list;
            this.this$0 = studySetCreationRepository;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$materials, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Exception {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int size = this.$materials.size();
            if (1 <= size && size < 31) {
                List<StudySetCreationMaterial> list = this.$materials;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((StudySetCreationMaterial) it.next()).getImage()) {
                        }
                    }
                }
                File file = new File(this.this$0.context.getCacheDir(), "ep_camera");
                file.mkdirs();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    ArrayList<File> arrayList = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.startsWith$default(name, "selection-", false, 2, (Object) null) && System.currentTimeMillis() - file2.lastModified() > 86400000) {
                                arrayList.add(file2);
                            }
                        }
                    }
                    for (File file3 : arrayList) {
                        Intrinsics.checkNotNull(file3);
                        FilesKt.deleteRecursively(file3);
                    }
                }
                File file4 = new File(file, "selection-" + UUID.randomUUID());
                if (!file4.mkdirs()) {
                    throw new IllegalStateException("Check failed.");
                }
                try {
                    List<StudySetCreationMaterial> list2 = this.$materials;
                    StudySetCreationRepository studySetCreationRepository = this.this$0;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    int i = 0;
                    for (Object obj2 : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) obj2;
                        JobKt.ensureActive(getContext());
                        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(studySetCreationMaterial.getMime());
                        if (extensionFromMimeType == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        File file5 = new File(file4, "photo-" + i2 + "." + extensionFromMimeType);
                        FileInputStream fileInputStream = new FileInputStream(studySetCreationRepository.file(studySetCreationMaterial));
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file5);
                            try {
                                byte[] bArr = new byte[32768];
                                while (true) {
                                    JobKt.ensureActive(getContext());
                                    int i3 = fileInputStream.read(bArr);
                                    if (i3 < 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i3);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                                arrayList2.add(FileProvider.getUriForFile(studySetCreationRepository.context, studySetCreationRepository.context.getPackageName() + ".epfiles", file5));
                                i = i2;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(fileOutputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(fileInputStream, th3);
                                throw th4;
                            }
                        }
                    }
                    return arrayList2;
                } catch (Exception e) {
                    FilesKt.deleteRecursively(file4);
                    throw e;
                }
            }
            throw new IllegalArgumentException("Failed requirement.");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Uri>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$reconcile$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository", f = "StudySetCreationRepository.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {153, 163}, m = "reconcile", n = {"this", "attempt", "found", "this", "attempt", "found", "id"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetCreationRepository.this.reconcile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$register$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository", f = "StudySetCreationRepository.kt", i = {}, l = {53}, m = "register", n = {}, s = {})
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
            return StudySetCreationRepository.this.register(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$stagePhoto$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository", f = "StudySetCreationRepository.kt", i = {0}, l = {67}, m = "stagePhoto", n = {"material"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetCreationRepository.this.stagePhoto(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$upload$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$upload$2", f = "StudySetCreationRepository.kt", i = {0, 0}, l = {101, 122}, m = "invokeSuspend", n = {"$this$coroutineScope", "missing"}, s = {"L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nStudySetCreationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$upload$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,195:1\n1869#2,2:196\n827#2:198\n855#2,2:199\n1573#2:201\n1604#2,4:202\n1563#2:206\n1634#2,3:207\n*S KotlinDebug\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$upload$2\n*L\n99#1:196,2\n100#1:198\n100#1:199,2\n105#1:201\n105#1:202,4\n123#1:206\n123#1:207,3\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StudySetCreationResource>>, Object> {
        final /* synthetic */ List<StudySetCreationMaterial> $materials;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List<StudySetCreationMaterial> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$materials = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = StudySetCreationRepository.this.new AnonymousClass2(this.$materials, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:48:0x012d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:52:0x0149  */
        /* JADX WARN: Code duplicated, block: B:54:0x015d A[LOOP:0: B:50:0x0143->B:54:0x015d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:64:0x0163 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x00f7 A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws StudySetUploadStageError {
            CoroutineScope coroutineScope;
            List arrayList;
            Object objE;
            CoroutineScope coroutineScope2;
            List list;
            List listEmptyList;
            Semaphore semaphoreSemaphore$default;
            StudySetCreationRepository studySetCreationRepository;
            ArrayList arrayList2;
            int i;
            StudySetCreationRepository studySetCreationRepository2;
            ArrayList arrayList3;
            Iterator<T> it;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        list = (List) this.L$1;
                        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        coroutineScope2 = coroutineScope3;
                        objE = obj;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    List<StudySetCreationMaterial> list2 = this.$materials;
                    studySetCreationRepository2 = StudySetCreationRepository.this;
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    it = list2.iterator();
                    while (it.hasNext()) {
                        obj2 = studySetCreationRepository2.uploaded.get(((StudySetCreationMaterial) it.next()).getHandle());
                        if (obj2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList3.add((StudySetCreationResource) obj2);
                    }
                    return arrayList3;
                }
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                StudySetCreationRepository.this.progresses.clear();
                List<StudySetCreationMaterial> list3 = this.$materials;
                StudySetCreationRepository studySetCreationRepository3 = StudySetCreationRepository.this;
                for (StudySetCreationMaterial studySetCreationMaterial : list3) {
                    studySetCreationRepository3.progresses.put(studySetCreationMaterial.getHandle(), Boxing.boxFloat(studySetCreationRepository3.uploaded.containsKey(studySetCreationMaterial.getHandle()) ? 1.0f : 0.0f));
                }
                List<StudySetCreationMaterial> list4 = this.$materials;
                StudySetCreationRepository studySetCreationRepository4 = StudySetCreationRepository.this;
                arrayList = new ArrayList();
                for (Object obj3 : list4) {
                    if (!studySetCreationRepository4.uploaded.containsKey(((StudySetCreationMaterial) obj3).getHandle())) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    StudySetCreationRepository studySetCreationRepository5 = StudySetCreationRepository.this;
                    this.L$0 = coroutineScope;
                    this.L$1 = arrayList;
                    this.label = 1;
                    objE = studySetCreationRepository5.e(arrayList, this);
                    if (objE == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope2 = coroutineScope;
                    list = arrayList;
                }
                semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(3, 0, 2, (Object) null);
                List list5 = arrayList;
                studySetCreationRepository = StudySetCreationRepository.this;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                i = 0;
                for (Object obj4 : list5) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ArrayList arrayList4 = arrayList2;
                    arrayList4.add(BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationRepository$upload$2$2$1(semaphoreSemaphore$default, (StudySetCreationMaterial) obj4, studySetCreationRepository, listEmptyList, i, null), 3, (Object) null));
                    arrayList2 = arrayList4;
                    studySetCreationRepository = studySetCreationRepository;
                    i = i3;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (AwaitKt.awaitAll(arrayList2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List<StudySetCreationMaterial> list6 = this.$materials;
                studySetCreationRepository2 = StudySetCreationRepository.this;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                it = list6.iterator();
                while (it.hasNext()) {
                    obj2 = studySetCreationRepository2.uploaded.get(((StudySetCreationMaterial) it.next()).getHandle());
                    if (obj2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList3.add((StudySetCreationResource) obj2);
                }
                return arrayList3;
                arrayList = list;
                listEmptyList = (List) objE;
                coroutineScope = coroutineScope2;
                semaphoreSemaphore$default = SemaphoreKt.Semaphore$default(3, 0, 2, (Object) null);
                List list7 = arrayList;
                studySetCreationRepository = StudySetCreationRepository.this;
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                i = 0;
                while (r16.hasNext()) {
                    int i4 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    ArrayList arrayList5 = arrayList2;
                    arrayList5.add(BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new StudySetCreationRepository$upload$2$2$1(semaphoreSemaphore$default, (StudySetCreationMaterial) obj4, studySetCreationRepository, listEmptyList, i, null), 3, (Object) null));
                    arrayList2 = arrayList5;
                    studySetCreationRepository = studySetCreationRepository;
                    i = i4;
                }
                this.L$0 = null;
                this.L$1 = null;
                this.label = 2;
                if (AwaitKt.awaitAll(arrayList2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                List<StudySetCreationMaterial> list8 = this.$materials;
                studySetCreationRepository2 = StudySetCreationRepository.this;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                it = list8.iterator();
                while (it.hasNext()) {
                    obj2 = studySetCreationRepository2.uploaded.get(((StudySetCreationMaterial) it.next()).getHandle());
                    if (obj2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList3.add((StudySetCreationResource) obj2);
                }
                return arrayList3;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                throw new StudySetUploadStageError("fetch_uploadUrl", e2);
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<StudySetCreationResource>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StudySetCreationRepository(@NotNull Context context, @NotNull StudySetViewModel studySetViewModel, @NotNull Function1<? super Float, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(studySetViewModel, "identity");
        Intrinsics.checkNotNullParameter(function1, "onProgress");
        this.context = context;
        this.identity = studySetViewModel;
        this.onProgress = function1;
        this.progresses = new ConcurrentHashMap<>();
        this.uploaded = new ConcurrentHashMap<>();
        this.transfer = new StudySetTransfer(context, studySetViewModel, new Function2() { // from class: com.mathsolvenow.panda.ui.studyset.i1
            public final Object invoke(Object obj, Object obj2) {
                return StudySetCreationRepository.i(this.a, (String) obj, (JsonObject) obj2);
            }
        });
    }

    public static final Unit d(Ref.BooleanRef booleanRef, Function0 function0) {
        if (!booleanRef.element) {
            function0.invoke();
            booleanRef.element = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object g(StudySetCreationRepository studySetCreationRepository, String str, String str2, JsonObject jsonObject, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            jsonObject = null;
        }
        JsonObject jsonObject2 = jsonObject;
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.k1
                public final Object invoke() {
                    return StudySetCreationRepository.h();
                }
            };
        }
        return studySetCreationRepository.f(str, str2, jsonObject2, function0, continuation);
    }

    public static final Unit h() {
        return Unit.INSTANCE;
    }

    public static final Unit i(StudySetCreationRepository studySetCreationRepository, String str, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(jsonObject, "value");
        if (StringsKt.startsWith$default(str, "upload-", false, 2, (Object) null) && jsonObject.has("loaded")) {
            studySetCreationRepository.progresses.put(StringsKt.removePrefix(str, "upload-"), Float.valueOf((float) (jsonObject.get("loaded").getAsDouble() / RangesKt.coerceAtLeast(jsonObject.get("total").getAsDouble(), 1.0d))));
            if (!studySetCreationRepository.progresses.isEmpty()) {
                Function1<Float, Unit> function1 = studySetCreationRepository.onProgress;
                Collection<Float> collectionValues = studySetCreationRepository.progresses.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                function1.invoke(Float.valueOf(CollectionsKt.sumOfFloat(collectionValues) / studySetCreationRepository.progresses.size()));
            }
        }
        return Unit.INSTANCE;
    }

    public final void cancel() {
        this.transfer.cancelAll();
    }

    public final void close() {
        this.transfer.close();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object create(@NotNull StudySetCreationInput studySetCreationInput, @NotNull final Function0<Unit> function0, @NotNull Continuation<? super Long> continuation) throws Throwable {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objF = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objF);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            JsonObject jsonObjectBody = StudySetCreationPolicy.INSTANCE.body(studySetCreationInput);
            Function0<Unit> function1 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.j1
                public final Object invoke() {
                    return StudySetCreationRepository.d(booleanRef, function0);
                }
            };
            anonymousClass2.label = 1;
            objF = f("POST", "/v5/decks", jsonObjectBody, function1, anonymousClass2);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
        }
        Long lBoxLong = Boxing.boxLong(((JsonElement) objF).getAsJsonObject().get("id").getAsLong());
        if (lBoxLong.longValue() > 0) {
            return lBoxLong;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(List<StudySetCreationMaterial> list, Continuation<? super List<JsonObject>> continuation) {
        StudySetCreationRepository$presign$1 studySetCreationRepository$presign$1;
        String lowerCase;
        if (continuation instanceof StudySetCreationRepository$presign$1) {
            studySetCreationRepository$presign$1 = (StudySetCreationRepository$presign$1) continuation;
            int i = studySetCreationRepository$presign$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                studySetCreationRepository$presign$1.label = i - Integer.MIN_VALUE;
            } else {
                studySetCreationRepository$presign$1 = new StudySetCreationRepository$presign$1(this, continuation);
            }
        } else {
            studySetCreationRepository$presign$1 = new StudySetCreationRepository$presign$1(this, continuation);
        }
        StudySetCreationRepository$presign$1 studySetCreationRepository$presign$2 = studySetCreationRepository$presign$1;
        Object objG = studySetCreationRepository$presign$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = studySetCreationRepository$presign$2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objG);
            JsonArray jsonArray = new JsonArray();
            for (StudySetCreationMaterial studySetCreationMaterial : list) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("fileName", studySetCreationMaterial.getImage() ? studySetCreationMaterial.getHandle() + ".jpeg" : studySetCreationMaterial.getName());
                if (studySetCreationMaterial.getImage()) {
                    lowerCase = "jpeg";
                } else {
                    lowerCase = StringsKt.substringAfterLast$default(studySetCreationMaterial.getName(), '.', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                jsonObject.addProperty("fileType", lowerCase);
                jsonArray.add(jsonObject);
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("files", jsonArray);
            Unit unit = Unit.INSTANCE;
            studySetCreationRepository$presign$2.L$0 = list;
            studySetCreationRepository$presign$2.label = 1;
            objG = g(this, "POST", "/v1/upload/batch-presigned-url", jsonObject2, null, studySetCreationRepository$presign$2, 8, null);
            if (objG == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) studySetCreationRepository$presign$2.L$0;
            ResultKt.throwOnFailure(objG);
        }
        JsonArray asJsonArray = ((JsonElement) objG).getAsJsonObject().getAsJsonArray("urls");
        Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
        Iterator it = asJsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(((JsonElement) it.next()).getAsJsonObject());
        }
        if (arrayList.size() == list.size()) {
            return arrayList;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Nullable
    public final Object exportPhotos(@NotNull List<StudySetCreationMaterial> list, @NotNull Continuation<? super List<? extends Uri>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, String str2, JsonObject jsonObject, Function0<Unit> function0, Continuation<? super JsonElement> continuation) throws Throwable {
        StudySetCreationRepository$request$1 studySetCreationRepository$request$1;
        String string;
        StudySetCreationRepository studySetCreationRepository;
        if (continuation instanceof StudySetCreationRepository$request$1) {
            studySetCreationRepository$request$1 = (StudySetCreationRepository$request$1) continuation;
            int i = studySetCreationRepository$request$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                studySetCreationRepository$request$1.label = i - Integer.MIN_VALUE;
            } else {
                studySetCreationRepository$request$1 = new StudySetCreationRepository$request$1(this, continuation);
            }
        } else {
            studySetCreationRepository$request$1 = new StudySetCreationRepository$request$1(this, continuation);
        }
        Object objApi = studySetCreationRepository$request$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = studySetCreationRepository$request$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objApi);
            if (!this.identity.validSession()) {
                throw new IllegalStateException("Check failed.");
            }
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("method", str);
            jsonObject2.addProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str2);
            if (jsonObject != null) {
                jsonObject2.addProperty(TtmlNode.TAG_BODY, jsonObject.toString());
            }
            jsonObject2.addProperty("timezone", TimeZone.getDefault().getID());
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                StudySetTransfer studySetTransfer = this.transfer;
                studySetCreationRepository$request$1.L$0 = this;
                studySetCreationRepository$request$1.L$1 = string;
                studySetCreationRepository$request$1.label = 1;
                objApi = studySetTransfer.api(string, jsonObject2, function0, studySetCreationRepository$request$1);
                if (objApi == coroutine_suspended) {
                    return coroutine_suspended;
                }
                studySetCreationRepository = this;
            } catch (Throwable th) {
                th = th;
                studySetCreationRepository = this;
                studySetCreationRepository.transfer.releaseCall(string);
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            string = (String) studySetCreationRepository$request$1.L$1;
            studySetCreationRepository = (StudySetCreationRepository) studySetCreationRepository$request$1.L$0;
            try {
                ResultKt.throwOnFailure(objApi);
            } catch (Throwable th2) {
                th = th2;
                studySetCreationRepository.transfer.releaseCall(string);
                throw th;
            }
        }
        JsonObject jsonObject3 = (JsonObject) objApi;
        studySetCreationRepository.transfer.releaseCall(string);
        StudySetCreationPolicy studySetCreationPolicy = StudySetCreationPolicy.INSTANCE;
        int asInt = jsonObject3.get("status").getAsInt();
        String asString = jsonObject3.get(TtmlNode.TAG_BODY).getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        JsonElement jsonElementResponse = studySetCreationPolicy.response(asInt, asString);
        if (studySetCreationRepository.identity.validSession()) {
            return jsonElementResponse;
        }
        throw new IllegalStateException("Check failed.");
    }

    @NotNull
    public final File file(@NotNull StudySetCreationMaterial material) {
        Intrinsics.checkNotNullParameter(material, "material");
        File file = this.transfer.getMaterials().file(material.getHandle());
        if (file != null) {
            return file;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x01a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    /* JADX WARN: Code duplicated, block: B:21:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x0106 A[LOOP:1: B:33:0x0100->B:35:0x0106, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x0139  */
    /* JADX WARN: Code duplicated, block: B:44:0x0140  */
    /* JADX WARN: Code duplicated, block: B:46:0x0143  */
    /* JADX WARN: Code duplicated, block: B:47:0x0148  */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:58:0x017d  */
    /* JADX WARN: Code duplicated, block: B:65:0x019c  */
    /* JADX WARN: Code duplicated, block: B:70:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0223  */
    /* JADX WARN: Code duplicated, block: B:93:0x025c  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0244 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x01ae -> B:72:0x01bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0223 -> B:85:0x0229). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:54:0x0162
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object reconcile(@org.jetbrains.annotations.NotNull com.mathsolvenow.panda.ui.studyset.StudySetCreationAttempt r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Long> r23) {
        /*
            Method dump skipped, instruction units count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository.reconcile(com.mathsolvenow.panda.ui.studyset.StudySetCreationAttempt, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object register(@NotNull List<? extends Uri> list, @NotNull Continuation<? super List<StudySetCreationMaterial>> continuation) {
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
        Object objRegister = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRegister);
            ExamPrepMaterials materials = this.transfer.getMaterials();
            Uri[] uriArr = (Uri[]) list.toArray(new Uri[0]);
            anonymousClass1.label = 1;
            objRegister = materials.register(uriArr, anonymousClass1);
            if (objRegister == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRegister);
        }
        Iterable iterable = (Iterable) objRegister;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            JsonObject asJsonObject = ((JsonElement) it.next()).getAsJsonObject();
            String asString = asJsonObject.get("handle").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
            String asString2 = asJsonObject.get(RewardPlus.NAME).getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            boolean asBoolean = asJsonObject.get("image").getAsBoolean();
            long asLong = asJsonObject.get("size").getAsLong();
            String asString3 = asJsonObject.get("mime").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            StudySetCreationMaterial studySetCreationMaterial = new StudySetCreationMaterial(asString, asString2, asBoolean, asLong, 0, asString3, 16, null);
            if (!studySetCreationMaterial.getImage() && studySetCreationMaterial.getSize() > ((Number) StudySetCreationPolicy.INSTANCE.fileType(studySetCreationMaterial.getName()).getSecond()).longValue()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            arrayList.add(studySetCreationMaterial);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object stagePhoto(@NotNull StudySetCreationMaterial studySetCreationMaterial, @NotNull File file, @NotNull Continuation<? super StudySetCreationMaterial> continuation) {
        AnonymousClass1 anonymousClass1;
        StudySetCreationMaterial studySetCreationMaterial2;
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
        Object objRegister = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRegister);
            Context context = this.context;
            List<? extends Uri> listListOf = CollectionsKt.listOf(FileProvider.getUriForFile(context, context.getPackageName() + ".epfiles", file));
            anonymousClass1.L$0 = studySetCreationMaterial;
            anonymousClass1.label = 1;
            objRegister = register(listListOf, anonymousClass1);
            if (objRegister == coroutine_suspended) {
                return coroutine_suspended;
            }
            studySetCreationMaterial2 = studySetCreationMaterial;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            studySetCreationMaterial2 = (StudySetCreationMaterial) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objRegister);
        }
        return StudySetCreationMaterial.copy$default((StudySetCreationMaterial) CollectionsKt.single((List) objRegister), null, studySetCreationMaterial2.getName(), false, 0L, studySetCreationMaterial2.getVersion() + 1, null, 45, null);
    }

    @Nullable
    public final Object upload(@NotNull List<StudySetCreationMaterial> list, @NotNull Continuation<? super List<StudySetCreationResource>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(list, null), continuation);
    }
}
