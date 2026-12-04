package com.mathsolvenow.panda.ui.examprep;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ExamPrepViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class ExamPrepViewModel$execute$2$call$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public ExamPrepViewModel$execute$2$call$1(Object obj) {
        super(0, obj, ExamPrepViewModel.class, "validSession", "validSession()Z", 0);
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke() {
        return Boolean.valueOf(((ExamPrepViewModel) ((CallableReference) this).receiver).validSession());
    }
}
