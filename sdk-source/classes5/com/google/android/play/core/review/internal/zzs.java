package com.google.android.play.core.review.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class zzs implements ServiceConnection {
    public final /* synthetic */ zzt a;

    public /* synthetic */ zzs(zzt zztVar, zzr zzrVar) {
        this.a = zztVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.b.zzd("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        zzt zztVar = this.a;
        zztVar.zzc().post(new zzp(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.b.zzd("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        zzt zztVar = this.a;
        zztVar.zzc().post(new zzq(this));
    }
}
