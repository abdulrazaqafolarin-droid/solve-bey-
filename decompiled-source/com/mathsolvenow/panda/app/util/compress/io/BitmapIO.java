package com.mathsolvenow.panda.app.util.compress.io;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BitmapIO.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/app/util/compress/io/BitmapIO;", "", "<init>", "()V", "computeInSampleSize", "", "outW", "outH", "reqW", "reqH", "compressFallback", "Ljava/io/File;", "context", "Landroid/content/Context;", "src", "options", "Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBitmapIO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapIO.kt\ncom/mathsolvenow/panda/app/util/compress/io/BitmapIO\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,100:1\n1#2:101\n*E\n"})
public final class BitmapIO {

    @NotNull
    public static final BitmapIO INSTANCE = new BitmapIO();

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 3361. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @org.jetbrains.annotations.NotNull
    public final java.io.File compressFallback(@org.jetbrains.annotations.NotNull android.content.Context r10, @org.jetbrains.annotations.NotNull java.io.File r11, @org.jetbrains.annotations.NotNull com.mathsolvenow.panda.app.util.compress.CompressOptions r12) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.app.util.compress.io.BitmapIO.compressFallback(android.content.Context, java.io.File, com.mathsolvenow.panda.app.util.compress.CompressOptions):java.io.File");
    }

    public final int computeInSampleSize(int outW, int outH, int reqW, int reqH) {
        int i = 1;
        if (outH > reqH || outW > reqW) {
            int i2 = outH / 2;
            int i3 = outW / 2;
            while (i2 / i >= reqH && i3 / i >= reqW) {
                i *= 2;
            }
        }
        return i;
    }
}
