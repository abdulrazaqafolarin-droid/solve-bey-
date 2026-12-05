package cn.jiguang.commons.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cp implements IInterface {
    private IBinder a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;

    public cp(IBinder iBinder) {
        this.a = iBinder;
        String str = f.c;
        this.c = hx.b("bFWKQsRzI9d+ktdqxw44MA==", str);
        this.d = hx.b("vWw3rdN6/HN94yy83HO8Lw==", str);
        this.e = hx.b("Ha7IUc4OlbRIQFpw3FJeZw==", str);
        this.f = hx.b("qFFOesfckPwVmbfqzGl5oBCLe9WD17E04n+Ic7C9fCw=", str);
    }

    private String a() {
        if (TextUtils.isEmpty(this.b)) {
            PackageInfo packageInfoA = hu.a();
            if (packageInfoA == null) {
                di.d("OppoAdvertisingInterface", "package get sign failed");
                return this.b;
            }
            Signature[] signatureArr = packageInfoA.signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                try {
                    this.b = ha.b(signatureArr[0].toByteArray());
                } catch (Throwable th) {
                    di.d("OppoAdvertisingInterface", "package sign error: " + th.getMessage());
                }
            }
        }
        return this.b;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    public final String a(Context context) {
        return context == null ? "" : a(context.getPackageName(), a(), this.c);
    }

    private String a(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(this.f);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (Throwable th) {
            try {
                di.d("OppoAdvertisingInterface", "getIdByType error: " + th.getMessage());
                return "";
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
