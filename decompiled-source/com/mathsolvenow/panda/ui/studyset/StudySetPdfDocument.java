package com.mathsolvenow.panda.ui.studyset;

import android.graphics.Bitmap;
import android.graphics.pdf.PdfRenderer;
import android.os.ParcelFileDescriptor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetPdfDocument.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetPdfDocument;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "", "index", "width", "Landroid/graphics/Bitmap;", "render", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Landroid/graphics/pdf/PdfRenderer;", "a", "Landroid/graphics/pdf/PdfRenderer;", "renderer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getPageCount", "()I", "pageCount", "", "c", "Z", "closed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetPdfDocument implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PdfRenderer renderer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int pageCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetPdfDocument$render$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetPdfDocument.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetPdfDocument$render$2", f = "StudySetPdfDocument.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ int $width;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$index = i;
            this.$width = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StudySetPdfDocument.this.new AnonymousClass2(this.$index, this.$width, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Bitmap bitmapCreateBitmap;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StudySetPdfDocument studySetPdfDocument = StudySetPdfDocument.this;
            int i = this.$index;
            int i2 = this.$width;
            synchronized (studySetPdfDocument) {
                if (studySetPdfDocument.closed) {
                    throw new IllegalStateException("Check failed.");
                }
                PdfRenderer.Page pageOpenPage = studySetPdfDocument.renderer.openPage(i);
                try {
                    int iCoerceIn = RangesKt.coerceIn(i2, 1, 1600);
                    bitmapCreateBitmap = Bitmap.createBitmap(iCoerceIn, (int) RangesKt.coerceIn((((long) iCoerceIn) * ((long) pageOpenPage.getHeight())) / ((long) pageOpenPage.getWidth()), 1L, 2400L), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                    bitmapCreateBitmap.eraseColor(-1);
                    try {
                        pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
                        AutoCloseableKt.closeFinally(pageOpenPage, (Throwable) null);
                    } catch (Exception e) {
                        bitmapCreateBitmap.recycle();
                        throw e;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(pageOpenPage, th);
                        throw th2;
                    }
                }
            }
            return bitmapCreateBitmap;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public StudySetPdfDocument(@NotNull File file) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
        try {
            PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptorOpen);
            this.renderer = pdfRenderer;
            this.pageCount = pdfRenderer.getPageCount();
        } catch (Exception e) {
            parcelFileDescriptorOpen.close();
            throw e;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.closed) {
                    this.closed = true;
                    this.renderer.close();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    @Nullable
    public final Object render(int i, int i2, @NotNull Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(i, i2, null), continuation);
    }
}
