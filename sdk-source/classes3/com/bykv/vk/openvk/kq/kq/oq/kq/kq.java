package com.bykv.vk.openvk.kq.kq.oq.kq;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.kq.kq.oq.kq.kq.bob;
import com.bykv.vk.openvk.kq.kq.oq.kq.kq.oq;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends MediaDataSource {
    public static final ConcurrentHashMap<String, kq> kq = new ConcurrentHashMap<>();
    public final bob a;
    public long b = -2147483648L;
    public final Context c;
    public final com.bykv.vk.openvk.kq.kq.kq.bob.bob d;

    public kq(Context context, com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.c = context;
        this.d = bobVar;
        this.a = new oq(bobVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d.mxq();
        bob bobVar = this.a;
        if (bobVar != null) {
            bobVar.oq();
        }
        kq.remove(this.d.sns());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.b == -2147483648L) {
            if (this.c == null || TextUtils.isEmpty(this.d.mxq())) {
                return -1L;
            }
            this.b = this.a.bob();
        }
        return this.b;
    }

    public com.bykv.vk.openvk.kq.kq.kq.bob.bob kq() {
        return this.d;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        int iKq = this.a.kq(j, bArr, i, i2);
        int length = bArr.length;
        return iKq;
    }

    public static kq kq(Context context, com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        kq kqVar = new kq(context, bobVar);
        kq.put(bobVar.sns(), kqVar);
        return kqVar;
    }
}
