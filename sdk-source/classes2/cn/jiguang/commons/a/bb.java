package cn.jiguang.commons.a;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class bb implements Callable<Object> {
    final /* synthetic */ int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ Object[] c;
    final /* synthetic */ ba d;

    public bb(ba baVar, int i2, boolean z, Object[] objArr) {
        this.d = baVar;
        this.a = i2;
        this.b = z;
        this.c = objArr;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ba baVar = this.d;
        int i2 = this.a;
        boolean z = this.b;
        Object[] objArr = this.c;
        Object objA = baVar.a(i2, z);
        di.a("DeviceDataCollector", "dc:" + this.a + ",v=" + id.a(objA));
        x.a().a(this.a, objA);
        return objA;
    }
}
