package cn.jiguang.commons.a;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.extractor.ogg.OggPageHeader;
import androidx.work.WorkRequest;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"MissingPermission"})
public final class ey {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile long f136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private HandlerThread f138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile Handler f139k;
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final ConcurrentLinkedQueue<Object> b = new ConcurrentLinkedQueue<>();
    private final AtomicReference<BroadcastReceiver> c = new AtomicReference<>();
    private final AtomicReference<BluetoothAdapter> d = new AtomicReference<>();
    private final Object e = new Object();
    private volatile boolean f = false;
    private final ScanCallback l = new ez(this);
    private final BluetoothAdapter.LeScanCallback m = new fa(this);

    public final ConcurrentLinkedQueue<Object> b() {
        return this.b;
    }

    private synchronized Handler c() {
        try {
            HandlerThread handlerThread = this.f138j;
            if (handlerThread == null || !handlerThread.isAlive()) {
                HandlerThread handlerThread2 = new HandlerThread("jg_bt_scan");
                this.f138j = handlerThread2;
                handlerThread2.start();
                this.f139k = new Handler(this.f138j.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f139k;
    }

    private synchronized void d() {
        try {
            if (this.f139k != null) {
                this.f139k.removeCallbacksAndMessages(null);
                this.f139k = null;
            }
            HandlerThread handlerThread = this.f138j;
            if (handlerThread != null) {
                handlerThread.quit();
                this.f138j = null;
            }
            this.b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void e() {
        BroadcastReceiver andSet;
        Context contextA = gy.a();
        if (contextA == null || (andSet = this.c.getAndSet(null)) == null) {
            return;
        }
        contextA.unregisterReceiver(andSet);
    }

    public final void a() {
        BluetoothAdapter bluetoothAdapter = this.d.get();
        if (bluetoothAdapter != null) {
            a(bluetoothAdapter);
        } else {
            this.a.set(false);
            e();
            synchronized (this.e) {
                this.f = true;
                this.e.notifyAll();
            }
        }
        d();
    }

    public final void a(BluetoothAdapter bluetoothAdapter) {
        if (this.a.compareAndSet(true, false)) {
            if (this.f135g != null && this.f139k != null) {
                this.f139k.removeCallbacks(this.f135g);
            }
            try {
                BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    try {
                        bluetoothLeScanner.flushPendingScanResults(this.l);
                    } catch (Throwable th) {
                        di.d("BluetoothScanner", "flush failed:" + th.getMessage());
                    }
                    bluetoothLeScanner.stopScan(this.l);
                }
                if (bluetoothAdapter.isDiscovering()) {
                    bluetoothAdapter.cancelDiscovery();
                }
                e();
                di.a("BluetoothScanner", "all scans stopped, results:" + this.b.size());
                synchronized (this.e) {
                    this.f = true;
                    this.e.notifyAll();
                }
            } catch (Throwable th2) {
                try {
                    di.d("BluetoothScanner", "stop scan failed:" + th2.getMessage());
                } finally {
                    synchronized (this.e) {
                        this.f = true;
                        this.e.notifyAll();
                    }
                }
            }
        }
    }

    public final boolean a(long j2) {
        synchronized (this.e) {
            if (this.f) {
                return true;
            }
            try {
                this.e.wait(32000L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            return this.f;
        }
    }

    public final boolean a(BluetoothAdapter bluetoothAdapter, long j2, boolean z, boolean z2) {
        Context contextA;
        if (!this.a.compareAndSet(false, true)) {
            di.d("BluetoothScanner", "scan already in progress");
            return false;
        }
        try {
            this.d.set(bluetoothAdapter);
            this.b.clear();
            this.f136h = 0L;
            this.f137i = -1;
            synchronized (this.e) {
                this.f = false;
            }
            if (!z && !z2) {
                di.a("BluetoothScanner", "no scan sources enabled, skip");
                this.a.set(false);
                synchronized (this.e) {
                    this.f = true;
                    this.e.notifyAll();
                }
                return true;
            }
            if (z2 && (contextA = gy.a()) != null && this.c.get() == null) {
                fc fcVar = new fc(this);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.bluetooth.device.action.FOUND");
                intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
                try {
                    hw.a(contextA, fcVar, intentFilter, null, c(), true);
                    this.c.set(fcVar);
                } catch (Throwable th) {
                    di.d("BluetoothScanner", "register receiver failed:" + th.getMessage());
                }
            }
            if (z) {
                BluetoothLeScanner bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
                if (bluetoothLeScanner != null) {
                    ScanSettings.Builder reportDelay = new ScanSettings.Builder().setScanMode(2).setReportDelay(1000L);
                    reportDelay.setMatchMode(1).setNumOfMatches(3);
                    reportDelay.setLegacy(false).setPhy(OggPageHeader.MAX_SEGMENT_COUNT);
                    bluetoothLeScanner.startScan((List<ScanFilter>) null, reportDelay.build(), this.l);
                    di.a("BluetoothScanner", "ble scan started");
                } else {
                    di.d("BluetoothScanner", "ble scanner is null");
                }
            }
            if (z2) {
                if (bluetoothAdapter.isDiscovering()) {
                    bluetoothAdapter.cancelDiscovery();
                }
                bluetoothAdapter.startDiscovery();
                di.a("BluetoothScanner", "classic scan started");
            }
            this.f135g = new fb(this, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, bluetoothAdapter);
            c().postDelayed(this.f135g, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            return true;
        } catch (Throwable th2) {
            di.d("BluetoothScanner", "start scan failed:" + th2.getMessage());
            a(bluetoothAdapter);
            return false;
        }
        di.d("BluetoothScanner", "start scan failed:" + th2.getMessage());
        a(bluetoothAdapter);
        return false;
    }
}
