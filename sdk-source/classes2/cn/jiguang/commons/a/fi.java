package cn.jiguang.commons.a;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fi {
    public final BluetoothDevice a;
    public final int b;
    public final byte[] c;
    public final BluetoothClass d;
    public final String e;

    public fi(BluetoothDevice bluetoothDevice, int i2, byte[] bArr) {
        this(bluetoothDevice, i2, bArr, null, null);
    }

    public fi(BluetoothDevice bluetoothDevice, int i2, byte[] bArr, BluetoothClass bluetoothClass, String str) {
        this.a = bluetoothDevice;
        this.b = i2;
        this.c = bArr;
        this.d = bluetoothClass;
        this.e = str;
    }
}
