package com.bumptech.glide.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class GlideSuppliers {

    public interface GlideSupplier<T> {
        T get();
    }

    public static <T> GlideSupplier<T> memorize(final GlideSupplier<T> glideSupplier) {
        return new GlideSupplier<T>() { // from class: com.bumptech.glide.util.GlideSuppliers.1
            public volatile T a;

            @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
            public T get() {
                if (this.a == null) {
                    synchronized (this) {
                        try {
                            if (this.a == null) {
                                this.a = (T) Preconditions.checkNotNull(glideSupplier.get());
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return this.a;
            }
        };
    }
}
