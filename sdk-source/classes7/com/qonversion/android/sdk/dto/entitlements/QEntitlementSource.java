package com.qonversion.android.sdk.dto.entitlements;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QEntitlementSource.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/qonversion/android/sdk/dto/entitlements/QEntitlementSource;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey$sdk_release", "()Ljava/lang/String;", "Unknown", "AppStore", "PlayStore", "Stripe", "Manual", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QEntitlementSource {
    Unknown("unknown"),
    AppStore("appstore"),
    PlayStore("playstore"),
    Stripe("stripe"),
    Manual("manual");


    @NotNull
    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QEntitlementSource.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/dto/entitlements/QEntitlementSource$Companion;", "", "()V", "fromKey", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlementSource;", "key", "", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQEntitlementSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QEntitlementSource.kt\ncom/qonversion/android/sdk/dto/entitlements/QEntitlementSource$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QEntitlementSource fromKey(@NotNull String key) {
            QEntitlementSource next;
            Intrinsics.checkNotNullParameter(key, "key");
            Iterator<QEntitlementSource> it = QEntitlementSource.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(next.getKey(), key));
            QEntitlementSource qEntitlementSource = next;
            return qEntitlementSource == null ? QEntitlementSource.Unknown : qEntitlementSource;
        }

        private Companion() {
        }
    }

    QEntitlementSource(String str) {
        this.key = str;
    }

    @NotNull
    public static EnumEntries<QEntitlementSource> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getKey$sdk_release, reason: from getter */
    public final String getKey() {
        return this.key;
    }
}
