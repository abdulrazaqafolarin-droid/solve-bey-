package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetNativeOperations.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetNativeOperations$handle$job$1", f = "StudySetNativeOperations.kt", i = {0}, l = {44}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nStudySetNativeOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetNativeOperations.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations$handle$job$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class StudySetNativeOperations$handle$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $method;
    final /* synthetic */ JsonObject $params;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StudySetNativeOperations this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetNativeOperations$handle$job$1(String str, StudySetNativeOperations studySetNativeOperations, String str2, JsonObject jsonObject, Continuation<? super StudySetNativeOperations$handle$job$1> continuation) {
        super(2, continuation);
        this.$method = str;
        this.this$0 = studySetNativeOperations;
        this.$id = str2;
        this.$params = jsonObject;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StudySetNativeOperations$handle$job$1 studySetNativeOperations$handle$job$1 = new StudySetNativeOperations$handle$job$1(this.$method, this.this$0, this.$id, this.$params, continuation);
        studySetNativeOperations$handle$job$1.L$0 = obj;
        return studySetNativeOperations$handle$job$1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        if (r1.equals("getAIConsent") != false) goto L26;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.studyset.StudySetNativeOperations$handle$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
