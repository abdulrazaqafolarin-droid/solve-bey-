package cn.jiguang.ab;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import cn.jiguang.ar.r;
import cn.jiguang.ar.s;
import cn.jiguang.r.f;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    public static Pair<c, ByteBuffer> a(Context context, byte[] bArr, String str) {
        String str2;
        int i2;
        ByteBuffer byteBufferWrap;
        if (bArr.length < 20) {
            str2 = "Error: received body-length short than common head-length, return null";
            f.j("JCommands", "Error: received body-length short than common head-length, return null");
            i2 = 1300;
        } else {
            byte[] bArr2 = new byte[20];
            System.arraycopy(bArr, 0, bArr2, 0, 20);
            c cVar = new c(false, bArr2);
            f.c("JCommands", "parsed head - " + cVar.toString());
            int i3 = cVar.a - 20;
            if (i3 >= 0) {
                f.a("JCommands", "body size:" + i3);
                if (TextUtils.isEmpty(str)) {
                    str = b.a(context);
                }
                byte[] bArrA = new byte[i3];
                System.arraycopy(bArr, 20, bArrA, 0, i3);
                if (TextUtils.isEmpty(str)) {
                    System.arraycopy(bArr, 20, bArrA, 0, i3);
                    byteBufferWrap = ByteBuffer.wrap(bArrA);
                } else {
                    try {
                        byte b = cVar.d;
                        if (b == 2) {
                            bArrA = new r().b(bArrA, str);
                        } else if (127 != b) {
                            bArrA = s.a(bArrA, str, str.substring(0, 16), false);
                        }
                        byteBufferWrap = ByteBuffer.wrap(bArrA);
                    } catch (Exception e) {
                        f.c("JCommands", "decryptBytes error:" + e.getMessage());
                        str2 = "decryptBytes error:" + e.getMessage();
                        i2 = 1302;
                    }
                }
                return new Pair<>(cVar, byteBufferWrap);
            }
            str2 = "Error: totalBytes length error with no encrypted, return null";
            f.j("JCommands", "Error: totalBytes length error with no encrypted, return null");
            i2 = 1301;
        }
        cn.jiguang.x.c.b.a(context, i2, str2);
        return null;
    }

    public static boolean a(cn.jiguang.ac.a aVar, Context context, byte[] bArr) {
        try {
            Pair<c, ByteBuffer> pairA = a(context, bArr, "");
            if (pairA == null) {
                cn.jiguang.x.c.b.a(context, 1201, " recv failed parse Inner Response");
                cn.jiguang.ah.c.a().a(aVar.f17h + ":" + aVar.f18i, "unknown_conn", bArr.length);
                return false;
            }
            cn.jiguang.ah.c.a().a(aVar.f17h + ":" + aVar.f18i, "conn", bArr.length);
            cn.jiguang.d.a.f(context);
            long j2 = ((c) pairA.first).f6g;
            f.c("JCommands", "first:" + pairA.first);
            cn.jiguang.z.c.a().a(context, (c) pairA.first, (ByteBuffer) pairA.second);
            return true;
        } catch (Throwable th) {
            f.j("JCommands", "dispatchMessage error:" + th.getMessage());
            return false;
        }
    }
}
