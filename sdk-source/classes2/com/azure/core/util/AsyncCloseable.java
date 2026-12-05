package com.azure.core.util;

import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface AsyncCloseable {
    Mono<Void> closeAsync();
}
