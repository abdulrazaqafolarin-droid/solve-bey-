package com.mathsolvenow.panda.ui.studyset;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.R;
import java.io.File;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetCreationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$accept$1", f = "StudySetCreationViewModel.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetCreationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$accept$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1740#2,3:366\n*S KotlinDebug\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$accept$1\n*L\n111#1:366,3\n*E\n"})
public final class StudySetCreationViewModel$accept$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $capturedFile;
    final /* synthetic */ boolean $images;
    final /* synthetic */ List<Uri> $uris;
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StudySetCreationViewModel$accept$1(StudySetCreationViewModel studySetCreationViewModel, boolean z, List<? extends Uri> list, File file, Continuation<? super StudySetCreationViewModel$accept$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
        this.$images = z;
        this.$uris = list;
        this.$capturedFile = file;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$accept$1(this.this$0, this.$images, this.$uris, this.$capturedFile, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        File file;
        Object objRegister;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, true, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 130045, null));
                    if (this.$uris.size() > this.this$0.getMaxPhotos$Solvely_v3_0_6_11_27_00_41_release() - (this.$images ? this.this$0.c().getMaterials().size() : 0)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    StudySetCreationRepository studySetCreationRepository = this.this$0.repository;
                    List<Uri> list = this.$uris;
                    this.label = 1;
                    objRegister = studySetCreationRepository.register(list, this);
                    if (objRegister == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objRegister = obj;
                }
                List listPlus = (List) objRegister;
                List list2 = listPlus;
                boolean z = this.$images;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((StudySetCreationMaterial) it.next()).getImage() != z) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                }
                if (this.$images) {
                    listPlus = CollectionsKt.plus(this.this$0.c().getMaterials(), listPlus);
                }
                List list3 = listPlus;
                MutableLiveData<StudySetCreationViewModel.State> state$Solvely_v3_0_6_11_27_00_41_release = this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release();
                StudySetCreationViewModel.State stateC = this.this$0.c();
                List listEmptyList = CollectionsKt.emptyList();
                StudySetCreationViewModel.Stage stage = this.$images ? StudySetCreationViewModel.Stage.CAMERA : StudySetCreationViewModel.Stage.PICKING;
                List list4 = this.this$0.getTutorPhoto() ? list3 : null;
                String handle = this.this$0.getTutorPhoto() ? ((StudySetCreationMaterial) CollectionsKt.single(list3)).getHandle() : null;
                String string = this.$images ? KtxKt.getAppContext().getString(R.string.ss_create_photo_set, Boxing.boxInt(list3.size())) : StudySetCreationPolicy.INSTANCE.defaultName(((StudySetCreationMaterial) CollectionsKt.first(list3)).getName());
                Intrinsics.checkNotNull(string);
                state$Solvely_v3_0_6_11_27_00_41_release.setValue(StudySetCreationViewModel.State.copy$default(stateC, stage, false, 0.0f, list3, listEmptyList, string, null, null, 0, false, null, false, false, null, list4, handle, null, 81860, null));
                if (!this.$images) {
                    this.this$0.upload$Solvely_v3_0_6_11_27_00_41_release();
                }
                file = this.$capturedFile;
                if (file != null) {
                    Boxing.boxBoolean(file.delete());
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                MutableLiveData<StudySetCreationViewModel.State> state$Solvely_v3_0_6_11_27_00_41_release2 = this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release();
                StudySetCreationViewModel.State stateC2 = this.this$0.c();
                String message = e2.getMessage();
                if (message == null) {
                    message = "FILE_READ_FAILED";
                }
                state$Solvely_v3_0_6_11_27_00_41_release2.setValue(StudySetCreationViewModel.State.copy$default(stateC2, null, false, 0.0f, null, null, null, null, null, 0, false, message, false, false, null, null, null, null, 130045, null));
                file = this.$capturedFile;
                if (file != null) {
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            File file2 = this.$capturedFile;
            if (file2 != null) {
                Boxing.boxBoolean(file2.delete());
            }
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
