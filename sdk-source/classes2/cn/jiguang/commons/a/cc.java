package cn.jiguang.commons.a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class cc extends Binder implements cd {
    final /* synthetic */ cb a;
    private final boolean b = true;

    public cc(cb cbVar, boolean z) {
        this.a = cbVar;
        attachInterface(this, hf.a(cb.b));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 2) {
            if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            }
            parcel2.writeString(hf.a(cb.b));
            return true;
        }
        parcel.enforceInterface(hf.a(cb.b));
        int i4 = parcel.readInt();
        Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
        if (i4 == 0 && bundle != null && this.b) {
            String string = bundle.getString(hf.a(cb.e));
            if (!TextUtils.isEmpty(string)) {
                this.a.f94g = string;
                di.a("IDUtils", "get oaid from callback: " + this.a.f94g);
            }
        }
        this.a.f95h.countDown();
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
