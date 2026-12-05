package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class Encoder {
    public static final int DEFAULT_AZTEC_LAYERS = 0;
    public static final int DEFAULT_EC_PERCENT = 33;
    public static final int[] a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static int[] a(BitArray bitArray, int i, int i2) {
        int[] iArr = new int[i2];
        int size = bitArray.getSize() / i;
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                i4 |= bitArray.get((i3 * i) + i5) ? 1 << ((i - i5) - 1) : 0;
            }
            iArr[i3] = i4;
        }
        return iArr;
    }

    public static void b(BitMatrix bitMatrix, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bitMatrix.set(i5, i4);
                    bitMatrix.set(i5, i6);
                    bitMatrix.set(i4, i5);
                    bitMatrix.set(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bitMatrix.set(i7, i7);
        int i8 = i7 + 1;
        bitMatrix.set(i8, i7);
        bitMatrix.set(i7, i8);
        int i9 = i + i2;
        bitMatrix.set(i9, i7);
        bitMatrix.set(i9, i8);
        bitMatrix.set(i9, i9 - 1);
    }

    public static void c(BitMatrix bitMatrix, boolean z, int i, BitArray bitArray) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (bitArray.get(i3)) {
                    bitMatrix.set(i4, i2 - 5);
                }
                if (bitArray.get(i3 + 7)) {
                    bitMatrix.set(i2 + 5, i4);
                }
                if (bitArray.get(20 - i3)) {
                    bitMatrix.set(i4, i2 + 5);
                }
                if (bitArray.get(27 - i3)) {
                    bitMatrix.set(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (bitArray.get(i3)) {
                bitMatrix.set(i5, i2 - 7);
            }
            if (bitArray.get(i3 + 10)) {
                bitMatrix.set(i2 + 7, i5);
            }
            if (bitArray.get(29 - i3)) {
                bitMatrix.set(i5, i2 + 7);
            }
            if (bitArray.get(39 - i3)) {
                bitMatrix.set(i2 - 7, i5);
            }
            i3++;
        }
    }

    public static BitArray d(BitArray bitArray, int i, int i2) {
        int size = bitArray.getSize() / i2;
        ReedSolomonEncoder reedSolomonEncoder = new ReedSolomonEncoder(f(i2));
        int i3 = i / i2;
        int[] iArrA = a(bitArray, i2, i3);
        reedSolomonEncoder.encode(iArrA, i3 - size);
        BitArray bitArray2 = new BitArray();
        bitArray2.appendBits(0, i % i2);
        for (int i4 : iArrA) {
            bitArray2.appendBits(i4, i2);
        }
        return bitArray2;
    }

    public static BitArray e(boolean z, int i, int i2) {
        BitArray bitArray = new BitArray();
        if (z) {
            bitArray.appendBits(i - 1, 2);
            bitArray.appendBits(i2 - 1, 6);
            return d(bitArray, 28, 4);
        }
        bitArray.appendBits(i - 1, 5);
        bitArray.appendBits(i2 - 1, 11);
        return d(bitArray, 40, 4);
    }

    public static AztecCode encode(String str) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1));
    }

    public static GenericGF f(int i) {
        if (i == 4) {
            return GenericGF.AZTEC_PARAM;
        }
        if (i == 6) {
            return GenericGF.AZTEC_DATA_6;
        }
        if (i == 8) {
            return GenericGF.AZTEC_DATA_8;
        }
        if (i == 10) {
            return GenericGF.AZTEC_DATA_10;
        }
        if (i == 12) {
            return GenericGF.AZTEC_DATA_12;
        }
        throw new IllegalArgumentException("Unsupported word size " + i);
    }

    public static BitArray g(BitArray bitArray, int i) {
        BitArray bitArray2 = new BitArray();
        int size = bitArray.getSize();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < size) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= size || bitArray.get(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                bitArray2.appendBits(i7, i);
            } else {
                if (i7 == 0) {
                    bitArray2.appendBits(i4 | 1, i);
                } else {
                    bitArray2.appendBits(i4, i);
                }
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return bitArray2;
    }

    public static int h(int i, boolean z) {
        return ((z ? 88 : 112) + (i * 16)) * i;
    }

    public static AztecCode encode(String str, int i, int i2) {
        return encode(str.getBytes(StandardCharsets.ISO_8859_1), i, i2, (Charset) null);
    }

    public static AztecCode encode(String str, int i, int i2, Charset charset) {
        return encode(str.getBytes(charset != null ? charset : StandardCharsets.ISO_8859_1), i, i2, charset);
    }

    public static AztecCode encode(byte[] bArr) {
        return encode(bArr, 33, 0, (Charset) null);
    }

    public static AztecCode encode(byte[] bArr, int i, int i2) {
        return encode(bArr, i, i2, (Charset) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AztecCode encode(byte[] bArr, int i, int i2, Charset charset) {
        BitArray bitArrayG;
        int i3;
        boolean z;
        int iAbs;
        int iH;
        int i4;
        BitArray bitArrayEncode = new HighLevelEncoder(bArr, charset).encode();
        int size = ((bitArrayEncode.getSize() * i) / 100) + 11;
        int size2 = bitArrayEncode.getSize() + size;
        int i5 = 4;
        int i6 = 1;
        if (i2 != 0) {
            boolean z2 = i2 < 0;
            iAbs = Math.abs(i2);
            if (iAbs <= (z2 ? 4 : 32)) {
                iH = h(iAbs, z2);
                i3 = a[iAbs];
                int i7 = iH - (iH % i3);
                bitArrayG = g(bitArrayEncode, i3);
                if (bitArrayG.getSize() + size > i7) {
                    z = z2;
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
                if (z2) {
                    z = z2;
                    if (bitArrayG.getSize() > i3 * 64) {
                        throw new IllegalArgumentException("Data to large for user specified layer");
                    }
                }
            } else {
                throw new IllegalArgumentException(String.format("Illegal value %s for layers", Integer.valueOf(i2)));
            }
        } else {
            BitArray bitArrayG2 = null;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i8 <= 32) {
                    boolean z3 = i8 <= 3 ? i6 : 0;
                    int i10 = z3 != 0 ? i8 + 1 : i8;
                    int iH2 = h(i10, z3);
                    if (size2 <= iH2) {
                        if (bitArrayG2 == null || i9 != a[i10]) {
                            int i11 = a[i10];
                            i9 = i11;
                            bitArrayG2 = g(bitArrayEncode, i11);
                        }
                        int i12 = iH2 - (iH2 % i9);
                        if ((z3 == 0 || bitArrayG2.getSize() <= i9 * 64) && bitArrayG2.getSize() + size <= i12) {
                            bitArrayG = bitArrayG2;
                            i3 = i9;
                            z = z3;
                            iAbs = i10;
                            iH = iH2;
                            break;
                        }
                    }
                    i8++;
                    i6 = i6;
                    i5 = 4;
                } else {
                    throw new IllegalArgumentException("Data too large for an Aztec code");
                }
            }
        }
        BitArray bitArrayD = d(bitArrayG, iH, i3);
        int size3 = bitArrayG.getSize() / i3;
        BitArray bitArrayE = e(z, iAbs, size3);
        int i13 = (z ? 11 : 14) + (iAbs * 4);
        int[] iArr = new int[i13];
        int i14 = 2;
        if (z) {
            for (int i15 = 0; i15 < i13; i15++) {
                iArr[i15] = i15;
            }
            i4 = i13;
        } else {
            int i16 = i13 / 2;
            i4 = i13 + 1 + (((i16 - 1) / 15) * 2);
            int i17 = i4 / 2;
            for (int i18 = 0; i18 < i16; i18++) {
                int i19 = (i18 / 15) + i18;
                iArr[(i16 - i18) - 1] = (i17 - i19) - 1;
                iArr[i16 + i18] = i19 + i17 + i6;
            }
        }
        BitMatrix bitMatrix = new BitMatrix(i4);
        int i20 = 0;
        int i21 = 0;
        while (i20 < iAbs) {
            int i22 = ((iAbs - i20) * i5) + (z ? 9 : 12);
            int i23 = 0;
            while (i23 < i22) {
                int i24 = i23 * 2;
                int i25 = 0;
                while (i25 < i14) {
                    if (bitArrayD.get(i21 + i24 + i25)) {
                        int i26 = i20 * 2;
                        bitMatrix.set(iArr[i26 + i25], iArr[i26 + i23]);
                    }
                    if (bitArrayD.get((i22 * 2) + i21 + i24 + i25)) {
                        int i27 = i20 * 2;
                        bitMatrix.set(iArr[i27 + i23], iArr[((i13 - 1) - i27) - i25]);
                    }
                    if (bitArrayD.get((i22 * 4) + i21 + i24 + i25)) {
                        int i28 = (i13 - 1) - (i20 * 2);
                        bitMatrix.set(iArr[i28 - i25], iArr[i28 - i23]);
                    }
                    if (bitArrayD.get((i22 * 6) + i21 + i24 + i25)) {
                        int i29 = i20 * 2;
                        bitMatrix.set(iArr[((i13 - 1) - i29) - i23], iArr[i29 + i25]);
                    }
                    i25++;
                    i14 = 2;
                }
                i23++;
                i14 = 2;
            }
            i21 += i22 * 8;
            i20++;
            i5 = 4;
            i14 = 2;
        }
        c(bitMatrix, z, i4, bitArrayE);
        if (z) {
            b(bitMatrix, i4 / 2, 5);
        } else {
            int i30 = i4 / 2;
            b(bitMatrix, i30, 7);
            int i31 = 0;
            int i32 = 0;
            while (i32 < (i13 / 2) - 1) {
                for (int i33 = i30 & 1; i33 < i4; i33 += 2) {
                    int i34 = i30 - i31;
                    bitMatrix.set(i34, i33);
                    int i35 = i30 + i31;
                    bitMatrix.set(i35, i33);
                    bitMatrix.set(i33, i34);
                    bitMatrix.set(i33, i35);
                }
                i32 += 15;
                i31 += 16;
            }
        }
        AztecCode aztecCode = new AztecCode();
        aztecCode.setCompact(z);
        aztecCode.setSize(i4);
        aztecCode.setLayers(iAbs);
        aztecCode.setCodeWords(size3);
        aztecCode.setMatrix(bitMatrix);
        return aztecCode;
    }
}
