package com.mathsolvenow.panda.app.util;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.android.play.core.review.ReviewManager;
import com.google.android.play.core.review.ReviewManagerFactory;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppReviewManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\r\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u00060\nj\u0002`\u000b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/app/util/AppReviewManager;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function0;", "", "success", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "launchReviewFlow", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "a", "Landroid/content/Context;", "Lcom/google/android/play/core/review/ReviewManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/google/android/play/core/review/ReviewManager;", "reviewManager", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppReviewManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy reviewManager;

    public AppReviewManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.reviewManager = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.util.a
            public final Object invoke() {
                return AppReviewManager.g(this.a);
            }
        });
    }

    public static final void e(AppReviewManager appReviewManager, final Function1 function1, final Function0 function0, Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if (exception != null) {
                function1.invoke(exception);
                return;
            }
            return;
        }
        ReviewInfo reviewInfo = (ReviewInfo) task.getResult();
        if (!(appReviewManager.context instanceof Activity)) {
            function1.invoke(new IllegalStateException("Context used is not an Activity."));
            return;
        }
        Task taskLaunchReviewFlow = appReviewManager.d().launchReviewFlow((Activity) appReviewManager.context, reviewInfo);
        Intrinsics.checkNotNullExpressionValue(taskLaunchReviewFlow, "launchReviewFlow(...)");
        taskLaunchReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.mathsolvenow.panda.app.util.c
            public final void onComplete(Task task2) {
                AppReviewManager.f(function0, function1, task2);
            }
        });
    }

    public static final void f(Function0 function0, Function1 function1, Task task) {
        Intrinsics.checkNotNullParameter(task, "reviewFlowTask");
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            if (exception != null) {
                function1.invoke(exception);
                return;
            }
            return;
        }
        CacheUtil.INSTANCE.setCallGPReviewApi(true);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent("Rate_Inapp_Popup");
        firebaseLogger.logEvent("Rate_Inapp_submitted");
        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("谷歌好评弹窗");
        function0.invoke();
    }

    public static final ReviewManager g(AppReviewManager appReviewManager) {
        ReviewManager reviewManagerCreate = ReviewManagerFactory.create(appReviewManager.context);
        Intrinsics.checkNotNullExpressionValue(reviewManagerCreate, "create(...)");
        return reviewManagerCreate;
    }

    public final ReviewManager d() {
        return (ReviewManager) this.reviewManager.getValue();
    }

    public final void launchReviewFlow(@NotNull final Function0<Unit> success, @NotNull final Function1<? super Exception, Unit> error) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Task taskRequestReviewFlow = d().requestReviewFlow();
        Intrinsics.checkNotNullExpressionValue(taskRequestReviewFlow, "requestReviewFlow(...)");
        taskRequestReviewFlow.addOnCompleteListener(new OnCompleteListener() { // from class: com.mathsolvenow.panda.app.util.b
            public final void onComplete(Task task) {
                AppReviewManager.e(this.a, error, success, task);
            }
        });
    }
}
