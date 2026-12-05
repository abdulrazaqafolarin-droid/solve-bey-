package com.azure.core.util.polling;

import com.azure.core.http.HttpResponse;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class l implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((HttpResponse) obj).getBodyAsByteArray();
    }
}
