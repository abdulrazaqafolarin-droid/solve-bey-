package com.mathsolvenow.libbase.ext.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.mathsolvenow.libbase.callback.livedata.BooleanLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KtxAppLifeObserver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0003J\b\u0010\u000b\u001a\u00020\nH\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/libbase/ext/lifecycle/KtxAppLifeObserver;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "isForeground", "Lcom/mathsolvenow/libbase/callback/livedata/BooleanLiveData;", "()Lcom/mathsolvenow/libbase/callback/livedata/BooleanLiveData;", "setForeground", "(Lcom/mathsolvenow/libbase/callback/livedata/BooleanLiveData;)V", "onForeground", "", "onBackground", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KtxAppLifeObserver implements LifecycleObserver {

    @NotNull
    public static final KtxAppLifeObserver INSTANCE = new KtxAppLifeObserver();

    @NotNull
    private static BooleanLiveData isForeground = new BooleanLiveData();

    private KtxAppLifeObserver() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onBackground() {
        isForeground.setValue(Boolean.FALSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onForeground() {
        isForeground.setValue(Boolean.TRUE);
    }

    @NotNull
    public final BooleanLiveData isForeground() {
        return isForeground;
    }

    public final void setForeground(@NotNull BooleanLiveData booleanLiveData) {
        Intrinsics.checkNotNullParameter(booleanLiveData, "<set-?>");
        isForeground = booleanLiveData;
    }
}
