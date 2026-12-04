package com.mathsolvenow.panda.app.auth;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IAuth.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\"\u0014\u0010\u0001\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0003\u001a\u00020\u00008\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0002\"\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"", "TAG_FB_AUTH", "Ljava/lang/String;", "TAG_GOOGLE_AUTH", "", "a", "Ljava/util/List;", "getFbReadPermissionNeeds", "()Ljava/util/List;", "fbReadPermissionNeeds", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class IAuthKt {

    @NotNull
    public static final String TAG_FB_AUTH = "tag_fb_auth";

    @NotNull
    public static final String TAG_GOOGLE_AUTH = "tag_google_auth";

    @NotNull
    public static final List<String> a = CollectionsKt.listOf("email");

    @NotNull
    public static final List<String> getFbReadPermissionNeeds() {
        return a;
    }
}
