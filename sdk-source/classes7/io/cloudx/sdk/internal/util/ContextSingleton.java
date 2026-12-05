package io.cloudx.sdk.internal.util;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContextSingleton.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/util/ContextSingleton;", "T", "", "Lkotlin/Function1;", "Landroid/content/Context;", "factory", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "context", "get", "(Landroid/content/Context;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "instance", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContextSingleton<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Context, T> factory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public volatile T instance;

    /* JADX WARN: Multi-variable type inference failed */
    public ContextSingleton(@NotNull Function1<? super Context, ? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.factory = factory;
    }

    public final T get(@NotNull Context context) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(context, "context");
        T t = this.instance;
        if (t != null) {
            return t;
        }
        synchronized (this) {
            tInvoke = this.instance;
            if (tInvoke == null) {
                Function1<Context, T> function1 = this.factory;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                tInvoke = function1.invoke(applicationContext);
                this.instance = tInvoke;
            }
        }
        return tInvoke;
    }
}
