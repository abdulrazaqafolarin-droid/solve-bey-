package cn.jiguang.commons.a;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cy {
    Context a;
    String b = hx.b("7vqR3nNqKoDAlUrx74tE1g==", f.c);
    public final LinkedBlockingQueue<IBinder> c = new LinkedBlockingQueue<>(1);
    ServiceConnection d = new cz(this);

    public cy(Context context) {
        this.a = context;
    }

    public final String a() {
        try {
            String packageName = this.a.getPackageName();
            Intent intent = new Intent();
            String str = this.b;
            String str2 = f.c;
            intent.setClassName(str, hx.b("dYE0CPNDFJTaYbJHvdYTELPkLL9xmlHysh4O1rCwUiLYHLJ6VxirNHcrSo3Xn2UJ", str2));
            intent.setAction(hx.b("AdKS/+o+CvOMDbvCnPWRYS8wCU0Ooy6tyMT0tXjLMUvWRKeDq6D985Ar35mAOPu+", str2));
            intent.putExtra(hx.b("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM=", str2), packageName);
            try {
                intent.putExtra(hx.b("iCmt493CpcicRY98bz8pUjI+wbDT5u8oLPJxFa2B2Zg=", str2), true);
                this.a.startService(intent);
            } catch (Throwable th) {
                di.d("MsaOpenIDHelper", "startMsaklServer error: " + th.getMessage());
            }
            Intent intent2 = new Intent();
            String str3 = this.b;
            String str4 = f.c;
            intent2.setClassName(str3, hx.b("dYE0CPNDFJTaYbJHvdYTEBK/MhYfAvKlbba3ZFsuZ+on9OG47ABUmhfzcQhqhJOU", str4));
            intent2.setAction(hx.b("AdKS/+o+CvOMDbvCnPWRYUnA2ZKRLZpCerAAd95VliYNvOuVTnj4/o7GUNhJXhWl", str4));
            intent2.putExtra(hx.b("iCmt493CpcicRY98bz8pUhEUlhy7cl4p/yoqnN2nlNM=", str4), packageName);
            if (this.a.bindService(intent2, this.d, 1)) {
                try {
                    try {
                        IBinder iBinderPoll = this.c.poll(3L, TimeUnit.SECONDS);
                        if (iBinderPoll == null) {
                            try {
                                this.a.unbindService(this.d);
                            } catch (Throwable unused) {
                            }
                            return "";
                        }
                        dc dcVar = new dc(iBinderPoll);
                        String strA = dcVar.a();
                        dcVar.b();
                        try {
                            this.a.unbindService(this.d);
                        } catch (Throwable unused2) {
                        }
                        return strA;
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    this.a.unbindService(this.d);
                    return "";
                }
            }
        } catch (Throwable th2) {
            di.d("MsaOpenIDHelper", "get o failed: " + th2.getMessage());
        }
        return "";
    }
}
