package com.mathsolvenow.panda.ui.main.home;

import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewHomeNavigation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeNavigation;", "", "<init>", "()V", "SCAN", "", "HISTORY", "TUTOR", "ME", "HOME", "WRITING", "EXAM_PREP", "isEnabled", "", "group", "initialPage", "enabled", "requestedPage", "(ZLjava/lang/Integer;)I", "isValidPage", AppWebPayload.PRESENTATION_PAGE, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewHomeNavigation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeNavigation.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeNavigation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1#2:23\n*E\n"})
public final class NewHomeNavigation {
    public static final int EXAM_PREP = 6;
    public static final int HISTORY = 1;
    public static final int HOME = 4;

    @NotNull
    public static final NewHomeNavigation INSTANCE = new NewHomeNavigation();
    public static final int ME = 3;
    public static final int SCAN = 0;
    public static final int TUTOR = 2;
    public static final int WRITING = 5;

    public final int initialPage(boolean enabled, @Nullable Integer requestedPage) {
        if (requestedPage != null) {
            if (!INSTANCE.isValidPage(enabled, requestedPage.intValue())) {
                requestedPage = null;
            }
            if (requestedPage != null) {
                return requestedPage.intValue();
            }
        }
        return enabled ? 4 : 0;
    }

    public final boolean isEnabled(int group) {
        return group == 1;
    }

    public final boolean isValidPage(boolean enabled, int page) {
        if (page >= 0) {
            return page <= (enabled ? 6 : 3);
        }
        return false;
    }
}
