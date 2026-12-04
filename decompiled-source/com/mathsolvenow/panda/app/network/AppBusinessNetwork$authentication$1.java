package com.mathsolvenow.panda.app.network;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: AppBusinessNetwork.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class AppBusinessNetwork$authentication$1 extends FunctionReferenceImpl implements Function1<HttpUrl, Boolean> {
    public AppBusinessNetwork$authentication$1(Object obj) {
        super(1, obj, AppBusinessNetwork.class, "firebaseService", "firebaseService(Lokhttp3/HttpUrl;)Z", 0);
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(HttpUrl httpUrl) {
        Intrinsics.checkNotNullParameter(httpUrl, "p0");
        return Boolean.valueOf(((AppBusinessNetwork) ((CallableReference) this).receiver).n(httpUrl));
    }
}
