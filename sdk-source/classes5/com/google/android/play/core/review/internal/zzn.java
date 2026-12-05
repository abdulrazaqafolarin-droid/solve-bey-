package com.google.android.play.core.review.internal;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzn extends zzj {
    public final /* synthetic */ zzt b;

    public zzn(zzt zztVar) {
        this.b = zztVar;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        zzt zztVar = this.b;
        if (zztVar.m != null) {
            zztVar.b.zzd("Unbind from service.", new Object[0]);
            zzt zztVar2 = this.b;
            zztVar2.a.unbindService(zztVar2.l);
            this.b.g = false;
            this.b.m = null;
            this.b.l = null;
        }
        this.b.o();
    }
}
