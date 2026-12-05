package com.qonversion.android.sdk.listeners;

import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.properties.QUserProperties;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QonversionCallback.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/qonversion/android/sdk/listeners/QonversionUserPropertiesCallback;", "", "onError", "", MRAIDPresenter.ERROR, "Lcom/qonversion/android/sdk/dto/QonversionError;", "onSuccess", "userProperties", "Lcom/qonversion/android/sdk/dto/properties/QUserProperties;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface QonversionUserPropertiesCallback {
    void onError(@NotNull QonversionError error);

    void onSuccess(@NotNull QUserProperties userProperties);
}
