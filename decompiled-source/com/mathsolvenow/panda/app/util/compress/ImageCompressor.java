package com.mathsolvenow.panda.app.util.compress;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageCompressor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ4\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJB\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0002\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/app/util/compress/ImageCompressor;", "", "compressUris", "", "Ljava/io/File;", "context", "Landroid/content/Context;", "uris", "Landroid/net/Uri;", "options", "Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "(Landroid/content/Context;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compressPaths", "paths", "", "compressMixed", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ImageCompressor {

    /* JADX INFO: compiled from: ImageCompressor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object compressMixed$default(ImageCompressor imageCompressor, Context context, List list, List list2, CompressOptions compressOptions, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return imageCompressor.compressMixed(context, list, list2, (i & 8) != 0 ? new CompressOptions(0, 0, 0L, null, 0L, 0, null, null, 255, null) : compressOptions, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: compressMixed");
        }

        public static /* synthetic */ Object compressPaths$default(ImageCompressor imageCompressor, Context context, List list, CompressOptions compressOptions, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return imageCompressor.compressPaths(context, list, (i & 4) != 0 ? new CompressOptions(0, 0, 0L, null, 0L, 0, null, null, 255, null) : compressOptions, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: compressPaths");
        }

        public static /* synthetic */ Object compressUris$default(ImageCompressor imageCompressor, Context context, List list, CompressOptions compressOptions, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return imageCompressor.compressUris(context, list, (i & 4) != 0 ? new CompressOptions(0, 0, 0L, null, 0L, 0, null, null, 255, null) : compressOptions, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: compressUris");
        }
    }

    @Nullable
    Object compressMixed(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull List<String> list2, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation);

    @Nullable
    Object compressPaths(@NotNull Context context, @NotNull List<String> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation);

    @Nullable
    Object compressUris(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation);
}
