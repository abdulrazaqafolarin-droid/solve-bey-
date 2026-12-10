package com.mathsolvenow.panda.ui.appweb;

import android.graphics.Bitmap;
import android.net.Uri;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.FutureTarget;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.KtxKt;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorImageAttachments.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorImageAttachments;", "", "<init>", "()V", "", "Landroid/net/Uri;", "uris", "", "maxCount", "Lcom/google/gson/JsonArray;", "encode", "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uri", "", "a", "(Landroid/net/Uri;)[B", "Failure", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TutorImageAttachments {

    @NotNull
    public static final TutorImageAttachments INSTANCE = new TutorImageAttachments();

    /* JADX INFO: compiled from: TutorImageAttachments.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorImageAttachments$Failure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends Exception {

        @NotNull
        private final String code;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(@NotNull String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "code");
            this.code = str;
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.TutorImageAttachments$encode$2, reason: invalid class name */
    /* JADX INFO: compiled from: TutorImageAttachments.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonArray;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorImageAttachments$encode$2", f = "TutorImageAttachments.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTutorImageAttachments.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorImageAttachments.kt\ncom/mathsolvenow/panda/ui/appweb/TutorImageAttachments$encode$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,58:1\n1878#2,2:59\n1880#2:62\n375#3:61\n*S KotlinDebug\n*F\n+ 1 TutorImageAttachments.kt\ncom/mathsolvenow/panda/ui/appweb/TutorImageAttachments$encode$2\n*L\n28#1:59,2\n28#1:62\n29#1:61\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonArray>, Object> {
        final /* synthetic */ int $maxCount;
        final /* synthetic */ List<Uri> $uris;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(int i, List<? extends Uri> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$maxCount = i;
            this.$uris = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$maxCount, this.$uris, continuation);
        }

        public final Object invokeSuspend(Object obj) throws Failure {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = this.$maxCount;
            if (1 > i || i >= 11 || this.$uris.size() > this.$maxCount) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            Ref.LongRef longRef = new Ref.LongRef();
            JsonArray jsonArray = new JsonArray();
            int i2 = 0;
            for (Object obj2 : this.$uris) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                JobKt.ensureActive(getContext());
                byte[] bArrA = TutorImageAttachments.INSTANCE.a((Uri) obj2);
                long length = longRef.element + ((long) bArrA.length);
                longRef.element = length;
                if (bArrA.length > 10485760 || length > 83886080) {
                    throw new Failure("attachment_too_large");
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(RewardPlus.NAME, "photo-" + i3 + ".jpg");
                jsonObject.addProperty("mime", "image/jpeg");
                jsonObject.addProperty("base64", Base64.getEncoder().encodeToString(bArrA));
                jsonArray.add(jsonObject);
                i2 = i3;
            }
            return jsonArray;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonArray> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final byte[] a(Uri uri) {
        RequestManager requestManagerWith = Glide.with(KtxKt.getAppContext());
        Intrinsics.checkNotNullExpressionValue(requestManagerWith, "with(...)");
        FutureTarget futureTargetSubmit = requestManagerWith.asBitmap().load(uri).downsample(DownsampleStrategy.AT_MOST).diskCacheStrategy(DiskCacheStrategy.NONE).skipMemoryCache(true).submit(4096, 4096);
        Intrinsics.checkNotNullExpressionValue(futureTargetSubmit, "submit(...)");
        try {
            Bitmap bitmap = (Bitmap) futureTargetSubmit.get();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)) {
                    throw new Failure("attachment_encoding_failed");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                CloseableKt.closeFinally(byteArrayOutputStream, (Throwable) null);
                Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                requestManagerWith.clear(futureTargetSubmit);
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            requestManagerWith.clear(futureTargetSubmit);
            throw th3;
        }
    }

    @Nullable
    public final Object encode(@NotNull List<? extends Uri> list, int i, @NotNull Continuation<? super JsonArray> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, list, null), continuation);
    }
}
