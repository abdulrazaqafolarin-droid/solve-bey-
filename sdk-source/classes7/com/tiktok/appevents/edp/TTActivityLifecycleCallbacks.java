package com.tiktok.appevents.edp;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    public WeakReference<Activity> d;
    public boolean a = true;
    public int b = 0;
    public int c = 0;
    public boolean hasSendPageShow = false;

    public final void b(final WeakReference<Activity> weakReference, final int i, final boolean z) {
        try {
            weakReference.get().getWindow().getDecorView().post(new Runnable() { // from class: com.tiktok.appevents.edp.TTActivityLifecycleCallbacks.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!EDPConfig.enable_page_show_track) {
                        TikTokBusinessSdk.getAppEventLogger().addToQ(new Runnable() { // from class: com.tiktok.appevents.edp.TTActivityLifecycleCallbacks.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((Activity) weakReference.get()).getWindow().getDecorView()), weakReference);
                                } catch (Throwable unused) {
                                }
                            }
                        });
                    } else {
                        if (TTEDPEventTrack.pageShowIsSending) {
                            return;
                        }
                        TikTokBusinessSdk.getAppEventLogger().addToQ(new Runnable() { // from class: com.tiktok.appevents.edp.TTActivityLifecycleCallbacks.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    TTEDPEventTrack.pageShowIsSending = true;
                                    String simpleName = ((Activity) weakReference.get()).getClass().getSimpleName();
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    TTEDPEventTrack.trackPageShow(simpleName, i, z, TTHierarchyHelper.getViewHierarchy(new WeakReference(((Activity) weakReference.get()).getWindow().getDecorView()), EDPConfig.page_detail_upload_deep_count), TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((Activity) weakReference.get()).getWindow().getDecorView()), weakReference));
                                } catch (Throwable unused) {
                                }
                            }
                        });
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        WeakReference<Activity> weakReference = this.d;
        if (weakReference == null || weakReference.get() == null || this.d.get() != activity) {
            this.c++;
        }
        this.d = new WeakReference<>(activity);
        if (EDPConfig.enable_app_launch_track && this.a && activity.getReferrer() != null) {
            TikTokBusinessSdk.getAppEventLogger().addToQ(new Runnable() { // from class: com.tiktok.appevents.edp.TTActivityLifecycleCallbacks.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        TTEDPEventTrack.trackAppLaunch(((Activity) TTActivityLifecycleCallbacks.this.d.get()).getReferrer().toString(), (((Activity) TTActivityLifecycleCallbacks.this.d.get()).getIntent() == null || ((Activity) TTActivityLifecycleCallbacks.this.d.get()).getIntent().getData() == null) ? "" : ((Activity) TTActivityLifecycleCallbacks.this.d.get()).getIntent().getData().toString());
                    } catch (Throwable unused) {
                    }
                }
            });
        }
        boolean z = this.a;
        if (TikTokBusinessSdk.isInitialized()) {
            this.hasSendPageShow = true;
            b(this.d, this.c, z);
        }
        this.b++;
        this.a = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
        int i = this.b - 1;
        this.b = i;
        if (i <= 0) {
            this.b = 0;
            this.a = true;
        }
    }

    public void registerFirstActivity() {
        WeakReference<Activity> weakReference = this.d;
        if (weakReference == null || weakReference.get() == null || this.hasSendPageShow) {
            return;
        }
        b(this.d, this.c, this.a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }
}
