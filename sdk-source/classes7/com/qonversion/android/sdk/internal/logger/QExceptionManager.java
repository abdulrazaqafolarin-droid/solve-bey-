package com.qonversion.android.sdk.internal.logger;

import android.content.Context;
import android.util.Log;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.internal.Constants;
import com.qonversion.android.sdk.internal.ExtensionsKt;
import com.qonversion.android.sdk.internal.InternalConfig;
import com.qonversion.android.sdk.internal.api.ApiHeadersProvider;
import com.qonversion.android.sdk.internal.dto.request.CrashRequest;
import com.qonversion.android.sdk.internal.repository.QRepository;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import java.io.BufferedReader;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QExceptionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\u0015H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/qonversion/android/sdk/internal/logger/QExceptionManager;", "Lcom/qonversion/android/sdk/internal/logger/ExceptionManager;", "repository", "Lcom/qonversion/android/sdk/internal/repository/QRepository;", "intervalConfig", "Lcom/qonversion/android/sdk/internal/InternalConfig;", "headersProvider", "Lcom/qonversion/android/sdk/internal/api/ApiHeadersProvider;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/qonversion/android/sdk/internal/repository/QRepository;Lcom/qonversion/android/sdk/internal/InternalConfig;Lcom/qonversion/android/sdk/internal/api/ApiHeadersProvider;Lcom/squareup/moshi/Moshi;)V", "contextRef", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "exceptionAdapter", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qonversion/android/sdk/internal/dto/request/CrashRequest$ExceptionInfo;", "reportsDir", "Ljava/io/File;", "getAvailableReportNames", "", "", "getContentOfCrashReport", "filename", MobileAdsBridgeBase.initializeMethodName, "", "context", "prepareCrashData", "Lcom/qonversion/android/sdk/internal/dto/request/CrashRequest;", "exception", "sendCrashReportsInBackground", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQExceptionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QExceptionManager.kt\ncom/qonversion/android/sdk/internal/logger/QExceptionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1#2:118\n1855#3,2:119\n*S KotlinDebug\n*F\n+ 1 QExceptionManager.kt\ncom/qonversion/android/sdk/internal/logger/QExceptionManager\n*L\n61#1:119,2\n*E\n"})
public final class QExceptionManager implements ExceptionManager {
    private WeakReference<Context> contextRef;

    @NotNull
    private final JsonAdapter<CrashRequest.ExceptionInfo> exceptionAdapter;

    @NotNull
    private final ApiHeadersProvider headersProvider;

    @NotNull
    private final InternalConfig intervalConfig;
    private File reportsDir;

    @NotNull
    private final QRepository repository;

    @Inject
    public QExceptionManager(@NotNull QRepository repository, @NotNull InternalConfig intervalConfig, @NotNull ApiHeadersProvider headersProvider, @NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(intervalConfig, "intervalConfig");
        Intrinsics.checkNotNullParameter(headersProvider, "headersProvider");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        this.repository = repository;
        this.intervalConfig = intervalConfig;
        this.headersProvider = headersProvider;
        JsonAdapter<CrashRequest.ExceptionInfo> jsonAdapterAdapter = moshi.adapter(CrashRequest.ExceptionInfo.class);
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.exceptionAdapter = jsonAdapterAdapter;
    }

    private final List<String> getAvailableReportNames() {
        List<String> list;
        File file = this.reportsDir;
        File file2 = null;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportsDir");
            file = null;
        }
        if (!file.exists()) {
            File file3 = this.reportsDir;
            if (file3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("reportsDir");
                file3 = null;
            }
            if (!file3.mkdir()) {
                return CollectionsKt.emptyList();
            }
        }
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.qonversion.android.sdk.internal.logger.b
            @Override // java.io.FilenameFilter
            public final boolean accept(File file4, String str) {
                return QExceptionManager.getAvailableReportNames$lambda$3(file4, str);
            }
        };
        File file4 = this.reportsDir;
        if (file4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportsDir");
        } else {
            file2 = file4;
        }
        String[] list2 = file2.list(filenameFilter);
        return (list2 == null || (list = ArraysKt.toList(list2)) == null) ? CollectionsKt.emptyList() : list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getAvailableReportNames$lambda$3(File file, String str) {
        Intrinsics.checkNotNull(str);
        return StringsKt.endsWith$default(str, Constants.CRASH_LOG_FILE_SUFFIX, false, 2, (Object) null);
    }

    private final CrashRequest.ExceptionInfo getContentOfCrashReport(String filename) {
        File fileStreamPath;
        BufferedReader bufferedReader;
        WeakReference<Context> weakReference = this.contextRef;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contextRef");
            weakReference = null;
        }
        Context context = weakReference.get();
        if (context == null || (fileStreamPath = context.getFileStreamPath(filename)) == null) {
            return null;
        }
        if (!fileStreamPath.exists()) {
            fileStreamPath = null;
        }
        if (fileStreamPath == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(context.openFileInput(filename)));
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedReader, null);
        } catch (IOException e) {
            Log.e("QExceptionManager", "Failed to read crash report from the file", e);
        }
        try {
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                    sb.append('\n');
                    Intrinsics.checkNotNullExpressionValue(sb, "append(...)");
                    return this.exceptionAdapter.fromJson(sb.toString());
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
                Log.e("QExceptionManager", "Failed to read crash report from the file", e);
            }
            return this.exceptionAdapter.fromJson(sb.toString());
        } catch (Exception e2) {
            Log.e("QExceptionManager", "Failed to parse JSON from the crash report file", e2);
            return null;
        }
    }

    private final CrashRequest prepareCrashData(CrashRequest.ExceptionInfo exception) {
        return new CrashRequest(exception, new CrashRequest.DeviceInfo(this.headersProvider.getPlatform(), this.headersProvider.getPlatformVersion(), this.headersProvider.getSource(), this.headersProvider.getSourceVersion(), this.headersProvider.getProjectKey(), this.intervalConfig.getUid()));
    }

    private final void sendCrashReportsInBackground() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        executorServiceNewSingleThreadExecutor.execute(new Runnable() { // from class: com.qonversion.android.sdk.internal.logger.a
            @Override // java.lang.Runnable
            public final void run() {
                QExceptionManager.sendCrashReportsInBackground$lambda$2(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendCrashReportsInBackground$lambda$2(final QExceptionManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (final String str : this$0.getAvailableReportNames()) {
            CrashRequest.ExceptionInfo contentOfCrashReport = this$0.getContentOfCrashReport(str);
            if (contentOfCrashReport != null) {
                this$0.repository.crashReport(this$0.prepareCrashData(contentOfCrashReport), new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.logger.QExceptionManager$sendCrashReportsInBackground$1$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        WeakReference weakReference = this.this$0.contextRef;
                        if (weakReference == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contextRef");
                            weakReference = null;
                        }
                        Context context = (Context) weakReference.get();
                        if (context != null) {
                            context.deleteFile(str);
                        }
                    }
                }, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.logger.QExceptionManager$sendCrashReportsInBackground$1$1$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                        invoke2(qonversionError);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull QonversionError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Log.e("QExceptionManager", "Failed to send crash report to API - " + error);
                    }
                });
            }
        }
    }

    @Override // com.qonversion.android.sdk.internal.logger.ExceptionManager
    public void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this.reportsDir = filesDir;
        this.contextRef = new WeakReference<>(context);
        if (ExtensionsKt.isDebuggable(context)) {
            return;
        }
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        File file = this.reportsDir;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reportsDir");
            file = null;
        }
        Thread.setDefaultUncaughtExceptionHandler(new ExceptionHandler(packageName, defaultUncaughtExceptionHandler, file));
        sendCrashReportsInBackground();
    }
}
