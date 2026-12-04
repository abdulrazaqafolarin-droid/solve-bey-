package com.mathsolvenow.libbaseimpl.weight.loadCallBack;

import android.content.Context;
import android.view.View;
import com.kingja.loadsir.callback.Callback;
import com.mathsolvenow.libbaseimpl.R;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadingCallback.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/weight/loadCallBack/LoadingCallback;", "Lcom/kingja/loadsir/callback/Callback;", "<init>", "()V", "onCreateView", "", "onReloadEvent", "", "context", "Landroid/content/Context;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadingCallback extends Callback {
    @Override // com.kingja.loadsir.callback.Callback
    public int onCreateView() {
        return R.layout.impl_layout_loading;
    }

    @Override // com.kingja.loadsir.callback.Callback
    public boolean onReloadEvent(@Nullable Context context, @Nullable View view) {
        return true;
    }
}
