package com.google.zxing.datamatrix.encoder;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class X12Encoder extends C40Encoder {
    @Override // com.google.zxing.datamatrix.encoder.C40Encoder, com.google.zxing.datamatrix.encoder.Encoder
    public void a(EncoderContext encoderContext) {
        StringBuilder sb = new StringBuilder();
        while (encoderContext.i()) {
            char c = encoderContext.c();
            encoderContext.f++;
            c(c, sb);
            if (sb.length() % 3 == 0) {
                C40Encoder.h(encoderContext, sb);
                if (HighLevelEncoder.l(encoderContext.d(), encoderContext.f, f()) != f()) {
                    encoderContext.o(0);
                    break;
                }
            }
        }
        g(encoderContext, sb);
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public int c(char c, StringBuilder sb) {
        if (c == '\r') {
            sb.append((char) 0);
        } else if (c == ' ') {
            sb.append((char) 3);
        } else if (c == '*') {
            sb.append((char) 1);
        } else if (c == '>') {
            sb.append((char) 2);
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
        } else if (c < 'A' || c > 'Z') {
            HighLevelEncoder.c(c);
        } else {
            sb.append((char) (c - '3'));
        }
        return 1;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public int f() {
        return 3;
    }

    @Override // com.google.zxing.datamatrix.encoder.C40Encoder
    public void g(EncoderContext encoderContext, StringBuilder sb) {
        encoderContext.p();
        int dataCapacity = encoderContext.g().getDataCapacity() - encoderContext.a();
        encoderContext.f -= sb.length();
        if (encoderContext.f() > 1 || dataCapacity > 1 || encoderContext.f() != dataCapacity) {
            encoderContext.r((char) 254);
        }
        if (encoderContext.e() < 0) {
            encoderContext.o(0);
        }
    }
}
