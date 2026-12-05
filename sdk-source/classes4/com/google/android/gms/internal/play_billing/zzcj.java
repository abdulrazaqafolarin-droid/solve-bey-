package com.google.android.gms.internal.play_billing;

import com.google.android.gms.ads.RequestConfiguration;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
abstract class zzcj<V> extends zzde implements zzcy<V> {
    static final Object zza = new Object();
    static final zzcx zzb = new zzcx(zzci.class);
    static final boolean zzc;
    private static final zza zzd;
    volatile zzci.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    abstract class zza {
        public /* synthetic */ zza(zzcn zzcnVar) {
        }

        public abstract zzci.zzd zza(zzcj zzcjVar, zzci.zzd zzdVar);

        public abstract zze zzb(zzcj zzcjVar, zze zzeVar);

        public abstract void zzc(zze zzeVar, zze zzeVar2);

        public abstract void zzd(zze zzeVar, Thread thread);

        public abstract boolean zze(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2);

        public abstract boolean zzf(zzcj zzcjVar, Object obj, Object obj2);

        public abstract boolean zzg(zzcj zzcjVar, zze zzeVar, zze zzeVar2);
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza = AtomicReferenceFieldUpdater.newUpdater(zze.class, Thread.class, "thread");
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb = AtomicReferenceFieldUpdater.newUpdater(zze.class, zze.class, "next");
        private static final AtomicReferenceFieldUpdater<? super zzcj<?>, zze> zzc = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, zze.class, "waitersField");
        private static final AtomicReferenceFieldUpdater<? super zzcj<?>, zzci.zzd> zzd = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, zzci.zzd.class, "listenersField");
        private static final AtomicReferenceFieldUpdater<? super zzcj<?>, Object> zze = AtomicReferenceFieldUpdater.newUpdater(zzcj.class, Object.class, "valueField");

        private zzb() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zzci.zzd zza(zzcj zzcjVar, zzci.zzd zzdVar) {
            return zzd.getAndSet(zzcjVar, zzdVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zze zzb(zzcj zzcjVar, zze zzeVar) {
            return zzc.getAndSet(zzcjVar, zzeVar);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zzb.lazySet(zzeVar, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zza.lazySet(zzeVar, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zze(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            return zzck.zza(zzd, zzcjVar, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzf(zzcj zzcjVar, Object obj, Object obj2) {
            return zzck.zza(zze, zzcjVar, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzg(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            return zzck.zza(zzc, zzcjVar, zzeVar, zzeVar2);
        }

        public /* synthetic */ zzb(zzcn zzcnVar) {
            super(null);
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zzci.zzd zza(zzcj zzcjVar, zzci.zzd zzdVar) {
            zzci.zzd zzdVar2;
            synchronized (zzcjVar) {
                try {
                    zzdVar2 = zzcjVar.listenersField;
                    if (zzdVar2 != zzdVar) {
                        zzcjVar.listenersField = zzdVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zze zzb(zzcj zzcjVar, zze zzeVar) {
            zze zzeVar2;
            synchronized (zzcjVar) {
                try {
                    zzeVar2 = zzcjVar.waitersField;
                    if (zzeVar2 != zzeVar) {
                        zzcjVar.waitersField = zzeVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zzeVar.next = zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zzeVar.thread = thread;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zze(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.listenersField != zzdVar) {
                        return false;
                    }
                    zzcjVar.listenersField = zzdVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzf(zzcj zzcjVar, Object obj, Object obj2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.valueField != obj) {
                        return false;
                    }
                    zzcjVar.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzg(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            synchronized (zzcjVar) {
                try {
                    if (zzcjVar.waitersField != zzeVar) {
                        return false;
                    }
                    zzcjVar.waitersField = zzeVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(zzcn zzcnVar) {
            super(null);
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: com.google.android.gms.internal.play_billing.zzcm
                    @Override // java.security.PrivilegedExceptionAction
                    public final Object run() throws IllegalAccessException {
                        int i = zzcj.zzd.zzg;
                        for (Field field : Unsafe.class.getDeclaredFields()) {
                            field.setAccessible(true);
                            Object obj = field.get(null);
                            if (Unsafe.class.isInstance(obj)) {
                                return (Unsafe) Unsafe.class.cast(obj);
                            }
                        }
                        throw new NoSuchFieldError("the Unsafe");
                    }
                });
            }
            try {
                zzc = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("waitersField"));
                zzb = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("listenersField"));
                zzd = unsafe.objectFieldOffset(zzcj.class.getDeclaredField("valueField"));
                zze = unsafe.objectFieldOffset(zze.class.getDeclaredField("thread"));
                zzf = unsafe.objectFieldOffset(zze.class.getDeclaredField("next"));
                zza = unsafe;
            } catch (NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        }

        private zzd() {
            throw null;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zzci.zzd zza(zzcj zzcjVar, zzci.zzd zzdVar) {
            zzci.zzd zzdVar2;
            do {
                zzdVar2 = zzcjVar.listenersField;
                if (zzdVar == zzdVar2) {
                    break;
                }
            } while (!zze(zzcjVar, zzdVar2, zzdVar));
            return zzdVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final zze zzb(zzcj zzcjVar, zze zzeVar) {
            zze zzeVar2;
            do {
                zzeVar2 = zzcjVar.waitersField;
                if (zzeVar == zzeVar2) {
                    break;
                }
            } while (!zzg(zzcjVar, zzeVar2, zzeVar));
            return zzeVar2;
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzc(zze zzeVar, zze zzeVar2) {
            zza.putObject(zzeVar, zzf, zzeVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final void zzd(zze zzeVar, Thread thread) {
            zza.putObject(zzeVar, zze, thread);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zze(zzcj zzcjVar, zzci.zzd zzdVar, zzci.zzd zzdVar2) {
            return zzcl.zza(zza, zzcjVar, zzb, zzdVar, zzdVar2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzf(zzcj zzcjVar, Object obj, Object obj2) {
            return zzcl.zza(zza, zzcjVar, zzd, obj, obj2);
        }

        @Override // com.google.android.gms.internal.play_billing.zzcj.zza
        public final boolean zzg(zzcj zzcjVar, zze zzeVar, zze zzeVar2) {
            return zzcl.zza(zza, zzcjVar, zzc, zzeVar, zzeVar2);
        }

        public /* synthetic */ zzd(zzcn zzcnVar) {
            super(null);
        }
    }

    /* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze(boolean z) {
        }

        public zze() {
            zzcj.zzn(this, Thread.currentThread());
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zza zzcVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        zzc = z;
        String property = System.getProperty("java.runtime.name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        zzcn zzcnVar = null;
        if (property == null || property.contains("Android")) {
            try {
                zzcVar = new zzd(zzcnVar);
            } catch (Error | Exception e) {
                try {
                    th = e;
                    th2 = null;
                    zzcVar = new zzb(zzcnVar);
                } catch (Error | Exception e2) {
                    th = e;
                    th2 = e2;
                    zzcVar = new zzc(zzcnVar);
                }
            }
        } else {
            try {
                zzcVar = new zzb(zzcnVar);
            } catch (NoClassDefFoundError unused2) {
                zzcVar = new zzc(zzcnVar);
            }
        }
        th2 = null;
        th = null;
        zzd = zzcVar;
        if (th2 != null) {
            zzcx zzcxVar = zzb;
            Logger loggerZza = zzcxVar.zza();
            Level level = Level.SEVERE;
            loggerZza.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th);
            zzcxVar.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    private final void zza(zze zzeVar) {
        zzeVar.thread = null;
        while (true) {
            zze zzeVar2 = this.waitersField;
            if (zzeVar2 != zze.zza) {
                zze zzeVar3 = null;
                while (zzeVar2 != null) {
                    zze zzeVar4 = zzeVar2.next;
                    if (zzeVar2.thread != null) {
                        zzeVar3 = zzeVar2;
                    } else if (zzeVar3 != null) {
                        zzeVar3.next = zzeVar4;
                        if (zzeVar3.thread == null) {
                        }
                    } else if (!zzd.zzg(this, zzeVar2, zzeVar4)) {
                    }
                    zzeVar2 = zzeVar4;
                }
                return;
            }
            return;
        }
    }

    public static /* synthetic */ void zzn(zze zzeVar, Thread thread) {
        zzd.zzd(zzeVar, thread);
    }

    public static boolean zzq(zzcj zzcjVar, Object obj, Object obj2) {
        return zzd.zzf(zzcjVar, obj, obj2);
    }

    public final zzci.zzd zzk(zzci.zzd zzdVar) {
        return zzd.zza(this, zzdVar);
    }

    public final Object zzl() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.valueField;
        if ((obj2 != null) && zzci.zzh(obj2)) {
            return zzci.zzc(obj2);
        }
        zze zzeVar = this.waitersField;
        if (zzeVar != zze.zza) {
            zze zzeVar2 = new zze();
            do {
                zza zzaVar = zzd;
                zzaVar.zzc(zzeVar2, zzeVar);
                if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            zza(zzeVar2);
                            throw new InterruptedException();
                        }
                        obj = this.valueField;
                    } while (!((obj != null) & zzci.zzh(obj)));
                    return zzci.zzc(obj);
                }
                zzeVar = this.waitersField;
            } while (zzeVar != zze.zza);
        }
        Object obj3 = this.valueField;
        Objects.requireNonNull(obj3);
        return zzci.zzc(obj3);
    }

    public final Object zzm(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.valueField;
        boolean z = true;
        if ((obj != null) && zzci.zzh(obj)) {
            return zzci.zzc(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            zze zzeVar = this.waitersField;
            if (zzeVar != zze.zza) {
                zze zzeVar2 = new zze();
                while (true) {
                    zza zzaVar = zzd;
                    zzaVar.zzc(zzeVar2, zzeVar);
                    if (zzaVar.zzg(this, zzeVar, zzeVar2)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                zza(zzeVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.valueField;
                            if ((obj2 != null) && zzci.zzh(obj2)) {
                                return zzci.zzc(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        zza(zzeVar2);
                        break;
                    }
                    zzeVar = this.waitersField;
                    if (zzeVar == zze.zza) {
                    }
                }
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzci.zzc(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.valueField;
            if ((obj4 != null) && zzci.zzh(obj4)) {
                return zzci.zzc(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    public final void zzo() {
        for (zze zzeVarZzb = zzd.zzb(this, zze.zza); zzeVarZzb != null; zzeVarZzb = zzeVarZzb.next) {
            Thread thread = zzeVarZzb.thread;
            if (thread != null) {
                zzeVarZzb.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final boolean zzp(zzci.zzd zzdVar, zzci.zzd zzdVar2) {
        return zzd.zze(this, zzdVar, zzdVar2);
    }
}
