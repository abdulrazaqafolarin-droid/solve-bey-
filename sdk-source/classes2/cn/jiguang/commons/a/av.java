package cn.jiguang.commons.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class av implements Callable<i> {
    final /* synthetic */ int a;
    final /* synthetic */ au b;

    public av(au auVar, int i2) {
        this.b = auVar;
        this.a = i2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ i call() {
        di.a("DataCollectionController", "create control state:" + this.a);
        i iVar = new i();
        iVar.c = 0L;
        iVar.e = 0;
        return iVar;
    }
}
