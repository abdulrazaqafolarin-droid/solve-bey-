package com.mathsolvenow.libbase;

import android.app.Application;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Ktx.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001b\u0010\u0000\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"appContext", "Landroid/app/Application;", "getAppContext", "()Landroid/app/Application;", "appContext$delegate", "Lkotlin/Lazy;", "libbase_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KtxKt {

    @NotNull
    private static final Lazy appContext$delegate = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.libbase.a
        public final Object invoke() {
            return KtxKt.appContext_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Application appContext_delegate$lambda$0() {
        return Ktx.INSTANCE.getApp();
    }

    @NotNull
    public static final Application getAppContext() {
        return (Application) appContext$delegate.getValue();
    }
}
