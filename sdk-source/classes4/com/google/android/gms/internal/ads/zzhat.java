package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhat implements zzhbl {
    private final InputStream zza;

    private zzhat(InputStream inputStream) {
        this.zza = inputStream;
    }

    public static zzhbl zza(byte[] bArr) {
        return new zzhat(new ByteArrayInputStream(bArr));
    }

    @Override // com.google.android.gms.internal.ads.zzhbl
    public final zzhql zzb() throws IOException {
        try {
            return zzhql.zzg(this.zza, zzibb.zza());
        } finally {
            this.zza.close();
        }
    }
}
