package com.mathsolvenow.panda.ui.dialog;

import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ReAnswerBottomSheetDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H&J4\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H&J4\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H&¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "", "onSubmitAndReAnswer", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "selectedTags", "", "userInput", "imageUris", "Landroid/net/Uri;", "onReAnswer", "onSubmitOnly", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SubmitListener {
    void onReAnswer(@NotNull String questionId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris);

    void onSubmitAndReAnswer(@NotNull String questionId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris);

    void onSubmitOnly(@NotNull String questionId, @NotNull List<String> selectedTags, @NotNull String userInput, @NotNull List<? extends Uri> imageUris);
}
