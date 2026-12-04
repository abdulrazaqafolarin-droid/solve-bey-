package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StudySetNativeOperations.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class StudySetNativeOperations$transfer$1 extends FunctionReferenceImpl implements Function2<String, JsonObject, Unit> {
    public StudySetNativeOperations$transfer$1(Object obj) {
        super(2, obj, StudySetNativeOperations.class, "progress", "progress(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", 0);
    }

    public final void a(String str, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(str, "p0");
        Intrinsics.checkNotNullParameter(jsonObject, "p1");
        ((StudySetNativeOperations) ((CallableReference) this).receiver).d(str, jsonObject);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((String) obj, (JsonObject) obj2);
        return Unit.INSTANCE;
    }
}
