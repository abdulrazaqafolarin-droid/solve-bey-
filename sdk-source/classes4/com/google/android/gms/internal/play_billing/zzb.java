package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
enum zzb {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);

    private static final zzbv zzp;
    private final int zzr;

    static {
        zzbu zzbuVar = new zzbu();
        for (zzb zzbVar : values()) {
            zzbuVar.zza(Integer.valueOf(zzbVar.zzr), zzbVar);
        }
        zzp = zzbuVar.zzb();
    }

    zzb(int i) {
        this.zzr = i;
    }

    public static zzb zza(int i) {
        zzbv zzbvVar = zzp;
        Integer numValueOf = Integer.valueOf(i);
        return !zzbvVar.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (zzb) zzbvVar.get(numValueOf);
    }
}
