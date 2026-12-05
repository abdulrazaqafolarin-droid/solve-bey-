package cn.jpush.android.r;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private boolean a = false;
    private String b = "";
    private WindowManager c;

    public static int a(Context context) {
        int dimensionPixelSize = 48;
        if (context != null) {
            try {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android"));
            } catch (Throwable th) {
                Logger.w("InAppWinManager", "get status bar height error, " + th.getMessage());
            }
        }
        Logger.d("InAppWinManager", "status bar height: " + dimensionPixelSize);
        return dimensionPixelSize;
    }

    private WindowManager b(Context context) {
        if (context != null) {
            return (WindowManager) context.getSystemService("window");
        }
        Logger.w("InAppWinManager", "getWindowManager context is null");
        return null;
    }

    private WindowManager.LayoutParams a(Context context, cn.jpush.android.t.a aVar) {
        if (aVar == null || context == null) {
            return null;
        }
        try {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(aVar.c(), aVar.d(), AnalyticsListener.EVENT_LOAD_ERROR, aVar.a() | 131112, -3);
            layoutParams.x = 0;
            layoutParams.y = a(context);
            layoutParams.dimAmount = 0.3f;
            layoutParams.gravity = aVar.b();
            layoutParams.windowAnimations = 0;
            return layoutParams;
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "[getLayoutParams] error." + th.getMessage());
            return null;
        }
    }

    public void b(Context context, cn.jpush.android.u.b bVar) {
        try {
            if (bVar == null || context == null) {
                Logger.w("InAppWinManager", "destroy param is null, wrapper: " + bVar);
                return;
            }
            View viewE = bVar.e();
            if (viewE != null) {
                if (this.c != null && a(bVar)) {
                    this.c.removeViewImmediate(viewE);
                    this.a = false;
                    Logger.d("InAppWinManager", "[destroy] - window manager removeViewImmediate view succeed.");
                }
                bVar.c();
            }
            this.b = "";
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "notify inapp destroy failed, " + th.getMessage());
        }
    }

    public boolean a(Context context, cn.jpush.android.u.b bVar) {
        try {
            this.b = "";
            if (bVar == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wrapper is null");
                return false;
            }
            cn.jpush.android.t.a aVarK = bVar.k();
            View viewE = bVar.e();
            if (viewE == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wbView is null");
                return false;
            }
            this.c = b(context);
            if (context instanceof Activity) {
                this.b = context.getClass().getCanonicalName();
                context = context.getApplicationContext();
            }
            if (this.c == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, wm is null");
                return false;
            }
            WindowManager.LayoutParams layoutParamsA = a(context, aVarK);
            if (layoutParamsA == null) {
                Logger.w("InAppWinManager", "notify inapp show failed, layout param is null");
                return false;
            }
            this.c.addView(viewE, layoutParamsA);
            bVar.h();
            this.a = true;
            return true;
        } catch (Throwable th) {
            Logger.w("InAppWinManager", "notify inapp show failed, " + th.getMessage());
            return false;
        }
    }

    public boolean b(cn.jpush.android.u.b bVar) {
        return (bVar == null || bVar.e() == null) ? false : true;
    }

    public boolean a(cn.jpush.android.u.b bVar) {
        if (bVar == null || bVar.e() == null) {
            return false;
        }
        boolean zIsShown = bVar.e().isShown();
        Logger.d("InAppWinManager", "webview is displayed, status: " + zIsShown + ", isDisplayed: " + this.a);
        return zIsShown && this.a;
    }

    public boolean a(String str) {
        Logger.d("InAppWinManager", "[checkShouldDestroy], showActivityName: " + this.b + ", curActivityName: " + str);
        return TextUtils.equals(str, this.b);
    }
}
