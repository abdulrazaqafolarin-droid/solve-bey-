package com.stephentuso.welcome;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class WelcomeHelper {
    public static final int DEFAULT_WELCOME_SCREEN_REQUEST = 1;
    public Activity a;
    public Class<? extends WelcomeActivity> b;
    public boolean c = false;

    public WelcomeHelper(Activity activity, Class<? extends WelcomeActivity> cls) {
        this.a = activity;
        this.b = cls;
    }

    public final boolean a(Bundle bundle) {
        if (!this.c) {
            boolean z = false;
            if (bundle != null && bundle.getBoolean("com.stephentuso.welcome.welcome_screen_started", false)) {
                z = true;
            }
            this.c = z;
        }
        return this.c;
    }

    public final boolean b(Bundle bundle) {
        return (a(bundle) || WelcomeSharedPreferencesHelper.welcomeScreenCompleted(this.a, WelcomeUtils.getKey(this.b))) ? false : true;
    }

    public final void c(int i) {
        this.a.startActivityForResult(new Intent(this.a, this.b), i);
    }

    public void forceShow() {
        forceShow(1);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putBoolean("com.stephentuso.welcome.welcome_screen_started", this.c);
    }

    public boolean show(Bundle bundle) {
        return show(bundle, 1);
    }

    public void forceShow(int i) {
        c(i);
    }

    public boolean show(Bundle bundle, int i) {
        boolean zB = b(bundle);
        if (zB) {
            this.c = true;
            c(i);
        }
        return zB;
    }
}
