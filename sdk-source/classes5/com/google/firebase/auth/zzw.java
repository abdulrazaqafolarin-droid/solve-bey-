package com.google.firebase.auth;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.firebase-auth-api.zzagi;
import com.google.android.gms.internal.firebase-auth-api.zzago;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.internal.zzcd;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzw implements Continuation<zzagi, Task<TotpSecret>> {
    private final /* synthetic */ FirebaseAuth zza;

    public zzw(FirebaseAuth firebaseAuth) {
        this.zza = firebaseAuth;
    }

    public final /* synthetic */ Object then(Task task) throws Exception {
        if (!task.isSuccessful()) {
            return Tasks.forException((Exception) Preconditions.checkNotNull(task.getException()));
        }
        zzago zzagoVar = (zzagi) task.getResult();
        if (zzagoVar instanceof zzago) {
            zzago zzagoVar2 = zzagoVar;
            return Tasks.forResult(new zzcd(Preconditions.checkNotEmpty(zzagoVar2.zzf()), Preconditions.checkNotEmpty(zzagoVar2.zze()), zzagoVar2.zzc(), zzagoVar2.zzb(), zzagoVar2.zzd(), Preconditions.checkNotEmpty(zzagoVar2.zza()), this.zza));
        }
        throw new IllegalArgumentException("Response should be an instance of StartTotpMfaEnrollmentResponse but was " + zzagoVar.getClass().getName() + ".");
    }
}
