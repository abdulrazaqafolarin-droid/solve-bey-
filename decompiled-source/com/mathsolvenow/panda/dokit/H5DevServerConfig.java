package com.mathsolvenow.panda.dokit;

import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: H5DevServerConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR$\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001c\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/dokit/H5DevServerConfig;", "", "<init>", "()V", "", AppWebPayload.PRESENTATION_PAGE, MBridgeConstans.DYNAMIC_VIEW_WX_QUERY, "devUrlOrNull", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "DEFAULT_PORT", "I", "", "value", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled", "getIp", "()Ljava/lang/String;", "setIp", "(Ljava/lang/String;)V", "ip", "getPort", "()I", "setPort", "(I)V", "port", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH5DevServerConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H5DevServerConfig.kt\ncom/mathsolvenow/panda/dokit/H5DevServerConfig\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
public final class H5DevServerConfig {
    public static final int DEFAULT_PORT = 5713;

    @NotNull
    public static final H5DevServerConfig INSTANCE = new H5DevServerConfig();

    public static /* synthetic */ String devUrlOrNull$default(H5DevServerConfig h5DevServerConfig, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return h5DevServerConfig.devUrlOrNull(str, str2);
    }

    @Nullable
    public final String devUrlOrNull(@NotNull String page, @NotNull String query) {
        Intrinsics.checkNotNullParameter(page, AppWebPayload.PRESENTATION_PAGE);
        Intrinsics.checkNotNullParameter(query, MBridgeConstans.DYNAMIC_VIEW_WX_QUERY);
        return null;
    }

    public final boolean getEnabled() {
        return false;
    }

    @NotNull
    public final String getIp() {
        String string = Preferences.INSTANCE.getGlobal().getString("h5_dev_server_ip", "");
        return string == null ? "" : string;
    }

    public final int getPort() {
        Integer numValueOf = Integer.valueOf(Preferences.INSTANCE.getGlobal().getInt("h5_dev_server_port", DEFAULT_PORT));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_PORT;
    }

    public final void setEnabled(boolean z) {
        Preferences.INSTANCE.getGlobal().putBoolean("h5_dev_server_enabled", z);
    }

    public final void setIp(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        Preferences.INSTANCE.getGlobal().putString("h5_dev_server_ip", StringsKt.trim(str).toString());
    }

    public final void setPort(int i) {
        Preferences.INSTANCE.getGlobal().putInt("h5_dev_server_port", i);
    }
}
