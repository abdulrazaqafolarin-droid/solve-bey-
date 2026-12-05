package androidx.webkit;

import androidx.annotation.NonNull;
import java.lang.Throwable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Profile.ExperimentalUrlPrefetch
public interface OutcomeReceiverCompat<T, E extends Throwable> {
    void onResult(T t);

    default void onError(@NonNull E e) {
    }
}
