package com.mathsolvenow.panda.app.util.compress.impl.luban;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.compress.CompressOptions;
import com.mathsolvenow.panda.app.util.compress.ImageCompressor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* JADX INFO: compiled from: LubanImageCompressor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ4\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0010\u0010\rJB\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor;", "Lcom/mathsolvenow/panda/app/util/compress/ImageCompressor;", "<init>", "()V", "Landroid/content/Context;", "context", "", "Landroid/net/Uri;", "uris", "Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "options", "Ljava/io/File;", "compressUris", "(Landroid/content/Context;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "paths", "compressPaths", "compressMixed", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "src", "targetDir", "c", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "file", "uriStr", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/io/File;Ljava/lang/String;)Z", "", "width", "height", "a", "(II)I", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLubanImageCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,386:1\n426#2,11:387\n*S KotlinDebug\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor\n*L\n207#1:387,11\n*E\n"})
public final class LubanImageCompressor implements ImageCompressor {

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressMixed$1, reason: invalid class name */
    /* JADX INFO: compiled from: LubanImageCompressor.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor", f = "LubanImageCompressor.kt", i = {0, 0, 0, 0}, l = {198, 198}, m = "compressMixed", n = {"this", "context", "paths", "options"}, s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class AnonymousClass1 extends ContinuationImpl {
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
            return LubanImageCompressor.this.compressMixed(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressPaths$2, reason: invalid class name */
    /* JADX INFO: compiled from: LubanImageCompressor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressPaths$2", f = "LubanImageCompressor.kt", i = {0}, l = {194}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nLubanImageCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressPaths$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n1617#2,9:387\n1869#2:396\n1870#2:398\n1626#2:399\n1563#2:400\n1634#2,3:401\n1563#2:404\n1634#2,3:405\n1#3:397\n*S KotlinDebug\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressPaths$2\n*L\n136#1:387,9\n136#1:396\n136#1:398\n136#1:399\n179#1:400\n179#1:401,3\n194#1:404\n194#1:405,3\n136#1:397\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends File>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ CompressOptions $options;
        final /* synthetic */ List<String> $paths;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ LubanImageCompressor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(CompressOptions compressOptions, List<String> list, LubanImageCompressor lubanImageCompressor, Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$options = compressOptions;
            this.$paths = list;
            this.this$0 = lubanImageCompressor;
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$options, this.$paths, this.this$0, this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
        /* JADX WARN: Code duplicated, block: B:52:0x01cd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x01ce  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01ce -> B:54:0x01d0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
            java.lang.StackOverflowError
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 475
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends File>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressUris$2, reason: invalid class name */
    /* JADX INFO: compiled from: LubanImageCompressor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$compressUris$2", f = "LubanImageCompressor.kt", i = {0}, l = {123}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nLubanImageCompressor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressUris$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,386:1\n1617#2,9:387\n1869#2:396\n1870#2:398\n1626#2:399\n1563#2:400\n1634#2,3:401\n1563#2:404\n1634#2,3:405\n1#3:397\n*S KotlinDebug\n*F\n+ 1 LubanImageCompressor.kt\ncom/mathsolvenow/panda/app/util/compress/impl/luban/LubanImageCompressor$compressUris$2\n*L\n43#1:387,9\n43#1:396\n43#1:398\n43#1:399\n108#1:400\n108#1:401,3\n123#1:404\n123#1:405,3\n43#1:397\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends File>>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ CompressOptions $options;
        final /* synthetic */ List<Uri> $uris;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ LubanImageCompressor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(CompressOptions compressOptions, List<? extends Uri> list, Context context, LubanImageCompressor lubanImageCompressor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$options = compressOptions;
            this.$uris = list;
            this.$context = context;
            this.this$0 = lubanImageCompressor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$options, this.$uris, this.$context, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:66:0x023a  */
        /* JADX WARN: Code duplicated, block: B:79:0x02a7  */
        /* JADX WARN: Code duplicated, block: B:81:0x02bc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:82:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:92:0x023d A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x02bd -> B:83:0x02bf). Please report as a decompilation issue!!! */
        /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
            java.lang.StackOverflowError
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
            	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 714
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends File>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final int a(int width, int height) {
        int i = 1;
        if (width > 512 || height > 512) {
            int i2 = width / 2;
            int i3 = height / 2;
            while (i2 / i >= 512 && i3 / i >= 512) {
                i *= 2;
            }
        }
        return Math.max(i, 8);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0366  */
    /* JADX WARN: Code duplicated, block: B:105:0x036c A[PHI: r4 r9
  0x036c: PHI (r4v5 boolean) = (r4v4 boolean), (r4v7 boolean) binds: [B:104:0x036a, B:110:0x03b4] A[DONT_GENERATE, DONT_INLINE]
  0x036c: PHI (r9v5 android.graphics.Bitmap) = (r9v4 android.graphics.Bitmap), (r9v7 android.graphics.Bitmap) binds: [B:104:0x036a, B:110:0x03b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:10:0x002a  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x0217  */
    /* JADX WARN: Code duplicated, block: B:98:0x032c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0296: MOVE (r10 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]) (LINE:663), block:B:90:0x0296 */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.mathsolvenow.panda.analytics.FirebaseLogger] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.mathsolvenow.panda.analytics.FirebaseLogger] */
    /* JADX WARN: Type inference failed for: r4v39, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [long] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v23, types: [long] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.mathsolvenow.panda.analytics.FirebaseLogger] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean b(File file, String uriStr) throws Throwable {
        Bitmap bitmapDecodeFile;
        ?? r6;
        boolean z;
        ?? r7;
        String message;
        ?? r8;
        ?? r9;
        String str;
        ?? r10;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = "file_size";
        String str8 = "Image_Validate_Failed";
        ?? CurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                try {
                    try {
                        try {
                            if (!file.exists()) {
                                CurrentTimeMillis = "Image_Validate_Failed";
                                str7 = "file_size";
                                FirebaseLogger.INSTANCE.logEvent(CurrentTimeMillis, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "File not exists or empty"), TuplesKt.to("uri", uriStr), TuplesKt.to("file_exists", Boolean.valueOf(file.exists())), TuplesKt.to(str7, Long.valueOf(file.length()))}));
                                LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "File basic check failed: " + file.getAbsolutePath() + ", exists: " + file.exists() + ", canRead: " + file.canRead() + ", size: " + file.length());
                                return false;
                            }
                            try {
                                try {
                                    if (!file.canRead() || file.length() == 0) {
                                        CurrentTimeMillis = "Image_Validate_Failed";
                                        str7 = "file_size";
                                        try {
                                            FirebaseLogger.INSTANCE.logEvent(CurrentTimeMillis, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "File not exists or empty"), TuplesKt.to("uri", uriStr), TuplesKt.to("file_exists", Boolean.valueOf(file.exists())), TuplesKt.to(str7, Long.valueOf(file.length()))}));
                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "File basic check failed: " + file.getAbsolutePath() + ", exists: " + file.exists() + ", canRead: " + file.canRead() + ", size: " + file.length());
                                            return false;
                                        } catch (OutOfMemoryError unused) {
                                        }
                                    } else {
                                        if (file.length() > 104857600) {
                                            FirebaseLogger.INSTANCE.logEvent("Image_Validate_Failed", MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "File too large"), TuplesKt.to("uri", uriStr), TuplesKt.to("file_size", Long.valueOf(file.length()))}));
                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "File too large: " + file.getAbsolutePath() + ", size: " + file.length());
                                            return false;
                                        }
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                                        int i2 = options.outWidth;
                                        if (i2 <= 0 || (i = options.outHeight) <= 0) {
                                            FirebaseLogger.INSTANCE.logEvent("Image_Validate_Failed", MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "Invalid image dimensions"), TuplesKt.to("uri", uriStr), TuplesKt.to("width", Integer.valueOf(options.outWidth)), TuplesKt.to("height", Integer.valueOf(options.outHeight))}));
                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Invalid image dimensions: " + file.getAbsolutePath() + ", width: " + options.outWidth + ", height: " + options.outHeight);
                                            return false;
                                        }
                                        int iA = a(i2, i);
                                        BitmapFactory.Options options2 = new BitmapFactory.Options();
                                        options2.inJustDecodeBounds = false;
                                        options2.inSampleSize = iA;
                                        try {
                                            options2.inPreferredConfig = Bitmap.Config.RGB_565;
                                            bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options2);
                                            try {
                                                try {
                                                    try {
                                                        if (bitmapDecodeFile == null) {
                                                            FirebaseLogger.INSTANCE.logEvent("Image_Validate_Failed", MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "Decode returned null"), TuplesKt.to("uri", uriStr), TuplesKt.to("file_size", Long.valueOf(file.length())), TuplesKt.to("width", Integer.valueOf(options.outWidth)), TuplesKt.to("height", Integer.valueOf(options.outHeight)), TuplesKt.to("sample_size", Integer.valueOf(iA))}));
                                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Real decode returned null: " + file.getAbsolutePath() + ", sampleSize: " + iA);
                                                            return false;
                                                        }
                                                        try {
                                                            if (bitmapDecodeFile.getWidth() <= 0) {
                                                                str6 = "file_size";
                                                                str2 = "Image_Validate_Failed";
                                                                FirebaseLogger.INSTANCE.logEvent(str2, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "Invalid decoded bitmap"), TuplesKt.to("uri", uriStr), TuplesKt.to("bitmap_width", Integer.valueOf(bitmapDecodeFile.getWidth())), TuplesKt.to("bitmap_height", Integer.valueOf(bitmapDecodeFile.getHeight()))}));
                                                                LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Invalid decoded bitmap: " + file.getAbsolutePath());
                                                                if (!bitmapDecodeFile.isRecycled()) {
                                                                    return false;
                                                                }
                                                                bitmapDecodeFile.recycle();
                                                                return false;
                                                            }
                                                            try {
                                                                if (bitmapDecodeFile.getHeight() <= 0) {
                                                                    str6 = "file_size";
                                                                    try {
                                                                        str2 = "Image_Validate_Failed";
                                                                        try {
                                                                            FirebaseLogger.INSTANCE.logEvent(str2, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "Invalid decoded bitmap"), TuplesKt.to("uri", uriStr), TuplesKt.to("bitmap_width", Integer.valueOf(bitmapDecodeFile.getWidth())), TuplesKt.to("bitmap_height", Integer.valueOf(bitmapDecodeFile.getHeight()))}));
                                                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Invalid decoded bitmap: " + file.getAbsolutePath());
                                                                            if (!bitmapDecodeFile.isRecycled()) {
                                                                                return false;
                                                                            }
                                                                            bitmapDecodeFile.recycle();
                                                                            return false;
                                                                        } catch (Exception e) {
                                                                            e = e;
                                                                            str4 = str2;
                                                                            z = false;
                                                                            r7 = str4;
                                                                            ?? r11 = FirebaseLogger.INSTANCE;
                                                                            Pair pair = TuplesKt.to("error_message", "Exception during validation");
                                                                            Pair pair2 = TuplesKt.to("uri", uriStr);
                                                                            Pair pair3 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                                                            message = e.getMessage();
                                                                            if (message == null) {
                                                                                message = "unknown";
                                                                            }
                                                                            r11.logEvent(r7, MapsKt.mapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("error_detail", message)}));
                                                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Failed to validate image file: " + file.getAbsolutePath() + ", error: " + e);
                                                                            if (bitmapDecodeFile != null) {
                                                                                bitmapDecodeFile.recycle();
                                                                            }
                                                                            return z;
                                                                        } catch (OutOfMemoryError unused2) {
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        e = e2;
                                                                        str2 = "Image_Validate_Failed";
                                                                    } catch (OutOfMemoryError unused3) {
                                                                        str2 = "Image_Validate_Failed";
                                                                    }
                                                                } else {
                                                                    LogUtils logUtils = LogUtils.INSTANCE;
                                                                    String absolutePath = file.getAbsolutePath();
                                                                    long length = file.length();
                                                                    int i3 = options.outWidth;
                                                                    int i4 = options.outHeight;
                                                                    ?? CurrentTimeMillis2 = System.currentTimeMillis() - CurrentTimeMillis;
                                                                    str6 = "file_size";
                                                                    try {
                                                                        StringBuilder sb = new StringBuilder();
                                                                        str5 = "Image_Validate_Failed";
                                                                        try {
                                                                            sb.append("Image validation passed: ");
                                                                            sb.append(absolutePath);
                                                                            sb.append(", size: ");
                                                                            sb.append(length);
                                                                            sb.append(", dimensions: ");
                                                                            sb.append(i3);
                                                                            sb.append("x");
                                                                            sb.append(i4);
                                                                            sb.append(" ,耗时：");
                                                                            sb.append((long) CurrentTimeMillis2);
                                                                            logUtils.debugInfo("LubanImageCompressor", sb.toString());
                                                                            if (!bitmapDecodeFile.isRecycled()) {
                                                                                bitmapDecodeFile.recycle();
                                                                            }
                                                                            return true;
                                                                        } catch (Exception e3) {
                                                                            e = e3;
                                                                            str4 = str5;
                                                                            z = false;
                                                                            r7 = str4;
                                                                            ?? r12 = FirebaseLogger.INSTANCE;
                                                                            Pair pair4 = TuplesKt.to("error_message", "Exception during validation");
                                                                            Pair pair5 = TuplesKt.to("uri", uriStr);
                                                                            Pair pair6 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                                                            message = e.getMessage();
                                                                            if (message == null) {
                                                                                message = "unknown";
                                                                            }
                                                                            r12.logEvent(r7, MapsKt.mapOf(new Pair[]{pair4, pair5, pair6, TuplesKt.to("error_detail", message)}));
                                                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Failed to validate image file: " + file.getAbsolutePath() + ", error: " + e);
                                                                            if (bitmapDecodeFile != null) {
                                                                                bitmapDecodeFile.recycle();
                                                                            }
                                                                            return z;
                                                                        } catch (OutOfMemoryError unused4) {
                                                                            str7 = str6;
                                                                            str3 = str5;
                                                                        }
                                                                    } catch (OutOfMemoryError unused5) {
                                                                        str2 = "Image_Validate_Failed";
                                                                        str7 = str6;
                                                                        str3 = str2;
                                                                    }
                                                                }
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                str5 = "Image_Validate_Failed";
                                                            }
                                                            str7 = str6;
                                                            str3 = str2;
                                                            z = false;
                                                            r8 = str3;
                                                            FirebaseLogger.INSTANCE.logEvent(r8, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "OOM during validation"), TuplesKt.to("uri", uriStr), TuplesKt.to(str7, Long.valueOf(file.length()))}));
                                                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "OOM when validating image file: " + file.getAbsolutePath());
                                                            if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                                                                bitmapDecodeFile.recycle();
                                                            }
                                                        } catch (OutOfMemoryError unused6) {
                                                            str3 = str8;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        bitmapDecodeFile = bitmapDecodeFile;
                                                        if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                                                            bitmapDecodeFile.recycle();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    str2 = "Image_Validate_Failed";
                                                }
                                            } catch (OutOfMemoryError unused7) {
                                            }
                                        } catch (OutOfMemoryError unused8) {
                                            CurrentTimeMillis = "Image_Validate_Failed";
                                            str7 = "file_size";
                                            z = false;
                                            r9 = CurrentTimeMillis;
                                            bitmapDecodeFile = null;
                                            r8 = r9;
                                        }
                                        ?? r13 = FirebaseLogger.INSTANCE;
                                        Pair pair7 = TuplesKt.to("error_message", "Exception during validation");
                                        Pair pair8 = TuplesKt.to("uri", uriStr);
                                        Pair pair9 = TuplesKt.to("error_type", e.getClass().getSimpleName());
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "unknown";
                                        }
                                        r13.logEvent(r7, MapsKt.mapOf(new Pair[]{pair7, pair8, pair9, TuplesKt.to("error_detail", message)}));
                                        LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "Failed to validate image file: " + file.getAbsolutePath() + ", error: " + e);
                                        if (bitmapDecodeFile != null && !bitmapDecodeFile.isRecycled()) {
                                            bitmapDecodeFile.recycle();
                                        }
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    r10 = "Image_Validate_Failed";
                                    z = false;
                                    r6 = r10;
                                    bitmapDecodeFile = null;
                                    r7 = r6;
                                }
                            } catch (OutOfMemoryError unused9) {
                                z = false;
                                r9 = str8;
                                bitmapDecodeFile = null;
                                r8 = r9;
                            }
                            z = false;
                            r9 = CurrentTimeMillis;
                            bitmapDecodeFile = null;
                            r8 = r9;
                            FirebaseLogger.INSTANCE.logEvent(r8, MapsKt.mapOf(new Pair[]{TuplesKt.to("error_message", "OOM during validation"), TuplesKt.to("uri", uriStr), TuplesKt.to(str7, Long.valueOf(file.length()))}));
                            LogUtils.INSTANCE.debugInfo("LubanImageCompressor", "OOM when validating image file: " + file.getAbsolutePath());
                            if (bitmapDecodeFile != null) {
                                bitmapDecodeFile.recycle();
                            }
                        } catch (Exception e7) {
                            e = e7;
                            r10 = CurrentTimeMillis;
                        }
                    } catch (OutOfMemoryError unused10) {
                        str7 = str;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmapDecodeFile = null;
                }
            } catch (Exception e8) {
                e = e8;
                r6 = "Image_Validate_Failed";
                z = false;
            } catch (OutOfMemoryError unused11) {
            }
            return z;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Object c(Context context, final File file, String str, Continuation<? super File> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        try {
            Luban.with(context).load(file).ignoreBy(100).setTargetDir(str).setCompressListener(new OnCompressListener() { // from class: com.mathsolvenow.panda.app.util.compress.impl.luban.LubanImageCompressor$lubanCompress$2$listener$1
                public void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(file));
                    }
                }

                public void onSuccess(File file2) {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<File> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.Companion;
                        if (file2 == null) {
                            file2 = file;
                        }
                        cancellableContinuation.resumeWith(Result.constructor-impl(file2));
                    }
                }

                public void onStart() {
                }
            }).launch();
        } catch (Exception unused) {
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(file));
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.mathsolvenow.panda.app.util.compress.ImageCompressor
    @Nullable
    public Object compressMixed(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull List<String> list2, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        AnonymousClass1 anonymousClass1;
        LubanImageCompressor lubanImageCompressor;
        Collection collection;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objCompressUris = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                compressOptions = (CompressOptions) anonymousClass1.L$3;
                list2 = (List) anonymousClass1.L$2;
                context = (Context) anonymousClass1.L$1;
                lubanImageCompressor = (LubanImageCompressor) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objCompressUris);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (Collection) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objCompressUris);
            }
            return CollectionsKt.plus(collection, (Iterable) objCompressUris);
        }
        ResultKt.throwOnFailure(objCompressUris);
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = context;
        anonymousClass1.L$2 = list2;
        anonymousClass1.L$3 = compressOptions;
        anonymousClass1.label = 1;
        objCompressUris = compressUris(context, list, compressOptions, anonymousClass1);
        if (objCompressUris == coroutine_suspended) {
            return coroutine_suspended;
        }
        lubanImageCompressor = this;
        Collection collection2 = (Collection) objCompressUris;
        anonymousClass1.L$0 = collection2;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        Object objCompressPaths = lubanImageCompressor.compressPaths(context, list2, compressOptions, anonymousClass1);
        if (objCompressPaths == coroutine_suspended) {
            return coroutine_suspended;
        }
        objCompressUris = objCompressPaths;
        collection = collection2;
        return CollectionsKt.plus(collection, (Iterable) objCompressUris);
    }

    @Override // com.mathsolvenow.panda.app.util.compress.ImageCompressor
    @Nullable
    public Object compressPaths(@NotNull Context context, @NotNull List<String> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(compressOptions, list, this, context, null), continuation);
    }

    @Override // com.mathsolvenow.panda.app.util.compress.ImageCompressor
    @Nullable
    public Object compressUris(@NotNull Context context, @NotNull List<? extends Uri> list, @NotNull CompressOptions compressOptions, @NotNull Continuation<? super List<? extends File>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(compressOptions, list, context, this, null), continuation);
    }
}
