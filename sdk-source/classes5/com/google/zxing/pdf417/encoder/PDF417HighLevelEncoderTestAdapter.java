package com.google.zxing.pdf417.encoder;

import com.google.zxing.WriterException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class PDF417HighLevelEncoderTestAdapter {
    public static String encodeHighLevel(String str, Compaction compaction, Charset charset, boolean z) throws WriterException {
        return PDF417HighLevelEncoder.e(str, compaction, charset, z);
    }
}
