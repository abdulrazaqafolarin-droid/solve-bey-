package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
final class zzks extends zzf implements zzjh {
    public static final /* synthetic */ int zzd = 0;
    private final long zzA;
    private final zzdm zzB;
    private final zzfa zzC;

    @Nullable
    private final zzkr zzD;
    private final Map zzE;
    private int zzF;
    private int zzG;
    private boolean zzH;
    private zzms zzI;
    private zzmt zzJ;
    private zzjg zzK;
    private zzax zzL;
    private zzan zzM;

    @Nullable
    private Object zzN;

    @Nullable
    private Surface zzO;
    private int zzP;
    private zzes zzQ;
    private zzd zzR;
    private float zzS;
    private boolean zzT;
    private boolean zzU;
    private boolean zzV;
    private int zzW;
    private boolean zzX;
    private zzil zzY;
    private zzan zzZ;
    private zzmd zzaa;
    private int zzab;
    private long zzac;
    private zzyf zzad;
    final zzaak zzb;
    final zzax zzc;
    private final zzdq zze = new zzdq(zzdn.zza);
    private final Context zzf;
    private final zzbb zzg;
    private final zzml[] zzh;
    private final zzml[] zzi;
    private final zzaaj zzj;
    private final zzdx zzk;
    private final zzld zzl;
    private final zzlf zzm;
    private final zzed zzn;
    private final CopyOnWriteArraySet zzo;
    private final zzbd zzp;
    private final List zzq;
    private final boolean zzr;
    private final zzmx zzs;
    private final Looper zzt;
    private final zzaas zzu;
    private final zzdn zzv;
    private final zzjo zzw;
    private final zzkn zzx;
    private final zzfo zzy;
    private final zzfp zzz;

    static {
        zzal.zzb("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public zzks(zzjf zzjfVar, @Nullable zzbb zzbbVar) {
        zzjf zzjfVar2;
        zzdn zzdnVar;
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zzfj.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 37 + String.valueOf(str).length() + 1);
            sb.append("Init ");
            sb.append(hexString);
            sb.append(" [AndroidXMedia3/1.9.0-beta01] [");
            sb.append(str);
            sb.append("]");
            zzee.zzb("ExoPlayerImpl", sb.toString());
            this.zzf = zzjfVar.zza.getApplicationContext();
            this.zzs = (zzmx) zzjfVar.zzh.apply(zzjfVar.zzb);
            this.zzW = zzjfVar.zzj;
            this.zzR = zzjfVar.zzk;
            this.zzP = zzjfVar.zzl;
            this.zzT = false;
            this.zzA = zzjfVar.zzq;
            zzjo zzjoVar = new zzjo(this, null);
            this.zzw = zzjoVar;
            this.zzx = new zzkn(null);
            zzml[] zzmlVarArrZza = ((zzmq) zzjfVar.zzc.zza()).zza(new Handler(zzjfVar.zzi), zzjoVar, zzjoVar, zzjoVar, zzjoVar);
            this.zzh = zzmlVarArrZza;
            int length = zzmlVarArrZza.length;
            this.zzi = new zzml[2];
            int i = 0;
            while (true) {
                zzml[] zzmlVarArr = this.zzi;
                int length2 = zzmlVarArr.length;
                if (i >= 2) {
                    break;
                }
                zzml zzmlVar = this.zzh[i];
                zzmlVarArr[i] = null;
                i++;
            }
            zzaaj zzaajVar = (zzaaj) zzjfVar.zze.zza();
            this.zzj = zzaajVar;
            zzaas zzaasVar = (zzaas) zzjfVar.zzg.zza();
            this.zzu = zzaasVar;
            this.zzr = zzjfVar.zzm;
            this.zzJ = zzjfVar.zzn;
            this.zzI = zzjfVar.zzo;
            Looper looper = zzjfVar.zzi;
            this.zzt = looper;
            zzdn zzdnVar2 = zzjfVar.zzb;
            this.zzv = zzdnVar2;
            this.zzg = zzbbVar;
            this.zzn = new zzed(looper, zzdnVar2, new zzdz() { // from class: com.google.android.gms.internal.ads.zzkm
                @Override // com.google.android.gms.internal.ads.zzdz
                public final /* synthetic */ void zza(Object obj, zzs zzsVar) {
                    this.zza.zzJ((zzaz) obj, zzsVar);
                }
            });
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzo = copyOnWriteArraySet;
            this.zzq = new ArrayList();
            this.zzad = new zzyf(0);
            this.zzK = zzjg.zza;
            int length3 = this.zzh.length;
            zzaak zzaakVar = new zzaak(new zzmo[2], new zzaac[2], zzbn.zza, null);
            this.zzb = zzaakVar;
            this.zzp = new zzbd();
            zzaw zzawVar = new zzaw();
            zzawVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzaajVar.zzd();
            zzawVar.zzb(29, true);
            zzawVar.zzb(23, false);
            zzawVar.zzb(25, false);
            zzawVar.zzb(33, false);
            zzawVar.zzb(26, false);
            zzawVar.zzb(34, false);
            zzax zzaxVarZze = zzawVar.zze();
            this.zzc = zzaxVarZze;
            zzaw zzawVar2 = new zzaw();
            zzawVar2.zzd(zzaxVarZze);
            zzawVar2.zza(4);
            zzawVar2.zza(10);
            this.zzL = zzawVar2.zze();
            this.zzk = zzdnVar2.zzd(looper, null);
            zzld zzldVar = new zzld() { // from class: com.google.android.gms.internal.ads.zzjp
                @Override // com.google.android.gms.internal.ads.zzld
                public final /* synthetic */ void zza(zzlc zzlcVar) {
                    this.zza.zzK(zzlcVar);
                }
            };
            this.zzl = zzldVar;
            this.zzaa = zzmd.zza(zzaakVar);
            this.zzs.zzx(zzbbVar, looper);
            final zzpq zzpqVar = new zzpq(zzjfVar.zzx);
            zzlf zzlfVar = new zzlf(this.zzf, this.zzh, this.zzi, zzaajVar, zzaakVar, (zzlj) zzjfVar.zzf.zza(), zzaasVar, 0, false, this.zzs, this.zzJ, zzjfVar.zzy, zzjfVar.zzp, false, false, looper, zzdnVar2, zzldVar, zzpqVar, null, this.zzK, this.zzx);
            this.zzm = zzlfVar;
            Looper looperZzn = zzlfVar.zzn();
            this.zzS = 1.0f;
            zzan zzanVar = zzan.zza;
            this.zzM = zzanVar;
            this.zzZ = zzanVar;
            this.zzab = -1;
            int i2 = zzcz.zza;
            this.zzU = true;
            zze(this.zzs);
            zzaasVar.zzf(new Handler(looper), this.zzs);
            copyOnWriteArraySet.add(this.zzw);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                final Context context = this.zzf;
                zzjfVar2 = zzjfVar;
                final boolean z = zzjfVar2.zzv;
                zzdnVar = zzdnVar2;
                zzdnVar.zzd(zzlfVar.zzn(), null).zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzji
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzpm zzpmVarZza = zzpm.zza(context);
                        if (zzpmVarZza == null) {
                            zzee.zzc("ExoPlayerImpl", "MediaMetricsService unavailable.");
                            return;
                        }
                        if (z) {
                            this.zzD(zzpmVarZza);
                        }
                        zzpqVar.zzb(zzpmVarZza.zzb());
                    }
                });
            } else {
                zzjfVar2 = zzjfVar;
                zzdnVar = zzdnVar2;
            }
            zzdm zzdmVar = new zzdm(0, looperZzn, looper, zzdnVar, new zzdl() { // from class: com.google.android.gms.internal.ads.zzka
                @Override // com.google.android.gms.internal.ads.zzdl
                public final /* synthetic */ void zza(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    this.zza.zzL(((Integer) obj).intValue(), iIntValue);
                }
            });
            this.zzB = zzdmVar;
            zzdmVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzkf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzM();
                }
            });
            new zzbz(zzjfVar2.zza, looperZzn, zzjfVar2.zzi, this.zzw, zzdnVar);
            boolean z2 = (zzjfVar2.zzs == Integer.MAX_VALUE || zzjfVar2.zzt == Integer.MAX_VALUE) ? false : true;
            zzfo zzfoVar = new zzfo(zzjfVar2.zza, looperZzn, zzdnVar);
            this.zzy = zzfoVar;
            zzfoVar.zza(z2);
            this.zzz = new zzfp(zzjfVar2.zza, looperZzn, zzdnVar);
            int i4 = zzm.zza;
            zzbv zzbvVar = zzbv.zza;
            this.zzQ = zzes.zza;
            this.zzD = i3 >= 34 ? new zzkr(this, zzjfVar2.zza, null) : null;
            this.zzE = new HashMap();
            this.zzY = zzil.zza;
            this.zzC = new zzfa(this, this.zzw, zzdnVar, zzjfVar2.zzr, zzjfVar2.zzs, zzjfVar2.zzt, zzjfVar2.zzu);
            zzlfVar.zzg(this.zzI);
            zzlfVar.zzi(this.zzR, false);
            zzaw(1, 3, this.zzR);
            zzaw(2, 4, Integer.valueOf(this.zzP));
            zzaw(2, 5, 0);
            zzaw(1, 9, Boolean.valueOf(this.zzT));
            zzaw(6, 8, this.zzx);
            zzaw(-1, 16, Integer.valueOf(this.zzW));
        } finally {
            this.zze.zza();
        }
    }

    public static /* synthetic */ zzil zzU(zzil zzilVar, List list) {
        zzik zzikVar = new zzik(zzilVar, null);
        HashSet hashSet = new HashSet(list);
        for (String str : zzilVar.zza()) {
            if (!hashSet.contains(str)) {
                zzikVar.zzf(str);
            }
        }
        return zzikVar.zzg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzah, reason: merged with bridge method [inline-methods] */
    public final void zzP(@Nullable zziw zziwVar) {
        zzmd zzmdVar = this.zzaa;
        zzmd zzmdVarZzh = zzmdVar.zzh(zzmdVar.zzb);
        zzmdVarZzh.zzq = zzmdVarZzh.zzs;
        zzmdVarZzh.zzr = 0L;
        zzmd zzmdVarZzao = zzao(zzmdVarZzh, 1);
        if (zziwVar != null) {
            zzmdVarZzao = zzmdVarZzao.zzf(zziwVar);
        }
        this.zzF++;
        this.zzm.zzh();
        zzal(zzmdVarZzao, 0, false, 5, -9223372036854775807L, -1, false);
    }

    private final int zzai(zzmd zzmdVar) {
        zzbf zzbfVar = zzmdVar.zza;
        return zzbfVar.zzg() ? this.zzab : zzbfVar.zzo(zzmdVar.zzb.zza, this.zzp).zzc;
    }

    private final long zzaj(zzmd zzmdVar) {
        zzwk zzwkVar = zzmdVar.zzb;
        if (!zzwkVar.zzb()) {
            return zzfj.zzp(zzak(zzmdVar));
        }
        zzbf zzbfVar = zzmdVar.zza;
        zzbfVar.zzo(zzwkVar.zza, this.zzp);
        long j = zzmdVar.zzc;
        if (j != -9223372036854775807L) {
            return zzfj.zzp(0L) + zzfj.zzp(j);
        }
        long j2 = zzbfVar.zzb(zzai(zzmdVar), this.zza, 0L).zzl;
        return zzfj.zzp(0L);
    }

    private final long zzak(zzmd zzmdVar) {
        zzbf zzbfVar = zzmdVar.zza;
        if (zzbfVar.zzg()) {
            return zzfj.zzq(this.zzac);
        }
        long j = zzmdVar.zzs;
        zzwk zzwkVar = zzmdVar.zzb;
        if (zzwkVar.zzb()) {
            return j;
        }
        zzaq(zzbfVar, zzwkVar, j);
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0296  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:106:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:114:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:116:0x030f  */
    /* JADX WARN: Code duplicated, block: B:118:0x031f  */
    /* JADX WARN: Code duplicated, block: B:121:0x032e  */
    /* JADX WARN: Code duplicated, block: B:124:0x033c  */
    /* JADX WARN: Code duplicated, block: B:129:0x034f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0360  */
    /* JADX WARN: Code duplicated, block: B:135:0x0375  */
    /* JADX WARN: Code duplicated, block: B:138:0x038b  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:147:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:154:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x0403  */
    /* JADX WARN: Code duplicated, block: B:160:0x040e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0420  */
    /* JADX WARN: Code duplicated, block: B:164:0x0424  */
    /* JADX WARN: Code duplicated, block: B:167:0x0431  */
    /* JADX WARN: Code duplicated, block: B:170:0x0441  */
    /* JADX WARN: Code duplicated, block: B:173:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x045e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0464 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0469  */
    /* JADX WARN: Code duplicated, block: B:184:0x0470 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x0477  */
    /* JADX WARN: Code duplicated, block: B:194:0x0483 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x0487  */
    /* JADX WARN: Code duplicated, block: B:199:0x048f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0496  */
    /* JADX WARN: Code duplicated, block: B:208:0x04a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:217:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:220:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 A[LOOP:1: B:51:0x0123->B:53:0x0129, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176  */
    /* JADX WARN: Code duplicated, block: B:63:0x0178  */
    /* JADX WARN: Code duplicated, block: B:66:0x017f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:70:0x0186  */
    /* JADX WARN: Code duplicated, block: B:73:0x018f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Code duplicated, block: B:76:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0200  */
    /* JADX WARN: Code duplicated, block: B:90:0x0208  */
    /* JADX WARN: Code duplicated, block: B:91:0x020b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0213  */
    /* JADX WARN: Code duplicated, block: B:94:0x021a  */
    /* JADX WARN: Code duplicated, block: B:97:0x024a  */
    /* JADX WARN: Code duplicated, block: B:98:0x027b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.gms.internal.ads.zzbf] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v9, types: [com.google.android.gms.internal.ads.zzbf] */
    /* JADX WARN: Type inference failed for: r8v28, types: [com.google.android.gms.internal.ads.zzaw] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void zzal(final zzmd zzmdVar, final int i, boolean z, int i2, long j, int i3, boolean z2) {
        int i4;
        boolean z3;
        Pair pair;
        boolean z4;
        boolean z5;
        int i5;
        Pair pair2;
        boolean zBooleanValue;
        final int iIntValue;
        final zzak zzakVar;
        zzam zzamVarZza;
        List list;
        int i6;
        zzap zzapVar;
        int i7;
        zzbf zzbfVarZzq;
        zzan zzanVarZzw;
        boolean zEquals;
        boolean z6;
        boolean z7;
        boolean z8;
        zziw zziwVar;
        zziw zziwVar2;
        zzaak zzaakVar;
        zzaak zzaakVar2;
        zzax zzaxVar;
        zzf zzfVar;
        zzbf zzbfVarZzq2;
        boolean z9;
        zzbf zzbfVarZzq3;
        ?? r13;
        int iZzi;
        int i8;
        boolean z10;
        ?? Zzq;
        int iZzs;
        ?? r6;
        zzbf zzbfVarZzq4;
        long j2;
        ?? r12;
        zzbf zzbfVarZzq5;
        ?? r9;
        boolean zZzg;
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r5;
        ?? r10;
        ?? r11;
        ?? r14;
        zzax zzaxVarZze;
        zzed zzedVar;
        zzbd zzbdVar;
        int i9;
        int i10;
        Object obj;
        zzak zzakVar2;
        Object obj2;
        long jZzam;
        long jZzam2;
        int iZzs2;
        int iZzr;
        int i11;
        Object obj3;
        zzak zzakVar3;
        Object obj4;
        long jZzp;
        long jZzp2;
        zzwk zzwkVar;
        final int i12 = i2;
        zzmd zzmdVar2 = this.zzaa;
        this.zzaa = zzmdVar;
        ?? r7 = zzmdVar2.zza;
        zzbf zzbfVar = zzmdVar.zza;
        boolean zEquals2 = r7.equals(zzbfVar);
        if (!zzbfVar.zzg() || !r7.zzg()) {
            if (zzbfVar.zzg() != r7.zzg()) {
                pair2 = new Pair(Boolean.TRUE, 3);
            } else {
                zzwk zzwkVar2 = zzmdVar2.zzb;
                Object obj5 = zzwkVar2.zza;
                zzbd zzbdVar2 = this.zzp;
                int i13 = r7.zzo(obj5, zzbdVar2).zzc;
                zzbe zzbeVar = this.zza;
                Object obj6 = r7.zzb(i13, zzbeVar, 0L).zzb;
                zzwk zzwkVar3 = zzmdVar.zzb;
                if (obj6.equals(zzbfVar.zzb(zzbfVar.zzo(zzwkVar3.zza, zzbdVar2).zzc, zzbeVar, 0L).zzb)) {
                    if (!z) {
                        i4 = i12;
                        z3 = false;
                    } else if (i12 != 0) {
                        i4 = i12;
                        z3 = true;
                    } else if (zzwkVar2.zzd < zzwkVar3.zzd) {
                        pair = new Pair(Boolean.TRUE, 0);
                        i12 = 0;
                        z4 = true;
                    } else {
                        z3 = true;
                        i4 = 0;
                    }
                    pair = new Pair(Boolean.FALSE, -1);
                    int i14 = i4;
                    z4 = z3;
                    i12 = i14;
                } else {
                    if (z) {
                        if (i12 == 0) {
                            i12 = 0;
                            z4 = true;
                            i5 = 1;
                        } else {
                            z4 = true;
                            z5 = true;
                        }
                        pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                    } else {
                        z4 = false;
                        z5 = false;
                    }
                    if (z4 && i12 == 1) {
                        z4 = z5;
                        i5 = 2;
                    } else {
                        if (zEquals2) {
                            throw new IllegalStateException();
                        }
                        i5 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (zzbfVar.zzg()) {
                    zzakVar = null;
                } else {
                    zzakVar = zzbfVar.zzb(zzbfVar.zzo(zzmdVar.zzb.zza, this.zzp).zzc, this.zza, 0L).zzd;
                }
                this.zzZ = zzan.zza;
            } else {
                zzakVar = null;
            }
            if (zBooleanValue || !zzmdVar2.zzj.equals(zzmdVar.zzj)) {
                zzamVarZza = this.zzZ.zza();
                list = zzmdVar.zzj;
                for (i6 = 0; i6 < list.size(); i6++) {
                    zzapVar = (zzap) list.get(i6);
                    for (i7 = 0; i7 < zzapVar.zza(); i7++) {
                        zzapVar.zzb(i7).zza(zzamVarZza);
                    }
                }
                this.zzZ = zzamVarZza.zzw();
            }
            zzbfVarZzq = zzq();
            if (zzbfVarZzq.zzg()) {
                zzanVarZzw = this.zzZ;
            } else {
                zzak zzakVar4 = zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzd;
                zzam zzamVarZza2 = this.zzZ.zza();
                zzamVarZza2.zzv(zzakVar4.zzd);
                zzanVarZzw = zzamVarZza2.zzw();
            }
            zEquals = zzanVarZzw.equals(this.zzM);
            this.zzM = zzanVarZzw;
            if (zzmdVar2.zzl != zzmdVar.zzl) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (zzmdVar2.zze != zzmdVar.zze) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z7 || z6) {
                zzau();
            }
            if (zzmdVar2.zzg != zzmdVar.zzg) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (!zEquals2) {
                this.zzn.zzd(0, new zzdy() { // from class: com.google.android.gms.internal.ads.zzki
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj7) {
                        int i15 = zzks.zzd;
                        ((zzaz) obj7).zzb(zzmdVar.zza, i);
                    }
                });
            }
            if (z4) {
                zzbdVar = new zzbd();
                if (r7.zzg()) {
                    i9 = i3;
                    i10 = i9;
                    obj = null;
                    zzakVar2 = null;
                    obj2 = null;
                } else {
                    Object obj7 = zzmdVar2.zzb.zza;
                    r7.zzo(obj7, zzbdVar);
                    int i15 = zzbdVar.zzc;
                    int iZze = r7.zze(obj7);
                    zzbe zzbeVar2 = this.zza;
                    obj = r7.zzb(i15, zzbeVar2, 0L).zzb;
                    zzakVar2 = zzbeVar2.zzd;
                    obj2 = obj7;
                    i9 = i15;
                    i10 = iZze;
                }
                if (i12 == 0) {
                    zzwkVar = zzmdVar2.zzb;
                    if (zzwkVar.zzb()) {
                        jZzam = zzbdVar.zzh(zzwkVar.zzb, zzwkVar.zzc);
                        jZzam2 = zzam(zzmdVar2);
                    } else {
                        if (zzwkVar.zze != -1) {
                            jZzam = zzam(this.zzaa);
                        } else {
                            jZzam = zzbdVar.zzd;
                        }
                        jZzam2 = jZzam;
                    }
                } else if (zzmdVar2.zzb.zzb()) {
                    jZzam = zzmdVar2.zzs;
                    jZzam2 = zzam(zzmdVar2);
                } else {
                    jZzam = zzmdVar2.zzs;
                    jZzam2 = jZzam;
                }
                String str = zzfj.zza;
                zzwk zzwkVar4 = zzmdVar2.zzb;
                final zzba zzbaVar = new zzba(obj, i9, zzakVar2, obj2, i10, zzfj.zzp(jZzam), zzfj.zzp(jZzam2), zzwkVar4.zzb, zzwkVar4.zzc);
                iZzs2 = zzs();
                iZzr = zzr();
                if (this.zzaa.zza.zzg()) {
                    i11 = iZzr;
                    obj3 = null;
                    zzakVar3 = null;
                    obj4 = null;
                } else {
                    zzmd zzmdVar3 = this.zzaa;
                    Object obj8 = zzmdVar3.zzb.zza;
                    zzmdVar3.zza.zzo(obj8, this.zzp);
                    int iZze2 = this.zzaa.zza.zze(obj8);
                    zzbf zzbfVar2 = this.zzaa.zza;
                    zzbe zzbeVar3 = this.zza;
                    i11 = iZze2;
                    obj3 = zzbfVar2.zzb(iZzs2, zzbeVar3, 0L).zzb;
                    zzakVar3 = zzbeVar3.zzd;
                    obj4 = obj8;
                }
                jZzp = zzfj.zzp(j);
                if (this.zzaa.zzb.zzb()) {
                    jZzp2 = zzfj.zzp(zzam(this.zzaa));
                } else {
                    jZzp2 = jZzp;
                }
                zzwk zzwkVar5 = this.zzaa.zzb;
                final zzba zzbaVar2 = new zzba(obj3, iZzs2, zzakVar3, obj4, i11, jZzp, jZzp2, zzwkVar5.zzb, zzwkVar5.zzc);
                this.zzn.zzd(11, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkj
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzo(zzbaVar, zzbaVar2, i12);
                    }
                });
            } else {
                z6 = z6;
                zEquals = zEquals;
                z7 = z7;
                z8 = z8;
            }
            if (zBooleanValue) {
                this.zzn.zzd(1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkk
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzc(zzakVar, iIntValue);
                    }
                });
            }
            zziwVar = zzmdVar2.zzf;
            zziwVar2 = zzmdVar.zzf;
            if (zziwVar != zziwVar2) {
                zzedVar = this.zzn;
                zzedVar.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkl
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzn(zzmdVar.zzf);
                    }
                });
                if (zziwVar2 != null) {
                    zzedVar.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjq
                        @Override // com.google.android.gms.internal.ads.zzdy
                        public final /* synthetic */ void zza(Object obj9) {
                            int i16 = zzks.zzd;
                            ((zzaz) obj9).zzm(zzmdVar.zzf);
                        }
                    });
                }
            }
            zzaakVar = zzmdVar2.zzi;
            zzaakVar2 = zzmdVar.zzi;
            if (zzaakVar != zzaakVar2) {
                this.zzj.zzp(zzaakVar2.zze);
                this.zzn.zzd(2, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjr
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzd(zzmdVar.zzi.zzd);
                    }
                });
            }
            if (!zEquals) {
                final zzan zzanVar = this.zzM;
                this.zzn.zzd(14, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjs
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zze(zzanVar);
                    }
                });
            }
            if (z8) {
                this.zzn.zzd(3, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjt
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzf(zzmdVar.zzg);
                    }
                });
            }
            if (z7 || z6) {
                this.zzn.zzd(-1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzju
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        zzmd zzmdVar4 = zzmdVar;
                        ((zzaz) obj9).zzh(zzmdVar4.zzl, zzmdVar4.zze);
                    }
                });
            }
            if (z7) {
                this.zzn.zzd(4, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjv
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzi(zzmdVar.zze);
                    }
                });
            }
            if (z6 || zzmdVar2.zzm != zzmdVar.zzm) {
                this.zzn.zzd(5, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjw
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        zzmd zzmdVar4 = zzmdVar;
                        ((zzaz) obj9).zzj(zzmdVar4.zzl, zzmdVar4.zzm);
                    }
                });
            }
            if (zzmdVar2.zzn != zzmdVar.zzn) {
                this.zzn.zzd(6, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjx
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzk(zzmdVar.zzn);
                    }
                });
            }
            if (zzmdVar2.zzj() != zzmdVar.zzj()) {
                this.zzn.zzd(7, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjy
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzl(zzmdVar.zzj());
                    }
                });
            }
            if (!zzmdVar2.zzo.equals(zzmdVar.zzo)) {
                this.zzn.zzd(12, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjz
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        int i16 = zzks.zzd;
                        ((zzaz) obj9).zzp(zzmdVar.zzo);
                    }
                });
            }
            zzaxVar = this.zzL;
            zzbb zzbbVar = this.zzg;
            zzax zzaxVar2 = this.zzc;
            String str2 = zzfj.zza;
            boolean zZzx = zzbbVar.zzx();
            zzfVar = (zzf) zzbbVar;
            zzbfVarZzq2 = zzfVar.zzq();
            if (zzbfVarZzq2.zzg() && zzbfVarZzq2.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzh) {
                z9 = true;
            } else {
                z9 = false;
            }
            zzbfVarZzq3 = zzfVar.zzq();
            if (zzbfVarZzq3.zzg()) {
                i8 = -1;
                r13 = 0;
                z10 = false;
            } else {
                int iZzs3 = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                r13 = 0;
                r13 = 0;
                iZzi = zzbfVarZzq3.zzi(iZzs3, 0, false);
                i8 = -1;
                if (iZzi != -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            Zzq = zzfVar.zzq();
            if (Zzq.zzg()) {
                r6 = r13;
            } else {
                iZzs = zzfVar.zzs();
                zzfVar.zzl();
                zzfVar.zzm();
                if (Zzq.zzh(iZzs, r13, r13) != i8) {
                    r6 = 1;
                } else {
                    r6 = r13;
                }
            }
            zzbfVarZzq4 = zzfVar.zzq();
            if (!zzbfVarZzq4.zzg()) {
                j2 = 0;
                if (zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb()) {
                    r12 = 1;
                }
                zzbfVarZzq5 = zzfVar.zzq();
                if (zzbfVarZzq5.zzg() && zzbfVarZzq5.zzb(zzfVar.zzs(), zzfVar.zza, j2).zzi) {
                    r9 = 1;
                } else {
                    r9 = r13;
                }
                zZzg = zzbbVar.zzq().zzg();
                ?? zzawVar = new zzaw();
                zzawVar.zzd(zzaxVar2);
                boolean z11 = !zZzx;
                zzawVar.zzb(4, z11);
                if (z9 || zZzx) {
                    r2 = r13;
                } else {
                    r2 = 1;
                }
                zzawVar.zzb(5, r2);
                if (z10 || zZzx) {
                    r3 = r13;
                } else {
                    r3 = 1;
                }
                zzawVar.zzb(6, r3);
                if (!zZzg || (!(z10 || r12 == 0 || z9) || zZzx)) {
                    r4 = r13;
                } else {
                    r4 = 1;
                }
                zzawVar.zzb(7, r4);
                if (r6 != 0 || zZzx) {
                    r5 = r13;
                } else {
                    r5 = 1;
                }
                zzawVar.zzb(8, r5);
                if (!zZzg || ((r6 == 0 && (r12 == 0 || r9 == 0)) || zZzx)) {
                    r10 = r13;
                } else {
                    r10 = 1;
                }
                zzawVar.zzb(9, r10);
                zzawVar.zzb(10, z11);
                if (z9 || zZzx) {
                    r11 = r13;
                } else {
                    r11 = 1;
                }
                zzawVar.zzb(11, r11);
                if (z9 || zZzx) {
                    r14 = r13;
                } else {
                    r14 = 1;
                }
                zzawVar.zzb(12, r14);
                zzaxVarZze = zzawVar.zze();
                this.zzL = zzaxVarZze;
                if (!zzaxVarZze.equals(zzaxVar)) {
                    this.zzn.zzd(13, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkb
                        @Override // com.google.android.gms.internal.ads.zzdy
                        public final /* synthetic */ void zza(Object obj9) {
                            this.zza.zzN((zzaz) obj9);
                        }
                    });
                }
                this.zzn.zze();
            }
            j2 = 0;
            r12 = r13;
            zzbfVarZzq5 = zzfVar.zzq();
            if (zzbfVarZzq5.zzg()) {
                r9 = r13;
            } else {
                r9 = r13;
            }
            zZzg = zzbbVar.zzq().zzg();
            ?? zzawVar2 = new zzaw();
            zzawVar2.zzd(zzaxVar2);
            boolean z12 = !zZzx;
            zzawVar2.zzb(4, z12);
            if (z9) {
                r2 = r13;
            } else {
                r2 = r13;
            }
            zzawVar2.zzb(5, r2);
            if (z10) {
                r3 = r13;
            } else {
                r3 = r13;
            }
            zzawVar2.zzb(6, r3);
            if (zZzg) {
                r4 = r13;
            } else {
                r4 = r13;
            }
            zzawVar2.zzb(7, r4);
            if (r6 != 0) {
                r5 = r13;
            } else {
                r5 = r13;
            }
            zzawVar2.zzb(8, r5);
            if (zZzg) {
                r10 = r13;
            } else {
                r10 = r13;
            }
            zzawVar2.zzb(9, r10);
            zzawVar2.zzb(10, z12);
            if (z9) {
                r11 = r13;
            } else {
                r11 = r13;
            }
            zzawVar2.zzb(11, r11);
            if (z9) {
                r14 = r13;
            } else {
                r14 = r13;
            }
            zzawVar2.zzb(12, r14);
            zzaxVarZze = zzawVar2.zze();
            this.zzL = zzaxVarZze;
            if (!zzaxVarZze.equals(zzaxVar)) {
                this.zzn.zzd(13, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkb
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj9) {
                        this.zza.zzN((zzaz) obj9);
                    }
                });
            }
            this.zzn.zze();
        }
        pair2 = new Pair(Boolean.FALSE, -1);
        pair = pair2;
        z4 = z;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (zzbfVar.zzg()) {
                zzakVar = zzbfVar.zzb(zzbfVar.zzo(zzmdVar.zzb.zza, this.zzp).zzc, this.zza, 0L).zzd;
            } else {
                zzakVar = null;
            }
            this.zzZ = zzan.zza;
        } else {
            zzakVar = null;
        }
        if (zBooleanValue) {
            zzamVarZza = this.zzZ.zza();
            list = zzmdVar.zzj;
            while (i6 < list.size()) {
                zzapVar = (zzap) list.get(i6);
                while (i7 < zzapVar.zza()) {
                    zzapVar.zzb(i7).zza(zzamVarZza);
                }
            }
            this.zzZ = zzamVarZza.zzw();
        } else {
            zzamVarZza = this.zzZ.zza();
            list = zzmdVar.zzj;
            while (i6 < list.size()) {
                zzapVar = (zzap) list.get(i6);
                while (i7 < zzapVar.zza()) {
                    zzapVar.zzb(i7).zza(zzamVarZza);
                }
            }
            this.zzZ = zzamVarZza.zzw();
        }
        zzbfVarZzq = zzq();
        if (zzbfVarZzq.zzg()) {
            zzanVarZzw = this.zzZ;
        } else {
            zzak zzakVar5 = zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzd;
            zzam zzamVarZza3 = this.zzZ.zza();
            zzamVarZza3.zzv(zzakVar5.zzd);
            zzanVarZzw = zzamVarZza3.zzw();
        }
        zEquals = zzanVarZzw.equals(this.zzM);
        this.zzM = zzanVarZzw;
        if (zzmdVar2.zzl != zzmdVar.zzl) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (zzmdVar2.zze != zzmdVar.zze) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            zzau();
        } else {
            zzau();
        }
        if (zzmdVar2.zzg != zzmdVar.zzg) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!zEquals2) {
            this.zzn.zzd(0, new zzdy() { // from class: com.google.android.gms.internal.ads.zzki
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj9) {
                    int i16 = zzks.zzd;
                    ((zzaz) obj9).zzb(zzmdVar.zza, i);
                }
            });
        }
        if (z4) {
            zzbdVar = new zzbd();
            if (r7.zzg()) {
                Object obj9 = zzmdVar2.zzb.zza;
                r7.zzo(obj9, zzbdVar);
                int i16 = zzbdVar.zzc;
                int iZze3 = r7.zze(obj9);
                zzbe zzbeVar4 = this.zza;
                obj = r7.zzb(i16, zzbeVar4, 0L).zzb;
                zzakVar2 = zzbeVar4.zzd;
                obj2 = obj9;
                i9 = i16;
                i10 = iZze3;
            } else {
                i9 = i3;
                i10 = i9;
                obj = null;
                zzakVar2 = null;
                obj2 = null;
            }
            if (i12 == 0) {
                zzwkVar = zzmdVar2.zzb;
                if (zzwkVar.zzb()) {
                    jZzam = zzbdVar.zzh(zzwkVar.zzb, zzwkVar.zzc);
                    jZzam2 = zzam(zzmdVar2);
                } else {
                    if (zzwkVar.zze != -1) {
                        jZzam = zzam(this.zzaa);
                    } else {
                        jZzam = zzbdVar.zzd;
                    }
                    jZzam2 = jZzam;
                }
            } else if (zzmdVar2.zzb.zzb()) {
                jZzam = zzmdVar2.zzs;
                jZzam2 = zzam(zzmdVar2);
            } else {
                jZzam = zzmdVar2.zzs;
                jZzam2 = jZzam;
            }
            String str3 = zzfj.zza;
            zzwk zzwkVar6 = zzmdVar2.zzb;
            final zzba zzbaVar3 = new zzba(obj, i9, zzakVar2, obj2, i10, zzfj.zzp(jZzam), zzfj.zzp(jZzam2), zzwkVar6.zzb, zzwkVar6.zzc);
            iZzs2 = zzs();
            iZzr = zzr();
            if (this.zzaa.zza.zzg()) {
                zzmd zzmdVar4 = this.zzaa;
                Object obj10 = zzmdVar4.zzb.zza;
                zzmdVar4.zza.zzo(obj10, this.zzp);
                int iZze4 = this.zzaa.zza.zze(obj10);
                zzbf zzbfVar3 = this.zzaa.zza;
                zzbe zzbeVar5 = this.zza;
                i11 = iZze4;
                obj3 = zzbfVar3.zzb(iZzs2, zzbeVar5, 0L).zzb;
                zzakVar3 = zzbeVar5.zzd;
                obj4 = obj10;
            } else {
                i11 = iZzr;
                obj3 = null;
                zzakVar3 = null;
                obj4 = null;
            }
            jZzp = zzfj.zzp(j);
            if (this.zzaa.zzb.zzb()) {
                jZzp2 = zzfj.zzp(zzam(this.zzaa));
            } else {
                jZzp2 = jZzp;
            }
            zzwk zzwkVar7 = this.zzaa.zzb;
            final zzba zzbaVar4 = new zzba(obj3, iZzs2, zzakVar3, obj4, i11, jZzp, jZzp2, zzwkVar7.zzb, zzwkVar7.zzc);
            this.zzn.zzd(11, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkj
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzo(zzbaVar3, zzbaVar4, i12);
                }
            });
        } else {
            z6 = z6;
            zEquals = zEquals;
            z7 = z7;
            z8 = z8;
        }
        if (zBooleanValue) {
            this.zzn.zzd(1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkk
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzc(zzakVar, iIntValue);
                }
            });
        }
        zziwVar = zzmdVar2.zzf;
        zziwVar2 = zzmdVar.zzf;
        if (zziwVar != zziwVar2) {
            zzedVar = this.zzn;
            zzedVar.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkl
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzn(zzmdVar.zzf);
                }
            });
            if (zziwVar2 != null) {
                zzedVar.zzd(10, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjq
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj11) {
                        int i17 = zzks.zzd;
                        ((zzaz) obj11).zzm(zzmdVar.zzf);
                    }
                });
            }
        }
        zzaakVar = zzmdVar2.zzi;
        zzaakVar2 = zzmdVar.zzi;
        if (zzaakVar != zzaakVar2) {
            this.zzj.zzp(zzaakVar2.zze);
            this.zzn.zzd(2, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjr
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzd(zzmdVar.zzi.zzd);
                }
            });
        }
        if (!zEquals) {
            final zzan zzanVar2 = this.zzM;
            this.zzn.zzd(14, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjs
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zze(zzanVar2);
                }
            });
        }
        if (z8) {
            this.zzn.zzd(3, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjt
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzf(zzmdVar.zzg);
                }
            });
        }
        if (z7) {
            this.zzn.zzd(-1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzju
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    zzmd zzmdVar5 = zzmdVar;
                    ((zzaz) obj11).zzh(zzmdVar5.zzl, zzmdVar5.zze);
                }
            });
        } else {
            this.zzn.zzd(-1, new zzdy() { // from class: com.google.android.gms.internal.ads.zzju
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    zzmd zzmdVar5 = zzmdVar;
                    ((zzaz) obj11).zzh(zzmdVar5.zzl, zzmdVar5.zze);
                }
            });
        }
        if (z7) {
            this.zzn.zzd(4, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjv
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzi(zzmdVar.zze);
                }
            });
        }
        if (z6) {
            this.zzn.zzd(5, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjw
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    zzmd zzmdVar5 = zzmdVar;
                    ((zzaz) obj11).zzj(zzmdVar5.zzl, zzmdVar5.zzm);
                }
            });
        } else {
            this.zzn.zzd(5, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjw
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    zzmd zzmdVar5 = zzmdVar;
                    ((zzaz) obj11).zzj(zzmdVar5.zzl, zzmdVar5.zzm);
                }
            });
        }
        if (zzmdVar2.zzn != zzmdVar.zzn) {
            this.zzn.zzd(6, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjx
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzk(zzmdVar.zzn);
                }
            });
        }
        if (zzmdVar2.zzj() != zzmdVar.zzj()) {
            this.zzn.zzd(7, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjy
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzl(zzmdVar.zzj());
                }
            });
        }
        if (!zzmdVar2.zzo.equals(zzmdVar.zzo)) {
            this.zzn.zzd(12, new zzdy() { // from class: com.google.android.gms.internal.ads.zzjz
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    int i17 = zzks.zzd;
                    ((zzaz) obj11).zzp(zzmdVar.zzo);
                }
            });
        }
        zzaxVar = this.zzL;
        zzbb zzbbVar2 = this.zzg;
        zzax zzaxVar3 = this.zzc;
        String str4 = zzfj.zza;
        boolean zZzx2 = zzbbVar2.zzx();
        zzfVar = (zzf) zzbbVar2;
        zzbfVarZzq2 = zzfVar.zzq();
        if (zzbfVarZzq2.zzg()) {
            z9 = false;
        } else {
            z9 = false;
        }
        zzbfVarZzq3 = zzfVar.zzq();
        if (zzbfVarZzq3.zzg()) {
            i8 = -1;
            r13 = 0;
            z10 = false;
        } else {
            int iZzs4 = zzfVar.zzs();
            zzfVar.zzl();
            zzfVar.zzm();
            r13 = 0;
            r13 = 0;
            iZzi = zzbfVarZzq3.zzi(iZzs4, 0, false);
            i8 = -1;
            if (iZzi != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        Zzq = zzfVar.zzq();
        if (Zzq.zzg()) {
            r6 = r13;
        } else {
            iZzs = zzfVar.zzs();
            zzfVar.zzl();
            zzfVar.zzm();
            if (Zzq.zzh(iZzs, r13, r13) != i8) {
                r6 = 1;
            } else {
                r6 = r13;
            }
        }
        zzbfVarZzq4 = zzfVar.zzq();
        if (!zzbfVarZzq4.zzg()) {
            j2 = 0;
            if (zzbfVarZzq4.zzb(zzfVar.zzs(), zzfVar.zza, 0L).zzb()) {
                r12 = 1;
            }
            zzbfVarZzq5 = zzfVar.zzq();
            if (zzbfVarZzq5.zzg()) {
                r9 = r13;
            } else {
                r9 = r13;
            }
            zZzg = zzbbVar2.zzq().zzg();
            ?? zzawVar3 = new zzaw();
            zzawVar3.zzd(zzaxVar3);
            boolean z13 = !zZzx2;
            zzawVar3.zzb(4, z13);
            if (z9) {
                r2 = r13;
            } else {
                r2 = r13;
            }
            zzawVar3.zzb(5, r2);
            if (z10) {
                r3 = r13;
            } else {
                r3 = r13;
            }
            zzawVar3.zzb(6, r3);
            if (zZzg) {
                r4 = r13;
            } else {
                r4 = r13;
            }
            zzawVar3.zzb(7, r4);
            if (r6 != 0) {
                r5 = r13;
            } else {
                r5 = r13;
            }
            zzawVar3.zzb(8, r5);
            if (zZzg) {
                r10 = r13;
            } else {
                r10 = r13;
            }
            zzawVar3.zzb(9, r10);
            zzawVar3.zzb(10, z13);
            if (z9) {
                r11 = r13;
            } else {
                r11 = r13;
            }
            zzawVar3.zzb(11, r11);
            if (z9) {
                r14 = r13;
            } else {
                r14 = r13;
            }
            zzawVar3.zzb(12, r14);
            zzaxVarZze = zzawVar3.zze();
            this.zzL = zzaxVarZze;
            if (!zzaxVarZze.equals(zzaxVar)) {
                this.zzn.zzd(13, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkb
                    @Override // com.google.android.gms.internal.ads.zzdy
                    public final /* synthetic */ void zza(Object obj11) {
                        this.zza.zzN((zzaz) obj11);
                    }
                });
            }
            this.zzn.zze();
        }
        j2 = 0;
        r12 = r13;
        zzbfVarZzq5 = zzfVar.zzq();
        if (zzbfVarZzq5.zzg()) {
            r9 = r13;
        } else {
            r9 = r13;
        }
        zZzg = zzbbVar2.zzq().zzg();
        ?? zzawVar4 = new zzaw();
        zzawVar4.zzd(zzaxVar3);
        boolean z14 = !zZzx2;
        zzawVar4.zzb(4, z14);
        if (z9) {
            r2 = r13;
        } else {
            r2 = r13;
        }
        zzawVar4.zzb(5, r2);
        if (z10) {
            r3 = r13;
        } else {
            r3 = r13;
        }
        zzawVar4.zzb(6, r3);
        if (zZzg) {
            r4 = r13;
        } else {
            r4 = r13;
        }
        zzawVar4.zzb(7, r4);
        if (r6 != 0) {
            r5 = r13;
        } else {
            r5 = r13;
        }
        zzawVar4.zzb(8, r5);
        if (zZzg) {
            r10 = r13;
        } else {
            r10 = r13;
        }
        zzawVar4.zzb(9, r10);
        zzawVar4.zzb(10, z14);
        if (z9) {
            r11 = r13;
        } else {
            r11 = r13;
        }
        zzawVar4.zzb(11, r11);
        if (z9) {
            r14 = r13;
        } else {
            r14 = r13;
        }
        zzawVar4.zzb(12, r14);
        zzaxVarZze = zzawVar4.zze();
        this.zzL = zzaxVarZze;
        if (!zzaxVarZze.equals(zzaxVar)) {
            this.zzn.zzd(13, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkb
                @Override // com.google.android.gms.internal.ads.zzdy
                public final /* synthetic */ void zza(Object obj11) {
                    this.zza.zzN((zzaz) obj11);
                }
            });
        }
        this.zzn.zze();
    }

    private static long zzam(zzmd zzmdVar) {
        zzbe zzbeVar = new zzbe();
        zzbd zzbdVar = new zzbd();
        zzbf zzbfVar = zzmdVar.zza;
        zzbfVar.zzo(zzmdVar.zzb.zza, zzbdVar);
        long j = zzmdVar.zzc;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = zzbfVar.zzb(zzbdVar.zzc, zzbeVar, 0L).zzl;
        return 0L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    private final zzmd zzan(zzmd zzmdVar, zzbf zzbfVar, @Nullable Pair pair) {
        zzwk zzwkVar;
        zzgrc.zza(zzbfVar.zzg() || pair != null);
        zzbf zzbfVar2 = zzmdVar.zza;
        long jZzaj = zzaj(zzmdVar);
        zzmd zzmdVarZzd = zzmdVar.zzd(zzbfVar);
        if (zzbfVar.zzg()) {
            zzwk zzwkVarZzb = zzmd.zzb();
            long jZzq = zzfj.zzq(this.zzac);
            zzmd zzmdVarZzh = zzmdVarZzd.zzc(zzwkVarZzb, jZzq, jZzq, jZzq, 0L, zzyn.zza, this.zzb, zzguf.zzi()).zzh(zzwkVarZzb);
            zzmdVarZzh.zzq = zzmdVarZzh.zzs;
            return zzmdVarZzh;
        }
        zzwk zzwkVar2 = zzmdVarZzd.zzb;
        Object obj = zzwkVar2.zza;
        String str = zzfj.zza;
        boolean zEquals = obj.equals(pair.first);
        zzwk zzwkVar3 = !zEquals ? new zzwk(pair.first, -1L) : zzwkVar2;
        long jLongValue = ((Long) pair.second).longValue();
        long jZzq2 = zzfj.zzq(jZzaj);
        if (zzbfVar2.zzg()) {
            zzwkVar = zzwkVar3;
        } else {
            zzbd zzbdVar = this.zzp;
            zzbfVar2.zzo(obj, zzbdVar);
            if (zEquals && jZzq2 - jLongValue == 1) {
                zzbd zzbdVarZzo = zzbfVar2.zzo(obj, zzbdVar);
                zzwkVar = zzwkVar3;
                if (jZzq2 == zzbdVarZzo.zzd) {
                    jZzq2--;
                }
            } else {
                zzwkVar = zzwkVar3;
            }
        }
        if (!zEquals || jLongValue < jZzq2) {
            zzgrc.zzi(!zzwkVar.zzb());
            zzmd zzmdVarZzh2 = zzmdVarZzd.zzc(zzwkVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? zzyn.zza : zzmdVarZzd.zzh, !zEquals ? this.zzb : zzmdVarZzd.zzi, !zEquals ? zzguf.zzi() : zzmdVarZzd.zzj).zzh(zzwkVar);
            zzmdVarZzh2.zzq = jLongValue;
            return zzmdVarZzh2;
        }
        if (jLongValue != jZzq2) {
            zzgrc.zzi(!zzwkVar.zzb());
            long jMax = Math.max(0L, zzmdVarZzd.zzr - (jLongValue - jZzq2));
            long j = zzmdVarZzd.zzq;
            if (zzmdVarZzd.zzk.equals(zzwkVar2)) {
                j = jLongValue + jMax;
            }
            zzmd zzmdVarZzc = zzmdVarZzd.zzc(zzwkVar, jLongValue, jLongValue, jLongValue, jMax, zzmdVarZzd.zzh, zzmdVarZzd.zzi, zzmdVarZzd.zzj);
            zzmdVarZzc.zzq = j;
            return zzmdVarZzc;
        }
        int iZze = zzbfVar.zze(zzmdVarZzd.zzk.zza);
        if (iZze != -1) {
            zzbd zzbdVar2 = this.zzp;
            if (zzbfVar.zzd(iZze, zzbdVar2, false).zzc == zzbfVar.zzo(zzwkVar.zza, zzbdVar2).zzc) {
                return zzmdVarZzd;
            }
        }
        Object obj2 = zzwkVar.zza;
        zzbd zzbdVar3 = this.zzp;
        zzbfVar.zzo(obj2, zzbdVar3);
        long jZzh = zzwkVar.zzb() ? zzbdVar3.zzh(zzwkVar.zzb, zzwkVar.zzc) : zzbdVar3.zzd;
        zzmd zzmdVarZzh3 = zzmdVarZzd.zzc(zzwkVar, zzmdVarZzd.zzs, zzmdVarZzd.zzs, zzmdVarZzd.zzd, jZzh - zzmdVarZzd.zzs, zzmdVarZzd.zzh, zzmdVarZzd.zzi, zzmdVarZzd.zzj).zzh(zzwkVar);
        zzmdVarZzh3.zzq = jZzh;
        return zzmdVarZzh3;
    }

    private static zzmd zzao(zzmd zzmdVar, int i) {
        zzmd zzmdVarZze = zzmdVar.zze(i);
        return (i == 1 || i == 4) ? zzmdVarZze.zzg(false) : zzmdVarZze;
    }

    @Nullable
    private final Pair zzap(zzbf zzbfVar, int i, long j) {
        if (zzbfVar.zzg()) {
            this.zzab = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.zzac = j;
            return null;
        }
        if (i == -1 || i >= zzbfVar.zza()) {
            i = zzbfVar.zzk(false);
            long j2 = zzbfVar.zzb(i, this.zza, 0L).zzl;
            j = zzfj.zzp(0L);
        }
        return zzbfVar.zzm(this.zza, this.zzp, i, zzfj.zzq(j));
    }

    private final long zzaq(zzbf zzbfVar, zzwk zzwkVar, long j) {
        zzbfVar.zzo(zzwkVar.zza, this.zzp);
        return j;
    }

    private final zzmh zzar(zzmg zzmgVar) {
        int iZzai = zzai(this.zzaa);
        zzbf zzbfVar = this.zzaa.zza;
        if (iZzai == -1) {
            iZzai = 0;
        }
        zzdn zzdnVar = this.zzv;
        zzlf zzlfVar = this.zzm;
        return new zzmh(zzlfVar, zzmgVar, zzbfVar, iZzai, zzdnVar, zzlfVar.zzn());
    }

    private final void zzas(@Nullable Object obj) {
        Object obj2 = this.zzN;
        boolean z = false;
        if (obj2 != null && obj2 != obj) {
            z = true;
        }
        boolean zZzl = this.zzm.zzl(obj, z ? this.zzA : -9223372036854775807L);
        if (z) {
            Object obj3 = this.zzN;
            Surface surface = this.zzO;
            if (obj3 == surface) {
                surface.release();
                this.zzO = null;
            }
        }
        this.zzN = obj;
        if (zZzl) {
            return;
        }
        zzP(zziw.zzc(new zzlg(3), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzat, reason: merged with bridge method [inline-methods] */
    public final void zzS(final int i, final int i2) {
        if (i == this.zzQ.zza() && i2 == this.zzQ.zzb()) {
            return;
        }
        this.zzQ = new zzes(i, i2);
        zzed zzedVar = this.zzn;
        zzedVar.zzd(24, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkc
            @Override // com.google.android.gms.internal.ads.zzdy
            public final /* synthetic */ void zza(Object obj) {
                int i3 = zzks.zzd;
                ((zzaz) obj).zzu(i, i2);
            }
        });
        zzedVar.zze();
        zzaw(2, 14, new zzes(i, i2));
    }

    private final void zzau() {
        int iZzh = zzh();
        if (iZzh != 2 && iZzh != 3) {
            this.zzy.zzb(false);
            this.zzz.zza(false);
        } else {
            zzav();
            boolean z = this.zzaa.zzp;
            this.zzy.zzb(zzk());
            this.zzz.zza(zzk());
        }
    }

    private final void zzav() {
        this.zze.zzd();
        Looper looper = this.zzt;
        if (Thread.currentThread() != looper.getThread()) {
            Object[] objArr = {Thread.currentThread().getName(), looper.getThread().getName()};
            String str = zzfj.zza;
            String str2 = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", objArr);
            if (this.zzU) {
                throw new IllegalStateException(str2);
            }
            zzee.zzd("ExoPlayerImpl", str2, this.zzV ? null : new IllegalStateException());
            this.zzV = true;
        }
    }

    private final void zzaw(int i, int i2, @Nullable Object obj) {
        zzml[] zzmlVarArr = this.zzh;
        int length = zzmlVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzml zzmlVar = zzmlVarArr[i3];
            if (i == -1 || zzmlVar.zza() == i) {
                zzmh zzmhVarZzar = zzar(zzmlVar);
                zzmhVarZzar.zzb(i2);
                zzmhVarZzar.zzd(obj);
                zzmhVarZzar.zzg();
            }
        }
        zzml[] zzmlVarArr2 = this.zzi;
        int length2 = zzmlVarArr2.length;
        for (int i4 = 0; i4 < 2; i4++) {
            zzml zzmlVar2 = zzmlVarArr2[i4];
            if (zzmlVar2 != null && (i == -1 || zzmlVar2.zza() == i)) {
                zzmh zzmhVarZzar2 = zzar(zzmlVar2);
                zzmhVarZzar2.zzb(i2);
                zzmhVarZzar2.zzd(obj);
                zzmhVarZzar2.zzg();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzA() {
        zzav();
        return zzaj(this.zzaa);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzB(float f) {
        zzav();
        String str = zzfj.zza;
        final float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.zzS == fMax) {
            return;
        }
        this.zzS = fMax;
        this.zzm.zzj(fMax);
        zzed zzedVar = this.zzn;
        zzedVar.zzd(22, new zzdy() { // from class: com.google.android.gms.internal.ads.zzkh
            @Override // com.google.android.gms.internal.ads.zzdy
            public final /* synthetic */ void zza(Object obj) {
                int i = zzks.zzd;
                ((zzaz) obj).zzr(fMax);
            }
        });
        zzedVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzC(@Nullable Surface surface) {
        zzav();
        zzas(surface);
        int i = surface == null ? 0 : -1;
        zzS(i, i);
    }

    @Override // com.google.android.gms.internal.ads.zzjh
    public final void zzD(zzna zznaVar) {
        this.zzs.zzv(zznaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjh
    public final void zzE(zzna zznaVar) {
        zzav();
        this.zzs.zzw(zznaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzjh
    public final int zzF() {
        zzav();
        int length = this.zzh.length;
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    @Override // com.google.android.gms.internal.ads.zzjh
    public final void zzG(zzwm zzwmVar) {
        zzav();
        List listSingletonList = Collections.singletonList(zzwmVar);
        zzav();
        zzav();
        zzai(this.zzaa);
        zzu();
        this.zzF++;
        List list = this.zzq;
        list.clear();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listSingletonList.size(); i++) {
            zzlz zzlzVar = new zzlz((zzwm) listSingletonList.get(i), this.zzr);
            arrayList.add(zzlzVar);
            list.add(i, new zzko(zzlzVar.zzb, zzlzVar.zza));
        }
        this.zzad = this.zzad.zzg().zzf(0, arrayList.size());
        zzmj zzmjVar = new zzmj(list, this.zzad);
        if (!zzmjVar.zzg() && zzmjVar.zza() < 0) {
            throw new zzw(zzmjVar, -1, -9223372036854775807L);
        }
        int iZzk = zzmjVar.zzk(false);
        zzmd zzmdVarZzan = zzan(this.zzaa, zzmjVar, zzap(zzmjVar, iZzk, -9223372036854775807L));
        int i2 = zzmdVarZzan.zze;
        if (i2 == 1) {
            i2 = 1;
        } else if (zzmjVar.zzg()) {
            i2 = 4;
        } else if (iZzk != -1) {
            if (iZzk >= zzmjVar.zza()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
        }
        zzmd zzmdVarZzao = zzao(zzmdVarZzan, i2);
        this.zzm.zzy(arrayList, iZzk, zzfj.zzq(-9223372036854775807L), this.zzad);
        zzal(zzmdVarZzao, 0, (this.zzaa.zzb.zza.equals(zzmdVarZzao.zzb.zza) || this.zzaa.zza.zzg()) ? false : true, 4, zzak(zzmdVarZzao), -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzjh
    public final void zzH() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = zzfj.zza;
        String strZza = zzal.zza();
        int length = String.valueOf(hexString).length();
        StringBuilder sb = new StringBuilder(length + 40 + String.valueOf(str).length() + 3 + String.valueOf(strZza).length() + 1);
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [AndroidXMedia3/1.9.0-beta01] [");
        sb.append(str);
        sb.append("] [");
        sb.append(strZza);
        sb.append("]");
        zzee.zzb("ExoPlayerImpl", sb.toString());
        zzav();
        this.zzy.zzb(false);
        this.zzz.zza(false);
        zzkr zzkrVar = this.zzD;
        if (zzkrVar != null && Build.VERSION.SDK_INT >= 34) {
            zzkrVar.zza();
        }
        this.zzC.zza();
        if (!this.zzm.zzm()) {
            zzed zzedVar = this.zzn;
            zzedVar.zzd(10, zzkg.zza);
            zzedVar.zze();
        }
        this.zzn.zzf();
        this.zzk.zzm(null);
        zzaas zzaasVar = this.zzu;
        zzmx zzmxVar = this.zzs;
        zzaasVar.zzg(zzmxVar);
        zzmd zzmdVar = this.zzaa;
        boolean z = zzmdVar.zzp;
        zzmd zzmdVarZzao = zzao(zzmdVar, 1);
        this.zzaa = zzmdVarZzao;
        zzmd zzmdVarZzh = zzmdVarZzao.zzh(zzmdVarZzao.zzb);
        this.zzaa = zzmdVarZzh;
        zzmdVarZzh.zzq = zzmdVarZzh.zzs;
        this.zzaa.zzr = 0L;
        zzmxVar.zzy();
        Surface surface = this.zzO;
        if (surface != null) {
            surface.release();
            this.zzO = null;
        }
        int i = zzcz.zza;
        this.zzX = true;
    }

    @Nullable
    public final zziw zzI() {
        zzav();
        return this.zzaa.zzf;
    }

    public final /* synthetic */ void zzJ(zzaz zzazVar, zzs zzsVar) {
        zzazVar.zza(this.zzg, new zzay(zzsVar));
    }

    public final /* synthetic */ void zzK(final zzlc zzlcVar) {
        this.zzk.zzn(new Runnable() { // from class: com.google.android.gms.internal.ads.zzke
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzO(zzlcVar);
            }
        });
    }

    public final /* synthetic */ void zzL(int i, final int i2) {
        zzav();
        Integer numValueOf = Integer.valueOf(i2);
        zzaw(1, 10, numValueOf);
        zzaw(2, 10, numValueOf);
        zzdy zzdyVar = new zzdy() { // from class: com.google.android.gms.internal.ads.zzkd
            @Override // com.google.android.gms.internal.ads.zzdy
            public final /* synthetic */ void zza(Object obj) {
                int i3 = zzks.zzd;
                ((zzaz) obj).zzq(i2);
            }
        };
        zzed zzedVar = this.zzn;
        zzedVar.zzd(21, zzdyVar);
        zzedVar.zze();
    }

    public final /* synthetic */ void zzM() {
        String str = zzfj.zza;
        int iGenerateAudioSessionId = zzcj.zza(this.zzf).generateAudioSessionId();
        if (iGenerateAudioSessionId == -1) {
            iGenerateAudioSessionId = 0;
        }
        this.zzB.zzb(Integer.valueOf(iGenerateAudioSessionId));
    }

    public final /* synthetic */ void zzN(zzaz zzazVar) {
        zzazVar.zzg(this.zzL);
    }

    public final /* synthetic */ void zzO(zzlc zzlcVar) {
        int i;
        long j;
        int i2 = this.zzF - zzlcVar.zzb;
        this.zzF = i2;
        boolean z = true;
        if (zzlcVar.zzc) {
            this.zzG = zzlcVar.zzd;
            this.zzH = true;
        }
        if (i2 == 0) {
            zzbf zzbfVar = zzlcVar.zza.zza;
            if (!this.zzaa.zza.zzg() && zzbfVar.zzg()) {
                this.zzab = -1;
                this.zzac = 0L;
            }
            if (!zzbfVar.zzg()) {
                List listZzw = ((zzmj) zzbfVar).zzw();
                int size = listZzw.size();
                List list = this.zzq;
                zzgrc.zzi(size == list.size());
                for (int i3 = 0; i3 < listZzw.size(); i3++) {
                    ((zzko) list.get(i3)).zzc((zzbf) listZzw.get(i3));
                }
            }
            long j2 = -9223372036854775807L;
            if (this.zzH) {
                boolean z2 = zzlcVar.zza.zza.zzg() && this.zzaa.zza.zzg();
                boolean zEquals = zzlcVar.zza.zzb.equals(this.zzaa.zzb);
                long j3 = zzlcVar.zza.zzd;
                long j4 = this.zzaa.zzs;
                if (z2 || (zEquals && j3 == j4)) {
                    z = false;
                }
                if (z) {
                    int iZzs = zzs();
                    if (zzbfVar.zzg() || zzlcVar.zza.zzb.zzb()) {
                        j = zzlcVar.zza.zzd;
                    } else {
                        zzmd zzmdVar = zzlcVar.zza;
                        zzwk zzwkVar = zzmdVar.zzb;
                        j = zzmdVar.zzd;
                        zzaq(zzbfVar, zzwkVar, j);
                    }
                    j2 = j;
                    i = iZzs;
                } else {
                    i = -1;
                }
            } else {
                i = -1;
                z = false;
            }
            this.zzH = false;
            zzal(zzlcVar.zza, 1, z, this.zzG, j2, i, false);
        }
    }

    public final /* synthetic */ void zzQ(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzas(surface);
        this.zzO = surface;
    }

    public final /* synthetic */ void zzR(Object obj) {
        zzas(null);
    }

    public final /* synthetic */ void zzT(int i, int i2, Object obj) {
        zzaw(1, 19, obj);
    }

    public final /* synthetic */ zzed zzV() {
        return this.zzn;
    }

    public final /* synthetic */ zzmx zzW() {
        return this.zzs;
    }

    public final /* synthetic */ Looper zzX() {
        return this.zzt;
    }

    public final /* synthetic */ zzdn zzY() {
        return this.zzv;
    }

    public final /* synthetic */ zzdm zzZ() {
        return this.zzB;
    }

    public final /* synthetic */ Map zzaa() {
        return this.zzE;
    }

    public final /* synthetic */ Object zzab() {
        return this.zzN;
    }

    public final /* synthetic */ boolean zzac() {
        return this.zzT;
    }

    public final /* synthetic */ void zzad(boolean z) {
        this.zzT = z;
    }

    public final /* synthetic */ boolean zzae() {
        return this.zzX;
    }

    public final /* synthetic */ zzil zzaf() {
        return this.zzY;
    }

    public final /* synthetic */ void zzag(zzil zzilVar) {
        this.zzY = zzilVar;
    }

    @Override // com.google.android.gms.internal.ads.zzf
    public final void zzc(int i, long j, int i2, boolean z) {
        zzav();
        if (i == -1) {
            return;
        }
        zzgrc.zza(i >= 0);
        zzbf zzbfVar = this.zzaa.zza;
        if (zzbfVar.zzg() || i < zzbfVar.zza()) {
            this.zzs.zzA();
            this.zzF++;
            if (zzx()) {
                zzee.zzc("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzlc zzlcVar = new zzlc(this.zzaa);
                zzlcVar.zza(1);
                this.zzl.zza(zzlcVar);
                return;
            }
            zzmd zzmdVarZzao = this.zzaa;
            int i3 = zzmdVarZzao.zze;
            if (i3 == 3 || (i3 == 4 && !zzbfVar.zzg())) {
                zzmdVarZzao = zzao(this.zzaa, 2);
            }
            int iZzs = zzs();
            zzmd zzmdVarZzan = zzan(zzmdVarZzao, zzbfVar, zzap(zzbfVar, i, j));
            this.zzm.zzf(zzbfVar, i, zzfj.zzq(j));
            zzal(zzmdVarZzan, 0, true, 1, zzak(zzmdVarZzan), iZzs, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final Looper zzd() {
        return this.zzt;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zze(zzaz zzazVar) {
        zzazVar.getClass();
        this.zzn.zzb(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzf(zzaz zzazVar) {
        zzav();
        zzazVar.getClass();
        this.zzn.zzc(zzazVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzg() {
        zzav();
        zzmd zzmdVar = this.zzaa;
        if (zzmdVar.zze != 1) {
            return;
        }
        zzmd zzmdVarZzf = zzmdVar.zzf(null);
        zzmd zzmdVarZzao = zzao(zzmdVarZzf, true != zzmdVarZzf.zza.zzg() ? 2 : 4);
        this.zzF++;
        this.zzm.zzd();
        zzal(zzmdVarZzao, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzh() {
        zzav();
        return this.zzaa.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzi() {
        zzav();
        return this.zzaa.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzj(boolean z) {
        zzav();
        zzmd zzmdVar = this.zzaa;
        int i = zzmdVar.zzn;
        int i2 = 0;
        if (i == 1) {
            if (z) {
                i = 1;
            } else {
                i = 1;
                i2 = 1;
            }
        }
        if (zzmdVar.zzl == z && i == i2 && zzmdVar.zzm == 1) {
            return;
        }
        this.zzF++;
        zzmd zzmdVarZzi = zzmdVar.zzi(z, 1, i2);
        this.zzm.zze(z, 1, i2);
        zzal(zzmdVarZzi, 0, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzk() {
        zzav();
        return this.zzaa.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzl() {
        zzav();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzm() {
        zzav();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzav zzn() {
        zzav();
        return this.zzaa.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final void zzo() {
        zzav();
        zzP(null);
        new zzcz(zzguf.zzi(), this.zzaa.zzs);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbn zzp() {
        zzav();
        return this.zzaa.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final zzbf zzq() {
        zzav();
        return this.zzaa.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzr() {
        zzav();
        if (!this.zzaa.zza.zzg()) {
            zzmd zzmdVar = this.zzaa;
            return zzmdVar.zza.zze(zzmdVar.zzb.zza);
        }
        int i = this.zzab;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzs() {
        zzav();
        int iZzai = zzai(this.zzaa);
        if (iZzai == -1) {
            return 0;
        }
        return iZzai;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzt() {
        zzav();
        if (!zzx()) {
            zzbf zzbfVarZzq = zzq();
            if (zzbfVarZzq.zzg()) {
                return -9223372036854775807L;
            }
            return zzfj.zzp(zzbfVarZzq.zzb(zzs(), this.zza, 0L).zzm);
        }
        zzmd zzmdVar = this.zzaa;
        zzwk zzwkVar = zzmdVar.zzb;
        zzbf zzbfVar = zzmdVar.zza;
        Object obj = zzwkVar.zza;
        zzbd zzbdVar = this.zzp;
        zzbfVar.zzo(obj, zzbdVar);
        return zzfj.zzp(zzbdVar.zzh(zzwkVar.zzb, zzwkVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzu() {
        zzav();
        return zzfj.zzp(zzak(this.zzaa));
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzv() {
        zzav();
        if (zzx()) {
            zzmd zzmdVar = this.zzaa;
            return zzmdVar.zzk.equals(zzmdVar.zzb) ? zzfj.zzp(this.zzaa.zzq) : zzt();
        }
        zzav();
        if (this.zzaa.zza.zzg()) {
            return this.zzac;
        }
        zzmd zzmdVar2 = this.zzaa;
        long j = 0;
        if (zzmdVar2.zzk.zzd != zzmdVar2.zzb.zzd) {
            return zzfj.zzp(zzmdVar2.zza.zzb(zzs(), this.zza, 0L).zzm);
        }
        long j2 = zzmdVar2.zzq;
        if (this.zzaa.zzk.zzb()) {
            zzmd zzmdVar3 = this.zzaa;
            zzmdVar3.zza.zzo(zzmdVar3.zzk.zza, this.zzp).zzc(this.zzaa.zzk.zzb);
        } else {
            j = j2;
        }
        zzmd zzmdVar4 = this.zzaa;
        zzaq(zzmdVar4.zza, zzmdVar4.zzk, j);
        return zzfj.zzp(j);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final long zzw() {
        zzav();
        return zzfj.zzp(this.zzaa.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final boolean zzx() {
        zzav();
        return this.zzaa.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzy() {
        zzav();
        if (zzx()) {
            return this.zzaa.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbb
    public final int zzz() {
        zzav();
        if (zzx()) {
            return this.zzaa.zzb.zzc;
        }
        return -1;
    }
}
