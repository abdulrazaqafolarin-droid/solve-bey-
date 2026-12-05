package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class zzg {

    @NotNull
    private final List zza;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzg() {
        List list = null;
        this(list, 1, list);
    }

    @Nullable
    public final Object zza(@NotNull String str, long j, @NotNull Continuation continuation) {
        return CoroutineScopeKt.coroutineScope(new zzc(this, str, j, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object zzb(long j, @NotNull zzoe zzoeVar, @NotNull Continuation continuation) {
        zzd zzdVar;
        if (continuation instanceof zzd) {
            zzdVar = (zzd) continuation;
            int i = zzdVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzdVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzdVar = new zzd(this, continuation);
            }
        } else {
            zzdVar = new zzd(this, continuation);
        }
        Object objCoroutineScope = zzdVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzdVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCoroutineScope);
            zzf zzfVar = new zzf(this, j, zzoeVar, null);
            zzdVar.zzc = 1;
            objCoroutineScope = CoroutineScopeKt.coroutineScope(zzfVar, zzdVar);
            if (objCoroutineScope == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objCoroutineScope);
        }
        return ((Result) objCoroutineScope).unbox-impl();
    }

    @NotNull
    public final List zzc() {
        return this.zza;
    }

    public final void zzd(@NotNull zza zzaVar) {
        this.zza.add(zzaVar);
    }

    public /* synthetic */ zzg(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList = CollectionsKt.emptyList();
        ArrayList arrayList = new ArrayList();
        this.zza = arrayList;
        arrayList.addAll(listEmptyList);
    }
}
