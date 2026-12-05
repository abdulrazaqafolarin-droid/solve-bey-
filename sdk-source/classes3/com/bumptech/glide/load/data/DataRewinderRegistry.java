package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DataRewinderRegistry {
    public static final DataRewinder.Factory<?> b = new DataRewinder.Factory<Object>() { // from class: com.bumptech.glide.load.data.DataRewinderRegistry.1
        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        @NonNull
        public DataRewinder<Object> build(@NonNull Object obj) {
            return new DefaultRewinder(obj);
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        @NonNull
        public Class<Object> getDataClass() {
            throw new UnsupportedOperationException("Not implemented");
        }
    };
    public final Map<Class<?>, DataRewinder.Factory<?>> a = new HashMap();

    @NonNull
    public synchronized <T> DataRewinder<T> build(@NonNull T t2) {
        DataRewinder.Factory<?> factory;
        try {
            Preconditions.checkNotNull(t2);
            factory = this.a.get(t2.getClass());
            if (factory == null) {
                for (DataRewinder.Factory<?> factory2 : this.a.values()) {
                    if (factory2.getDataClass().isAssignableFrom(t2.getClass())) {
                        factory = factory2;
                        break;
                    }
                }
            }
            if (factory == null) {
                factory = b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (DataRewinder<T>) factory.build(t2);
    }

    public synchronized void register(@NonNull DataRewinder.Factory<?> factory) {
        this.a.put(factory.getDataClass(), factory);
    }

    public static final class DefaultRewinder implements DataRewinder<Object> {
        public final Object a;

        public DefaultRewinder(@NonNull Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        @NonNull
        public Object rewindAndGet() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public void cleanup() {
        }
    }
}
