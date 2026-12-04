package com.mathsolvenow.panda.app.task;

import com.alibaba.android.alpha.Task;
import com.mathsolvenow.panda.app.util.DevicePerformanceDetector;
import com.mathsolvenow.panda.app.util.TimeMonitorUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: OtherSdkInitTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/app/task/OtherSdkInitTask;", "Lcom/alibaba/android/alpha/Task;", "<init>", "()V", "run", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtherSdkInitTask extends Task {
    public OtherSdkInitTask() {
        super("OtherSdkInitTask");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n() {
        DevicePerformanceDetector.INSTANCE.detectAndCache();
        return Unit.INSTANCE;
    }

    public void run() {
        TimeMonitorUtil.INSTANCE.measureTime("零碎三方sdk初始化时间", new Function0() { // from class: com.mathsolvenow.panda.app.task.h
            public final Object invoke() {
                return OtherSdkInitTask.n();
            }
        });
    }
}
