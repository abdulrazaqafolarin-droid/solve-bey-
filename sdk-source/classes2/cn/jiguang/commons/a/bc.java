package cn.jiguang.commons.a;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bc implements Callable<FutureTask<Object>> {
    final /* synthetic */ int a;
    final /* synthetic */ FutureTask b;
    final /* synthetic */ ba c;

    public bc(ba baVar, int i2, FutureTask futureTask) {
        this.c = baVar;
        this.a = i2;
        this.b = futureTask;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ FutureTask<Object> call() {
        di.a("DeviceDataCollector", "cc:new:" + this.a);
        return this.b;
    }
}
