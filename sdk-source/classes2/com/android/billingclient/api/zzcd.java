package com.android.billingclient.api;

import androidx.core.util.Consumer;
import com.google.android.gms.internal.play_billing.zzic;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class zzcd implements com.google.android.gms.internal.play_billing.zzcr {
    public final /* synthetic */ Consumer a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ zzch c;
    public final /* synthetic */ int d;

    public zzcd(zzch zzchVar, int i2, Consumer consumer, Runnable runnable) {
        this.d = i2;
        this.a = consumer;
        this.b = runnable;
        Objects.requireNonNull(zzchVar);
        this.c = zzchVar;
    }

    public final void zza(Throwable th) {
        if (th instanceof TimeoutException) {
            this.c.r1(zzic.zzaX, 28, zzcm.E);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            this.c.r1(zzic.zzaQ, 28, zzcm.E);
            com.google.android.gms.internal.play_billing.zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        this.b.run();
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        zzch zzchVar = this.c;
        if (!zzch.o1(iIntValue)) {
            this.b.run();
        } else {
            this.a.accept(zzchVar.p1(this.d, num.intValue()));
        }
    }
}
