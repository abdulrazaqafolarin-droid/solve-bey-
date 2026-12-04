package com.mathsolvenow.panda.ui.main.scan;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.blankj.utilcode.util.FileUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoProcessor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\n\u0010\u000bJF\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0013\u0010\u0012J \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u001f\u0010 J \u0010#\u001a\u00020\b2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0082@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010%¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/PhotoProcessor;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "imagePath", "", "maxSize", "processAndResizeImage", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/RectF;", "frameBounds", "previewWidth", "previewHeight", "Lkotlin/Pair;", "cropAndResizeImage", "(Ljava/lang/String;Landroid/graphics/RectF;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCropRectF", "", "isLandscape", "ensurePortraitOrientation", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "createPhotoFile", "()Ljava/io/File;", "width", "height", "reqWidth", "reqHeight", "a", "(IIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cropWidth", "cropHeight", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhotoProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoProcessor.kt\ncom/mathsolvenow/panda/ui/main/scan/PhotoProcessor\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,408:1\n76#2,2:409\n76#2,2:411\n*S KotlinDebug\n*F\n+ 1 PhotoProcessor.kt\ncom/mathsolvenow/panda/ui/main/scan/PhotoProcessor\n*L\n85#1:409,2\n191#1:411,2\n*E\n"})
public final class PhotoProcessor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_CROPPED_SIZE = 1280;
    public static final int MAX_IMAGE_SIZE = 2400;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: compiled from: PhotoProcessor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/PhotoProcessor$Companion;", "", "<init>", "()V", "TAG", "", "MAX_IMAGE_SIZE", "", "MAX_CROPPED_SIZE", "getCacheDir", "Ljava/io/File;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final File getCacheDir() {
            File file = new File(KtxKt.getAppContext().getFilesDir(), "solvely/crop");
            if (!file.exists()) {
                file.mkdirs();
            }
            Log.d("PhotoProcessor", "getCacheDir: " + file);
            return file;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.PhotoProcessor$cropAndResizeImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.PhotoProcessor", f = "PhotoProcessor.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {147}, m = "cropAndResizeImage", n = {"imagePath", "options", "maxSize", "safeLeft", "safeTop", "safeWidth", "safeHeight"}, s = {"L$0", "L$1", "I$0", "I$1", "I$2", "I$3", "I$4"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoProcessor.this.cropAndResizeImage(null, null, 0, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.PhotoProcessor$getCropRectF$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.PhotoProcessor", f = "PhotoProcessor.kt", i = {0, 0, 0, 0, 0}, l = {252}, m = "getCropRectF", n = {"options", "safeLeft", "safeTop", "safeWidth", "safeHeight"}, s = {"L$0", "I$0", "I$1", "I$2", "I$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoProcessor.this.getCropRectF(null, null, 0, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.PhotoProcessor$processAndResizeImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhotoProcessor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.PhotoProcessor", f = "PhotoProcessor.kt", i = {0, 0, 0, 0}, l = {81}, m = "processAndResizeImage", n = {"imagePath", "options", "targetWidth", "targetHeight"}, s = {"L$0", "L$1", "I$0", "I$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoProcessor.this.processAndResizeImage(null, 0, this);
        }
    }

    public PhotoProcessor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static /* synthetic */ Object cropAndResizeImage$default(PhotoProcessor photoProcessor, String str, RectF rectF, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            i3 = MAX_CROPPED_SIZE;
        }
        return photoProcessor.cropAndResizeImage(str, rectF, i, i2, i3, continuation);
    }

    public static /* synthetic */ Object getCropRectF$default(PhotoProcessor photoProcessor, String str, RectF rectF, int i, int i2, int i3, Continuation continuation, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            i3 = MAX_CROPPED_SIZE;
        }
        return photoProcessor.getCropRectF(str, rectF, i, i2, i3, continuation);
    }

    public static /* synthetic */ Object processAndResizeImage$default(PhotoProcessor photoProcessor, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = MAX_IMAGE_SIZE;
        }
        return photoProcessor.processAndResizeImage(str, i, continuation);
    }

    public final Object a(int i, int i2, int i3, int i4, Continuation<? super Integer> continuation) {
        int i5 = 1;
        if (i > i3 || i2 > i4) {
            int i6 = i / 2;
            int i7 = i2 / 2;
            while (i6 / i5 >= i3 && i7 / i5 >= i4) {
                i5 *= 2;
            }
        }
        return Boxing.boxInt(i5);
    }

    public final Object b(int i, int i2, Continuation<? super Integer> continuation) {
        int i3 = 1;
        if (i * i2 > 4194304) {
            while ((i / i3) * (i2 / i3) > 4194304) {
                i3 *= 2;
            }
        }
        return Boxing.boxInt(i3);
    }

    @NotNull
    public final File createPhotoFile() {
        return new File(INSTANCE.getCacheDir(), System.currentTimeMillis() + ".jpg");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object cropAndResizeImage(@NotNull String str, @NotNull RectF rectF, int i, int i2, int i3, @NotNull Continuation<? super Pair<String, ? extends RectF>> continuation) {
        AnonymousClass1 anonymousClass1;
        int iMax;
        int iMax2;
        int iMin;
        int iMin2;
        BitmapFactory.Options options;
        Exception e;
        String str2;
        float f;
        float f2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options2);
                float f3 = options2.outWidth / i;
                float f4 = options2.outHeight / i2;
                int i6 = (int) (rectF.left * f3);
                int i7 = (int) (rectF.top * f4);
                int iWidth = (int) (rectF.width() * f3);
                int iHeight = (int) (rectF.height() * f4);
                iMax = Math.max(0, i6);
                iMax2 = Math.max(0, i7);
                iMin = Math.min(iWidth, options2.outWidth - iMax);
                iMin2 = Math.min(iHeight, options2.outHeight - iMax2);
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = options2;
                anonymousClass1.I$0 = i3;
                anonymousClass1.I$1 = iMax;
                anonymousClass1.I$2 = iMax2;
                anonymousClass1.I$3 = iMin;
                anonymousClass1.I$4 = iMin2;
                anonymousClass1.label = 1;
                Object objB = b(iMin, iMin2, anonymousClass1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                options = options2;
                obj = objB;
            } catch (Exception e2) {
                str2 = str;
                e = e2;
                Log.e("PhotoProcessor", "Image cropping failed", e);
                return new Pair(str2, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = anonymousClass1.I$4;
            int i9 = anonymousClass1.I$3;
            iMax2 = anonymousClass1.I$2;
            iMax = anonymousClass1.I$1;
            i3 = anonymousClass1.I$0;
            options = (BitmapFactory.Options) anonymousClass1.L$1;
            str2 = (String) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                iMin = i9;
                iMin2 = i8;
                str = str2;
            } catch (Exception e3) {
                e = e3;
                Log.e("PhotoProcessor", "Image cropping failed", e);
                return new Pair(str2, new RectF(0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        int iIntValue = ((Number) obj).intValue();
        options.inJustDecodeBounds = false;
        options.inSampleSize = iIntValue;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        int i10 = iMax / iIntValue;
        int i11 = iMax2 / iIntValue;
        int i12 = iMin / iIntValue;
        int i13 = iMin2 / iIntValue;
        RectF rectF2 = new RectF(i10, i11, i10 + i12, i11 + i13);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, i10, i11, i12, i13);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        if (i12 > i3 || i13 > i3) {
            if (i12 > i13) {
                f = i3;
                f2 = i12;
            } else {
                f = i3;
                f2 = i13;
            }
            float f5 = f / f2;
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, (int) (i12 * f5), (int) (i13 * f5), true);
            bitmapCreateBitmap.recycle();
            bitmapCreateBitmap = bitmapCreateScaledBitmap;
        }
        File file = new File(INSTANCE.getCacheDir(), "cropped_" + System.currentTimeMillis() + ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            bitmapDecodeFile.recycle();
            bitmapCreateBitmap.recycle();
            return new Pair(file.getAbsolutePath(), rectF2);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    @Nullable
    public final Object ensurePortraitOrientation(@NotNull String str, boolean z, @NotNull Continuation<? super String> continuation) {
        try {
            boolean z2 = false;
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            if (attributeInt == 0) {
                if (i > i2) {
                    z2 = true;
                }
                FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Ensure_Orientation", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
                Log.e("PhotoProcessor", "旋转图片失败: " + e.getMessage());
                return str;
            }
            if (attributeInt == 1 || attributeInt == 3) {
                if (i > i2) {
                    z2 = true;
                }
                FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Ensure_Orientation", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
                Log.e("PhotoProcessor", "旋转图片失败: " + e.getMessage());
                return str;
            }
            if (attributeInt != 6 && attributeInt != 8 && i > i2) {
                z2 = true;
            }
            if (z2 == z) {
                return str;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
            Matrix matrix = new Matrix();
            matrix.postRotate(90.0f);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            File file = new File(INSTANCE.getCacheDir(), "rotated_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                ExifInterface exifInterface = new ExifInterface(file.getAbsolutePath());
                exifInterface.setAttribute("Orientation", "1");
                exifInterface.saveAttributes();
                bitmapDecodeFile.recycle();
                if (!Intrinsics.areEqual(bitmapCreateBitmap, bitmapDecodeFile)) {
                    bitmapCreateBitmap.recycle();
                }
                FileUtils.delete(str);
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                return absolutePath;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Ensure_Orientation", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
            Log.e("PhotoProcessor", "旋转图片失败: " + e.getMessage());
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getCropRectF(@NotNull String str, @NotNull RectF rectF, int i, int i2, int i3, @NotNull Continuation<? super RectF> continuation) {
        AnonymousClass1 anonymousClass1;
        int iMax;
        int iMax2;
        int i4;
        int i5;
        BitmapFactory.Options options;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i6 = anonymousClass1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i6 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = anonymousClass1.label;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(obj);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options2);
                float f = options2.outWidth / i;
                float f2 = options2.outHeight / i2;
                int i8 = (int) (rectF.left * f);
                int i9 = (int) (rectF.top * f2);
                int iWidth = (int) (rectF.width() * f);
                int iHeight = (int) (rectF.height() * f2);
                iMax = Math.max(0, i8);
                iMax2 = Math.max(0, i9);
                int iMin = Math.min(iWidth, options2.outWidth - iMax);
                int iMin2 = Math.min(iHeight, options2.outHeight - iMax2);
                anonymousClass1.L$0 = options2;
                anonymousClass1.I$0 = iMax;
                anonymousClass1.I$1 = iMax2;
                anonymousClass1.I$2 = iMin;
                anonymousClass1.I$3 = iMin2;
                anonymousClass1.label = 1;
                Object objB = b(iMin, iMin2, anonymousClass1);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = iMin;
                i5 = iMin2;
                obj = objB;
                options = options2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i5 = anonymousClass1.I$3;
                i4 = anonymousClass1.I$2;
                iMax2 = anonymousClass1.I$1;
                iMax = anonymousClass1.I$0;
                options = (BitmapFactory.Options) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
            }
            int iIntValue = ((Number) obj).intValue();
            options.inJustDecodeBounds = false;
            options.inSampleSize = iIntValue;
            int i10 = iMax / iIntValue;
            int i11 = iMax2 / iIntValue;
            return new RectF(i10, i11, i10 + (i4 / iIntValue), i11 + (i5 / iIntValue));
        } catch (Exception e) {
            Log.e("PhotoProcessor", "Image cropping failed", e);
            FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Crop_RectF", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object processAndResizeImage(@NotNull String str, int i, @NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        float f;
        float f2;
        int i2;
        int i3;
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        Exception e;
        String str2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass2.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                BitmapFactory.Options options3 = new BitmapFactory.Options();
                options3.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options3);
                int i6 = options3.outWidth;
                int i7 = options3.outHeight;
                if (i6 <= i && i7 <= i) {
                    return str;
                }
                if (i6 > i7) {
                    f = i;
                    f2 = i6;
                } else {
                    f = i;
                    f2 = i7;
                }
                float f3 = f / f2;
                i2 = (int) (i6 * f3);
                i3 = (int) (i7 * f3);
                options3.inJustDecodeBounds = false;
                anonymousClass2.L$0 = str;
                anonymousClass2.L$1 = options3;
                anonymousClass2.L$2 = options3;
                anonymousClass2.L$3 = options3;
                anonymousClass2.I$0 = i2;
                anonymousClass2.I$1 = i3;
                anonymousClass2.label = 1;
                Object objA = a(i6, i7, i2, i3, anonymousClass2);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                options = options3;
                obj = objA;
                options2 = options;
            } catch (Exception e2) {
                str2 = str;
                e = e2;
                Log.e("PhotoProcessor", "Image processing failed", e);
                FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Process_Image", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
                return str2;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = anonymousClass2.I$1;
            int i9 = anonymousClass2.I$0;
            options = (BitmapFactory.Options) anonymousClass2.L$3;
            options2 = (BitmapFactory.Options) anonymousClass2.L$1;
            str2 = (String) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i2 = i9;
                i3 = i8;
                str = str2;
            } catch (Exception e3) {
                e = e3;
                Log.e("PhotoProcessor", "Image processing failed", e);
                FirebaseLogger.INSTANCE.logEvent("Ocr_Fail_Process_Image", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
                return str2;
            }
        }
        options.inSampleSize = ((Number) obj).intValue();
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
        Intrinsics.checkNotNull(bitmapDecodeFile);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, i2, i3, true);
        File file = new File(INSTANCE.getCacheDir(), "resized_" + System.currentTimeMillis() + ".jpg");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            if (!Intrinsics.areEqual(bitmapDecodeFile, bitmapCreateScaledBitmap)) {
                bitmapDecodeFile.recycle();
            }
            bitmapCreateScaledBitmap.recycle();
            FileUtils.delete(str);
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }
}
