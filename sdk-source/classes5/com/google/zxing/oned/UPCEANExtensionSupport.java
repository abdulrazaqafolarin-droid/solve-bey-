package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class UPCEANExtensionSupport {
    public static final int[] c = {1, 1, 2};
    public final UPCEANExtension2Support a = new UPCEANExtension2Support();
    public final UPCEANExtension5Support b = new UPCEANExtension5Support();

    public Result a(int i, BitArray bitArray, int i2) throws NotFoundException {
        int[] iArrD = UPCEANReader.d(bitArray, i2, false, c);
        try {
            return this.b.b(i, bitArray, iArrD);
        } catch (ReaderException unused) {
            return this.a.b(i, bitArray, iArrD);
        }
    }
}
