package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax {
    private static int kq;
    private static final LinkedHashMap<String, SoftReference<kq>> oq = new LinkedHashMap<String, SoftReference<kq>>(kq, 0.75f, true) { // from class: com.bytedance.sdk.openadsdk.utils.fax.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, SoftReference<kq>> entry) {
            kq kqVar;
            com.bytedance.sdk.component.dgq.rhi rhiVar;
            if (size() <= fax.kq) {
                return false;
            }
            SoftReference<kq> value = entry.getValue();
            if (value == null || (kqVar = value.get()) == null || (rhiVar = kqVar.kq) == null) {
                return true;
            }
            try {
                com.bytedance.sdk.component.utils.ha.kq(rhiVar);
                return true;
            } catch (Throwable unused) {
                entry.getKey();
                return true;
            }
        }
    };

    public static class kq {
        com.bytedance.sdk.component.dgq.rhi kq;
        Bundle oq;

        public kq(com.bytedance.sdk.component.dgq.rhi rhiVar, Bundle bundle) {
            this.kq = rhiVar;
            this.oq = bundle;
        }
    }

    private static void oq() {
        kq kqVar;
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        synchronized (oq) {
            while (true) {
                LinkedHashMap<String, SoftReference<kq>> linkedHashMap = oq;
                if (linkedHashMap.size() > kq) {
                    SoftReference<kq> softReferenceRemove = linkedHashMap.remove(linkedHashMap.keySet().iterator().next());
                    if (softReferenceRemove != null && (kqVar = softReferenceRemove.get()) != null && (rhiVar = kqVar.kq) != null) {
                        com.bytedance.sdk.component.utils.ha.kq(rhiVar);
                    }
                }
            }
        }
    }

    public static void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (umlVar == null) {
            kq = 0;
        } else {
            kq = Math.max(0, umlVar.rjo());
        }
        oq();
    }

    public static void kq(String str, com.bytedance.sdk.component.dgq.rhi rhiVar, Bundle bundle) {
        if (kq <= 0 || TextUtils.isEmpty(str) || rhiVar == null) {
            return;
        }
        LinkedHashMap<String, SoftReference<kq>> linkedHashMap = oq;
        synchronized (linkedHashMap) {
            try {
                kq(rhiVar.getWebView());
                kq(rhiVar, rhiVar.getContext());
                synchronized (linkedHashMap) {
                    linkedHashMap.put(str, new SoftReference<>(new kq(rhiVar, bundle)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        linkedHashMap.size();
    }

    public static com.bytedance.sdk.component.dgq.rhi kq(Context context, String str) {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        if (kq <= 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedHashMap<String, SoftReference<kq>> linkedHashMap = oq;
        synchronized (linkedHashMap) {
            try {
                SoftReference<kq> softReferenceRemove = linkedHashMap.remove(str);
                if (softReferenceRemove == null) {
                    return null;
                }
                kq kqVar = softReferenceRemove.get();
                if (kqVar != null && (rhiVar = kqVar.kq) != null) {
                    kq(rhiVar, context);
                    return kqVar.kq;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Bundle kq(String str) {
        if (kq <= 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        LinkedHashMap<String, SoftReference<kq>> linkedHashMap = oq;
        synchronized (linkedHashMap) {
            try {
                SoftReference<kq> softReference = linkedHashMap.get(str);
                if (softReference == null) {
                    return null;
                }
                kq kqVar = softReference.get();
                return kqVar != null ? kqVar.oq : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void kq(com.bytedance.sdk.component.dgq.rhi rhiVar, Context context) {
        try {
            if (rhiVar.getContext() instanceof MutableContextWrapper) {
                ((MutableContextWrapper) rhiVar.getContext()).setBaseContext(context.getApplicationContext());
            }
        } catch (ClassCastException unused) {
        }
        ViewGroup viewGroup = (ViewGroup) rhiVar.getParent();
        if (viewGroup != null) {
            try {
                viewGroup.removeView(rhiVar);
            } catch (Throwable unused2) {
            }
        }
    }

    private static void kq(WebView webView) {
        if (webView != null && kq > 0) {
            try {
                webView.evaluateJavascript("[].forEach.call(document.querySelectorAll('audio,video'), function(audio) { try { audio.pause(); } catch(e) {} })", null);
            } catch (Throwable unused) {
            }
        }
    }
}
