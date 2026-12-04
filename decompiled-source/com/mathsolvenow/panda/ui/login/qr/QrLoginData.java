package com.mathsolvenow.panda.ui.login.qr;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;", "", "loginType", "", "webAccount", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;", "iosAccount", "<init>", "(Ljava/lang/Integer;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;)V", "getLoginType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getWebAccount", "()Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;", "getIosAccount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrLoginData {

    @Nullable
    private final QrLoginAccount iosAccount;

    @Nullable
    private final Integer loginType;

    @Nullable
    private final QrLoginAccount webAccount;

    public QrLoginData() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final QrLoginAccount getIosAccount() {
        return this.iosAccount;
    }

    @Nullable
    public final Integer getLoginType() {
        return this.loginType;
    }

    @Nullable
    public final QrLoginAccount getWebAccount() {
        return this.webAccount;
    }

    public QrLoginData(@Nullable Integer num, @Nullable QrLoginAccount qrLoginAccount, @Nullable QrLoginAccount qrLoginAccount2) {
        this.loginType = num;
        this.webAccount = qrLoginAccount;
        this.iosAccount = qrLoginAccount2;
    }

    public /* synthetic */ QrLoginData(Integer num, QrLoginAccount qrLoginAccount, QrLoginAccount qrLoginAccount2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : qrLoginAccount, (i & 4) != 0 ? null : qrLoginAccount2);
    }
}
