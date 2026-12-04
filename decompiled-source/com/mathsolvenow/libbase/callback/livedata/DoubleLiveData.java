package com.mathsolvenow.libbase.callback.livedata;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DoubleLiveData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/libbase/callback/livedata/DoubleLiveData;", "Landroidx/lifecycle/MutableLiveData;", "", "<init>", "()V", "getValue", "()Ljava/lang/Double;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DoubleLiveData extends MutableLiveData<Double> {
    @NotNull
    /* JADX INFO: renamed from: getValue, reason: merged with bridge method [inline-methods] */
    public Double m9getValue() {
        Double d = (Double) super/*androidx.lifecycle.LiveData*/.getValue();
        return Double.valueOf(d != null ? d.doubleValue() : 0.0d);
    }
}
