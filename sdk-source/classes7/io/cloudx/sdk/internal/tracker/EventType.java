package io.cloudx.sdk.internal.tracker;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/tracker/EventType;", "", "pathSegment", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getPathSegment", "()Ljava/lang/String;", "getCode", "SDK_INIT", "CLICK", "IMPRESSION", "BID_REQUEST", "SDK_ERROR", "SDK_CRASH", "SDK_METRICS", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EventType {
    SDK_INIT("sdkinitenc", "sdkinit"),
    CLICK("clickenc", TTEDPEventConstants.EDP_EVENT_NAME_CLICK),
    IMPRESSION("sdkimpenc", "imp"),
    BID_REQUEST("bidreqenc", "bidreq"),
    SDK_ERROR("sdkerrorenc", MRAIDPresenter.ERROR),
    SDK_CRASH("sdkcrashenc", "crash"),
    SDK_METRICS("sdkmetricenc", "sdkmetricenc");


    @NotNull
    private final String code;

    @NotNull
    private final String pathSegment;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EventType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/tracker/EventType$Companion;", "", "<init>", "()V", "from", "Lio/cloudx/sdk/internal/tracker/EventType;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEventType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventType.kt\nio/cloudx/sdk/internal/tracker/EventType$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,19:1\n295#2,2:20\n*S KotlinDebug\n*F\n+ 1 EventType.kt\nio/cloudx/sdk/internal/tracker/EventType$Companion\n*L\n17#1:20,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final EventType from(@NotNull String code) {
            EventType next;
            Intrinsics.checkNotNullParameter(code, "code");
            Iterator<EventType> it = EventType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (StringsKt.equals(next.getCode(), code, true)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        private Companion() {
        }
    }

    EventType(String str, String str2) {
        this.pathSegment = str;
        this.code = str2;
    }

    @NotNull
    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getPathSegment() {
        return this.pathSegment;
    }
}
