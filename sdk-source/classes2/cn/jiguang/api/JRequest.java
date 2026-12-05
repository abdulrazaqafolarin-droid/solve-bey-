package cn.jiguang.api;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class JRequest extends JProtocol {
    public JRequest(int i2, int i3, long j2) {
        super(true, i2, i3, j2);
    }

    public void setJuid(long j2) {
        this.head.a(j2);
    }

    public void setSid(int i2) {
        this.head.b(i2);
    }

    public JRequest(Object obj, ByteBuffer byteBuffer) {
        super(true, obj, byteBuffer);
    }
}
