package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
class C40Encoder implements Encoder {
    public static String e(CharSequence charSequence) {
        int iCharAt = (charSequence.charAt(0) * 1600) + (charSequence.charAt(1) * '(') + charSequence.charAt(2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }

    public static void h(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.s(e(sb));
        sb.delete(0, 3);
    }

    @Override // com.google.zxing.datamatrix.encoder.Encoder
    public void a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.i()) {
            char c = encoderContext.c();
            encoderContext.f++;
            int iC = c(c, sb);
            int iA = encoderContext.a() + ((sb.length() / 3) * 2);
            encoderContext.q(iA);
            int dataCapacity = encoderContext.g().getDataCapacity() - iA;
            if (!encoderContext.i()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && dataCapacity != 2) {
                    iC = b(encoderContext, sb, sb2, iC);
                }
                while (sb.length() % 3 == 1 && (iC > 3 || dataCapacity != 1)) {
                    iC = b(encoderContext, sb, sb2, iC);
                }
                break;
            }
            if (sb.length() % 3 == 0 && HighLevelEncoder.l(encoderContext.d(), encoderContext.f, f()) != f()) {
                encoderContext.o(0);
                break;
            }
        }
        g(encoderContext, sb);
    }

    public final int b(EncoderContext encoderContext, StringBuilder sb, StringBuilder sb2, int i) {
        int length = sb.length();
        sb.delete(length - i, length);
        encoderContext.f--;
        int iC = c(encoderContext.c(), sb2);
        encoderContext.k();
        return iC;
    }

    public int c(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c > 127) {
            sb.append("\u0001\u001e");
            return c((char) (c - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c - '`'));
        return 2;
    }

    public void d(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        int i = encoderContext.f;
        int length = 0;
        int iC = 0;
        while (encoderContext.i()) {
            char c = encoderContext.c();
            encoderContext.f++;
            iC = c(c, sb);
            if (sb.length() % 3 == 0) {
                i = encoderContext.f;
                length = sb.length();
            }
        }
        if (length != sb.length()) {
            int iA = encoderContext.a() + ((sb.length() / 3) * 2) + 1;
            encoderContext.q(iA);
            int dataCapacity = encoderContext.g().getDataCapacity() - iA;
            int length2 = sb.length() % 3;
            if ((length2 == 2 && dataCapacity != 2) || (length2 == 1 && (iC > 3 || dataCapacity != 1))) {
                sb.setLength(length);
                encoderContext.f = i;
            }
        }
        if (sb.length() > 0) {
            encoderContext.r((char) 230);
        }
        g(encoderContext, sb);
    }

    public int f() {
        return 1;
    }

    public void g(EncoderContext encoderContext, StringBuilder sb) {
        int length = (sb.length() / 3) * 2;
        int length2 = sb.length() % 3;
        int iA = encoderContext.a() + length;
        encoderContext.q(iA);
        int dataCapacity = encoderContext.g().getDataCapacity() - iA;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                h(encoderContext, sb);
            }
            if (encoderContext.i()) {
                encoderContext.r((char) 254);
            }
        } else if (dataCapacity == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                h(encoderContext, sb);
            }
            if (encoderContext.i()) {
                encoderContext.r((char) 254);
            }
            encoderContext.f--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb.length() >= 3) {
                h(encoderContext, sb);
            }
            if (dataCapacity > 0 || encoderContext.i()) {
                encoderContext.r((char) 254);
            }
        }
        encoderContext.o(0);
    }
}
