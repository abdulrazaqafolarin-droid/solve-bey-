package com.mathsolvenow.libbase.network.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.mathsolvenow.libbase.network.NetworkUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NetworkStateReceive.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/libbase/network/manager/NetworkStateReceive;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "isInit", "", "()Z", "setInit", "(Z)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateReceive extends BroadcastReceiver {
    private boolean isInit = true;

    /* JADX INFO: renamed from: isInit, reason: from getter */
    public final boolean getIsInit() {
        return this.isInit;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            if (!this.isInit) {
                if (NetworkUtil.isNetworkAvailable(context)) {
                    NetworkStateManager.Companion companion = NetworkStateManager.INSTANCE;
                    NetState netState = (NetState) companion.getInstance().getMNetworkStateCallback().getValue();
                    if (netState != null) {
                        if (netState.getIsSuccess()) {
                            return;
                        }
                        companion.getInstance().getMNetworkStateCallback().setValue(new NetState(true));
                        return;
                    }
                    companion.getInstance().getMNetworkStateCallback().setValue(new NetState(true));
                } else {
                    NetworkStateManager.Companion companion2 = NetworkStateManager.INSTANCE;
                    NetState netState2 = (NetState) companion2.getInstance().getMNetworkStateCallback().getValue();
                    if (netState2 != null) {
                        if (netState2.getIsSuccess()) {
                            companion2.getInstance().getMNetworkStateCallback().setValue(new NetState(false));
                            return;
                        }
                        return;
                    }
                    companion2.getInstance().getMNetworkStateCallback().setValue(new NetState(false));
                }
            }
            this.isInit = false;
        }
    }

    public final void setInit(boolean z) {
        this.isInit = z;
    }
}
