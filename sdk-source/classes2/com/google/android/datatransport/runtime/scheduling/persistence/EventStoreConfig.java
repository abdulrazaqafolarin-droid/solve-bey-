package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@AutoValue
abstract class EventStoreConfig {
    public static final EventStoreConfig a = a().f(10485760).d(200).b(10000).c(604800000).e(81920).a();

    @AutoValue.Builder
    public static abstract class Builder {
        public abstract EventStoreConfig a();

        public abstract Builder b(int i2);

        public abstract Builder c(long j2);

        public abstract Builder d(int i2);

        public abstract Builder e(int i2);

        public abstract Builder f(long j2);
    }

    public static Builder a() {
        return new AutoValue_EventStoreConfig.Builder();
    }

    public abstract int b();

    public abstract long c();

    public abstract int d();

    public abstract int e();

    public abstract long f();
}
