package com.qonversion.android.sdk.dto.properties;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QUserProperty.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qonversion/android/sdk/dto/properties/QUserProperty;", "", "key", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "(Ljava/lang/String;Ljava/lang/String;)V", "definedKey", "Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "getDefinedKey", "()Lcom/qonversion/android/sdk/dto/properties/QUserPropertyKey;", "getKey", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QUserProperty {

    @NotNull
    private final QUserPropertyKey definedKey;

    @NotNull
    private final String key;

    @NotNull
    private final String value;

    public QUserProperty(@Json(name = "key") @NotNull String key, @Json(name = TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE) @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.key = key;
        this.value = value;
        this.definedKey = QUserPropertyKey.INSTANCE.fromString$sdk_release(key);
    }

    public static /* synthetic */ QUserProperty copy$default(QUserProperty qUserProperty, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qUserProperty.key;
        }
        if ((i & 2) != 0) {
            str2 = qUserProperty.value;
        }
        return qUserProperty.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final QUserProperty copy(@Json(name = "key") @NotNull String key, @Json(name = TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE) @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return new QUserProperty(key, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QUserProperty)) {
            return false;
        }
        QUserProperty qUserProperty = (QUserProperty) other;
        return Intrinsics.areEqual(this.key, qUserProperty.key) && Intrinsics.areEqual(this.value, qUserProperty.value);
    }

    @NotNull
    public final QUserPropertyKey getDefinedKey() {
        return this.definedKey;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return "QUserProperty(key=" + this.key + ", value=" + this.value + ")";
    }
}
