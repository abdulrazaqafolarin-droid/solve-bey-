package com.mathsolvenow.panda.app.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.FragmentActivity;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CaptureBitmapUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0083@¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/app/util/CaptureBitmapUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/graphics/Bitmap;", "captureWebView", "(Landroid/content/Context;Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/Window;", "window", "bitmap", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/Window;Landroid/view/View;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dest", "Landroid/view/PixelCopy$OnPixelCopyFinishedListener;", "listener", "", "a", "(Landroid/view/Window;Landroid/view/View;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;)V", "", "Ljava/lang/String;", "TAG", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCaptureBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptureBitmapUtil.kt\ncom/mathsolvenow/panda/app/util/CaptureBitmapUtil\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,89:1\n95#2:90\n426#3,11:91\n*S KotlinDebug\n*F\n+ 1 CaptureBitmapUtil.kt\ncom/mathsolvenow/panda/app/util/CaptureBitmapUtil\n*L\n37#1:90\n52#1:91,11\n*E\n"})
public final class CaptureBitmapUtil {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WebViewMonitor";

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.util.CaptureBitmapUtil$captureWebView$1, reason: invalid class name */
    /* JADX INFO: compiled from: CaptureBitmapUtil.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.util.CaptureBitmapUtil", f = "CaptureBitmapUtil.kt", i = {0}, l = {39}, m = "captureWebView", n = {"bitmap"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CaptureBitmapUtil.this.captureWebView(null, null, this);
        }
    }

    @RequiresApi(26)
    public final void a(Window window, View view, Bitmap dest, PixelCopy.OnPixelCopyFinishedListener listener) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        PixelCopy.request(window, new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()), dest, listener, new Handler(Looper.getMainLooper()));
    }

    @RequiresApi(26)
    public final Object b(Window window, final View view, final Bitmap bitmap, Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        a(window, view, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.mathsolvenow.panda.app.util.CaptureBitmapUtil$syncHandleBitmap$2$1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                try {
                    if (i == 0) {
                        LogUtils.INSTANCE.debugInfo(" 保存成功 ", this.a.TAG);
                    } else {
                        view.draw(new Canvas(bitmap));
                    }
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(Boolean.TRUE));
                    }
                } catch (Exception unused) {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation2 = cancellableContinuationImpl;
                        Result.Companion companion2 = Result.Companion;
                        cancellableContinuation2.resumeWith(Result.constructor-impl(Boolean.TRUE));
                    }
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object captureWebView(@NotNull Context context, @NotNull View view, @NotNull Continuation<? super Bitmap> continuation) {
        AnonymousClass1 anonymousClass1;
        Bitmap bitmap;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                LogUtils logUtils = LogUtils.INSTANCE;
                String str = this.TAG;
                logUtils.debugInfo(str, str);
                if (view.getWidth() > 0 && view.getHeight() > 0) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                    if (!(context instanceof FragmentActivity)) {
                        view.draw(new Canvas(bitmapCreateBitmap));
                        Unit unit = Unit.INSTANCE;
                        return bitmapCreateBitmap;
                    }
                    Window window = ((FragmentActivity) context).getWindow();
                    Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                    anonymousClass1.L$0 = bitmapCreateBitmap;
                    anonymousClass1.label = 1;
                    if (b(window, view, bitmapCreateBitmap, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bitmap = bitmapCreateBitmap;
                }
                return null;
            }
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = (Bitmap) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            return bitmap;
        } catch (Exception unused) {
        }
    }
}
