package i;

import java.util.function.Consumer;
import reactor.core.publisher.Sinks;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final /* synthetic */ class i implements Consumer {
    public final /* synthetic */ Sinks.One a;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.a.tryEmitError((Throwable) obj);
    }
}
