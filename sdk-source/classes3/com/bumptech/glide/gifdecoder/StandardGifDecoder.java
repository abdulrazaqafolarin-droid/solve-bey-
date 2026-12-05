package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class StandardGifDecoder implements GifDecoder {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f69v = "StandardGifDecoder";

    @ColorInt
    public int[] a;

    @ColorInt
    public final int[] b;
    public final GifDecoder.BitmapProvider c;
    public ByteBuffer d;
    public byte[] e;
    public GifHeaderParser f;
    public short[] g;
    public byte[] h;
    public byte[] i;
    public byte[] j;

    @ColorInt
    public int[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f70l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public GifHeader f71m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Bitmap f72n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f73o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f74p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f75q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f76r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f77s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public Boolean f78t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    public Bitmap.Config f79u;

    public StandardGifDecoder(@NonNull GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer) {
        this(bitmapProvider, gifHeader, byteBuffer, 1);
    }

    @ColorInt
    public final int a(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f75q + i; i9++) {
            byte[] bArr = this.j;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f75q + i11; i12++) {
            byte[] bArr2 = this.j;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void advance() {
        this.f70l = (this.f70l + 1) % this.f71m.c;
    }

    public final void b(GifFrame gifFrame) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.k;
        int i6 = gifFrame.d;
        int i7 = this.f75q;
        int i8 = i6 / i7;
        int i9 = gifFrame.b / i7;
        int i10 = gifFrame.c / i7;
        int i11 = gifFrame.a / i7;
        boolean z2 = this.f70l == 0;
        int i12 = this.f77s;
        int i13 = this.f76r;
        byte[] bArr = this.j;
        int[] iArr2 = this.a;
        Boolean bool = this.f78t;
        int i14 = 8;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        while (i16 < i8) {
            Boolean bool2 = bool;
            if (gifFrame.e) {
                if (i15 >= i8) {
                    int i18 = i17 + 1;
                    i = i8;
                    if (i18 == 2) {
                        i15 = 4;
                    } else if (i18 == 3) {
                        i14 = 4;
                        i17 = i18;
                        i15 = 2;
                    } else if (i18 == 4) {
                        i17 = i18;
                        i15 = 1;
                        i14 = 2;
                    }
                    i17 = i18;
                } else {
                    i = i8;
                }
                i2 = i15 + i14;
            } else {
                i = i8;
                i2 = i15;
                i15 = i16;
            }
            int i19 = i15 + i9;
            boolean z3 = i7 == 1;
            if (i19 < i13) {
                int i20 = i19 * i12;
                int i21 = i20 + i11;
                int i22 = i21 + i10;
                int i23 = i20 + i12;
                if (i23 < i22) {
                    i22 = i23;
                }
                i3 = i2;
                int i24 = i16 * i7 * gifFrame.c;
                if (!z3) {
                    i5 = i9;
                    int i25 = ((i22 - i21) * i7) + i24;
                    int i26 = i21;
                    while (true) {
                        i4 = i10;
                        if (i26 >= i22) {
                            break;
                        }
                        int iA = a(i24, i25, gifFrame.c);
                        if (iA != 0) {
                            iArr[i26] = iA;
                        } else if (z2 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i26++;
                        i10 = i4;
                    }
                } else {
                    int i27 = i21;
                    while (i27 < i22) {
                        int i28 = i9;
                        int i29 = iArr2[bArr[i24] & 255];
                        if (i29 != 0) {
                            iArr[i27] = i29;
                        } else if (z2 && bool2 == null) {
                            bool2 = Boolean.TRUE;
                        }
                        i24 += i7;
                        i27++;
                        i9 = i28;
                    }
                }
                bool = bool2;
                i16++;
                i9 = i5;
                i8 = i;
                i10 = i4;
                i15 = i3;
            } else {
                i3 = i2;
            }
            i5 = i9;
            i4 = i10;
            bool = bool2;
            i16++;
            i9 = i5;
            i8 = i;
            i10 = i4;
            i15 = i3;
        }
        Boolean bool3 = bool;
        if (this.f78t == null) {
            this.f78t = Boolean.valueOf(bool3 == null ? false : bool3.booleanValue());
        }
    }

    public final void c(GifFrame gifFrame) {
        GifFrame gifFrame2 = gifFrame;
        int[] iArr = this.k;
        int i = gifFrame2.d;
        int i2 = gifFrame2.b;
        int i3 = gifFrame2.c;
        int i4 = gifFrame2.a;
        boolean z2 = this.f70l == 0;
        int i5 = this.f77s;
        byte[] bArr = this.j;
        int[] iArr2 = this.a;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = gifFrame2.c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            gifFrame2 = gifFrame;
        }
        Boolean bool = this.f78t;
        this.f78t = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f78t == null && z2 && b != -1));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void clear() {
        this.f71m = null;
        byte[] bArr = this.j;
        if (bArr != null) {
            this.c.release(bArr);
        }
        int[] iArr = this.k;
        if (iArr != null) {
            this.c.release(iArr);
        }
        Bitmap bitmap = this.f72n;
        if (bitmap != null) {
            this.c.release(bitmap);
        }
        this.f72n = null;
        this.d = null;
        this.f78t = null;
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            this.c.release(bArr2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final void d(GifFrame gifFrame) {
        int i;
        int i2;
        short s2;
        StandardGifDecoder standardGifDecoder = this;
        if (gifFrame != null) {
            standardGifDecoder.d.position(gifFrame.j);
        }
        if (gifFrame == null) {
            GifHeader gifHeader = standardGifDecoder.f71m;
            i = gifHeader.f;
            i2 = gifHeader.g;
        } else {
            i = gifFrame.c;
            i2 = gifFrame.d;
        }
        int i3 = i * i2;
        byte[] bArr = standardGifDecoder.j;
        if (bArr == null || bArr.length < i3) {
            standardGifDecoder.j = standardGifDecoder.c.obtainByteArray(i3);
        }
        byte[] bArr2 = standardGifDecoder.j;
        if (standardGifDecoder.g == null) {
            standardGifDecoder.g = new short[4096];
        }
        short[] sArr = standardGifDecoder.g;
        if (standardGifDecoder.h == null) {
            standardGifDecoder.h = new byte[4096];
        }
        byte[] bArr3 = standardGifDecoder.h;
        if (standardGifDecoder.i == null) {
            standardGifDecoder.i = new byte[4097];
        }
        byte[] bArr4 = standardGifDecoder.i;
        int iH = h();
        int i4 = 1 << iH;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iH + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = standardGifDecoder.e;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int iG = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        while (i9 < i3) {
            if (iG == 0) {
                iG = g();
                if (iG <= 0) {
                    standardGifDecoder.f74p = 3;
                    break;
                }
                i14 = 0;
            }
            i16 += (bArr5[i14] & 255) << i15;
            i14++;
            iG--;
            int i21 = i15 + 8;
            i12 = i12;
            i20 = i20;
            i11 = i11;
            i7 = i7;
            i19 = i19;
            while (true) {
                if (i21 < i11) {
                    i15 = i21;
                    break;
                }
                int i22 = i6;
                int i23 = i16 & i13;
                i16 >>= i11;
                i21 -= i11;
                if (i23 == i4) {
                    i13 = i8;
                    i11 = i7;
                    i12 = i22;
                    i6 = i12;
                    i20 = -1;
                } else {
                    if (i23 == i5) {
                        i15 = i21;
                        i6 = i22;
                        break;
                    }
                    if (i20 == -1) {
                        bArr2[i17] = bArr3[i23];
                        i17++;
                        i9++;
                        i20 = i23;
                        i19 = i20;
                        i6 = i22;
                        i21 = i21;
                    } else {
                        if (i23 >= i12) {
                            bArr4[i18] = (byte) i19;
                            i18++;
                            s2 = i20;
                        } else {
                            s2 = i23;
                        }
                        while (s2 >= i4) {
                            bArr4[i18] = bArr3[s2];
                            i18++;
                            s2 = sArr[s2];
                        }
                        i19 = bArr3[s2] & 255;
                        byte b = (byte) i19;
                        bArr2[i17] = b;
                        while (true) {
                            i17++;
                            i9++;
                            if (i18 <= 0) {
                                break;
                            }
                            i18--;
                            bArr2[i17] = bArr4[i18];
                        }
                        byte[] bArr6 = bArr4;
                        if (i12 < 4096) {
                            sArr[i12] = (short) i20;
                            bArr3[i12] = b;
                            i12++;
                            if ((i12 & i13) == 0 && i12 < 4096) {
                                i11++;
                                i13 += i12;
                            }
                        }
                        i20 = i23;
                        i6 = i22;
                        i21 = i21;
                        bArr4 = bArr6;
                    }
                }
            }
            standardGifDecoder = this;
        }
        Arrays.fill(bArr2, i17, i3, (byte) 0);
    }

    @NonNull
    public final GifHeaderParser e() {
        if (this.f == null) {
            this.f = new GifHeaderParser();
        }
        return this.f;
    }

    public final Bitmap f() {
        Boolean bool = this.f78t;
        Bitmap bitmapObtain = this.c.obtain(this.f77s, this.f76r, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f79u);
        bitmapObtain.setHasAlpha(true);
        return bitmapObtain;
    }

    public final int g() {
        int iH = h();
        if (iH <= 0) {
            return iH;
        }
        ByteBuffer byteBuffer = this.d;
        byteBuffer.get(this.e, 0, Math.min(iH, byteBuffer.remaining()));
        return iH;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getByteSize() {
        return this.d.limit() + this.j.length + (this.k.length * 4);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getCurrentFrameIndex() {
        return this.f70l;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @NonNull
    public ByteBuffer getData() {
        return this.d;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getDelay(int i) {
        if (i >= 0) {
            GifHeader gifHeader = this.f71m;
            if (i < gifHeader.c) {
                return gifHeader.e.get(i).i;
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getFrameCount() {
        return this.f71m.c;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getHeight() {
        return this.f71m.g;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Deprecated
    public int getLoopCount() {
        int i = this.f71m.f68m;
        if (i == -1) {
            return 1;
        }
        return i;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getNetscapeLoopCount() {
        return this.f71m.f68m;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getNextDelay() {
        int i;
        if (this.f71m.c <= 0 || (i = this.f70l) < 0) {
            return 0;
        }
        return getDelay(i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    @Nullable
    public synchronized Bitmap getNextFrame() {
        try {
            if (this.f71m.c <= 0 || this.f70l < 0) {
                String str = f69v;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f71m.c + ", framePointer=" + this.f70l);
                }
                this.f74p = 1;
            }
            int i = this.f74p;
            if (i != 1 && i != 2) {
                this.f74p = 0;
                if (this.e == null) {
                    this.e = this.c.obtainByteArray(255);
                }
                GifFrame gifFrame = this.f71m.e.get(this.f70l);
                int i2 = this.f70l - 1;
                GifFrame gifFrame2 = i2 >= 0 ? this.f71m.e.get(i2) : null;
                int[] iArr = gifFrame.k;
                if (iArr == null) {
                    iArr = this.f71m.a;
                }
                this.a = iArr;
                if (iArr == null) {
                    String str2 = f69v;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f70l);
                    }
                    this.f74p = 1;
                    return null;
                }
                if (gifFrame.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.a = iArr2;
                    iArr2[gifFrame.h] = 0;
                    if (gifFrame.g == 2 && this.f70l == 0) {
                        this.f78t = Boolean.TRUE;
                    }
                }
                return i(gifFrame, gifFrame2);
            }
            String str3 = f69v;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f74p);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getStatus() {
        return this.f74p;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getTotalIterationCount() {
        int i = this.f71m.f68m;
        if (i == -1) {
            return 1;
        }
        if (i == 0) {
            return 0;
        }
        return i + 1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int getWidth() {
        return this.f71m.f;
    }

    public final int h() {
        return this.d.get() & 255;
    }

    public final Bitmap i(GifFrame gifFrame, GifFrame gifFrame2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.k;
        int i3 = 0;
        if (gifFrame2 == null) {
            Bitmap bitmap2 = this.f72n;
            if (bitmap2 != null) {
                this.c.release(bitmap2);
            }
            this.f72n = null;
            Arrays.fill(iArr, 0);
        }
        if (gifFrame2 != null && gifFrame2.g == 3 && this.f72n == null) {
            Arrays.fill(iArr, 0);
        }
        if (gifFrame2 != null && (i2 = gifFrame2.g) > 0) {
            if (i2 == 2) {
                if (!gifFrame.f) {
                    GifHeader gifHeader = this.f71m;
                    int i4 = gifHeader.f67l;
                    if (gifFrame.k == null || gifHeader.j != gifFrame.h) {
                        i3 = i4;
                    }
                }
                int i5 = gifFrame2.d;
                int i6 = this.f75q;
                int i7 = i5 / i6;
                int i8 = gifFrame2.b / i6;
                int i9 = gifFrame2.c / i6;
                int i10 = gifFrame2.a / i6;
                int i11 = this.f77s;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f77s;
                }
            } else if (i2 == 3 && (bitmap = this.f72n) != null) {
                int i16 = this.f77s;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f76r);
            }
        }
        d(gifFrame);
        if (gifFrame.e || this.f75q != 1) {
            b(gifFrame);
        } else {
            c(gifFrame);
        }
        if (this.f73o && ((i = gifFrame.g) == 0 || i == 1)) {
            if (this.f72n == null) {
                this.f72n = f();
            }
            Bitmap bitmap3 = this.f72n;
            int i17 = this.f77s;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f76r);
        }
        Bitmap bitmapF = f();
        int i18 = this.f77s;
        bitmapF.setPixels(iArr, 0, i18, 0, 0, i18, this.f76r);
        return bitmapF;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public int read(@Nullable InputStream inputStream, int i) {
        if (inputStream != null) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i > 0 ? i + 4096 : 16384);
                byte[] bArr = new byte[16384];
                while (true) {
                    int i2 = inputStream.read(bArr, 0, 16384);
                    if (i2 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                }
                byteArrayOutputStream.flush();
                read(byteArrayOutputStream.toByteArray());
            } catch (IOException e) {
                Log.w(f69v, "Error reading data from stream", e);
            }
        } else {
            this.f74p = 2;
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                Log.w(f69v, "Error closing stream", e2);
            }
        }
        return this.f74p;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void resetFrameIndex() {
        this.f70l = -1;
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void setData(@NonNull GifHeader gifHeader, @NonNull byte[] bArr) {
        setData(gifHeader, ByteBuffer.wrap(bArr));
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public void setDefaultBitmapConfig(@NonNull Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f79u = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    public StandardGifDecoder(@NonNull GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
        this(bitmapProvider);
        setData(gifHeader, byteBuffer, i);
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void setData(@NonNull GifHeader gifHeader, @NonNull ByteBuffer byteBuffer) {
        setData(gifHeader, byteBuffer, 1);
    }

    public StandardGifDecoder(@NonNull GifDecoder.BitmapProvider bitmapProvider) {
        this.b = new int[256];
        this.f79u = Bitmap.Config.ARGB_8888;
        this.c = bitmapProvider;
        this.f71m = new GifHeader();
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized void setData(@NonNull GifHeader gifHeader, @NonNull ByteBuffer byteBuffer, int i) {
        try {
            if (i > 0) {
                int iHighestOneBit = Integer.highestOneBit(i);
                this.f74p = 0;
                this.f71m = gifHeader;
                this.f70l = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.f73o = false;
                Iterator<GifFrame> it = gifHeader.e.iterator();
                while (it.hasNext()) {
                    if (it.next().g == 3) {
                        this.f73o = true;
                        break;
                    }
                }
                this.f75q = iHighestOneBit;
                int i2 = gifHeader.f;
                this.f77s = i2 / iHighestOneBit;
                int i3 = gifHeader.g;
                this.f76r = i3 / iHighestOneBit;
                this.j = this.c.obtainByteArray(i2 * i3);
                this.k = this.c.obtainIntArray(this.f77s * this.f76r);
            } else {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.gifdecoder.GifDecoder
    public synchronized int read(@Nullable byte[] bArr) {
        try {
            GifHeader header = e().setData(bArr).parseHeader();
            this.f71m = header;
            if (bArr != null) {
                setData(header, bArr);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f74p;
    }
}
