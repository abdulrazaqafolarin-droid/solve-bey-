package com.mathsolvenow.libbase.network.manager;

import com.mathsolvenow.libbase.callback.livedata.event.EventLiveData;
import com.mathsolvenow.libbase.network.manager.NetworkStateManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NetworkStateManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/libbase/network/manager/NetworkStateManager;", "", "<init>", "()V", "mNetworkStateCallback", "Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "Lcom/mathsolvenow/libbase/network/manager/NetState;", "getMNetworkStateCallback", "()Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "Companion", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<NetworkStateManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: q0.a
        public final Object invoke() {
            return NetworkStateManager.instance_delegate$lambda$0();
        }
    });

    @NotNull
    private final EventLiveData<NetState> mNetworkStateCallback = new EventLiveData<>();

    /* JADX INFO: compiled from: NetworkStateManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/libbase/network/manager/NetworkStateManager$Companion;", "", "<init>", "()V", "instance", "Lcom/mathsolvenow/libbase/network/manager/NetworkStateManager;", "getInstance", "()Lcom/mathsolvenow/libbase/network/manager/NetworkStateManager;", "instance$delegate", "Lkotlin/Lazy;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final NetworkStateManager getInstance() {
            return (NetworkStateManager) NetworkStateManager.instance$delegate.getValue();
        }

        private Companion() {
        }
    }

    private NetworkStateManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkStateManager instance_delegate$lambda$0() {
        return new NetworkStateManager();
    }

    @NotNull
    public final EventLiveData<NetState> getMNetworkStateCallback() {
        return this.mNetworkStateCallback;
    }
}
