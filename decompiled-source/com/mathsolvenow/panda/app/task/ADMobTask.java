package com.mathsolvenow.panda.app.task;

import android.util.Log;
import com.alibaba.android.alpha.Task;
import com.mathsolvenow.panda.app.util.TimeMonitorUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ADMobTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/panda/app/task/ADMobTask;", "Lcom/alibaba/android/alpha/Task;", "<init>", "()V", "", "run", "n", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ADMobTask extends Task {
    public ADMobTask() {
        super("adMob");
    }

    public static final Unit o(ADMobTask aDMobTask) {
        aDMobTask.n();
        return Unit.INSTANCE;
    }

    public final void n() {
        Log.d("InterstitialAd", "启动页 initAdMob");
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), (CoroutineContext) null, (CoroutineStart) null, new ADMobTask$initAdMob$1(null), 3, (Object) null);
    }

    public void run() {
        TimeMonitorUtil.INSTANCE.measureTime("广告服务初始化时间", new Function0() { // from class: com.mathsolvenow.panda.app.task.a
            public final Object invoke() {
                return ADMobTask.o(this.a);
            }
        });
    }
}
