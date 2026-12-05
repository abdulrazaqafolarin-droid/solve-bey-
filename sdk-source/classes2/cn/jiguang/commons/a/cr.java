package cn.jiguang.commons.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cr implements IInterface {
    private IBinder a;
    private String b = hx.b("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVv4Y6EB33Z8c96zLnz4UMIR2tR6ldXn18NaPke3N1cdFQ==", f.c);

    public cr(IBinder iBinder) {
        this.a = iBinder;
    }

    public final String a(Context context) {
        String string = "";
        if (context == null) {
            return "";
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(this.b);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            try {
                di.d("SumsungAdvertisingInterface", "get Ids-o error: " + th.getMessage());
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return string;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }
}
