package com.mathsolvenow.panda.viewmodel;

import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Response;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2$uploadOnePresigned$2", f = "AppResolveDetailViewModelV2.kt", i = {0}, l = {540}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV2.kt\ncom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2$uploadOnePresigned$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1715:1\n1#2:1716\n*E\n"})
public final class AppResolveDetailViewModelV2$uploadOnePresigned$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $contentType;
    final /* synthetic */ File $file;
    final /* synthetic */ String $md5Hex;
    final /* synthetic */ String $uploadUrl;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$uploadOnePresigned$2(File file, AppResolveDetailViewModelV2 appResolveDetailViewModelV2, String str, String str2, String str3, Continuation<? super AppResolveDetailViewModelV2$uploadOnePresigned$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.this$0 = appResolveDetailViewModelV2;
        this.$md5Hex = str;
        this.$contentType = str2;
        this.$uploadUrl = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AppResolveDetailViewModelV2$uploadOnePresigned$2 appResolveDetailViewModelV2$uploadOnePresigned$2 = new AppResolveDetailViewModelV2$uploadOnePresigned$2(this.$file, this.this$0, this.$md5Hex, this.$contentType, this.$uploadUrl, continuation);
        appResolveDetailViewModelV2$uploadOnePresigned$2.L$0 = obj;
        return appResolveDetailViewModelV2$uploadOnePresigned$2;
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        boolean z2 = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                if (!this.$file.exists() || this.$file.length() <= 0) {
                    return Boxing.boxBoolean(false);
                }
                try {
                    String strZ = this.this$0.z(this.$md5Hex);
                    RequestBody requestBodyCreate = RequestBody.Companion.create(this.$file, MediaType.Companion.parse(this.$contentType));
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    ApiService apiService = ApiServiceKt.getApiService();
                    String str = this.$uploadUrl;
                    String str2 = this.$contentType;
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = apiService.uploadByPutUrl(str, strZ, str2, requestBodyCreate, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    if (e instanceof CancellationException) {
                        throw e;
                    }
                    FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                    String message = e.getMessage();
                    firebaseLogger.logEvent("image_md5_prepare_err", MapsKt.mapOf(TuplesKt.to("error", message != null ? message : "")));
                    return Boxing.boxBoolean(false);
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Response response = (Response) obj;
            if (!response.isSuccessful() || !SetsKt.setOf(new Integer[]{Boxing.boxInt(CrashConfig.DEFAULT_MAX_NO_OF_LINES), Boxing.boxInt(201), Boxing.boxInt(204)}).contains(Boxing.boxInt(response.code()))) {
                z = false;
            }
            if (z) {
                File file = this.$file;
                try {
                    Result.Companion companion = Result.Companion;
                    Result.constructor-impl(Boxing.boxBoolean(file.delete()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            z2 = z;
        } catch (Exception e2) {
            if (e2 instanceof CancellationException) {
                throw e2;
            }
            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
            String message2 = e2.getMessage();
            firebaseLogger2.logEvent("image_upload_request_err", MapsKt.mapOf(TuplesKt.to("error", message2 != null ? message2 : "")));
        }
        return Boxing.boxBoolean(z2);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
