package io.cloudx.sdk.internal.privacy;

import androidx.annotation.VisibleForTesting;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocationSharingState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00048\u0006X\u0087T¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\f\u0010\u0003¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/privacy/LocationSharingState;", "", "<init>", "()V", "", "a", "Z", "isEnabled", "()Z", "setEnabled", "(Z)V", "DEFAULT_LOCATION_SHARING_STATE", "getDEFAULT_LOCATION_SHARING_STATE$annotations", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationSharingState {
    public static final boolean DEFAULT_LOCATION_SHARING_STATE = true;

    @NotNull
    public static final LocationSharingState INSTANCE = new LocationSharingState();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static volatile boolean isEnabled = true;

    public final boolean isEnabled() {
        return isEnabled;
    }

    public final void setEnabled(boolean z) {
        isEnabled = z;
    }

    @VisibleForTesting
    public static /* synthetic */ void getDEFAULT_LOCATION_SHARING_STATE$annotations() {
    }
}
