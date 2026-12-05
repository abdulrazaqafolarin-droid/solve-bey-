package io.cloudx.sdk.internal.renderer;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CreativeType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/renderer/CreativeType;", "", "<init>", "(Ljava/lang/String;I)V", "HTML", "MRAID", "VAST", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CreativeType {
    HTML,
    MRAID,
    VAST;

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: CreativeType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/renderer/CreativeType$Companion;", "", "<init>", "()V", "from", "Lio/cloudx/sdk/internal/renderer/CreativeType;", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final CreativeType from(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            String upperCase = value.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            int iHashCode = upperCase.hashCode();
            if (iHashCode != 2228139) {
                if (iHashCode != 2627148) {
                    if (iHashCode == 73618775 && upperCase.equals("MRAID")) {
                        return CreativeType.MRAID;
                    }
                } else if (upperCase.equals("VAST")) {
                    return CreativeType.VAST;
                }
            } else if (upperCase.equals("HTML")) {
                return CreativeType.HTML;
            }
            return null;
        }

        public Companion() {
        }
    }

    @NotNull
    public static EnumEntries<CreativeType> getEntries() {
        return b;
    }
}
