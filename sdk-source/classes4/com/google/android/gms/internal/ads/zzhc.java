package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzhc extends IOException {
    public final int zza;

    public zzhc(int i) {
        this.zza = i;
    }

    public zzhc(@Nullable String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzhc(@Nullable String str, @Nullable Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzhc(@Nullable Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
