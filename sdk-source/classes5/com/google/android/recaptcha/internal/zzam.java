package com.google.android.recaptcha.internal;

import android.app.Application;
import android.webkit.WebView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaErrorCode;
import com.google.android.recaptcha.RecaptchaException;
import java.util.List;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzam {

    @Nullable
    private static zzaw zzb;

    @NotNull
    private static zzg zzf;

    @NotNull
    public static final zzam zza = new zzam();

    @NotNull
    private static final String zzc = UUID.randomUUID().toString();

    @NotNull
    private static final Mutex zzd = MutexKt.Mutex$default(false, 1, (Object) null);

    @NotNull
    private static final zzt zze = new zzt();

    static {
        List list = null;
        zzf = new zzg(list, 1, list);
    }

    private zzam() {
    }

    @Nullable
    public static final Object zzc(@NotNull Application application, @NotNull String str, long j, @Nullable zzbq zzbqVar, @NotNull Continuation continuation) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return BuildersKt.withContext(zze.zzb().getCoroutineContext(), new zzah(application, str, j, null, null), continuation);
    }

    @NotNull
    public static final Task zzd(@NotNull Application application, @NotNull String str, long j) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return zzj.zza(BuildersKt.async$default(zze.zzb(), (CoroutineContext) null, (CoroutineStart) null, new zzak(application, str, j, null), 3, (Object) null));
    }

    @NotNull
    public static final zzg zze() {
        return zzf;
    }

    public static final void zzf(@NotNull zzg zzgVar) {
        zzf = zzgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object zza(@NotNull Application application, @NotNull String str, long j, @NotNull zzab zzabVar, @Nullable WebView webView, @Nullable zzbq zzbqVar, @NotNull zzt zztVar, @NotNull Continuation continuation) throws Throwable {
        zzai zzaiVar;
        zzai zzaiVar2;
        zzt zztVar2;
        zzab zzabVar2;
        Application application2;
        long j2;
        String str2;
        zzai zzaiVar3;
        zzbd zzbdVar;
        zzbg zzbgVar;
        zzne zzneVar;
        zzaw zzawVar;
        zzbd zzbdVar2;
        zzbg zzbgVar2;
        zzai zzaiVar4;
        if (continuation instanceof zzai) {
            zzaiVar = (zzai) continuation;
            int i = zzaiVar.zzg;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzaiVar.zzg = i - Integer.MIN_VALUE;
            } else {
                zzaiVar = new zzai(this, continuation);
            }
        } else {
            zzaiVar = new zzai(this, continuation);
        }
        Object obj = zzaiVar.zze;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzaiVar.zzg;
        DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            try {
                try {
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj);
                        zzai zzaiVar5 = zzd;
                        zzaiVar.zza = application;
                        zzaiVar.zzb = str;
                        zzaiVar.zzc = zzabVar;
                        zzaiVar.zzi = zztVar;
                        zzaiVar.zzh = zzaiVar5;
                        zzaiVar.zzd = j;
                        zzaiVar.zzg = 1;
                        if (zzaiVar5.lock((Object) null, zzaiVar) != coroutine_suspended) {
                            zzaiVar2 = zzaiVar5;
                            zztVar2 = zztVar;
                            zzabVar2 = zzabVar;
                            application2 = application;
                            j2 = j;
                            str2 = str;
                        }
                        return coroutine_suspended;
                    }
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zzbgVar2 = (zzbg) zzaiVar.zzc;
                        zzbdVar2 = (zzbd) zzaiVar.zzb;
                        zzaiVar4 = (Mutex) zzaiVar.zza;
                        try {
                            ResultKt.throwOnFailure(obj);
                            zzawVar = (zzaw) obj;
                            zzb = zzawVar;
                            zzbgVar2.zza(zzbdVar2.zza(zzne.INIT_TOTAL));
                            zzaiVar2 = zzaiVar4;
                            zzaiVar2.unlock((Object) null);
                            return zzawVar;
                        } catch (RecaptchaException e) {
                            throw e;
                        } catch (Exception unused) {
                            throw new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null);
                        }
                    }
                    j2 = zzaiVar.zzd;
                    zzai zzaiVar6 = zzaiVar.zzh;
                    zzt zztVar3 = zzaiVar.zzi;
                    zzabVar2 = (zzab) zzaiVar.zzc;
                    str2 = (String) zzaiVar.zzb;
                    Application application3 = (Application) zzaiVar.zza;
                    ResultKt.throwOnFailure(obj);
                    zzaiVar2 = zzaiVar6;
                    zztVar2 = zztVar3;
                    application2 = application3;
                    if (j2 < 5000) {
                        zzbgVar.zzb(zzbdVar.zza(zzneVar), new zzp(zzn.zzm, zzl.zzT, null), null);
                        throw new RecaptchaException(RecaptchaErrorCode.INVALID_TIMEOUT, null, 2, null);
                    }
                    if (ContextCompat.checkSelfPermission(application2, "android.permission.INTERNET") != 0) {
                        zzbgVar.zzb(zzbdVar.zza(zzneVar), new zzp(zzn.zze, zzl.zzv, null), null);
                        throw new RecaptchaException(RecaptchaErrorCode.NETWORK_ERROR, null, 2, null);
                    }
                    zzbq zzbqVar2 = new zzbq(new zzy(application2), zzbgVar);
                    zzawVar = zzb;
                    if (zzawVar == null) {
                        zzaiVar.zza = zzaiVar2;
                        zzaiVar.zzb = zzbdVar;
                        zzaiVar.zzc = zzbgVar;
                        zzaiVar.zzi = null;
                        zzaiVar.zzh = null;
                        zzaiVar.zzg = 2;
                        zzai zzaiVar7 = zzaiVar2;
                        Object objWithTimeout = TimeoutKt.withTimeout(j2, new zzaj(application2, zzabVar2, str2, zzbqVar2, zzbdVar, zztVar2, null, zzbgVar, j2, null), zzaiVar);
                        if (objWithTimeout != coroutine_suspended) {
                            zzbdVar2 = zzbdVar;
                            zzbgVar2 = zzbgVar;
                            obj = objWithTimeout;
                            zzaiVar4 = zzaiVar7;
                            zzawVar = (zzaw) obj;
                            zzb = zzawVar;
                            zzbgVar2.zza(zzbdVar2.zza(zzne.INIT_TOTAL));
                            zzaiVar2 = zzaiVar4;
                        }
                        return coroutine_suspended;
                    }
                    if (!Intrinsics.areEqual(zzawVar.zzg(), str2)) {
                        throw new RecaptchaException(RecaptchaErrorCode.INVALID_SITEKEY, "Only one site key can be used per runtime. The site key you provided " + str2 + " is different than " + zzawVar.zzg());
                    }
                    zzbgVar.zza(zzbdVar.zza(zzneVar));
                    zzaiVar2.unlock((Object) null);
                    return zzawVar;
                } catch (RecaptchaException e2) {
                    e = e2;
                    throw e;
                } catch (Exception unused2) {
                    throw new RecaptchaException(RecaptchaErrorCode.INTERNAL_ERROR, null, 2, null);
                } catch (Throwable th) {
                    th = th;
                    zzaiVar = zzaiVar3;
                    zzaiVar.unlock((Object) null);
                    throw th;
                }
                String string = UUID.randomUUID().toString();
                zzbdVar = new zzbd(zzc, string, defaultConstructorMarker);
                zzbdVar.zzc(string);
                zzbgVar = new zzbg(str2, application2, zzabVar2, zztVar2, new zzbm(application2, new zzbo(zzabVar2.zzc()), zztVar2.zza()));
                zzneVar = zzne.INIT_TOTAL;
                zzbb zzbbVarZza = zzbdVar.zza(zzneVar);
                zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
            } catch (RecaptchaException e3) {
                e = e3;
            } catch (Exception unused3) {
            } catch (Throwable th2) {
                th = th2;
                zzaiVar3 = zzaiVar2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
