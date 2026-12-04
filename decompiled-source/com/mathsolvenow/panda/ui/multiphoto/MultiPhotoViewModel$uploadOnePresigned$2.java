package com.mathsolvenow.panda.ui.multiphoto;

import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Response;

/* JADX INFO: compiled from: MultiPhotoViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoViewModel$uploadOnePresigned$2", f = "MultiPhotoViewModel.kt", i = {}, l = {639}, m = "invokeSuspend", n = {}, s = {})
public final class MultiPhotoViewModel$uploadOnePresigned$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ String $contentType;
    final /* synthetic */ File $file;
    final /* synthetic */ String $md5Hex;
    final /* synthetic */ String $uploadUrl;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MultiPhotoViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPhotoViewModel$uploadOnePresigned$2(File file, MultiPhotoViewModel multiPhotoViewModel, String str, String str2, String str3, Continuation<? super MultiPhotoViewModel$uploadOnePresigned$2> continuation) {
        super(2, continuation);
        this.$file = file;
        this.this$0 = multiPhotoViewModel;
        this.$md5Hex = str;
        this.$contentType = str2;
        this.$uploadUrl = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultiPhotoViewModel$uploadOnePresigned$2 multiPhotoViewModel$uploadOnePresigned$2 = new MultiPhotoViewModel$uploadOnePresigned$2(this.$file, this.this$0, this.$md5Hex, this.$contentType, this.$uploadUrl, continuation);
        multiPhotoViewModel$uploadOnePresigned$2.L$0 = obj;
        return multiPhotoViewModel$uploadOnePresigned$2;
    }

    public final Object invokeSuspend(Object obj) throws Exception {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                JobKt.ensureActive(coroutineScope.getCoroutineContext());
                if (!this.$file.exists() || this.$file.length() <= 0) {
                    return Boxing.boxBoolean(false);
                }
                try {
                    String strP = this.this$0.p(this.$md5Hex);
                    RequestBody requestBodyCreate = RequestBody.Companion.create(this.$file, MediaType.Companion.parse(this.$contentType));
                    JobKt.ensureActive(coroutineScope.getCoroutineContext());
                    ApiService apiService = ApiServiceKt.getApiService();
                    String str = this.$uploadUrl;
                    String str2 = this.$contentType;
                    this.label = 1;
                    obj = apiService.uploadByPutUrl(str, strP, str2, requestBodyCreate, this);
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
            z = response.isSuccessful() && SetsKt.setOf(new Integer[]{Boxing.boxInt(CrashConfig.DEFAULT_MAX_NO_OF_LINES), Boxing.boxInt(201), Boxing.boxInt(204)}).contains(Boxing.boxInt(response.code()));
        } catch (Exception e2) {
            if (e2 instanceof CancellationException) {
                throw e2;
            }
            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
            String message2 = e2.getMessage();
            firebaseLogger2.logEvent("image_upload_request_err", MapsKt.mapOf(TuplesKt.to("error", message2 != null ? message2 : "")));
        }
        return Boxing.boxBoolean(z);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
