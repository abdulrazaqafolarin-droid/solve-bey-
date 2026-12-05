package com.qonversion.android.sdk.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QRemoteConfigurationSourceType.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/qonversion/android/sdk/dto/QRemoteConfigurationSourceType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ExperimentControlGroup", "ExperimentTreatmentGroup", "RemoteConfiguration", "Unknown", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QRemoteConfigurationSourceType {
    ExperimentControlGroup("experiment_control_group"),
    ExperimentTreatmentGroup("experiment_treatment_group"),
    RemoteConfiguration("remote_configuration"),
    Unknown("unknown");


    @NotNull
    private final String type;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: QRemoteConfigurationSourceType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/dto/QRemoteConfigurationSourceType$Companion;", "", "()V", "fromType", "Lcom/qonversion/android/sdk/dto/QRemoteConfigurationSourceType;", "type", "", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final QRemoteConfigurationSourceType fromType(@NotNull String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int iHashCode = type.hashCode();
            if (iHashCode != -894634917) {
                if (iHashCode != -466006851) {
                    if (iHashCode == 1409167286 && type.equals("experiment_treatment_group")) {
                        return QRemoteConfigurationSourceType.ExperimentTreatmentGroup;
                    }
                } else if (type.equals("remote_configuration")) {
                    return QRemoteConfigurationSourceType.RemoteConfiguration;
                }
            } else if (type.equals("experiment_control_group")) {
                return QRemoteConfigurationSourceType.ExperimentControlGroup;
            }
            return QRemoteConfigurationSourceType.Unknown;
        }

        private Companion() {
        }
    }

    QRemoteConfigurationSourceType(String str) {
        this.type = str;
    }

    @NotNull
    public static EnumEntries<QRemoteConfigurationSourceType> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
