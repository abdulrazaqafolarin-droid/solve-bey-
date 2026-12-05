package cn.jiguang.commons.a;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import android.os.ParcelUuid;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import androidx.profileinstaller.ProfileVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@SuppressLint({"MissingPermission"})
public final class eu {
    private final ConcurrentHashMap<String, u> a = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, u> b = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, u> c = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, u> d = new ConcurrentHashMap<>();
    private final AtomicBoolean e = new AtomicBoolean(false);
    private final ev f;

    public eu(ev evVar) {
        this.f = evVar;
    }

    private u a(BluetoothDevice bluetoothDevice) {
        String alias;
        if (bluetoothDevice == null) {
            return null;
        }
        try {
            u uVar = new u();
            uVar.a(bluetoothDevice.getAddress());
            uVar.b(bluetoothDevice.getName() != null ? bluetoothDevice.getName() : "");
            uVar.c(bluetoothDevice.getBondState());
            uVar.f(bluetoothDevice.getType());
            BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
            if (bluetoothClass != null) {
                uVar.b(bluetoothClass.getDeviceClass());
                fd.a(uVar, bluetoothDevice, bluetoothClass);
            }
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            if (uuids != null) {
                for (ParcelUuid parcelUuid : uuids) {
                    if (parcelUuid != null) {
                        uVar.c(parcelUuid.toString());
                    }
                }
            }
            int iA = this.f.a(bluetoothDevice);
            if (iA == 2 && uVar.b() == 0) {
                uVar.a(8);
            }
            int iB = this.f.b(bluetoothDevice);
            if (iB == 2 && uVar.b() == 0) {
                uVar.a(1);
            }
            if (Build.VERSION.SDK_INT >= 30 && (alias = bluetoothDevice.getAlias()) != null) {
                uVar.d(alias);
            }
            ArrayList arrayList = new ArrayList();
            if (bluetoothClass != null) {
                if (bluetoothClass.hasService(2097152)) {
                    arrayList.add(1);
                }
                if (bluetoothClass.hasService(4194304)) {
                    arrayList.add(2);
                }
                if (bluetoothClass.hasService(131072)) {
                    arrayList.add(3);
                }
                if (bluetoothClass.hasService(ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES)) {
                    arrayList.add(4);
                }
                if (bluetoothClass.hasService(524288)) {
                    arrayList.add(5);
                }
                if (bluetoothClass.hasService(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST)) {
                    arrayList.add(6);
                }
                if (bluetoothClass.hasService(8192)) {
                    arrayList.add(7);
                }
                if (bluetoothClass.hasService(ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION)) {
                    arrayList.add(8);
                }
                if (bluetoothClass.hasService(8388608)) {
                    arrayList.add(9);
                }
            }
            if (iA == 2) {
                arrayList.add(11);
            }
            if (iB == 2) {
                arrayList.add(12);
            }
            uVar.a(arrayList);
            return uVar;
        } catch (Throwable th) {
            di.d("BluetoothDeviceManager", "create peripheral failed:" + th.getMessage());
            return null;
        }
    }

    public final g b(BluetoothAdapter bluetoothAdapter) {
        g gVar = new g();
        if (bluetoothAdapter != null) {
            gVar.a(bluetoothAdapter.getName() != null ? bluetoothAdapter.getName() : "");
            gVar.b(bluetoothAdapter.getAddress() != null ? bluetoothAdapter.getAddress() : "");
            gVar.a(bluetoothAdapter.getScanMode());
            gVar.b(bluetoothAdapter.getState());
            gVar.c(bluetoothAdapter.isLe2MPhySupported() ? 1 : 0);
            gVar.d(bluetoothAdapter.isLeCodedPhySupported() ? 1 : 0);
            gVar.e(bluetoothAdapter.isLeExtendedAdvertisingSupported() ? 1 : 0);
            gVar.f(bluetoothAdapter.getLeMaximumAdvertisingDataLength());
        }
        Iterator<u> it = this.c.values().iterator();
        while (it.hasNext()) {
            gVar.a(it.next());
        }
        Iterator<u> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            gVar.a(it2.next());
        }
        Iterator<u> it3 = this.b.values().iterator();
        while (it3.hasNext()) {
            gVar.a(it3.next());
        }
        Iterator<u> it4 = this.d.values().iterator();
        while (it4.hasNext()) {
            gVar.a(it4.next());
        }
        return gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private u a(ScanResult scanResult, boolean z) {
        u uVarA;
        List<ParcelUuid> serviceSolicitationUuids;
        int i2;
        String alias;
        if (scanResult != null && scanResult.getDevice() != null) {
            try {
                BluetoothDevice device = scanResult.getDevice();
                if (z) {
                    uVarA = new u();
                    uVarA.a(device.getAddress());
                } else {
                    uVarA = a(device);
                    if (uVarA == null) {
                        return null;
                    }
                }
                uVarA.d(scanResult.getRssi());
                if (!z) {
                    uVarA.f(device.getType());
                    if (Build.VERSION.SDK_INT >= 30 && (alias = device.getAlias()) != null) {
                        uVarA.d(alias);
                    }
                }
                int i3 = 0;
                uVarA.i(scanResult.isLegacy() ? 1 : 0);
                uVarA.e(String.valueOf(scanResult.getAdvertisingSid()));
                uVarA.j(scanResult.getPeriodicAdvertisingInterval());
                uVarA.k(scanResult.getDataStatus());
                if (scanResult.getTxPower() != 127) {
                    uVarA.g(scanResult.getTxPower());
                }
                ScanRecord scanRecord = scanResult.getScanRecord();
                if (scanRecord != null) {
                    if (z && scanRecord.getDeviceName() != null) {
                        uVarA.b(scanRecord.getDeviceName());
                    }
                    j jVarH = uVarA.h();
                    if (jVarH == null) {
                        jVarH = new j();
                        uVarA.a(jVarH);
                    }
                    jVarH.a(scanRecord.getAdvertiseFlags());
                    jVarH.a(scanRecord.getDeviceName() != null ? scanRecord.getDeviceName() : "");
                    jVarH.b(scanRecord.getTxPowerLevel());
                    SparseArray<byte[]> manufacturerSpecificData = scanRecord.getManufacturerSpecificData();
                    if (manufacturerSpecificData != null) {
                        ArrayList arrayList = new ArrayList();
                        StringBuilder sb = new StringBuilder();
                        for (int i4 = 0; i4 < manufacturerSpecificData.size(); i4++) {
                            arrayList.add(Integer.valueOf(manufacturerSpecificData.keyAt(i4)));
                            if (sb.length() > 0) {
                                sb.append(";");
                            }
                            sb.append(String.format("%04x", Integer.valueOf(manufacturerSpecificData.keyAt(i4))));
                            sb.append(":");
                            byte[] bArrValueAt = manufacturerSpecificData.valueAt(i4);
                            if (bArrValueAt != null) {
                                sb.append(a(bArrValueAt));
                            }
                        }
                        jVarH.a(arrayList);
                        uVarA.f(sb.toString());
                    }
                    byte[] bytes = scanRecord.getBytes();
                    if (bytes != null) {
                        while (i3 < bytes.length - 1 && (i2 = bytes[i3] & 255) != 0 && i3 + i2 < bytes.length) {
                            if ((bytes[i3 + 1] & 255) == 25 && i2 >= 3) {
                                uVarA.h(((bytes[i3 + 3] & 255) << 8) | (bytes[i3 + 2] & 255));
                                break;
                            }
                            i3 += i2 + 1;
                        }
                    }
                    List<ParcelUuid> serviceUuids = scanRecord.getServiceUuids();
                    if (serviceUuids != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (ParcelUuid parcelUuid : serviceUuids) {
                            if (parcelUuid != null) {
                                arrayList2.add(parcelUuid.toString());
                            }
                        }
                        jVarH.b(arrayList2);
                    }
                    Map<ParcelUuid, byte[]> serviceData = scanRecord.getServiceData();
                    if (serviceData != null && !serviceData.isEmpty()) {
                        StringBuilder sb2 = new StringBuilder();
                        for (Map.Entry<ParcelUuid, byte[]> entry : serviceData.entrySet()) {
                            if (sb2.length() > 0) {
                                sb2.append(";");
                            }
                            sb2.append(entry.getKey().toString());
                            sb2.append(":");
                            if (entry.getValue() != null) {
                                sb2.append(a(entry.getValue()));
                            }
                        }
                        jVarH.b(sb2.toString());
                    }
                    if (Build.VERSION.SDK_INT >= 29 && (serviceSolicitationUuids = scanRecord.getServiceSolicitationUuids()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        for (ParcelUuid parcelUuid2 : serviceSolicitationUuids) {
                            if (parcelUuid2 != null) {
                                arrayList3.add(parcelUuid2.toString());
                            }
                        }
                        jVarH.c(arrayList3);
                    }
                    jVarH.c(scanResult.getPrimaryPhy());
                    jVarH.d(scanResult.getSecondaryPhy());
                    jVarH.e(scanResult.isConnectable() ? 1 : 0);
                    fe.a(scanResult, uVarA);
                }
                return uVarA;
            } catch (Throwable th) {
                di.d("BluetoothDeviceManager", "create peripheral from scan result failed:" + th.getMessage());
            }
        }
        return null;
    }

    public final String b() {
        return "ble:" + this.a.size() + ",classic:" + this.b.size() + ",bonded:" + this.c.size() + ",connected:" + this.d.size() + ",total:" + (this.a.size() + this.b.size() + this.c.size() + this.d.size());
    }

    private u a(fi fiVar) {
        BluetoothDevice bluetoothDevice;
        byte[] bArr;
        int i2;
        if (fiVar != null && (bluetoothDevice = fiVar.a) != null) {
            try {
                u uVarA = a(bluetoothDevice);
                if (uVarA != null) {
                    uVarA.d(fiVar.b);
                    BluetoothClass bluetoothClass = fiVar.d;
                    if (bluetoothClass != null) {
                        uVarA.b(bluetoothClass.getDeviceClass());
                        fd.a(uVarA, fiVar.a, fiVar.d);
                    }
                    String str = fiVar.e;
                    if (str != null && !str.isEmpty()) {
                        uVarA.b(fiVar.e);
                    }
                    byte[] bArr2 = fiVar.c;
                    if (bArr2 != null && bArr2.length > 2) {
                        int i3 = 0;
                        while (true) {
                            bArr = fiVar.c;
                            if (i3 >= bArr.length - 2 || (i2 = bArr[i3]) == 0) {
                                break;
                            }
                            int i4 = bArr[i3 + 1] & 255;
                            if ((i4 == 9 || i4 == 8) && i2 > 1 && i3 + i2 + 1 <= bArr.length) {
                                int i5 = i2 - 1;
                                byte[] bArr3 = new byte[i5];
                                System.arraycopy(bArr, i3 + 2, bArr3, 0, i5);
                                String str2 = new String(bArr3);
                                if (!TextUtils.isEmpty(str2)) {
                                    uVarA.b(str2);
                                }
                            }
                            i3 += i2 + 1;
                        }
                        fe.a(bArr, uVarA);
                    }
                }
                return uVarA;
            } catch (Throwable th) {
                di.d("BluetoothDeviceManager", "create peripheral from legacy result failed:" + th.getMessage());
            }
        }
        return null;
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public final void a() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.set(false);
    }

    public final void a(BluetoothAdapter bluetoothAdapter) {
        Set<BluetoothDevice> bondedDevices;
        if (!this.e.compareAndSet(false, true) || bluetoothAdapter == null || (bondedDevices = bluetoothAdapter.getBondedDevices()) == null) {
            return;
        }
        di.a("BluetoothDeviceManager", "bonded devices:" + bondedDevices.size());
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (bluetoothDevice != null) {
                try {
                    u uVarA = a(bluetoothDevice);
                    if (uVarA != null) {
                        uVarA.e(4);
                        this.c.put(bluetoothDevice.getAddress(), uVarA);
                    }
                } catch (Throwable th) {
                    di.d("BluetoothDeviceManager", "process bonded device failed:" + th.getMessage());
                }
            }
        }
    }

    public final void a(BluetoothManager bluetoothManager) {
        StringBuilder sb;
        u uVarA;
        if (bluetoothManager == null) {
            return;
        }
        int[] iArr = {7, 8};
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                List<BluetoothDevice> connectedDevices = bluetoothManager.getConnectedDevices(iArr[i2]);
                if (connectedDevices != null) {
                    for (BluetoothDevice bluetoothDevice : connectedDevices) {
                        if (bluetoothDevice != null && !this.d.containsKey(bluetoothDevice.getAddress()) && (uVarA = a(bluetoothDevice)) != null) {
                            uVarA.e(8);
                            uVarA.l(2);
                            this.d.put(bluetoothDevice.getAddress(), uVarA);
                        }
                    }
                }
            } catch (SecurityException e) {
                e = e;
                sb = new StringBuilder("get connected devices failed:perm:");
                sb.append(e.getMessage());
                di.d("BluetoothDeviceManager", sb.toString());
            } catch (Throwable th) {
                e = th;
                sb = new StringBuilder("get connected devices failed:");
                sb.append(e.getMessage());
                di.d("BluetoothDeviceManager", sb.toString());
            }
        }
        for (BluetoothDevice bluetoothDevice2 : this.f.a()) {
            if (bluetoothDevice2 != null && !this.d.containsKey(bluetoothDevice2.getAddress())) {
                try {
                    u uVarA2 = a(bluetoothDevice2);
                    if (uVarA2 != null) {
                        uVarA2.e(8);
                        uVarA2.l(2);
                        this.d.put(bluetoothDevice2.getAddress(), uVarA2);
                    }
                } catch (Throwable th2) {
                    di.d("BluetoothDeviceManager", "process profile-connected device failed:" + th2.getMessage());
                }
            }
        }
    }

    public final void a(Object obj) {
        fi fiVar;
        BluetoothDevice bluetoothDevice;
        String address;
        u uVarA;
        ConcurrentHashMap<String, u> concurrentHashMap;
        String address2;
        if (obj == null) {
            return;
        }
        try {
            int i2 = 1;
            if (!(obj instanceof ScanResult)) {
                if (!(obj instanceof fi) || (bluetoothDevice = (fiVar = (fi) obj).a) == null || (address = bluetoothDevice.getAddress()) == null || (uVarA = a(fiVar)) == null) {
                    return;
                }
                if (fiVar.c != null) {
                    concurrentHashMap = this.a;
                } else {
                    concurrentHashMap = this.b;
                    i2 = 2;
                }
                uVarA.e(i2);
                u uVar = concurrentHashMap.get(address);
                if (uVar != null) {
                    fj.a(uVar, uVarA);
                    return;
                } else {
                    concurrentHashMap.put(address, uVarA);
                    return;
                }
            }
            ScanResult scanResult = (ScanResult) obj;
            BluetoothDevice device = scanResult.getDevice();
            if (device == null || (address2 = device.getAddress()) == null) {
                return;
            }
            u uVar2 = this.a.get(address2);
            if (uVar2 != null) {
                u uVarA2 = a(scanResult, true);
                if (uVarA2 != null) {
                    fj.a(uVar2, uVarA2);
                    return;
                }
                return;
            }
            u uVarA3 = a(scanResult, false);
            if (uVarA3 != null) {
                uVarA3.e(1);
                this.a.put(address2, uVarA3);
            }
        } catch (Throwable th) {
            di.d("BluetoothDeviceManager", "process result failed:" + th.getMessage());
        }
    }
}
