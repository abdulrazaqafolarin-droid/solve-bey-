package com.mathsolvenow.panda.ui.vip;

import android.view.View;
import com.kingja.loadsir.callback.Callback;
import java.io.Serializable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final /* synthetic */ class m implements Callback.OnReloadListener, Serializable {
    public final /* synthetic */ VipBuyFragment a;

    public /* synthetic */ m(VipBuyFragment vipBuyFragment) {
        this.a = vipBuyFragment;
    }

    @Override // com.kingja.loadsir.callback.Callback.OnReloadListener
    public final void onReload(View view) {
        VipBuyFragment.Q(this.a, view);
    }
}
