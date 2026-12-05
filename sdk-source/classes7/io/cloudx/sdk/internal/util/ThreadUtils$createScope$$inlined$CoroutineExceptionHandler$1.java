package io.cloudx.sdk.internal.util;

import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.CXSdk;
import io.cloudx.sdk.internal.CXSdkContext;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 ThreadUtils.kt\nio/cloudx/sdk/internal/util/ThreadUtils\n*L\n1#1,49:1\n43#2,19:50\n*E\n"})
public final class ThreadUtils$createScope$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadUtils$createScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, String str) {
        super(key);
        this.b = str;
    }

    public void handleException(CoroutineContext context, Throwable exception) {
        Unit unit;
        CXSdkContext sdkContext;
        CXLogger.INSTANCE.e(this.b, "Uncaught coroutine exception", exception);
        StringBuilder sb = new StringBuilder();
        sb.append("Uncaught coroutine exception in ");
        sb.append(this.b);
        sb.append(": ");
        String message = exception.getMessage();
        if (message == null) {
            message = Reflection.getOrCreateKotlinClass(exception.getClass()).getSimpleName();
        }
        sb.append(message);
        String string = sb.toString();
        String strStackTraceToString = ExceptionsKt.stackTraceToString(exception);
        ThreadUtils threadUtils = ThreadUtils.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            CXSdk instanceOrNull$sdk_release = CXSdk.INSTANCE.getInstanceOrNull$sdk_release();
            if (instanceOrNull$sdk_release == null || (sdkContext = instanceOrNull$sdk_release.getSdkContext()) == null) {
                unit = null;
            } else {
                sdkContext.getEventTracker().trackError(string, strStackTraceToString);
                sdkContext.getEventTelemetryTracker().trackError(string, strStackTraceToString);
                unit = Unit.INSTANCE;
            }
            Result.m282constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m282constructorimpl(ResultKt.createFailure(th));
        }
    }
}
