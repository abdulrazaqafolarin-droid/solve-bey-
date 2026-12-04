package com.mathsolvenow.panda.ui.main.scan;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.RectF;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: compiled from: ScanAIUtil.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ)\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/ScanAIUtil;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "imagePath", "Landroid/graphics/RectF;", "detectFullPageFloat16", "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/RectF;", "startAICrop", "startAICropFor16", "modelPath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/RectF;", "", "Lcom/mathsolvenow/panda/ui/main/scan/ScanAIUtil$DetectionBox;", "boxes", "e", "(Ljava/util/List;)Ljava/util/List;", "", "smallBox", "bigBox", "", "c", "([F[F)Z", "box1", "box2", "", "a", "([F[F)F", "Ljava/nio/MappedByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Ljava/lang/String;)Ljava/nio/MappedByteBuffer;", "DetectionBox", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAIUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAIUtil.kt\ncom/mathsolvenow/panda/ui/main/scan/ScanAIUtil\n+ 2 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,658:1\n76#2,2:659\n52#2:661\n76#2,2:662\n52#2:664\n76#2,2:679\n52#2:681\n1999#3,14:665\n1999#3,14:682\n1999#3,14:696\n785#3:710\n796#3:711\n1878#3,2:712\n797#3,2:714\n1880#3:716\n799#3:717\n*S KotlinDebug\n*F\n+ 1 ScanAIUtil.kt\ncom/mathsolvenow/panda/ui/main/scan/ScanAIUtil\n*L\n80#1:659,2\n86#1:661\n187#1:662,2\n201#1:664\n397#1:679,2\n412#1:681\n308#1:665,14\n468#1:682,14\n601#1:696,14\n618#1:710\n618#1:711\n618#1:712,2\n618#1:714,2\n618#1:716\n618#1:717\n*E\n"})
public final class ScanAIUtil {

    @NotNull
    public static final ScanAIUtil INSTANCE = new ScanAIUtil();

    /* JADX INFO: compiled from: ScanAIUtil.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b!\u0010\u0015¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/ScanAIUtil$DetectionBox;", "", "", "x", "y", "w", "h", "confidence", "", "classId", "<init>", "(FFFFFI)V", "", "g", "()[F", "a", "()F", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getClassId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DetectionBox {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final float x;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final float y;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final float w;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final float h;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final float confidence;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int classId;

        public DetectionBox(float f, float f2, float f3, float f4, float f5, int i) {
            this.x = f;
            this.y = f2;
            this.w = f3;
            this.h = f4;
            this.confidence = f5;
            this.classId = i;
        }

        public final float a() {
            return this.w * this.h;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getConfidence() {
            return this.confidence;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getH() {
            return this.h;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final float getW() {
            return this.w;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final float getX() {
            return this.x;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetectionBox)) {
                return false;
            }
            DetectionBox detectionBox = (DetectionBox) other;
            return Float.compare(this.x, detectionBox.x) == 0 && Float.compare(this.y, detectionBox.y) == 0 && Float.compare(this.w, detectionBox.w) == 0 && Float.compare(this.h, detectionBox.h) == 0 && Float.compare(this.confidence, detectionBox.confidence) == 0 && this.classId == detectionBox.classId;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final float getY() {
            return this.y;
        }

        @NotNull
        public final float[] g() {
            float f = this.x;
            float f2 = this.w;
            float f3 = 2;
            float f4 = this.y;
            float f5 = this.h;
            return new float[]{f - (f2 / f3), f4 - (f5 / f3), f + (f2 / f3), f4 + (f5 / f3)};
        }

        public int hashCode() {
            return (((((((((Float.hashCode(this.x) * 31) + Float.hashCode(this.y)) * 31) + Float.hashCode(this.w)) * 31) + Float.hashCode(this.h)) * 31) + Float.hashCode(this.confidence)) * 31) + Integer.hashCode(this.classId);
        }

        @NotNull
        public String toString() {
            return "DetectionBox(x=" + this.x + ", y=" + this.y + ", w=" + this.w + ", h=" + this.h + ", confidence=" + this.confidence + ", classId=" + this.classId + ")";
        }
    }

    public final float a(float[] box1, float[] box2) {
        float fMax = Math.max(box1[0], box2[0]);
        float fMax2 = Math.max(box1[1], box2[1]);
        float fMin = Math.min(box1[2], box2[2]);
        float fMin2 = Math.min(box1[3], box2[3]);
        if (fMin < fMax || fMin2 < fMax2) {
            return 0.0f;
        }
        return (fMin - fMax) * (fMin2 - fMax2);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01b5  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0123: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:292), block:B:46:0x0123 */
    @SuppressLint({"DefaultLocale"})
    public final RectF b(Context context, String imagePath, String modelPath) throws Throwable {
        Interpreter interpreter;
        Interpreter interpreter2;
        Interpreter interpreter3;
        try {
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(imagePath);
                try {
                    if (bitmapDecodeFile == null || bitmapDecodeFile.getWidth() <= 0 || bitmapDecodeFile.getHeight() <= 0) {
                        LogUtils.INSTANCE.debugInfo("ScanAIUtil", "整页拍: 图片加载失败");
                        return null;
                    }
                    LogUtils.INSTANCE.debugInfo("ScanAIUtil", "整页拍原图尺寸: " + bitmapDecodeFile.getWidth() + "x" + bitmapDecodeFile.getHeight());
                    char c = 1;
                    Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, 640, 640, true);
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
                    char c2 = 0;
                    for (int i = 0; i < 640; i++) {
                        for (int i2 = 0; i2 < 640; i2++) {
                            try {
                                int pixel = bitmapCreateScaledBitmap.getPixel(i2, i);
                                byteBufferOrder.putFloat(Color.red(pixel) / 255.0f);
                                byteBufferOrder.putFloat(Color.green(pixel) / 255.0f);
                                byteBufferOrder.putFloat(Color.blue(pixel) / 255.0f);
                            } catch (Exception e) {
                                e = e;
                                interpreter3 = null;
                            } catch (Throwable th) {
                                th = th;
                                interpreter2 = null;
                                if (interpreter2 != null) {
                                    interpreter2.close();
                                }
                                throw th;
                            }
                        }
                    }
                    byteBufferOrder.rewind();
                    int i3 = 300;
                    float[][] fArr = new float[300][];
                    for (int i4 = 0; i4 < 300; i4++) {
                        fArr[i4] = new float[6];
                    }
                    float[][][] fArr2 = {fArr};
                    interpreter3 = new Interpreter(d(context, modelPath));
                    try {
                        interpreter3.run(byteBufferOrder, fArr2);
                        float f = -1.0f;
                        int i5 = 0;
                        RectF rectF = null;
                        while (i5 < i3) {
                            float[] fArr3 = fArr2[c2][i5];
                            float f2 = fArr3[4];
                            if (f2 >= 0.2f) {
                                float fCoerceIn = RangesKt.coerceIn(fArr3[c2], 0.0f, 640.0f);
                                float fCoerceIn2 = RangesKt.coerceIn(fArr2[c2][i5][c], 0.0f, 640.0f);
                                float fCoerceIn3 = RangesKt.coerceIn(fArr2[c2][i5][2], 0.0f, 640.0f);
                                float fCoerceIn4 = RangesKt.coerceIn(fArr2[c2][i5][3], 0.0f, 640.0f);
                                float fMin = Math.min(fCoerceIn, fCoerceIn3);
                                float fMin2 = Math.min(fCoerceIn2, fCoerceIn4);
                                float fMax = Math.max(fCoerceIn, fCoerceIn3);
                                float fMax2 = Math.max(fCoerceIn2, fCoerceIn4);
                                if (fMax > 1.0f) {
                                    fMax = 1.0f;
                                }
                                if (fMax2 > 1.0f) {
                                    fMax2 = 1.0f;
                                }
                                float f3 = 640;
                                float f4 = fMin * f3;
                                float f5 = fMin2 * f3;
                                float f6 = fMax * f3;
                                float f7 = fMax2 * f3;
                                if (f2 > f) {
                                    rectF = new RectF(f4, f5, f6, f7);
                                    f = f2;
                                }
                            }
                            i5++;
                            c = 1;
                            i3 = 300;
                            c2 = 0;
                        }
                        if (rectF == null) {
                            LogUtils.INSTANCE.debugInfo("ScanAIUtil", "整页拍: 未检测到任何框");
                            interpreter3.close();
                            return null;
                        }
                        LogUtils.INSTANCE.debugInfo("ScanAIUtil", "整页拍 bestBox: " + rectF);
                        float width = ((float) bitmapDecodeFile.getWidth()) / 640.0f;
                        float height = ((float) bitmapDecodeFile.getHeight()) / 640.0f;
                        RectF rectF2 = new RectF(rectF.left * width, rectF.top * height, rectF.right * width, rectF.bottom * height);
                        interpreter3.close();
                        return rectF2;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    interpreter3 = null;
                } catch (Throwable th2) {
                    th = th2;
                    interpreter2 = null;
                    if (interpreter2 != null) {
                        interpreter2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                interpreter2 = interpreter;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
        }
        interpreter3 = null;
        e.printStackTrace();
        LogUtils.INSTANCE.debugInfo("ScanAIUtil", "整页拍算法异常：" + e.getMessage());
        if (interpreter3 == null) {
            return null;
        }
        interpreter3.close();
        return null;
    }

    public final boolean c(float[] smallBox, float[] bigBox) {
        return smallBox[0] >= bigBox[0] && smallBox[1] >= bigBox[1] && smallBox[2] <= bigBox[2] && smallBox[3] <= bigBox[3];
    }

    public final MappedByteBuffer d(Context context, String modelPath) throws IOException {
        AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(modelPath);
        try {
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenFd.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                try {
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getDeclaredLength());
                    CloseableKt.closeFinally(channel, (Throwable) null);
                    CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    CloseableKt.closeFinally(assetFileDescriptorOpenFd, (Throwable) null);
                    Intrinsics.checkNotNullExpressionValue(map, "use(...)");
                    return map;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(channel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(fileInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                CloseableKt.closeFinally(assetFileDescriptorOpenFd, th5);
                throw th6;
            }
        }
    }

    @SuppressLint({"DefaultLocale"})
    @Nullable
    public final RectF detectFullPageFloat16(@NotNull Context context, @NotNull String imagePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        return b(context, imagePath, "tflite/full_page_float16.tflite");
    }

    public final List<DetectionBox> e(List<DetectionBox> boxes) {
        Object obj;
        if (boxes.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        int size = boxes.size();
        boolean[] zArr = new boolean[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            zArr[i2] = false;
        }
        List<DetectionBox> list = boxes;
        int size2 = list.size();
        int i3 = 0;
        while (i3 < size2) {
            if (!zArr[i3]) {
                DetectionBox detectionBox = boxes.get(i3);
                float[] fArrG = detectionBox.g();
                float confidence = detectionBox.getConfidence();
                ArrayList arrayList = new ArrayList();
                int size3 = list.size();
                int i4 = i;
                int i5 = i4;
                while (i4 < size3) {
                    if (i3 != i4 && !zArr[i4]) {
                        DetectionBox detectionBox2 = boxes.get(i4);
                        float[] fArrG2 = detectionBox2.g();
                        float confidence2 = detectionBox2.getConfidence();
                        float fA = a(fArrG, fArrG2);
                        float fA2 = detectionBox.a();
                        if (c(fArrG, fArrG2) || fA / fA2 > 0.5f) {
                            arrayList.add(new Pair(Integer.valueOf(i4), Float.valueOf(confidence2)));
                            i5 = 1;
                        }
                    }
                    i4++;
                }
                if (i5 != 0) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (it.hasNext()) {
                            float fFloatValue = ((Number) ((Pair) next).getSecond()).floatValue();
                            do {
                                Object next2 = it.next();
                                float fFloatValue2 = ((Number) ((Pair) next2).getSecond()).floatValue();
                                if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                                    next = next2;
                                    fFloatValue = fFloatValue2;
                                }
                            } while (it.hasNext());
                        }
                        obj = next;
                    } else {
                        obj = null;
                    }
                    Pair pair = (Pair) obj;
                    if (pair != null) {
                        if (confidence <= ((Number) pair.getSecond()).floatValue()) {
                            zArr[i3] = true;
                        } else {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                zArr[((Number) ((Pair) it2.next()).component1()).intValue()] = true;
                            }
                        }
                    }
                }
            }
            i3++;
            i = 0;
        }
        ArrayList arrayList2 = new ArrayList();
        int i6 = 0;
        for (Object obj2 : boxes) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (!zArr[i6]) {
                arrayList2.add(obj2);
            }
            i6 = i7;
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x03e0  */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x011b: MOVE (r10 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:284), block:B:31:0x011b */
    @SuppressLint({"DefaultLocale"})
    @Nullable
    public final RectF startAICrop(@NotNull Context context, @NotNull String imagePath) throws Throwable {
        Interpreter interpreter;
        Interpreter interpreter2;
        Interpreter interpreter3;
        Object next;
        int i = 1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        try {
            try {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(imagePath);
                if (bitmapDecodeFile == null || bitmapDecodeFile.getWidth() <= 0 || bitmapDecodeFile.getHeight() <= 0) {
                    return null;
                }
                LogUtils.INSTANCE.debugInfo("OCR识别", "原图尺寸: " + bitmapDecodeFile.getWidth() + "x" + bitmapDecodeFile.getHeight());
                int i2 = 640;
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, 640, 640, true);
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
                int i3 = 0;
                while (i3 < i2) {
                    int i4 = 0;
                    while (i4 < i2) {
                        int pixel = bitmapCreateScaledBitmap.getPixel(i4, i3);
                        byteBufferOrder.putFloat(Color.red(pixel) / 255.0f);
                        byteBufferOrder.putFloat(Color.green(pixel) / 255.0f);
                        byteBufferOrder.putFloat(Color.blue(pixel) / 255.0f);
                        i4++;
                        i2 = 640;
                    }
                    i3++;
                    i2 = 640;
                }
                byteBufferOrder.rewind();
                float[][] fArr = new float[300][];
                for (int i5 = 0; i5 < 300; i5++) {
                    fArr[i5] = new float[6];
                }
                float[][][] fArr2 = {fArr};
                interpreter2 = new Interpreter(d(context, "tflite/single_float32.tflite"));
                try {
                    interpreter2.run(byteBufferOrder, fArr2);
                    ArrayList arrayList = new ArrayList();
                    int i6 = 0;
                    for (int i7 = 300; i6 < i7; i7 = 300) {
                        float[] fArr3 = fArr2[0][i6];
                        float f = fArr3[4];
                        if (f > 0.2f) {
                            float f2 = fArr3[0];
                            float f3 = fArr3[i];
                            float f4 = fArr3[2];
                            float f5 = fArr3[3];
                            arrayList.add(new DetectionBox((f2 + f4) / 2.0f, (f3 + f5) / 2.0f, f4 - f2, f5 - f3, f, (int) fArr3[5]));
                            i = 1;
                        }
                        i6 += i;
                    }
                    if (arrayList.isEmpty()) {
                        LogUtils.INSTANCE.debugInfo("OCR识别", "未检测到任何框");
                    } else {
                        LogUtils logUtils = LogUtils.INSTANCE;
                        logUtils.debugInfo("OCR识别", "检测到" + arrayList.size() + "个框");
                        List<DetectionBox> listE = e(arrayList);
                        if (listE.isEmpty()) {
                            logUtils.debugInfo("OCR识别", "optimize_boxes后无框");
                        } else {
                            logUtils.debugInfo("OCR识别", "optimize_boxes后剩余" + listE.size() + "个框");
                            Iterator<T> it = listE.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    float confidence = ((DetectionBox) next).getConfidence();
                                    do {
                                        Object next2 = it.next();
                                        float confidence2 = ((DetectionBox) next2).getConfidence();
                                        if (Float.compare(confidence, confidence2) < 0) {
                                            next = next2;
                                            confidence = confidence2;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            DetectionBox detectionBox = (DetectionBox) next;
                            if (detectionBox != null) {
                                LogUtils logUtils2 = LogUtils.INSTANCE;
                                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                String str = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(detectionBox.getX())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(detectionBox.getY())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                String str3 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(detectionBox.getW())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                                String str4 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(detectionBox.getH())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                String str5 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf(detectionBox.getConfidence())}, 1));
                                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                                logUtils2.debugInfo("OCR识别", "最佳框(归一化): x=" + str + ", y=" + str2 + ", w=" + str3 + ", h=" + str4 + ", conf=" + str5);
                                float f6 = (float) 640;
                                float x = detectionBox.getX() * f6;
                                float y = detectionBox.getY() * f6;
                                float w = detectionBox.getW() * f6;
                                float h = detectionBox.getH() * f6;
                                float f7 = (float) 2;
                                float f8 = w / f7;
                                float fCoerceAtLeast = RangesKt.coerceAtLeast(x - f8, 0.0f);
                                float f9 = h / f7;
                                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(y - f9, 0.0f);
                                float fCoerceAtMost = RangesKt.coerceAtMost(x + f8, 640.0f);
                                float fCoerceAtMost2 = RangesKt.coerceAtMost(y + f9, 640.0f);
                                float width = bitmapDecodeFile.getWidth() / 640.0f;
                                float height = bitmapDecodeFile.getHeight() / 640.0f;
                                RectF rectF = new RectF(fCoerceAtLeast * width, fCoerceAtLeast2 * height, width * fCoerceAtMost, height * fCoerceAtMost2);
                                String str6 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtLeast)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                                String str7 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtLeast2)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                                String str8 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtMost)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                                String str9 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtMost2)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                                logUtils2.debugInfo("OCR识别", "640坐标: [" + str6 + ", " + str7 + ", " + str8 + ", " + str9 + "]");
                                String str10 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(rectF.left)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                                String str11 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(rectF.top)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                                String str12 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(rectF.right)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                                String str13 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(rectF.bottom)}, 1));
                                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                                logUtils2.debugInfo("OCR识别", "原图坐标: [" + str10 + ", " + str11 + ", " + str12 + ", " + str13 + "]");
                                interpreter2.close();
                                return rectF;
                            }
                        }
                    }
                    interpreter2.close();
                    return null;
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                interpreter = interpreter3;
                if (interpreter != null) {
                    interpreter.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            interpreter2 = null;
        } catch (Throwable th2) {
            th = th2;
            interpreter = null;
            if (interpreter != null) {
                interpreter.close();
            }
            throw th;
        }
        e.printStackTrace();
        LogUtils.INSTANCE.debugInfo("OCR识别", "算法识别异常：" + e);
        if (interpreter2 == null) {
            return null;
        }
        interpreter2.close();
        return null;
    }

    @Nullable
    public final RectF startAICropFor16(@NotNull Context context, @NotNull String imagePath) throws Throwable {
        Interpreter interpreter;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Interpreter interpreter2 = null;
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(imagePath);
            if (bitmapDecodeFile != null && bitmapDecodeFile.getWidth() > 0 && bitmapDecodeFile.getHeight() > 0) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, 640, 640, true);
                File file = new File(imagePath);
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file.getParentFile(), FilesKt.getNameWithoutExtension(file) + "_flite16.png"));
                try {
                    bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(4915200).order(ByteOrder.nativeOrder());
                    for (int i = 0; i < 640; i++) {
                        for (int i2 = 0; i2 < 640; i2++) {
                            int pixel = bitmapCreateScaledBitmap.getPixel(i2, i);
                            byteBufferOrder.putFloat(Color.red(pixel) / 255.0f);
                            byteBufferOrder.putFloat(Color.green(pixel) / 255.0f);
                            byteBufferOrder.putFloat(Color.blue(pixel) / 255.0f);
                        }
                    }
                    byteBufferOrder.rewind();
                    float[][] fArr = new float[300][];
                    for (int i3 = 0; i3 < 300; i3++) {
                        fArr[i3] = new float[6];
                    }
                    float[][][] fArr2 = {fArr};
                    interpreter = new Interpreter(d(context, "tflite/single_float16.tflite"));
                    try {
                        try {
                            interpreter.run(byteBufferOrder, fArr2);
                            ArrayList arrayList = new ArrayList();
                            for (int i4 = 0; i4 < 300; i4++) {
                                float[] fArr3 = fArr2[0][i4];
                                float f = fArr3[4];
                                if (f > 0.2f) {
                                    float f2 = fArr3[0];
                                    float f3 = fArr3[1];
                                    float f4 = fArr3[2];
                                    float f5 = fArr3[3];
                                    arrayList.add(new DetectionBox((f2 + f4) / 2.0f, (f3 + f5) / 2.0f, f4 - f2, f5 - f3, f, (int) fArr3[5]));
                                }
                            }
                            if (arrayList.isEmpty()) {
                                interpreter.close();
                                return null;
                            }
                            List<DetectionBox> listE = e(arrayList);
                            if (listE.isEmpty()) {
                                interpreter.close();
                                return null;
                            }
                            Iterator<T> it = listE.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    float confidence = ((DetectionBox) next).getConfidence();
                                    do {
                                        Object next2 = it.next();
                                        float confidence2 = ((DetectionBox) next2).getConfidence();
                                        if (Float.compare(confidence, confidence2) < 0) {
                                            next = next2;
                                            confidence = confidence2;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            DetectionBox detectionBox = (DetectionBox) next;
                            if (detectionBox == null) {
                                interpreter.close();
                                return null;
                            }
                            LogUtils logUtils = LogUtils.INSTANCE;
                            logUtils.debugInfo("OCR识别", "float16检测到" + arrayList.size() + "个框，optimize_boxes后剩余" + listE.size() + "个框");
                            logUtils.debugInfo("OCR识别", "最佳框float16: x=" + detectionBox.getX() + ", y=" + detectionBox.getY() + ", w=" + detectionBox.getW() + ", h=" + detectionBox.getH() + ", conf=" + detectionBox.getConfidence());
                            float f6 = (float) 640;
                            float x = detectionBox.getX() * f6;
                            float y = detectionBox.getY() * f6;
                            float w = detectionBox.getW() * f6;
                            float h = detectionBox.getH() * f6;
                            float f7 = (float) 2;
                            float f8 = w / f7;
                            float fCoerceAtLeast = RangesKt.coerceAtLeast(x - f8, 0.0f);
                            float f9 = h / f7;
                            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(y - f9, 0.0f);
                            float fCoerceAtMost = RangesKt.coerceAtMost(x + f8, 640.0f);
                            float fCoerceAtMost2 = RangesKt.coerceAtMost(y + f9, 640.0f);
                            float width = bitmapDecodeFile.getWidth() / 640.0f;
                            float height = bitmapDecodeFile.getHeight() / 640.0f;
                            RectF rectF = new RectF(fCoerceAtLeast * width, fCoerceAtLeast2 * height, fCoerceAtMost * width, fCoerceAtMost2 * height);
                            interpreter.close();
                            return rectF;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            LogUtils.INSTANCE.debugInfo("OCR识别", "算法识别异常float16：" + e);
                            if (interpreter != null) {
                                interpreter.close();
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        interpreter2 = interpreter;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileOutputStream, th2);
                        throw th3;
                    }
                }
                th = th;
                interpreter2 = interpreter;
                if (interpreter2 != null) {
                    interpreter2.close();
                }
                throw th;
            }
            return null;
        } catch (Exception e2) {
            e = e2;
            interpreter = null;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
