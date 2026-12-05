package com.google.android.gms.internal.ads;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public final class zzhay implements zzhbl {
    private static final Charset zza = Charset.forName("UTF-8");
    private final InputStream zzb;

    private zzhay(InputStream inputStream) {
        this.zzb = inputStream;
    }

    public static zzhay zza(String str) {
        return new zzhay(new ByteArrayInputStream(str.getBytes(zza)));
    }

    private static int zzc(zzhyl zzhylVar) throws IOException {
        if (!(zzhylVar instanceof zzhyp)) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!zzhylVar.zzg().zzc()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long jZzc = zzhja.zzc(zzhylVar.zzg().zzh());
            if (jZzc > 4294967295L || jZzc < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) jZzc;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    @Override // com.google.android.gms.internal.ads.zzhbl
    public final zzhql zzb() throws IOException {
        byte b;
        int i;
        byte b2;
        zzhqy zzhqyVar;
        byte b3;
        zzhqb zzhqbVar;
        String str = "status";
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.zzb;
                int i2 = zzhbw.zza;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (i3 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                    inputStream = inputStream2;
                }
                zzhyn zzhynVarZze = zzhja.zzb(new String(byteArrayOutputStream.toByteArray(), zza)).zze();
                if (!zzhynVarZze.zzc("key")) {
                    throw new zzhyo("invalid keyset: no key");
                }
                zzhyl zzhylVarZzh = zzhynVarZze.zzh("key");
                if (!(zzhylVarZzh instanceof zzhyk)) {
                    throw new zzhyo("invalid keyset: key must be an array");
                }
                zzhyk zzhykVarZzf = zzhylVarZzh.zzf();
                if (zzhykVarZzf.zzb() == 0) {
                    throw new zzhyo("invalid keyset: key is empty");
                }
                zzhqi zzhqiVarZzh = zzhql.zzh();
                if (zzhynVarZze.zzc("primaryKeyId")) {
                    zzhqiVarZzh.zza(zzc(zzhynVarZze.zzh("primaryKeyId")));
                }
                int i4 = 0;
                while (i4 < zzhykVarZzf.zzb()) {
                    zzhyn zzhynVarZze2 = zzhykVarZzf.zzc(i4).zze();
                    if (!zzhynVarZze2.zzc(str2) || !zzhynVarZze2.zzc(str) || !zzhynVarZze2.zzc("keyId") || !zzhynVarZze2.zzc("outputPrefixType")) {
                        throw new zzhyo("invalid key");
                    }
                    zzhyl zzhylVarZzh2 = zzhynVarZze2.zzh(str2);
                    if (!(zzhylVarZzh2 instanceof zzhyn)) {
                        throw new zzhyo("invalid key: keyData must be an object");
                    }
                    zzhqj zzhqjVarZze = zzhqk.zze();
                    String strZzd = zzhynVarZze2.zzh(str).zzd();
                    String str3 = str;
                    int iHashCode = strZzd.hashCode();
                    String str4 = str2;
                    zzhyk zzhykVar = zzhykVarZzf;
                    if (iHashCode != -891611359) {
                        if (iHashCode != 478389753) {
                            if (iHashCode == 1053567612 && strZzd.equals("DISABLED")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                        } else if (strZzd.equals("DESTROYED")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                    } else if (strZzd.equals("ENABLED")) {
                        b = 0;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        i = 3;
                    } else if (b == 1) {
                        i = 4;
                    } else {
                        if (b != 2) {
                            throw new zzhyo("unknown status: ".concat(strZzd));
                        }
                        i = 5;
                    }
                    zzhqjVarZze.zze(i);
                    zzhqjVarZze.zzc(zzc(zzhynVarZze2.zzh("keyId")));
                    String strZzd2 = zzhynVarZze2.zzh("outputPrefixType").zzd();
                    switch (strZzd2) {
                        case "LEGACY":
                            b2 = 2;
                            break;
                        case "RAW":
                            b2 = 1;
                            break;
                        case "TINK":
                            b2 = 0;
                            break;
                        case "CRUNCHY":
                            b2 = 3;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 == 0) {
                        zzhqyVar = zzhqy.TINK;
                    } else if (b2 == 1) {
                        zzhqyVar = zzhqy.RAW;
                    } else if (b2 == 2) {
                        zzhqyVar = zzhqy.LEGACY;
                    } else {
                        if (b2 != 3) {
                            throw new zzhyo("unknown output prefix type: ".concat(strZzd2));
                        }
                        zzhqyVar = zzhqy.CRUNCHY;
                    }
                    zzhqjVarZze.zzd(zzhqyVar);
                    zzhyn zzhynVarZze3 = zzhylVarZzh2.zze();
                    if (!zzhynVarZze3.zzc("typeUrl") || !zzhynVarZze3.zzc(AppMeasurementSdk.ConditionalUserProperty.VALUE) || !zzhynVarZze3.zzc("keyMaterialType")) {
                        throw new zzhyo("invalid keyData");
                    }
                    byte[] bArrZza = zzhwq.zza(zzhynVarZze3.zzh(AppMeasurementSdk.ConditionalUserProperty.VALUE).zzd(), 2);
                    zzhqa zzhqaVarZzd = zzhqc.zzd();
                    zzhqaVarZzd.zza(zzhynVarZze3.zzh("typeUrl").zzd());
                    zzian zzianVar = zzian.zza;
                    zzhqaVarZzd.zzb(zzian.zzs(bArrZza, 0, bArrZza.length));
                    String strZzd3 = zzhynVarZze3.zzh("keyMaterialType").zzd();
                    switch (strZzd3) {
                        case "REMOTE":
                            b3 = 3;
                            break;
                        case "SYMMETRIC":
                            b3 = 0;
                            break;
                        case "ASYMMETRIC_PRIVATE":
                            b3 = 1;
                            break;
                        case "ASYMMETRIC_PUBLIC":
                            b3 = 2;
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    if (b3 == 0) {
                        zzhqbVar = zzhqb.SYMMETRIC;
                    } else if (b3 == 1) {
                        zzhqbVar = zzhqb.ASYMMETRIC_PRIVATE;
                    } else if (b3 == 2) {
                        zzhqbVar = zzhqb.ASYMMETRIC_PUBLIC;
                    } else {
                        if (b3 != 3) {
                            throw new zzhyo("unknown key material type: ".concat(strZzd3));
                        }
                        zzhqbVar = zzhqb.REMOTE;
                    }
                    zzhqaVarZzd.zzc(zzhqbVar);
                    zzhqjVarZze.zza((zzhqc) zzhqaVarZzd.zzbu());
                    zzhqiVarZzh.zzb((zzhqk) zzhqjVarZze.zzbu());
                    i4++;
                    str = str3;
                    str2 = str4;
                    zzhykVarZzf = zzhykVar;
                }
                zzhql zzhqlVar = (zzhql) zzhqiVarZzh.zzbu();
                this.zzb.close();
                return zzhqlVar;
            } catch (Throwable th) {
                this.zzb.close();
                throw th;
            }
        } catch (zzhyo e) {
            e = e;
            throw new IOException(e);
        } catch (IllegalStateException e2) {
            e = e2;
            throw new IOException(e);
        }
    }
}
