package cn.jiguang.commons.a;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ez extends ScanCallback {
    final /* synthetic */ ey a;

    public ez(ey eyVar) {
        this.a = eyVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List<ScanResult> list) {
        if (!this.a.a.get() || list == null || list.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = list.size();
        if (size != this.a.f137i || jCurrentTimeMillis - this.a.f136h >= 200) {
            this.a.f136h = jCurrentTimeMillis;
            this.a.f137i = size;
            int i2 = 0;
            for (ScanResult scanResult : list) {
                if (scanResult != null && scanResult.getDevice() != null && this.a.b.offer(scanResult)) {
                    i2++;
                }
            }
            di.a("BluetoothScanner", "batch:" + i2 + ",total:" + this.a.b.size());
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i2) {
        di.d("BluetoothScanner", "ble scan failed:" + i2);
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) this.a.d.get();
        if (bluetoothAdapter != null) {
            this.a.a(bluetoothAdapter);
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i2, ScanResult scanResult) {
        if (!this.a.a.get() || scanResult == null || scanResult.getDevice() == null) {
            return;
        }
        this.a.b.offer(scanResult);
    }
}
