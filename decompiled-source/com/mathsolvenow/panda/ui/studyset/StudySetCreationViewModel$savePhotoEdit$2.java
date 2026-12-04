package com.mathsolvenow.panda.ui.studyset;

import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.R;
import java.io.File;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$savePhotoEdit$2", f = "StudySetCreationViewModel.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetCreationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$savePhotoEdit$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,365:1\n1563#2:366\n1634#2,3:367\n*S KotlinDebug\n*F\n+ 1 StudySetCreationViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetCreationViewModel$savePhotoEdit$2\n*L\n184#1:366\n184#1:367,3\n*E\n"})
public final class StudySetCreationViewModel$savePhotoEdit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $edited;
    final /* synthetic */ StudySetCreationMaterial $material;
    final /* synthetic */ String $nextHandle;
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationViewModel$savePhotoEdit$2(StudySetCreationViewModel studySetCreationViewModel, StudySetCreationMaterial studySetCreationMaterial, File file, String str, Continuation<? super StudySetCreationViewModel$savePhotoEdit$2> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
        this.$material = studySetCreationMaterial;
        this.$edited = file;
        this.$nextHandle = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$savePhotoEdit$2(this.this$0, this.$material, this.$edited, this.$nextHandle, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objStagePhoto;
        StudySetCreationViewModel.State stateCopy$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, true, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 130045, null));
                        StudySetCreationRepository studySetCreationRepository = this.this$0.repository;
                        StudySetCreationMaterial studySetCreationMaterial = this.$material;
                        File file = this.$edited;
                        this.label = 1;
                        objStagePhoto = studySetCreationRepository.stagePhoto(studySetCreationMaterial, file, this);
                        if (objStagePhoto == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        objStagePhoto = obj;
                    }
                    StudySetCreationMaterial studySetCreationMaterial2 = (StudySetCreationMaterial) objStagePhoto;
                    List<StudySetCreationMaterial> photoEdits = this.this$0.c().getPhotoEdits();
                    if (photoEdits == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    List<StudySetCreationMaterial> list = photoEdits;
                    StudySetCreationMaterial studySetCreationMaterial3 = this.$material;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (StudySetCreationMaterial studySetCreationMaterial4 : list) {
                        if (Intrinsics.areEqual(studySetCreationMaterial4.getHandle(), studySetCreationMaterial3.getHandle())) {
                            studySetCreationMaterial4 = studySetCreationMaterial2;
                        }
                        arrayList.add(studySetCreationMaterial4);
                    }
                    MutableLiveData<StudySetCreationViewModel.State> state$Solvely_v3_0_6_11_27_00_41_release = this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release();
                    if (this.this$0.getTutorPhoto()) {
                        stateCopy$default = StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, arrayList, null, null, null, null, 0, false, null, false, false, null, null, null, null, 131061, null);
                    } else if (this.$nextHandle == null) {
                        StudySetCreationViewModel.State stateC = this.this$0.c();
                        List listEmptyList = CollectionsKt.emptyList();
                        String string = KtxKt.getAppContext().getString(R.string.ss_create_photo_set, Boxing.boxInt(arrayList.size()));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        stateCopy$default = StudySetCreationViewModel.State.copy$default(stateC, null, false, 0.0f, arrayList, listEmptyList, string, null, null, 0, false, null, false, false, null, null, null, null, 81861, null);
                    } else {
                        stateCopy$default = StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, arrayList, this.$nextHandle, null, 81917, null);
                    }
                    state$Solvely_v3_0_6_11_27_00_41_release.setValue(stateCopy$default);
                    if (this.this$0.getTutorPhoto()) {
                        this.this$0.f();
                    }
                    this.$edited.delete();
                    return Unit.INSTANCE;
                } catch (Exception unused) {
                    this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, "PHOTO_EDIT_FAILED", false, false, null, null, null, null, 130045, null));
                }
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            this.$edited.delete();
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
