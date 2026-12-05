package reactor.util.retry;

import java.util.function.Supplier;
import reactor.core.scheduler.Schedulers;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final /* synthetic */ class d implements Supplier {
    @Override // java.util.function.Supplier
    public final Object get() {
        return Schedulers.parallel();
    }
}
