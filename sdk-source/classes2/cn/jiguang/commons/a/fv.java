package cn.jiguang.commons.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fv extends BroadcastReceiver {
    final /* synthetic */ fu a;

    public fv(fu fuVar) {
        this.a = fuVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        ei.a().a(new fw(this, action), ep.LIGHT_TASK);
    }
}
