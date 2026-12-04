package com.mathsolvenow.libbase.ext.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.activity.p;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: EdgeToEdgeExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\u0002\u001aP\u0010\b\u001a\u00020\u0001*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u001aP\u0010\u0011\u001a\u00020\u0001*\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u001a\n\u0010\u0012\u001a\u00020\u0001*\u00020\t\u001a\u001e\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u001a\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¨\u0006\u0018"}, d2 = {"setupEdgeToEdge", "", "Landroidx/activity/ComponentActivity;", "navigationBarContrastEnforced", "", "setAppearanceLightStatusBars", "light", "hideSystemBars", "applySystemBarsInsets", "Landroid/view/View;", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "includeCutout", "includeIme", "consume", "applySystemBarsInsetsAsExtraPadding", "applyStatusBarHeight", "systemBarsInsets", "Landroidx/core/graphics/Insets;", "Landroidx/core/view/WindowInsetsCompat;", "systemBarsTypeMask", "", "libbase_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEdgeToEdgeExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/mathsolvenow/libbase/ext/view/EdgeToEdgeExtKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n163#2,2:148\n1#3:150\n*S KotlinDebug\n*F\n+ 1 EdgeToEdgeExt.kt\ncom/mathsolvenow/libbase/ext/view/EdgeToEdgeExtKt\n*L\n83#1:148,2\n*E\n"})
public final class EdgeToEdgeExtKt {
    public static final void applyStatusBarHeight(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.libbase.ext.view.b
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return EdgeToEdgeExtKt.applyStatusBarHeight$lambda$3(view2, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyStatusBarHeight$lambda$3(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        int i = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars()).top;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
        return windowInsetsCompat;
    }

    public static final void applySystemBarsInsets(@NotNull View view, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final boolean z7) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        final int paddingLeft = view.getPaddingLeft();
        final int paddingTop = view.getPaddingTop();
        final int paddingRight = view.getPaddingRight();
        final int paddingBottom = view.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.libbase.ext.view.a
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return EdgeToEdgeExtKt.applySystemBarsInsets$lambda$1(z5, z6, z, paddingLeft, z2, paddingTop, z3, paddingRight, z4, paddingBottom, z7, view2, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(view);
    }

    public static /* synthetic */ void applySystemBarsInsets$default(View view, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        if ((i & 16) != 0) {
            z5 = true;
        }
        if ((i & 32) != 0) {
            z6 = false;
        }
        if ((i & 64) != 0) {
            z7 = false;
        }
        applySystemBarsInsets(view, z, z2, z3, z4, z5, z6, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applySystemBarsInsets$lambda$1(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, boolean z5, int i3, boolean z6, int i4, boolean z7, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(systemBarsTypeMask(z, z2));
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        if (z3) {
            i += insets.left;
        }
        if (z4) {
            i2 += insets.top;
        }
        if (z5) {
            i3 += insets.right;
        }
        if (z6) {
            i4 += insets.bottom;
        }
        view.setPadding(i, i2, i3, i4);
        return z7 ? WindowInsetsCompat.CONSUMED : windowInsetsCompat;
    }

    public static final void applySystemBarsInsetsAsExtraPadding(@NotNull View view, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        applySystemBarsInsets(view, z, z2, z3, z4, z5, z6, z7);
    }

    public static /* synthetic */ void applySystemBarsInsetsAsExtraPadding$default(View view, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            z4 = true;
        }
        if ((i & 16) != 0) {
            z5 = true;
        }
        if ((i & 32) != 0) {
            z6 = false;
        }
        if ((i & 64) != 0) {
            z7 = false;
        }
        applySystemBarsInsetsAsExtraPadding(view, z, z2, z3, z4, z5, z6, z7);
    }

    public static final void hideSystemBars(@NotNull ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(componentActivity.getWindow(), componentActivity.getWindow().getDecorView());
        insetsController.hide(WindowInsetsCompat.Type.systemBars());
        insetsController.setSystemBarsBehavior(2);
    }

    public static final void setAppearanceLightStatusBars(@NotNull ComponentActivity componentActivity, boolean z) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        WindowCompat.getInsetsController(componentActivity.getWindow(), componentActivity.getWindow().getDecorView()).setAppearanceLightStatusBars(z);
    }

    public static final void setupEdgeToEdge(@NotNull ComponentActivity componentActivity, boolean z) {
        Intrinsics.checkNotNullParameter(componentActivity, "<this>");
        EdgeToEdge.enable$default(componentActivity, (SystemBarStyle) null, (SystemBarStyle) null, 3, (Object) null);
        if (Build.VERSION.SDK_INT >= 29) {
            p.a(componentActivity.getWindow(), z);
        }
    }

    public static /* synthetic */ void setupEdgeToEdge$default(ComponentActivity componentActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        setupEdgeToEdge(componentActivity, z);
    }

    @NotNull
    public static final Insets systemBarsInsets(@NotNull WindowInsetsCompat windowInsetsCompat, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "<this>");
        Insets insets = windowInsetsCompat.getInsets(systemBarsTypeMask(z, z2));
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        return insets;
    }

    public static /* synthetic */ Insets systemBarsInsets$default(WindowInsetsCompat windowInsetsCompat, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        return systemBarsInsets(windowInsetsCompat, z, z2);
    }

    private static final int systemBarsTypeMask(boolean z, boolean z2) {
        int iSystemBars = WindowInsetsCompat.Type.systemBars();
        if (z) {
            iSystemBars |= WindowInsetsCompat.Type.displayCutout();
        }
        return z2 ? iSystemBars | WindowInsetsCompat.Type.ime() : iSystemBars;
    }
}
