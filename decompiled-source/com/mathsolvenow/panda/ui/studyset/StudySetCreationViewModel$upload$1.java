package com.mathsolvenow.panda.ui.studyset;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: StudySetCreationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$upload$1", f = "StudySetCreationViewModel.kt", i = {0, 1, 1}, l = {132, 137}, m = "invokeSuspend", n = {"images", "resources", "images"}, s = {"I$0", "L$0", "I$0"})
@SourceDebugExtension({"SMAP\nStudySetCreationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$upload$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n1740#2,3:366\n1#3:369\n*S KotlinDebug\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$upload$1\n*L\n130#1:366,3\n*E\n"})
public final class StudySetCreationViewModel$upload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$upload$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetCreationViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$upload$1$1", f = "StudySetCreationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super StudySetPdfDocument>, Object> {
        int label;
        final /* synthetic */ StudySetCreationViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(StudySetCreationViewModel studySetCreationViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = studySetCreationViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return new StudySetPdfDocument(this.this$0.repository.file((StudySetCreationMaterial) CollectionsKt.first(this.this$0.c().getMaterials())));
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super StudySetPdfDocument> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationViewModel$upload$1(StudySetCreationViewModel studySetCreationViewModel, Continuation<? super StudySetCreationViewModel$upload$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$upload$1(this.this$0, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[Catch: Exception -> 0x0026, CancellationException -> 0x0029, TryCatch #2 {CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:7:0x001e, B:45:0x0117, B:47:0x0124, B:49:0x012a, B:55:0x01ac, B:50:0x016a, B:51:0x016f, B:52:0x0170, B:53:0x0177, B:16:0x0036, B:32:0x00c2, B:35:0x00d3, B:36:0x00dc, B:38:0x00ee, B:40:0x00f6, B:41:0x00f9, B:54:0x0178, B:56:0x01b2, B:57:0x01b7, B:29:0x00a7), top: B:74:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[Catch: Exception -> 0x0026, CancellationException -> 0x0029, TryCatch #2 {CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:7:0x001e, B:45:0x0117, B:47:0x0124, B:49:0x012a, B:55:0x01ac, B:50:0x016a, B:51:0x016f, B:52:0x0170, B:53:0x0177, B:16:0x0036, B:32:0x00c2, B:35:0x00d3, B:36:0x00dc, B:38:0x00ee, B:40:0x00f6, B:41:0x00f9, B:54:0x0178, B:56:0x01b2, B:57:0x01b7, B:29:0x00a7), top: B:74:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x016a A[Catch: Exception -> 0x0026, CancellationException -> 0x0029, TryCatch #2 {CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:7:0x001e, B:45:0x0117, B:47:0x0124, B:49:0x012a, B:55:0x01ac, B:50:0x016a, B:51:0x016f, B:52:0x0170, B:53:0x0177, B:16:0x0036, B:32:0x00c2, B:35:0x00d3, B:36:0x00dc, B:38:0x00ee, B:40:0x00f6, B:41:0x00f9, B:54:0x0178, B:56:0x01b2, B:57:0x01b7, B:29:0x00a7), top: B:74:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0170 A[Catch: Exception -> 0x0026, CancellationException -> 0x0029, TryCatch #2 {CancellationException -> 0x0029, Exception -> 0x0026, blocks: (B:7:0x001e, B:45:0x0117, B:47:0x0124, B:49:0x012a, B:55:0x01ac, B:50:0x016a, B:51:0x016f, B:52:0x0170, B:53:0x0177, B:16:0x0036, B:32:0x00c2, B:35:0x00d3, B:36:0x00dc, B:38:0x00ee, B:40:0x00f6, B:41:0x00f9, B:54:0x0178, B:56:0x01b2, B:57:0x01b7, B:29:0x00a7), top: B:74:0x000e }] */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object objUpload;
        Object objWithContext;
        StudySetCreationViewModel studySetCreationViewModel;
        List list;
        StudySetPdfDocument pdf;
        int pageCount;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    ResultKt.throwOnFailure(obj);
                    objUpload = obj;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i3 = this.I$0;
                    studySetCreationViewModel = (StudySetCreationViewModel) this.L$1;
                    List list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    list = list2;
                    objWithContext = obj;
                }
                studySetCreationViewModel.pdf = (StudySetPdfDocument) objWithContext;
                pdf = this.this$0.getPdf();
                if (pdf != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                pageCount = pdf.getPageCount();
                if (pageCount > 0) {
                    throw new IllegalStateException("Check failed.");
                }
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.PDF, false, 0.0f, null, list, null, null, CollectionsKt.toList(RangesKt.until(0, Math.min(pageCount, 50))), pageCount, false, null, false, false, null, null, null, null, 130668, null));
                this.this$0.i();
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.UPLOAD, true, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 130040, null));
            List<StudySetCreationMaterial> materials = this.this$0.c().getMaterials();
            if (!(materials instanceof Collection) || !materials.isEmpty()) {
                Iterator<T> it = materials.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = 1;
                        break;
                    }
                    if (!((StudySetCreationMaterial) it.next()).getImage()) {
                        i = 0;
                        break;
                    }
                }
            } else {
                i = 1;
                break;
            }
            StudySetCreationRepository studySetCreationRepository = this.this$0.repository;
            List<StudySetCreationMaterial> materials2 = this.this$0.c().getMaterials();
            this.I$0 = i;
            this.label = 1;
            objUpload = studySetCreationRepository.upload(materials2, this);
            if (objUpload == coroutine_suspended) {
                return coroutine_suspended;
            }
            List list3 = (List) objUpload;
            if (!this.this$0.getIdentity().validSession()) {
                throw new IllegalStateException("Check failed.");
            }
            if (i != 0) {
                this.this$0.getAnalytics().photoUpload(true);
            }
            if (Intrinsics.areEqual(((StudySetCreationResource) CollectionsKt.first(list3)).getType(), "PDF")) {
                StudySetPdfDocument pdf2 = this.this$0.getPdf();
                if (pdf2 != null) {
                    pdf2.close();
                }
                StudySetCreationViewModel studySetCreationViewModel2 = this.this$0;
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.L$0 = list3;
                this.L$1 = studySetCreationViewModel2;
                this.I$0 = i;
                this.label = 2;
                objWithContext = BuildersKt.withContext(io, anonymousClass1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                studySetCreationViewModel = studySetCreationViewModel2;
                list = list3;
                studySetCreationViewModel.pdf = (StudySetPdfDocument) objWithContext;
                pdf = this.this$0.getPdf();
                if (pdf != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                pageCount = pdf.getPageCount();
                if (pageCount > 0) {
                    throw new IllegalStateException("Check failed.");
                }
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.PDF, false, 0.0f, null, list, null, null, CollectionsKt.toList(RangesKt.until(0, Math.min(pageCount, 50))), pageCount, false, null, false, false, null, null, null, null, 130668, null));
            } else {
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.EDIT, false, 0.0f, null, list3, null, null, null, 0, false, null, false, false, null, null, null, null, 131052, null));
            }
            this.this$0.i();
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            if (i2 != 0) {
                this.this$0.getAnalytics().photoUpload(false);
            } else {
                StudySetUploadStageError studySetUploadStageError = e2 instanceof StudySetUploadStageError ? (StudySetUploadStageError) e2 : null;
                if (studySetUploadStageError != null) {
                    this.this$0.getAnalytics().fileUploadFailed(studySetUploadStageError.getStage());
                }
            }
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, e2 instanceof SecurityException ? "PDF_PASSWORD_REQUIRED" : "UPLOAD_OR_PREVIEW_FAILED", false, false, null, null, null, null, 130045, null));
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
