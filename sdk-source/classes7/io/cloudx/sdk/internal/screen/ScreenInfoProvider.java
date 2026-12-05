package io.cloudx.sdk.internal.screen;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.window.layout.a;
import androidx.window.layout.b;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProvider;
import io.cloudx.sdk.internal.buildinfo.BuildInfoProviderKt;
import io.cloudx.sdk.internal.screen.ScreenInfoProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import io.cloudx.sdk.internal.util.UtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScreenInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\b*\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/screen/ScreenInfoProvider;", "", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "buildInfo", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;)V", "Lio/cloudx/sdk/internal/screen/ScreenInfo;", "c", "()Lio/cloudx/sdk/internal/screen/ScreenInfo;", "Landroid/view/WindowManager;", "e", "(Landroid/view/WindowManager;Landroid/content/Context;)Lio/cloudx/sdk/internal/screen/ScreenInfo;", "d", "(Landroid/view/WindowManager;)Lio/cloudx/sdk/internal/screen/ScreenInfo;", "a", "Landroid/content/Context;", "b", "Lio/cloudx/sdk/internal/buildinfo/BuildInfoProvider;", "Lkotlin/Lazy;", "getScreenInfo", "screenInfo", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenInfoProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<ScreenInfoProvider> d = new ContextSingleton<>(new Function1() { // from class: a2.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ScreenInfoProvider.g((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BuildInfoProvider buildInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy screenInfo;

    /* JADX INFO: compiled from: ScreenInfoProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/screen/ScreenInfoProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/screen/ScreenInfoProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ScreenInfoProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (ScreenInfoProvider) ScreenInfoProvider.d.get(context);
        }

        public Companion() {
        }
    }

    public ScreenInfoProvider(@NotNull Context context, @NotNull BuildInfoProvider buildInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildInfo, "buildInfo");
        this.context = context;
        this.buildInfo = buildInfo;
        this.screenInfo = LazyKt.lazy(new Function0() { // from class: a2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ScreenInfoProvider.f(this.a);
            }
        });
    }

    public static final ScreenInfo f(ScreenInfoProvider screenInfoProvider) {
        return screenInfoProvider.c();
    }

    public static final ScreenInfoProvider g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ScreenInfoProvider(context, BuildInfoProviderKt.BuildInfoProvider());
    }

    @SuppressLint({"NewApi"})
    public final ScreenInfo c() {
        Object systemService = ContextCompat.getSystemService(this.context, WindowManager.class);
        Intrinsics.checkNotNull(systemService);
        WindowManager windowManager = (WindowManager) systemService;
        return this.buildInfo.isAtLeastR() ? e(windowManager, this.context) : d(windowManager);
    }

    public final ScreenInfo d(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager.getDefaultDisplay() != null) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            displayMetrics.setTo(this.context.getResources().getDisplayMetrics());
        }
        int i = displayMetrics.widthPixels;
        return new ScreenInfo(i, displayMetrics.heightPixels, UtilsKt.pxToDp(i, displayMetrics.density), UtilsKt.pxToDp(displayMetrics.heightPixels, displayMetrics.density), displayMetrics.densityDpi, displayMetrics.density);
    }

    @RequiresApi(30)
    public final ScreenInfo e(WindowManager windowManager, Context context) {
        WindowMetrics windowMetricsA = a.a(windowManager);
        Intrinsics.checkNotNullExpressionValue(windowMetricsA, "getMaximumWindowMetrics(...)");
        Rect rectA = b.a(windowMetricsA);
        Intrinsics.checkNotNullExpressionValue(rectA, "getBounds(...)");
        Resources resources = context.getResources();
        int i = resources.getDisplayMetrics().densityDpi;
        float f = resources.getDisplayMetrics().density;
        int iWidth = rectA.width();
        int iHeight = rectA.height();
        return new ScreenInfo(iWidth, iHeight, UtilsKt.pxToDp(iWidth, f), UtilsKt.pxToDp(iHeight, f), i, f);
    }

    @NotNull
    public final ScreenInfo getScreenInfo() {
        return (ScreenInfo) this.screenInfo.getValue();
    }
}
