package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.ui.dialog.SolveLanguageDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$handleLanguageButtonClick$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1597}, m = "invokeSuspend", n = {}, s = {})
public final class SolveyStreamDetailActivityV9$handleLanguageButtonClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$handleLanguageButtonClick$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, String str, Continuation<? super SolveyStreamDetailActivityV9$handleLanguageButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
        this.$answerId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$handleLanguageButtonClick$1(this.this$0, this.$answerId, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) this.this$0.getMViewModel();
            String str = this.$answerId;
            this.label = 1;
            obj = solveDetailV9ViewModel.getCurrentSolveLanguage(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        String str2 = (String) obj;
        if (this.this$0.isFinishing() || this.this$0.isDestroyed()) {
            return Unit.INSTANCE;
        }
        SolveLanguageDialog solveLanguageDialogNewInstance = SolveLanguageDialog.INSTANCE.newInstance(str2);
        final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.this$0;
        final String str3 = this.$answerId;
        solveLanguageDialogNewInstance.setOnLanguageSelectedListener(new SolveLanguageDialog.OnLanguageSelectedListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$handleLanguageButtonClick$1.1
            @Override // com.mathsolvenow.panda.ui.dialog.SolveLanguageDialog.OnLanguageSelectedListener
            public void onLanguageSelected(String languageCode) {
                Intrinsics.checkNotNullParameter(languageCode, "languageCode");
                solveyStreamDetailActivityV9.F0(str3, languageCode);
            }
        });
        solveLanguageDialogNewInstance.show(this.this$0.getSupportFragmentManager(), "SolveLanguageDialog");
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
