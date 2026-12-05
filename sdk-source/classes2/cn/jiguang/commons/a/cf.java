package cn.jiguang.commons.a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class cf implements ce {
    private IBinder a;

    public cf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // cn.jiguang.commons.a.ce
    public final void a(cc ccVar) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(hf.a(cb.a));
            parcelObtain.writeStrongBinder(ccVar.asBinder());
            this.a.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
        } catch (Throwable th) {
            try {
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th2;
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }
}
