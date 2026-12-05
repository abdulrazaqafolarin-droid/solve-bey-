package cn.jiguang.aa;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.d;
import cn.jiguang.r.f;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@TargetApi(21)
public class a extends ConnectivityManager.NetworkCallback {
    private NetworkRequest a;
    private boolean b;

    /* JADX INFO: renamed from: cn.jiguang.aa.a$a, reason: collision with other inner class name */
    public static final class C0009a {
        private static final a a = new a();
    }

    private a() {
        this.b = false;
        try {
            this.a = new NetworkRequest.Builder().build();
        } catch (Throwable th) {
            f.i("ConnectionStateMonitor", "init network request error, " + th.getMessage());
        }
    }

    public static a a() {
        return C0009a.a;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        String str;
        String string = "";
        if (network != null) {
            try {
                string = network.toString();
            } catch (Throwable th) {
                f.i("ConnectionStateMonitor", "[onAvailable] error, " + th.getMessage());
                return;
            }
        }
        f.c("ConnectionStateMonitor", "[onAvailable] network is connected, netId: " + string);
        Context contextA = d.a(null);
        if (contextA == null) {
            f.c("ConnectionStateMonitor", "[onAvailable] context is null, can not handle network change event");
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) contextA.getSystemService("connectivity");
        if (connectivityManager != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0))) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("connected", true);
                JCoreManager.onEvent(contextA, "", 80, null, bundle, new Object[0]);
                return;
            } else {
                str = "[onAvailable] capabilities:" + networkCapabilities;
            }
        } else {
            str = "[onAvailable] connectivityManager null";
        }
        f.i("ConnectionStateMonitor", str);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        String string = "";
        if (network != null) {
            try {
                string = network.toString();
            } catch (Throwable th) {
                f.i("ConnectionStateMonitor", "[onLost] error, " + th.getMessage());
                return;
            }
        }
        f.j("ConnectionStateMonitor", "[onLost] network is disconnected, netId: " + string);
        Context contextA = d.a(null);
        if (contextA == null) {
            f.c("ConnectionStateMonitor", "[onLost] context is null, can not handle network change event");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("connected", false);
        JCoreManager.onEvent(contextA, "", 80, null, bundle, new Object[0]);
    }

    public void a(Context context) {
        if (context == null || this.a == null || this.b) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(this.a, this);
                this.b = true;
                f.c("ConnectionStateMonitor", "start network listen...");
            }
        } catch (Throwable th) {
            f.i("ConnectionStateMonitor", "enable connectivity error, " + th.getMessage());
        }
    }
}
