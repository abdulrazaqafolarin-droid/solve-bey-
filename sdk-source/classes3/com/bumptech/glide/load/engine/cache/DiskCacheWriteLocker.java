package com.bumptech.glide.load.engine.cache;

import com.bumptech.glide.util.Preconditions;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class DiskCacheWriteLocker {
    public final Map<String, WriteLock> a = new HashMap();
    public final WriteLockPool b = new WriteLockPool();

    public static class WriteLock {
        public final Lock a = new ReentrantLock();
        public int b;
    }

    public static class WriteLockPool {
        public final Queue<WriteLock> a = new ArrayDeque();

        public WriteLock a() {
            WriteLock writeLockPoll;
            synchronized (this.a) {
                writeLockPoll = this.a.poll();
            }
            return writeLockPoll == null ? new WriteLock() : writeLockPoll;
        }

        public void b(WriteLock writeLock) {
            synchronized (this.a) {
                try {
                    if (this.a.size() < 10) {
                        this.a.offer(writeLock);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a(String str) {
        WriteLock writeLockA;
        synchronized (this) {
            try {
                writeLockA = this.a.get(str);
                if (writeLockA == null) {
                    writeLockA = this.b.a();
                    this.a.put(str, writeLockA);
                }
                writeLockA.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        writeLockA.a.lock();
    }

    public void b(String str) {
        WriteLock writeLock;
        synchronized (this) {
            try {
                writeLock = (WriteLock) Preconditions.checkNotNull(this.a.get(str));
                int i = writeLock.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + writeLock.b);
                }
                int i2 = i - 1;
                writeLock.b = i2;
                if (i2 == 0) {
                    WriteLock writeLockRemove = this.a.remove(str);
                    if (!writeLockRemove.equals(writeLock)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + writeLock + ", but actually removed: " + writeLockRemove + ", safeKey: " + str);
                    }
                    this.b.b(writeLockRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        writeLock.a.unlock();
    }
}
