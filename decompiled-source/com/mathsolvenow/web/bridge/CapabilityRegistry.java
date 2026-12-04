package com.mathsolvenow.web.bridge;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CapabilityRegistry.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fRH\u0010\u0014\u001a6\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0010j\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/web/bridge/CapabilityRegistry;", "Request", "Result", "", "<init>", "()V", "", "method", "Lkotlin/Function1;", "handler", "", "register", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "request", "dispatch", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "a", "Ljava/util/LinkedHashMap;", "handlers", "web-bridge_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCapabilityRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapabilityRegistry.kt\ncom/mathsolvenow/web/bridge/CapabilityRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,15:1\n1#2:16\n*E\n"})
public final class CapabilityRegistry<Request, Result> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<String, Function1<Request, Result>> handlers = new LinkedHashMap<>();

    @Nullable
    public final Result dispatch(@NotNull String method, Request request) {
        Intrinsics.checkNotNullParameter(method, "method");
        Function1<Request, Result> function1 = this.handlers.get(method);
        if (function1 != null) {
            return (Result) function1.invoke(request);
        }
        return null;
    }

    public final void register(@NotNull String method, @NotNull Function1<? super Request, ? extends Result> handler) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (StringsKt.isBlank(method)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!this.handlers.containsKey(method)) {
            this.handlers.put(method, handler);
            return;
        }
        throw new IllegalArgumentException(("Capability already registered: " + method).toString());
    }
}
