package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class Jobs {
    public final Map<Key, EngineJob<?>> a = new HashMap();
    public final Map<Key, EngineJob<?>> b = new HashMap();

    public EngineJob<?> a(Key key, boolean z2) {
        return b(z2).get(key);
    }

    public final Map<Key, EngineJob<?>> b(boolean z2) {
        return z2 ? this.b : this.a;
    }

    public void c(Key key, EngineJob<?> engineJob) {
        b(engineJob.m()).put(key, engineJob);
    }

    public void d(Key key, EngineJob<?> engineJob) {
        Map<Key, EngineJob<?>> mapB = b(engineJob.m());
        if (engineJob.equals(mapB.get(key))) {
            mapB.remove(key);
        }
    }
}
