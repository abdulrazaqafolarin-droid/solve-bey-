package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzaii extends zzahn {
    private static final Logger zzb = Logger.getLogger(zzaii.class.getName());
    private static final boolean zzc = zzamh.zzc();
    zzaik zza;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static class zza extends zzaii {
        private final byte[] zzb;
        private final int zzc;
        private final int zzd;
        private int zze;

        public zza(byte[] bArr, int i, int i2) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            if (((bArr.length - i2) | i2) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i2)));
            }
            this.zzb = bArr;
            this.zzc = 0;
            this.zze = 0;
            this.zzd = i2;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final int zza() {
            return this.zzd - this.zze;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, boolean z) throws IOException {
            zzj(i, 0);
            zza(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc() {
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzd(int i, zzahm zzahmVar) throws IOException {
            zzj(1, 3);
            zzk(2, i);
            zzc(3, zzahmVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzf(int i, long j) throws IOException {
            zzj(i, 1);
            zzf(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzg(int i, int i2) throws IOException {
            zzj(i, 5);
            zzi(i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(int i, int i2) throws IOException {
            zzj(i, 0);
            zzj(i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzi(int i) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i2 = this.zze;
                int i3 = i2 + 1;
                this.zze = i3;
                bArr[i2] = (byte) i;
                int i4 = i2 + 2;
                this.zze = i4;
                bArr[i3] = (byte) (i >> 8);
                int i5 = i2 + 3;
                this.zze = i5;
                bArr[i4] = (byte) (i >> 16);
                this.zze = i2 + 4;
                bArr[i5] = (byte) (i >>> 24);
            } catch (IndexOutOfBoundsException e) {
                throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzj(int i) throws IOException {
            if (i >= 0) {
                zzl(i);
            } else {
                zzh(i);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzk(int i, int i2) throws IOException {
            zzj(i, 0);
            zzl(i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzl(int i) throws IOException {
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr = this.zzb;
                    int i2 = this.zze;
                    this.zze = i2 + 1;
                    bArr[i2] = (byte) (i | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e);
                }
            }
            byte[] bArr2 = this.zzb;
            int i3 = this.zze;
            this.zze = i3 + 1;
            bArr2[i3] = (byte) i;
        }

        private final void zzc(byte[] bArr, int i, int i2) throws IOException {
            try {
                System.arraycopy(bArr, i, this.zzb, this.zze, i2);
                this.zze += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), Integer.valueOf(i2)), e);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zza(byte b) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i = this.zze;
                this.zze = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(byte[] bArr, int i, int i2) throws IOException {
            zzl(i2);
            zzc(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzf(long j) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i = this.zze;
                int i2 = i + 1;
                this.zze = i2;
                bArr[i] = (byte) j;
                int i3 = i + 2;
                this.zze = i3;
                bArr[i2] = (byte) (j >> 8);
                int i4 = i + 3;
                this.zze = i4;
                bArr[i3] = (byte) (j >> 16);
                int i5 = i + 4;
                this.zze = i5;
                bArr[i4] = (byte) (j >> 24);
                int i6 = i + 5;
                this.zze = i6;
                bArr[i5] = (byte) (j >> 32);
                int i7 = i + 6;
                this.zze = i7;
                bArr[i6] = (byte) (j >> 40);
                int i8 = i + 7;
                this.zze = i8;
                bArr[i7] = (byte) (j >> 48);
                this.zze = i + 8;
                bArr[i8] = (byte) (j >> 56);
            } catch (IndexOutOfBoundsException e) {
                throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(int i, long j) throws IOException {
            zzj(i, 0);
            zzh(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzj(int i, int i2) throws IOException {
            zzl((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahn
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            zzc(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(zzahm zzahmVar) throws IOException {
            zzl(zzahmVar.zzb());
            zzahmVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(long j) throws IOException {
            if (zzaii.zzc && zza() >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i = this.zze;
                    this.zze = i + 1;
                    zzamh.zza(bArr, i, (byte) (((int) j) | UserVerificationMethods.USER_VERIFY_PATTERN));
                    j >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i2 = this.zze;
                this.zze = i2 + 1;
                zzamh.zza(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.zzb;
                    int i3 = this.zze;
                    this.zze = i3 + 1;
                    bArr3[i3] = (byte) (((int) j) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzd(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e);
                }
            }
            byte[] bArr4 = this.zzb;
            int i4 = this.zze;
            this.zze = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(int i, zzahm zzahmVar) throws IOException {
            zzj(i, 2);
            zzb(zzahmVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(zzakk zzakkVar, zzalc zzalcVar) throws IOException {
            zzl(((zzahd) zzakkVar).zza(zzalcVar));
            zzalcVar.zza(zzakkVar, this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(int i, zzakk zzakkVar, zzalc zzalcVar) throws IOException {
            zzj(i, 2);
            zzl(((zzahd) zzakkVar).zza(zzalcVar));
            zzalcVar.zza(zzakkVar, this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, zzakk zzakkVar) throws IOException {
            zzj(1, 3);
            zzk(2, i);
            zzj(3, 2);
            zzc(zzakkVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(zzakk zzakkVar) throws IOException {
            zzl(zzakkVar.zzk());
            zzakkVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, String str) throws IOException {
            zzj(i, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(String str) throws IOException {
            int i = this.zze;
            try {
                int iZzh = zzaii.zzh(str.length() * 3);
                int iZzh2 = zzaii.zzh(str.length());
                if (iZzh2 == iZzh) {
                    int i2 = i + iZzh2;
                    this.zze = i2;
                    int iZza = zzaml.zza(str, this.zzb, i2, zza());
                    this.zze = i;
                    zzl((iZza - i) - iZzh2);
                    this.zze = iZza;
                    return;
                }
                zzl(zzaml.zza(str));
                this.zze = zzaml.zza(str, this.zzb, this.zze, zza());
            } catch (zzamp e) {
                this.zze = i;
                zza(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzd(e2);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static abstract class zzb extends zzaii {
        final byte[] zzb;
        final int zzc;
        int zzd;
        int zze;

        public zzb(int i) {
            super();
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.zzb = bArr;
            this.zzc = bArr.length;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final int zza() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        public final void zzb(byte b) {
            byte[] bArr = this.zzb;
            int i = this.zzd;
            this.zzd = i + 1;
            bArr[i] = b;
            this.zze++;
        }

        public final void zzi(long j) {
            byte[] bArr = this.zzb;
            int i = this.zzd;
            int i2 = i + 1;
            this.zzd = i2;
            bArr[i] = (byte) (j & 255);
            int i3 = i + 2;
            this.zzd = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i + 3;
            this.zzd = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i + 4;
            this.zzd = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i + 5;
            this.zzd = i6;
            bArr[i5] = (byte) (j >> 32);
            int i7 = i + 6;
            this.zzd = i7;
            bArr[i6] = (byte) (j >> 40);
            int i8 = i + 7;
            this.zzd = i8;
            bArr[i7] = (byte) (j >> 48);
            this.zzd = i + 8;
            bArr[i8] = (byte) (j >> 56);
            this.zze += 8;
        }

        public final void zzj(long j) {
            if (!zzaii.zzc) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i = this.zzd;
                    this.zzd = i + 1;
                    bArr[i] = (byte) (((int) j) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    this.zze++;
                    j >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i2 = this.zzd;
                this.zzd = i2 + 1;
                bArr2[i2] = (byte) j;
                this.zze++;
                return;
            }
            long j2 = this.zzd;
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.zzb;
                int i3 = this.zzd;
                this.zzd = i3 + 1;
                zzamh.zza(bArr3, i3, (byte) (((int) j) | UserVerificationMethods.USER_VERIFY_PATTERN));
                j >>>= 7;
            }
            byte[] bArr4 = this.zzb;
            int i4 = this.zzd;
            this.zzd = i4 + 1;
            zzamh.zza(bArr4, i4, (byte) j);
            this.zze += (int) (((long) this.zzd) - j2);
        }

        public final void zzl(int i, int i2) {
            zzn((i << 3) | i2);
        }

        public final void zzm(int i) {
            byte[] bArr = this.zzb;
            int i2 = this.zzd;
            int i3 = i2 + 1;
            this.zzd = i3;
            bArr[i2] = (byte) i;
            int i4 = i2 + 2;
            this.zzd = i4;
            bArr[i3] = (byte) (i >> 8);
            int i5 = i2 + 3;
            this.zzd = i5;
            bArr[i4] = (byte) (i >> 16);
            this.zzd = i2 + 4;
            bArr[i5] = (byte) (i >>> 24);
            this.zze += 4;
        }

        public final void zzn(int i) {
            if (!zzaii.zzc) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i2 = this.zzd;
                    this.zzd = i2 + 1;
                    bArr[i2] = (byte) (i | UserVerificationMethods.USER_VERIFY_PATTERN);
                    this.zze++;
                    i >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i3 = this.zzd;
                this.zzd = i3 + 1;
                bArr2[i3] = (byte) i;
                this.zze++;
                return;
            }
            long j = this.zzd;
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.zzb;
                int i4 = this.zzd;
                this.zzd = i4 + 1;
                zzamh.zza(bArr3, i4, (byte) (i | UserVerificationMethods.USER_VERIFY_PATTERN));
                i >>>= 7;
            }
            byte[] bArr4 = this.zzb;
            int i5 = this.zzd;
            this.zzd = i5 + 1;
            zzamh.zza(bArr4, i5, (byte) i);
            this.zze += (int) (((long) this.zzd) - j);
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static class zzd extends IOException {
        public zzd() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public zzd(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        public zzd(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    public static int zza(double d) {
        return 8;
    }

    public static int zzb(int i) {
        return 4;
    }

    public static int zzc(long j) {
        return 8;
    }

    public static int zzd(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int zze(int i) {
        return 4;
    }

    public static int zzf(int i) {
        return zzh(zzm(i));
    }

    public static int zzg(int i) {
        return zzh(i << 3);
    }

    public static int zzh(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    private static long zzi(long j) {
        return (j >> 63) ^ (j << 1);
    }

    private static int zzm(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b) throws IOException;

    public abstract void zzb(int i, zzakk zzakkVar) throws IOException;

    public abstract void zzb(int i, String str) throws IOException;

    public abstract void zzb(int i, boolean z) throws IOException;

    public abstract void zzb(zzahm zzahmVar) throws IOException;

    public abstract void zzb(zzakk zzakkVar, zzalc zzalcVar) throws IOException;

    public abstract void zzb(String str) throws IOException;

    public abstract void zzb(byte[] bArr, int i, int i2) throws IOException;

    public abstract void zzc() throws IOException;

    public abstract void zzc(int i, zzahm zzahmVar) throws IOException;

    public abstract void zzc(int i, zzakk zzakkVar, zzalc zzalcVar) throws IOException;

    public abstract void zzc(zzakk zzakkVar) throws IOException;

    public abstract void zzd(int i, zzahm zzahmVar) throws IOException;

    public abstract void zzf(int i, long j) throws IOException;

    public abstract void zzf(long j) throws IOException;

    public abstract void zzg(int i, int i2) throws IOException;

    public abstract void zzh(int i, int i2) throws IOException;

    public abstract void zzh(int i, long j) throws IOException;

    public abstract void zzh(long j) throws IOException;

    public abstract void zzi(int i) throws IOException;

    public abstract void zzj(int i) throws IOException;

    public abstract void zzj(int i, int i2) throws IOException;

    public final void zzk(int i) throws IOException {
        zzl(zzm(i));
    }

    public abstract void zzk(int i, int i2) throws IOException;

    public abstract void zzl(int i) throws IOException;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@22.3.1 */
    public static final class zzc extends zzb {
        private final OutputStream zzf;

        public zzc(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.zzf = outputStream;
        }

        private final void zze() throws IOException {
            this.zzf.write(this.zzb, 0, this.zzd);
            this.zzd = 0;
        }

        private final void zzo(int i) throws IOException {
            if (this.zzc - this.zzd < i) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zza(byte b) throws IOException {
            if (this.zzd == this.zzc) {
                zze();
            }
            zzb(b);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, boolean z) throws IOException {
            zzo(11);
            zzl(i, 0);
            zzb(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc() throws IOException {
            if (this.zzd > 0) {
                zze();
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzd(int i, zzahm zzahmVar) throws IOException {
            zzj(1, 3);
            zzk(2, i);
            zzc(3, zzahmVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzf(int i, long j) throws IOException {
            zzo(18);
            zzl(i, 1);
            zzi(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzg(int i, int i2) throws IOException {
            zzo(14);
            zzl(i, 5);
            zzm(i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(int i, int i2) throws IOException {
            zzo(20);
            zzl(i, 0);
            if (i2 >= 0) {
                zzn(i2);
            } else {
                zzj(i2);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzi(int i) throws IOException {
            zzo(4);
            zzm(i);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzj(int i) throws IOException {
            if (i >= 0) {
                zzl(i);
            } else {
                zzh(i);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzk(int i, int i2) throws IOException {
            zzo(20);
            zzl(i, 0);
            zzn(i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzl(int i) throws IOException {
            zzo(5);
            zzn(i);
        }

        private final void zzc(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.zzc;
            int i4 = this.zzd;
            if (i3 - i4 >= i2) {
                System.arraycopy(bArr, i, this.zzb, i4, i2);
                this.zzd += i2;
            } else {
                int i5 = i3 - i4;
                System.arraycopy(bArr, i, this.zzb, i4, i5);
                int i6 = i + i5;
                i2 -= i5;
                this.zzd = this.zzc;
                this.zze += i5;
                zze();
                if (i2 <= this.zzc) {
                    System.arraycopy(bArr, i6, this.zzb, 0, i2);
                    this.zzd = i2;
                } else {
                    this.zzf.write(bArr, i6, i2);
                }
            }
            this.zze += i2;
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzj(int i, int i2) throws IOException {
            zzl((i << 3) | i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahn
        public final void zza(byte[] bArr, int i, int i2) throws IOException {
            zzc(bArr, i, i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(byte[] bArr, int i, int i2) throws IOException {
            zzl(i2);
            zzc(bArr, 0, i2);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzf(long j) throws IOException {
            zzo(8);
            zzi(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(int i, long j) throws IOException {
            zzo(20);
            zzl(i, 0);
            zzj(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(zzahm zzahmVar) throws IOException {
            zzl(zzahmVar.zzb());
            zzahmVar.zza(this);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(zzakk zzakkVar, zzalc zzalcVar) throws IOException {
            zzl(((zzahd) zzakkVar).zza(zzalcVar));
            zzalcVar.zza(zzakkVar, this.zza);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzh(long j) throws IOException {
            zzo(10);
            zzj(j);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, zzakk zzakkVar) throws IOException {
            zzj(1, 3);
            zzk(2, i);
            zzj(3, 2);
            zzc(zzakkVar);
            zzj(1, 4);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(int i, String str) throws IOException {
            zzj(i, 2);
            zzb(str);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(int i, zzahm zzahmVar) throws IOException {
            zzj(i, 2);
            zzb(zzahmVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzb(String str) throws IOException {
            int iZza;
            try {
                int length = str.length() * 3;
                int iZzh = zzaii.zzh(length);
                int i = iZzh + length;
                int i2 = this.zzc;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int iZza2 = zzaml.zza(str, bArr, 0, length);
                    zzl(iZza2);
                    zza(bArr, 0, iZza2);
                    return;
                }
                if (i > i2 - this.zzd) {
                    zze();
                }
                int iZzh2 = zzaii.zzh(str.length());
                int i3 = this.zzd;
                try {
                    if (iZzh2 == iZzh) {
                        int i4 = i3 + iZzh2;
                        this.zzd = i4;
                        int iZza3 = zzaml.zza(str, this.zzb, i4, this.zzc - i4);
                        this.zzd = i3;
                        iZza = (iZza3 - i3) - iZzh2;
                        zzn(iZza);
                        this.zzd = iZza3;
                    } else {
                        iZza = zzaml.zza(str);
                        zzn(iZza);
                        this.zzd = zzaml.zza(str, this.zzb, this.zzd, iZza);
                    }
                    this.zze += iZza;
                } catch (zzamp e) {
                    this.zze -= this.zzd - i3;
                    this.zzd = i3;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new zzd(e2);
                }
            } catch (zzamp e3) {
                zza(str, e3);
            }
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(int i, zzakk zzakkVar, zzalc zzalcVar) throws IOException {
            zzj(i, 2);
            zzb(zzakkVar, zzalcVar);
        }

        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaii
        public final void zzc(zzakk zzakkVar) throws IOException {
            zzl(zzakkVar.zzk());
            zzakkVar.zza(this);
        }
    }

    private zzaii() {
    }

    public static int zza(float f) {
        return 4;
    }

    public static int zzb(int i, int i2) {
        return zzh(i << 3) + 4;
    }

    public static int zzc(int i, int i2) {
        return zzh(i << 3) + zze(i2);
    }

    public static int zze(int i, int i2) {
        return zzh(i << 3) + zzh(zzm(i2));
    }

    public static int zzf(int i, int i2) {
        return zzh(i << 3) + zzh(i2);
    }

    public final void zzg(int i, long j) throws IOException {
        zzh(i, zzi(j));
    }

    public final void zzi(int i, int i2) throws IOException {
        zzk(i, zzm(i2));
    }

    public static int zza(long j) {
        return 8;
    }

    public static int zzb(int i, long j) {
        return zzh(i << 3) + zze(j);
    }

    public static int zzd(int i, int i2) {
        return zzh(i << 3) + 4;
    }

    public final void zzg(long j) throws IOException {
        zzh(zzi(j));
    }

    public static int zza(boolean z) {
        return 1;
    }

    public static int zzc(int i) {
        return zze(i);
    }

    public static int zzd(int i, long j) {
        return zzh(i << 3) + zze(zzi(j));
    }

    public static int zze(int i, long j) {
        return zzh(i << 3) + zze(j);
    }

    public static int zza(int i, boolean z) {
        return zzh(i << 3) + 1;
    }

    public static int zzb(long j) {
        return zze(j);
    }

    public static int zzc(int i, long j) {
        return zzh(i << 3) + 8;
    }

    public static int zza(byte[] bArr) {
        int length = bArr.length;
        return zzh(length) + length;
    }

    public static int zzb(int i, zzajo zzajoVar) {
        int iZzh = zzh(i << 3);
        int iZzb = zzajoVar.zzb();
        return iZzh + zzh(iZzb) + iZzb;
    }

    public static int zzd(long j) {
        return zze(zzi(j));
    }

    public static int zze(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static int zza(int i, zzahm zzahmVar) {
        int iZzh = zzh(i << 3);
        int iZzb = zzahmVar.zzb();
        return iZzh + zzh(iZzb) + iZzb;
    }

    public static int zzb(int i, zzakk zzakkVar, zzalc zzalcVar) {
        return zzh(i << 3) + zza(zzakkVar, zzalcVar);
    }

    public static int zza(zzahm zzahmVar) {
        int iZzb = zzahmVar.zzb();
        return zzh(iZzb) + iZzb;
    }

    public static int zzb(zzakk zzakkVar) {
        int iZzk = zzakkVar.zzk();
        return zzh(iZzk) + iZzk;
    }

    public static int zza(int i, double d) {
        return zzh(i << 3) + 8;
    }

    public static int zzb(int i, zzahm zzahmVar) {
        return (zzh(8) << 1) + zzf(2, i) + zza(3, zzahmVar);
    }

    public static int zza(int i, int i2) {
        return zzh(i << 3) + zze(i2);
    }

    public static int zza(int i) {
        return zze(i);
    }

    public static zzaii zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zza(int i, long j) {
        return zzh(i << 3) + 8;
    }

    public static int zza(int i, float f) {
        return zzh(i << 3) + 4;
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public static int zza(int i, zzakk zzakkVar, zzalc zzalcVar) {
        return (zzh(i << 3) << 1) + ((zzahd) zzakkVar).zza(zzalcVar);
    }

    public final void zzb(boolean z) throws IOException {
        zza(z ? (byte) 1 : (byte) 0);
    }

    @Deprecated
    public static int zza(zzakk zzakkVar) {
        return zzakkVar.zzk();
    }

    public final void zzb(int i, double d) throws IOException {
        zzf(i, Double.doubleToRawLongBits(d));
    }

    public static int zza(int i, zzajo zzajoVar) {
        return (zzh(8) << 1) + zzf(2, i) + zzb(3, zzajoVar);
    }

    public final void zzb(double d) throws IOException {
        zzf(Double.doubleToRawLongBits(d));
    }

    public final void zzb(int i, float f) throws IOException {
        zzg(i, Float.floatToRawIntBits(f));
    }

    public final void zzb(float f) throws IOException {
        zzi(Float.floatToRawIntBits(f));
    }

    public static int zza(zzajo zzajoVar) {
        int iZzb = zzajoVar.zzb();
        return zzh(iZzb) + iZzb;
    }

    public static int zza(int i, zzakk zzakkVar) {
        return (zzh(8) << 1) + zzf(2, i) + zzh(24) + zzb(zzakkVar);
    }

    public static int zza(zzakk zzakkVar, zzalc zzalcVar) {
        int iZza = ((zzahd) zzakkVar).zza(zzalcVar);
        return zzh(iZza) + iZza;
    }

    public static int zza(int i, String str) {
        return zzh(i << 3) + zza(str);
    }

    public static int zza(String str) {
        int length;
        try {
            length = zzaml.zza(str);
        } catch (zzamp unused) {
            length = str.getBytes(zzajc.zza).length;
        }
        return zzh(length) + length;
    }

    public static zzaii zza(OutputStream outputStream, int i) {
        return new zzc(outputStream, i);
    }

    public final void zza(String str, zzamp zzampVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzampVar);
        byte[] bytes = str.getBytes(zzajc.zza);
        try {
            zzl(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzd(e);
        }
    }
}
