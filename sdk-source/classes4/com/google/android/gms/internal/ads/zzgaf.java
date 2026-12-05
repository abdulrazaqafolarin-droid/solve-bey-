package com.google.android.gms.internal.ads;

import androidx.datastore.core.DataStore;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzgaf implements zzfyv {

    @NotNull
    private final CoroutineScope zza;

    @NotNull
    private final Mutex zzb;

    @NotNull
    private final Mutex zzc;

    @NotNull
    private final Mutex zzd;
    private boolean zze;
    private zzfyt zzf;
    private boolean zzg;

    @NotNull
    private final DataStore zzh;

    @NotNull
    private final zzdvj zzi;

    public zzgaf(@NotNull DataStore dataStore, @NotNull zzfzh zzfzhVar, @NotNull zzdvj zzdvjVar, @NotNull zzfze zzfzeVar) {
        Intrinsics.checkNotNullParameter(dataStore, "adQualityDataStore");
        Intrinsics.checkNotNullParameter(zzfzhVar, "coroutineScopeProvider");
        Intrinsics.checkNotNullParameter(zzdvjVar, "dataPinger");
        Intrinsics.checkNotNullParameter(zzfzeVar, "clock");
        this.zzi = zzdvjVar;
        this.zza = zzfzhVar.zza();
        this.zzb = MutexKt.Mutex$default(false, 1, (Object) null);
        this.zzc = MutexKt.Mutex$default(false, 1, (Object) null);
        this.zzd = MutexKt.Mutex$default(false, 1, (Object) null);
        this.zzh = dataStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzs(String str, Continuation continuation) throws Throwable {
        zzfzk zzfzkVar;
        Mutex mutex;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof zzfzk) {
            zzfzkVar = (zzfzk) continuation;
            int i = zzfzkVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfzkVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfzkVar = new zzfzk(this, continuation);
            }
        } else {
            zzfzkVar = new zzfzk(this, continuation);
        }
        Object obj = zzfzkVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfzkVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.zzd;
                zzfzkVar.zza = str;
                zzfzkVar.zzb = mutex;
                zzfzkVar.zze = 1;
                if (mutex.lock((Object) null, zzfzkVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzfzkVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) zzfzkVar.zzb;
            String str2 = (String) zzfzkVar.zza;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            str = str2;
            DataStore dataStore = this.zzh;
            zzfzl zzfzlVar = new zzfzl(str, null);
            zzfzkVar.zza = mutex;
            zzfzkVar.zzb = null;
            zzfzkVar.zze = 2;
            Object objUpdateData = dataStore.updateData(zzfzlVar, zzfzkVar);
            if (objUpdateData != coroutine_suspended) {
                Mutex mutex4 = mutex;
                obj = objUpdateData;
                mutex2 = mutex4;
                mutex2.unlock((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex;
            th = th3;
            mutex2 = mutex5;
            mutex2.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzt(Continuation continuation) throws Throwable {
        zzfzn zzfznVar;
        Mutex mutex;
        Mutex mutex2;
        Throwable th;
        if (continuation instanceof zzfzn) {
            zzfznVar = (zzfzn) continuation;
            int i = zzfznVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfznVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzfznVar = new zzfzn(this, continuation);
            }
        } else {
            zzfznVar = new zzfzn(this, continuation);
        }
        Object obj = zzfznVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfznVar.zzd;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.zzd;
                zzfznVar.zza = mutex;
                zzfznVar.zzd = 1;
                if (mutex.lock((Object) null, zzfznVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) zzfznVar.zza;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            Mutex mutex3 = (Mutex) zzfznVar.zza;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            DataStore dataStore = this.zzh;
            zzfzo zzfzoVar = new zzfzo(null);
            zzfznVar.zza = mutex;
            zzfznVar.zzd = 2;
            Object objUpdateData = dataStore.updateData(zzfzoVar, zzfznVar);
            if (objUpdateData != coroutine_suspended) {
                mutex2 = mutex;
                obj = objUpdateData;
                mutex2.unlock((Object) null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            mutex2 = mutex;
            th = th3;
            mutex2.unlock((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzu(long j, Continuation continuation) {
        zzfzm zzfzmVar;
        Mutex mutex;
        if (continuation instanceof zzfzm) {
            zzfzmVar = (zzfzm) continuation;
            int i = zzfzmVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfzmVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfzmVar = new zzfzm(this, continuation);
            }
        } else {
            zzfzmVar = new zzfzm(this, continuation);
        }
        Object obj = zzfzmVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfzmVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.zzb;
            zzfzmVar.zzb = mutex2;
            zzfzmVar.zza = j;
            zzfzmVar.zze = 1;
            if (mutex2.lock((Object) null, zzfzmVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzfzmVar.zza;
            mutex = (Mutex) zzfzmVar.zzb;
            ResultKt.throwOnFailure(obj);
        }
        try {
            zzfyt zzfytVar = this.zzf;
            if (zzfytVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar = null;
            }
            zzfyt zzfytVar2 = this.zzf;
            if (zzfytVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar2 = null;
            }
            long jZzi = j - zzfytVar2.zzi();
            zzfyt zzfytVar3 = this.zzf;
            if (zzfytVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar3 = null;
            }
            zzfytVar.zzb(jZzi - zzfytVar3.zzg());
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzv(Continuation continuation) throws Throwable {
        zzfzr zzfzrVar;
        Mutex mutex;
        Mutex mutex2;
        zzfyu zzfyuVar;
        Mutex mutex3;
        if (continuation instanceof zzfzr) {
            zzfzrVar = (zzfzr) continuation;
            int i = zzfzrVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfzrVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfzrVar = new zzfzr(this, continuation);
            }
        } else {
            zzfzrVar = new zzfzr(this, continuation);
        }
        Object objUpdateData = zzfzrVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfzrVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objUpdateData);
                mutex = this.zzb;
                zzfzrVar.zza = mutex;
                zzfzrVar.zze = 1;
                if (mutex.lock((Object) null, zzfzrVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex3 = (Mutex) zzfzrVar.zza;
                    try {
                        ResultKt.throwOnFailure(objUpdateData);
                        mutex3.unlock((Object) null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        mutex3.unlock((Object) null);
                        throw th;
                    }
                }
                mutex2 = (Mutex) zzfzrVar.zzb;
                zzfyuVar = (zzfyu) zzfzrVar.zza;
                ResultKt.throwOnFailure(objUpdateData);
                try {
                    DataStore dataStore = this.zzh;
                    zzfzs zzfzsVar = new zzfzs(zzfyuVar, null);
                    zzfzrVar.zza = mutex2;
                    zzfzrVar.zzb = null;
                    zzfzrVar.zze = 3;
                    objUpdateData = dataStore.updateData(zzfzsVar, zzfzrVar);
                    if (objUpdateData != coroutine_suspended) {
                        mutex3 = mutex2;
                        mutex3.unlock((Object) null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    mutex3 = mutex2;
                    mutex3.unlock((Object) null);
                    throw th;
                }
            }
            mutex = (Mutex) zzfzrVar.zza;
            ResultKt.throwOnFailure(objUpdateData);
            zzfyt zzfytVar = this.zzf;
            if (zzfytVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar = null;
            }
            zzfyu zzfyuVar2 = (zzfyu) zzfytVar.zzbu();
            mutex.unlock((Object) null);
            Intrinsics.checkNotNull(zzfyuVar2);
            mutex2 = this.zzd;
            zzfzrVar.zza = zzfyuVar2;
            zzfzrVar.zzb = mutex2;
            zzfzrVar.zze = 2;
            if (mutex2.lock((Object) null, zzfzrVar) != coroutine_suspended) {
                zzfyuVar = zzfyuVar2;
                DataStore dataStore2 = this.zzh;
                zzfzs zzfzsVar2 = new zzfzs(zzfyuVar, null);
                zzfzrVar.zza = mutex2;
                zzfzrVar.zzb = null;
                zzfzrVar.zze = 3;
                objUpdateData = dataStore2.updateData(zzfzsVar2, zzfzrVar);
                if (objUpdateData != coroutine_suspended) {
                    mutex3 = mutex2;
                    mutex3.unlock((Object) null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            mutex.unlock((Object) null);
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    private static final boolean zzw(zzfyu zzfyuVar) {
        boolean z;
        List listZzk = zzfyuVar.zzk();
        Long l = listZzk != null ? (Long) CollectionsKt.lastOrNull(listZzk) : null;
        boolean z2 = zzfyuVar.zzl() > zzfyuVar.zzm() && !zzfyuVar.zzd();
        if (l != null) {
            if (zzfyuVar.zzi() - l.longValue() > 5000) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z2 || z;
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zza() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzgaa(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzb(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "gwsQueryId");
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzfzu(this, str, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzc() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzfzq(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzd() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzgae(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zze() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzfzy(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzf() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzgac(this, null), 3, (Object) null);
    }

    @Override // com.google.android.gms.internal.ads.zzfyv
    public final void zzg() {
        BuildersKt.launch$default(this.zza, (CoroutineContext) null, (CoroutineStart) null, new zzfzw(this, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d0, code lost:
    
        if (zzt(r0) == r1) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v5, types: [kotlinx.coroutines.sync.Mutex] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzh(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzi(@NotNull String str, @NotNull Continuation continuation) {
        zzfzt zzfztVar;
        String str2;
        Mutex mutex;
        long j;
        if (continuation instanceof zzfzt) {
            zzfztVar = (zzfzt) continuation;
            int i = zzfztVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfztVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfztVar = new zzfzt(this, continuation);
            }
        } else {
            zzfztVar = new zzfzt(this, continuation);
        }
        Object obj = zzfztVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfztVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.zzb;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzfztVar.zzf = str;
            zzfztVar.zza = mutex2;
            zzfztVar.zzb = jCurrentTimeMillis;
            zzfztVar.zze = 1;
            if (mutex2.lock((Object) null, zzfztVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str;
            mutex = mutex2;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzfztVar.zzb;
            mutex = (Mutex) zzfztVar.zza;
            str2 = zzfztVar.zzf;
            ResultKt.throwOnFailure(obj);
        }
        try {
            if (this.zze) {
                return Unit.INSTANCE;
            }
            this.zze = true;
            zzibl zziblVarZzcc = zzfyu.zzp().zzcc();
            Intrinsics.checkNotNullExpressionValue(zziblVarZzcc, "toBuilder(...)");
            zzfyt zzfytVar = (zzfyt) zziblVarZzcc;
            this.zzf = zzfytVar;
            if (zzfytVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar = null;
            }
            zzfytVar.zza(str2);
            zzfytVar.zzj(j);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:33:0x0087, B:35:0x008b, B:38:0x0094), top: B:51:0x0087 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00aa, code lost:
    
        if (zzv(r0) == r1) goto L50;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzj(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.google.android.gms.internal.ads.zzfzp
            if (r0 == 0) goto L13
            r0 = r11
            com.google.android.gms.internal.ads.zzfzp r0 = (com.google.android.gms.internal.ads.zzfzp) r0
            int r1 = r0.zze
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.zze = r1
            goto L18
        L13:
            com.google.android.gms.internal.ads.zzfzp r0 = new com.google.android.gms.internal.ads.zzfzp
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.zzc
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.zze
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L52
            if (r2 == r6) goto L4a
            if (r2 == r5) goto L40
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lad
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3c:
            kotlin.ResultKt.throwOnFailure(r11)
            goto La4
        L40:
            long r5 = r0.zzb
            java.lang.Object r2 = r0.zza
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L87
        L4a:
            java.lang.Object r2 = r0.zza
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L61
        L52:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.sync.Mutex r2 = r10.zzc
            r0.zza = r2
            r0.zze = r6
            java.lang.Object r11 = r2.lock(r7, r0)
            if (r11 == r1) goto Lb8
        L61:
            boolean r11 = r10.zzg     // Catch: java.lang.Throwable -> L6b
            if (r11 == 0) goto L6d
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6b
            r2.unlock(r7)
            return r11
        L6b:
            r11 = move-exception
            goto Lb4
        L6d:
            r10.zzg = r6     // Catch: java.lang.Throwable -> L6b
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6b
            r2.unlock(r7)
            kotlinx.coroutines.sync.Mutex r2 = r10.zzb
            long r8 = java.lang.System.currentTimeMillis()
            r0.zza = r2
            r0.zzb = r8
            r0.zze = r5
            java.lang.Object r11 = r2.lock(r7, r0)
            if (r11 == r1) goto Lb8
            r5 = r8
        L87:
            com.google.android.gms.internal.ads.zzfyt r11 = r10.zzf     // Catch: java.lang.Throwable -> L92
            if (r11 != 0) goto L94
            java.lang.String r11 = "adQualityDataBuilder"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)     // Catch: java.lang.Throwable -> L92
            r11 = r7
            goto L94
        L92:
            r11 = move-exception
            goto Lb0
        L94:
            r11.zzo(r5)     // Catch: java.lang.Throwable -> L92
            r2.unlock(r7)
            r0.zza = r7
            r0.zze = r4
            java.lang.Object r11 = r10.zzu(r5, r0)
            if (r11 == r1) goto Lb8
        La4:
            r0.zze = r3
            java.lang.Object r11 = r10.zzv(r0)
            if (r11 != r1) goto Lad
            goto Lb8
        Lad:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Lb0:
            r2.unlock(r7)
            throw r11
        Lb4:
            r2.unlock(r7)
            throw r11
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzj(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0081 A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0095 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b5 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00e0 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e4 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0104 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0114 A[Catch: all -> 0x0086, TryCatch #0 {all -> 0x0086, blocks: (B:30:0x007b, B:33:0x0081, B:36:0x0089, B:39:0x0091, B:41:0x0095, B:42:0x0099, B:44:0x00b5, B:45:0x00b9, B:47:0x00c2, B:49:0x00c6, B:50:0x00ca, B:51:0x00d2, B:53:0x00d6, B:54:0x00da, B:56:0x00e0, B:58:0x00e4, B:59:0x00e8, B:61:0x0104, B:62:0x0108, B:63:0x0110, B:65:0x0114, B:66:0x0118), top: B:74:0x007b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzk(@NotNull Continuation continuation) {
        zzgad zzgadVar;
        Mutex mutex;
        Mutex mutex2;
        long j;
        zzfyt zzfytVar;
        zzfyt zzfytVar2;
        zzfyt zzfytVar3;
        zzfyt zzfytVar4;
        zzfyt zzfytVar5;
        zzfyt zzfytVar6;
        long jLongValue;
        zzfyt zzfytVar7;
        zzfyt zzfytVar8;
        if (continuation instanceof zzgad) {
            zzgadVar = (zzgad) continuation;
            int i = zzgadVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzgadVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzgadVar = new zzgad(this, continuation);
            }
        } else {
            zzgadVar = new zzgad(this, continuation);
        }
        Object obj = zzgadVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzgadVar.zze;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.zzc;
                zzgadVar.zza = mutex;
                zzgadVar.zze = 1;
                if (mutex.lock((Object) null, zzgadVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                mutex = (Mutex) zzgadVar.zza;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = zzgadVar.zzb;
                mutex2 = (Mutex) zzgadVar.zza;
                ResultKt.throwOnFailure(obj);
            }
            try {
                zzfytVar = this.zzf;
                if (zzfytVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar = null;
                }
                if (zzfytVar.zzr() > 0) {
                    zzfytVar6 = this.zzf;
                    if (zzfytVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar6 = null;
                    }
                    List listZzq = zzfytVar6.zzq();
                    Intrinsics.checkNotNullExpressionValue(listZzq, "getAdClickTimestampsMsList(...)");
                    Object objLast = CollectionsKt.last(listZzq);
                    Intrinsics.checkNotNullExpressionValue(objLast, "last(...)");
                    jLongValue = j - ((Number) objLast).longValue();
                    zzfytVar7 = this.zzf;
                    if (zzfytVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar7 = null;
                    }
                    zzfytVar7.zzt();
                    if (jLongValue < 5000) {
                        zzfytVar8 = this.zzf;
                        if (zzfytVar8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                            zzfytVar8 = null;
                        }
                        zzfytVar8.zzd(zzfytVar8.zzc() + 1);
                    }
                }
                zzfytVar2 = this.zzf;
                if (zzfytVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar2 = null;
                }
                if (zzfytVar2.zzn() > 0) {
                    zzfytVar4 = this.zzf;
                    if (zzfytVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar4 = null;
                    }
                    List listZzm = zzfytVar4.zzm();
                    Intrinsics.checkNotNullExpressionValue(listZzm, "getAppBackgroundTimestampsMsList(...)");
                    Object objLast2 = CollectionsKt.last(listZzm);
                    Intrinsics.checkNotNullExpressionValue(objLast2, "last(...)");
                    long jLongValue2 = j - ((Number) objLast2).longValue();
                    zzfytVar5 = this.zzf;
                    if (zzfytVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar5 = null;
                    }
                    zzfytVar5.zzh(zzfytVar5.zzg() + jLongValue2);
                }
                zzfytVar3 = this.zzf;
                if (zzfytVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar3 = null;
                }
                zzfytVar3.zzp(j);
                return Unit.INSTANCE;
            } finally {
                mutex2.unlock((Object) null);
            }
            if (!this.zzg) {
                Unit unit = Unit.INSTANCE;
                mutex.unlock((Object) null);
                return unit;
            }
            this.zzg = false;
            Unit unit2 = Unit.INSTANCE;
            mutex.unlock((Object) null);
            Mutex mutex3 = this.zzb;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzgadVar.zza = mutex3;
            zzgadVar.zzb = jCurrentTimeMillis;
            zzgadVar.zze = 2;
            if (mutex3.lock((Object) null, zzgadVar) != coroutine_suspended) {
                mutex2 = mutex3;
                j = jCurrentTimeMillis;
                zzfytVar = this.zzf;
                if (zzfytVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar = null;
                }
                if (zzfytVar.zzr() > 0) {
                    zzfytVar6 = this.zzf;
                    if (zzfytVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar6 = null;
                    }
                    List listZzq2 = zzfytVar6.zzq();
                    Intrinsics.checkNotNullExpressionValue(listZzq2, "getAdClickTimestampsMsList(...)");
                    Object objLast3 = CollectionsKt.last(listZzq2);
                    Intrinsics.checkNotNullExpressionValue(objLast3, "last(...)");
                    jLongValue = j - ((Number) objLast3).longValue();
                    zzfytVar7 = this.zzf;
                    if (zzfytVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar7 = null;
                    }
                    zzfytVar7.zzt();
                    if (jLongValue < 5000) {
                        zzfytVar8 = this.zzf;
                        if (zzfytVar8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                            zzfytVar8 = null;
                        }
                        zzfytVar8.zzd(zzfytVar8.zzc() + 1);
                    }
                }
                zzfytVar2 = this.zzf;
                if (zzfytVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar2 = null;
                }
                if (zzfytVar2.zzn() > 0) {
                    zzfytVar4 = this.zzf;
                    if (zzfytVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar4 = null;
                    }
                    List listZzm2 = zzfytVar4.zzm();
                    Intrinsics.checkNotNullExpressionValue(listZzm2, "getAppBackgroundTimestampsMsList(...)");
                    Object objLast4 = CollectionsKt.last(listZzm2);
                    Intrinsics.checkNotNullExpressionValue(objLast4, "last(...)");
                    long jLongValue3 = j - ((Number) objLast4).longValue();
                    zzfytVar5 = this.zzf;
                    if (zzfytVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                        zzfytVar5 = null;
                    }
                    zzfytVar5.zzh(zzfytVar5.zzg() + jLongValue3);
                }
                zzfytVar3 = this.zzf;
                if (zzfytVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                    zzfytVar3 = null;
                }
                zzfytVar3.zzp(j);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th) {
            mutex.unlock((Object) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: all -> 0x0099, TRY_ENTER, TryCatch #1 {all -> 0x0099, blocks: (B:34:0x008e, B:37:0x0094, B:40:0x009b, B:42:0x009f, B:43:0x00a3, B:45:0x00ad, B:46:0x00b1, B:48:0x00bd, B:49:0x00c1, B:51:0x00c8, B:52:0x00cc), top: B:69:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009f A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:34:0x008e, B:37:0x0094, B:40:0x009b, B:42:0x009f, B:43:0x00a3, B:45:0x00ad, B:46:0x00b1, B:48:0x00bd, B:49:0x00c1, B:51:0x00c8, B:52:0x00cc), top: B:69:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:34:0x008e, B:37:0x0094, B:40:0x009b, B:42:0x009f, B:43:0x00a3, B:45:0x00ad, B:46:0x00b1, B:48:0x00bd, B:49:0x00c1, B:51:0x00c8, B:52:0x00cc), top: B:69:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:34:0x008e, B:37:0x0094, B:40:0x009b, B:42:0x009f, B:43:0x00a3, B:45:0x00ad, B:46:0x00b1, B:48:0x00bd, B:49:0x00c1, B:51:0x00c8, B:52:0x00cc), top: B:69:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[Catch: all -> 0x0099, TryCatch #1 {all -> 0x0099, blocks: (B:34:0x008e, B:37:0x0094, B:40:0x009b, B:42:0x009f, B:43:0x00a3, B:45:0x00ad, B:46:0x00b1, B:48:0x00bd, B:49:0x00c1, B:51:0x00c8, B:52:0x00cc), top: B:69:0x008e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fc, code lost:
    
        if (zzs(r14, r0) == r1) goto L67;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzl(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzl(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0093 A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ad A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8 A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d3 A[Catch: all -> 0x0098, TryCatch #1 {all -> 0x0098, blocks: (B:33:0x008d, B:36:0x0093, B:39:0x009b, B:41:0x009f, B:42:0x00a3, B:44:0x00ad, B:45:0x00b1, B:47:0x00bd, B:48:0x00c1, B:50:0x00c8, B:51:0x00cc, B:53:0x00d3, B:54:0x00d7), top: B:71:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0107, code lost:
    
        if (zzs(r15, r0) == r1) goto L69;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zzm(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgaf.zzm(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzn(@NotNull Continuation continuation) {
        zzfzv zzfzvVar;
        Mutex mutex;
        long j;
        if (continuation instanceof zzfzv) {
            zzfzvVar = (zzfzv) continuation;
            int i = zzfzvVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfzvVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzfzvVar = new zzfzv(this, continuation);
            }
        } else {
            zzfzvVar = new zzfzv(this, continuation);
        }
        Object obj = zzfzvVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfzvVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = this.zzb;
            long jCurrentTimeMillis = System.currentTimeMillis();
            zzfzvVar.zzb = mutex2;
            zzfzvVar.zza = jCurrentTimeMillis;
            zzfzvVar.zze = 1;
            if (mutex2.lock((Object) null, zzfzvVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzfzvVar.zza;
            mutex = (Mutex) zzfzvVar.zzb;
            ResultKt.throwOnFailure(obj);
        }
        try {
            zzfyt zzfytVar = this.zzf;
            if (zzfytVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adQualityDataBuilder");
                zzfytVar = null;
            }
            zzfytVar.zzs(j);
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }
}
