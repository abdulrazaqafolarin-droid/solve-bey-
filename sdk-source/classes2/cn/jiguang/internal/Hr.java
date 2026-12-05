package cn.jiguang.internal;

import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class Hr {
    public byte[] body;
    public Map<String, String> headers;
    public int statusCode;

    public Hr(int i2, Map<String, String> map, byte[] bArr) {
        this.statusCode = i2;
        this.headers = map;
        this.body = bArr;
    }
}
