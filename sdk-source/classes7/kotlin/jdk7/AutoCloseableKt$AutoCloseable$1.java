package kotlin.jdk7;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: AutoCloseableJVM.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class AutoCloseableKt$AutoCloseable$1 implements AutoCloseable {
    public final /* synthetic */ Function0<Unit> a;

    public AutoCloseableKt$AutoCloseable$1(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.invoke();
    }
}
