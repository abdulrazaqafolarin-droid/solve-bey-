package com.mathsolvenow.libbaseimpl.ext;

import android.view.View;
import com.kingja.loadsir.callback.Callback;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final /* synthetic */ class n implements Callback.OnReloadListener, Serializable {
    public final /* synthetic */ Function0 a;

    public /* synthetic */ n(Function0 function0) {
        this.a = function0;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public final void onReload(View view) {
        this.a.invoke();
    }
}
