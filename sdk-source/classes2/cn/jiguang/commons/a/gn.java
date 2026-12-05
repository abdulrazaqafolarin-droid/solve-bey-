package cn.jiguang.commons.a;

import android.net.ConnectivityManager;
import android.net.Network;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class gn extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ JSONObject c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ ConnectivityManager f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ gl f158g;

    public gn(gl glVar, String str, String str2, JSONObject jSONObject, String str3, String str4, ConnectivityManager connectivityManager) {
        this.f158g = glVar;
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
        this.d = str3;
        this.e = str4;
        this.f = connectivityManager;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        try {
            try {
                di.a("JUaidManager", "net avail");
                ec.b().a((Object) 1049);
                this.f158g.a(network, this.a, this.b, this.c, this.d, this.e);
            } finally {
                this.f.unregisterNetworkCallback(this);
            }
        } catch (Throwable unused) {
            gl glVar = this.f158g;
            gl.e();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        try {
            try {
                di.a("JUaidManager", "Network unavailable");
                this.f158g.b(this.a, this.b, this.c, this.d, this.e);
                ec.b().a((Object) 1050);
            } catch (Throwable unused) {
                gl glVar = this.f158g;
                gl.e();
            }
        } finally {
            this.f.unregisterNetworkCallback(this);
        }
    }
}
