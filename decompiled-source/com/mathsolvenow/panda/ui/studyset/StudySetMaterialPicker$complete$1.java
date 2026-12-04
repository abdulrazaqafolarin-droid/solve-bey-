package com.mathsolvenow.panda.ui.studyset;

import android.net.Uri;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials;
import com.mathsolvenow.panda.ui.examprep.ExamPrepOperations;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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

/* JADX INFO: compiled from: StudySetMaterialPicker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetMaterialPicker$complete$1", f = "StudySetMaterialPicker.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetMaterialPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetMaterialPicker.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker$complete$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n37#2:103\n36#2,3:104\n1#3:107\n1869#4,2:108\n1869#4,2:110\n*S KotlinDebug\n*F\n+ 1 StudySetMaterialPicker.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker$complete$1\n*L\n85#1:103\n85#1:104,3\n87#1:108,2\n89#1:110,2\n*E\n"})
public final class StudySetMaterialPicker$complete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ StudySetNativeOperations $ops;
    final /* synthetic */ List<Uri> $uris;
    int label;
    final /* synthetic */ StudySetMaterialPicker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StudySetMaterialPicker$complete$1(StudySetNativeOperations studySetNativeOperations, List<? extends Uri> list, StudySetMaterialPicker studySetMaterialPicker, String str, Continuation<? super StudySetMaterialPicker$complete$1> continuation) {
        super(2, continuation);
        this.$ops = studySetNativeOperations;
        this.$uris = list;
        this.this$0 = studySetMaterialPicker;
        this.$id = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetMaterialPicker$complete$1(this.$ops, this.$uris, this.this$0, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        File file;
        String code;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ExamPrepMaterials materials = this.$ops.getMaterials();
                        Uri[] uriArr = (Uri[]) this.$uris.toArray(new Uri[0]);
                        this.label = 1;
                        obj = materials.register(uriArr, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    JsonElement<JsonElement> jsonElement = (JsonArray) obj;
                    if (Intrinsics.areEqual(this.this$0.pending, this.$id) && !this.this$0.cancelled && ((Boolean) this.this$0.current.invoke()).booleanValue()) {
                        for (JsonElement jsonElement2 : jsonElement) {
                            jsonElement2.getAsJsonObject().addProperty("previewUrl", "https://appassets.androidplatform.net/study-material/" + jsonElement2.getAsJsonObject().get("handle").getAsString());
                        }
                        this.$ops.result(this.$id, jsonElement);
                    } else {
                        ExamPrepMaterials materials2 = this.$ops.getMaterials();
                        JsonObject jsonObject = new JsonObject();
                        JsonArray jsonArray = new JsonArray();
                        Iterator it = jsonElement.iterator();
                        while (it.hasNext()) {
                            jsonArray.add(((JsonElement) it.next()).getAsJsonObject().get("handle"));
                        }
                        Unit unit = Unit.INSTANCE;
                        jsonObject.add("handles", jsonArray);
                        materials2.release(jsonObject);
                    }
                    if (Intrinsics.areEqual(this.this$0.pending, this.$id)) {
                        this.this$0.pending = null;
                    }
                    file = this.this$0.photo;
                    if (file != null) {
                        Boxing.boxBoolean(file.delete());
                    }
                } catch (Exception e) {
                    if (!this.this$0.cancelled && ((Boolean) this.this$0.current.invoke()).booleanValue()) {
                        StudySetNativeOperations studySetNativeOperations = this.$ops;
                        String str = this.$id;
                        ExamPrepOperations.Failure failure = e instanceof ExamPrepOperations.Failure ? (ExamPrepOperations.Failure) e : null;
                        if (failure == null || (code = failure.getCode()) == null) {
                            code = "FILE_READ_FAILED";
                        }
                        studySetNativeOperations.failure(str, code);
                    }
                    if (Intrinsics.areEqual(this.this$0.pending, this.$id)) {
                        this.this$0.pending = null;
                    }
                    file = this.this$0.photo;
                    if (file != null) {
                    }
                }
                this.this$0.photo = null;
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            if (Intrinsics.areEqual(this.this$0.pending, this.$id)) {
                this.this$0.pending = null;
            }
            File file2 = this.this$0.photo;
            if (file2 != null) {
                Boxing.boxBoolean(file2.delete());
            }
            this.this$0.photo = null;
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
