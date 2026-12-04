package com.mathsolvenow.panda.app.auth;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppAccountSession.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/AppAccountSession;", "", "<init>", "()V", "currentUid", "", "isCurrentUser", "", "uid", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccountSession {

    @NotNull
    public static final AppAccountSession INSTANCE = new AppAccountSession();

    @Nullable
    public final String currentUid() {
        String userId;
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null || StringsKt.isBlank(userId) || !userManager.isRealLoggedIn()) {
            return null;
        }
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, userId)) {
            return userId;
        }
        return null;
    }

    public final boolean isCurrentUser(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return !StringsKt.isBlank(uid) && Intrinsics.areEqual(currentUid(), uid);
    }
}
