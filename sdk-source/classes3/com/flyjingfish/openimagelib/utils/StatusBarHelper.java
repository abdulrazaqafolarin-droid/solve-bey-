package com.flyjingfish.openimagelib.utils;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import androidx.activity.n;
import androidx.annotation.ColorInt;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.core.view.b2;
import androidx.core.view.c0;
import androidx.core.view.c2;
import androidx.core.view.j2;
import androidx.core.view.l2;
import androidx.core.view.r1;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bumptech.glide.request.target.Target;
import com.facebook.internal.Utility;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class StatusBarHelper {
    public static int a = -1;
    public static StatusBarType b = StatusBarType.Default;
    public static Integer c = null;
    public static float sVirtualDensity = -1.0f;
    public static float sVirtualDensityDpi = -1.0f;

    public enum StatusBarType {
        Default,
        Miui,
        Flyme,
        Android6
    }

    public static boolean FlymeSetStatusBarLightMode(Window window, boolean z2) {
        if (window != null) {
            b(window, z2);
            if (DeviceHelper.j(7)) {
                try {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    int i = declaredField.getInt(null);
                    int i2 = declaredField2.getInt(attributes);
                    declaredField2.setInt(attributes, z2 ? i2 | i : (~i) & i2);
                    window.setAttributes(attributes);
                    return true;
                } catch (Exception unused) {
                }
            } else if (DeviceHelper.i()) {
                return true;
            }
        }
        return false;
    }

    public static boolean MIUISetStatusBarLightMode(Window window, boolean z2) {
        if (window == null) {
            return false;
        }
        Class<?> cls = window.getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class cls3 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls3, cls3);
            if (z2) {
                method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
            } else {
                method.invoke(window, 0, Integer.valueOf(i));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @TargetApi(23)
    public static boolean b(Window window, boolean z2) {
        if (Build.VERSION.SDK_INT > 30) {
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
            if (insetsController != null) {
                insetsController.setAppearanceLightStatusBars(z2);
            }
        } else {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z2 ? systemUiVisibility | Utility.DEFAULT_STREAM_BUFFER_SIZE : systemUiVisibility & (-8193));
        }
        if (!DeviceHelper.p()) {
            return true;
        }
        MIUISetStatusBarLightMode(window, z2);
        return true;
    }

    @TargetApi(28)
    public static void c(final Window window) {
        View decorView = window.getDecorView();
        if (decorView != null) {
            if (ViewCompat.isAttachedToWindow(decorView)) {
                f(window, decorView);
            } else {
                decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.flyjingfish.openimagelib.utils.StatusBarHelper.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view) {
                        view.removeOnAttachStateChangeListener(this);
                        StatusBarHelper.f(window, view);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view) {
                    }
                });
            }
        }
    }

    public static void cancelFullScreen(Activity activity) {
        try {
            activity.getWindow().clearFlags(MemoryConstants.KB);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #4 {all -> 0x001f, blocks: (B:4:0x000d, B:13:0x0027, B:9:0x001b, B:6:0x0013), top: B:47:0x000d, inners: #1 }] */
    public static void d(Context context) {
        Throwable th;
        Field field;
        Object objNewInstance;
        Object obj = null;
        field = null;
        field = null;
        field = null;
        Field field2 = null;
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            objNewInstance = cls.newInstance();
            try {
                if (DeviceHelper.q()) {
                    try {
                        field2 = cls.getField("status_bar_height_large");
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    if (field2 == null) {
                        field2 = cls.getField("status_bar_height");
                    }
                } else if (field2 == null) {
                    field2 = cls.getField("status_bar_height");
                }
            } catch (Throwable th3) {
                field = field2;
                obj = objNewInstance;
                th = th3;
                th.printStackTrace();
                objNewInstance = obj;
                field2 = field;
            }
        } catch (Throwable th4) {
            th = th4;
            field = null;
        }
        if (field2 != null && objNewInstance != null) {
            try {
                a = context.getResources().getDimensionPixelSize(Integer.parseInt(field2.get(objNewInstance).toString()));
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        }
        if (a <= 0) {
            try {
                int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
                if (identifier > 0) {
                    a = context.getResources().getDimensionPixelSize(identifier);
                }
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        }
        if (a <= 0) {
            float f = sVirtualDensity;
            if (f == -1.0f) {
                a = (int) ScreenUtils.dp2px(context, 25.0f);
            } else {
                a = (int) ((f * 25.0f) + 0.5f);
            }
        }
    }

    public static boolean e() {
        DeviceHelper.p();
        return DeviceHelper.l() || DeviceHelper.m() || DeviceHelper.n() || DeviceHelper.o();
    }

    @TargetApi(28)
    public static void f(Window window, View view) {
        WindowInsetsController windowInsetsControllerA;
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 && (windowInsetsControllerA = j2.a(window)) != null) {
            c0.a(windowInsetsControllerA, b2.a() | c2.a());
            l2.a(windowInsetsControllerA, 2);
        }
        if (i >= 30) {
            if (r1.a(androidx.window.layout.a.a(window.getWindowManager()).getWindowInsets()) != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (i >= 35) {
                    n.a(attributes, 3);
                } else {
                    n.a(attributes, 1);
                }
                window.setAttributes(attributes);
                return;
            }
            return;
        }
        if (i < 28 || view.getRootWindowInsets() == null || r1.a(view.getRootWindowInsets()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        n.a(attributes2, 1);
        window.setAttributes(attributes2);
    }

    public static boolean g(Activity activity, StatusBarType statusBarType) {
        if (statusBarType == StatusBarType.Miui) {
            return MIUISetStatusBarLightMode(activity.getWindow(), true);
        }
        if (statusBarType == StatusBarType.Flyme) {
            return FlymeSetStatusBarLightMode(activity.getWindow(), true);
        }
        if (statusBarType == StatusBarType.Android6) {
            return b(activity.getWindow(), true);
        }
        return false;
    }

    public static Integer getStatusBarAPITransparentValue(Context context) {
        Integer num = c;
        if (num != null) {
            return num;
        }
        String str = null;
        for (String str2 : context.getPackageManager().getSystemSharedLibraryNames()) {
            if ("touchwiz".equals(str2)) {
                str = "SYSTEM_UI_FLAG_TRANSPARENT_BACKGROUND";
            } else if (str2.startsWith("com.sonyericsson.navigationbar")) {
                str = "SYSTEM_UI_FLAG_TRANSPARENT";
            }
        }
        if (str != null) {
            try {
                Field field = View.class.getField(str);
                if (field != null && field.getType() == Integer.TYPE) {
                    c = Integer.valueOf(field.getInt(null));
                }
            } catch (Exception unused) {
            }
        }
        return c;
    }

    public static int getStatusbarHeight(Context context) {
        if (a == -1) {
            d(context);
        }
        return a;
    }

    public static boolean h() {
        DeviceHelper.h();
        return true;
    }

    public static boolean isFullScreen(Activity activity) {
        try {
            return (activity.getWindow().getAttributes().flags & MemoryConstants.KB) != 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isNotchOfficialSupport() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static int retainSystemUiFlag(Window window, int i, int i2) {
        return (window.getDecorView().getSystemUiVisibility() & i2) == i2 ? i | i2 : i;
    }

    public static void setFullScreen(Activity activity) {
        try {
            activity.getWindow().addFlags(MemoryConstants.KB);
        } catch (Exception unused) {
        }
    }

    public static boolean setStatusBarDarkMode(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (b == StatusBarType.Default) {
            return true;
        }
        if (b == StatusBarType.Miui) {
            return MIUISetStatusBarLightMode(activity.getWindow(), false);
        }
        if (b == StatusBarType.Flyme) {
            return FlymeSetStatusBarLightMode(activity.getWindow(), false);
        }
        if (b == StatusBarType.Android6) {
            return b(activity.getWindow(), false);
        }
        return true;
    }

    public static boolean setStatusBarLightMode(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (b != StatusBarType.Default) {
            return g(activity, b);
        }
        if (e() && MIUISetStatusBarLightMode(activity.getWindow(), true)) {
            b = StatusBarType.Miui;
            return true;
        }
        if (FlymeSetStatusBarLightMode(activity.getWindow(), true)) {
            b = StatusBarType.Flyme;
            return true;
        }
        b(activity.getWindow(), true);
        b = StatusBarType.Android6;
        return true;
    }

    public static void setVirtualDensity(float f) {
        sVirtualDensity = f;
    }

    public static void setVirtualDensityDpi(float f) {
        sVirtualDensityDpi = f;
    }

    public static void translucent(Activity activity) {
        translucent(activity.getWindow());
    }

    public static void translucent(Window window) {
        translucent(window, MemoryConstants.GB);
    }

    public static void translucent(Activity activity, @ColorInt int i) {
        translucent(activity.getWindow(), i);
    }

    @TargetApi(19)
    public static void translucent(Window window, @ColorInt int i) {
        if (h()) {
            if (isNotchOfficialSupport()) {
                c(window);
            }
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
            window.clearFlags(67108864);
            window.addFlags(Target.SIZE_ORIGINAL);
            window.setStatusBarColor(0);
        }
    }
}
