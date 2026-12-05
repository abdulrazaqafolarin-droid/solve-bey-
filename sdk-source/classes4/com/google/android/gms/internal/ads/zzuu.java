package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.media3.exoplayer.e1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzuu extends zzij {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private float zzA;

    @Nullable
    private ArrayDeque zzB;

    @Nullable
    private zzuq zzC;

    @Nullable
    private zzun zzD;
    private int zzE;
    private boolean zzF;
    private boolean zzG;
    private boolean zzH;
    private boolean zzI;
    private boolean zzJ;
    private long zzK;
    private boolean zzL;
    private long zzM;
    private int zzN;
    private int zzO;

    @Nullable
    private ByteBuffer zzP;
    private boolean zzQ;
    private boolean zzR;
    private boolean zzS;
    private boolean zzT;
    private boolean zzU;
    private boolean zzV;
    private int zzW;
    private int zzX;
    private int zzY;
    private boolean zzZ;
    protected zzin zza;
    private boolean zzaa;
    private boolean zzab;
    private long zzac;
    private boolean zzad;
    private boolean zzae;
    private boolean zzaf;
    private zzut zzag;
    private long zzah;
    private boolean zzai;
    private boolean zzaj;
    private boolean zzak;
    private long zzal;
    private final zzui zzc;
    private final zzuw zzd;
    private final float zze;
    private final zzih zzf;
    private final zzih zzg;
    private final zzih zzh;
    private final zzub zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zztb zzl;
    private final AtomicInteger zzm;

    @Nullable
    private zzv zzn;
    private zzv zzo;

    @Nullable
    private zzth zzp;

    @Nullable
    private zzth zzq;
    private zzmk zzr;

    @Nullable
    private MediaCrypto zzs;
    private long zzt;
    private float zzu;
    private float zzv;

    @Nullable
    private zzuk zzw;

    @Nullable
    private zzv zzx;

    @Nullable
    private MediaFormat zzy;
    private boolean zzz;

    public zzuu(int i, zzui zzuiVar, zzuw zzuwVar, boolean z, float f) {
        super(i);
        this.zzc = zzuiVar;
        zzuwVar.getClass();
        this.zzd = zzuwVar;
        this.zze = f;
        this.zzm = new AtomicInteger();
        this.zzf = new zzih(0, 0);
        this.zzg = new zzih(0, 0);
        this.zzh = new zzih(2, 0);
        zzub zzubVar = new zzub();
        this.zzi = zzubVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzu = 1.0f;
        this.zzv = 1.0f;
        this.zzt = -9223372036854775807L;
        this.zzk = new ArrayDeque();
        this.zzag = zzut.zza;
        zzubVar.zzj(0);
        zzubVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zztb();
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzW = 0;
        this.zzN = -1;
        this.zzO = -1;
        this.zzM = -9223372036854775807L;
        this.zzac = -9223372036854775807L;
        this.zzah = -9223372036854775807L;
        this.zzK = -9223372036854775807L;
        this.zzX = 0;
        this.zzY = 0;
        this.zza = new zzin();
        this.zzak = false;
        this.zzal = 0L;
    }

    private final void zzao() {
        this.zzS = false;
        zzat();
    }

    private final void zzat() {
        zzaw();
        this.zzU = false;
        this.zzi.zza();
        this.zzh.zza();
        this.zzT = false;
        this.zzl.zzb();
    }

    private final boolean zzau() {
        if (this.zzw == null) {
            return false;
        }
        if (zzaK()) {
            zzaI();
            return true;
        }
        if (zzaL()) {
            zzav();
            return false;
        }
        this.zzak = true;
        return false;
    }

    private final void zzav() {
        try {
            zzuk zzukVar = this.zzw;
            if (zzukVar == null) {
                throw null;
            }
            zzukVar.zzk();
            zzaN();
        } catch (Throwable th) {
            zzaN();
            throw th;
        }
    }

    private final void zzaw() {
        this.zzac = -9223372036854775807L;
        zzbo().zzf = -9223372036854775807L;
        this.zzah = -9223372036854775807L;
    }

    private final boolean zzax(int i) throws zziw {
        zzlh zzlhVarZzH = zzH();
        zzih zzihVar = this.zzf;
        zzihVar.zza();
        int iZzO = zzO(zzlhVarZzH, zzihVar, i | 4);
        if (iZzO == -5) {
            zzam(zzlhVarZzH);
            return true;
        }
        if (iZzO != -4 || !zzihVar.zzb()) {
            return false;
        }
        this.zzad = true;
        zzbm();
        return false;
    }

    private final boolean zzay(long j) {
        return this.zzt == -9223372036854775807L || zzL().zzb() - j < this.zzt;
    }

    public static boolean zzbd(zzv zzvVar) {
        return zzvVar.zzN == 0;
    }

    private final boolean zzbg() {
        return this.zzO >= 0;
    }

    private final void zzbh() {
        this.zzN = -1;
        this.zzg.zzc = null;
    }

    private final void zzbi() {
        this.zzO = -1;
        this.zzP = null;
    }

    private final boolean zzbj(@Nullable zzv zzvVar) throws zziw {
        if (this.zzw != null && this.zzY != 3 && zze() != 0) {
            float f = this.zzv;
            zzvVar.getClass();
            float fZzai = zzai(f, zzvVar, zzI());
            float f2 = this.zzA;
            if (f2 != fZzai) {
                if (fZzai == -1.0f) {
                    zzbl();
                    return false;
                }
                if (f2 != -1.0f || fZzai > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fZzai);
                    zzuk zzukVar = this.zzw;
                    zzukVar.getClass();
                    zzukVar.zzp(bundle);
                    this.zzA = fZzai;
                }
            }
        }
        return true;
    }

    private final boolean zzbk() throws zziw {
        if (this.zzZ) {
            this.zzX = 1;
            if (this.zzG) {
                this.zzY = 3;
                return false;
            }
            this.zzY = 2;
        } else {
            zzbp();
        }
        return true;
    }

    private final void zzbl() throws zziw {
        if (this.zzZ) {
            this.zzX = 1;
            this.zzY = 3;
        } else {
            zzaI();
            zzaA();
        }
    }

    private final void zzbm() throws zziw {
        int i = this.zzY;
        if (i == 1) {
            zzav();
            return;
        }
        if (i == 2) {
            zzav();
            zzbp();
        } else if (i != 3) {
            this.zzae = true;
            zzar();
        } else {
            zzaI();
            zzaA();
        }
    }

    private final void zzbn(zzut zzutVar) {
        this.zzag = zzutVar;
        if (zzutVar.zzd != -9223372036854775807L) {
            this.zzai = true;
        }
    }

    private final zzut zzbo() {
        ArrayDeque arrayDeque = this.zzk;
        return !arrayDeque.isEmpty() ? (zzut) arrayDeque.getLast() : this.zzag;
    }

    private final void zzbp() throws zziw {
        zzth zzthVar = this.zzq;
        zzthVar.getClass();
        this.zzp = zzthVar;
        this.zzX = 0;
        this.zzY = 0;
    }

    private final boolean zzbq(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        zzv zzvVar = this.zzo;
        if (zzvVar == null || !Objects.equals(zzvVar.zzo, "audio/opus")) {
            return true;
        }
        return !zzafu.zzf(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzij
    public void zzA(long j, boolean z, boolean z2) throws zziw {
        ArrayDeque arrayDeque = this.zzk;
        if (!arrayDeque.isEmpty()) {
            this.zzag = (zzut) arrayDeque.getLast();
        }
        arrayDeque.clear();
        if (z2) {
            this.zzad = false;
            this.zzae = false;
            if (this.zzS) {
                zzat();
            } else {
                zzaJ();
            }
            zzff zzffVar = this.zzag.zze;
            if (zzffVar.zzc() > 0) {
                this.zzaf = true;
            }
            zzffVar.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzij
    public void zzD() {
        this.zzn = null;
        zzbn(zzut.zza);
        this.zzk.clear();
        if (this.zzS) {
            zzao();
        } else {
            zzau();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzij
    public void zzE() {
        try {
            zzao();
            zzaI();
        } finally {
            this.zzq = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzml
    public final long zzT(long j, long j2) {
        return zzah(j, j2, this.zzL);
    }

    @Override // com.google.android.gms.internal.ads.zzml
    public void zzV(float f, float f2) throws zziw {
        this.zzu = f;
        this.zzv = f2;
        zzbj(this.zzx);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.android.gms.internal.ads.zzml
    public void zzX(long r26, long r28) throws com.google.android.gms.internal.ads.zziw {
        /*
            Method dump skipped, instruction units count: 1660
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuu.zzX(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzml
    public boolean zzY() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzml
    public boolean zzZ() {
        return this.zzae;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c0 A[Catch: Exception -> 0x0107, TryCatch #6 {Exception -> 0x0107, blocks: (B:65:0x00fd, B:77:0x0148, B:79:0x0159, B:80:0x016e, B:82:0x0179, B:86:0x0184, B:88:0x018d, B:90:0x0195, B:92:0x019d, B:94:0x01a5, B:96:0x01ad, B:98:0x01b5, B:110:0x01da, B:112:0x01e0, B:114:0x01e7, B:115:0x01f5, B:102:0x01c0, B:104:0x01ca, B:106:0x01d4), top: B:171:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:104:0x01ca A[Catch: Exception -> 0x0107, TryCatch #6 {Exception -> 0x0107, blocks: (B:65:0x00fd, B:77:0x0148, B:79:0x0159, B:80:0x016e, B:82:0x0179, B:86:0x0184, B:88:0x018d, B:90:0x0195, B:92:0x019d, B:94:0x01a5, B:96:0x01ad, B:98:0x01b5, B:110:0x01da, B:112:0x01e0, B:114:0x01e7, B:115:0x01f5, B:102:0x01c0, B:104:0x01ca, B:106:0x01d4), top: B:171:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e0 A[Catch: Exception -> 0x0107, TryCatch #6 {Exception -> 0x0107, blocks: (B:65:0x00fd, B:77:0x0148, B:79:0x0159, B:80:0x016e, B:82:0x0179, B:86:0x0184, B:88:0x018d, B:90:0x0195, B:92:0x019d, B:94:0x01a5, B:96:0x01ad, B:98:0x01b5, B:110:0x01da, B:112:0x01e0, B:114:0x01e7, B:115:0x01f5, B:102:0x01c0, B:104:0x01ca, B:106:0x01d4), top: B:171:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01e7 A[Catch: Exception -> 0x0107, TryCatch #6 {Exception -> 0x0107, blocks: (B:65:0x00fd, B:77:0x0148, B:79:0x0159, B:80:0x016e, B:82:0x0179, B:86:0x0184, B:88:0x018d, B:90:0x0195, B:92:0x019d, B:94:0x01a5, B:96:0x01ad, B:98:0x01b5, B:110:0x01da, B:112:0x01e0, B:114:0x01e7, B:115:0x01f5, B:102:0x01c0, B:104:0x01ca, B:106:0x01d4), top: B:171:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0257 A[Catch: zzuq -> 0x025a, TryCatch #2 {zzuq -> 0x025a, blocks: (B:136:0x023e, B:138:0x0257, B:142:0x0262, B:145:0x0269, B:146:0x026b, B:141:0x025c, B:148:0x026f, B:149:0x0270, B:152:0x0279, B:153:0x027a, B:154:0x0286, B:156:0x028a), top: B:164:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:141:0x025c A[Catch: zzuq -> 0x025a, TryCatch #2 {zzuq -> 0x025a, blocks: (B:136:0x023e, B:138:0x0257, B:142:0x0262, B:145:0x0269, B:146:0x026b, B:141:0x025c, B:148:0x026f, B:149:0x0270, B:152:0x0279, B:153:0x027a, B:154:0x0286, B:156:0x028a), top: B:164:0x005a }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0268  */
    /* JADX WARN: Code duplicated, block: B:183:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0159 A[Catch: Exception -> 0x0107, TryCatch #6 {Exception -> 0x0107, blocks: (B:65:0x00fd, B:77:0x0148, B:79:0x0159, B:80:0x016e, B:82:0x0179, B:86:0x0184, B:88:0x018d, B:90:0x0195, B:92:0x019d, B:94:0x01a5, B:96:0x01ad, B:98:0x01b5, B:110:0x01da, B:112:0x01e0, B:114:0x01e7, B:115:0x01f5, B:102:0x01c0, B:104:0x01ca, B:106:0x01d4), top: B:171:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0183  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [com.google.android.gms.internal.ads.zzui] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.google.android.gms.internal.ads.zzuh] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2, types: [com.google.android.gms.internal.ads.zzun] */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.google.android.gms.internal.ads.zzij, com.google.android.gms.internal.ads.zzuu] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.google.android.gms.internal.ads.zzun] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzaA() throws zziw {
        zzv zzvVar;
        zzv zzvVar2;
        ?? r6;
        ?? r12;
        zzv zzvVar3;
        ?? r10;
        ?? Zzaf;
        zzuq zzuqVar;
        zzuq zzuqVar2;
        ?? r11;
        zzv zzvVar4;
        ?? r17;
        zzv zzvVar5;
        ?? r18;
        ?? r13;
        long jZzb;
        boolean z;
        boolean z2;
        ?? r19;
        if (this.zzw != null || this.zzS || (zzvVar = this.zzn) == null) {
            return;
        }
        ?? r14 = 1;
        if (zzaB(zzvVar)) {
            zzao();
            String str = zzvVar.zzo;
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                this.zzi.zzm(32);
            } else {
                this.zzi.zzm(1);
            }
            this.zzS = true;
            return;
        }
        zzth zzthVar = this.zzq;
        this.zzp = zzthVar;
        if (zzthVar != null) {
            zzgrc.zzi(true);
            this.zzp.zza();
        }
        try {
            zzv zzvVar6 = this.zzn;
            MediaCrypto mediaCrypto = null;
            try {
                if (zzvVar6 == null) {
                    throw null;
                }
                if (this.zzB == null) {
                    try {
                        List listZzad = zzad(this.zzd, zzvVar6, false);
                        listZzad.isEmpty();
                        this.zzB = new ArrayDeque();
                        if (!listZzad.isEmpty()) {
                            this.zzB.add((zzun) listZzad.get(0));
                        }
                        this.zzC = null;
                    } catch (zzuy e) {
                        throw new zzuq(zzvVar6, (Throwable) e, false, -49998);
                    }
                }
                if (this.zzB.isEmpty()) {
                    throw new zzuq(zzvVar6, (Throwable) null, false, -49999);
                }
                ArrayDeque arrayDeque = this.zzB;
                if (arrayDeque == null) {
                    r6 = arrayDeque;
                    zzvVar2 = zzvVar;
                    throw null;
                }
                while (true) {
                    r6 = arrayDeque;
                    zzvVar2 = zzvVar;
                    if (this.zzw != null) {
                        this.zzB = mediaCrypto;
                        return;
                    }
                    zzun zzunVar = (zzun) r6.peekFirst();
                    if (zzunVar == null) {
                        throw mediaCrypto;
                    }
                    zzaQ(zzvVar6);
                    if (!zzaC(zzunVar)) {
                        return;
                    }
                    try {
                        this.zzD = zzunVar;
                        zzv zzvVar7 = this.zzn;
                        if (zzvVar7 == null) {
                            throw mediaCrypto;
                        }
                        String str2 = zzunVar.zza;
                        float fZzai = zzai(this.zzv, zzvVar7, zzI());
                        if (fZzai <= this.zze) {
                            fZzai = -1.0f;
                        }
                        long jZzb2 = zzL().zzb();
                        try {
                            Zzaf = zzaf(zzunVar, zzvVar7, mediaCrypto, fZzai);
                            ?? r15 = Build.VERSION.SDK_INT;
                            try {
                                if (r15 >= 31) {
                                    try {
                                        LogSessionId logSessionIdZza = zzK().zza();
                                        r17 = r6;
                                        try {
                                            r19 = r17;
                                            if (!androidx.media3.exoplayer.audio.c0.a(logSessionIdZza, e1.a())) {
                                                zzvVar5 = zzvVar2;
                                                try {
                                                    Zzaf.zzb.setString("log-session-id", androidx.media3.exoplayer.mediacodec.j.a(logSessionIdZza));
                                                    r13 = "log-session-id";
                                                    r18 = r17;
                                                    zzvVar3 = zzvVar5;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    r11 = r17;
                                                    zzvVar4 = zzvVar5;
                                                    r10 = 1;
                                                    Zzaf = r11;
                                                    r12 = zzunVar;
                                                    zzvVar3 = zzvVar4;
                                                }
                                            }
                                            StringBuilder sb = new StringBuilder(str2.length() + 12);
                                            sb.append("createCodec:");
                                            sb.append(str2);
                                            Trace.beginSection(sb.toString());
                                            zzuk zzukVarZzb = this.zzc.zzb(Zzaf);
                                            this.zzw = zzukVarZzb;
                                            r13 = 0;
                                            this.zzL = zzukVarZzb.zzm(new zzus(this, null));
                                            Trace.endSection();
                                            jZzb = zzL().zzb();
                                            if (!zzunVar.zzc(zzvVar7)) {
                                                Object[] objArr = {zzv.zze(zzvVar7), str2};
                                                String str3 = zzfj.zza;
                                                zzee.zzc("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", objArr));
                                            }
                                            this.zzA = fZzai;
                                            this.zzx = zzvVar7;
                                            this.zzE = 0;
                                            if (r15 == 29 || !"c2.android.aac.decoder".equals(str2)) {
                                                z = false;
                                            } else {
                                                z = true;
                                            }
                                            this.zzF = z;
                                            this.zzG = false;
                                            String str4 = zzunVar.zza;
                                            if (r15 <= 29 || (!"OMX.broadcom.video_decoder.tunnel".equals(str4) && !"OMX.broadcom.video_decoder.tunnel.secure".equals(str4) && !"OMX.bcm.vdec.avc.tunnel".equals(str4) && !"OMX.bcm.vdec.avc.tunnel.secure".equals(str4) && !"OMX.bcm.vdec.hevc.tunnel".equals(str4) && !"OMX.bcm.vdec.hevc.tunnel.secure".equals(str4))) {
                                                z2 = !"Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && zzunVar.zzf;
                                            }
                                            this.zzJ = z2;
                                            if (this.zzw != null) {
                                                throw null;
                                            }
                                            if (zze() == 2) {
                                                this.zzM = zzL().zzb() + 1000;
                                            }
                                            r10 = 1;
                                            r10 = 1;
                                            r13 = 1;
                                            try {
                                                this.zza.zza++;
                                                r15 = zzunVar;
                                                Zzaf = r18;
                                                try {
                                                    zzaj(str2, Zzaf, jZzb, jZzb - jZzb2);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    r10 = r13;
                                                    Zzaf = Zzaf;
                                                    r12 = r15;
                                                    zzvVar3 = zzvVar3;
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                r12 = zzunVar;
                                                Zzaf = r18;
                                                zzvVar3 = zzvVar3;
                                                zzee.zzd("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.zza), e);
                                                Zzaf.removeFirst();
                                                zzuqVar = new zzuq(zzvVar6, (Throwable) e, false, (zzun) r12);
                                                zzal(zzuqVar);
                                                zzuqVar2 = this.zzC;
                                                if (zzuqVar2 == null) {
                                                    this.zzC = zzuqVar;
                                                } else {
                                                    this.zzC = zzuqVar2.zza(zzuqVar);
                                                }
                                                if (Zzaf.isEmpty()) {
                                                    throw this.zzC;
                                                }
                                            }
                                            r6 = Zzaf;
                                            mediaCrypto = null;
                                            r14 = r10;
                                            zzvVar2 = zzvVar3;
                                        } catch (Exception e5) {
                                            e = e5;
                                            zzvVar5 = zzvVar2;
                                            r11 = r17;
                                            zzvVar4 = zzvVar5;
                                            r10 = 1;
                                            Zzaf = r11;
                                            r12 = zzunVar;
                                            zzvVar3 = zzvVar4;
                                            zzee.zzd("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.zza), e);
                                            Zzaf.removeFirst();
                                            zzuqVar = new zzuq(zzvVar6, (Throwable) e, false, (zzun) r12);
                                            zzal(zzuqVar);
                                            zzuqVar2 = this.zzC;
                                            if (zzuqVar2 == null) {
                                                this.zzC = zzuqVar;
                                            } else {
                                                this.zzC = zzuqVar2.zza(zzuqVar);
                                            }
                                            if (Zzaf.isEmpty()) {
                                                throw this.zzC;
                                            }
                                            r6 = Zzaf;
                                            mediaCrypto = null;
                                            r14 = r10;
                                            zzvVar2 = zzvVar3;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        r17 = r6;
                                    }
                                } else {
                                    r19 = r6;
                                }
                                StringBuilder sb2 = new StringBuilder(str2.length() + 12);
                                sb2.append("createCodec:");
                                sb2.append(str2);
                                Trace.beginSection(sb2.toString());
                                zzuk zzukVarZzb2 = this.zzc.zzb(Zzaf);
                                this.zzw = zzukVarZzb2;
                                r13 = 0;
                                this.zzL = zzukVarZzb2.zzm(new zzus(this, null));
                                Trace.endSection();
                                jZzb = zzL().zzb();
                                if (!zzunVar.zzc(zzvVar7)) {
                                    Object[] objArr2 = {zzv.zze(zzvVar7), str2};
                                    String str5 = zzfj.zza;
                                    zzee.zzc("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", objArr2));
                                }
                                this.zzA = fZzai;
                                this.zzx = zzvVar7;
                                this.zzE = 0;
                                if (r15 == 29) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                this.zzF = z;
                                this.zzG = false;
                                String str6 = zzunVar.zza;
                                if (r15 <= 29) {
                                    if ("Amazon".equals(Build.MANUFACTURER)) {
                                    }
                                } else {
                                    if ("Amazon".equals(Build.MANUFACTURER)) {
                                    }
                                }
                                this.zzJ = z2;
                                if (this.zzw != null) {
                                    throw null;
                                }
                                if (zze() == 2) {
                                    this.zzM = zzL().zzb() + 1000;
                                }
                                r10 = 1;
                                r10 = 1;
                                r13 = 1;
                                this.zza.zza++;
                                r15 = zzunVar;
                                Zzaf = r18;
                                zzaj(str2, Zzaf, jZzb, jZzb - jZzb2);
                                r6 = Zzaf;
                                mediaCrypto = null;
                                r14 = r10;
                                zzvVar2 = zzvVar3;
                            } catch (Throwable th) {
                                Trace.endSection();
                                throw th;
                            }
                            zzvVar3 = zzvVar2;
                            r13 = zzvVar2;
                            r18 = r19;
                        } catch (Exception e7) {
                            e = e7;
                            r11 = r6;
                            zzvVar4 = zzvVar2;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        r12 = zzunVar;
                        zzvVar3 = zzvVar2;
                        r10 = r14;
                        Zzaf = r6;
                    }
                    zzee.zzd("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r12.zza), e);
                    Zzaf.removeFirst();
                    zzuqVar = new zzuq(zzvVar6, (Throwable) e, false, (zzun) r12);
                    zzal(zzuqVar);
                    zzuqVar2 = this.zzC;
                    if (zzuqVar2 == null) {
                        this.zzC = zzuqVar;
                    } else {
                        this.zzC = zzuqVar2.zza(zzuqVar);
                    }
                    if (Zzaf.isEmpty()) {
                        throw this.zzC;
                    }
                    r6 = Zzaf;
                    mediaCrypto = null;
                    r14 = r10;
                    zzvVar2 = zzvVar3;
                }
            } catch (zzuq e9) {
                e = e9;
                throw zzN(e, zzvVar, false, 4001);
            }
        } catch (zzuq e10) {
            e = e10;
            throw zzN(e, zzvVar, false, 4001);
        }
    }

    public final boolean zzaB(zzv zzvVar) {
        return this.zzq == null && zzae(zzvVar);
    }

    public boolean zzaC(zzun zzunVar) {
        return true;
    }

    public final boolean zzaD() {
        return this.zzS;
    }

    @Nullable
    public final zzuk zzaE() {
        return this.zzw;
    }

    @Nullable
    public final zzv zzaF() {
        return this.zzx;
    }

    @Nullable
    public final MediaFormat zzaG() {
        return this.zzy;
    }

    @Nullable
    public final zzun zzaH() {
        return this.zzD;
    }

    public final void zzaI() {
        try {
            zzuk zzukVar = this.zzw;
            if (zzukVar != null) {
                zzukVar.zzl();
                this.zza.zzb++;
                zzun zzunVar = this.zzD;
                if (zzunVar == null) {
                    throw null;
                }
                zzak(zzunVar.zza);
            }
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaO();
        } catch (Throwable th) {
            this.zzw = null;
            this.zzs = null;
            this.zzp = null;
            zzaO();
            throw th;
        }
    }

    public final boolean zzaJ() throws zziw {
        boolean zZzau = zzau();
        if (zZzau) {
            zzaA();
        }
        return zZzau;
    }

    public boolean zzaK() {
        int i = this.zzY;
        if (i == 3 || ((this.zzF && !this.zzab) || (this.zzG && this.zzaa))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try {
            zzbp();
            return false;
        } catch (zziw e) {
            zzee.zzd("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean zzaL() {
        return true;
    }

    public final long zzaM() {
        return this.zzal;
    }

    @CallSuper
    public void zzaN() {
        zzbh();
        zzbi();
        zzaw();
        this.zzM = -9223372036854775807L;
        this.zzaa = false;
        this.zzK = -9223372036854775807L;
        this.zzZ = false;
        this.zzH = false;
        this.zzI = false;
        this.zzQ = false;
        this.zzR = false;
        this.zzX = 0;
        this.zzY = 0;
        this.zzW = this.zzV ? 1 : 0;
        this.zzak = false;
        this.zzal = 0L;
    }

    @CallSuper
    public final void zzaO() {
        zzaN();
        this.zzB = null;
        this.zzD = null;
        this.zzx = null;
        this.zzy = null;
        this.zzz = false;
        this.zzab = false;
        this.zzA = -1.0f;
        this.zzE = 0;
        this.zzF = false;
        this.zzG = false;
        this.zzJ = false;
        this.zzL = false;
        this.zzV = false;
        this.zzW = 0;
    }

    public zzum zzaP(Throwable th, @Nullable zzun zzunVar) {
        return new zzum(th, zzunVar);
    }

    public boolean zzaQ(zzv zzvVar) throws zziw {
        return true;
    }

    public int zzaS(zzih zzihVar) {
        return 0;
    }

    public boolean zzaT(zzih zzihVar) {
        return false;
    }

    public final long zzaU() {
        return this.zzah;
    }

    @CallSuper
    public void zzaV(long j) {
        this.zzah = j;
        while (true) {
            ArrayDeque arrayDeque = this.zzk;
            if (arrayDeque.isEmpty() || j < ((zzut) arrayDeque.peek()).zzb) {
                return;
            }
            zzut zzutVar = (zzut) arrayDeque.poll();
            zzutVar.getClass();
            zzbn(zzutVar);
            zzap();
        }
    }

    public final boolean zzaW() {
        if (this.zzn == null) {
            return false;
        }
        if (zzQ() || zzbg()) {
            return true;
        }
        return this.zzM != -9223372036854775807L && zzL().zzb() < this.zzM;
    }

    public final float zzaX() {
        return this.zzu;
    }

    @Nullable
    public final zzmk zzaY() {
        return this.zzr;
    }

    public final boolean zzaZ() throws zziw {
        return zzbj(this.zzx);
    }

    @Override // com.google.android.gms.internal.ads.zzmn
    public final int zzab(zzv zzvVar) throws zziw {
        try {
            return zzac(this.zzd, zzvVar);
        } catch (zzuy e) {
            throw zzN(e, zzvVar, false, 4002);
        }
    }

    public abstract int zzac(zzuw zzuwVar, zzv zzvVar) throws zzuy;

    public abstract List zzad(zzuw zzuwVar, zzv zzvVar, boolean z) throws zzuy;

    public boolean zzae(zzv zzvVar) {
        return false;
    }

    public abstract zzuh zzaf(zzun zzunVar, zzv zzvVar, @Nullable MediaCrypto mediaCrypto, float f);

    public zzio zzag(zzun zzunVar, zzv zzvVar, zzv zzvVar2) {
        throw null;
    }

    public long zzah(long j, long j2, boolean z) {
        return super.zzT(j, j2);
    }

    public float zzai(float f, zzv zzvVar, zzv[] zzvVarArr) {
        throw null;
    }

    public void zzaj(String str, zzuh zzuhVar, long j, long j2) {
        throw null;
    }

    public void zzak(String str) {
        throw null;
    }

    public void zzal(Exception exc) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    @Nullable
    @CallSuper
    public zzio zzam(zzlh zzlhVar) throws zziw {
        int i;
        boolean z = true;
        this.zzaf = true;
        zzv zzvVarZzM = zzlhVar.zzb;
        zzvVarZzM.getClass();
        String str = zzvVarZzM.zzo;
        if (str == null) {
            throw zzN(new IllegalArgumentException("Sample MIME type is null."), zzvVarZzM, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9")) && !zzvVarZzM.zzr.isEmpty()) {
            zzt zztVarZza = zzvVarZzM.zza();
            zztVarZza.zzp(null);
            zzvVarZzM = zztVarZza.zzM();
        }
        zzv zzvVar = zzvVarZzM;
        this.zzq = zzlhVar.zza;
        this.zzn = zzvVar;
        if (this.zzS) {
            this.zzU = true;
            return null;
        }
        zzuk zzukVar = this.zzw;
        if (zzukVar == null) {
            this.zzB = null;
            zzaA();
            return null;
        }
        zzun zzunVar = this.zzD;
        zzunVar.getClass();
        zzv zzvVar2 = this.zzx;
        zzvVar2.getClass();
        zzth zzthVar = this.zzp;
        zzth zzthVar2 = this.zzq;
        if (zzthVar != zzthVar2) {
            zzbl();
            return new zzio(zzunVar.zza, zzvVar2, zzvVar, 0, UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        zzio zzioVarZzag = zzag(zzunVar, zzvVar2, zzvVar);
        int i2 = zzioVarZzag.zzd;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    if (zzbj(zzvVar)) {
                        this.zzx = zzvVar;
                        if (zzthVar2 == zzthVar || zzbk()) {
                        }
                    } else {
                        i = 16;
                    }
                } else if (zzbj(zzvVar)) {
                    this.zzV = true;
                    this.zzW = 1;
                    int i3 = this.zzE;
                    if (i3 != 2 && (i3 != 1 || zzvVar.zzv != zzvVar2.zzv || zzvVar.zzw != zzvVar2.zzw)) {
                        z = false;
                    }
                    this.zzH = z;
                    this.zzx = zzvVar;
                    if (zzthVar2 == zzthVar || zzbk()) {
                    }
                } else {
                    i = 16;
                }
            } else if (zzbj(zzvVar)) {
                this.zzx = zzvVar;
                if (zzthVar2 != zzthVar) {
                    if (zzbk()) {
                    }
                } else if (this.zzZ) {
                    this.zzX = 1;
                    if (this.zzG) {
                        this.zzY = 3;
                    } else {
                        this.zzY = 1;
                    }
                }
            } else {
                i = 16;
            }
            return (i2 != 0 || (this.zzw == zzukVar && this.zzY != 3)) ? zzioVarZzag : new zzio(zzunVar.zza, zzvVar2, zzvVar, 0, i);
        }
        zzbl();
        i = 0;
        if (i2 != 0) {
        }
    }

    public void zzan(zzv zzvVar, @Nullable MediaFormat mediaFormat) throws zziw {
        throw null;
    }

    public abstract boolean zzaq(long j, long j2, @Nullable zzuk zzukVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zziw;

    public void zzar() throws zziw {
        throw null;
    }

    public void zzas(zzih zzihVar) throws zziw {
        throw null;
    }

    public final void zzaz() {
        this.zzaj = true;
    }

    public final long zzba() {
        return this.zzag.zzf;
    }

    public final long zzbb() {
        return this.zzag.zzd;
    }

    public final long zzbc() {
        return this.zzag.zzc;
    }

    public final /* synthetic */ void zzbe(zzlh zzlhVar) {
        this.zzm.set(zzO(zzlhVar, this.zzg, 0));
    }

    public final /* synthetic */ zzmk zzbf() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzij, com.google.android.gms.internal.ads.zzmn
    public final int zzu() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzij, com.google.android.gms.internal.ads.zzmg
    public void zzx(int i, @Nullable Object obj) throws zziw {
        if (i == 11) {
            zzmk zzmkVar = (zzmk) obj;
            zzmkVar.getClass();
            this.zzr = zzmkVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzij
    public void zzy(boolean z, boolean z2) throws zziw {
        this.zza = new zzin();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r7 >= r5) goto L16;
     */
    @Override // com.google.android.gms.internal.ads.zzij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzz(com.google.android.gms.internal.ads.zzv[] r13, long r14, long r16, com.google.android.gms.internal.ads.zzwk r18) throws com.google.android.gms.internal.ads.zziw {
        /*
            r12 = this;
            r0 = r12
            com.google.android.gms.internal.ads.zzut r1 = r0.zzag
            long r1 = r1.zzd
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            com.google.android.gms.internal.ads.zzut r1 = new com.google.android.gms.internal.ads.zzut
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzbn(r1)
            boolean r1 = r0.zzaj
            if (r1 == 0) goto L5b
            r12.zzap()
            return
        L27:
            java.util.ArrayDeque r1 = r0.zzk
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L5c
            long r5 = r0.zzac
            int r2 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r2 == 0) goto L3f
            long r7 = r0.zzah
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 == 0) goto L5c
            int r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r2 < 0) goto L5c
        L3f:
            com.google.android.gms.internal.ads.zzut r1 = new com.google.android.gms.internal.ads.zzut
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r1
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.zzbn(r1)
            com.google.android.gms.internal.ads.zzut r1 = r0.zzag
            long r1 = r1.zzd
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L5b
            r12.zzap()
        L5b:
            return
        L5c:
            com.google.android.gms.internal.ads.zzut r9 = new com.google.android.gms.internal.ads.zzut
            long r3 = r0.zzac
            r2 = r9
            r5 = r14
            r7 = r16
            r2.<init>(r3, r5, r7)
            r1.add(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzuu.zzz(com.google.android.gms.internal.ads.zzv[], long, long, com.google.android.gms.internal.ads.zzwk):void");
    }

    public void zzap() {
    }

    public void zzaR(zzih zzihVar) throws zziw {
    }
}
