package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.libbase.util.LogUtils;
import com.qonversion.android.sdk.dto.QRemoteConfig;
import com.qonversion.android.sdk.dto.QRemoteConfigurationSource;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.experiments.QExperiment;
import com.qonversion.android.sdk.dto.experiments.QExperimentGroup;
import com.qonversion.android.sdk.listeners.QonversionRemoteConfigCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/mathsolvenow/panda/viewmodel/QSViewModel$getRemoteExperiment$1", "Lcom/qonversion/android/sdk/listeners/QonversionRemoteConfigCallback;", "Lcom/qonversion/android/sdk/dto/QRemoteConfig;", "remoteConfig", "", "onSuccess", "(Lcom/qonversion/android/sdk/dto/QRemoteConfig;)V", "Lcom/qonversion/android/sdk/dto/QonversionError;", "error", "onError", "(Lcom/qonversion/android/sdk/dto/QonversionError;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QSViewModel$getRemoteExperiment$1 implements QonversionRemoteConfigCallback {
    public final /* synthetic */ QSViewModel a;

    public void onError(QonversionError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtils.INSTANCE.debugInfo(this.a.TAG, "获取单个实验 失败，remoteConfigList:" + error);
    }

    public void onSuccess(QRemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(this.a.TAG, "获取单个实验 成功，remoteConfig:" + remoteConfig);
        remoteConfig.getPayload();
        QExperiment experiment = remoteConfig.getExperiment();
        QExperimentGroup group = experiment != null ? experiment.getGroup() : null;
        if (group != null) {
            group.getId();
        }
        String name = group != null ? group.getName() : null;
        if (group != null) {
            group.getType();
        }
        logUtils.debugInfo(this.a.TAG, "实验当前的 groupName:" + name + "}");
        QRemoteConfigurationSource source = remoteConfig.getSource();
        source.getName();
        source.getId();
        source.getAssignmentType();
        source.getType();
        source.getContextKey();
    }
}
