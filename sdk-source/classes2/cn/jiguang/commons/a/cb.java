package cn.jiguang.commons.a;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cb implements IInterface {
    private static final byte[] a = {67, 118, 101, 56, 121, 89, 72, 118, 102, 121, 99, 30, 67, 117, 103, 99, 117, 67, 69, 107, 126, 127, 114, 85, 14, 118, 105, 127, 117, 30, 105, 86, 73, 95, 85, 99, 69, 107, 126, 127, 114, 85};
    private static final byte[] b = {122, 103, 123, Utf8.REPLACEMENT_BYTE, 88, 73, 113, 103, 120, 126, 66, 14, 122, 100, 121, 100, 84, 83, 124, 122, 96, 120, 83, 69, 55, 103, 119, 120, 84, 14, 80, 71, 87, 88, 116, 99, 120, 100, 122, 83, 81, 67, 114};
    private static final byte[] c = {107, 121, 124, 30, 72, 112, 96, 121, 127, 95, 82, 55, 97, 114};
    private static final byte[] d = {114, 95, 77, 55, 96, 127, 121, 95, 78, 118, 122, 56, 120, 84, 14, 81, 102, 89, 112, 121, 68, 74, 109, 100, 103, 89, 67, 124};
    private static final byte[] e = {126, 81, 127, 112, 108, 73, 119, 92, 65, 126};
    private IBinder f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f94g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CountDownLatch f95h = new CountDownLatch(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f96i = hf.a(a);

    public cb(IBinder iBinder) {
        this.f = iBinder;
    }

    private ce d() {
        try {
            IInterface iInterfaceQueryLocalInterface = this.f.queryLocalInterface(this.f96i);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ce)) ? new cf(this.f) : (ce) iInterfaceQueryLocalInterface;
        } catch (Throwable th) {
            di.d("IDUtils", "get service interface err: " + th.getMessage());
            return null;
        }
    }

    public final String a(Context context) {
        if (context == null) {
            return "";
        }
        if (!TextUtils.isEmpty(this.f94g)) {
            return this.f94g;
        }
        try {
            cc ccVar = new cc(this, true);
            ce ceVarD = d();
            if (ceVarD == null) {
                di.d("IDUtils", "get service interface failed");
                return "";
            }
            try {
                ceVarD.a(ccVar);
                if (!this.f95h.await(1L, TimeUnit.SECONDS)) {
                    di.d("IDUtils", "wait callback timeout");
                }
            } catch (Throwable th) {
                di.d("IDUtils", "call service method err: " + th.getMessage());
                return "";
            }
        } catch (Throwable th2) {
            di.d("IDUtils", "get oaid err: " + th2.getMessage());
        }
        String str = this.f94g;
        return str != null ? str : "";
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }
}
