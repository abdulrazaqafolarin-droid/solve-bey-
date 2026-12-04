package com.mathsolvenow.libbase.callback.livedata;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ShortLiveData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/libbase/callback/livedata/ShortLiveData;", "Landroidx/lifecycle/MutableLiveData;", "", "<init>", "()V", "getValue", "()Ljava/lang/Short;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShortLiveData extends MutableLiveData<Short> {
    @NotNull
    public Short getValue() {
        Short sh = (Short) super/*androidx.lifecycle.LiveData*/.getValue();
        return Short.valueOf(sh != null ? sh.shortValue() : (short) 0);
    }
}
