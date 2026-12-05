package io.cloudx.sdk.internal.connectioninfo;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ConnectionInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/connectioninfo/ConnectionType;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Ethernet", "WIFI", "MobileUnknown", "Mobile2g", "Mobile3g", "Mobile4g", "Mobile5g", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ConnectionType {
    Unknown,
    Ethernet,
    WIFI,
    MobileUnknown,
    Mobile2g,
    Mobile3g,
    Mobile4g,
    Mobile5g;

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ConnectionInfo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/connectioninfo/ConnectionType$Companion;", "", "<init>", "()V", "fromNetworkType", "Lio/cloudx/sdk/internal/connectioninfo/ConnectionType;", "networkType", "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConnectionType fromNetworkType(int networkType) {
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return ConnectionType.Mobile2g;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return ConnectionType.Mobile3g;
                case 13:
                    return ConnectionType.Mobile4g;
                case 18:
                    return ConnectionType.MobileUnknown;
                case 19:
                default:
                    return ConnectionType.MobileUnknown;
                case 20:
                    return ConnectionType.Mobile5g;
            }
        }

        public Companion() {
        }
    }

    @NotNull
    public static EnumEntries<ConnectionType> getEntries() {
        return b;
    }
}
