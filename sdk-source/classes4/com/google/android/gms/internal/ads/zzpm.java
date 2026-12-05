package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.analytics.a2;
import androidx.media3.exoplayer.analytics.a3;
import androidx.media3.exoplayer.analytics.b2;
import androidx.media3.exoplayer.analytics.b3;
import androidx.media3.exoplayer.analytics.c2;
import androidx.media3.exoplayer.analytics.c3;
import androidx.media3.exoplayer.analytics.d2;
import androidx.media3.exoplayer.analytics.d3;
import androidx.media3.exoplayer.analytics.e2;
import androidx.media3.exoplayer.analytics.e3;
import androidx.media3.exoplayer.analytics.f2;
import androidx.media3.exoplayer.analytics.f3;
import androidx.media3.exoplayer.analytics.g2;
import androidx.media3.exoplayer.analytics.g3;
import androidx.media3.exoplayer.analytics.h2;
import androidx.media3.exoplayer.analytics.h3;
import androidx.media3.exoplayer.analytics.i2;
import androidx.media3.exoplayer.analytics.i3;
import androidx.media3.exoplayer.analytics.j2;
import androidx.media3.exoplayer.analytics.j3;
import androidx.media3.exoplayer.analytics.k2;
import androidx.media3.exoplayer.analytics.k3;
import androidx.media3.exoplayer.analytics.l2;
import androidx.media3.exoplayer.analytics.l3;
import androidx.media3.exoplayer.analytics.m2;
import androidx.media3.exoplayer.analytics.m3;
import androidx.media3.exoplayer.analytics.n2;
import androidx.media3.exoplayer.analytics.n3;
import androidx.media3.exoplayer.analytics.o2;
import androidx.media3.exoplayer.analytics.o3;
import androidx.media3.exoplayer.analytics.p2;
import androidx.media3.exoplayer.analytics.p3;
import androidx.media3.exoplayer.analytics.q2;
import androidx.media3.exoplayer.analytics.q3;
import androidx.media3.exoplayer.analytics.r2;
import androidx.media3.exoplayer.analytics.r3;
import androidx.media3.exoplayer.analytics.s2;
import androidx.media3.exoplayer.analytics.s3;
import androidx.media3.exoplayer.analytics.t2;
import androidx.media3.exoplayer.analytics.t3;
import androidx.media3.exoplayer.analytics.u1;
import androidx.media3.exoplayer.analytics.u2;
import androidx.media3.exoplayer.analytics.u3;
import androidx.media3.exoplayer.analytics.v1;
import androidx.media3.exoplayer.analytics.v2;
import androidx.media3.exoplayer.analytics.w1;
import androidx.media3.exoplayer.analytics.w2;
import androidx.media3.exoplayer.analytics.x1;
import androidx.media3.exoplayer.analytics.x2;
import androidx.media3.exoplayer.analytics.y1;
import androidx.media3.exoplayer.analytics.y2;
import androidx.media3.exoplayer.analytics.z1;
import androidx.media3.exoplayer.analytics.z2;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
@RequiresApi(31)
public final class zzpm implements zzna, zzpn {
    private boolean zzA;
    private final Context zza;
    private final zzpo zzc;
    private final PlaybackSession zzd;

    @Nullable
    private String zzj;

    @Nullable
    private PlaybackMetrics.Builder zzk;
    private int zzl;

    @Nullable
    private zzau zzo;

    @Nullable
    private zzpl zzp;

    @Nullable
    private zzpl zzq;

    @Nullable
    private zzpl zzr;

    @Nullable
    private zzv zzs;

    @Nullable
    private zzv zzt;

    @Nullable
    private zzv zzu;
    private boolean zzv;
    private boolean zzw;
    private int zzx;
    private int zzy;
    private int zzz;
    private final Executor zzb = zzdh.zza();
    private final zzbe zzf = new zzbe();
    private final zzbd zzg = new zzbd();
    private final HashMap zzi = new HashMap();
    private final HashMap zzh = new HashMap();
    private final long zze = SystemClock.elapsedRealtime();
    private int zzm = 0;
    private int zzn = 0;

    private zzpm(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzd = playbackSession;
        zzpf zzpfVar = new zzpf(zzpf.zza);
        this.zzc = zzpfVar;
        zzpfVar.zza(this);
    }

    private final void zzA(int i, long j, @Nullable zzv zzvVar, int i2) {
        TrackChangeEvent.Builder builderA = u1.a(k3.a(i), j - this.zze);
        if (zzvVar != null) {
            q3.a(builderA, 1);
            t3.a(builderA, i2 != 1 ? 1 : 2);
            String str = zzvVar.zzn;
            if (str != null) {
                u3.a(builderA, str);
            }
            String str2 = zzvVar.zzo;
            if (str2 != null) {
                v1.a(builderA, str2);
            }
            String str3 = zzvVar.zzk;
            if (str3 != null) {
                w1.a(builderA, str3);
            }
            int i3 = zzvVar.zzj;
            if (i3 != -1) {
                x1.a(builderA, i3);
            }
            int i4 = zzvVar.zzv;
            if (i4 != -1) {
                y1.a(builderA, i4);
            }
            int i5 = zzvVar.zzw;
            if (i5 != -1) {
                z1.a(builderA, i5);
            }
            int i6 = zzvVar.zzG;
            if (i6 != -1) {
                a2.a(builderA, i6);
            }
            int i7 = zzvVar.zzH;
            if (i7 != -1) {
                f2.a(builderA, i7);
            }
            String str4 = zzvVar.zzd;
            if (str4 != null) {
                String str5 = zzfj.zza;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                q2.a(builderA, (String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    b3.a(builderA, (String) obj);
                }
            }
            float f = zzvVar.zzz;
            if (f != -1.0f) {
                m3.a(builderA, f);
            }
        } else {
            q3.a(builderA, 0);
        }
        this.zzA = true;
        final TrackChangeEvent trackChangeEventA = r3.a(builderA);
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpi
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzu(trackChangeEventA);
            }
        });
    }

    @RequiresNonNull({"metricsBuilder"})
    private final void zzB(zzbf zzbfVar, @Nullable zzwk zzwkVar) {
        int iZze;
        PlaybackMetrics.Builder builder = this.zzk;
        if (zzwkVar == null || (iZze = zzbfVar.zze(zzwkVar.zza)) == -1) {
            return;
        }
        zzbd zzbdVar = this.zzg;
        int i = 0;
        zzbfVar.zzd(iZze, zzbdVar, false);
        zzbe zzbeVar = this.zzf;
        zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L);
        zzag zzagVar = zzbeVar.zzd.zzb;
        if (zzagVar != null) {
            int iZzF = zzfj.zzF(zzagVar.zza);
            if (iZzF == 0) {
                i = 3;
            } else if (iZzF != 1) {
                i = iZzF != 2 ? 1 : 4;
            } else {
                i = 5;
            }
        }
        g2.a(builder, i);
        long j = zzbeVar.zzm;
        if (j != -9223372036854775807L && !zzbeVar.zzk && !zzbeVar.zzi && !zzbeVar.zzb()) {
            h2.a(builder, zzfj.zzp(j));
        }
        i2.a(builder, true != zzbeVar.zzb() ? 1 : 2);
        this.zzA = true;
    }

    private final void zzC() {
        PlaybackMetrics.Builder builder = this.zzk;
        if (builder != null && this.zzA) {
            w2.a(builder, this.zzz);
            x2.a(this.zzk, this.zzx);
            y2.a(this.zzk, this.zzy);
            Long l = (Long) this.zzh.get(this.zzj);
            z2.a(this.zzk, l == null ? 0L : l.longValue());
            Long l2 = (Long) this.zzi.get(this.zzj);
            a3.a(this.zzk, l2 == null ? 0L : l2.longValue());
            c3.a(this.zzk, (l2 == null || l2.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsA = d3.a(this.zzk);
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpj
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzv(playbackMetricsA);
                }
            });
        }
        this.zzk = null;
        this.zzj = null;
        this.zzz = 0;
        this.zzx = 0;
        this.zzy = 0;
        this.zzs = null;
        this.zzt = null;
        this.zzu = null;
        this.zzA = false;
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzD(int i) {
        switch (zzfj.zzE(i)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    @Nullable
    public static zzpm zza(Context context) {
        MediaMetricsManager mediaMetricsManagerA = u2.a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerA == null) {
            return null;
        }
        return new zzpm(context, v2.a(mediaMetricsManagerA));
    }

    @EnsuresNonNullIf(expression = {"#1"}, result = true)
    private final boolean zzw(@Nullable zzpl zzplVar) {
        if (zzplVar != null) {
            return zzplVar.zzc.equals(this.zzc.zzf());
        }
        return false;
    }

    private final void zzx(long j, @Nullable zzv zzvVar, int i) {
        if (Objects.equals(this.zzs, zzvVar)) {
            return;
        }
        int i2 = this.zzs == null ? 1 : 0;
        this.zzs = zzvVar;
        zzA(1, j, zzvVar, i2);
    }

    private final void zzy(long j, @Nullable zzv zzvVar, int i) {
        if (Objects.equals(this.zzt, zzvVar)) {
            return;
        }
        int i2 = this.zzt == null ? 1 : 0;
        this.zzt = zzvVar;
        zzA(0, j, zzvVar, i2);
    }

    private final void zzz(long j, @Nullable zzv zzvVar, int i) {
        if (Objects.equals(this.zzu, zzvVar)) {
            return;
        }
        int i2 = this.zzu == null ? 1 : 0;
        this.zzu = zzvVar;
        zzA(2, j, zzvVar, i2);
    }

    public final LogSessionId zzb() {
        return j3.a(this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzpn
    public final void zzc(zzmy zzmyVar, String str) {
        zzwk zzwkVar = zzmyVar.zzd;
        if (zzwkVar == null || !zzwkVar.zzb()) {
            zzC();
            this.zzj = str;
            this.zzk = m2.a(l2.a(n3.a(), "AndroidXMedia3"), "1.9.0-beta01");
            zzB(zzmyVar.zzb, zzwkVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpn
    public final void zzd(zzmy zzmyVar, String str, boolean z) {
        zzwk zzwkVar = zzmyVar.zzd;
        if ((zzwkVar == null || !zzwkVar.zzb()) && str.equals(this.zzj)) {
            zzC();
        }
        this.zzh.remove(str);
        this.zzi.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzde(zzmy zzmyVar, zzba zzbaVar, zzba zzbaVar2, int i) {
        if (i == 1) {
            this.zzv = true;
            i = 1;
        }
        this.zzl = i;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzdf(zzmy zzmyVar, zzwg zzwgVar) {
        zzwk zzwkVar = zzmyVar.zzd;
        if (zzwkVar == null) {
            return;
        }
        zzv zzvVar = zzwgVar.zzb;
        zzvVar.getClass();
        zzpl zzplVar = new zzpl(zzvVar, 0, this.zzc.zzb(zzmyVar.zzb, zzwkVar));
        int i = zzwgVar.zza;
        if (i != 0) {
            if (i == 1) {
                this.zzq = zzplVar;
                return;
            } else if (i != 2) {
                if (i != 3) {
                    return;
                }
                this.zzr = zzplVar;
                return;
            }
        }
        this.zzp = zzplVar;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzdg(zzmy zzmyVar, int i, long j, long j2) {
        zzwk zzwkVar = zzmyVar.zzd;
        if (zzwkVar != null) {
            String strZzb = this.zzc.zzb(zzmyVar.zzb, zzwkVar);
            HashMap map = this.zzi;
            Long l = (Long) map.get(strZzb);
            HashMap map2 = this.zzh;
            Long l2 = (Long) map2.get(strZzb);
            map.put(strZzb, Long.valueOf((l == null ? 0L : l.longValue()) + j));
            map2.put(strZzb, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzdh(zzmy zzmyVar, zzin zzinVar) {
        this.zzx += zzinVar.zzg;
        this.zzy += zzinVar.zze;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:146:0x020a  */
    /* JADX WARN: Code duplicated, block: B:148:0x0210  */
    /* JADX WARN: Code duplicated, block: B:149:0x0216  */
    /* JADX WARN: Code duplicated, block: B:151:0x021a  */
    /* JADX WARN: Code duplicated, block: B:152:0x021d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0221  */
    /* JADX WARN: Code duplicated, block: B:155:0x0227  */
    /* JADX WARN: Code duplicated, block: B:157:0x022b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0233  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237  */
    /* JADX WARN: Code duplicated, block: B:161:0x0243  */
    /* JADX WARN: Code duplicated, block: B:171:0x0290  */
    /* JADX WARN: Code duplicated, block: B:173:0x0295  */
    /* JADX WARN: Code duplicated, block: B:175:0x029a  */
    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzdi(zzbb zzbbVar, zzmz zzmzVar) {
        int i;
        int i2;
        int iZzD;
        int i3;
        int errorCode;
        int iZzQ;
        zzq zzqVar;
        int i4;
        int i5;
        if (zzmzVar.zzc() == 0) {
            return;
        }
        for (int i6 = 0; i6 < zzmzVar.zzc(); i6++) {
            int iZzd = zzmzVar.zzd(i6);
            zzmy zzmyVarZza = zzmzVar.zza(iZzd);
            if (iZzd == 0) {
                this.zzc.zzd(zzmyVarZza);
            } else if (iZzd == 11) {
                this.zzc.zze(zzmyVarZza, this.zzl);
            } else {
                this.zzc.zzc(zzmyVarZza);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zzmzVar.zzb(0)) {
            zzmy zzmyVarZza2 = zzmzVar.zza(0);
            if (this.zzk != null) {
                zzB(zzmyVarZza2.zzb, zzmyVarZza2.zzd);
            }
        }
        if (zzmzVar.zzb(2) && this.zzk != null) {
            zzguf zzgufVarZza = zzbbVar.zzp().zza();
            int size = zzgufVarZza.size();
            int i7 = 0;
            loop1: while (true) {
                if (i7 >= size) {
                    zzqVar = null;
                    break;
                }
                zzbm zzbmVar = (zzbm) zzgufVarZza.get(i7);
                int i8 = 0;
                while (true) {
                    i5 = i7 + 1;
                    if (i8 < zzbmVar.zza) {
                        if (zzbmVar.zzc(i8) && (zzqVar = zzbmVar.zza(i8).zzs) != null) {
                            break loop1;
                        } else {
                            i8++;
                        }
                    }
                }
                i7 = i5;
            }
            if (zzqVar != null) {
                PlaybackMetrics.Builder builder = this.zzk;
                String str = zzfj.zza;
                PlaybackMetrics.Builder builderA = j2.a(builder);
                int i9 = 0;
                while (true) {
                    if (i9 >= zzqVar.zzb) {
                        i4 = 1;
                        break;
                    }
                    UUID uuid = zzqVar.zza(i9).zza;
                    if (uuid.equals(zzg.zzd)) {
                        i4 = 3;
                        break;
                    } else if (uuid.equals(zzg.zze)) {
                        i4 = 2;
                        break;
                    } else {
                        if (uuid.equals(zzg.zzc)) {
                            i4 = 6;
                            break;
                        }
                        i9++;
                    }
                }
                k2.a(builderA, i4);
            }
        }
        if (zzmzVar.zzb(1011)) {
            this.zzz++;
        }
        zzau zzauVar = this.zzo;
        if (zzauVar != null) {
            Context context = this.zza;
            int i10 = zzauVar.zza;
            if (i10 == 1001) {
                i3 = 20;
            } else {
                zziw zziwVar = (zziw) zzauVar;
                boolean z = zziwVar.zzc == 1;
                int i11 = zziwVar.zzg;
                Throwable cause = zzauVar.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof zzhs) {
                        iZzQ = ((zzhs) cause).zzc;
                        i3 = 5;
                    } else if ((cause instanceof zzhr) || (cause instanceof zzat)) {
                        iZzQ = 0;
                        i3 = 11;
                    } else {
                        boolean z2 = cause instanceof zzhq;
                        if (z2 || (cause instanceof zzia)) {
                            if (zzep.zza(context).zzc() == 1) {
                                iZzQ = 0;
                                i3 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    iZzQ = 0;
                                    i3 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    iZzQ = 0;
                                    i3 = 7;
                                } else if (z2 && ((zzhq) cause).zzb == 1) {
                                    iZzQ = 0;
                                    i3 = 4;
                                } else {
                                    iZzQ = 0;
                                    i3 = 8;
                                }
                            }
                        } else if (i10 == 1002) {
                            i3 = 21;
                        } else if (cause instanceof zztg) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zzfj.zzQ(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iZzD = zzD(errorCode);
                                int i12 = iZzD;
                                iZzQ = errorCode;
                                i3 = i12;
                            } else if (cause3 instanceof MediaDrmResetException) {
                                i3 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i3 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i3 = 29;
                            } else if (cause3 instanceof zztq) {
                                iZzQ = 0;
                                i3 = 23;
                            } else {
                                i3 = cause3 instanceof zztf ? 28 : 30;
                            }
                        } else if ((cause instanceof zzhn) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            if ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) {
                                i3 = 32;
                            } else {
                                iZzQ = 0;
                                i3 = 31;
                            }
                        } else {
                            iZzQ = 0;
                            i3 = 9;
                        }
                    }
                } else if (z) {
                    i3 = 35;
                    if (i11 != 0 && i11 != 1) {
                        if (!z && i11 == 3) {
                            i3 = 15;
                        } else if (!z && i11 == 2) {
                            iZzQ = 0;
                            i3 = 23;
                        } else if (cause instanceof zzuq) {
                            iZzQ = zzfj.zzQ(((zzuq) cause).zzd);
                            i3 = 13;
                        } else {
                            iZzD = 14;
                            if (cause instanceof zzum) {
                                errorCode = ((zzum) cause).zza;
                            } else if (cause instanceof OutOfMemoryError) {
                                i3 = 14;
                            } else if (cause instanceof zzrf) {
                                i3 = 17;
                            } else if (cause instanceof zzri) {
                                errorCode = ((zzri) cause).zza;
                                iZzD = 18;
                            } else if (cause instanceof MediaCodec.CryptoException) {
                                errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                                iZzD = zzD(errorCode);
                            } else {
                                i3 = 22;
                            }
                            int i13 = iZzD;
                            iZzQ = errorCode;
                            i3 = i13;
                        }
                    }
                } else if (!z) {
                    if (!z) {
                    }
                    if (cause instanceof zzuq) {
                        iZzQ = zzfj.zzQ(((zzuq) cause).zzd);
                        i3 = 13;
                    } else {
                        iZzD = 14;
                        if (cause instanceof zzum) {
                            errorCode = ((zzum) cause).zza;
                        } else if (cause instanceof OutOfMemoryError) {
                            i3 = 14;
                        } else if (cause instanceof zzrf) {
                            i3 = 17;
                        } else if (cause instanceof zzri) {
                            errorCode = ((zzri) cause).zza;
                            iZzD = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzD = zzD(errorCode);
                        } else {
                            i3 = 22;
                        }
                        int i14 = iZzD;
                        iZzQ = errorCode;
                        i3 = i14;
                    }
                } else {
                    if (!z) {
                    }
                    if (cause instanceof zzuq) {
                        iZzQ = zzfj.zzQ(((zzuq) cause).zzd);
                        i3 = 13;
                    } else {
                        iZzD = 14;
                        if (cause instanceof zzum) {
                            errorCode = ((zzum) cause).zza;
                        } else if (cause instanceof OutOfMemoryError) {
                            i3 = 14;
                        } else if (cause instanceof zzrf) {
                            i3 = 17;
                        } else if (cause instanceof zzri) {
                            errorCode = ((zzri) cause).zza;
                            iZzD = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzD = zzD(errorCode);
                        } else {
                            i3 = 22;
                        }
                        int i15 = iZzD;
                        iZzQ = errorCode;
                        i3 = i15;
                    }
                }
                final PlaybackErrorEvent playbackErrorEventA = s2.a(r2.a(p2.a(o2.a(n2.a(o3.a(), jElapsedRealtime - this.zze), i3), iZzQ), zzauVar));
                this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpk
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzr(playbackErrorEventA);
                    }
                });
                this.zzA = true;
                this.zzo = null;
            }
            iZzQ = 0;
            final PlaybackErrorEvent playbackErrorEventA2 = s2.a(r2.a(p2.a(o2.a(n2.a(o3.a(), jElapsedRealtime - this.zze), i3), iZzQ), zzauVar));
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzr(playbackErrorEventA2);
                }
            });
            this.zzA = true;
            this.zzo = null;
        }
        if (zzmzVar.zzb(2)) {
            zzbn zzbnVarZzp = zzbbVar.zzp();
            boolean zZzb = zzbnVarZzp.zzb(2);
            boolean zZzb2 = zzbnVarZzp.zzb(1);
            boolean zZzb3 = zzbnVarZzp.zzb(3);
            if (zZzb || zZzb2) {
                if (!zZzb) {
                    zzx(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            } else if (zZzb3) {
                zZzb3 = true;
                if (!zZzb) {
                    zzx(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzy(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzz(jElapsedRealtime, null, 0);
                }
            }
        }
        if (zzw(this.zzp)) {
            zzv zzvVar = this.zzp.zza;
            if (zzvVar.zzw != -1) {
                zzx(jElapsedRealtime, zzvVar, 0);
                this.zzp = null;
            }
        }
        if (zzw(this.zzq)) {
            zzy(jElapsedRealtime, this.zzq.zza, 0);
            this.zzq = null;
        }
        if (zzw(this.zzr)) {
            zzz(jElapsedRealtime, this.zzr.zza, 0);
            this.zzr = null;
        }
        switch (zzep.zza(this.zza).zzc()) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 9;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
            case 8:
            default:
                i = 1;
                break;
            case 7:
                i = 3;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 7;
                break;
        }
        if (i != this.zzn) {
            this.zzn = i;
            final NetworkEvent networkEventA = d2.a(c2.a(b2.a(l3.a(), i), jElapsedRealtime - this.zze));
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzpg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzs(networkEventA);
                }
            });
        }
        if (zzbbVar.zzh() != 2) {
            this.zzv = false;
        }
        if (((zzmv) zzbbVar).zzI() == null) {
            this.zzw = false;
        } else if (zzmzVar.zzb(10)) {
            this.zzw = true;
        }
        int iZzh = zzbbVar.zzh();
        if (this.zzv) {
            i2 = 5;
        } else if (this.zzw) {
            i2 = 13;
        } else {
            i2 = 4;
            if (iZzh == 4) {
                i2 = 11;
            } else if (iZzh == 2) {
                int i16 = this.zzm;
                if (i16 == 0 || i16 == 2 || i16 == 12) {
                    i2 = 2;
                } else if (zzbbVar.zzk()) {
                    i2 = zzbbVar.zzi() != 0 ? 10 : 6;
                } else {
                    i2 = 7;
                }
            } else if (iZzh != 3) {
                i2 = (iZzh != 1 || this.zzm == 0) ? this.zzm : 12;
            } else if (zzbbVar.zzk()) {
                i2 = zzbbVar.zzi() != 0 ? 9 : 3;
            }
        }
        if (this.zzm != i2) {
            this.zzm = i2;
            this.zzA = true;
            final PlaybackStateEvent playbackStateEventA = h3.a(g3.a(f3.a(p3.a(), this.zzm), jElapsedRealtime - this.zze));
            this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzph
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzt(playbackStateEventA);
                }
            });
        }
        if (zzmzVar.zzb(1028)) {
            this.zzc.zzg(zzmzVar.zza(1028));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzg(zzmy zzmyVar, zzau zzauVar) {
        this.zzo = zzauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzp(zzmy zzmyVar, zzbv zzbvVar) {
        zzpl zzplVar = this.zzp;
        if (zzplVar != null) {
            zzv zzvVar = zzplVar.zza;
            if (zzvVar.zzw == -1) {
                zzt zztVarZza = zzvVar.zza();
                zztVarZza.zzt(zzbvVar.zzb);
                zztVarZza.zzu(zzbvVar.zzc);
                this.zzp = new zzpl(zztVarZza.zzM(), 0, zzplVar.zzc);
            }
        }
    }

    public final /* synthetic */ void zzr(PlaybackErrorEvent playbackErrorEvent) {
        t2.a(this.zzd, playbackErrorEvent);
    }

    public final /* synthetic */ void zzs(NetworkEvent networkEvent) {
        e2.a(this.zzd, networkEvent);
    }

    public final /* synthetic */ void zzt(PlaybackStateEvent playbackStateEvent) {
        i3.a(this.zzd, playbackStateEvent);
    }

    public final /* synthetic */ void zzu(TrackChangeEvent trackChangeEvent) {
        s3.a(this.zzd, trackChangeEvent);
    }

    public final /* synthetic */ void zzv(PlaybackMetrics playbackMetrics) {
        e3.a(this.zzd, playbackMetrics);
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzh(zzmy zzmyVar, zzwb zzwbVar, zzwg zzwgVar, IOException iOException, boolean z) {
    }
}
