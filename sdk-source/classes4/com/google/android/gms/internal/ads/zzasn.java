package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public class zzasn implements zzarr {
    protected final zzasp zza;
    private final zzasm zzb;

    public zzasn(zzasm zzasmVar) {
        zzasp zzaspVar = new zzasp(4096);
        this.zzb = zzasmVar;
        this.zza = zzaspVar;
    }

    @Override // com.google.android.gms.internal.ads.zzarr
    public zzaru zza(zzary zzaryVar) throws Throwable {
        zzash zzartVar;
        String str;
        int iZzo;
        Map mapEmptyMap;
        byte[] bArr;
        byte[] bArrZza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            zzasw zzaswVar = null;
            try {
                zzarh zzarhVarZzk = zzaryVar.zzk();
                if (zzarhVarZzk == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str2 = zzarhVarZzk.zzb;
                    if (str2 != null) {
                        map.put("If-None-Match", str2);
                    }
                    long j = zzarhVarZzk.zzd;
                    if (j > 0) {
                        map.put("If-Modified-Since", zzasv.zzc(j));
                    }
                    mapEmptyMap = map;
                }
                zzasw zzaswVarZza = this.zzb.zza(zzaryVar, mapEmptyMap);
                try {
                    int iZza = zzaswVarZza.zza();
                    List listZzb = zzaswVarZza.zzb();
                    if (iZza == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        zzarh zzarhVarZzk2 = zzaryVar.zzk();
                        if (zzarhVarZzk2 == null) {
                            return new zzaru(304, (byte[]) null, true, jElapsedRealtime2, listZzb);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listZzb.isEmpty()) {
                            Iterator it = listZzb.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((zzarq) it.next()).zza());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listZzb);
                        List list = zzarhVarZzk2.zzh;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (zzarq zzarqVar : zzarhVarZzk2.zzh) {
                                    if (!treeSet.contains(zzarqVar.zza())) {
                                        arrayList.add(zzarqVar);
                                    }
                                }
                            }
                        } else if (!zzarhVarZzk2.zzg.isEmpty()) {
                            for (Map.Entry entry : zzarhVarZzk2.zzg.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new zzarq((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new zzaru(304, zzarhVarZzk2.zza, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamZzd = zzaswVarZza.zzd();
                    if (inputStreamZzd != null) {
                        int iZzc = zzaswVarZza.zzc();
                        zzasp zzaspVar = this.zza;
                        zzata zzataVar = new zzata(zzaspVar, iZzc);
                        try {
                            bArrZza = zzaspVar.zza(UserVerificationMethods.USER_VERIFY_ALL);
                            while (true) {
                                try {
                                    int i = inputStreamZzd.read(bArrZza);
                                    if (i == -1) {
                                        break;
                                    }
                                    zzataVar.write(bArrZza, 0, i);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        inputStreamZzd.close();
                                    } catch (IOException unused) {
                                        zzask.zza("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    zzaspVar.zzb(bArrZza);
                                    zzataVar.close();
                                    throw th;
                                }
                            }
                            byte[] byteArray = zzataVar.toByteArray();
                            try {
                                inputStreamZzd.close();
                            } catch (IOException unused2) {
                                zzask.zza("Error occurred when closing InputStream", new Object[0]);
                            }
                            zzaspVar.zzb(bArrZza);
                            zzataVar.close();
                            bArr = byteArray;
                        } catch (Throwable th2) {
                            th = th2;
                            bArrZza = null;
                        }
                    } else {
                        bArr = new byte[0];
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (zzask.zzb || jElapsedRealtime3 > 3000) {
                        zzask.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzaryVar, Long.valueOf(jElapsedRealtime3), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(iZza), Integer.valueOf(zzaryVar.zzy().zzb()));
                    }
                    if (iZza < 200 || iZza > 299) {
                        throw new IOException();
                    }
                    return new zzaru(iZza, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
                } catch (IOException e) {
                    e = e;
                    zzaswVar = zzaswVarZza;
                    if (e instanceof SocketTimeoutException) {
                        zzartVar = new zzasg();
                        str = "socket";
                    } else {
                        if (e instanceof MalformedURLException) {
                            throw new RuntimeException("Bad URL ".concat(String.valueOf(zzaryVar.zzh())), e);
                        }
                        if (zzaswVar == null) {
                            throw new zzarv(e);
                        }
                        int iZza2 = zzaswVar.zza();
                        zzask.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza2), zzaryVar.zzh());
                        if (zzaswVar != 0) {
                            zzaru zzaruVar = new zzaru(iZza2, (byte[]) 0, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaswVar.zzb());
                            if (iZza2 != 401 && iZza2 != 403) {
                                if (iZza2 < 400 || iZza2 > 499) {
                                    throw new zzasf(zzaruVar);
                                }
                                throw new zzarl(zzaruVar);
                            }
                            zzartVar = new zzarg(zzaruVar);
                            str = "auth";
                        } else {
                            zzartVar = new zzart();
                            str = "network";
                        }
                    }
                    zzarm zzarmVarZzy = zzaryVar.zzy();
                    iZzo = zzaryVar.zzo();
                    try {
                        zzarmVarZzy.zzc(zzartVar);
                        zzaryVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
                    } catch (zzash e2) {
                        zzaryVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iZzo)));
                        throw e2;
                    }
                }
            } catch (IOException e3) {
                e = e3;
            }
            zzaryVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
        }
    }
}
