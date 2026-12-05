package cn.jpush.android.ui;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.ad.g;
import cn.jpush.android.ad.l;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.ProxyActivityAction;
import cn.jpush.android.webview.bridge.HostJsScope;
import java.io.File;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c extends ProxyActivityAction {
    public static cn.jpush.android.webview.bridge.d a;
    private cn.jpush.android.d.d c;
    private String e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WebView f401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RelativeLayout f402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageButton f404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ProgressBar f405k;
    private a l;
    private int b = 0;
    private boolean d = false;
    private boolean f = false;
    private View.OnClickListener m = new View.OnClickListener() { // from class: cn.jpush.android.ui.c.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view != null) {
                try {
                    if (view.getContext() == null || !(view.getContext() instanceof Activity)) {
                        return;
                    }
                    ((Activity) view.getContext()).onBackPressed();
                } catch (Throwable unused) {
                }
            }
        }
    };

    private void b() {
        try {
            l.a(this.f401g, "addJavascriptInterface", new Class[]{Object.class, String.class}, new Object[]{a, "JPushWeb"});
        } catch (Throwable th) {
            Logger.e("PushActivityImpl", "addJavascriptInterface failed:" + th.toString());
        }
    }

    private void c(Activity activity) {
        try {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.flags &= -1025;
            activity.getWindow().setAttributes(attributes);
            activity.getWindow().clearFlags(512);
        } catch (Throwable unused) {
            Logger.w("PushActivityImpl", "quitFullScreen errno");
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onBackPressed(Activity activity) {
        byte b;
        WebView webView = this.f401g;
        if (webView != null && webView.canGoBack()) {
            this.f401g.goBack();
            return;
        }
        cn.jpush.android.d.d dVar = this.c;
        if (dVar == null || (b = dVar.ai) == 0) {
            cn.jpush.android.helper.c.a(this.e, 1006L, activity);
        } else {
            cn.jpush.android.helper.c.a(this.e, "", b, 1006L, activity);
        }
        a(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onCreate(Activity activity, Bundle bundle) {
        cn.jpush.android.ad.b.e(activity);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onCreateOptionsMenu(Activity activity, Menu menu) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onDestroy(Activity activity) {
        WebView webView = this.f401g;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                Logger.d("PushActivityImpl", "webview parent view " + parent.toString());
                ((ViewGroup) parent).removeView(this.f401g);
            }
            this.f401g.getSettings().setJavaScriptEnabled(false);
            this.f401g.clearCache(true);
            this.f401g.clearHistory();
            this.f401g.clearView();
            this.f401g.removeAllViews();
            this.f401g.clearSslPreferences();
            this.f401g.destroy();
            this.f401g = null;
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onEvent(Activity activity, String str, Bundle bundle) {
        if (TextUtils.isEmpty(str) || !str.equals("push_show_titlebar")) {
            return;
        }
        activity.runOnUiThread(new g("PushActivityImpl#onEvent") { // from class: cn.jpush.android.ui.c.1
            @Override // cn.jpush.android.ad.g
            public void a() {
                c.this.a();
            }
        });
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public boolean onKeyDown(Activity activity, int i2, KeyEvent keyEvent) {
        return false;
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onNewIntent(Activity activity, Intent intent) {
        activity.setIntent(intent);
        b(activity);
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onPause(Activity activity) {
        WebView webView = this.f401g;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // cn.jpush.android.local.ProxyActivityAction
    public void onResume(Activity activity) {
        WebView webView = this.f401g;
        if (webView != null) {
            webView.onResume();
            HostJsScope.setWebViewHelper(a);
        }
    }

    private cn.jpush.android.d.d a(Activity activity, Intent intent) {
        cn.jpush.android.d.d dVarB = cn.jpush.android.x.b.b(activity, activity.getIntent());
        if (dVarB != null) {
            return dVarB;
        }
        Logger.dd("PushActivityImpl", "parse entity form plugin plateform");
        String string = intent.getData() != null ? intent.getData().toString() : null;
        if (TextUtils.isEmpty(string) && intent.getExtras() != null) {
            string = intent.getExtras().getString("JMessageExtra");
        }
        Logger.d("PushActivityImpl", "content:" + string);
        return cn.jpush.android.ac.d.a(activity, string, "");
    }

    private void b(Activity activity) {
        if (activity.getIntent() != null) {
            try {
                if (cn.jpush.android.x.b.a(activity, activity.getIntent())) {
                    this.d = activity.getIntent().getBooleanExtra(PushActivity.FROM_OTHER_WAY, false);
                    cn.jpush.android.d.d dVarA = a(activity, activity.getIntent());
                    this.c = dVarA;
                    if (dVarA != null) {
                        this.e = dVarA.d;
                        this.f = !TextUtils.isEmpty(dVarA.bh);
                        a(activity, this.c);
                        cn.jpush.android.k.a.a(activity, this.c);
                    } else {
                        Logger.ww("PushActivityImpl", "Warning，null message entity! Close PushActivity!");
                        activity.finish();
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                Logger.ee("PushActivityImpl", "Extra data is not serializable!" + th);
            }
        } else {
            Logger.ww("PushActivityImpl", "PushActivity get NULL intent!");
        }
        activity.finish();
    }

    private void b(Activity activity, cn.jpush.android.d.d dVar) {
        String str;
        Logger.i("PushActivityImpl", "Action: processShow");
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else {
            if (dVar.ae != 0) {
                return;
            }
            this.b = dVar.ac;
            int identifier = activity.getResources().getIdentifier("jpush_webview_layout", TtmlNode.TAG_LAYOUT, activity.getPackageName());
            if (identifier == 0) {
                str = "Please add layout resource jpush_webview_layout.xml to res/layout !";
            } else {
                activity.setContentView(identifier);
                String str2 = dVar.Z;
                if (cn.jpush.android.ad.b.c(str2)) {
                    String str3 = dVar.ab;
                    if (dVar.s) {
                        int identifier2 = activity.getResources().getIdentifier("actionbarLayoutId", TtmlNode.ATTR_ID, activity.getPackageName());
                        if (identifier2 == 0) {
                            str = "Please use default code in jpush_webview_layout.xml!";
                        } else {
                            View viewFindViewById = activity.findViewById(identifier2);
                            if (viewFindViewById != null) {
                                a(activity, viewFindViewById, dVar);
                                if (TextUtils.isEmpty(str3) || !new File(str3.replace("file://", "")).exists() || this.d) {
                                    this.f401g.loadUrl(str2);
                                } else {
                                    this.f401g.loadUrl(str3);
                                }
                            }
                        }
                    }
                    if (this.d || this.f) {
                        return;
                    }
                    byte b = dVar.ai;
                    if (b == 0) {
                        cn.jpush.android.helper.c.a(this.e, 1000L, activity);
                        return;
                    } else {
                        cn.jpush.android.helper.c.a(dVar.d, "", b, 1000L, activity);
                        return;
                    }
                }
                cn.jpush.android.x.b.c(activity, dVar);
            }
            Logger.ee("PushActivityImpl", str);
        }
        activity.finish();
    }

    public void a() {
        try {
            RelativeLayout relativeLayout = this.f402h;
            if (relativeLayout == null || relativeLayout.getVisibility() != 8) {
                return;
            }
            this.f402h.setVisibility(0);
            c((Activity) this.f402h.getContext());
            this.f404j.setOnClickListener(this.m);
            WebView webView = this.f401g;
            if (webView != null) {
                webView.postDelayed(new g("PushActivityImpl#showTitleBar") { // from class: cn.jpush.android.ui.c.3
                    @Override // cn.jpush.android.ad.g
                    public void a() {
                        try {
                            if (c.this.f401g != null) {
                                c.this.f401g.clearHistory();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }, 1000L);
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Activity activity) {
        activity.finish();
        if (1 == this.b) {
            try {
                ActivityManager activityManager = (ActivityManager) activity.getSystemService("activity");
                ComponentName componentName = activityManager.getRunningTasks(1).get(0).baseActivity;
                ComponentName componentName2 = activityManager.getRunningTasks(1).get(0).topActivity;
                Logger.d("PushActivityImpl", "baseActivity  = " + componentName.toString());
                Logger.d("PushActivityImpl", "topActivity  = " + componentName2.toString());
                if (componentName2.toString().equals(componentName.toString())) {
                    cn.jpush.android.ad.b.f(activity);
                }
            } catch (Throwable unused) {
                Logger.ww("PushActivityImpl", "Get running tasks failed.");
                cn.jpush.android.ad.b.f(activity);
            }
        }
    }

    public void a(Activity activity, View view, cn.jpush.android.d.d dVar) {
        try {
            String str = dVar.aa;
            view.setFocusable(true);
            int identifier = activity.getResources().getIdentifier("fullWebView", TtmlNode.ATTR_ID, activity.getPackageName());
            if (identifier > 0) {
                ((LinearLayout) view).removeView(activity.findViewById(identifier));
            }
            WebView webView = new WebView(activity.getApplicationContext());
            this.f401g = webView;
            webView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            this.f401g.setBackgroundColor(Color.parseColor("#000000"));
            ((LinearLayout) view).addView(this.f401g);
            this.f402h = (RelativeLayout) activity.findViewById(activity.getResources().getIdentifier("rlRichpushTitleBar", TtmlNode.ATTR_ID, activity.getPackageName()));
            this.f403i = (TextView) activity.findViewById(activity.getResources().getIdentifier("tvRichpushTitle", TtmlNode.ATTR_ID, activity.getPackageName()));
            this.f404j = (ImageButton) activity.findViewById(activity.getResources().getIdentifier("imgRichpushBtnBack", TtmlNode.ATTR_ID, activity.getPackageName()));
            this.f405k = (ProgressBar) activity.findViewById(activity.getResources().getIdentifier("pushPrograssBar", TtmlNode.ATTR_ID, activity.getPackageName()));
            if (this.f401g == null || this.f402h == null || this.f403i == null || this.f404j == null) {
                Logger.ee("PushActivityImpl", "Please use default code in jpush_webview_layout.xml!");
                activity.finish();
            }
            if (1 == dVar.ad) {
                this.f402h.setVisibility(8);
                activity.getWindow().setFlags(1024, 1024);
            } else {
                this.f403i.setText(str);
                this.f404j.setOnClickListener(this.m);
                n.a(activity.getApplicationContext(), this.f404j, true, 10, 6, 10, 6);
            }
            this.f401g.setScrollbarFadingEnabled(true);
            this.f401g.setScrollBarStyle(33554432);
            WebSettings settings = this.f401g.getSettings();
            cn.jpush.android.ad.b.c(settings);
            cn.jpush.android.ad.b.a(this.f401g);
            cn.jpush.android.ad.b.a(settings);
            settings.setSavePassword(false);
            a = new cn.jpush.android.webview.bridge.d(activity, dVar);
            Logger.dd("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            Logger.d("PushActivityImpl", "Android sdk version greater than or equal to 17, Java—Js interact by annotation!");
            b();
            this.f401g.setWebChromeClient(new cn.jpush.android.webview.bridge.a("JPushWeb", HostJsScope.class, this.f405k, this.f403i));
            a aVar = new a(dVar, activity);
            this.l = aVar;
            aVar.a(this.f);
            this.f401g.setWebViewClient(this.l);
            HostJsScope.setWebViewHelper(a);
        } catch (Throwable unused) {
        }
    }

    private void a(Activity activity, cn.jpush.android.d.d dVar) {
        if (dVar == null) {
            Logger.ww("PushActivityImpl", "Null message entity! Close PushActivity!");
        } else if (dVar.r == 0) {
            activity.setRequestedOrientation(1);
            b(activity, dVar);
            return;
        } else {
            Logger.w("PushActivityImpl", "Invalid msg type to show - " + dVar.r);
            cn.jpush.android.x.b.c(activity, dVar);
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
    public void onStart(Activity activity, Intent intent) {
    }
}
