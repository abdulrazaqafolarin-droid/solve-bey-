package com.mathsolvenow.panda.ui.studyset;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class StudySetActivity$load$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public StudySetActivity$load$3(Object obj) {
        super(1, obj, StudySetMaterialPicker.class, "cancel", "cancel(Ljava/lang/String;)V", 0);
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "p0");
        ((StudySetMaterialPicker) ((CallableReference) this).receiver).cancel(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((String) obj);
        return Unit.INSTANCE;
    }
}
