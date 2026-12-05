package com.stephentuso.welcome;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeUtils {
    public static final String a = "com.stephentuso.welcome.WelcomeUtils";

    public static int a(View view, int i, float f, float f2, int i2) {
        if (!(view instanceof ViewGroup)) {
            i(view, i2, i, f, f2);
            return i2 + 1;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            i2 = a(viewGroup.getChildAt(i3), i, f, f2, i2);
        }
        return i2;
    }

    public static void applyParallaxEffect(View view, boolean z, int i, float f, float f2) {
        if (z) {
            a(view, i, f, f2, 0);
        } else {
            b(view, i, f, f2);
        }
    }

    public static void b(View view, int i, float f, float f2) {
        if (!(view instanceof ViewGroup)) {
            i(view, 0, i, f, f2);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            i(viewGroup.getChildAt(i2), i2, i, f, f2);
        }
    }

    public static int c(View view) {
        if (view instanceof ViewGroup) {
            return ((ViewGroup) view).getChildCount();
        }
        return 1;
    }

    public static int d(View view, boolean z) {
        return z ? e(view, 0) : c(view);
    }

    public static int e(View view, int i) {
        if (!(view instanceof ViewGroup)) {
            return i + 1;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            i = e(viewGroup.getChildAt(i2), i);
        }
        return i;
    }

    public static float f(int i, int i2, float f, float f2) {
        return (f + (i * f2)) * (-i2);
    }

    public static boolean g(int i, int i2, boolean z) {
        if (z) {
            if (i <= i2) {
                return false;
            }
        } else if (i >= i2) {
            return false;
        }
        return true;
    }

    public static String getKey(Class<? extends WelcomeActivity> cls) {
        String str;
        String str2 = null;
        try {
            str = (String) cls.getMethod("welcomeKey", null).invoke(null, null);
            try {
                if (str.isEmpty()) {
                    Log.w(a, "welcomeKey() from " + cls.getSimpleName() + " returned an empty string. Is that an accident?");
                }
            } catch (NoSuchMethodException unused) {
                str2 = str;
                str = str2;
            } catch (Exception e) {
                e = e;
                str2 = str;
                e.printStackTrace();
                str = str2;
            }
        } catch (NoSuchMethodException unused2) {
        } catch (Exception e2) {
            e = e2;
        }
        return str == null ? "" : str;
    }

    public static boolean h(TextView textView, String str, Context context) {
        if (str == null || str.equals("")) {
            return false;
        }
        try {
            textView.setTypeface(Typeface.createFromAsset(context.getAssets(), str));
            return true;
        } catch (Exception unused) {
            Log.w(a, "Error setting typeface");
            return false;
        }
    }

    public static void i(View view, int i, int i2, float f, float f2) {
        view.setTranslationX(f(i, i2, f, f2));
    }
}
