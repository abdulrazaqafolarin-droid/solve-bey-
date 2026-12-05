package cn.jpush.android.ui;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.ad.l;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.webview.bridge.HostJsScope;
import com.azure.core.implementation.logging.LoggingKeys;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends ProxyActivityAction {
    public static cn.jpush.android.webview.bridge.d a;
    private String b;
    private WebView c;
    private cn.jpush.android.d.d d = null;

    private cn.jpush.android.d.d a(Activity activity, Intent intent) {
        cn.jpush.android.d.d dVarB = cn.jpush.android.x.b.b(activity.getApplicationContext(), activity.getIntent());
        if (dVarB != null) {
            return dVarB;
        }
        Logger.dd("PopWinActivityImpl", "parse entity form plugin plateform");
        String string = intent.getData() != null ? intent.getData().toString() : null;
        if (TextUtils.isEmpty(string) && intent.getExtras() != null) {
            string = intent.getExtras().getString("JMessageExtra");
        }
        return cn.jpush.android.ac.d.a(activity, string, "");
    }

    private void b(Activity activity) {
        int identifier = activity.getResources().getIdentifier("jpush_popwin_layout", TtmlNode.TAG_LAYOUT, activity.getPackageName());
        if (identifier == 0) {
            Logger.ee("PopWinActivityImpl", "Please add layout resource jpush_popwin_layout.xml to res/layout !");
            activity.finish();
            return;
        }
        activity.setContentView(identifier);
        int identifier2 = activity.getResources().getIdentifier("wvPopwin", TtmlNode.ATTR_ID, activity.getPackageName());
        if (identifier2 == 0) {
            Logger.ee("PopWinActivityImpl", "Please use default code in jpush_popwin_layout.xml!");
            activity.finish();
            return;
        }
        WebView webView = (WebView) activity.findViewById(identifier2);
        this.c = webView;
        if (webView == null) {
            Logger.ee("PopWinActivityImpl", "Can not get webView in layout file!");
            activity.finish();
            return;
        }
        webView.setScrollbarFadingEnabled(true);
        this.c.setScrollBarStyle(33554432);
        WebSettings settings = this.c.getSettings();
        settings.setDomStorageEnabled(true);
        cn.jpush.android.ad.b.c(settings);
        cn.jpush.android.ad.b.a(this.c);
        cn.jpush.android.ad.b.a(settings);
        settings.setSavePassword(false);
        this.c.setBackgroundColor(0);
        a = new cn.jpush.android.webview.bridge.d(activity, this.d);
        Logger.dd("PopWinActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
        a();
        this.c.setWebChromeClient(new cn.jpush.android.webview.bridge.a("JPushWeb", HostJsScope.class, null, null));
        this.c.setWebViewClient(new a(this.d, activity));
        HostJsScope.setWebViewHelper(a);
    }

    private void c(Activity activity) {
        cn.jpush.android.d.d dVar = this.d;
        String str = dVar.ab;
        String str2 = dVar.Z;
        Logger.d("PopWinActivityImpl", "showUrl = " + str2);
        if (TextUtils.isEmpty(str) || !new File(str.replace("file://", "")).exists()) {
            this.c.loadUrl(str2);
        } else {
            this.c.loadUrl(str);
        }
        cn.jpush.android.d.d dVar2 = this.d;
        byte b = dVar2.ai;
        if (b == 0) {
            cn.jpush.android.helper.c.a(this.b, 1000L, activity);
        } else {
            cn.jpush.android.helper.c.a(dVar2.d, "", b, 1000L, activity);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        byte b;
        cn.jpush.android.d.d dVar = this.d;
        if (dVar == null || (b = dVar.ai) == 0) {
            cn.jpush.android.helper.c.a(this.b, 1006L, activity);
        } else {
            cn.jpush.android.helper.c.a(this.b, "", b, 1006L, activity);
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        cn.jpush.android.ad.b.e(activity);
        a(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        WebView webView = this.c;
        if (webView != null) {
            webView.removeAllViews();
            this.c.destroy();
            this.c = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str) || !str.equals("start_push_activity") || this.d == null || this.c == null) {
            return;
        }
        String string = bundle.getString(LoggingKeys.URL_KEY);
        if (!TextUtils.isEmpty(string)) {
            this.d.Z = string;
            Intent intent = new Intent(activity, (Class<?>) PushActivity.class);
            intent.putExtra("msg_data", this.d.c());
            intent.putExtra(PushActivity.FROM_OTHER_WAY, true);
            intent.setFlags(335544320);
            activity.startActivity(intent);
        }
        activity.finish();
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i2, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        WebView webView = this.c;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        WebView webView = this.c;
        if (webView != null) {
            webView.onResume();
            HostJsScope.setWebViewHelper(a);
        }
    }

    private void a() {
        try {
            l.a(this.c, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{a, "JPushWeb"});
        } catch (Throwable th) {
            Logger.e("PopWinActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    private void a(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                if (cn.jpush.android.x.b.a(activity, activity.getIntent())) {
                    cn.jpush.android.d.d dVarA = a(activity, activity.getIntent());
                    this.d = dVarA;
                    if (dVarA != null) {
                        this.b = dVarA.d;
                        b(activity);
                        c(activity);
                        cn.jpush.android.k.a.a(activity, this.d);
                    } else {
                        Logger.ww("PopWinActivityImpl", "Warning，null message entity! Close PopWinActivity!");
                        activity.finish();
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                Logger.ee("PopWinActivityImpl", "Extra data is not serializable!" + th);
            }
        } else {
            Logger.ww("PopWinActivityImpl", "PopWinActivity get NULL intent!");
        }
        activity.finish();
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onRestart(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStop(Activity activity) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onConfigurationChanged(Activity activity, Configuration configuration) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onStart(Activity activity, Intent intent) {
    }
}
