package com.mathsolvenow.panda.ui.login.qr;

import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginReply;", "", "statusCode", "", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;", "<init>", "(ILcom/mathsolvenow/panda/ui/login/qr/QrLoginData;)V", "getStatusCode", "()I", "getData", "()Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrLoginReply {

    @Nullable
    private final QrLoginData data;
    private final int statusCode;

    /* JADX WARN: Illegal instructions before constructor call */
    public QrLoginReply() {
        QrLoginData qrLoginData = null;
        this(0, qrLoginData, 3, qrLoginData);
    }

    @Nullable
    public final QrLoginData getData() {
        return this.data;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public QrLoginReply(int i, @Nullable QrLoginData qrLoginData) {
        this.statusCode = i;
        this.data = qrLoginData;
    }

    public /* synthetic */ QrLoginReply(int i, QrLoginData qrLoginData, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : qrLoginData);
    }
}
