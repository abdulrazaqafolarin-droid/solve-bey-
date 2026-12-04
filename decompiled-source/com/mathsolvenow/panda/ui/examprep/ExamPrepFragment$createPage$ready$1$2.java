package com.mathsolvenow.panda.ui.examprep;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class ExamPrepFragment$createPage$ready$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ExamPrepFragment$createPage$ready$1$2(Object obj) {
        super(1, obj, ExamPrepFragment.class, "handleRequest", "handleRequest(Ljava/lang/String;)V", 0);
    }

    public final void a(String str) {
        ((ExamPrepFragment) ((CallableReference) this).receiver).K(str);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((String) obj);
        return Unit.INSTANCE;
    }
}
