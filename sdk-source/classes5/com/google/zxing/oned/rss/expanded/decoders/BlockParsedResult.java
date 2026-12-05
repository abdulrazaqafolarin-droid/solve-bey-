package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class BlockParsedResult {
    public final DecodedInformation a;
    public final boolean b;

    public BlockParsedResult() {
        this(null, false);
    }

    public DecodedInformation a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public BlockParsedResult(DecodedInformation decodedInformation, boolean z) {
        this.b = z;
        this.a = decodedInformation;
    }
}
