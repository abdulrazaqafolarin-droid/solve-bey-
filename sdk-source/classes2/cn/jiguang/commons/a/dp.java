package cn.jiguang.commons.a;

import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class dp extends IOException {
    private final long a;
    private final long b;

    public dp(long j2, long j3) {
        super("Response body exceeds maximum allowed size (" + ((j3 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) + "MB). Actual: " + j2 + " bytes");
        this.a = j2;
        this.b = j3;
    }
}
