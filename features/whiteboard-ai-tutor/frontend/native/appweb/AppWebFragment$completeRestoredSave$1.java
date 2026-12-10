package com.mathsolvenow.panda.ui.appweb;

import android.content.Context;
import android.net.Uri;
import com.mathsolvenow.libbase.util.LogUtils;
import java.io.File;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$completeRestoredSave$1", f = "AppWebFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$completeRestoredSave$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ File $file;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$completeRestoredSave$1(File file, Context context, Uri uri, Continuation<? super AppWebFragment$completeRestoredSave$1> continuation) {
        super(2, continuation);
        this.$file = file;
        this.$context = context;
        this.$uri = uri;
    }

    public static final OutputStream c(Context context, Uri uri) {
        return context.getContentResolver().openOutputStream(uri, "w");
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$completeRestoredSave$1(this.$file, this.$context, this.$uri, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean zCopyStaged;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            AppWebPendingSave.Companion companion = AppWebPendingSave.INSTANCE;
            File file = this.$file;
            final Context context = this.$context;
            final Uri uri = this.$uri;
            zCopyStaged = companion.copyStaged(file, new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.i1
                public final Object invoke() {
                    return AppWebFragment$completeRestoredSave$1.c(context, uri);
                }
            });
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebFragment", "restored save failed: " + e.getClass().getSimpleName());
            zCopyStaged = false;
        }
        LogUtils.INSTANCE.debugInfo("AppWebFragment", "restored save written=" + zCopyStaged);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
