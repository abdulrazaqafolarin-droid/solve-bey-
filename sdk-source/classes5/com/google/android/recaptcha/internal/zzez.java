package com.google.android.recaptcha.internal;

import android.content.Context;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzez implements zza {

    @NotNull
    public static final zzep zza = new zzep(null);
    public CompletableDeferred zzb;
    public zzbu zzc;

    @NotNull
    private final WebView zzd;

    @NotNull
    private final String zze;

    @NotNull
    private final Context zzf;

    @NotNull
    private final zzab zzg;

    @NotNull
    private final zzbd zzh;

    @Nullable
    private final zzbg zzi;

    @NotNull
    private final zzbq zzj;

    @NotNull
    private final Map zzk = zzfa.zza();

    @NotNull
    private final Map zzl;

    @NotNull
    private final Map zzm;

    @NotNull
    private final zzfh zzn;

    @NotNull
    private final zzeq zzo;

    @NotNull
    private final zzbd zzp;

    @NotNull
    private final zzt zzq;

    public zzez(@NotNull WebView webView, @NotNull String str, @NotNull Context context, @NotNull zzab zzabVar, @NotNull zzbd zzbdVar, @NotNull zzt zztVar, @Nullable zzbg zzbgVar, @NotNull zzbq zzbqVar) {
        this.zzd = webView;
        this.zze = str;
        this.zzf = context;
        this.zzg = zzabVar;
        this.zzh = zzbdVar;
        this.zzq = zztVar;
        this.zzi = zzbgVar;
        this.zzj = zzbqVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzl = linkedHashMap;
        this.zzm = linkedHashMap;
        this.zzn = zzfh.zzc();
        zzeq zzeqVar = new zzeq(this);
        this.zzo = zzeqVar;
        zzbd zzbdVarZzb = zzbdVar.zzb();
        zzbdVarZzb.zzc(zzbdVar.zzd());
        this.zzp = zzbdVarZzb;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(zzeqVar, "RN");
        webView.setWebViewClient(new zzeu(this));
    }

    public static final /* synthetic */ void zzl(zzez zzezVar, zzoe zzoeVar) {
        zzezVar.zzd.clearCache(true);
        zzbb zzbbVarZza = zzezVar.zzp.zza(zzne.INIT_NETWORK);
        zzbg zzbgVar = zzezVar.zzi;
        zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
        BuildersKt.launch$default(zzezVar.zzq.zza(), (CoroutineContext) null, (CoroutineStart) null, new zzey(zzezVar, zzoeVar, zzbbVarZza, null), 3, (Object) null);
    }

    public static final /* synthetic */ void zzm(zzez zzezVar, String str) {
        zzbb zzbbVarZza = zzezVar.zzp.zza(zzne.LOAD_WEBVIEW);
        try {
            zzbg zzbgVar = zzezVar.zzi;
            zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
            zzezVar.zzd.loadDataWithBaseURL(zzezVar.zzg.zza(), str, "text/html", "utf-8", null);
        } catch (Exception unused) {
            zzp zzpVar = new zzp(zzn.zzc, zzl.zzag, null);
            zzezVar.zzi.zzb(zzbbVarZza, zzpVar, null);
            zzezVar.zzk().completeExceptionally(zzpVar);
        }
    }

    private final zzp zzp(Exception exc, zzp zzpVar) {
        if (exc instanceof TimeoutCancellationException) {
            return new zzp(zzn.zzc, zzl.zzj, null);
        }
        return exc instanceof zzp ? (zzp) exc : zzpVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zza
    @Nullable
    public final Object zza(@NotNull String str, long j, @NotNull Continuation continuation) {
        zzer zzerVar;
        Exception e;
        zzez zzezVar;
        zzp zzpVarZzp;
        CompletableDeferred completableDeferred;
        if (continuation instanceof zzer) {
            zzerVar = (zzer) continuation;
            int i = zzerVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzerVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzerVar = new zzer(this, continuation);
            }
        } else {
            zzerVar = new zzer(this, continuation);
        }
        Object objWithTimeout = zzerVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzerVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeout);
            try {
                zzet zzetVar = new zzet(str, this, null);
                zzerVar.zzd = this;
                zzerVar.zze = str;
                zzerVar.zzc = 1;
                objWithTimeout = TimeoutKt.withTimeout(j, zzetVar, zzerVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzezVar = this;
            } catch (Exception e2) {
                e = e2;
                zzezVar = this;
                zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzai, e.getClass().getSimpleName()));
                completableDeferred = (CompletableDeferred) zzezVar.zzl.remove(str);
                if (completableDeferred != null) {
                    Boxing.boxBoolean(completableDeferred.completeExceptionally(zzpVarZzp));
                }
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(zzpVarZzp));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzerVar.zze;
            zzezVar = zzerVar.zzd;
            try {
                ResultKt.throwOnFailure(objWithTimeout);
            } catch (Exception e3) {
                e = e3;
                zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzai, e.getClass().getSimpleName()));
                completableDeferred = (CompletableDeferred) zzezVar.zzl.remove(str);
                if (completableDeferred != null) {
                    Boxing.boxBoolean(completableDeferred.completeExceptionally(zzpVarZzp));
                }
                Result.Companion companion2 = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(zzpVarZzp));
            }
        }
        return Result.constructor-impl((zzog) objWithTimeout);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1 A[LOOP:0: B:41:0x00db->B:43:0x00e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.google.android.recaptcha.internal.zza
    @Nullable
    public final Object zzb(long j, @NotNull zzoe zzoeVar, @NotNull Continuation continuation) {
        zzev zzevVar;
        Exception e;
        zzez zzezVar;
        boolean z;
        List listListOf;
        Long lZza;
        zzp zzpVarZzp;
        Iterator it;
        if (continuation instanceof zzev) {
            zzevVar = (zzev) continuation;
            int i = zzevVar.zzd;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzevVar.zzd = i - Integer.MIN_VALUE;
            } else {
                zzevVar = new zzev(this, continuation);
            }
        } else {
            zzevVar = new zzev(this, continuation);
        }
        Object objWithTimeout = zzevVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzevVar.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeout);
            try {
                zzbg zzbgVar = this.zzi;
                zzbb zzbbVarZza = this.zzp.zza(zzne.INIT_NATIVE);
                zzbgVar.zze.put(zzbbVarZza, new zzbf(zzbbVarZza, zzbgVar.zza, new zzac()));
                this.zzc = zzo(zzoeVar, new zzag(zzoeVar.zzf()));
                this.zzb = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                Boxing.boxInt(zzk().hashCode());
                zzew zzewVar = new zzew(this, zzoeVar, null);
                zzevVar.zze = this;
                zzevVar.zza = j;
                zzevVar.zzd = 1;
                objWithTimeout = TimeoutKt.withTimeout(j, zzewVar, zzevVar);
                if (objWithTimeout == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzezVar = this;
            } catch (Exception e2) {
                e = e2;
                zzezVar = this;
                e.getMessage();
                z = e instanceof TimeoutCancellationException;
                if (z) {
                    listListOf = CollectionsKt.listOf(new zzne[]{zzne.INIT_TOTAL, zzne.LOAD_WEBVIEW});
                } else {
                    listListOf = CollectionsKt.listOf(zzne.INIT_TOTAL);
                }
                lZza = zzezVar.zzo.zza();
                if (z) {
                    if (lZza != null) {
                        if (lZza.longValue() > j - 2000) {
                            zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzah, e.getClass().getSimpleName()));
                        }
                    }
                    zzpVarZzp = new zzp(zzn.zze, zzl.zzS, null);
                } else {
                    zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzah, e.getClass().getSimpleName()));
                }
                it = listListOf.iterator();
                while (it.hasNext()) {
                    zzezVar.zzi.zzb(zzezVar.zzp.zza((zzne) it.next()), zzpVarZzp, null);
                }
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(zzpVarZzp.zzc()));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = zzevVar.zza;
            zzezVar = zzevVar.zze;
            try {
                ResultKt.throwOnFailure(objWithTimeout);
            } catch (Exception e3) {
                e = e3;
                e.getMessage();
                z = e instanceof TimeoutCancellationException;
                if (z) {
                    listListOf = CollectionsKt.listOf(new zzne[]{zzne.INIT_TOTAL, zzne.LOAD_WEBVIEW});
                } else {
                    listListOf = CollectionsKt.listOf(zzne.INIT_TOTAL);
                }
                lZza = zzezVar.zzo.zza();
                if (z) {
                    if (lZza != null) {
                        if (lZza.longValue() > j - 2000) {
                            zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzah, e.getClass().getSimpleName()));
                        }
                    }
                    zzpVarZzp = new zzp(zzn.zze, zzl.zzS, null);
                } else {
                    zzpVarZzp = zzezVar.zzp(e, new zzp(zzn.zzc, zzl.zzah, e.getClass().getSimpleName()));
                }
                it = listListOf.iterator();
                while (it.hasNext()) {
                    zzezVar.zzi.zzb(zzezVar.zzp.zza((zzne) it.next()), zzpVarZzp, null);
                }
                Result.Companion companion2 = Result.Companion;
                return Result.constructor-impl(ResultKt.createFailure(zzpVarZzp.zzc()));
            }
        }
        return ((Result) objWithTimeout).unbox-impl();
    }

    @NotNull
    public final WebView zzc() {
        return this.zzd;
    }

    @NotNull
    public final zzbq zzf() {
        return this.zzj;
    }

    @NotNull
    public final zzeq zzg() {
        return this.zzo;
    }

    @NotNull
    public final CompletableDeferred zzk() {
        CompletableDeferred completableDeferred = this.zzb;
        if (completableDeferred != null) {
            return completableDeferred;
        }
        return null;
    }

    @NotNull
    public final zzca zzo(@NotNull zzoe zzoeVar, @NotNull zzag zzagVar) {
        zzcd zzcdVar = new zzcd(this.zzd, this.zzq.zzb());
        zzef zzefVar = new zzef();
        zzefVar.zzb(CollectionsKt.toLongArray(zzoeVar.zzK()));
        zzcl zzclVar = new zzcl(zzcdVar, zzagVar, new zzaa());
        zzeg zzegVar = new zzeg(zzefVar, new zzed());
        zzclVar.zzf(3, this.zzf);
        zzclVar.zzf(5, zzen.class.getMethod("cs", new Object[0].getClass()));
        zzclVar.zzf(6, new zzeh(this.zzf));
        zzclVar.zzf(7, new zzej());
        zzclVar.zzf(8, new zzeo(this.zzf));
        zzclVar.zzf(9, new zzek(this.zzf));
        zzclVar.zzf(10, new zzei(this.zzf));
        return new zzca(this.zzq.zzc(), zzclVar, zzegVar, zzbt.zza());
    }
}
