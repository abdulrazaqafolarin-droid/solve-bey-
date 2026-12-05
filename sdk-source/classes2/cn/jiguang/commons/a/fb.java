package cn.jiguang.commons.a;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fb implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ BluetoothAdapter b;
    final /* synthetic */ ey c;

    public fb(ey eyVar, long j2, BluetoothAdapter bluetoothAdapter) {
        this.c = eyVar;
        this.a = j2;
        this.b = bluetoothAdapter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c.a.get()) {
            di.a("BluetoothScanner", "scan timeout after " + this.a + "ms");
            this.c.a(this.b);
        }
    }
}
