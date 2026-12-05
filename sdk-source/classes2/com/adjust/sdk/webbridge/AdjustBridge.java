package com.adjust.sdk.webbridge;

import android.app.Application;
import android.webkit.WebView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AdjustBridge {
    private static AdjustBridgeInstance defaultInstance;

    public static synchronized AdjustBridgeInstance getDefaultInstance() {
        try {
            if (defaultInstance == null) {
                defaultInstance = new AdjustBridgeInstance();
            }
        } catch (Throwable th) {
            throw th;
        }
        return defaultInstance;
    }

    public static synchronized AdjustBridgeInstance registerAndGetInstance(Application application, WebView webView) {
        try {
            if (defaultInstance == null) {
                defaultInstance = new AdjustBridgeInstance(application, webView);
            }
        } catch (Throwable th) {
            throw th;
        }
        return defaultInstance;
    }

    public static void setApplicationContext(Application application) {
        getDefaultInstance().setApplicationContext(application);
    }

    public static void setWebView(WebView webView) {
        getDefaultInstance().setWebView(webView);
    }

    public static synchronized void unregister() {
        try {
            AdjustBridgeInstance adjustBridgeInstance = defaultInstance;
            if (adjustBridgeInstance != null) {
                adjustBridgeInstance.unregister();
            }
            defaultInstance = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
