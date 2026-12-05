package com.qonversion.android.sdk.dto;

import com.squareup.moshi.JsonClass;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QRemoteConfigList.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/qonversion/android/sdk/dto/QRemoteConfigList;", "", "remoteConfigs", "", "Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "(Ljava/util/List;)V", "remoteConfigForEmptyContextKey", "getRemoteConfigForEmptyContextKey", "()Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "getRemoteConfigs", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "remoteConfigForContextKey", "key", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRemoteConfigList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRemoteConfigList.kt\ncom/qonversion/android/sdk/dto/QRemoteConfigList\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,16:1\n1#2:17\n*E\n"})
public final /* data */ class QRemoteConfigList {

    @Nullable
    private final QRemoteConfig remoteConfigForEmptyContextKey;

    @NotNull
    private final List<QRemoteConfig> remoteConfigs;

    public QRemoteConfigList(@NotNull List<QRemoteConfig> remoteConfigs) {
        Intrinsics.checkNotNullParameter(remoteConfigs, "remoteConfigs");
        this.remoteConfigs = remoteConfigs;
        for (Object obj : remoteConfigs) {
            if (((QRemoteConfig) obj).getSource().getContextKey() == null) {
                this.remoteConfigForEmptyContextKey = (QRemoteConfig) obj;
            }
        }
        obj = null;
        this.remoteConfigForEmptyContextKey = (QRemoteConfig) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QRemoteConfigList copy$default(QRemoteConfigList qRemoteConfigList, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = qRemoteConfigList.remoteConfigs;
        }
        return qRemoteConfigList.copy(list);
    }

    @NotNull
    public final List<QRemoteConfig> component1() {
        return this.remoteConfigs;
    }

    @NotNull
    public final QRemoteConfigList copy(@NotNull List<QRemoteConfig> remoteConfigs) {
        Intrinsics.checkNotNullParameter(remoteConfigs, "remoteConfigs");
        return new QRemoteConfigList(remoteConfigs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QRemoteConfigList) && Intrinsics.areEqual(this.remoteConfigs, ((QRemoteConfigList) other).remoteConfigs);
    }

    @Nullable
    public final QRemoteConfig getRemoteConfigForEmptyContextKey() {
        return this.remoteConfigForEmptyContextKey;
    }

    @NotNull
    public final List<QRemoteConfig> getRemoteConfigs() {
        return this.remoteConfigs;
    }

    public int hashCode() {
        return this.remoteConfigs.hashCode();
    }

    @Nullable
    public final QRemoteConfig remoteConfigForContextKey(@NotNull String key) {
        Object next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = this.remoteConfigs.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((QRemoteConfig) next).getSource().getContextKey(), key)) {
                return (QRemoteConfig) next;
            }
        }
        next = null;
        return (QRemoteConfig) next;
    }

    @NotNull
    public String toString() {
        return "QRemoteConfigList(remoteConfigs=" + this.remoteConfigs + ")";
    }
}
