package com.qonversion.android.sdk.internal;

import dagger.internal.Factory;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class QHandledPurchasesCache_Factory implements Factory<QHandledPurchasesCache> {
    private static final QHandledPurchasesCache_Factory INSTANCE = new QHandledPurchasesCache_Factory();

    public static QHandledPurchasesCache_Factory create() {
        return INSTANCE;
    }

    public static QHandledPurchasesCache newInstance() {
        return new QHandledPurchasesCache();
    }

    @Override // javax.inject.Provider
    public QHandledPurchasesCache get() {
        return new QHandledPurchasesCache();
    }
}
