package io.cloudx.sdk.internal.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import io.cloudx.sdk.internal.util.ThreadUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0012\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006!"}, d2 = {"Lio/cloudx/sdk/internal/util/ThreadUtils;", "", "<init>", "()V", "", "tag", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlinx/coroutines/CoroutineScope;", "createScope$sdk_release", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineDispatcher;)Lkotlinx/coroutines/CoroutineScope;", "createScope", "createMainScope", "(Ljava/lang/String;)Lkotlinx/coroutines/CoroutineScope;", "createIOScope", "Lkotlin/Function0;", "", "block", "runOnMain", "(Lkotlin/jvm/functions/Function0;)V", "a", "Lkotlinx/coroutines/CoroutineDispatcher;", "getMainDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "MainDispatcher", "b", "getIODispatcher", "IODispatcher", "Landroid/os/Handler;", "c", "Lkotlin/Lazy;", "()Landroid/os/Handler;", "mainHandler", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nThreadUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadUtils.kt\nio/cloudx/sdk/internal/util/ThreadUtils\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,106:1\n47#2,4:107\n*S KotlinDebug\n*F\n+ 1 ThreadUtils.kt\nio/cloudx/sdk/internal/util/ThreadUtils\n*L\n42#1:107,4\n*E\n"})
public final class ThreadUtils {

    @NotNull
    public static final ThreadUtils INSTANCE = new ThreadUtils();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineDispatcher MainDispatcher = Dispatchers.getMain();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineDispatcher IODispatcher = Dispatchers.getIO();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mainHandler = LazyKt.lazy(new Function0() { // from class: d2.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThreadUtils.d();
        }
    });

    public static /* synthetic */ CoroutineScope createScope$sdk_release$default(ThreadUtils threadUtils, String str, CoroutineDispatcher coroutineDispatcher, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineDispatcher = MainDispatcher;
        }
        return threadUtils.createScope$sdk_release(str, coroutineDispatcher);
    }

    public static final Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public static final void e(Function0 function0) {
        function0.invoke();
    }

    public final Handler c() {
        return (Handler) mainHandler.getValue();
    }

    @NotNull
    public final CoroutineScope createIOScope(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return createScope$sdk_release(tag, IODispatcher);
    }

    @NotNull
    public final CoroutineScope createMainScope(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return createScope$sdk_release(tag, MainDispatcher);
    }

    @NotNull
    public final CoroutineScope createScope$sdk_release(@NotNull String tag, @NotNull CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(dispatcher).plus(new ThreadUtils$createScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, tag)));
    }

    @NotNull
    public final CoroutineDispatcher getIODispatcher() {
        return IODispatcher;
    }

    @NotNull
    public final CoroutineDispatcher getMainDispatcher() {
        return MainDispatcher;
    }

    public final void runOnMain(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            c().post(new Runnable() { // from class: d2.b
                @Override // java.lang.Runnable
                public final void run() {
                    ThreadUtils.e(block);
                }
            });
        }
    }
}
