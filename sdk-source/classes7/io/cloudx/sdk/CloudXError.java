package io.cloudx.sdk;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXError.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/CloudXError;", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "Lio/cloudx/sdk/CloudXErrorCode;", "getCode", "()Lio/cloudx/sdk/CloudXErrorCode;", "message", "", "getMessage", "()Ljava/lang/String;", "cause", "", "getCause", "()Ljava/lang/Throwable;", "formattedMessage", "getFormattedMessage", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXError {
    @Nullable
    Throwable getCause();

    @NotNull
    CloudXErrorCode getCode();

    @NotNull
    String getFormattedMessage();

    @NotNull
    String getMessage();
}
