package cn.jiguang.commons.a;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Base64;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class hu {
    private static volatile Object a;
    private static final ConcurrentHashMap<String, PackageInfo> b = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, String> d = new ConcurrentHashMap<>();
    private static final AtomicReference<Integer> e = new AtomicReference<>(null);
    private static String f = "";

    public static PackageInfo a() {
        return a(gy.a().getPackageName(), false, 0, false);
    }

    private static int b() {
        return Build.VERSION.SDK_INT >= 28 ? 134217792 : 64;
    }

    private static PackageInfo c(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (a == null) {
                synchronized (hu.class) {
                    try {
                        if (a == null) {
                            a = Class.forName(new String(Base64.decode("YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=", 0))).getMethod(new String(Base64.decode("Z2V0UGFja2FnZU1hbmFnZXI=", 0)), null).invoke(null, null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            IBinder iBinderAsBinder = ((IInterface) a).asBinder();
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(iBinderAsBinder.getInterfaceDescriptor());
                parcelObtain.writeString(str);
                parcelObtain.writeLong(i2);
                parcelObtain.writeInt(0);
                iBinderAsBinder.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0 ? (PackageInfo) PackageInfo.CREATOR.createFromParcel(parcelObtain2) : null;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (Throwable th2) {
            di.d("PackageUtils", "b method failed: " + str + ", error: " + th2.getMessage());
            return null;
        }
    }

    public static PackageInfo a(String str, boolean z, int i2) {
        return a(str, z, i2, false);
    }

    private static PackageInfo b(String str, int i2) {
        try {
            PackageInfo packageInfo = gy.a().getPackageManager().getPackageInfo(str, i2);
            if (packageInfo != null) {
                return packageInfo;
            }
        } catch (Throwable unused) {
        }
        try {
            PackageInfo packageInfoC = c(str, i2);
            if (packageInfoC == null || TextUtils.isEmpty(packageInfoC.packageName)) {
                return null;
            }
            return packageInfoC;
        } catch (Throwable unused2) {
            return null;
        }
    }

    private static void c() {
        ConcurrentHashMap<String, PackageInfo> concurrentHashMap = b;
        if (concurrentHashMap.size() < 100) {
            return;
        }
        String str = gy.a().getPackageName() + "_";
        Iterator<String> it = concurrentHashMap.keySet().iterator();
        while (it.hasNext()) {
            if (!it.next().startsWith(str)) {
                it.remove();
            }
        }
        di.a("PackageUtils", "Cache full, cleared non-current app entries");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    private static PackageInfo a(String str, boolean z, int i2, boolean z2) {
        PackageInfo packageInfoB;
        int iB;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            boolean zA = a(str);
            if (zA) {
                if (i2 == 0) {
                    AtomicReference<Integer> atomicReference = e;
                    Integer num = atomicReference.get();
                    if (num == null) {
                        iB = b() | 4239;
                        if (!androidx.camera.view.q.a(atomicReference, (Object) null, Integer.valueOf(iB))) {
                            iB = atomicReference.get().intValue();
                        }
                    } else {
                        iB = num.intValue();
                    }
                } else {
                    iB = b() | 4239 | i2;
                }
                String strA = a(str, iB);
                ConcurrentHashMap<String, PackageInfo> concurrentHashMap = b;
                packageInfoB = concurrentHashMap.get(strA);
                if (packageInfoB == null) {
                    packageInfoB = b(str, iB);
                    if (packageInfoB != null) {
                        c();
                        concurrentHashMap.put(strA, packageInfoB);
                    } else {
                        packageInfoB = null;
                    }
                }
            } else {
                packageInfoB = null;
            }
            if (packageInfoB != null) {
                return packageInfoB;
            }
            if (!zA) {
                au auVarA = au.a();
                boolean zA2 = auVarA.a(1038, z);
                boolean zA3 = auVarA.a(1300, z);
                int iB2 = zA2 ? 4 | b() : 4;
                if (zA3) {
                    iB2 |= 4096;
                }
                if (i2 != 0) {
                    if (!zA2) {
                        i2 = Build.VERSION.SDK_INT >= 28 ? i2 & (-134217793) : i2 & (-65);
                    }
                    if (!zA3) {
                        i2 &= -4097;
                    }
                    i2 = iB2 | i2;
                } else {
                    i2 = iB2;
                }
            }
            String strA2 = a(str, i2);
            ConcurrentHashMap<String, PackageInfo> concurrentHashMap2 = b;
            PackageInfo packageInfo = concurrentHashMap2.get(strA2);
            if (packageInfo != null) {
                return packageInfo;
            }
            PackageInfo packageInfoB2 = b(str, i2);
            if (packageInfoB2 != null) {
                c();
                concurrentHashMap2.put(strA2, packageInfoB2);
            }
            return packageInfoB2;
        } catch (Throwable th) {
            di.b("PackageUtils", "get package info error: " + str, th);
            return null;
        }
    }

    private static String a(String str, int i2) {
        return str + "_" + i2;
    }

    public static boolean a(int i2) {
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    public static boolean a(String str) {
        String packageName;
        if (TextUtils.isEmpty(f)) {
            packageName = gy.a().getPackageName();
            f = packageName;
        } else {
            packageName = f;
        }
        return TextUtils.equals(str, packageName);
    }
}
