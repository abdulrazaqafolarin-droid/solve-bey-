package com.mathsolvenow.panda.app.manager;

import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LoginManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/LoginInFrom;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "GUIDE", "HOME", "TUTOR", "CLAIM", "ME", "MAIN", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum LoginInFrom {
    GUIDE("guide"),
    HOME(VipBuyMoreAIActivity.FROM_HOME),
    TUTOR("tutor"),
    CLAIM("claim"),
    ME("me"),
    MAIN("main");

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    @NotNull
    private final String rawValue;

    LoginInFrom(String str) {
        this.rawValue = str;
    }

    @NotNull
    public static EnumEntries<LoginInFrom> getEntries() {
        return b;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
