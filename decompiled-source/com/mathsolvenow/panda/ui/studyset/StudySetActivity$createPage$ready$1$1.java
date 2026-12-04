package com.mathsolvenow.panda.ui.studyset;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class StudySetActivity$createPage$ready$1$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public StudySetActivity$createPage$ready$1$1(Object obj) {
        super(1, obj, StudySetActivity.class, "handle", "handle(Ljava/lang/String;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(String str) throws NoWhenBranchMatchedException {
        ((StudySetActivity) ((CallableReference) this).receiver).T(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
        a((String) obj);
        return Unit.INSTANCE;
    }
}
