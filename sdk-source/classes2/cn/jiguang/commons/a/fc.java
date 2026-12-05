package cn.jiguang.commons.a;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class fc extends BroadcastReceiver {
    final /* synthetic */ ey a;

    public fc(ey eyVar) {
        this.a = eyVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (!"android.bluetooth.device.action.FOUND".equals(action)) {
            if ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                di.a("BluetoothScanner", "classic scan finished");
                return;
            }
            return;
        }
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
        BluetoothClass bluetoothClass = (BluetoothClass) intent.getParcelableExtra("android.bluetooth.device.extra.CLASS");
        String stringExtra = intent.getStringExtra("android.bluetooth.device.extra.NAME");
        if (bluetoothDevice != null) {
            this.a.b.offer(new fi(bluetoothDevice, shortExtra, null, bluetoothClass, stringExtra));
        }
    }
}
