package com.mathsolvenow.panda.ui.examprep;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class ExamPrepFragment$createPage$host$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public ExamPrepFragment$createPage$host$7(Object obj) {
        super(0, obj, ExamPrepFragment.class, "finish", "finish()V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m187invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m187invoke() {
        ((ExamPrepFragment) ((CallableReference) this).receiver).finish();
    }
}
