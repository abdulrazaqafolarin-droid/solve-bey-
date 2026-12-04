package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;

/* JADX INFO: compiled from: StudySetCreationRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository$upload$2$2$1", f = "StudySetCreationRepository.kt", i = {0, 1, 1}, l = {196, 113}, m = "invokeSuspend", n = {"$this$withPermit$iv", "$this$withPermit$iv", "id"}, s = {"L$0", "L$0", "L$3"})
@SourceDebugExtension({"SMAP\nStudySetCreationRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$upload$2$2$1\n+ 2 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreKt\n*L\n1#1,195:1\n81#2,6:196\n*S KotlinDebug\n*F\n+ 1 StudySetCreationRepository.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationRepository$upload$2$2$1\n*L\n107#1:196,6\n*E\n"})
public final class StudySetCreationRepository$upload$2$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ StudySetCreationMaterial $material;
    final /* synthetic */ Semaphore $permits;
    final /* synthetic */ List<JsonObject> $urls;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ StudySetCreationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationRepository$upload$2$2$1(Semaphore semaphore, StudySetCreationMaterial studySetCreationMaterial, StudySetCreationRepository studySetCreationRepository, List<JsonObject> list, int i, Continuation<? super StudySetCreationRepository$upload$2$2$1> continuation) {
        super(2, continuation);
        this.$permits = semaphore;
        this.$material = studySetCreationMaterial;
        this.this$0 = studySetCreationRepository;
        this.$urls = list;
        this.$index = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationRepository$upload$2$2$1(this.$permits, this.$material, this.this$0, this.$urls, this.$index, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5 A[Catch: all -> 0x002d, TryCatch #7 {all -> 0x002d, blocks: (B:7:0x0025, B:27:0x00c9, B:28:0x00cb, B:33:0x00e6, B:32:0x00d5, B:45:0x0143, B:46:0x014b, B:47:0x014c), top: B:53:0x000d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.mathsolvenow.panda.ui.studyset.StudySetTransfer] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.mathsolvenow.panda.ui.studyset.StudySetCreationRepository] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.sync.Semaphore] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r8;
        StudySetCreationMaterial studySetCreationMaterial;
        StudySetCreationRepository studySetCreationRepository;
        List<JsonObject> list;
        int i;
        JsonObject jsonObject;
        String str;
        Object objUpload;
        String str2;
        StudySetCreationRepository studySetCreationRepository2;
        ?? r4;
        String str3;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r3 = this.label;
        try {
            try {
                try {
                    try {
                        if (r3 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Semaphore semaphore = this.$permits;
                            studySetCreationMaterial = this.$material;
                            studySetCreationRepository = this.this$0;
                            List<JsonObject> list2 = this.$urls;
                            int i2 = this.$index;
                            this.L$0 = semaphore;
                            this.L$1 = studySetCreationMaterial;
                            this.L$2 = studySetCreationRepository;
                            this.L$3 = list2;
                            this.I$0 = i2;
                            this.label = 1;
                            if (semaphore.acquire(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = list2;
                            r8 = semaphore;
                            i = i2;
                        } else {
                            if (r3 != 1) {
                                if (r3 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                str2 = (String) this.L$3;
                                studySetCreationRepository2 = (StudySetCreationRepository) this.L$2;
                                StudySetCreationMaterial studySetCreationMaterial2 = (StudySetCreationMaterial) this.L$1;
                                Semaphore semaphore2 = (Semaphore) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    studySetCreationMaterial = studySetCreationMaterial2;
                                    objUpload = obj;
                                    r4 = semaphore2;
                                    JsonObject jsonObject2 = (JsonObject) objUpload;
                                    if (studySetCreationMaterial.getImage()) {
                                        str3 = "IMAGE";
                                    } else {
                                        str3 = (String) StudySetCreationPolicy.INSTANCE.fileType(studySetCreationMaterial.getName()).getFirst();
                                    }
                                    String str4 = str3;
                                    ConcurrentHashMap concurrentHashMap = studySetCreationRepository2.uploaded;
                                    String handle = studySetCreationMaterial.getHandle();
                                    String name = studySetCreationMaterial.getName();
                                    String asString = jsonObject2.get("fileUrl").getAsString();
                                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                                    concurrentHashMap.put(handle, new StudySetCreationResource(name, str4, asString, null, null, 24, null));
                                    studySetCreationRepository2.progresses.put(studySetCreationMaterial.getHandle(), Boxing.boxFloat(1.0f));
                                    studySetCreationRepository2.transfer.releaseCall(str2);
                                    Unit unit = Unit.INSTANCE;
                                    r4.release();
                                    return Unit.INSTANCE;
                                } catch (CancellationException e) {
                                    throw e;
                                } catch (Exception e2) {
                                    e = e2;
                                    throw new StudySetUploadStageError("uploadFile_toUrl", e);
                                }
                            }
                            i = this.I$0;
                            list = (List) this.L$3;
                            StudySetCreationRepository studySetCreationRepository3 = (StudySetCreationRepository) this.L$2;
                            StudySetCreationMaterial studySetCreationMaterial3 = (StudySetCreationMaterial) this.L$1;
                            Semaphore semaphore3 = (Semaphore) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            studySetCreationRepository = studySetCreationRepository3;
                            studySetCreationMaterial = studySetCreationMaterial3;
                            r8 = semaphore3;
                        }
                        StudySetTransfer studySetTransfer = studySetCreationRepository.transfer;
                        this.L$0 = r8;
                        this.L$1 = studySetCreationMaterial;
                        this.L$2 = studySetCreationRepository;
                        this.L$3 = str;
                        this.label = 2;
                        objUpload = studySetTransfer.upload(str, jsonObject, this);
                        if (objUpload == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = str;
                        studySetCreationRepository2 = studySetCreationRepository;
                        r4 = r8;
                        JsonObject jsonObject3 = (JsonObject) objUpload;
                        if (studySetCreationMaterial.getImage()) {
                            str3 = "IMAGE";
                        } else {
                            str3 = (String) StudySetCreationPolicy.INSTANCE.fileType(studySetCreationMaterial.getName()).getFirst();
                        }
                        String str5 = str3;
                        ConcurrentHashMap concurrentHashMap2 = studySetCreationRepository2.uploaded;
                        String handle2 = studySetCreationMaterial.getHandle();
                        String name2 = studySetCreationMaterial.getName();
                        String asString2 = jsonObject3.get("fileUrl").getAsString();
                        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                        concurrentHashMap2.put(handle2, new StudySetCreationResource(name2, str5, asString2, null, null, 24, null));
                        studySetCreationRepository2.progresses.put(studySetCreationMaterial.getHandle(), Boxing.boxFloat(1.0f));
                        studySetCreationRepository2.transfer.releaseCall(str2);
                        Unit unit2 = Unit.INSTANCE;
                        r4.release();
                        return Unit.INSTANCE;
                    } catch (CancellationException e3) {
                        throw e3;
                    } catch (Exception e4) {
                        e = e4;
                        throw new StudySetUploadStageError("uploadFile_toUrl", e);
                    } catch (Throwable th) {
                        th = th;
                        coroutine_suspended = str;
                        r3 = studySetCreationRepository;
                        r3.transfer.releaseCall(coroutine_suspended);
                        throw th;
                    }
                    jsonObject = new JsonObject();
                    jsonObject.addProperty("handle", studySetCreationMaterial.getHandle());
                    jsonObject.addProperty("uploadUrl", list.get(i).get("uploadUrl").getAsString());
                    str = "upload-" + studySetCreationMaterial.getHandle();
                } catch (Throwable th2) {
                    th = th2;
                    r8.release();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r8 = 2;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
