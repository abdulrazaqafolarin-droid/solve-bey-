package com.google.android.datatransport.runtime.time;

import com.google.android.datatransport.runtime.dagger.Module;
import com.google.android.datatransport.runtime.dagger.Provides;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Module
public abstract class TimeModule {
    @Provides
    @WallTime
    public static Clock a() {
        return new WallTimeClock();
    }

    @Provides
    @Monotonic
    public static Clock b() {
        return new UptimeClock();
    }
}
