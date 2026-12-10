package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0016\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010-\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebState;", "", "", "sessionUid", "<init>", "(Ljava/lang/String;)V", "currentUid", "", "isForeground", "tryOpenPaywall", "(Ljava/lang/String;Z)Z", "", "onPaywallClosed", "()V", "isMember", "seedMembership", "(Z)V", "force", "shouldCheckMembership", "(ZZ)Z", "backendActive", "qonversionActive", "onMembershipConfirmed", "onMembershipChanged", "(Z)Z", "", "nowMs", "tryOpenLink", "(JZ)Z", "isSameAccount", "(Ljava/lang/String;)Z", "a", "Ljava/lang/String;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isPaywallOpen", "()Z", "c", "Ljava/lang/Boolean;", "lastMembership", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "lastObservedMembership", "e", "Ljava/lang/Long;", "lastLinkOpenAtMs", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppWebState {
    public static final long LINK_OPEN_INTERVAL_MS = 1000;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String sessionUid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isPaywallOpen;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Boolean lastMembership;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Boolean lastObservedMembership;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Long lastLinkOpenAtMs;

    public AppWebState(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "sessionUid");
        this.sessionUid = str;
    }

    public static /* synthetic */ boolean onMembershipConfirmed$default(AppWebState appWebState, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return appWebState.onMembershipConfirmed(z, z2);
    }

    /* JADX INFO: renamed from: isPaywallOpen, reason: from getter */
    public final boolean getIsPaywallOpen() {
        return this.isPaywallOpen;
    }

    public final boolean isSameAccount(@Nullable String currentUid) {
        return Intrinsics.areEqual(currentUid, this.sessionUid);
    }

    public final boolean onMembershipChanged(boolean isMember) {
        Boolean bool = this.lastMembership;
        this.lastMembership = Boolean.valueOf(isMember);
        return (bool == null || Intrinsics.areEqual(bool, Boolean.valueOf(isMember))) ? false : true;
    }

    public final boolean onMembershipConfirmed(boolean backendActive, boolean qonversionActive) {
        return onMembershipChanged(backendActive || qonversionActive);
    }

    public final void onPaywallClosed() {
        this.isPaywallOpen = false;
    }

    public final void seedMembership(boolean isMember) {
        this.lastMembership = Boolean.valueOf(isMember);
        this.lastObservedMembership = Boolean.valueOf(isMember);
    }

    public final boolean shouldCheckMembership(boolean isMember, boolean force) {
        boolean zAreEqual = Intrinsics.areEqual(this.lastObservedMembership, Boolean.valueOf(isMember));
        this.lastObservedMembership = Boolean.valueOf(isMember);
        if (!isMember) {
            this.lastMembership = Boolean.FALSE;
        }
        return !zAreEqual || force;
    }

    public final boolean tryOpenLink(long nowMs, boolean isForeground) {
        if (!isForeground) {
            return false;
        }
        Long l = this.lastLinkOpenAtMs;
        if (l != null) {
            long jLongValue = nowMs - l.longValue();
            if (0 <= jLongValue && jLongValue < 1000) {
                return false;
            }
        }
        this.lastLinkOpenAtMs = Long.valueOf(nowMs);
        return true;
    }

    public final boolean tryOpenPaywall(@Nullable String currentUid, boolean isForeground) {
        if (this.isPaywallOpen || !isForeground || !Intrinsics.areEqual(currentUid, this.sessionUid)) {
            return false;
        }
        this.isPaywallOpen = true;
        return true;
    }
}
