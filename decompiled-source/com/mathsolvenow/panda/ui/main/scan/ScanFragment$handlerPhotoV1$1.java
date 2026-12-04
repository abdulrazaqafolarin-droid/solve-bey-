package com.mathsolvenow.panda.ui.main.scan;

import android.graphics.BitmapFactory;
import android.graphics.RectF;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.config.PhotoConfig;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: ScanFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1", f = "ScanFragment.kt", i = {2, 4, 4, 5, 5}, l = {740, 757, 765, 778, 795, 810, 819, 839}, m = "invokeSuspend", n = {"orientedImagePath", "orientedImagePath", "cropRectF", "orientedImagePath", "cropRectF"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
public final class ScanFragment$handlerPhotoV1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RectF $frameBounds;
    final /* synthetic */ String $path;
    final /* synthetic */ int $previewHeight;
    final /* synthetic */ int $previewWidth;
    final /* synthetic */ PhotoProcessor $processor;
    final /* synthetic */ long $startPhotoTime;
    final /* synthetic */ long $startTime;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScanFragment this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$1", f = "ScanFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RectF $cropRect;
        final /* synthetic */ long $detectionTime;
        final /* synthetic */ String $orientedImagePath;
        final /* synthetic */ long $startPhotoTime;
        int label;
        final /* synthetic */ ScanFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, long j2, RectF rectF, ScanFragment scanFragment, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$startPhotoTime = j;
            this.$detectionTime = j2;
            this.$cropRect = rectF;
            this.this$0 = scanFragment;
            this.$orientedImagePath = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$startPhotoTime, this.$detectionTime, this.$cropRect, this.this$0, this.$orientedImagePath, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍总耗时：" + (System.currentTimeMillis() - this.$startPhotoTime) + "ms");
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_submit_time, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", String.valueOf(System.currentTimeMillis() - this.$startPhotoTime)), TuplesKt.to("mode", "multiple"), TuplesKt.to("detection_time", String.valueOf(this.$detectionTime)), TuplesKt.to("box_count", this.$cropRect != null ? "1" : "0")}));
            this.this$0.dispatchJump(this.$orientedImagePath, "", true, this.$cropRect);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$2", f = "ScanFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<RectF> $cropRectF;
        final /* synthetic */ String $orientedImagePath;
        final /* synthetic */ long $startPhotoTime;
        final /* synthetic */ long $startTime;
        int label;
        final /* synthetic */ ScanFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, long j2, ScanFragment scanFragment, String str, Ref.ObjectRef<RectF> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$startTime = j;
            this.$startPhotoTime = j2;
            this.this$0 = scanFragment;
            this.$orientedImagePath = str;
            this.$cropRectF = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, this.$orientedImagePath, this.$cropRectF, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogUtils.INSTANCE.debugInfo("OCR识别", "裁剪耗时：" + (System.currentTimeMillis() - this.$startTime) + "ms,拍照到裁剪耗时：" + (System.currentTimeMillis() - this.$startPhotoTime));
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_submit_time, MapsKt.mapOf(new Pair[]{TuplesKt.to("time", String.valueOf(System.currentTimeMillis() - this.$startPhotoTime)), TuplesKt.to("mode", "single")}));
            this.this$0.dispatchJump(this.$orientedImagePath, "", true, (RectF) this.$cropRectF.element);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: ScanFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanFragment$handlerPhotoV1$1$3", f = "ScanFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $e;
        int label;
        final /* synthetic */ ScanFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Exception exc, ScanFragment scanFragment, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$e = exc;
            this.this$0 = scanFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$e, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LogUtils.INSTANCE.debugInfo("OCR识别", "协程处理异常: " + this.$e.getMessage());
            this.this$0.I();
            ToastUtils.showShort(R.string.try_again);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanFragment$handlerPhotoV1$1(PhotoProcessor photoProcessor, String str, int i, int i2, ScanFragment scanFragment, long j, RectF rectF, long j2, Continuation<? super ScanFragment$handlerPhotoV1$1> continuation) {
        super(2, continuation);
        this.$processor = photoProcessor;
        this.$path = str;
        this.$previewWidth = i;
        this.$previewHeight = i2;
        this.this$0 = scanFragment;
        this.$startTime = j;
        this.$frameBounds = rectF;
        this.$startPhotoTime = j2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScanFragment$handlerPhotoV1$1(this.$processor, this.$path, this.$previewWidth, this.$previewHeight, this.this$0, this.$startTime, this.$frameBounds, this.$startPhotoTime, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x0020, B:14:0x0037, B:65:0x01b1, B:67:0x01bc, B:17:0x004b, B:59:0x015e, B:61:0x018a, B:18:0x0054, B:53:0x0132, B:21:0x005d, B:50:0x00e9, B:23:0x0066, B:45:0x00bb, B:47:0x00c5, B:55:0x0135, B:24:0x006c, B:34:0x0090, B:38:0x00a6, B:42:0x00af, B:70:0x01e3, B:27:0x0075, B:29:0x007d, B:31:0x0083), top: B:78:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0131 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0135 A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x0020, B:14:0x0037, B:65:0x01b1, B:67:0x01bc, B:17:0x004b, B:59:0x015e, B:61:0x018a, B:18:0x0054, B:53:0x0132, B:21:0x005d, B:50:0x00e9, B:23:0x0066, B:45:0x00bb, B:47:0x00c5, B:55:0x0135, B:24:0x006c, B:34:0x0090, B:38:0x00a6, B:42:0x00af, B:70:0x01e3, B:27:0x0075, B:29:0x007d, B:31:0x0083), top: B:78:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:61:0x018a A[Catch: Exception -> 0x0025, CancellationException -> 0x0028, TryCatch #2 {CancellationException -> 0x0028, Exception -> 0x0025, blocks: (B:7:0x0020, B:14:0x0037, B:65:0x01b1, B:67:0x01bc, B:17:0x004b, B:59:0x015e, B:61:0x018a, B:18:0x0054, B:53:0x0132, B:21:0x005d, B:50:0x00e9, B:23:0x0066, B:45:0x00bb, B:47:0x00c5, B:55:0x0135, B:24:0x006c, B:34:0x0090, B:38:0x00a6, B:42:0x00af, B:70:0x01e3, B:27:0x0075, B:29:0x007d, B:31:0x0083), top: B:78:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ae A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01af  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e2 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objProcessAndResizeImage;
        String str;
        int i;
        Object objEnsurePortraitOrientation;
        String str2;
        Ref.ObjectRef objectRef;
        Object objWithContext;
        String str3;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Object objWithContext2;
        MainCoroutineDispatcher main;
        AnonymousClass1 anonymousClass1;
        LogUtils logUtils;
        Ref.ObjectRef objectRef4;
        String str4;
        Object cropRectF$default;
        Ref.ObjectRef objectRef5;
        String str5;
        MainCoroutineDispatcher main2;
        AnonymousClass2 anonymousClass2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Integer photoSize = PhotoConfig.INSTANCE.getPhotoSize();
                    int iIntValue = photoSize != null ? photoSize.intValue() : 2400;
                    PhotoProcessor photoProcessor = this.$processor;
                    String str6 = this.$path;
                    this.label = 1;
                    objProcessAndResizeImage = photoProcessor.processAndResizeImage(str6, iIntValue, this);
                    if (objProcessAndResizeImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objProcessAndResizeImage;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str, options);
                    i = options.outWidth;
                    int i2 = options.outHeight;
                    if (i <= 2400 && i2 <= 2400) {
                        if (this.$previewWidth > this.$previewHeight) {
                            z = false;
                        }
                        PhotoProcessor photoProcessor2 = this.$processor;
                        this.label = 2;
                        objEnsurePortraitOrientation = photoProcessor2.ensurePortraitOrientation(str, z, this);
                        if (objEnsurePortraitOrientation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = (String) objEnsurePortraitOrientation;
                        if (this.this$0.isMultipleMode) {
                            LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍模式，开始检测题目框");
                            FirebaseLogger.INSTANCE.logEvent("Multiple_Photo_Submit");
                            CoroutineDispatcher io = Dispatchers.getIO();
                            ScanFragment$handlerPhotoV1$1$cropRect$1 scanFragment$handlerPhotoV1$1$cropRect$1 = new ScanFragment$handlerPhotoV1$1$cropRect$1(str2, null);
                            this.L$0 = str2;
                            this.label = 3;
                            objWithContext2 = BuildersKt.withContext(io, scanFragment$handlerPhotoV1$1$cropRect$1, this);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            String str7 = str2;
                            RectF rectF = (RectF) objWithContext2;
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTime;
                            LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍检测耗时：" + jCurrentTimeMillis + "ms，cropRect:" + rectF);
                            main = Dispatchers.getMain();
                            anonymousClass1 = new AnonymousClass1(this.$startPhotoTime, jCurrentTimeMillis, rectF, this.this$0, str7, null);
                            this.L$0 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        LogUtils.INSTANCE.debugInfo("OCR识别", "，开始调用单题算法");
                        objectRef = new Ref.ObjectRef();
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        ScanFragment$handlerPhotoV1$1$cropRectF$1 scanFragment$handlerPhotoV1$1$cropRectF$1 = new ScanFragment$handlerPhotoV1$1$cropRectF$1(str2, null);
                        this.L$0 = str2;
                        this.L$1 = objectRef;
                        this.L$2 = objectRef;
                        this.label = 5;
                        objWithContext = BuildersKt.withContext(io2, scanFragment$handlerPhotoV1$1$cropRectF$1, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        objectRef2 = objectRef;
                        objectRef3 = objectRef2;
                        objectRef2.element = objWithContext;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.$startTime;
                        logUtils = LogUtils.INSTANCE;
                        logUtils.debugInfo("OCR识别", "单题算法检测耗时：" + jCurrentTimeMillis2 + "ms，cropRect:" + objectRef3.element);
                        if (objectRef3.element == null) {
                            logUtils.debugInfo("OCR识别", "单题算法检测失败，降级到使用裁剪框");
                            PhotoProcessor photoProcessor3 = this.$processor;
                            RectF rectF2 = this.$frameBounds;
                            int i3 = this.$previewWidth;
                            int i4 = this.$previewHeight;
                            this.L$0 = str3;
                            this.L$1 = objectRef3;
                            this.L$2 = objectRef3;
                            this.label = 6;
                            cropRectF$default = PhotoProcessor.getCropRectF$default(photoProcessor3, str3, rectF2, i3, i4, 0, this, 16, null);
                            if (cropRectF$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef5 = objectRef3;
                            str5 = str3;
                            objectRef3.element = cropRectF$default;
                            objectRef4 = objectRef5;
                            str4 = str5;
                        } else {
                            objectRef4 = objectRef3;
                            str4 = str3;
                        }
                        main2 = Dispatchers.getMain();
                        anonymousClass2 = new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, str4, objectRef4, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 7;
                        if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    ToastUtils.showShort(R.string.try_again);
                    FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Over_Size");
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    objProcessAndResizeImage = obj;
                    str = (String) objProcessAndResizeImage;
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str, options2);
                    i = options2.outWidth;
                    int i5 = options2.outHeight;
                    if (i <= 2400) {
                        if (this.$previewWidth > this.$previewHeight) {
                            z = false;
                        }
                        PhotoProcessor photoProcessor4 = this.$processor;
                        this.label = 2;
                        objEnsurePortraitOrientation = photoProcessor4.ensurePortraitOrientation(str, z, this);
                        if (objEnsurePortraitOrientation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = (String) objEnsurePortraitOrientation;
                        if (this.this$0.isMultipleMode) {
                            LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍模式，开始检测题目框");
                            FirebaseLogger.INSTANCE.logEvent("Multiple_Photo_Submit");
                            CoroutineDispatcher io3 = Dispatchers.getIO();
                            ScanFragment$handlerPhotoV1$1$cropRect$1 scanFragment$handlerPhotoV1$1$cropRect$2 = new ScanFragment$handlerPhotoV1$1$cropRect$1(str2, null);
                            this.L$0 = str2;
                            this.label = 3;
                            objWithContext2 = BuildersKt.withContext(io3, scanFragment$handlerPhotoV1$1$cropRect$2, this);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            String str8 = str2;
                            RectF rectF3 = (RectF) objWithContext2;
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - this.$startTime;
                            LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍检测耗时：" + jCurrentTimeMillis3 + "ms，cropRect:" + rectF3);
                            main = Dispatchers.getMain();
                            anonymousClass1 = new AnonymousClass1(this.$startPhotoTime, jCurrentTimeMillis3, rectF3, this.this$0, str8, null);
                            this.L$0 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        LogUtils.INSTANCE.debugInfo("OCR识别", "，开始调用单题算法");
                        objectRef = new Ref.ObjectRef();
                        CoroutineDispatcher io4 = Dispatchers.getIO();
                        ScanFragment$handlerPhotoV1$1$cropRectF$1 scanFragment$handlerPhotoV1$1$cropRectF$2 = new ScanFragment$handlerPhotoV1$1$cropRectF$1(str2, null);
                        this.L$0 = str2;
                        this.L$1 = objectRef;
                        this.L$2 = objectRef;
                        this.label = 5;
                        objWithContext = BuildersKt.withContext(io4, scanFragment$handlerPhotoV1$1$cropRectF$2, this);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str3 = str2;
                        objectRef2 = objectRef;
                        objectRef3 = objectRef2;
                        objectRef2.element = objWithContext;
                        long jCurrentTimeMillis4 = System.currentTimeMillis() - this.$startTime;
                        logUtils = LogUtils.INSTANCE;
                        logUtils.debugInfo("OCR识别", "单题算法检测耗时：" + jCurrentTimeMillis4 + "ms，cropRect:" + objectRef3.element);
                        if (objectRef3.element == null) {
                            logUtils.debugInfo("OCR识别", "单题算法检测失败，降级到使用裁剪框");
                            PhotoProcessor photoProcessor5 = this.$processor;
                            RectF rectF4 = this.$frameBounds;
                            int i6 = this.$previewWidth;
                            int i7 = this.$previewHeight;
                            this.L$0 = str3;
                            this.L$1 = objectRef3;
                            this.L$2 = objectRef3;
                            this.label = 6;
                            cropRectF$default = PhotoProcessor.getCropRectF$default(photoProcessor5, str3, rectF4, i6, i7, 0, this, 16, null);
                            if (cropRectF$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef5 = objectRef3;
                            str5 = str3;
                            objectRef3.element = cropRectF$default;
                            objectRef4 = objectRef5;
                            str4 = str5;
                        } else {
                            objectRef4 = objectRef3;
                            str4 = str3;
                        }
                        main2 = Dispatchers.getMain();
                        anonymousClass2 = new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, str4, objectRef4, null);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 7;
                        if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    ToastUtils.showShort(R.string.try_again);
                    FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Over_Size");
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    objEnsurePortraitOrientation = obj;
                    str2 = (String) objEnsurePortraitOrientation;
                    if (this.this$0.isMultipleMode) {
                        LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍模式，开始检测题目框");
                        FirebaseLogger.INSTANCE.logEvent("Multiple_Photo_Submit");
                        CoroutineDispatcher io5 = Dispatchers.getIO();
                        ScanFragment$handlerPhotoV1$1$cropRect$1 scanFragment$handlerPhotoV1$1$cropRect$3 = new ScanFragment$handlerPhotoV1$1$cropRect$1(str2, null);
                        this.L$0 = str2;
                        this.label = 3;
                        objWithContext2 = BuildersKt.withContext(io5, scanFragment$handlerPhotoV1$1$cropRect$3, this);
                        if (objWithContext2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str9 = str2;
                        RectF rectF5 = (RectF) objWithContext2;
                        long jCurrentTimeMillis5 = System.currentTimeMillis() - this.$startTime;
                        LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍检测耗时：" + jCurrentTimeMillis5 + "ms，cropRect:" + rectF5);
                        main = Dispatchers.getMain();
                        anonymousClass1 = new AnonymousClass1(this.$startPhotoTime, jCurrentTimeMillis5, rectF5, this.this$0, str9, null);
                        this.L$0 = null;
                        this.label = 4;
                        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    LogUtils.INSTANCE.debugInfo("OCR识别", "，开始调用单题算法");
                    objectRef = new Ref.ObjectRef();
                    CoroutineDispatcher io6 = Dispatchers.getIO();
                    ScanFragment$handlerPhotoV1$1$cropRectF$1 scanFragment$handlerPhotoV1$1$cropRectF$3 = new ScanFragment$handlerPhotoV1$1$cropRectF$1(str2, null);
                    this.L$0 = str2;
                    this.L$1 = objectRef;
                    this.L$2 = objectRef;
                    this.label = 5;
                    objWithContext = BuildersKt.withContext(io6, scanFragment$handlerPhotoV1$1$cropRectF$3, this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str3 = str2;
                    objectRef2 = objectRef;
                    objectRef3 = objectRef2;
                    objectRef2.element = objWithContext;
                    long jCurrentTimeMillis6 = System.currentTimeMillis() - this.$startTime;
                    logUtils = LogUtils.INSTANCE;
                    logUtils.debugInfo("OCR识别", "单题算法检测耗时：" + jCurrentTimeMillis6 + "ms，cropRect:" + objectRef3.element);
                    if (objectRef3.element == null) {
                        logUtils.debugInfo("OCR识别", "单题算法检测失败，降级到使用裁剪框");
                        PhotoProcessor photoProcessor6 = this.$processor;
                        RectF rectF6 = this.$frameBounds;
                        int i8 = this.$previewWidth;
                        int i9 = this.$previewHeight;
                        this.L$0 = str3;
                        this.L$1 = objectRef3;
                        this.L$2 = objectRef3;
                        this.label = 6;
                        cropRectF$default = PhotoProcessor.getCropRectF$default(photoProcessor6, str3, rectF6, i8, i9, 0, this, 16, null);
                        if (cropRectF$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef5 = objectRef3;
                        str5 = str3;
                        objectRef3.element = cropRectF$default;
                        objectRef4 = objectRef5;
                        str4 = str5;
                    } else {
                        objectRef4 = objectRef3;
                        str4 = str3;
                    }
                    main2 = Dispatchers.getMain();
                    anonymousClass2 = new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, str4, objectRef4, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 7;
                    if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objWithContext2 = obj;
                    String str10 = str2;
                    RectF rectF7 = (RectF) objWithContext2;
                    long jCurrentTimeMillis7 = System.currentTimeMillis() - this.$startTime;
                    LogUtils.INSTANCE.debugInfo("OCR识别", "整页拍检测耗时：" + jCurrentTimeMillis7 + "ms，cropRect:" + rectF7);
                    main = Dispatchers.getMain();
                    anonymousClass1 = new AnonymousClass1(this.$startPhotoTime, jCurrentTimeMillis7, rectF7, this.this$0, str10, null);
                    this.L$0 = null;
                    this.label = 4;
                    if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 5:
                    objectRef2 = (Ref.ObjectRef) this.L$2;
                    Ref.ObjectRef objectRef6 = (Ref.ObjectRef) this.L$1;
                    String str11 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef3 = objectRef6;
                    str3 = str11;
                    objWithContext = obj;
                    objectRef2.element = objWithContext;
                    long jCurrentTimeMillis8 = System.currentTimeMillis() - this.$startTime;
                    logUtils = LogUtils.INSTANCE;
                    logUtils.debugInfo("OCR识别", "单题算法检测耗时：" + jCurrentTimeMillis8 + "ms，cropRect:" + objectRef3.element);
                    if (objectRef3.element == null) {
                        logUtils.debugInfo("OCR识别", "单题算法检测失败，降级到使用裁剪框");
                        PhotoProcessor photoProcessor7 = this.$processor;
                        RectF rectF8 = this.$frameBounds;
                        int i10 = this.$previewWidth;
                        int i11 = this.$previewHeight;
                        this.L$0 = str3;
                        this.L$1 = objectRef3;
                        this.L$2 = objectRef3;
                        this.label = 6;
                        cropRectF$default = PhotoProcessor.getCropRectF$default(photoProcessor7, str3, rectF8, i10, i11, 0, this, 16, null);
                        if (cropRectF$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        objectRef5 = objectRef3;
                        str5 = str3;
                        objectRef3.element = cropRectF$default;
                        objectRef4 = objectRef5;
                        str4 = str5;
                    } else {
                        objectRef4 = objectRef3;
                        str4 = str3;
                    }
                    main2 = Dispatchers.getMain();
                    anonymousClass2 = new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, str4, objectRef4, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 7;
                    if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 6:
                    Ref.ObjectRef objectRef7 = (Ref.ObjectRef) this.L$2;
                    objectRef5 = (Ref.ObjectRef) this.L$1;
                    str5 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objectRef3 = objectRef7;
                    cropRectF$default = obj;
                    objectRef3.element = cropRectF$default;
                    objectRef4 = objectRef5;
                    str4 = str5;
                    main2 = Dispatchers.getMain();
                    anonymousClass2 = new AnonymousClass2(this.$startTime, this.$startPhotoTime, this.this$0, str4, objectRef4, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.label = 7;
                    if (BuildersKt.withContext(main2, anonymousClass2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 7:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                case 8:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Handler_Photo", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e2.getMessage()))));
            MainCoroutineDispatcher main3 = Dispatchers.getMain();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(e2, this.this$0, null);
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 8;
            if (BuildersKt.withContext(main3, anonymousClass3, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
