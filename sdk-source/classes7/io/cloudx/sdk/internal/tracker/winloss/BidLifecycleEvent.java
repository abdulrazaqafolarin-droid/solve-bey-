package io.cloudx.sdk.internal.tracker.winloss;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BidLifecycleEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/tracker/winloss/BidLifecycleEvent;", "", "notificationType", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getNotificationType", "()Ljava/lang/String;", "LOAD_SUCCESS", "RENDER_SUCCESS", "LOSS", "REWARD_EARNED", "CLICK", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BidLifecycleEvent {
    LOAD_SUCCESS("loadSuccess"),
    RENDER_SUCCESS("renderSuccess"),
    LOSS("loss"),
    REWARD_EARNED("rewardEarned"),
    CLICK(TTEDPEventConstants.EDP_EVENT_NAME_CLICK);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String notificationType;

    BidLifecycleEvent(String str) {
        this.notificationType = str;
    }

    @NotNull
    public static EnumEntries<BidLifecycleEvent> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getNotificationType() {
        return this.notificationType;
    }
}
