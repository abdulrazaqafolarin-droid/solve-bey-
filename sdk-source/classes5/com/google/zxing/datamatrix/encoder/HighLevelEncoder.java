package com.google.zxing.datamatrix.encoder;

import com.google.protobuf.Reader;
import com.google.zxing.Dimension;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class HighLevelEncoder {
    public static int a(float[] fArr, int[] iArr, int i, byte[] bArr) {
        for (int i2 = 0; i2 < 6; i2++) {
            int iCeil = (int) Math.ceil(fArr[i2]);
            iArr[i2] = iCeil;
            if (i > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i = iCeil;
            }
            if (i == iCeil) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    public static int b(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    public static void c(char c) {
        String hexString = Integer.toHexString(c);
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }

    public static boolean d(char c) {
        return c >= '0' && c <= '9';
    }

    public static int determineConsecutiveDigitCount(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = i;
        while (i2 < length && d(charSequence.charAt(i2))) {
            i2++;
        }
        return i2 - i;
    }

    public static boolean e(char c) {
        return c >= 128 && c <= 255;
    }

    public static String encodeHighLevel(String str) {
        return encodeHighLevel(str, SymbolShapeHint.FORCE_NONE, null, null, false);
    }

    public static boolean f(char c) {
        return c == ' ' || (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z');
    }

    public static boolean g(char c) {
        return c >= ' ' && c <= '^';
    }

    public static boolean h(char c) {
        return c == ' ' || (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z');
    }

    public static boolean i(char c) {
        return k(c) || c == ' ' || (c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z');
    }

    public static boolean j(char c) {
        return false;
    }

    public static boolean k(char c) {
        return c == '\r' || c == '*' || c == '>';
    }

    public static int l(CharSequence charSequence, int i, int i2) {
        int iM = m(charSequence, i, i2);
        if (i2 == 3 && iM == 3) {
            int iMin = Math.min(i + 3, charSequence.length());
            while (i < iMin) {
                if (!i(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        } else if (i2 == 4 && iM == 4) {
            int iMin2 = Math.min(i + 4, charSequence.length());
            while (i < iMin2) {
                if (!g(charSequence.charAt(i))) {
                    return 0;
                }
                i++;
            }
        }
        return iM;
    }

    public static int m(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        int i3;
        int i4;
        int i5;
        int i6;
        if (i >= charSequence.length()) {
            return i2;
        }
        float f = 2.0f;
        int i7 = 5;
        int i8 = 2;
        int i9 = 4;
        int i10 = 3;
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i2] = 0.0f;
        }
        byte[] bArr = new byte[6];
        int[] iArr = new int[6];
        int i11 = 0;
        while (true) {
            int i12 = i + i11;
            if (i12 == charSequence.length()) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                int iA = a(fArr, iArr, Reader.READ_DONE, bArr);
                int iB = b(bArr);
                if (iArr[0] == iA) {
                    return 0;
                }
                if (iB == 1) {
                    if (bArr[i7] > 0) {
                        return i7;
                    }
                    if (bArr[i9] > 0) {
                        return i9;
                    }
                    if (bArr[i8] > 0) {
                        return i8;
                    }
                    if (bArr[i10] > 0) {
                        return i10;
                    }
                }
                return 1;
            }
            char cCharAt = charSequence.charAt(i12);
            i11++;
            if (d(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (e(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + f;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + 1.0f;
            }
            if (f(cCharAt)) {
                fArr[1] = fArr[1] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[1] = fArr[1] + 2.6666667f;
            } else {
                fArr[1] = fArr[1] + 1.3333334f;
            }
            if (h(cCharAt)) {
                fArr[i8] = fArr[i8] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[i8] = fArr[i8] + 2.6666667f;
            } else {
                fArr[i8] = fArr[i8] + 1.3333334f;
            }
            if (i(cCharAt)) {
                fArr[i10] = fArr[i10] + 0.6666667f;
            } else if (e(cCharAt)) {
                fArr[i10] = fArr[i10] + 4.3333335f;
            } else {
                fArr[i10] = fArr[i10] + 3.3333333f;
            }
            if (g(cCharAt)) {
                fArr[i9] = fArr[i9] + 0.75f;
            } else if (e(cCharAt)) {
                fArr[i9] = fArr[i9] + 4.25f;
            } else {
                fArr[i9] = fArr[i9] + 3.25f;
            }
            if (j(cCharAt)) {
                i3 = 5;
                fArr[5] = fArr[5] + 4.0f;
            } else {
                i3 = 5;
                fArr[5] = fArr[5] + 1.0f;
            }
            if (i11 >= i9) {
                Arrays.fill(bArr, (byte) 0);
                Arrays.fill(iArr, 0);
                a(fArr, iArr, Reader.READ_DONE, bArr);
                if (iArr[0] < o(iArr[i3], iArr[1], iArr[i8], iArr[i10], iArr[i9])) {
                    return 0;
                }
                int i13 = iArr[i3];
                if (i13 < iArr[0] || i13 + 1 < n(iArr[1], iArr[2], iArr[3], iArr[i9])) {
                    return 5;
                }
                if (iArr[i9] + 1 < o(iArr[5], iArr[1], iArr[2], iArr[3], iArr[0])) {
                    return i9;
                }
                if (iArr[2] + 1 < o(iArr[5], iArr[1], iArr[i9], iArr[3], iArr[0])) {
                    return 2;
                }
                if (iArr[3] + 1 < o(iArr[5], iArr[1], iArr[4], iArr[2], iArr[0])) {
                    return 3;
                }
                i4 = 4;
                i6 = 2;
                if (iArr[1] + 1 < n(iArr[0], iArr[5], iArr[4], iArr[2])) {
                    int i14 = iArr[1];
                    int i15 = iArr[3];
                    if (i14 < i15) {
                        return 1;
                    }
                    if (i14 == i15) {
                        for (int i16 = i + i11 + 1; i16 < charSequence.length(); i16++) {
                            char cCharAt2 = charSequence.charAt(i16);
                            if (k(cCharAt2)) {
                                return 3;
                            }
                            if (!i(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                    i5 = 3;
                } else {
                    i5 = 3;
                }
                i7 = 5;
            } else {
                i7 = i3;
                i4 = i9;
                i5 = i10;
                i6 = i8;
            }
            i9 = i4;
            i8 = i6;
            i10 = i5;
            f = 2.0f;
        }
    }

    public static int n(int i, int i2, int i3, int i4) {
        return Math.min(i, Math.min(i2, Math.min(i3, i4)));
    }

    public static int o(int i, int i2, int i3, int i4, int i5) {
        return Math.min(n(i, i2, i3, i4), i5);
    }

    public static char p(int i) {
        int i2 = (i * 149) % 253;
        int i3 = i2 + 130;
        if (i3 > 254) {
            i3 = i2 - 124;
        }
        return (char) i3;
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, Dimension dimension, Dimension dimension2) {
        return encodeHighLevel(str, symbolShapeHint, dimension, dimension2, false);
    }

    public static String encodeHighLevel(String str, SymbolShapeHint symbolShapeHint, Dimension dimension, Dimension dimension2, boolean z) {
        C40Encoder c40Encoder = new C40Encoder();
        int iE = 0;
        Encoder[] encoderArr = {new ASCIIEncoder(), c40Encoder, new TextEncoder(), new X12Encoder(), new EdifactEncoder(), new Base256Encoder()};
        EncoderContext encoderContext = new EncoderContext(str);
        encoderContext.n(symbolShapeHint);
        encoderContext.l(dimension, dimension2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.r((char) 236);
            encoderContext.m(2);
            encoderContext.f += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            encoderContext.r((char) 237);
            encoderContext.m(2);
            encoderContext.f += 7;
        }
        if (z) {
            c40Encoder.d(encoderContext);
            iE = encoderContext.e();
            encoderContext.j();
        }
        while (encoderContext.i()) {
            encoderArr[iE].a(encoderContext);
            if (encoderContext.e() >= 0) {
                iE = encoderContext.e();
                encoderContext.j();
            }
        }
        int iA = encoderContext.a();
        encoderContext.p();
        int dataCapacity = encoderContext.g().getDataCapacity();
        if (iA < dataCapacity && iE != 0 && iE != 5 && iE != 4) {
            encoderContext.r((char) 254);
        }
        StringBuilder sbB = encoderContext.b();
        if (sbB.length() < dataCapacity) {
            sbB.append((char) 129);
        }
        while (sbB.length() < dataCapacity) {
            sbB.append(p(sbB.length() + 1));
        }
        return encoderContext.b().toString();
    }
}
