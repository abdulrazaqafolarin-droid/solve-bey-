package cn.jiguang.commons.a;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fd {
    public static void a(u uVar, BluetoothDevice bluetoothDevice, BluetoothClass bluetoothClass) {
        int i2;
        if (uVar == null || bluetoothDevice == null || bluetoothClass == null) {
            di.d("DeviceTypeProcessor", "setDeviceType: one of the parameters is null");
            return;
        }
        int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
        int deviceClass = bluetoothClass.getDeviceClass();
        di.a("DeviceTypeProcessor", String.format("setting device type: address=%s, major=%d, class=%d, current_type=%d", bluetoothDevice.getAddress(), Integer.valueOf(majorDeviceClass), Integer.valueOf(deviceClass), Integer.valueOf(uVar.b())));
        if (majorDeviceClass != 256) {
            if (majorDeviceClass != 512) {
                if (majorDeviceClass != 1024) {
                    if (majorDeviceClass != 1280) {
                        if (majorDeviceClass == 1536) {
                            i2 = 40;
                        } else if (majorDeviceClass == 1792) {
                            i2 = 50;
                        } else if (majorDeviceClass == 2048) {
                            i2 = 60;
                        } else if (majorDeviceClass == 2304) {
                            i2 = 70;
                        }
                    } else if (deviceClass == 1472) {
                        i2 = 32;
                    } else if (deviceClass == 1344) {
                        i2 = 30;
                    } else if (deviceClass == 1408) {
                        i2 = 31;
                    } else if (deviceClass == 1284 || deviceClass == 1288) {
                        uVar.a(33);
                    } else {
                        i2 = deviceClass == 1292 ? 35 : 36;
                    }
                    di.a("DeviceTypeProcessor", String.format("device major class: %d, class: %d, type: %d", Integer.valueOf(majorDeviceClass), Integer.valueOf(deviceClass), Integer.valueOf(uVar.b())));
                }
                if (deviceClass == 1048) {
                    i2 = 1;
                } else if (deviceClass == 1028) {
                    i2 = 2;
                } else if (deviceClass == 1032) {
                    i2 = 3;
                } else if (deviceClass == 1040) {
                    i2 = 4;
                } else if (deviceClass == 1052) {
                    i2 = 5;
                } else if (deviceClass == 1056) {
                    i2 = 6;
                } else {
                    i2 = deviceClass == 1044 ? 7 : 8;
                }
            } else if (deviceClass == 524) {
                i2 = 10;
            } else {
                i2 = deviceClass == 516 ? 11 : 12;
            }
        } else if (deviceClass == 268) {
            i2 = 20;
        } else if (deviceClass == 260) {
            i2 = 21;
        } else if (deviceClass == 264) {
            i2 = 22;
        } else {
            i2 = deviceClass == 272 ? 23 : 24;
        }
        uVar.a(i2);
        di.a("DeviceTypeProcessor", String.format("device major class: %d, class: %d, type: %d", Integer.valueOf(majorDeviceClass), Integer.valueOf(deviceClass), Integer.valueOf(uVar.b())));
    }
}
