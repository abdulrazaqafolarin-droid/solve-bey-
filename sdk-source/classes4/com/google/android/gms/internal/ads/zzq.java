package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzq implements Comparator<zzp>, Parcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new zzn();

    @Nullable
    public final String zza;
    public final int zzb;
    private final zzp[] zzc;
    private int zzd;

    public zzq(Parcel parcel) {
        this.zza = parcel.readString();
        zzp[] zzpVarArr = (zzp[]) parcel.createTypedArray(zzp.CREATOR);
        String str = zzfj.zza;
        this.zzc = zzpVarArr;
        this.zzb = zzpVarArr.length;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzp zzpVar, zzp zzpVar2) {
        zzp zzpVar3 = zzpVar2;
        UUID uuid = zzg.zza;
        UUID uuid2 = zzpVar.zza;
        if (uuid.equals(uuid2)) {
            return !uuid.equals(zzpVar3.zza) ? 1 : 0;
        }
        return uuid2.compareTo(zzpVar3.zza);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzq.class == obj.getClass()) {
            zzq zzqVar = (zzq) obj;
            if (Objects.equals(this.zza, zzqVar.zza) && Arrays.equals(this.zzc, zzqVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzd;
        if (i != 0) {
            return i;
        }
        String str = this.zza;
        int iHashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.zzc);
        this.zzd = iHashCode;
        return iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.zza);
        parcel.writeTypedArray(this.zzc, 0);
    }

    public final zzp zza(int i) {
        return this.zzc[i];
    }

    @CheckResult
    public final zzq zzb(@Nullable String str) {
        return Objects.equals(this.zza, str) ? this : new zzq(str, false, this.zzc);
    }

    private zzq(@Nullable String str, boolean z, zzp... zzpVarArr) {
        this.zza = str;
        zzpVarArr = z ? (zzp[]) zzpVarArr.clone() : zzpVarArr;
        this.zzc = zzpVarArr;
        this.zzb = zzpVarArr.length;
        Arrays.sort(zzpVarArr, this);
    }

    public zzq(@Nullable String str, zzp... zzpVarArr) {
        this(null, true, zzpVarArr);
    }

    public zzq(List list) {
        this(null, false, (zzp[]) list.toArray(new zzp[0]));
    }
}
