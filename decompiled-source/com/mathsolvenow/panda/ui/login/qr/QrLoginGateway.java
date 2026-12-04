package com.mathsolvenow.panda.ui.login.qr;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\t\u001a\u00020\u0003H&J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginGateway;", "", "isLoggedIn", "", "()Z", "currentEmail", "", "getCurrentEmail", "()Ljava/lang/String;", "canSignIn", "exchange", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginReply;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signIn", "", BidResponsed.KEY_TOKEN, "email", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledge", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface QrLoginGateway {
    @Nullable
    Object acknowledge(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    boolean canSignIn();

    @Nullable
    Object exchange(@NotNull String str, @NotNull Continuation<? super QrLoginReply> continuation);

    @NotNull
    String getCurrentEmail();

    boolean isLoggedIn();

    @Nullable
    Object signIn(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);
}
