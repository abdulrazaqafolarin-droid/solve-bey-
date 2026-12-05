package androidx.media3.exoplayer.image;

import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.Decoder;
import androidx.media3.decoder.DecoderInputBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UnstableApi
public interface ImageDecoder extends Decoder<DecoderInputBuffer, ImageOutputBuffer, ImageDecoderException> {

    public interface Factory {
        public static final Factory DEFAULT = new BitmapFactoryImageDecoder.Factory();

        ImageDecoder createImageDecoder();

        int supportsFormat(Format format);
    }

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.image.ImageDecoderException] */
    @Nullable
    /* JADX INFO: renamed from: dequeueOutputBuffer, reason: merged with bridge method [inline-methods] */
    ImageOutputBuffer m3dequeueOutputBuffer();

    /* JADX WARN: Byte code manipulation detected: skipped illegal throws declarations: [androidx.media3.exoplayer.image.ImageDecoderException] */
    void queueInputBuffer(DecoderInputBuffer decoderInputBuffer);
}
