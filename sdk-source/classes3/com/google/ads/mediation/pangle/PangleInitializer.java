package com.google.ads.mediation.pangle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PangleInitializer implements PAGSdk.PAGInitCallback {
    public static PangleInitializer f;
    public boolean a;
    public boolean b;
    public final ArrayList<Listener> c;
    public final PangleSdkWrapper d;
    public final PangleFactory e;

    public interface Listener {
        void onInitializeError(@NonNull AdError adError);

        void onInitializeSuccess();
    }

    public PangleInitializer() {
        this.a = false;
        this.b = false;
        this.c = new ArrayList<>();
        this.d = new PangleSdkWrapper();
        this.e = new PangleFactory();
    }

    @NonNull
    public static PangleInitializer getInstance() {
        if (f == null) {
            f = new PangleInitializer();
        }
        return f;
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void fail(int i, @NonNull String str) {
        this.a = false;
        this.b = false;
        AdError adErrorCreateSdkError = PangleConstants.createSdkError(i, str);
        Iterator<Listener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInitializeError(adErrorCreateSdkError);
        }
        this.c.clear();
    }

    public void initialize(@NonNull Context context, @NonNull String str, @NonNull Listener listener) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorCreateAdapterError = PangleConstants.createAdapterError(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            Log.w(PangleMediationAdapter.TAG, adErrorCreateAdapterError.toString());
            listener.onInitializeError(adErrorCreateAdapterError);
        } else {
            if (this.a) {
                this.c.add(listener);
                return;
            }
            if (this.b) {
                listener.onInitializeSuccess();
                return;
            }
            this.a = true;
            this.c.add(listener);
            this.d.init(context, this.e.a().appId(str).setAdxId(PangleConstants.ADX_ID).setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setUserData(String.format("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", BuildConfig.ADAPTER_VERSION)).build(), this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void success() {
        this.a = false;
        this.b = true;
        Iterator<Listener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onInitializeSuccess();
        }
        this.c.clear();
    }

    @VisibleForTesting
    public PangleInitializer(PangleSdkWrapper pangleSdkWrapper, PangleFactory pangleFactory) {
        this.a = false;
        this.b = false;
        this.c = new ArrayList<>();
        this.d = pangleSdkWrapper;
        this.e = pangleFactory;
    }
}
