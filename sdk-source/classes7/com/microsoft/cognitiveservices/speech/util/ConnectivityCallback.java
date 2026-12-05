package com.microsoft.cognitiveservices.speech.util;

import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@TargetApi(24)
class ConnectivityCallback extends ConnectivityManager.NetworkCallback {
    public final HttpClient a;
    public boolean b;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        boolean z = !networkCapabilities.hasCapability(11);
        if (z != this.b) {
            this.b = z;
            this.a.onCostChange(z);
        }
    }
}
