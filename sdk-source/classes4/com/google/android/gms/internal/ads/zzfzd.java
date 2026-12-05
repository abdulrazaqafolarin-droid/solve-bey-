package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.datastore.DataStoreFile;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzfzd implements zzikg {
    private final zzikp zza;

    private zzfzd(zzikp zzikpVar, zzikp zzikpVar2) {
        this.zza = zzikpVar;
    }

    public static zzfzd zza(zzikp zzikpVar, zzikp zzikpVar2) {
        return new zzfzd(zzikpVar, zzikpVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzikv, com.google.android.gms.internal.ads.zziku
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context contextZza = ((zzcmh) this.zza).zza();
        zzfzh zzfzhVarZzc = zzcml.zzc();
        Intrinsics.checkNotNullParameter(contextZza, "context");
        Intrinsics.checkNotNullParameter(zzfzhVarZzc, "coroutineScopeProvider");
        DataStore dataStoreCreate$default = DataStoreFactory.create$default(DataStoreFactory.INSTANCE, zzfzb.zza, (ReplaceFileCorruptionHandler) null, (List) null, zzfzhVarZzc.zza(), new Function0() { // from class: com.google.android.gms.internal.ads.zzfzc
            public final /* synthetic */ Object invoke() {
                return DataStoreFile.dataStoreFile(contextZza, "ad_quality_data.pb");
            }
        }, 6, (Object) null);
        zziko.zzb(dataStoreCreate$default);
        return dataStoreCreate$default;
    }
}
