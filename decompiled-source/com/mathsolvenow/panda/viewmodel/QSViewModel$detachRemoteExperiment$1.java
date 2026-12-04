package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.listeners.QonversionExperimentAttachCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/mathsolvenow/panda/viewmodel/QSViewModel$detachRemoteExperiment$1", "Lcom/qonversion/android/sdk/listeners/QonversionExperimentAttachCallback;", "Lcom/qonversion/android/sdk/dto/QonversionError;", "error", "", "onError", "(Lcom/qonversion/android/sdk/dto/QonversionError;)V", "onSuccess", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QSViewModel$detachRemoteExperiment$1 implements QonversionExperimentAttachCallback {
    public final /* synthetic */ QSViewModel a;
    public final /* synthetic */ String b;

    public void onError(QonversionError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtils.INSTANCE.debugInfo(this.a.TAG, "将用户从实验分组分离 错误 groupId:" + this.b + " error: " + error);
    }

    public void onSuccess() {
        ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).remove(QSViewModel.SAVE_KEY_ABTEST + this.b);
        LogUtils.INSTANCE.debugInfo(this.a.TAG, "将用户从实验分组分离 成功,groupId:" + this.b);
    }
}
