package com.mathsolvenow.libbase.util;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ZipHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/mathsolvenow/libbase/util/ZipHelper;", "", "<init>", "()V", "Companion", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ZipHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ZipHelper.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H\u0007J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0005J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/libbase/util/ZipHelper$Companion;", "", "<init>", "()V", "decompressToStringForZlib", "", "bytesToDecompress", "", "charsetName", "decompressForZlib", "compressForZlib", "bytesToCompress", "stringToCompress", "compressForGzip", "string", "decompressForGzip", "compressed", "closeQuietly", "", "closeable", "Ljava/io/Closeable;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nZipHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipHelper.kt\ncom/mathsolvenow/libbase/util/ZipHelper$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void closeQuietly(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }

        public static /* synthetic */ String decompressForGzip$default(Companion companion, byte[] bArr, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = C.UTF8_NAME;
            }
            return companion.decompressForGzip(bArr, str);
        }

        public static /* synthetic */ String decompressToStringForZlib$default(Companion companion, byte[] bArr, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = C.UTF8_NAME;
            }
            return companion.decompressToStringForZlib(bArr, str);
        }

        @Nullable
        public final byte[] compressForGzip(@NotNull String string) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            GZIPOutputStream gZIPOutputStream;
            Intrinsics.checkNotNullParameter(string, "string");
            Closeable closeable = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream(string.length());
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            Charset charsetForName = Charset.forName(C.UTF8_NAME);
                            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                            byte[] bytes = string.getBytes(charsetForName);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            gZIPOutputStream.write(bytes);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            closeQuietly(gZIPOutputStream);
                            closeQuietly(byteArrayOutputStream);
                            return byteArray;
                        } catch (IOException e) {
                            e = e;
                            e.printStackTrace();
                            closeQuietly(gZIPOutputStream);
                            closeQuietly(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        closeable = gZIPOutputStream;
                        closeQuietly(closeable);
                        closeQuietly(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    gZIPOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    closeQuietly(closeable);
                    closeQuietly(byteArrayOutputStream);
                    throw th;
                }
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        }

        @NotNull
        public final byte[] compressForZlib(@Nullable byte[] bytesToCompress) {
            Deflater deflater = new Deflater();
            deflater.setInput(bytesToCompress);
            deflater.finish();
            byte[] bArr = new byte[32767];
            int iDeflate = deflater.deflate(bArr);
            byte[] bArr2 = new byte[iDeflate];
            System.arraycopy(bArr, 0, bArr2, 0, iDeflate);
            return bArr2;
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final String decompressForGzip(@NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "compressed");
            return decompressForGzip$default(this, bArr, null, 2, null);
        }

        @NotNull
        public final byte[] decompressForZlib(@NotNull byte[] bytesToDecompress) {
            Intrinsics.checkNotNullParameter(bytesToDecompress, "bytesToDecompress");
            byte[] bArr = new byte[0];
            Inflater inflater = new Inflater();
            int length = bytesToDecompress.length;
            inflater.setInput(bytesToDecompress, 0, length);
            ArrayList arrayList = new ArrayList();
            while (!inflater.needsInput()) {
                try {
                    byte[] bArr2 = new byte[length];
                    int iInflate = inflater.inflate(bArr2);
                    for (int i = 0; i < iInflate; i++) {
                        arrayList.add(Byte.valueOf(bArr2[i]));
                    }
                } catch (DataFormatException e) {
                    e.printStackTrace();
                }
            }
            int size = arrayList.size();
            bArr = new byte[size];
            for (int i2 = 0; i2 < size; i2++) {
                bArr[i2] = ((Number) arrayList.get(i2)).byteValue();
            }
            inflater.end();
            return bArr;
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final String decompressToStringForZlib(@NotNull byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "bytesToDecompress");
            return decompressToStringForZlib$default(this, bArr, null, 2, null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r9v0, types: [com.mathsolvenow.libbase.util.ZipHelper$Companion] */
        @JvmStatic
        @JvmOverloads
        @Nullable
        public final String decompressForGzip(@NotNull byte[] compressed, @Nullable String charsetName) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            GZIPInputStream gZIPInputStream;
            Intrinsics.checkNotNullParameter(compressed, "compressed");
            int length = compressed.length;
            ?? r2 = 0;
            r2 = 0;
            try {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(compressed);
                    try {
                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream, length);
                        try {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr = new byte[length];
                            Ref.IntRef intRef = new Ref.IntRef();
                            while (true) {
                                int i = gZIPInputStream.read(bArr);
                                intRef.element = i;
                                if (i == -1) {
                                    String string = sb.toString();
                                    closeQuietly(gZIPInputStream);
                                    closeQuietly(byteArrayInputStream);
                                    return string;
                                }
                                Charset charsetForName = Charset.forName(charsetName);
                                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                                sb.append(new String(bArr, 0, i, charsetForName));
                            }
                        } catch (IOException e) {
                            e = e;
                            e.printStackTrace();
                            closeQuietly(gZIPInputStream);
                            closeQuietly(byteArrayInputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        gZIPInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        closeQuietly(r2);
                        closeQuietly(byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r2 = compressed;
                }
            } catch (IOException e3) {
                e = e3;
                gZIPInputStream = null;
                byteArrayInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayInputStream = null;
            }
        }

        @JvmStatic
        @JvmOverloads
        @Nullable
        public final String decompressToStringForZlib(@NotNull byte[] bytesToDecompress, @NotNull String charsetName) {
            Intrinsics.checkNotNullParameter(bytesToDecompress, "bytesToDecompress");
            Intrinsics.checkNotNullParameter(charsetName, "charsetName");
            byte[] bArrDecompressForZlib = decompressForZlib(bytesToDecompress);
            try {
                int length = bArrDecompressForZlib.length;
                Charset charsetForName = Charset.forName(charsetName);
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                return new String(bArrDecompressForZlib, 0, length, charsetForName);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return null;
            }
        }

        @Nullable
        public final byte[] compressForZlib(@NotNull String stringToCompress) {
            Intrinsics.checkNotNullParameter(stringToCompress, "stringToCompress");
            try {
                Charset charsetForName = Charset.forName(C.UTF8_NAME);
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                byte[] bytes = stringToCompress.getBytes(charsetForName);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return compressForZlib(bytes);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    private ZipHelper() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String decompressForGzip(@NotNull byte[] bArr) {
        return INSTANCE.decompressForGzip(bArr);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String decompressToStringForZlib(@NotNull byte[] bArr) {
        return INSTANCE.decompressToStringForZlib(bArr);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String decompressForGzip(@NotNull byte[] bArr, @Nullable String str) {
        return INSTANCE.decompressForGzip(bArr, str);
    }

    @JvmStatic
    @JvmOverloads
    @Nullable
    public static final String decompressToStringForZlib(@NotNull byte[] bArr, @NotNull String str) {
        return INSTANCE.decompressToStringForZlib(bArr, str);
    }
}
