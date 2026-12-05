package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaException;
import com.google.android.recaptcha.RecaptchaTasksClient;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzaw implements RecaptchaClient, RecaptchaTasksClient {

    @NotNull
    public static final zzan zza = new zzan(null);

    @NotNull
    private static final Regex zzb = new Regex("^[a-zA-Z0-9/_]{0,100}$");

    @NotNull
    private final Application zzc;

    @NotNull
    private final zzg zzd;

    @NotNull
    private final String zze;

    @NotNull
    private final zzab zzf;

    @NotNull
    private final zzoe zzg;

    @NotNull
    private final zzbd zzh;

    @Nullable
    private final zzbg zzi;

    @NotNull
    private final zzq zzj;

    @NotNull
    private final zzbs zzk;

    @NotNull
    private final zzt zzl;

    public zzaw(@NotNull Application application, @NotNull zzg zzgVar, @NotNull String str, @NotNull zzt zztVar, @NotNull zzab zzabVar, @NotNull zzoe zzoeVar, @NotNull zzbd zzbdVar, @Nullable zzbg zzbgVar, @NotNull zzq zzqVar, @NotNull zzbs zzbsVar) {
        this.zzc = application;
        this.zzd = zzgVar;
        this.zze = str;
        this.zzl = zztVar;
        this.zzf = zzabVar;
        this.zzg = zzoeVar;
        this.zzh = zzbdVar;
        this.zzi = zzbgVar;
        this.zzj = zzqVar;
        this.zzk = zzbsVar;
    }

    public static final /* synthetic */ void zzi(zzaw zzawVar, long j, RecaptchaAction recaptchaAction, zzbd zzbdVar) throws zzp {
        zzbb zzbbVarZza = zzbdVar.zza(zzne.EXECUTE_NATIVE);
        zzbg zzbgVar = zzawVar.zzi;
        zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
        zzp zzpVar = !zzb.matches(recaptchaAction.getAction()) ? new zzp(zzn.zzi, zzl.zzq, null) : null;
        if (j < 5000) {
            zzpVar = new zzp(zzn.zzc, zzl.zzT, null);
        }
        if (zzpVar == null) {
            zzawVar.zzi.zza(zzbbVarZza);
        } else {
            zzawVar.zzi.zzb(zzbbVarZza, zzpVar, null);
            throw zzpVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzj(long j, String str, zzbd zzbdVar, Continuation continuation) throws zzp {
        zzao zzaoVar;
        Exception e;
        zzaw zzawVar;
        zzbb zzbbVar;
        zzp zzpVar;
        if (continuation instanceof zzao) {
            zzaoVar = (zzao) continuation;
            int i = zzaoVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaoVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzaoVar = new zzao(this, continuation);
            }
        } else {
            zzaoVar = new zzao(this, continuation);
        }
        Object objZza = zzaoVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaoVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZza);
            zzbb zzbbVarZza = zzbdVar.zza(zzne.COLLECT_SIGNALS);
            zzbg zzbgVar = this.zzi;
            zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
            try {
                zzg zzgVar = this.zzd;
                zzaoVar.zzd = this;
                zzaoVar.zze = zzbbVarZza;
                zzaoVar.zzc = 1;
                objZza = zzgVar.zza(str, j, zzaoVar);
                if (objZza == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzawVar = this;
                zzbbVar = zzbbVarZza;
            } catch (Exception e2) {
                e = e2;
                zzawVar = this;
                zzbbVar = zzbbVarZza;
                if (e instanceof zzp) {
                    zzpVar = (zzp) e;
                } else {
                    zzpVar = new zzp(zzn.zzc, zzl.zzan, null);
                }
                zzawVar.zzi.zzb(zzbbVar, zzpVar, null);
                throw zzpVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbbVar = zzaoVar.zze;
            zzawVar = zzaoVar.zzd;
            try {
                ResultKt.throwOnFailure(objZza);
            } catch (Exception e3) {
                e = e3;
                if (e instanceof zzp) {
                    zzpVar = (zzp) e;
                } else {
                    zzpVar = new zzp(zzn.zzc, zzl.zzan, null);
                }
                zzawVar.zzi.zzb(zzbbVar, zzpVar, null);
                throw zzpVar;
            }
        }
        zzog zzogVar = (zzog) objZza;
        zzawVar.zzi.zza(zzbbVar);
        return zzogVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final Object zzk(RecaptchaAction recaptchaAction, long j, Continuation continuation) {
        zzas zzasVar;
        zzaw zzawVar;
        zzbd zzbdVar;
        zzp zzpVar;
        if (continuation instanceof zzas) {
            zzasVar = (zzas) continuation;
            int i = zzasVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzasVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzasVar = new zzas(this, continuation);
            }
        } else {
            zzasVar = new zzas(this, continuation);
        }
        zzas zzasVar2 = zzasVar;
        Object objWithTimeout = zzasVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzasVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeout);
            String string = UUID.randomUUID().toString();
            zzbd zzbdVarZzb = this.zzh.zzb();
            zzbdVarZzb.zzc(string);
            zzbg zzbgVar = this.zzi;
            zzbb zzbbVarZza = zzbdVarZzb.zza(zzne.EXECUTE_TOTAL);
            zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
            try {
                zzat zzatVar = new zzat(this, j, recaptchaAction, zzbdVarZzb, string, null);
                zzasVar2.zzd = this;
                zzasVar2.zze = zzbdVarZzb;
                zzasVar2.zzc = 1;
                objWithTimeout = TimeoutKt.withTimeout(j, zzatVar, zzasVar2);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzawVar = this;
                zzbdVar = zzbdVarZzb;
            } catch (Exception e) {
                e = e;
                zzawVar = this;
                zzbdVar = zzbdVarZzb;
                if (e instanceof zzp) {
                    zzpVar = (zzp) e;
                } else {
                    zzpVar = new zzp(zzn.zzc, zzl.zzaj, e.getClass().getSimpleName());
                }
                zzawVar.zzi.zzb(zzbdVar.zza(zzne.EXECUTE_TOTAL), zzpVar, null);
                RecaptchaException recaptchaExceptionZzc = zzpVar.zzc();
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(recaptchaExceptionZzc));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzbdVar = zzasVar2.zze;
            zzawVar = zzasVar2.zzd;
            try {
                ResultKt.throwOnFailure(objWithTimeout);
            } catch (Exception e2) {
                e = e2;
                if (e instanceof zzp) {
                    zzpVar = (zzp) e;
                } else {
                    zzpVar = new zzp(zzn.zzc, zzl.zzaj, e.getClass().getSimpleName());
                }
                zzawVar.zzi.zzb(zzbdVar.zza(zzne.EXECUTE_TOTAL), zzpVar, null);
                RecaptchaException recaptchaExceptionZzc2 = zzpVar.zzc();
                Result.Companion companion2 = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(recaptchaExceptionZzc2));
            }
        }
        return ((Result) objWithTimeout).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl(zzol zzolVar, zzbd zzbdVar) throws zzp {
        zzbb zzbbVarZza = zzbdVar.zza(zzne.POST_EXECUTE);
        zzbg zzbgVar = this.zzi;
        zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
        try {
            List<zzon> listZzj = zzolVar.zzj();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listZzj, 10)), 16));
            for (zzon zzonVar : listZzj) {
                Pair pair = TuplesKt.to(zzonVar.zzg(), zzonVar.zzi());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            this.zzj.zzb(linkedHashMap);
            this.zzi.zza(zzbbVarZza);
        } catch (Exception e) {
            zzp zzpVar = e instanceof zzp ? (zzp) e : new zzp(zzn.zzc, zzl.zzan, null);
            this.zzi.zzb(zzbbVarZza, zzpVar, null);
            throw zzpVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    @Nullable
    /* JADX INFO: renamed from: execute-0E7RQCE */
    public final Object mo42execute0E7RQCE(@NotNull RecaptchaAction recaptchaAction, long j, @NotNull Continuation<? super Result<String>> continuation) {
        zzap zzapVar;
        if (continuation instanceof zzap) {
            zzapVar = (zzap) continuation;
            int i = zzapVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzapVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzapVar = new zzap(this, continuation);
            }
        } else {
            zzapVar = new zzap(this, continuation);
        }
        Object objWithContext = zzapVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzapVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineContext coroutineContext = this.zzl.zzb().getCoroutineContext();
            zzaq zzaqVar = new zzaq(this, recaptchaAction, j, null);
            zzapVar.zzc = 1;
            objWithContext = BuildersKt.withContext(coroutineContext, zzaqVar, zzapVar);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        return ((Result) objWithContext).unbox-impl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.RecaptchaClient
    @Nullable
    /* JADX INFO: renamed from: execute-gIAlu-s */
    public final Object mo43executegIAlus(@NotNull RecaptchaAction recaptchaAction, @NotNull Continuation<? super Result<String>> continuation) {
        zzar zzarVar;
        if (continuation instanceof zzar) {
            zzarVar = (zzar) continuation;
            int i = zzarVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzarVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzarVar = new zzar(this, continuation);
            }
        } else {
            zzarVar = new zzar(this, continuation);
        }
        Object obj = zzarVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzarVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).unbox-impl();
        }
        ResultKt.throwOnFailure(obj);
        zzarVar.zzc = 1;
        Object objMo42execute0E7RQCE = mo42execute0E7RQCE(recaptchaAction, 10000L, zzarVar);
        return objMo42execute0E7RQCE == coroutine_suspended ? coroutine_suspended : objMo42execute0E7RQCE;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @NotNull
    public final Task<String> executeTask(@NotNull RecaptchaAction recaptchaAction) {
        return zzj.zza(BuildersKt.async$default(this.zzl.zzb(), (CoroutineContext) null, (CoroutineStart) null, new zzau(this, recaptchaAction, 10000L, null), 3, (Object) null));
    }

    @NotNull
    public final String zzg() {
        return this.zze;
    }

    @Override // com.google.android.recaptcha.RecaptchaTasksClient
    @NotNull
    public final Task<String> executeTask(@NotNull RecaptchaAction recaptchaAction, long j) {
        return zzj.zza(BuildersKt.async$default(this.zzl.zzb(), (CoroutineContext) null, (CoroutineStart) null, new zzau(this, recaptchaAction, j, null), 3, (Object) null));
    }
}
