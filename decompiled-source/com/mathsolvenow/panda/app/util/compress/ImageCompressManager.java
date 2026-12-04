package com.mathsolvenow.panda.app.util.compress;

import android.content.Context;
import android.net.Uri;
import com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageCompressor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0015\u0010\u0012JD\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/app/util/compress/ImageCompressManager;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/app/util/compress/ImageCompressor;", "compressor", "", "set", "(Lcom/mathsolvenow/panda/app/util/compress/ImageCompressor;)V", "Landroid/content/Context;", "context", "", "Landroid/net/Uri;", "uris", "Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "options", "Ljava/io/File;", "compressUris", "(Landroid/content/Context;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "paths", "compressPaths", "compressMixed", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "COMPRESS_PATH", "Ljava/lang/String;", "a", "Lcom/mathsolvenow/panda/app/util/compress/ImageCompressor;", "impl", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageCompressManager {

    @NotNull
    public static final String COMPRESS_PATH = "compress";

    @NotNull
    public static final ImageCompressManager INSTANCE = new ImageCompressManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static volatile ImageCompressor impl = new LubanImageCompressor();

    @Nullable
    public final Object compressMixed(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull List<String> list2, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        return impl.compressMixed(context, list, list2, compressOptions, continuation);
    }

    @Nullable
    public final Object compressPaths(@NotNull Context context, @NotNull List<String> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        return impl.compressPaths(context, list, compressOptions, continuation);
    }

    @Nullable
    public final Object compressUris(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        return impl.compressUris(context, list, compressOptions, continuation);
    }

    public final void set(@NotNull ImageCompressor compressor) {
        Intrinsics.checkNotNullParameter(compressor, "compressor");
        impl = compressor;
    }
}
