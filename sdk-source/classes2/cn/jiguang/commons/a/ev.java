package cn.jiguang.commons.a;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"MissingPermission"})
public final class ev {
    private volatile CountDownLatch c;
    private final AtomicReference<BluetoothA2dp> a = new AtomicReference<>();
    private final AtomicReference<BluetoothHeadset> b = new AtomicReference<>();
    private final BluetoothProfile.ServiceListener d = new ew(this);

    public final int a(BluetoothDevice bluetoothDevice) {
        BluetoothA2dp bluetoothA2dp = this.a.get();
        if (bluetoothA2dp == null || bluetoothDevice == null) {
            return 0;
        }
        try {
            return bluetoothA2dp.getConnectionState(bluetoothDevice);
        } catch (Throwable th) {
            di.d("BluetoothProfileManager", "get A2DP state failed: " + th.getMessage());
            return 0;
        }
    }

    public final int b(BluetoothDevice bluetoothDevice) {
        BluetoothHeadset bluetoothHeadset = this.b.get();
        if (bluetoothHeadset == null || bluetoothDevice == null) {
            return 0;
        }
        try {
            return bluetoothHeadset.getConnectionState(bluetoothDevice);
        } catch (Throwable th) {
            di.d("BluetoothProfileManager", "get headset state failed: " + th.getMessage());
            return 0;
        }
    }

    public final List<BluetoothDevice> a() {
        ArrayList arrayList = new ArrayList();
        BluetoothA2dp bluetoothA2dp = this.a.get();
        if (bluetoothA2dp != null) {
            try {
                List<BluetoothDevice> connectedDevices = bluetoothA2dp.getConnectedDevices();
                if (connectedDevices != null) {
                    arrayList.addAll(connectedDevices);
                }
            } catch (Throwable th) {
                di.d("BluetoothProfileManager", "get A2DP connected devices failed: " + th.getMessage());
            }
        }
        BluetoothHeadset bluetoothHeadset = this.b.get();
        if (bluetoothHeadset != null) {
            try {
                List<BluetoothDevice> connectedDevices2 = bluetoothHeadset.getConnectedDevices();
                if (connectedDevices2 != null) {
                    for (BluetoothDevice bluetoothDevice : connectedDevices2) {
                        if (!arrayList.contains(bluetoothDevice)) {
                            arrayList.add(bluetoothDevice);
                        }
                    }
                }
            } catch (Throwable th2) {
                di.d("BluetoothProfileManager", "get headset connected devices failed: " + th2.getMessage());
            }
        }
        return arrayList;
    }

    public final void a(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter != null) {
            BluetoothA2dp andSet = this.a.getAndSet(null);
            if (andSet != null) {
                try {
                    bluetoothAdapter.closeProfileProxy(2, andSet);
                } catch (Throwable th) {
                    di.d("BluetoothProfileManager", "close A2DP proxy failed: " + th.getMessage());
                }
            }
            BluetoothHeadset andSet2 = this.b.getAndSet(null);
            if (andSet2 != null) {
                try {
                    bluetoothAdapter.closeProfileProxy(1, andSet2);
                } catch (Throwable th2) {
                    di.d("BluetoothProfileManager", "close headset proxy failed: " + th2.getMessage());
                }
            }
            di.a("BluetoothProfileManager", "profile proxies closed");
        }
    }

    public final void a(Context context, BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null || context == null) {
            return;
        }
        this.c = new CountDownLatch(2);
        bluetoothAdapter.getProfileProxy(context, this.d, 2);
        bluetoothAdapter.getProfileProxy(context, this.d, 1);
        di.a("BluetoothProfileManager", "profile proxies requested");
        try {
            di.a("BluetoothProfileManager", "profile proxies ready: " + this.c.await(3000L, TimeUnit.MILLISECONDS));
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            di.d("BluetoothProfileManager", "profile wait interrupted");
        }
    }
}
