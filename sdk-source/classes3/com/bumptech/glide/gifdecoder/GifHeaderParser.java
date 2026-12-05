package com.bumptech.glide.gifdecoder;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GifHeaderParser {
    public ByteBuffer b;
    public GifHeader c;
    public final byte[] a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.c.b != 0;
    }

    public final int b() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void c() {
        this.c.d.a = l();
        this.c.d.b = l();
        this.c.d.c = l();
        this.c.d.d = l();
        int iB = b();
        boolean z2 = (iB & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iB & 7) + 1);
        GifFrame gifFrame = this.c.d;
        gifFrame.e = (iB & 64) != 0;
        if (z2) {
            gifFrame.k = e(iPow);
        } else {
            gifFrame.k = null;
        }
        this.c.d.j = this.b.position();
        o();
        if (a()) {
            return;
        }
        GifHeader gifHeader = this.c;
        gifHeader.c++;
        gifHeader.e.add(gifHeader.d);
    }

    public void clear() {
        this.b = null;
        this.c = null;
    }

    public final void d() {
        int iB = b();
        this.d = iB;
        if (iB <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                int i3 = this.d;
                if (i >= i3) {
                    return;
                }
                i2 = i3 - i;
                this.b.get(this.a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.d, e);
                }
                this.c.b = 1;
                return;
            }
        }
    }

    @Nullable
    public final int[] e(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = bArr[i3] & 255;
                int i5 = i3 + 2;
                int i6 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i7 = i2 + 1;
                iArr[i2] = (i6 << 8) | (i4 << 16) | (-16777216) | (bArr[i5] & 255);
                i2 = i7;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = 1;
        }
        return iArr;
    }

    public final void f() {
        g(Integer.MAX_VALUE);
    }

    public final void g(int i) {
        boolean z2 = false;
        while (!z2 && !a() && this.c.c <= i) {
            int iB = b();
            if (iB == 33) {
                int iB2 = b();
                if (iB2 == 1) {
                    n();
                } else if (iB2 == 249) {
                    this.c.d = new GifFrame();
                    h();
                } else if (iB2 == 254) {
                    n();
                } else if (iB2 != 255) {
                    n();
                } else {
                    d();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        k();
                    } else {
                        n();
                    }
                }
            } else if (iB == 44) {
                GifHeader gifHeader = this.c;
                if (gifHeader.d == null) {
                    gifHeader.d = new GifFrame();
                }
                c();
            } else if (iB != 59) {
                this.c.b = 1;
            } else {
                z2 = true;
            }
        }
    }

    public final void h() {
        b();
        int iB = b();
        GifFrame gifFrame = this.c.d;
        int i = (iB & 28) >> 2;
        gifFrame.g = i;
        if (i == 0) {
            gifFrame.g = 1;
        }
        gifFrame.f = (iB & 1) != 0;
        int iL = l();
        if (iL < 2) {
            iL = 10;
        }
        GifFrame gifFrame2 = this.c.d;
        gifFrame2.i = iL * 10;
        gifFrame2.h = b();
        b();
    }

    public final void i() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) b());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.c.b = 1;
            return;
        }
        j();
        if (!this.c.h || a()) {
            return;
        }
        GifHeader gifHeader = this.c;
        gifHeader.a = e(gifHeader.i);
        GifHeader gifHeader2 = this.c;
        gifHeader2.f67l = gifHeader2.a[gifHeader2.j];
    }

    public boolean isAnimated() {
        i();
        if (!a()) {
            g(2);
        }
        return this.c.c > 1;
    }

    public final void j() {
        this.c.f = l();
        this.c.g = l();
        int iB = b();
        GifHeader gifHeader = this.c;
        gifHeader.h = (iB & 128) != 0;
        gifHeader.i = (int) Math.pow(2.0d, (iB & 7) + 1);
        this.c.j = b();
        this.c.k = b();
    }

    public final void k() {
        do {
            d();
            byte[] bArr = this.a;
            if (bArr[0] == 1) {
                this.c.f68m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.d <= 0) {
                return;
            }
        } while (!a());
    }

    public final int l() {
        return this.b.getShort();
    }

    public final void m() {
        this.b = null;
        Arrays.fill(this.a, (byte) 0);
        this.c = new GifHeader();
        this.d = 0;
    }

    public final void n() {
        int iB;
        do {
            iB = b();
            this.b.position(Math.min(this.b.position() + iB, this.b.limit()));
        } while (iB > 0);
    }

    public final void o() {
        b();
        n();
    }

    @NonNull
    public GifHeader parseHeader() {
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        i();
        if (!a()) {
            f();
            GifHeader gifHeader = this.c;
            if (gifHeader.c < 0) {
                gifHeader.b = 1;
            }
        }
        return this.c;
    }

    public GifHeaderParser setData(@NonNull ByteBuffer byteBuffer) {
        m();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public GifHeaderParser setData(@Nullable byte[] bArr) {
        if (bArr != null) {
            setData(ByteBuffer.wrap(bArr));
        } else {
            this.b = null;
            this.c.b = 2;
        }
        return this;
    }
}
