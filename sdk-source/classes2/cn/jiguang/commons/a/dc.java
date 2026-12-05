package cn.jiguang.commons.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dc implements da {
    private IBinder a;

    public dc(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // cn.jiguang.commons.a.da
    public final String a() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(hx.b("Halo+/ex0XYuOCl75w4mzBmlg/ol+vqLiEURlblgA+0=", f.c));
            this.a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (Throwable th) {
            try {
                di.d("ZTEOAID", "getOAID obtain exception:" + th.getMessage());
                return null;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // cn.jiguang.commons.a.da
    public final boolean b() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z = false;
        try {
            parcelObtain.writeInterfaceToken(hx.b("Halo+/ex0XYuOCl75w4mzBmlg/ol+vqLiEURlblgA+0=", f.c));
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                z = true;
            }
        } catch (Throwable th) {
            try {
                di.d("ZTEOAID", "isSupported obtain exception:" + th.getMessage());
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return z;
    }
}
