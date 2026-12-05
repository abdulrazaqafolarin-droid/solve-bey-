package com.unity3d.scar.adapter.common.signals;

import com.unity3d.scar.adapter.common.DispatchGroup;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SignalCallbackListener<T> implements ISignalCallbackListener<T> {
    public DispatchGroup a;
    public SignalsStorage<T> b;
    public SignalsResult c;

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsResult signalsResult) {
        this(dispatchGroup, null, signalsResult);
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
    public void onFailure(String str) {
        this.c.setErrorMessage(str);
        this.a.leave();
    }

    @Override // com.unity3d.scar.adapter.common.signals.ISignalCallbackListener
    public void onSuccess(String str, String str2, T t) {
        this.c.addToSignalsMap(str, str2);
        SignalsStorage<T> signalsStorage = this.b;
        if (signalsStorage != null) {
            signalsStorage.put(str, t);
        }
        this.a.leave();
    }

    public SignalCallbackListener(DispatchGroup dispatchGroup, SignalsStorage<T> signalsStorage, SignalsResult signalsResult) {
        this.a = dispatchGroup;
        this.b = signalsStorage;
        this.c = signalsResult;
    }
}
