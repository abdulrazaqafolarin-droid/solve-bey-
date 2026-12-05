package io.cloudx.sdk.internal.telemetry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\rJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "", "", "errorCode", "", "errorMessage", "errorCause", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "copy", "(ILjava/lang/String;Ljava/lang/String;)Lio/cloudx/sdk/internal/telemetry/TelemetryError;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getErrorCode", "b", "Ljava/lang/String;", "getErrorMessage", "c", "getErrorCause", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelemetryError.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryError.kt\nio/cloudx/sdk/internal/telemetry/TelemetryError\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,24:1\n1#2:25\n*E\n"})
public final /* data */ class TelemetryError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int errorCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String errorCause;

    public TelemetryError(int i, @NotNull String errorMessage, @Nullable String str) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorCode = i;
        this.errorMessage = errorMessage;
        this.errorCause = str;
    }

    public static /* synthetic */ TelemetryError copy$default(TelemetryError telemetryError, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = telemetryError.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = telemetryError.errorMessage;
        }
        if ((i2 & 4) != 0) {
            str2 = telemetryError.errorCause;
        }
        return telemetryError.copy(i, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getErrorCause() {
        return this.errorCause;
    }

    @NotNull
    public final TelemetryError copy(int errorCode, @NotNull String errorMessage, @Nullable String errorCause) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new TelemetryError(errorCode, errorMessage, errorCause);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryError)) {
            return false;
        }
        TelemetryError telemetryError = (TelemetryError) other;
        return this.errorCode == telemetryError.errorCode && Intrinsics.areEqual(this.errorMessage, telemetryError.errorMessage) && Intrinsics.areEqual(this.errorCause, telemetryError.errorCause);
    }

    @Nullable
    public final String getErrorCause() {
        return this.errorCause;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.errorCode) * 31) + this.errorMessage.hashCode()) * 31;
        String str = this.errorCause;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", this.errorCode);
        jSONObject.put("errorMessage", this.errorMessage);
        String str = this.errorCause;
        if (str != null) {
            jSONObject.put("errorCause", str);
        }
        return jSONObject;
    }

    @NotNull
    public String toString() {
        return "TelemetryError(errorCode=" + this.errorCode + ", errorMessage=" + this.errorMessage + ", errorCause=" + this.errorCause + ')';
    }

    public /* synthetic */ TelemetryError(int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : str2);
    }
}
