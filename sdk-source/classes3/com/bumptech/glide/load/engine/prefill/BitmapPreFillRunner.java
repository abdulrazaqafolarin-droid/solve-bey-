package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Util;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class BitmapPreFillRunner implements Runnable {
    public static final Clock i = new Clock();
    public static final long j = TimeUnit.SECONDS.toMillis(1);
    public final BitmapPool a;
    public final MemoryCache b;
    public final PreFillQueue c;
    public final Clock d;
    public final Set<PreFillType> e;
    public final Handler f;
    public long g;
    public boolean h;

    @VisibleForTesting
    public static class Clock {
        public long a() {
            return SystemClock.currentThreadTimeMillis();
        }
    }

    public static final class UniqueKey implements Key {
        @Override // com.bumptech.glide.load.Key
        public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
            throw new UnsupportedOperationException();
        }
    }

    public BitmapPreFillRunner(BitmapPool bitmapPool, MemoryCache memoryCache, PreFillQueue preFillQueue) {
        this(bitmapPool, memoryCache, preFillQueue, i, new Handler(Looper.getMainLooper()));
    }

    @VisibleForTesting
    public boolean a() {
        Bitmap bitmapCreateBitmap;
        long jA = this.d.a();
        while (!this.c.a() && !e(jA)) {
            PreFillType preFillTypeB = this.c.b();
            if (this.e.contains(preFillTypeB)) {
                bitmapCreateBitmap = Bitmap.createBitmap(preFillTypeB.d(), preFillTypeB.b(), preFillTypeB.a());
            } else {
                this.e.add(preFillTypeB);
                bitmapCreateBitmap = this.a.getDirty(preFillTypeB.d(), preFillTypeB.b(), preFillTypeB.a());
            }
            int bitmapByteSize = Util.getBitmapByteSize(bitmapCreateBitmap);
            if (c() >= bitmapByteSize) {
                this.b.put(new UniqueKey(), BitmapResource.obtain(bitmapCreateBitmap, this.a));
            } else {
                this.a.put(bitmapCreateBitmap);
            }
            if (Log.isLoggable("PreFillRunner", 3)) {
                Log.d("PreFillRunner", "allocated [" + preFillTypeB.d() + "x" + preFillTypeB.b() + "] " + preFillTypeB.a() + " size: " + bitmapByteSize);
            }
        }
        return (this.h || this.c.a()) ? false : true;
    }

    public void b() {
        this.h = true;
    }

    public final long c() {
        return this.b.getMaxSize() - this.b.getCurrentSize();
    }

    public final long d() {
        long j2 = this.g;
        this.g = Math.min(4 * j2, j);
        return j2;
    }

    public final boolean e(long j2) {
        return this.d.a() - j2 >= 32;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a()) {
            this.f.postDelayed(this, d());
        }
    }

    @VisibleForTesting
    public BitmapPreFillRunner(BitmapPool bitmapPool, MemoryCache memoryCache, PreFillQueue preFillQueue, Clock clock, Handler handler) {
        this.e = new HashSet();
        this.g = 40L;
        this.a = bitmapPool;
        this.b = memoryCache;
        this.c = preFillQueue;
        this.d = clock;
        this.f = handler;
    }
}
