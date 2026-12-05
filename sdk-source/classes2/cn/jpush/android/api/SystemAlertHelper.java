package cn.jpush.android.api;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageButton;
import androidx.webkit.ProxyConfig;
import cn.jpush.android.ad.b;
import cn.jpush.android.ad.g;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.webview.bridge.HostJsScope;
import cn.jpush.android.webview.bridge.a;
import com.applovin.sdk.AppLovinErrorCodes;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class SystemAlertHelper {
    private static int a = 400;
    private static int b = 600;
    private static ImageButton c;
    private static WindowManager d;
    private static WebView e;

    private static DisplayMetrics a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics == null) {
            return null;
        }
        Logger.d("SystemAlertHelper", "width : " + displayMetrics.widthPixels);
        Logger.d("SystemAlertHelper", "height : " + displayMetrics.heightPixels);
        Logger.d("SystemAlertHelper", "density : " + displayMetrics.density);
        Logger.d("SystemAlertHelper", "densityDpi : " + displayMetrics.densityDpi);
        Logger.d("SystemAlertHelper", "xdpi : " + displayMetrics.xdpi);
        Logger.d("SystemAlertHelper", "ydpi : " + displayMetrics.ydpi);
        return displayMetrics;
    }

    public static void close() {
        WindowManager windowManager = d;
        if (windowManager == null) {
            return;
        }
        try {
            WebView webView = e;
            if (webView != null) {
                windowManager.removeView(webView);
            }
            ImageButton imageButton = c;
            if (imageButton != null) {
                d.removeView(imageButton);
            }
        } catch (Throwable unused) {
        }
        d = null;
        e = null;
        c = null;
    }

    public static Bitmap getImageFromAssetsFile(Context context, String str) {
        Bitmap bitmapDecodeStream = null;
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
            inputStreamOpen.close();
            return bitmapDecodeStream;
        } catch (IOException unused) {
            return bitmapDecodeStream;
        }
    }

    public static int getWindowHeight() {
        return b;
    }

    public static int getWindowWidth() {
        return a;
    }

    public static void startActivityByName(WebView webView, String str, String str2) {
        Context appContext;
        Logger.d("SystemAlertHelper", "action --- startActivityByName--------activityName : " + str + "----- params : " + str2);
        if (TextUtils.isEmpty(str)) {
            Logger.ee("SystemAlertHelper", "The activity name is null or empty, Give up..");
        }
        if (webView == null || (appContext = JPushConstants.getAppContext(webView.getContext())) == null) {
            return;
        }
        try {
            Intent intent = new Intent(webView.getContext(), Class.forName(str));
            intent.putExtra(JPushInterface.EXTRA_ACTIVITY_PARAM, str2);
            intent.setFlags(268435456);
            appContext.startActivity(intent);
            close();
        } catch (Exception unused) {
            Logger.ee("SystemAlertHelper", "The activity name is invalid, Give up..");
        }
    }

    public static void systemAlert() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, WindowManager windowManager, WebView webView, ImageButton imageButton) {
        int i2;
        int i3;
        DisplayMetrics displayMetricsA = a(context);
        if (displayMetricsA != null) {
            int i4 = (displayMetricsA.widthPixels * 3) / 4;
            a = i4;
            int i5 = displayMetricsA.heightPixels / 2;
            b = i5;
            i2 = i4 / 2;
            i3 = -(i5 / 2);
        } else {
            i2 = 200;
            i3 = AppLovinErrorCodes.INCENTIVIZED_NO_AD_PRELOADED;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.format = 1;
        layoutParams.gravity = 17;
        layoutParams.type = 2003;
        layoutParams.flags |= 552;
        layoutParams.width = a;
        layoutParams.height = b;
        layoutParams.x = -1;
        layoutParams.y = -1;
        windowManager.addView(webView, layoutParams);
        imageButton.setBackgroundColor(context.getResources().getColor(R.color.transparent));
        imageButton.setImageDrawable(context.getResources().getDrawable(context.getResources().getIdentifier("jpush_close", "drawable", context.getPackageName())));
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.y = i3;
        layoutParams.x = i2;
        windowManager.addView(imageButton, layoutParams);
    }

    public static void systemAlert(final Context context, final d dVar) {
        new Handler(Looper.getMainLooper()).post(new g("SystemAlertHelper#systemAlert") { // from class: cn.jpush.android.api.SystemAlertHelper.1
            @Override // cn.jpush.android.ad.g
            @SuppressLint({"NewApi"})
            public void a() {
                String str = dVar.Z;
                if (TextUtils.isEmpty(str)) {
                    Logger.e("SystemAlertHelper", " not Rich Notification");
                    return;
                }
                WindowManager unused = SystemAlertHelper.d = (WindowManager) context.getSystemService("window");
                WebView unused2 = SystemAlertHelper.e = new WebView(context);
                ImageButton unused3 = SystemAlertHelper.c = new ImageButton(context);
                SystemAlertHelper.b(context, SystemAlertHelper.d, SystemAlertHelper.e, SystemAlertHelper.c);
                SystemAlertHelper.e.setHorizontalScrollBarEnabled(false);
                SystemAlertHelper.e.setVerticalScrollBarEnabled(false);
                SystemAlertHelper.e.setScrollbarFadingEnabled(true);
                SystemAlertHelper.e.setScrollBarStyle(33554432);
                b.c(SystemAlertHelper.e.getSettings());
                b.a(SystemAlertHelper.e);
                SystemAlertHelper.e.setWebChromeClient(new a("JPushWeb", HostJsScope.class, null, null));
                SystemAlertHelper.e.setWebViewClient(new cn.jpush.android.ui.a(dVar, context));
                if (!TextUtils.isEmpty(str) && str.startsWith(ProxyConfig.MATCH_HTTP)) {
                    SystemAlertHelper.e.loadUrl(str);
                }
                SystemAlertHelper.c.setOnClickListener(new View.OnClickListener() { // from class: cn.jpush.android.api.SystemAlertHelper.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SystemAlertHelper.close();
                    }
                });
            }
        });
    }
}
