package reactor.util.retry;

import java.util.function.Predicate;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final /* synthetic */ class l implements Predicate {
    public final /* synthetic */ Predicate a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.a.test((Throwable) obj);
    }
}
