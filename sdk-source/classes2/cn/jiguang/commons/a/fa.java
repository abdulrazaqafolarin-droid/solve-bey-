package cn.jiguang.commons.a;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fa implements BluetoothAdapter.LeScanCallback {
    final /* synthetic */ ey a;

    public fa(ey eyVar) {
        this.a = eyVar;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public final void onLeScan(BluetoothDevice bluetoothDevice, int i2, byte[] bArr) {
        if (!this.a.a.get() || bluetoothDevice == null) {
            return;
        }
        this.a.b.offer(new fi(bluetoothDevice, i2, bArr));
    }
}
