package com.bytedance.sdk.component.oq.kq.oq;

import com.bumptech.glide.load.Key;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements Serializable, Comparable<fou> {
    transient int csi;
    final byte[] fou;
    transient String rhi;
    static final char[] kq = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset oq = Charset.forName(Key.STRING_CHARSET_NAME);
    public static final fou bob = kq(new byte[0]);

    public fou(byte[] bArr) {
        this.fou = bArr;
    }

    public static fou kq(byte... bArr) {
        if (bArr != null) {
            return new fou((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public int bob() {
        return this.fou.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fou) {
            fou fouVar = (fou) obj;
            int iBob = fouVar.bob();
            byte[] bArr = this.fou;
            if (iBob == bArr.length && fouVar.kq(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public byte[] fou() {
        return (byte[]) this.fou.clone();
    }

    public int hashCode() {
        int i = this.csi;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.fou);
        this.csi = iHashCode;
        return iHashCode;
    }

    public String oq() {
        byte[] bArr = this.fou;
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = kq;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public String toString() {
        if (this.fou.length == 0) {
            return "[size=0]";
        }
        String strKq = kq();
        int iKq = kq(strKq, 64);
        if (iKq == -1) {
            if (this.fou.length <= 64) {
                return "[hex=" + oq() + "]";
            }
            return "[size=" + this.fou.length + " hex=" + kq(0, 64).oq() + "…]";
        }
        String strReplace = strKq.substring(0, iKq).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iKq >= strKq.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.fou.length + " text=" + strReplace + "…]";
    }

    public String kq() {
        String str = this.rhi;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.fou, oq);
        this.rhi = str2;
        return str2;
    }

    public fou kq(int i, int i2) {
        if (i >= 0) {
            byte[] bArr = this.fou;
            if (i2 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.fou.length + ")");
            }
            int i3 = i2 - i;
            if (i3 >= 0) {
                if (i == 0 && i2 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, i3);
                return new fou(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte kq(int i) {
        return this.fou[i];
    }

    public boolean kq(int i, fou fouVar, int i2, int i3) {
        return fouVar.kq(i2, this.fou, i, i3);
    }

    public boolean kq(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.fou;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && dgq.kq(bArr2, i, bArr, i2, i3);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public int compareTo(fou fouVar) {
        int iBob = bob();
        int iBob2 = fouVar.bob();
        int iMin = Math.min(iBob, iBob2);
        for (int i = 0; i < iMin; i++) {
            int iKq = kq(i) & 255;
            int iKq2 = fouVar.kq(i) & 255;
            if (iKq != iKq2) {
                return iKq < iKq2 ? -1 : 1;
            }
        }
        if (iBob == iBob2) {
            return 0;
        }
        return iBob < iBob2 ? -1 : 1;
    }

    public static int kq(String str, int i) {
        int length = str.length();
        int iCharCount = 0;
        int i2 = 0;
        while (iCharCount < length) {
            if (i2 == i) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i2++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
