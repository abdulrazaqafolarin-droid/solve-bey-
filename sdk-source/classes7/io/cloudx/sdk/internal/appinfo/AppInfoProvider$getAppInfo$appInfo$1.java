package io.cloudx.sdk.internal.appinfo;

import android.content.pm.PackageInfo;
import androidx.core.content.pm.PackageInfoCompat;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppInfoProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/appinfo/AppInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.appinfo.AppInfoProvider$getAppInfo$appInfo$1", f = "AppInfoProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppInfoProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInfoProvider.kt\nio/cloudx/sdk/internal/appinfo/AppInfoProvider$getAppInfo$appInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n1#2:114\n*E\n"})
public final class AppInfoProvider$getAppInfo$appInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AppInfo>, Object> {
    int label;
    final /* synthetic */ AppInfoProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppInfoProvider$getAppInfo$appInfo$1(AppInfoProvider appInfoProvider, Continuation<? super AppInfoProvider$getAppInfo$appInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = appInfoProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppInfoProvider$getAppInfo$appInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PackageInfo packageInfoB;
        String str;
        String str2;
        String strValueOf;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            AppInfoProvider appInfoProvider = this.this$0;
            packageInfoB = appInfoProvider.b(appInfoProvider.appContext);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.this$0.logger.w("Failed to retrieve app info", e2);
            packageInfoB = null;
        }
        String str3 = "";
        if (packageInfoB == null || (str = packageInfoB.packageName) == null) {
            str = "";
        }
        if (packageInfoB == null || (str2 = packageInfoB.versionName) == null) {
            str2 = "";
        }
        if (packageInfoB != null && (strValueOf = String.valueOf(PackageInfoCompat.getLongVersionCode(packageInfoB))) != null) {
            str3 = strValueOf;
        }
        return new AppInfo(str, str2, str3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AppInfo> continuation) {
        return ((AppInfoProvider$getAppInfo$appInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
