package cn.jiguang.commons.a;

import android.os.Bundle;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ae {
    private static long a = 0;
    private static long b = 1;

    public static JSONObject a(Bundle bundle) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bundle.getByteArray("RESPONSE_BODY"));
            a = byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            di.a("JCmdUtils", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Throwable th) {
            di.d("JCmdUtils", "parseBundle2Json exception:" + th.getMessage());
            return null;
        }
    }
}
