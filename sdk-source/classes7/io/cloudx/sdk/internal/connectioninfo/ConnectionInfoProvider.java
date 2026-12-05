package io.cloudx.sdk.internal.connectioninfo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProvider;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProviderKt;
import io.cloudx.sdk.internal.connectioninfo.ConnectionInfoProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConnectionInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider;", "", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/telephony/TelephonyManager;", "telephonyManager", "", "hasTelephony", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "buildInfo", "<init>", "(Landroid/net/ConnectivityManager;Landroid/telephony/TelephonyManager;ZLio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;)V", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfo;", "getConnectionInfo", "()Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfo;", "c", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionType;", "b", "()Lio/cloudx/sdk/internal/connectioninfo/ConnectionType;", "a", "Landroid/net/ConnectivityManager;", "Landroid/telephony/TelephonyManager;", "Z", "d", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectionInfoProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final CloudXLogger e = CXLogger.INSTANCE.forComponent("ConnectionInfoProvider");

    @NotNull
    public static final ContextSingleton<ConnectionInfoProvider> f = new ContextSingleton<>(new Function1() { // from class: y1.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ConnectionInfoProvider.d((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final TelephonyManager telephonyManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean hasTelephony;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BuildInfoProvider buildInfo;

    /* JADX INFO: compiled from: ConnectionInfoProvider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider$Companion;", "", "<init>", "()V", "logger", "Lio/cloudx/sdk/CloudXLogger;", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionInfoProvider;", "instance", "context", "Landroid/content/Context;", "create", "buildInfo", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ ConnectionInfoProvider create$default(Companion companion, Context context, BuildInfoProvider buildInfoProvider, int i, Object obj) {
            if ((i & 2) != 0) {
                buildInfoProvider = BuildInfoProviderKt.BuildInfoProvider();
            }
            return companion.create(context, buildInfoProvider);
        }

        @NotNull
        public final ConnectionInfoProvider create(@NotNull Context context, @NotNull BuildInfoProvider buildInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
            TelephonyManager telephonyManager = null;
            if (zHasSystemFeature) {
                try {
                    Object systemService2 = context.getSystemService("phone");
                    Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    telephonyManager = (TelephonyManager) systemService2;
                } catch (Exception e) {
                    ConnectionInfoProvider.e.w("Telephony feature present but service unavailable", e);
                }
            }
            return new ConnectionInfoProvider(connectivityManager, telephonyManager, zHasSystemFeature, buildInfo);
        }

        @NotNull
        public final ConnectionInfoProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (ConnectionInfoProvider) ConnectionInfoProvider.f.get(context);
        }

        public Companion() {
        }
    }

    public ConnectionInfoProvider(@NotNull ConnectivityManager connectivityManager, @Nullable TelephonyManager telephonyManager, boolean z, @NotNull BuildInfoProvider buildInfo) {
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        this.connectivityManager = connectivityManager;
        this.telephonyManager = telephonyManager;
        this.hasTelephony = z;
        this.buildInfo = buildInfo;
    }

    public static final ConnectionInfoProvider d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.create(context, BuildInfoProviderKt.BuildInfoProvider());
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public final ConnectionType b() {
        if (!this.hasTelephony || this.telephonyManager == null) {
            return ConnectionType.MobileUnknown;
        }
        try {
            return ConnectionType.INSTANCE.fromNetworkType(this.buildInfo.isAtLeastNougat() ? this.telephonyManager.getDataNetworkType() : this.telephonyManager.getNetworkType());
        } catch (SecurityException e2) {
            e.e("Missing permission for telephony data", e2);
            return ConnectionType.MobileUnknown;
        } catch (Exception e3) {
            e.e("Error getting mobile network type", e3);
            return ConnectionType.MobileUnknown;
        }
    }

    public final ConnectionInfo c() {
        ConnectionType connectionTypeB;
        Network activeNetwork = this.connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            CloudXLogger.DefaultImpls.d$default(e, "No active network", null, 2, null);
            return null;
        }
        NetworkCapabilities networkCapabilities = this.connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            CloudXLogger.DefaultImpls.d$default(e, "No network capabilities for active network", null, 2, null);
            return null;
        }
        if (!networkCapabilities.hasCapability(12)) {
            CloudXLogger.DefaultImpls.d$default(e, "Network lacks internet capability", null, 2, null);
            return null;
        }
        if (!networkCapabilities.hasCapability(16)) {
            CloudXLogger.DefaultImpls.d$default(e, "Network not yet validated (may be captive portal or initial connection)", null, 2, null);
        }
        if (networkCapabilities.hasTransport(1)) {
            connectionTypeB = ConnectionType.WIFI;
        } else if (networkCapabilities.hasTransport(3)) {
            connectionTypeB = ConnectionType.Ethernet;
        } else {
            connectionTypeB = networkCapabilities.hasTransport(0) ? b() : ConnectionType.Unknown;
        }
        return new ConnectionInfo(connectionTypeB);
    }

    @Nullable
    public final ConnectionInfo getConnectionInfo() {
        try {
            return c();
        } catch (SecurityException e2) {
            e.e("Missing permission to access network state", e2);
            return null;
        } catch (Exception e3) {
            e.e("Error getting connection info: " + e3.getClass().getSimpleName(), e3);
            return null;
        }
    }
}
