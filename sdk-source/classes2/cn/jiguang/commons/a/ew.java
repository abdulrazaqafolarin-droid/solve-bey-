package cn.jiguang.commons.a;

import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ew implements BluetoothProfile.ServiceListener {
    final /* synthetic */ ev a;

    public ew(ev evVar) {
        this.a = evVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i2, BluetoothProfile bluetoothProfile) {
        String str;
        if (i2 != 1) {
            if (i2 == 2) {
                this.a.a.set((BluetoothA2dp) bluetoothProfile);
                str = "A2DP profile connected";
            }
            if (this.a.c != null) {
                this.a.c.countDown();
            }
        }
        this.a.b.set((BluetoothHeadset) bluetoothProfile);
        str = "headset profile connected";
        di.a("BluetoothProfileManager", str);
        if (this.a.c != null) {
            this.a.c.countDown();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i2) {
        if (i2 == 1) {
            this.a.b.set(null);
            di.a("BluetoothProfileManager", "headset profile disconnected");
        } else {
            if (i2 != 2) {
                return;
            }
            this.a.a.set(null);
            di.a("BluetoothProfileManager", "A2DP profile disconnected");
        }
    }
}
