package reactor.util.context;

import java.util.Map;
import java.util.stream.Stream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
interface CoreContext extends Context {
    Context c(Context context);

    void e(ContextN contextN);

    @Override // reactor.util.context.ContextView
    default boolean isEmpty() {
        return false;
    }

    @Override // reactor.util.context.Context
    default Context putAll(ContextView contextView) {
        if (contextView.isEmpty()) {
            return this;
        }
        if (contextView instanceof CoreContext) {
            return ((CoreContext) contextView).c(this);
        }
        ContextN contextN = new ContextN(size() + contextView.size());
        e(contextN);
        ((Stream) contextView.stream().sequential()).forEach(contextN);
        return contextN.size() <= 5 ? Context.of((Map<?, ?>) contextN) : contextN;
    }
}
