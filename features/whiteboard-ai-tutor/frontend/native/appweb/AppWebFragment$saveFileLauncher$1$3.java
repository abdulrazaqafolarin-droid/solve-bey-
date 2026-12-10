package com.mathsolvenow.panda.ui.appweb;

import android.content.Context;
import android.net.Uri;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.viewmodel.AppWebViewModel;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFileLauncher$1$3", f = "AppWebFragment.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppWebFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebFragment.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebFragment$saveFileLauncher$1$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1302:1\n1#2:1303\n*E\n"})
public final class AppWebFragment$saveFileLauncher$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppWebViewModel.Command.SaveFile $command;
    final /* synthetic */ Context $context;
    final /* synthetic */ WeakReference<AppWebFragment> $fragmentRef;
    final /* synthetic */ AppWebFragment.PendingSave $request;
    final /* synthetic */ AppWebPendingSave $staged;
    final /* synthetic */ Uri $uri;
    int label;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFileLauncher$1$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$saveFileLauncher$1$3$1", f = "AppWebFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WeakReference<AppWebFragment> $fragmentRef;
        final /* synthetic */ AppWebFragment.PendingSave $request;
        final /* synthetic */ boolean $saved;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WeakReference<AppWebFragment> weakReference, AppWebFragment.PendingSave pendingSave, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fragmentRef = weakReference;
            this.$request = pendingSave;
            this.$saved = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$fragmentRef, this.$request, this.$saved, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppWebFragment appWebFragment = this.$fragmentRef.get();
            if (appWebFragment != null) {
                AppWebFragment.PendingSave pendingSave = this.$request;
                boolean z = this.$saved;
                appWebFragment.saveFileInFlight = false;
                appWebFragment.L0(pendingSave, z ? null : "WRITE_FAILED");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$saveFileLauncher$1$3(AppWebPendingSave appWebPendingSave, Context context, AppWebViewModel.Command.SaveFile saveFile, Uri uri, WeakReference<AppWebFragment> weakReference, AppWebFragment.PendingSave pendingSave, Continuation<? super AppWebFragment$saveFileLauncher$1$3> continuation) {
        super(2, continuation);
        this.$staged = appWebPendingSave;
        this.$context = context;
        this.$command = saveFile;
        this.$uri = uri;
        this.$fragmentRef = weakReference;
        this.$request = pendingSave;
    }

    public static final byte[] d(AppWebViewModel.Command.SaveFile saveFile) {
        return AppWebBridge.INSTANCE.decodeFile(saveFile.getBase64());
    }

    public static final OutputStream e(Context context, Uri uri) {
        return context.getContentResolver().openOutputStream(uri, "w");
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$saveFileLauncher$1$3(this.$staged, this.$context, this.$command, this.$uri, this.$fragmentRef, this.$request, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean zWriteSelected;
        File fileStagedFile;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                AppWebPendingSave.Companion companion = AppWebPendingSave.INSTANCE;
                AppWebPendingSave appWebPendingSave = this.$staged;
                if (appWebPendingSave != null) {
                    File cacheDir = this.$context.getCacheDir();
                    Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
                    fileStagedFile = companion.stagedFile(cacheDir, appWebPendingSave.getStagedName());
                } else {
                    fileStagedFile = null;
                }
                final AppWebViewModel.Command.SaveFile saveFile = this.$command;
                Function0<byte[]> function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.o1
                    public final Object invoke() {
                        return AppWebFragment$saveFileLauncher$1$3.d(saveFile);
                    }
                };
                final Context context = this.$context;
                final Uri uri = this.$uri;
                zWriteSelected = companion.writeSelected(fileStagedFile, function0, new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.p1
                    public final Object invoke() {
                        return AppWebFragment$saveFileLauncher$1$3.e(context, uri);
                    }
                });
            } catch (Exception e) {
                LogUtils.INSTANCE.warnInfo("AppWebFragment", "save document failed: " + e.getClass().getSimpleName());
                zWriteSelected = false;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$fragmentRef, this.$request, zWriteSelected, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
