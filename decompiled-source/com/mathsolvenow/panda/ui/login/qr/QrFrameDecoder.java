package com.mathsolvenow.panda.ui.login.qr;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ReaderException;
import com.google.zxing.common.HybridBinarizer;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrFrameDecoder.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrFrameDecoder;", "", "<init>", "()V", "Ljava/nio/ByteBuffer;", "buffer", "", "width", "height", "rowStride", "pixelStride", "", "decode", "(Ljava/nio/ByteBuffer;IIII)Ljava/lang/String;", "Lcom/google/zxing/MultiFormatReader;", "a", "Lcom/google/zxing/MultiFormatReader;", "reader", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrFrameDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MultiFormatReader reader;

    public QrFrameDecoder() {
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        multiFormatReader.setHints(MapsKt.mapOf(new Pair[]{TuplesKt.to(DecodeHintType.POSSIBLE_FORMATS, CollectionsKt.listOf(BarcodeFormat.QR_CODE)), TuplesKt.to(DecodeHintType.TRY_HARDER, Boolean.TRUE)}));
        this.reader = multiFormatReader;
    }

    @Nullable
    public final String decode(@NotNull ByteBuffer buffer, int width, int height, int rowStride, int pixelStride) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        String text = null;
        if (width > 0 && height > 0 && rowStride > 0 && pixelStride > 0) {
            ByteBuffer byteBufferDuplicate = buffer.duplicate();
            int iPosition = byteBufferDuplicate.position();
            if (((long) iPosition) + ((((long) height) - 1) * ((long) rowStride)) + ((((long) width) - 1) * ((long) pixelStride)) >= byteBufferDuplicate.limit()) {
                return null;
            }
            byte[] bArr = new byte[width * height];
            for (int i = 0; i < height; i++) {
                for (int i2 = 0; i2 < width; i2++) {
                    bArr[(i * width) + i2] = byteBufferDuplicate.get((i * rowStride) + iPosition + (i2 * pixelStride));
                }
            }
            try {
                text = this.reader.decodeWithState(new BinaryBitmap(new HybridBinarizer(new PlanarYUVLuminanceSource(bArr, width, height, 0, 0, width, height, false)))).getText();
            } catch (ReaderException unused) {
            } finally {
                this.reader.reset();
            }
        }
        return text;
    }
}
