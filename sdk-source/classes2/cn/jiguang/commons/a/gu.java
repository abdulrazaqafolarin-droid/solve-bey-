package cn.jiguang.commons.a;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkRequest;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"MissingPermission"})
public final class gu {
    private final BluetoothManager a;
    private final ey b;
    private final ev c;
    private final eu d;
    private volatile boolean e;
    private final AtomicBoolean f;

    private gu() {
        this.e = false;
        this.f = new AtomicBoolean(false);
        Context contextA = gy.a();
        this.a = contextA != null ? (BluetoothManager) contextA.getSystemService("bluetooth") : null;
        ev evVar = new ev();
        this.c = evVar;
        this.d = new eu(evVar);
        this.b = new ey();
    }

    public static gu a() {
        return gv.a;
    }

    private BluetoothAdapter c() {
        BluetoothManager bluetoothManager = this.a;
        if (bluetoothManager != null) {
            return bluetoothManager.getAdapter();
        }
        return null;
    }

    private void d() {
        try {
            BluetoothAdapter bluetoothAdapterC = c();
            if (bluetoothAdapterC != null) {
                this.b.a(bluetoothAdapterC);
                this.c.a(bluetoothAdapterC);
            }
            this.e = false;
            di.a("BluetoothUtils", "all resources cleaned up");
        } catch (Throwable th) {
            di.d("BluetoothUtils", "cleanup failed: " + th.getMessage());
        }
    }

    public final void b() {
        this.b.a();
    }

    public /* synthetic */ gu(byte b) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x0143  */
    public final void a(fg fgVar, boolean z) {
        boolean z2;
        boolean z3;
        String str;
        BluetoothManager bluetoothManager;
        boolean z4;
        if (!this.f.compareAndSet(false, true)) {
            di.d("BluetoothUtils", "ble collecting, skip");
            return;
        }
        di.a("BluetoothUtils", "============= START BLUETOOTH SCAN =============");
        BluetoothAdapter bluetoothAdapterC = c();
        if (bluetoothAdapterC == null) {
            di.d("BluetoothUtils", "bluetooth adapter is null");
        } else {
            if (bluetoothAdapterC.isEnabled()) {
                try {
                    BluetoothAdapter bluetoothAdapterC2 = c();
                    if (bluetoothAdapterC2 == null) {
                        di.d("BluetoothUtils", "bluetooth adapter is null");
                        fgVar.a("bluetooth adapter is null");
                        d();
                        this.f.set(false);
                        return;
                    }
                    boolean zA = hv.a("android.permission.BLUETOOTH");
                    boolean zA2 = hv.a("android.permission.BLUETOOTH_ADMIN");
                    boolean zA3 = hv.a();
                    int i2 = Build.VERSION.SDK_INT;
                    boolean z5 = i2 >= 31 && hv.a("android.permission.BLUETOOTH_SCAN");
                    boolean z6 = i2 >= 31 && hv.a("android.permission.BLUETOOTH_CONNECT");
                    boolean z7 = zA && zA2;
                    di.a("BluetoothUtils", "permission state: bt=" + zA + ", btAdmin=" + zA2 + ", location=" + zA3 + ", btScan=" + z5 + ", btConnect=" + z6 + ", sdk=" + i2);
                    boolean zA4 = au.a().a(2403, z);
                    boolean zA5 = au.a().a(2404, z);
                    boolean zA6 = au.a().a(2401, z);
                    boolean zA7 = au.a().a(2402, z);
                    boolean z8 = zA4 && a(z7, z6);
                    boolean z9 = zA5 && a(z7, z6);
                    if (zA6) {
                        if (i2 >= 31) {
                            z4 = z5;
                        } else {
                            z4 = z7 && zA3;
                        }
                        if (z4) {
                            Context contextA = gy.a();
                            if (contextA == null ? false : contextA.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (zA7) {
                        if (i2 < 31) {
                            z5 = z7 && zA3;
                        }
                        if (z5) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    a("bonded", z8, 2403);
                    a("connected", z9, 2404);
                    a("ble_scan", z2, 2401);
                    a("classic_scan", z3, 2402);
                    if (!z8 && !z9 && !z2 && !z3) {
                        di.d("BluetoothUtils", "all bluetooth sources disabled by config or permission");
                        fgVar.a("all bluetooth sources disabled");
                        d();
                        this.f.set(false);
                        return;
                    }
                    if ((z8 || z9) && !this.e) {
                        try {
                            Context contextA2 = gy.a();
                            if (contextA2 != null) {
                                this.c.a(contextA2, bluetoothAdapterC2);
                                this.e = true;
                                di.a("BluetoothUtils", "profile manager initialized");
                            }
                        } catch (SecurityException e) {
                            str = "init profile failed:perm:" + e.getMessage();
                            di.d("BluetoothUtils", str);
                        } catch (Throwable th) {
                            str = "init profile failed:" + th.getMessage();
                            di.d("BluetoothUtils", str);
                        }
                    }
                    this.d.a();
                    if (z8) {
                        this.d.a(bluetoothAdapterC2);
                    }
                    if (z9 && (bluetoothManager = this.a) != null) {
                        this.d.a(bluetoothManager);
                    }
                    if (!this.b.a(bluetoothAdapterC2, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, z2, z3)) {
                        di.d("BluetoothUtils", "start scan failed");
                        fgVar.a("start scan failed");
                        d();
                        this.f.set(false);
                        return;
                    }
                    if (!this.b.a(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS)) {
                        di.d("BluetoothUtils", "scan wait timeout");
                        this.b.a(bluetoothAdapterC2);
                    }
                    ConcurrentLinkedQueue<Object> concurrentLinkedQueueB = this.b.b();
                    int size = concurrentLinkedQueueB.size();
                    Iterator<Object> it = concurrentLinkedQueueB.iterator();
                    while (it.hasNext()) {
                        this.d.a(it.next());
                    }
                    di.a("BluetoothUtils", "processed " + size + " results, " + this.d.b());
                    fgVar.a(this.d.b(bluetoothAdapterC2));
                    d();
                    this.f.set(false);
                    return;
                } catch (Throwable th2) {
                    try {
                        di.d("BluetoothUtils", "scan task failed: " + th2.getMessage());
                        fgVar.a(th2.getMessage());
                        return;
                    } finally {
                        d();
                        this.f.set(false);
                    }
                }
            }
            di.d("BluetoothUtils", "bluetooth is not enabled");
        }
        di.a("BluetoothUtils", "prerequisites check failed");
        this.f.set(false);
        fgVar.a("prerequisites check failed");
    }

    private static void a(String str, boolean z, int i2) {
        di.a("BluetoothUtils", "source " + str + " enabled=" + z + ", configId=" + i2);
    }

    private static boolean a(boolean z, boolean z2) {
        return Build.VERSION.SDK_INT >= 31 ? z2 : z;
    }
}
