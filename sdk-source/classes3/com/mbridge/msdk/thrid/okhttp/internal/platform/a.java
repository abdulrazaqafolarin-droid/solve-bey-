package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.annotation.SuppressLint;
import com.mbridge.msdk.thrid.okhttp.w;
import java.io.IOException;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: Android10Platform.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@SuppressLint({"NewApi"})
class a extends b {
    public a(Class<?> cls) {
        super(cls, null, null, null, null);
    }

    private void c(SSLSocket sSLSocket) {
        if (com.applovin.shadow.okhttp3.internal.platform.android.b.a(sSLSocket)) {
            com.applovin.shadow.okhttp3.internal.platform.android.a.a(sSLSocket, true);
        }
    }

    @Nullable
    public static g h() {
        if (!g.f()) {
            return null;
        }
        try {
            if (b.i() >= 29) {
                return new a(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.b, com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @SuppressLint({"NewApi"})
    public void a(SSLSocket sSLSocket, String str, List<w> list) throws IOException {
        try {
            c(sSLSocket);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            com.applovin.shadow.okhttp3.internal.platform.b.a(sSLParameters, (String[]) g.a(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.b, com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket sSLSocket) {
        String strA = com.applovin.shadow.okhttp3.internal.platform.a.a(sSLSocket);
        if (strA == null || strA.isEmpty()) {
            return null;
        }
        return strA;
    }
}
