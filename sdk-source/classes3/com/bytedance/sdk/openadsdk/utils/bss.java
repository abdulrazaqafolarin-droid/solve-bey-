package com.bytedance.sdk.openadsdk.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Picture;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.r1;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bss {
    private static float bob = -1.0f;
    private static int csi = -1;
    private static int dgq = -1;
    private static int fou = -1;
    private static float kq = -1.0f;
    private static float nn = -1.0f;
    private static int oq = -1;
    private static int rhi = -1;
    private static WindowManager rjo = null;
    private static ViewConfiguration syt = null;
    private static Boolean ubx = null;
    private static final Object vvw = new Object();
    private static boolean wki = true;

    private static boolean bob() {
        return kq < 0.0f || oq < 0 || bob < 0.0f || fou < 0 || csi < 0;
    }

    public static int csi(Context context) {
        kq(context);
        return csi;
    }

    public static float dgq(Context context) {
        kq(context);
        return bob;
    }

    public static int fou(Context context) {
        kq(context);
        return bob(context, fou);
    }

    private static boolean kq(int i) {
        return i == 0 || i == 8 || i == 4;
    }

    public static boolean mxq(Context context) {
        String str = Build.MODEL;
        return str.equals("IN2010") || str.equals("IN2020") || str.equals("KB2000") || str.startsWith("ONEPLUS");
    }

    public static int nn(Context context) {
        kq(context);
        return oq;
    }

    public static boolean nze(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("android.util.FtFeature");
            return ((Boolean) clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static int rhi(Context context) {
        if (context == null) {
            com.bytedance.sdk.openadsdk.core.sns.kq();
        }
        if (context == null) {
            return rhi;
        }
        if (context.getResources() != null && context.getResources().getConfiguration() != null) {
            rhi = context.getResources().getConfiguration().smallestScreenWidthDp;
        }
        return rhi;
    }

    public static int rjo(Context context) {
        kq(context);
        return bob(context, csi);
    }

    public static boolean sns(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", "string", "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            return (string == null || TextUtils.isEmpty(string)) ? false : true;
        } catch (Exception unused) {
        }
    }

    public static boolean suf(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            return ((Boolean) clsLoadClass.getMethod("hasNotchInScreen", null).invoke(clsLoadClass, null)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException | Exception unused) {
            return false;
        }
    }

    public static float syt(Context context) {
        kq(context, true);
        return kq;
    }

    public static Pair<Integer, Integer> ubx(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.sns.kq();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair<>(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public static int vvw(Context context) {
        return ((Integer) ubx(context).second).intValue();
    }

    public static boolean wcx(Context context) {
        return context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    public static int wki(Context context) {
        return ((Integer) ubx(context).first).intValue();
    }

    public static int bob(Context context, float f) {
        kq(context, true);
        float fSyt = syt(context);
        if (fSyt <= 0.0f) {
            fSyt = 1.0f;
        }
        return (int) ((f / fSyt) + 0.5f);
    }

    public static void kq(Context context) {
        kq(context, false);
    }

    public static int oq(Context context, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return Float.valueOf(kq(context, f, true)).intValue();
    }

    public static void csi(View view) {
        if (view == null) {
            return;
        }
        final WeakReference weakReference = new WeakReference(view);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.bss.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    bss.kq(view2, 8);
                    view2.setAlpha(1.0f);
                }
            }
        });
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.start();
    }

    public static boolean fou(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void kq(Context context, boolean z2) {
        Context contextKq = context == null ? com.bytedance.sdk.openadsdk.core.sns.kq() : context;
        if (contextKq == null) {
            return;
        }
        rjo = (WindowManager) contextKq.getSystemService("window");
        if (bob() || z2) {
            DisplayMetrics displayMetrics = contextKq.getResources().getDisplayMetrics();
            kq = displayMetrics.density;
            oq = displayMetrics.densityDpi;
            bob = displayMetrics.scaledDensity;
            fou = displayMetrics.widthPixels;
            csi = displayMetrics.heightPixels;
        }
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return;
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.orientation == 1) {
            int i = fou;
            int i2 = csi;
            if (i > i2) {
                fou = i2;
                csi = i;
            }
        } else {
            int i3 = fou;
            int i4 = csi;
            if (i3 < i4) {
                fou = i4;
                csi = i3;
            }
        }
        rhi = configuration.smallestScreenWidthDp;
    }

    public static int[] oq(Context context) {
        if (context == null) {
            return null;
        }
        if (rjo == null) {
            rjo = (WindowManager) com.bytedance.sdk.openadsdk.core.sns.kq().getSystemService("window");
        }
        int[] iArr = new int[2];
        WindowManager windowManager = rjo;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            try {
                Point point = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                i = point.x;
                i2 = point.y;
            } catch (Exception unused) {
            }
            iArr[0] = i;
            iArr[1] = i2;
        }
        if (iArr[0] <= 0 || iArr[1] <= 0) {
            DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
            iArr[0] = displayMetrics2.widthPixels;
            iArr[1] = displayMetrics2.heightPixels;
        }
        return iArr;
    }

    public static void rjo(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static int bob(Context context) {
        kq(context);
        return fou;
    }

    public static boolean fou(Activity activity) {
        DisplayCutout displayCutoutA;
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        try {
            WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                displayCutoutA = r1.a(rootWindowInsets);
                wki = false;
            } else {
                displayCutoutA = null;
            }
            return displayCutoutA != null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e.getMessage());
            return false;
        }
    }

    @Nullable
    public static int[] bob(View view) {
        if (view != null) {
            return new int[]{view.getWidth(), view.getHeight()};
        }
        return null;
    }

    public static void rhi(View view) {
        if (view == null) {
            return;
        }
        kq(view, 0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.utils.bss.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationEnd(animator);
            }
        });
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    public static boolean bob(Activity activity) {
        if (ubx == null) {
            synchronized (vvw) {
                try {
                    if (ubx == null) {
                        String strKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("cutout_devices", "");
                        String str = Build.MODEL;
                        if (!TextUtils.isEmpty(strKq) && !TextUtils.isEmpty(str)) {
                            try {
                                JSONArray jSONArray = new JSONArray(strKq);
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    if (str.equals(jSONArray.getString(i))) {
                                        ubx = Boolean.TRUE;
                                        return true;
                                    }
                                }
                            } catch (Exception e) {
                                com.bytedance.sdk.component.utils.fax.bob("UIUtils", e.getMessage());
                            }
                        }
                        ubx = Boolean.valueOf(fou(activity) || kq("ro.miui.notch", activity) == 1 || suf(activity) || wcx(activity) || nze(activity) || mxq(activity) || sns(activity));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ubx.booleanValue();
    }

    public static float kq(Context context, float f) {
        kq(context);
        return f * dgq(context);
    }

    public static int[] oq(View view) {
        if (view == null) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static float kq(Context context, float f, boolean z2) {
        kq(context);
        return (f * syt(context)) + (z2 ? 0.5f : 0.0f);
    }

    public static void oq(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(1792);
            activity.getWindow().clearFlags(1792);
        } catch (Exception unused) {
        }
    }

    @Nullable
    public static int[] kq(View view) {
        if (view == null || view.getVisibility() != 0) {
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static boolean oq() {
        return wki && Build.VERSION.SDK_INT >= 28;
    }

    private static Bitmap oq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        if (rhiVar == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rhiVar.getWidth(), rhiVar.getHeight(), Bitmap.Config.RGB_565);
            rhiVar.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void kq(View view, int i) {
        if (view == null || view.getVisibility() == i || !kq(i)) {
            return;
        }
        view.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bob(final com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, String str2, final Bitmap bitmap, final String str3, final long j) {
        if (bitmap != null) {
            try {
                if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0 && !bitmap.isRecycled()) {
                    com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, str, str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.utils.bss.4
                        @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                        public JSONObject bob() {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                int iKq = bss.kq(bitmap);
                                jSONObject.put("url", str3);
                                long j2 = j;
                                if (j2 != -1) {
                                    jSONObject.put("page_id", j2);
                                }
                                jSONObject.put("render_type", "h5");
                                jSONObject.put("render_type_2", 0);
                                jSONObject.put("is_blank", iKq == 100 ? 1 : 0);
                                jSONObject.put("is_playable", com.bytedance.sdk.openadsdk.core.model.ha.oq(umlVar) ? 1 : 0);
                                jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().kq(umlVar) ? 1 : 0);
                            } catch (JSONException unused) {
                            }
                            return jSONObject;
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob("UIUtils", "(Developers can ignore this detection exception)checkWebViewIsTransparent->throwable ex>>>".concat(String.valueOf(th)));
            }
        }
    }

    public static void kq(TextView textView, CharSequence charSequence) {
        if (textView == null || TextUtils.isEmpty(charSequence)) {
            return;
        }
        textView.setText(charSequence);
    }

    public static void kq(View view, int i, int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        kq(view, (ViewGroup.MarginLayoutParams) layoutParams, i, i2, i3, i4);
    }

    private static ArrayList<Integer> oq(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = width * height;
            int[] iArr = new int[i];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = iArr[i2];
                arrayList.add(Integer.valueOf(Color.rgb((16711680 & i3) >> 16, (65280 & i3) >> 8, i3 & 255)));
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void kq(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4) {
        if (view == null || marginLayoutParams == null) {
            return;
        }
        if (marginLayoutParams.leftMargin == i && marginLayoutParams.topMargin == i2 && marginLayoutParams.rightMargin == i3 && marginLayoutParams.bottomMargin == i4) {
            return;
        }
        if (i != -3) {
            marginLayoutParams.leftMargin = i;
        }
        if (i2 != -3) {
            marginLayoutParams.topMargin = i2;
        }
        if (i3 != -3) {
            marginLayoutParams.rightMargin = i3;
        }
        if (i4 != -3) {
            marginLayoutParams.bottomMargin = i4;
        }
        view.setLayoutParams(marginLayoutParams);
    }

    public static void oq(View view, final float f) {
        if (view != null && f > 0.0f) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.utils.bss.5
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    if (outline == null) {
                        return;
                    }
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            view.setClipToOutline(true);
        }
    }

    private static Bitmap kq(WebView webView) {
        Bitmap bitmapCreateBitmap = null;
        try {
            Picture pictureCapturePicture = webView.capturePicture();
            bitmapCreateBitmap = Bitmap.createBitmap(pictureCapturePicture.getWidth(), pictureCapturePicture.getHeight(), Bitmap.Config.ARGB_8888);
            pictureCapturePicture.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", th.getMessage());
            return bitmapCreateBitmap;
        }
    }

    public static float kq() {
        float f = nn;
        if (f > 0.0f) {
            return f;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.sns.kq().getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0.0f;
        }
        float dimensionPixelSize = resources.getDimensionPixelSize(identifier);
        nn = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void kq(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            activity.getWindow().getDecorView().setSystemUiVisibility(3846);
            activity.getWindow().addFlags(1792);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e.getMessage());
        }
    }

    public static int kq(String str, Activity activity) {
        if (!ibd.csi()) {
            return 0;
        }
        try {
            Class<?> clsLoadClass = activity.getClassLoader().loadClass("android.os.SystemProperties");
            return ((Integer) clsLoadClass.getMethod("getInt", String.class, Integer.TYPE).invoke(clsLoadClass, new String(str), 0)).intValue();
        } catch (ClassNotFoundException e) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e.getMessage());
            return 0;
        } catch (IllegalAccessException e2) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e2.getMessage());
            return 0;
        } catch (IllegalArgumentException e3) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e3.getMessage());
            return 0;
        } catch (NoSuchMethodException e4) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e4.getMessage());
            return 0;
        } catch (InvocationTargetException e5) {
            com.bytedance.sdk.component.utils.fax.bob("UIUtils", e5.getMessage());
            return 0;
        }
    }

    public static void kq(View view, View.OnClickListener onClickListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.fax.bob("OnclickListener ", str + " is null , can not set OnClickListener !!!");
            return;
        }
        view.setOnClickListener(onClickListener);
    }

    public static void kq(View view, View.OnTouchListener onTouchListener, String str) {
        if (view == null) {
            com.bytedance.sdk.component.utils.fax.bob("OnTouchListener ", str + " is null , can not set OnTouchListener !!!");
            return;
        }
        view.setOnTouchListener(onTouchListener);
    }

    public static void kq(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
    }

    public static void kq(TextView textView, com.bytedance.sdk.openadsdk.core.widget.mxq mxqVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        kq(textView, mxqVar, umlVar, 14);
    }

    public static void kq(TextView textView, com.bytedance.sdk.openadsdk.core.widget.mxq mxqVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar, int i) {
        kq(textView, mxqVar, (umlVar == null || umlVar.xo() == null) ? -1.0d : umlVar.xo().fou(), i);
    }

    public static void kq(TextView textView, com.bytedance.sdk.openadsdk.core.widget.mxq mxqVar, double d, int i) {
        if (d == -1.0d) {
            if (textView != null) {
                textView.setVisibility(8);
            }
            mxqVar.setVisibility(8);
        } else {
            if (textView != null) {
                textView.setText(String.format(Locale.getDefault(), "%.1f", Double.valueOf(d)));
            }
            kq(mxqVar, d, i);
        }
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.widget.mxq mxqVar, double d, int i) {
        if (d < 0.0d) {
            mxqVar.setVisibility(8);
        } else {
            mxqVar.setVisibility(0);
            mxqVar.kq(d, i);
        }
    }

    public static Bitmap kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        WebView webView = rhiVar.getWebView();
        int layerType = webView.getLayerType();
        webView.setLayerType(1, null);
        Bitmap bitmapOq = oq(rhiVar);
        if (bitmapOq == null) {
            bitmapOq = kq(webView);
        }
        webView.setLayerType(layerType, null);
        if (bitmapOq == null) {
            return null;
        }
        return com.bytedance.sdk.component.utils.fou.kq(bitmapOq, bitmapOq.getWidth() / 6, bitmapOq.getHeight() / 6);
    }

    public static void kq(final com.bytedance.sdk.openadsdk.core.model.uml umlVar, final String str, final String str2, final Bitmap bitmap, final String str3, final long j) {
        nz.oq(new com.bytedance.sdk.component.syt.syt("startCheckPlayableStatusPercentage") { // from class: com.bytedance.sdk.openadsdk.utils.bss.3
            @Override // java.lang.Runnable
            public void run() {
                bss.bob(umlVar, str, str2, bitmap, str3, j);
            }
        }, 10);
    }

    public static int kq(Bitmap bitmap) {
        try {
            ArrayList<Integer> arrayListOq = oq(bitmap);
            if (arrayListOq == null) {
                return -1;
            }
            HashMap map = new HashMap();
            for (Integer num : arrayListOq) {
                if (map.containsKey(num)) {
                    Integer numValueOf = Integer.valueOf(((Integer) map.get(num)).intValue() + 1);
                    map.remove(num);
                    map.put(num, numValueOf);
                } else {
                    map.put(num, 1);
                }
            }
            int iIntValue = 0;
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (i < iIntValue2) {
                    iIntValue = ((Integer) entry.getKey()).intValue();
                    i = iIntValue2;
                }
            }
            if (iIntValue == 0) {
                return -1;
            }
            return (int) ((i / ((bitmap.getWidth() * bitmap.getHeight()) * 1.0f)) * 100.0f);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static boolean kq(float f, float f2, Context context) {
        if (f != -1.0f && f2 != -1.0f) {
            if (syt == null) {
                syt = ViewConfiguration.get(context);
            }
            if (dgq == -1) {
                dgq = syt.getScaledTouchSlop();
            }
            if (f - f2 > dgq) {
                return true;
            }
        }
        return false;
    }

    public static void kq(boolean z2) {
        ubx = Boolean.valueOf(z2);
    }
}
