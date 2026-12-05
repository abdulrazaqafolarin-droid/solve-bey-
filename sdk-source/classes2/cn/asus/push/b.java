package cn.asus.push;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class b implements IAIDLCallback {
    public static IAIDLCallback b;
    public IBinder a;

    public b(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // cn.asus.push.IAIDLCallback
    public final void call(DataBuffer dataBuffer) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("cn.asus.push.IAIDLCallback");
            if (dataBuffer != null) {
                parcelObtain.writeInt(1);
                dataBuffer.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.a.transact(1, parcelObtain, null, 1) || IAIDLCallback.Stub.getDefaultImpl() == null) {
                return;
            }
            IAIDLCallback.Stub.getDefaultImpl().call(dataBuffer);
        } finally {
            parcelObtain.recycle();
        }
    }
}
