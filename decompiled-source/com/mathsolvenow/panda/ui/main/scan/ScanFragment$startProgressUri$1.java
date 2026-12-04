package com.mathsolvenow.panda.ui.main.scan;

import android.app.Application;
import android.net.Uri;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.ImageCompressManager;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: ScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$startProgressUri$1", f = "ScanFragment.kt", i = {}, l = {445, 461, 463, 473}, m = "invokeSuspend", n = {}, s = {})
public final class ScanFragment$startProgressUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $startPhotoTime;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ ScanFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanFragment$startProgressUri$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$startProgressUri$1$1", f = "ScanFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ToastUtils.showShort(R.string.try_again);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanFragment$startProgressUri$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$startProgressUri$1$2", f = "ScanFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $e;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$e = exc;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$e, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogUtils.INSTANCE.debugInfo("OCR识别", "图片压缩异常: " + this.$e.getMessage());
            ToastUtils.showShort(R.string.try_again);
            FirebaseLogger.INSTANCE.logEvent("Question_PhotoSubmit_Fail", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(this.$e.getMessage()))));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanFragment$startProgressUri$1(Uri uri, long j, ScanFragment scanFragment, Continuation<? super ScanFragment$startProgressUri$1> continuation) {
        super(2, continuation);
        this.$uri = uri;
        this.$startPhotoTime = j;
        this.this$0 = scanFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanFragment$startProgressUri$1(this.$uri, this.$startPhotoTime, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objCompressUris;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    objCompressUris = obj;
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    FirebaseLogger.INSTANCE.logEvent("Question_PhotoSubmit_Fail", MapsKt.mapOf(TuplesKt.to("error", "")));
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            ImageCompressManager imageCompressManager = ImageCompressManager.INSTANCE;
            Application appContext = KtxKt.getAppContext();
            List<? extends Uri> listListOf = CollectionsKt.listOf(this.$uri);
            CompressOptions compressOptions = new CompressOptions(1600, 1600, 819200L, CollectionsKt.listOf(new Integer[]{Boxing.boxInt(85), Boxing.boxInt(80), Boxing.boxInt(75), Boxing.boxInt(70)}), 102400L, 3, null, null, PsExtractor.AUDIO_STREAM, null);
            this.label = 1;
            objCompressUris = imageCompressManager.compressUris(appContext, listListOf, compressOptions, this);
            if (objCompressUris == coroutine_suspended) {
                return coroutine_suspended;
            }
            File file = (File) CollectionsKt.getOrNull((List) objCompressUris, 0);
            LogUtils.INSTANCE.debugInfo("OCR识别", "压缩耗时：" + (System.currentTimeMillis() - this.$startPhotoTime));
            if (file != null) {
                ScanFragment scanFragment = this.this$0;
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                this.label = 2;
                if (scanFragment.l0(absolutePath, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                FirebaseLogger.INSTANCE.logEvent("Question_PhotoSubmit_Fail", MapsKt.mapOf(TuplesKt.to("error", "")));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(e2, null);
            this.label = 4;
            if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
