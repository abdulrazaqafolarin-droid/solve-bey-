package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedCallback;
import androidx.annotation.Nullable;
import androidx.appcompat.app.e;
import androidx.appcompat.app.g;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.utils.nb;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTBaseActivity extends Activity {
    protected boolean dgq = false;
    private OnBackInvokedCallback kq;
    protected String nn;

    public static class kq implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> kq;

        public kq(TTBaseActivity tTBaseActivity) {
            this.kq = new WeakReference<>(tTBaseActivity);
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            TTBaseActivity tTBaseActivity = this.kq.get();
            if (tTBaseActivity != null) {
                tTBaseActivity.oq();
            }
        }
    }

    public void bob(boolean z2) {
        this.dgq = z2;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    public boolean kq() {
        return false;
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (kq() && nb.kq()) {
            this.kq = new kq(this);
            g.a(getOnBackInvokedDispatcher(), 0, this.kq);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!nb.kq() || this.kq == null) {
            return;
        }
        e.a(getOnBackInvokedDispatcher(), this.kq);
        this.kq = null;
    }

    @Override // android.app.Activity
    public void onPause() {
        if (Build.VERSION.SDK_INT < 33) {
            super.onPause();
            return;
        }
        try {
            try {
                super.onPause();
            } catch (Exception unused) {
            }
        } catch (IllegalArgumentException unused2) {
            Field declaredField = Activity.class.getDeclaredField("mCalled");
            declaredField.setAccessible(true);
            declaredField.set(this, Boolean.TRUE);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        if (Build.VERSION.SDK_INT > 28) {
            super.onResume();
            return;
        }
        try {
            super.onResume();
        } catch (IllegalArgumentException e) {
            fax.kq("TTBaseActivity", "super.onResume() run fail", e);
            try {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
            } catch (Exception e2) {
                fax.kq("TTBaseActivity", "onResume set mCalled fail", e2);
            }
        }
    }

    public void oq() {
        onBackPressed();
    }
}
