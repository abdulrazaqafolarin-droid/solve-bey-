package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public interface zzbks extends IInterface {
    IObjectWrapper zzb() throws RemoteException;

    Uri zzc() throws RemoteException;

    double zzd() throws RemoteException;

    int zze() throws RemoteException;

    int zzf() throws RemoteException;

    @Nullable
    Map zzg() throws RemoteException;
}
