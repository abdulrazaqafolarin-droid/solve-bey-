package cn.jpush.android.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.ProxyConfig;
import cn.jpush.android.helper.Logger;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Queue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends WebViewClient {
    private final cn.jpush.android.d.d a;
    private final Context b;
    private boolean c = false;
    private String d = "";
    private boolean f = false;
    private Queue<String> e = new PriorityQueue();

    public a(cn.jpush.android.d.d dVar, Context context) {
        this.a = dVar;
        this.b = context;
    }

    public void a(boolean z) {
        this.f = z;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.d = str;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Logger.ww("JPushWebViewClient", "onReceivedSslError stop show:" + webView.getUrl());
        sslErrorHandler.cancel();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Intent intent;
        StringBuilder sb;
        String str2;
        String string = str;
        Context context = webView.getContext();
        Logger.i("JPushWebViewClient", "Url vaule is :" + string);
        try {
            webView.getSettings().setSavePassword(false);
            cn.jpush.android.ad.b.a(webView);
            String str3 = String.format(Locale.ENGLISH, "{\"url\":\"%s\"}", str);
            if (string.endsWith(".mp3")) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndType(Uri.parse(str), "audio/*");
                webView.getContext().startActivity(intent2);
                return true;
            }
            if (!string.endsWith(".mp4") && !string.endsWith(".3gp")) {
                if (string.endsWith(".apk")) {
                    Logger.dd("JPushWebViewClient", "google play not allowed");
                    return true;
                }
                if (string.startsWith(ProxyConfig.MATCH_HTTP)) {
                    cn.jpush.android.d.d dVar = this.a;
                    byte b = dVar.ai;
                    if (b == 0) {
                        cn.jpush.android.helper.c.a(dVar.d, 1016L, str3, this.b);
                    } else {
                        cn.jpush.android.helper.c.a(dVar.d, "", b, 1016L, this.b, null, str3);
                    }
                    return false;
                }
                if (!string.startsWith("mailto")) {
                    return a(string);
                }
                if (string.lastIndexOf("direct=") < 0 && !string.startsWith("mailto")) {
                    if (string.indexOf("?") > 0) {
                        sb = new StringBuilder();
                        sb.append(string);
                        str2 = "&direct=false";
                    } else {
                        sb = new StringBuilder();
                        sb.append(string);
                        str2 = "?direct=false";
                    }
                    sb.append(str2);
                    string = sb.toString();
                    string.lastIndexOf("direct=");
                }
                int iIndexOf = string.indexOf("?");
                String strSubstring = string.substring(0, iIndexOf);
                String strSubstring2 = string.substring(iIndexOf);
                Logger.v("JPushWebViewClient", "Uri: " + strSubstring);
                Logger.v("JPushWebViewClient", "QueryString: " + strSubstring2);
                if (strSubstring.startsWith("mailto")) {
                    String[] strArrSplit = strSubstring.split(":");
                    if (strArrSplit.length == 2) {
                        int iIndexOf2 = strSubstring2.indexOf("title=") + 6;
                        int iIndexOf3 = strSubstring2.indexOf("&content=");
                        String strSubstring3 = strSubstring2.substring(iIndexOf2, iIndexOf3);
                        String strSubstring4 = strSubstring2.substring(iIndexOf3 + 9);
                        String[] strArr = {strArrSplit[1]};
                        intent = new Intent("android.intent.action.SEND");
                        intent.setType("plain/text");
                        intent.putExtra("android.intent.extra.EMAIL", strArr);
                        intent.putExtra("android.intent.extra.SUBJECT", strSubstring3);
                        intent.putExtra("android.intent.extra.TEXT", strSubstring4);
                    } else {
                        intent = null;
                    }
                } else {
                    intent = null;
                }
                if (intent != null) {
                    context.startActivity(intent);
                }
                cn.jpush.android.d.d dVar2 = this.a;
                byte b2 = dVar2.ai;
                if (b2 == 0) {
                    cn.jpush.android.helper.c.a(dVar2.d, 1016L, str3, this.b);
                } else {
                    cn.jpush.android.helper.c.a(dVar2.d, "", b2, 1016L, this.b, null, str3);
                }
                return true;
            }
            Intent intent3 = new Intent("android.intent.action.VIEW");
            intent3.setDataAndType(Uri.parse(str), "video/*");
            webView.getContext().startActivity(intent3);
            return true;
        } catch (Throwable unused) {
            Logger.e("JPushWebViewClient", "Invalid url");
            return true;
        }
    }

    private boolean a(String str) {
        boolean z = false;
        try {
            Intent intentA = str.startsWith("android-app://") ? cn.jpush.android.ad.b.a(str, 2) : cn.jpush.android.ad.b.a(str, 1);
            Context context = this.b;
            if (context != null && intentA != null) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && packageManager.resolveActivity(intentA, 0) == null) {
                    Logger.w("JPushWebViewClient", "open deeplink intent can be not resolved, url: " + str);
                    return true;
                }
                intentA.addCategory("android.intent.category.BROWSABLE");
                if (!str.startsWith("android-app://")) {
                    intentA.setComponent(null);
                }
                Intent intentA2 = cn.jpush.android.ad.b.a(str, 0);
                intentA2.setFlags(268435456);
                this.b.startActivity(intentA2);
                Logger.d("JPushWebViewClient", "h5 open deeplink success, url: " + str);
            }
            z = true;
        } catch (Throwable th) {
            Logger.w("JPushWebViewClient", "[openDeeplink] Bad URI " + str + ": " + th.getMessage());
        }
        long j2 = z ? 976L : 977L;
        cn.jpush.android.d.d dVar = this.a;
        byte b = dVar.ai;
        if (b == 0) {
            cn.jpush.android.helper.c.a(dVar.d, j2, this.b);
        } else {
            cn.jpush.android.helper.c.a(dVar.d, "", b, j2, this.b);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }
}
