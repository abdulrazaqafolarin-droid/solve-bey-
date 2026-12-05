package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzas<E> extends zzak<E> {
    private final zzaq<E> zza;

    public zzas(zzaq<E> zzaqVar, int i) {
        super(zzaqVar.size(), i);
        this.zza = zzaqVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzak
    public final E zza(int i) {
        return this.zza.get(i);
    }
}
