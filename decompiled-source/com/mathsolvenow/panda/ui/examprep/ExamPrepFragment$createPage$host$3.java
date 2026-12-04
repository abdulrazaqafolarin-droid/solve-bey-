package com.mathsolvenow.panda.ui.examprep;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: ExamPrepFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class ExamPrepFragment$createPage$host$3 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public ExamPrepFragment$createPage$host$3(Object obj) {
        super(1, obj, ExamPrepHostPolicy.class, "allowedAsset", "allowedAsset(Ljava/lang/String;)Z", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(String str) {
        return Boolean.valueOf(((ExamPrepHostPolicy) ((CallableReference) this).receiver).allowedAsset(str));
    }
}
