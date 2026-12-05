package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class EventStoreModule_PackageNameFactory implements Factory<String> {
    public final Provider<Context> a;

    public EventStoreModule_PackageNameFactory(Provider<Context> provider) {
        this.a = provider;
    }

    public static EventStoreModule_PackageNameFactory create(Provider<Context> provider) {
        return new EventStoreModule_PackageNameFactory(provider);
    }

    public static String packageName(Context context) {
        return (String) Preconditions.checkNotNull(EventStoreModule.b(context), "Cannot return null from a non-@Nullable @Provides method");
    }

    public String get() {
        return packageName((Context) this.a.get());
    }
}
