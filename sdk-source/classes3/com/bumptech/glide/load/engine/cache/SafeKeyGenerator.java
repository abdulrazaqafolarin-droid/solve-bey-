package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class SafeKeyGenerator {
    public final LruCache<Key, String> a = new LruCache<>(1000);
    public final Pools.Pool<PoolableDigestContainer> b = FactoryPools.threadSafe(10, new FactoryPools.Factory<PoolableDigestContainer>() { // from class: com.bumptech.glide.load.engine.cache.SafeKeyGenerator.1
        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoolableDigestContainer create() {
            try {
                return new PoolableDigestContainer(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    });

    public static final class PoolableDigestContainer implements FactoryPools.Poolable {
        public final MessageDigest a;
        public final StateVerifier b = StateVerifier.newInstance();

        public PoolableDigestContainer(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
        @NonNull
        public StateVerifier getVerifier() {
            return this.b;
        }
    }

    public final String a(Key key) {
        PoolableDigestContainer poolableDigestContainer = (PoolableDigestContainer) Preconditions.checkNotNull(this.b.acquire());
        try {
            key.updateDiskCacheKey(poolableDigestContainer.a);
            return Util.sha256BytesToHex(poolableDigestContainer.a.digest());
        } finally {
            this.b.release(poolableDigestContainer);
        }
    }

    public String getSafeKey(Key key) {
        String strA;
        synchronized (this.a) {
            strA = this.a.get(key);
        }
        if (strA == null) {
            strA = a(key);
        }
        synchronized (this.a) {
            this.a.put(key, strA);
        }
        return strA;
    }
}
