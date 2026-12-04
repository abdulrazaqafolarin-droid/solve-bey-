package com.mathsolvenow.libbase.callback.livedata;

import androidx.lifecycle.MutableLiveData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StringLiveData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/libbase/callback/livedata/StringLiveData;", "Landroidx/lifecycle/MutableLiveData;", "", "<init>", "()V", "getValue", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringLiveData extends MutableLiveData<String> {
    @NotNull
    public String getValue() {
        String str = (String) super/*androidx.lifecycle.LiveData*/.getValue();
        return str == null ? "" : str;
    }
}
