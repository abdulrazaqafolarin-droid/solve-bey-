package cn.jiguang.commons.a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class br extends Handler {
    final /* synthetic */ bl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(bl blVar, Looper looper) {
        super(looper);
        this.a = blVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        bl.a(this.a, message);
    }
}
