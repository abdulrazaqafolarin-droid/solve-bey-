package com.mathsolvenow.panda.ui.main.home;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NewHomeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeViewModel$refresh$nextJob$1$cached$1", f = "NewHomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNewHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeViewModel.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$refresh$nextJob$1$cached$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,234:1\n1#2:235\n*E\n"})
public final class NewHomeViewModel$refresh$nextJob$1$cached$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends RecentLearning>>, Object> {
    final /* synthetic */ String $uid;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NewHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewHomeViewModel$refresh$nextJob$1$cached$1(NewHomeViewModel newHomeViewModel, String str, Continuation<? super NewHomeViewModel$refresh$nextJob$1$cached$1> continuation) {
        super(2, continuation);
        this.this$0 = newHomeViewModel;
        this.$uid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewHomeViewModel$refresh$nextJob$1$cached$1 newHomeViewModel$refresh$nextJob$1$cached$1 = new NewHomeViewModel$refresh$nextJob$1$cached$1(this.this$0, this.$uid, continuation);
        newHomeViewModel$refresh$nextJob$1$cached$1.L$0 = obj;
        return newHomeViewModel$refresh$nextJob$1$cached$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        List<RecentLearning> list;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        NewHomeViewModel newHomeViewModel = this.this$0;
        String str = this.$uid;
        try {
            Result.Companion companion = Result.Companion;
            synchronized (NewHomeViewModel.cacheLock) {
                list = newHomeViewModel.cache.read(str);
            }
            obj2 = Result.constructor-impl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj2)) {
            return null;
        }
        return obj2;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<RecentLearning>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
