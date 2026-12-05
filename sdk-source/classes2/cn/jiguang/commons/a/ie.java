package cn.jiguang.commons.a;

import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ie {
    private static TelephonyManager a;

    public static String a() {
        try {
            TelephonyManager telephonyManagerE = e();
            if (telephonyManagerE == null) {
                di.d("TelephonyUtils", "tm:null");
                return "";
            }
            String networkOperatorName = telephonyManagerE.getNetworkOperatorName();
            return networkOperatorName != null ? networkOperatorName : "";
        } catch (Throwable th) {
            di.d("TelephonyUtils", "op:name:err:" + th.getMessage());
            return "";
        }
    }

    public static String b() {
        try {
            TelephonyManager telephonyManagerE = e();
            if (telephonyManagerE == null) {
                di.d("TelephonyUtils", "tm:null");
                return "";
            }
            String networkOperator = telephonyManagerE.getNetworkOperator();
            return networkOperator != null ? networkOperator : "";
        } catch (Throwable th) {
            di.d("TelephonyUtils", "op:err:" + th.getMessage());
            return "";
        }
    }

    public static String c() {
        StringBuilder sb;
        try {
            TelephonyManager telephonyManagerE = e();
            if (telephonyManagerE == null) {
                di.d("TelephonyUtils", "tm:null");
                return "Unknown";
            }
            if (!hv.a("android.permission.READ_PHONE_STATE")) {
                di.d("TelephonyUtils", "perm:denied:read_phone");
                return "Unknown";
            }
            switch (telephonyManagerE.getNetworkType()) {
                case 1:
                case 2:
                case 16:
                    return "2G";
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 14:
                case 15:
                case 17:
                    return "3G";
                case 13:
                case 18:
                    return "4G";
                case 19:
                default:
                    return "Unknown";
                case 20:
                    return "5G";
            }
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("net:err:security:");
            sb.append(e.getMessage());
            di.d("TelephonyUtils", sb.toString());
            return "Unknown";
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder("net:err:");
            sb.append(e.getMessage());
            di.d("TelephonyUtils", sb.toString());
            return "Unknown";
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003d A[Catch: all -> 0x0020, SecurityException -> 0x0022, TryCatch #2 {SecurityException -> 0x0022, all -> 0x0020, blocks: (B:3:0x0005, B:5:0x000b, B:6:0x001b, B:16:0x003d, B:18:0x004a, B:20:0x0050, B:11:0x0024, B:13:0x002a), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x004a A[Catch: all -> 0x0020, SecurityException -> 0x0022, TryCatch #2 {SecurityException -> 0x0022, all -> 0x0020, blocks: (B:3:0x0005, B:5:0x000b, B:6:0x001b, B:16:0x003d, B:18:0x004a, B:20:0x0050, B:11:0x0024, B:13:0x002a), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public static List<CellInfo> d() {
        StringBuilder sb;
        ec ecVarB;
        int i2;
        List<CellInfo> allCellInfo;
        int size;
        try {
            TelephonyManager telephonyManagerE = e();
            if (telephonyManagerE != null) {
                if (!hv.a()) {
                    di.d("TelephonyUtils", "perm:denied:location");
                    ecVarB = ec.b();
                    i2 = 3018;
                }
                if (telephonyManagerE == null) {
                    return null;
                }
                allCellInfo = telephonyManagerE.getAllCellInfo();
                StringBuilder sb2 = new StringBuilder("cell:count:");
                if (allCellInfo != null) {
                    size = allCellInfo.size();
                } else {
                    size = 0;
                }
                sb2.append(size);
                di.a("TelephonyUtils", sb2.toString());
                return allCellInfo;
            }
            di.d("TelephonyUtils", "tm:null");
            ecVarB = ec.b();
            i2 = 3020;
            ecVarB.d(i2);
            telephonyManagerE = null;
            if (telephonyManagerE == null) {
                return null;
            }
            allCellInfo = telephonyManagerE.getAllCellInfo();
            StringBuilder sb3 = new StringBuilder("cell:count:");
            if (allCellInfo != null) {
                size = allCellInfo.size();
            } else {
                size = 0;
            }
            sb3.append(size);
            di.a("TelephonyUtils", sb3.toString());
            return allCellInfo;
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("cell:err:security:");
            sb.append(e.getMessage());
            di.d("TelephonyUtils", sb.toString());
            ec.b().d((Object) 3002);
            return null;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder("cell:err:");
            sb.append(e.getMessage());
            di.d("TelephonyUtils", sb.toString());
            ec.b().d((Object) 3002);
            return null;
        }
    }

    private static TelephonyManager e() {
        try {
            if (a == null) {
                a = (TelephonyManager) gy.a().getSystemService("phone");
            }
            return a;
        } catch (Throwable th) {
            di.d("TelephonyUtils", "tm:err:init:" + th.getMessage());
            return null;
        }
    }
}
