package com.mathsolvenow.panda.ui.detail;

import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&JD\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0006\u0010\u0014\u001a\u00020\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u0017\u001a\u00020\bH&J\u001a\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\rH&J$\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\rH&J\b\u0010\u001d\u001a\u00020\u0010H&J\b\u0010\u001e\u001a\u00020\bH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\bH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\rH&¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/SolveDetailHelper;", "", "addScrollBottomListener", "", "listener", "Lkotlin/Function0;", "scrollOuterToBottom", "isAutoScrollEnabled", "", "showBottomAsk", "disableBottomAsk", "setFeedback", "feedBack", "", "performReAnswer", "attemptNo", "", "fromAnswerId", "selectedTags", "", "userInput", "imageUris", "Landroid/net/Uri;", "isHaveSubmit", "setPagerHeightWrap", "position", "modelType", "updatePagerHeightForCurrentPage", "isSave", "getAttemptCount", "isNeedShowAnswerOcclusion", "setLayoutAnswerOcclusion", "visible", "resetPagerHeightForFragment", "answerId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SolveDetailHelper {

    /* JADX INFO: compiled from: SolveDetailHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void updatePagerHeightForCurrentPage$default(SolveDetailHelper solveDetailHelper, boolean z, int i, String str, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePagerHeightForCurrentPage");
            }
            if ((i2 & 1) != 0) {
                z = false;
            }
            solveDetailHelper.updatePagerHeightForCurrentPage(z, i, str);
        }
    }

    void addScrollBottomListener(@NotNull Function0<Unit> listener);

    void disableBottomAsk();

    int getAttemptCount();

    boolean isAutoScrollEnabled();

    boolean isNeedShowAnswerOcclusion();

    void performReAnswer(int attemptNo, @NotNull String fromAnswerId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris, boolean isHaveSubmit);

    void resetPagerHeightForFragment(@NotNull String answerId);

    void scrollOuterToBottom();

    void setFeedback(@NotNull String feedBack);

    void setLayoutAnswerOcclusion(boolean visible);

    void setPagerHeightWrap(int position, @Nullable String modelType);

    void showBottomAsk();

    void updatePagerHeightForCurrentPage(boolean isSave, int position, @Nullable String modelType);
}
