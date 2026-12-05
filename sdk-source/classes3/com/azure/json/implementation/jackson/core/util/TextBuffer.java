package com.azure.json.implementation.jackson.core.util;

import com.azure.json.implementation.jackson.core.io.NumberInput;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class TextBuffer {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final char[] f0l = new char[0];
    public final BufferRecycler a;
    public char[] b;
    public int c;
    public int d;
    public ArrayList<char[]> e;
    public boolean f;
    public int g;
    public char[] h;
    public int i;
    public String j;
    public char[] k;

    public TextBuffer(BufferRecycler bufferRecycler) {
        this.a = bufferRecycler;
    }

    public static TextBuffer fromInitial(char[] cArr) {
        return new TextBuffer(null, cArr);
    }

    public final char[] a(int i) {
        BufferRecycler bufferRecycler = this.a;
        return bufferRecycler != null ? bufferRecycler.allocCharBuffer(2, i) : new char[Math.max(i, 500)];
    }

    public void append(char c) {
        if (this.c >= 0) {
            f(16);
        }
        this.j = null;
        this.k = null;
        char[] cArr = this.h;
        if (this.i >= cArr.length) {
            d(1);
            cArr = this.h;
        }
        int i = this.i;
        this.i = i + 1;
        cArr[i] = c;
    }

    public final char[] b(int i) {
        return new char[i];
    }

    public final void c() {
        this.f = false;
        this.e.clear();
        this.g = 0;
        this.i = 0;
    }

    public char[] contentsAsArray() {
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrE = e();
        this.k = cArrE;
        return cArrE;
    }

    public BigDecimal contentsAsDecimal() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.k;
        if (cArr3 != null) {
            return NumberInput.parseBigDecimal(cArr3);
        }
        int i = this.c;
        if (i < 0 || (cArr2 = this.b) == null) {
            return (this.g != 0 || (cArr = this.h) == null) ? NumberInput.parseBigDecimal(contentsAsArray()) : NumberInput.parseBigDecimal(cArr, 0, this.i);
        }
        return NumberInput.parseBigDecimal(cArr2, i, this.d);
    }

    public double contentsAsDouble() throws NumberFormatException {
        return NumberInput.parseDouble(contentsAsString());
    }

    public int contentsAsInt(boolean z2) {
        char[] cArr;
        int i = this.c;
        if (i < 0 || (cArr = this.b) == null) {
            return z2 ? -NumberInput.parseInt(this.h, 1, this.i - 1) : NumberInput.parseInt(this.h, 0, this.i);
        }
        return z2 ? -NumberInput.parseInt(cArr, i + 1, this.d - 1) : NumberInput.parseInt(cArr, i, this.d);
    }

    public long contentsAsLong(boolean z2) {
        char[] cArr;
        int i = this.c;
        if (i < 0 || (cArr = this.b) == null) {
            return z2 ? -NumberInput.parseLong(this.h, 1, this.i - 1) : NumberInput.parseLong(this.h, 0, this.i);
        }
        return z2 ? -NumberInput.parseLong(cArr, i + 1, this.d - 1) : NumberInput.parseLong(cArr, i, this.d);
    }

    public String contentsAsString() {
        if (this.j == null) {
            char[] cArr = this.k;
            if (cArr != null) {
                this.j = new String(cArr);
            } else {
                int i = this.c;
                if (i >= 0) {
                    int i2 = this.d;
                    if (i2 < 1) {
                        this.j = "";
                        return "";
                    }
                    this.j = new String(this.b, i, i2);
                } else {
                    int i3 = this.g;
                    int i4 = this.i;
                    if (i3 == 0) {
                        this.j = i4 != 0 ? new String(this.h, 0, i4) : "";
                    } else {
                        StringBuilder sb = new StringBuilder(i3 + i4);
                        ArrayList<char[]> arrayList = this.e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                char[] cArr2 = this.e.get(i5);
                                sb.append(cArr2, 0, cArr2.length);
                            }
                        }
                        sb.append(this.h, 0, this.i);
                        this.j = sb.toString();
                    }
                }
            }
        }
        return this.j;
    }

    public int contentsToWriter(Writer writer) throws IOException {
        int i;
        char[] cArr = this.k;
        if (cArr != null) {
            writer.write(cArr);
            return this.k.length;
        }
        String str = this.j;
        if (str != null) {
            writer.write(str);
            return this.j.length();
        }
        int i2 = this.c;
        if (i2 >= 0) {
            int i3 = this.d;
            if (i3 > 0) {
                writer.write(this.b, i2, i3);
            }
            return i3;
        }
        ArrayList<char[]> arrayList = this.e;
        if (arrayList != null) {
            int size = arrayList.size();
            i = 0;
            for (int i4 = 0; i4 < size; i4++) {
                char[] cArr2 = this.e.get(i4);
                int length = cArr2.length;
                writer.write(cArr2, 0, length);
                i += length;
            }
        } else {
            i = 0;
        }
        int i5 = this.i;
        if (i5 <= 0) {
            return i;
        }
        writer.write(this.h, 0, i5);
        return i + i5;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026 A[PHI: r0
  0x0026: PHI (r0v8 int) = (r0v6 int), (r0v7 int) binds: [B:6:0x0024, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void d(int i) {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        char[] cArr = this.h;
        this.f = true;
        this.e.add(cArr);
        this.g += cArr.length;
        this.i = 0;
        int length = cArr.length;
        int i2 = length + (length >> 1);
        int i3 = 500;
        if (i2 < 500) {
            i2 = i3;
        } else {
            i3 = 65536;
            if (i2 > 65536) {
                i2 = i3;
            }
        }
        this.h = b(i2);
    }

    public final char[] e() {
        int i;
        String str = this.j;
        if (str != null) {
            return str.toCharArray();
        }
        int i2 = this.c;
        if (i2 >= 0) {
            int i3 = this.d;
            if (i3 < 1) {
                return f0l;
            }
            return i2 == 0 ? Arrays.copyOf(this.b, i3) : Arrays.copyOfRange(this.b, i2, i3 + i2);
        }
        int size = size();
        if (size < 1) {
            return f0l;
        }
        char[] cArrB = b(size);
        ArrayList<char[]> arrayList = this.e;
        if (arrayList != null) {
            int size2 = arrayList.size();
            i = 0;
            for (int i4 = 0; i4 < size2; i4++) {
                char[] cArr = this.e.get(i4);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrB, i, length);
                i += length;
            }
        } else {
            i = 0;
        }
        System.arraycopy(this.h, 0, cArrB, i, this.i);
        return cArrB;
    }

    public char[] emptyAndGetCurrentSegment() {
        this.c = -1;
        this.i = 0;
        this.d = 0;
        this.b = null;
        this.j = null;
        this.k = null;
        if (this.f) {
            c();
        }
        char[] cArr = this.h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrA = a(0);
        this.h = cArrA;
        return cArrA;
    }

    public void ensureNotShared() {
        if (this.c >= 0) {
            f(16);
        }
    }

    public char[] expandCurrentSegment() {
        char[] cArr = this.h;
        int length = cArr.length;
        int i = (length >> 1) + length;
        if (i > 65536) {
            i = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i);
        this.h = cArrCopyOf;
        return cArrCopyOf;
    }

    public final void f(int i) {
        int i2 = this.d;
        this.d = 0;
        char[] cArr = this.b;
        this.b = null;
        int i3 = this.c;
        this.c = -1;
        int i4 = i + i2;
        char[] cArr2 = this.h;
        if (cArr2 == null || i4 > cArr2.length) {
            this.h = a(i4);
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, this.h, 0, i2);
        }
        this.g = 0;
        this.i = i2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027 A[PHI: r1
  0x0027: PHI (r1v7 int) = (r1v5 int), (r1v6 int) binds: [B:6:0x0025, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public char[] finishCurrentSegment() {
        if (this.e == null) {
            this.e = new ArrayList<>();
        }
        this.f = true;
        this.e.add(this.h);
        int length = this.h.length;
        this.g += length;
        this.i = 0;
        int i = length + (length >> 1);
        int i2 = 500;
        if (i < 500) {
            i = i2;
        } else {
            i2 = 65536;
            if (i > 65536) {
                i = i2;
            }
        }
        char[] cArrB = b(i);
        this.h = cArrB;
        return cArrB;
    }

    public char[] getBufferWithoutReset() {
        return this.h;
    }

    public char[] getCurrentSegment() {
        if (this.c >= 0) {
            f(1);
        } else {
            char[] cArr = this.h;
            if (cArr == null) {
                this.h = a(0);
            } else if (this.i >= cArr.length) {
                d(1);
            }
        }
        return this.h;
    }

    public int getCurrentSegmentSize() {
        return this.i;
    }

    public char[] getTextBuffer() {
        if (this.c >= 0) {
            return this.b;
        }
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.k = charArray;
            return charArray;
        }
        if (this.f) {
            return contentsAsArray();
        }
        char[] cArr2 = this.h;
        return cArr2 == null ? f0l : cArr2;
    }

    public int getTextOffset() {
        int i = this.c;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    public boolean hasTextAsCharacters() {
        return this.c >= 0 || this.k != null || this.j == null;
    }

    public void releaseBuffers() {
        char[] cArr;
        this.c = -1;
        this.i = 0;
        this.d = 0;
        this.b = null;
        this.k = null;
        if (this.f) {
            c();
        }
        BufferRecycler bufferRecycler = this.a;
        if (bufferRecycler == null || (cArr = this.h) == null) {
            return;
        }
        this.h = null;
        bufferRecycler.releaseCharBuffer(2, cArr);
    }

    public void resetWith(char c) {
        this.c = -1;
        this.d = 0;
        this.j = null;
        this.k = null;
        if (this.f) {
            c();
        } else if (this.h == null) {
            this.h = a(1);
        }
        this.h[0] = c;
        this.g = 1;
        this.i = 1;
    }

    public void resetWithCopy(char[] cArr, int i, int i2) {
        this.b = null;
        this.c = -1;
        this.d = 0;
        this.j = null;
        this.k = null;
        if (this.f) {
            c();
        } else if (this.h == null) {
            this.h = a(i2);
        }
        this.g = 0;
        this.i = 0;
        append(cArr, i, i2);
    }

    public void resetWithEmpty() {
        this.c = -1;
        this.i = 0;
        this.d = 0;
        this.b = null;
        this.j = null;
        this.k = null;
        if (this.f) {
            c();
        }
    }

    public void resetWithShared(char[] cArr, int i, int i2) {
        this.j = null;
        this.k = null;
        this.b = cArr;
        this.c = i;
        this.d = i2;
        if (this.f) {
            c();
        }
    }

    public void resetWithString(String str) {
        this.b = null;
        this.c = -1;
        this.d = 0;
        this.j = str;
        this.k = null;
        if (this.f) {
            c();
        }
        this.i = 0;
    }

    public String setCurrentAndReturn(int i) {
        this.i = i;
        if (this.g > 0) {
            return contentsAsString();
        }
        String str = i == 0 ? "" : new String(this.h, 0, i);
        this.j = str;
        return str;
    }

    public void setCurrentLength(int i) {
        this.i = i;
    }

    public int size() {
        if (this.c >= 0) {
            return this.d;
        }
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.j;
        return str != null ? str.length() : this.g + this.i;
    }

    public String toString() {
        return contentsAsString();
    }

    public TextBuffer(BufferRecycler bufferRecycler, char[] cArr) {
        this.a = bufferRecycler;
        this.h = cArr;
        this.i = cArr.length;
        this.c = -1;
    }

    public char[] expandCurrentSegment(int i) {
        char[] cArr = this.h;
        if (cArr.length >= i) {
            return cArr;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i);
        this.h = cArrCopyOf;
        return cArrCopyOf;
    }

    public void append(char[] cArr, int i, int i2) {
        if (this.c >= 0) {
            f(i2);
        }
        this.j = null;
        this.k = null;
        char[] cArr2 = this.h;
        int length = cArr2.length;
        int i3 = this.i;
        int i4 = length - i3;
        if (i4 >= i2) {
            System.arraycopy(cArr, i, cArr2, i3, i2);
            this.i += i2;
            return;
        }
        if (i4 > 0) {
            System.arraycopy(cArr, i, cArr2, i3, i4);
            i += i4;
            i2 -= i4;
        }
        do {
            d(i2);
            int iMin = Math.min(this.h.length, i2);
            System.arraycopy(cArr, i, this.h, 0, iMin);
            this.i += iMin;
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    public void resetWithCopy(String str, int i, int i2) {
        this.b = null;
        this.c = -1;
        this.d = 0;
        this.j = null;
        this.k = null;
        if (this.f) {
            c();
        } else if (this.h == null) {
            this.h = a(i2);
        }
        this.g = 0;
        this.i = 0;
        append(str, i, i2);
    }

    public void append(String str, int i, int i2) {
        if (this.c >= 0) {
            f(i2);
        }
        this.j = null;
        this.k = null;
        char[] cArr = this.h;
        int length = cArr.length;
        int i3 = this.i;
        int i4 = length - i3;
        if (i4 >= i2) {
            str.getChars(i, i + i2, cArr, i3);
            this.i += i2;
            return;
        }
        if (i4 > 0) {
            int i5 = i + i4;
            str.getChars(i, i5, cArr, i3);
            i2 -= i4;
            i = i5;
        }
        while (true) {
            d(i2);
            int iMin = Math.min(this.h.length, i2);
            int i6 = i + iMin;
            str.getChars(i, i6, this.h, 0);
            this.i += iMin;
            i2 -= iMin;
            if (i2 <= 0) {
                return;
            } else {
                i = i6;
            }
        }
    }
}
