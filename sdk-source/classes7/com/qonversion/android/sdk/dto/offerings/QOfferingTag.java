package com.qonversion.android.sdk.dto.offerings;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QOfferingTag.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/qonversion/android/sdk/dto/offerings/QOfferingTag;", "", "tag", "", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getTag", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Unknown", "None", "Main", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QOfferingTag {
    Unknown(-1),
    None(0),
    Main(1);


    @Nullable
    private final Integer tag;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QOfferingTag.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/qonversion/android/sdk/dto/offerings/QOfferingTag$Companion;", "", "()V", "fromTag", "Lcom/qonversion/android/sdk/dto/offerings/QOfferingTag;", "tag", "", "(Ljava/lang/Integer;)Lcom/qonversion/android/sdk/dto/offerings/QOfferingTag;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QOfferingTag fromTag(@Nullable Integer tag) {
            int iIntValue = tag != null ? tag.intValue() : 0;
            if (iIntValue != 0) {
                return iIntValue != 1 ? QOfferingTag.Unknown : QOfferingTag.Main;
            }
            return QOfferingTag.None;
        }

        private Companion() {
        }
    }

    QOfferingTag(Integer num) {
        this.tag = num;
    }

    @NotNull
    public static EnumEntries<QOfferingTag> getEntries() {
        return $ENTRIES;
    }

    @Nullable
    public final Integer getTag() {
        return this.tag;
    }
}
