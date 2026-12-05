package com.google.ads.mediation.applovin;

import android.content.Context;
import androidx.annotation.NonNull;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AppLovinInitializer {
    public static AppLovinInitializer b;
    public final AppLovinSdkWrapper a = new AppLovinSdkWrapper();

    public interface OnInitializeSuccessListener {
        void onInitializeSuccess();
    }

    public static AppLovinInitializer getInstance() {
        if (b == null) {
            b = new AppLovinInitializer();
        }
        return b;
    }

    public void initialize(@NonNull Context context, @NonNull String str, @NonNull final OnInitializeSuccessListener onInitializeSuccessListener) {
        this.a.getInstance(context).initialize(AppLovinSdkInitializationConfiguration.builder(str).setMediationProvider("admob").setPluginVersion("13.5.1.0").build(), new AppLovinSdk.SdkInitializationListener() { // from class: com.google.ads.mediation.applovin.AppLovinInitializer.1
            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                onInitializeSuccessListener.onInitializeSuccess();
            }
        });
    }

    public AppLovinSdk retrieveSdk(Context context) {
        return this.a.getInstance(context);
    }
}
