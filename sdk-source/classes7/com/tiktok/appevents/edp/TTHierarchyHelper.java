package com.tiktok.appevents.edp;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.edp.proxy.ITouchListener;
import com.tiktok.appevents.edp.proxy.TouchProxyHelper;
import com.tiktok.util.RegexUtil;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTHierarchyHelper {
    public static Handler mHandler;

    /* JADX INFO: renamed from: com.tiktok.appevents.edp.TTHierarchyHelper$1, reason: invalid class name */
    public static class AnonymousClass1 implements ITouchListener {
        public long a = 0;
        public final /* synthetic */ WeakReference b;
        public final /* synthetic */ WeakReference c;

        public AnonymousClass1(WeakReference weakReference, WeakReference weakReference2) {
            this.b = weakReference;
            this.c = weakReference2;
        }

        @Override // com.tiktok.appevents.edp.proxy.ITouchListener
        public boolean onTouch(View view, final MotionEvent motionEvent) {
            try {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.a = System.currentTimeMillis();
                } else if (action == 1) {
                    WeakReference weakReference = this.b;
                    if (weakReference == null || weakReference.get() == null || EDPConfig.button_black_list.contains(((View) this.c.get()).getClass().getCanonicalName()) || !TTEDPEventTrack.checkUpload() || TTEDPEventTrack.isSending || System.currentTimeMillis() - TTEDPEventTrack.LAST_CLICK_TS <= EDPConfig.time_diff_frequency_control * 1000.0d) {
                        return false;
                    }
                    TTEDPEventTrack.isSending = true;
                    final String canonicalName = view.getClass().getCanonicalName();
                    TikTokBusinessSdk.getAppEventLogger().addToQ(new Runnable() { // from class: com.tiktok.appevents.edp.TTHierarchyHelper.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                TTEDPEventTrack.trackClick(canonicalName, motionEvent.getRawX(), motionEvent.getRawY(), ((View) AnonymousClass1.this.c.get()).getMeasuredWidth(), ((View) AnonymousClass1.this.c.get()).getMeasuredHeight(), AnonymousClass1.this.c.get() instanceof TextView ? ((TextView) AnonymousClass1.this.c.get()).getText().toString() : "", ((Activity) AnonymousClass1.this.b.get()).getClass().getSimpleName(), TTHierarchyHelper.getViewHierarchy(new WeakReference(((Activity) AnonymousClass1.this.b.get()).getWindow().getDecorView()), EDPConfig.page_detail_upload_deep_count), TTHierarchyHelper.getViewHierarchyCount(new WeakReference(((Activity) AnonymousClass1.this.b.get()).getWindow().getDecorView())), System.currentTimeMillis() - AnonymousClass1.this.a);
                            } catch (Throwable unused) {
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
            return false;
        }
    }

    public static Handler getHandler() {
        if (mHandler == null) {
            mHandler = new Handler(Looper.getMainLooper());
        }
        return mHandler;
    }

    public static JSONObject getViewHierarchy(WeakReference<View> weakReference, int i) {
        JSONObject jSONObject = new JSONObject();
        if (i <= 0) {
            return jSONObject;
        }
        try {
            jSONObject.put(TTEDPEventConstants.EDP_EVENT_PROPERTY_CLASS_NAME, weakReference.get().getClass().getCanonicalName());
            if (weakReference.get() instanceof TextView) {
                String string = ((TextView) weakReference.get()).getText() != null ? ((TextView) weakReference.get()).getText().toString() : "";
                if (!TextUtils.isEmpty(string)) {
                    string = RegexUtil.replaceAllToHash(EDPConfig.sensig_filtering_regex_list, string);
                }
                jSONObject.put("text", string);
                jSONObject.put("font_size", ((TextView) weakReference.get()).getTextSize());
            }
            int[] iArr = new int[2];
            weakReference.get().getLocationOnScreen(iArr);
            jSONObject.put("left", iArr[0]);
            jSONObject.put("top", iArr[1]);
            jSONObject.put("width", weakReference.get().getMeasuredWidth());
            jSONObject.put("height", weakReference.get().getMeasuredHeight());
            jSONObject.put("scroll_x", weakReference.get().getScrollX());
            jSONObject.put("scroll_y", weakReference.get().getScrollY());
            if (weakReference.get() instanceof ViewGroup) {
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < ((ViewGroup) weakReference.get()).getChildCount(); i2++) {
                    jSONArray.put(getViewHierarchy(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i2)), i - 1));
                }
                try {
                    jSONObject.put("child_views", jSONArray);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static int getViewHierarchyCount(WeakReference<View> weakReference) {
        try {
            if (!(weakReference.get() instanceof ViewGroup)) {
                return 1;
            }
            int iMax = 1;
            for (int i = 0; i < ((ViewGroup) weakReference.get()).getChildCount(); i++) {
                iMax = Math.max(getViewHierarchyCount(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i))) + 1, iMax);
            }
            return iMax;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int getViewHierarchyCountAndRegisterOnTouch(final WeakReference<View> weakReference, final WeakReference<Activity> weakReference2) {
        try {
            if ((weakReference.get() instanceof WebView) && EDPConfig.enable_webview_request_track) {
                getHandler().post(new Runnable() { // from class: com.tiktok.appevents.edp.TTHierarchyHelper.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String originalUrl = ((WebView) weakReference.get()).getOriginalUrl();
                            if (TextUtils.isEmpty(originalUrl)) {
                                return;
                            }
                            TTEDPEventTrack.trackWebviewRequest(originalUrl);
                        } catch (Throwable unused) {
                        }
                    }
                });
            }
            getHandler().post(new Runnable() { // from class: com.tiktok.appevents.edp.TTHierarchyHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    TTHierarchyHelper.proxyOnTouch(weakReference, weakReference2);
                }
            });
            if (!(weakReference.get() instanceof ViewGroup)) {
                return 1;
            }
            int iMax = 1;
            for (int i = 0; i < ((ViewGroup) weakReference.get()).getChildCount(); i++) {
                iMax = Math.max(getViewHierarchyCountAndRegisterOnTouch(new WeakReference(((ViewGroup) weakReference.get()).getChildAt(i)), weakReference2) + 1, iMax);
            }
            ((ViewGroup) weakReference.get()).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.tiktok.appevents.edp.TTHierarchyHelper.4
                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewAdded(View view, View view2) {
                    TTHierarchyHelper.getViewHierarchyCountAndRegisterOnTouch(new WeakReference(view2), weakReference2);
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewRemoved(View view, View view2) {
                }
            });
            return iMax;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void proxyOnTouch(WeakReference<View> weakReference, WeakReference<Activity> weakReference2) {
        if (EDPConfig.enable_click_track) {
            TouchProxyHelper.proxy(weakReference, new AnonymousClass1(weakReference2, weakReference));
        }
    }
}
