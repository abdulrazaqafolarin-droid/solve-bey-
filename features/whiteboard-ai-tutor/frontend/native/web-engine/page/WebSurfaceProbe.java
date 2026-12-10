package com.mathsolvenow.web.page;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebSurfaceProbe.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/web/page/WebSurfaceProbe;", "", "<init>", "()V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function1;", "", "", "result", "sample", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "", "pixels", "uniformBackground$web_page_release", "([I)Z", "uniformBackground", "Landroid/content/Context;", "context", "Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroid/app/Activity;", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebSurfaceProbe.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSurfaceProbe.kt\ncom/mathsolvenow/web/page/WebSurfaceProbe\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,70:1\n12754#2,3:71\n*S KotlinDebug\n*F\n+ 1 WebSurfaceProbe.kt\ncom/mathsolvenow/web/page/WebSurfaceProbe\n*L\n51#1:71,3\n*E\n"})
public final class WebSurfaceProbe {

    @NotNull
    public static final WebSurfaceProbe INSTANCE = new WebSurfaceProbe();

    public static final void c(Bitmap bitmap, Function1 function1, int i) {
        Boolean boolValueOf;
        if (i == 0) {
            int[] iArr = new int[2304];
            bitmap.getPixels(iArr, 0, 48, 0, 0, 48, 48);
            boolValueOf = Boolean.valueOf(INSTANCE.uniformBackground$web_page_release(iArr));
        } else {
            boolValueOf = null;
        }
        bitmap.recycle();
        function1.invoke(boolValueOf);
    }

    public final Activity b(Context context) {
        while (context instanceof ContextWrapper) {
            if (!(context instanceof Activity)) {
                Context baseContext = ((ContextWrapper) context).getBaseContext();
                if (baseContext == context) {
                    break;
                }
                context = baseContext;
            } else {
                return (Activity) context;
            }
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public final void sample(@NotNull View view, @NotNull final Function1<? super Boolean, Unit> result) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(result, "result");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityB = b(context);
        if (activityB == null || activityB.isFinishing() || !view.isAttachedToWindow() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            result.invoke((Object) null);
            return;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        try {
            Window window = activityB.getWindow();
            int i = iArr[0];
            PixelCopy.request(window, new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight()), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.mathsolvenow.web.page.x
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i2) {
                    WebSurfaceProbe.c(bitmapCreateBitmap, result, i2);
                }
            }, new Handler(Looper.getMainLooper()));
        } catch (IllegalArgumentException unused) {
            bitmapCreateBitmap.recycle();
            result.invoke((Object) null);
        }
    }

    public final boolean uniformBackground$web_page_release(@NotNull int[] pixels) {
        Intrinsics.checkNotNullParameter(pixels, "pixels");
        if (pixels.length == 0) {
            return false;
        }
        int i = pixels[0];
        int i2 = (i >> 16) & 255;
        int i3 = (i >> 8) & 255;
        int i4 = i & 255;
        if (Math.min(i2, Math.min(i3, i4)) < 240 && Math.max(i2, Math.max(i3, i4)) > 40) {
            return false;
        }
        int i5 = 0;
        for (int i6 : pixels) {
            if (Math.abs(((i6 >> 16) & 255) - i2) <= 4 && Math.abs(((i6 >> 8) & 255) - i3) <= 4 && Math.abs((i6 & 255) - i4) <= 4) {
                i5++;
            }
        }
        return ((double) i5) / ((double) pixels.length) >= 0.995d;
    }
}
