package com.microsoft.cognitiveservices.speech.util;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class AsyncThreadService {
    public static ExecutorService a;
    public static int b;
    public static Object c = new Object();

    public static void initialize() {
        synchronized (c) {
            try {
                if (b == 0) {
                    a = Executors.newCachedThreadPool();
                }
                b++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void shutdown() {
        synchronized (c) {
            try {
                int i = b - 1;
                b = i;
                if (i == 0) {
                    a.shutdownNow();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static <T> Future<T> submit(Callable<T> callable) {
        Future<T> futureSubmit;
        synchronized (c) {
            try {
                if (a.isShutdown() || b == 0) {
                    throw new IllegalStateException("ExecutorService has been shutdown", new IllegalStateException());
                }
                futureSubmit = a.submit(callable);
            } catch (Throwable th) {
                throw th;
            }
        }
        return futureSubmit;
    }
}
