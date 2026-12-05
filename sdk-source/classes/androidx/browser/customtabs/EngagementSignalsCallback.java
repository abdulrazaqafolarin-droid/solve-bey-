package androidx.browser.customtabs;

import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public interface EngagementSignalsCallback {
    default void onGreatestScrollPercentageIncreased(@IntRange(from = 1, to = 100) int i, @NonNull Bundle bundle) {
    }

    default void onSessionEnded(boolean z, @NonNull Bundle bundle) {
    }

    default void onVerticalScrollEvent(boolean z, @NonNull Bundle bundle) {
    }
}
