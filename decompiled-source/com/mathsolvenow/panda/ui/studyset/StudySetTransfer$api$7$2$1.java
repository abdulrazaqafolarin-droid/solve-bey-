package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;

/* JADX INFO: compiled from: StudySetTransfer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetTransfer$api$7$2$1", f = "StudySetTransfer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStudySetTransfer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetTransfer.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetTransfer$api$7$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,224:1\n1#2:225\n*E\n"})
public final class StudySetTransfer$api$7$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $contentType;
    final /* synthetic */ String $id;
    final /* synthetic */ Response $response;
    int label;
    final /* synthetic */ StudySetTransfer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetTransfer$api$7$2$1(StudySetTransfer studySetTransfer, String str, Response response, String str2, Continuation<? super StudySetTransfer$api$7$2$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetTransfer;
        this.$id = str;
        this.$response = response;
        this.$contentType = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetTransfer$api$7$2$1(this.this$0, this.$id, this.$response, this.$contentType, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function2 function2 = this.this$0.progress;
        String str = this.$id;
        JsonObject jsonObject = new JsonObject();
        Response response = this.$response;
        String str2 = this.$contentType;
        jsonObject.addProperty("status", Boxing.boxInt(response.code()));
        jsonObject.addProperty("contentType", str2);
        Unit unit = Unit.INSTANCE;
        function2.invoke(str, jsonObject);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
