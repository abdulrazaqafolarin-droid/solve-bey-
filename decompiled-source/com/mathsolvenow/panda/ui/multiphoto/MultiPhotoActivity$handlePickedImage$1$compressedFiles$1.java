package com.mathsolvenow.panda.ui.multiphoto;

import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.ImageCompressManager;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MultiPhotoActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity$handlePickedImage$1$compressedFiles$1", f = "MultiPhotoActivity.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {})
public final class MultiPhotoActivity$handlePickedImage$1$compressedFiles$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends File>>, Object> {
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ MultiPhotoActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiPhotoActivity$handlePickedImage$1$compressedFiles$1(MultiPhotoActivity multiPhotoActivity, Uri uri, Continuation<? super MultiPhotoActivity$handlePickedImage$1$compressedFiles$1> continuation) {
        super(2, continuation);
        this.this$0 = multiPhotoActivity;
        this.$uri = uri;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MultiPhotoActivity$handlePickedImage$1$compressedFiles$1(this.this$0, this.$uri, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ImageCompressManager imageCompressManager = ImageCompressManager.INSTANCE;
            AppCompatActivity appCompatActivity = this.this$0;
            List listListOf = CollectionsKt.listOf(this.$uri);
            this.label = 1;
            obj = imageCompressManager.compressUris(appCompatActivity, listListOf, (4 & 4) != 0 ? new CompressOptions(0, 0, 0L, null, 0L, 0, null, null, 255, null) : null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends File>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
