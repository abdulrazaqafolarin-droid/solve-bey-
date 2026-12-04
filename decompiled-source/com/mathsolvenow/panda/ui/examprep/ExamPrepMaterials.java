package com.mathsolvenow.panda.ui.examprep;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepMaterials.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00016B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010$R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "", "Landroid/content/Context;", "context", "", "studySet", "<init>", "(Landroid/content/Context;Z)V", "", "Landroid/net/Uri;", "uris", "Lcom/google/gson/JsonArray;", "register", "([Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "handle", "Ljava/io/File;", "file", "(Ljava/lang/String;)Ljava/io/File;", "Lkotlin/Pair;", "uploadFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/gson/JsonObject;", "payload", "Lokhttp3/RequestBody;", TtmlNode.TAG_BODY, "(Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "release", "(Lcom/google/gson/JsonObject;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "a", "(Ljava/io/File;)Ljava/io/File;", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials$Entry;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "entries", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Object;", "registryLock", "e", "Ljava/io/File;", "directory", "f", "closed", "", "g", "Ljava/util/Map;", "documents", "Entry", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepMaterials.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepMaterials.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1#2:142\n1869#3,2:143\n*S KotlinDebug\n*F\n+ 1 ExamPrepMaterials.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials\n*L\n133#1:143,2\n*E\n"})
public final class ExamPrepMaterials {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean studySet;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, Entry> entries;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object registryLock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final File directory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public volatile boolean closed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> documents;

    /* JADX INFO: compiled from: ExamPrepMaterials.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials$Entry;", "", "Ljava/io/File;", "file", "", RewardPlus.NAME, "mime", "", "image", "<init>", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/File;", "()Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Z", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Entry {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final File file;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String mime;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean image;

        public Entry(@NotNull File file, @NotNull String str, @NotNull String str2, boolean z) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
            Intrinsics.checkNotNullParameter(str2, "mime");
            this.file = file;
            this.name = str;
            this.mime = str2;
            this.image = z;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getImage() {
            return this.image;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getMime() {
            return this.mime;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.file, entry.file) && Intrinsics.areEqual(this.name, entry.name) && Intrinsics.areEqual(this.mime, entry.mime) && this.image == entry.image;
        }

        public int hashCode() {
            return (((((this.file.hashCode() * 31) + this.name.hashCode()) * 31) + this.mime.hashCode()) * 31) + Boolean.hashCode(this.image);
        }

        @NotNull
        public String toString() {
            return "Entry(file=" + this.file + ", name=" + this.name + ", mime=" + this.mime + ", image=" + this.image + ")";
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$body$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepMaterials.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lokhttp3/MultipartBody;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$body$2", f = "ExamPrepMaterials.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MultipartBody>, Object> {
        final /* synthetic */ JsonObject $payload;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(JsonObject jsonObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$payload = jsonObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepMaterials.this.new AnonymousClass2(this.$payload, continuation);
        }

        public final Object invokeSuspend(Object obj) throws ExamPrepOperations.Failure {
            String asString;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ExamPrepMaterials.this.closed) {
                throw new IllegalStateException("Check failed.");
            }
            JsonElement jsonElement = this.$payload.get("handle");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                throw new IllegalArgumentException("Missing handle");
            }
            Entry entry = (Entry) ExamPrepMaterials.this.entries.get(asString);
            if (entry == null) {
                throw new ExamPrepOperations.Failure("HANDLE_EXPIRED");
            }
            File fileA = entry.getImage() ? ExamPrepMaterials.this.a(entry.getFile()) : entry.getFile();
            MultipartBody.Builder builderAddFormDataPart = new MultipartBody.Builder((String) null, 1, (DefaultConstructorMarker) null).setType(MultipartBody.FORM).addFormDataPart("scenario", "exam-files");
            if (entry.getImage()) {
                builderAddFormDataPart.addFormDataPart("isNeedRotate", "false");
                builderAddFormDataPart.addFormDataPart("image", "image.jpeg", RequestBody.Companion.create(fileA, MediaType.Companion.get("image/jpeg")));
            } else {
                builderAddFormDataPart.addFormDataPart("files", entry.getName(), RequestBody.Companion.create(fileA, MediaType.Companion.get(entry.getMime())));
            }
            return builderAddFormDataPart.build();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MultipartBody> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$register$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepMaterials.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonArray;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$register$2", f = "ExamPrepMaterials.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nExamPrepMaterials.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepMaterials.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials$register$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n13472#2:142\n13473#2:146\n375#3:143\n375#3:145\n1#4:144\n1869#5,2:147\n*S KotlinDebug\n*F\n+ 1 ExamPrepMaterials.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials$register$2\n*L\n36#1:142\n36#1:146\n37#1:143\n60#1:145\n76#1:147,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonArray>, Object> {
        final /* synthetic */ Uri[] $uris;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Uri[] uriArr, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uris = uriArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepMaterials.this.new AnonymousClass2(this.$uris, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:141:0x02bb  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r7v15 */
        public final Object invokeSuspend(Object obj) throws Exception {
            int length;
            ExamPrepMaterials examPrepMaterials;
            Iterator it;
            Entry entry;
            File file;
            Ref.LongRef longRef;
            boolean z;
            int i;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (ExamPrepMaterials.this.closed || 1 > (length = this.$uris.length) || length >= 31 || ExamPrepMaterials.this.entries.size() + this.$uris.length > 300) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ArrayList arrayList = new ArrayList();
            try {
                JsonArray jsonArray = new JsonArray();
                Uri[] uriArr = this.$uris;
                ExamPrepMaterials examPrepMaterials2 = ExamPrepMaterials.this;
                int length2 = uriArr.length;
                ?? r7 = 0;
                int i2 = 0;
                while (i2 < length2) {
                    Uri uri = uriArr[i2];
                    JobKt.ensureActive(getContext());
                    if (examPrepMaterials2.closed || !Intrinsics.areEqual(uri.getScheme(), "content")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String type = examPrepMaterials2.context.getContentResolver().getType(uri);
                    if (type == null) {
                        type = "";
                    }
                    String str2 = type;
                    boolean zStartsWith$default = StringsKt.startsWith$default(str2, "image/", (boolean) r7, 2, (Object) null);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = "material";
                    Ref.LongRef longRef2 = new Ref.LongRef();
                    longRef2.element = 31457280L;
                    Cursor cursorQuery = examPrepMaterials2.context.getContentResolver().query(uri, new String[]{"_display_name", "_size"}, null, null, null);
                    if (cursorQuery != 0) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(r7);
                                if (string == null) {
                                    string = "";
                                }
                                String strTake = StringsKt.take(string, 180);
                                if (StringsKt.isBlank(strTake)) {
                                    strTake = "material";
                                }
                                objectRef.element = strTake;
                                if (examPrepMaterials2.studySet) {
                                    Set of = SetsKt.setOf(new String[]{"doc", "docx", "apkg"});
                                    i = 2;
                                    String lowerCase = StringsKt.substringAfterLast$default((String) objectRef.element, '.', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    long j = 1024;
                                    long j2 = (of.contains(lowerCase) ? 10L : 500L) * j * j;
                                    longRef = longRef2;
                                    longRef.element = j2;
                                } else {
                                    longRef = longRef2;
                                    i = 2;
                                }
                                z = zStartsWith$default;
                                if (!z && !cursorQuery.isNull(1) && cursorQuery.getLong(1) > longRef.element) {
                                    throw new ExamPrepOperations.Failure("FILE_TOO_LARGE");
                                }
                                examPrepMaterials = ExamPrepMaterials.this;
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    entry = (Entry) examPrepMaterials.entries.remove((String) it.next());
                                    if (entry == null && (file = entry.getFile()) != null) {
                                        Boxing.boxBoolean(file.delete());
                                    }
                                }
                                throw e;
                            }
                            i2 = i2;
                            longRef = longRef2;
                            z = zStartsWith$default;
                            i = 2;
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(cursorQuery, (Throwable) null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(cursorQuery, th);
                                throw th2;
                            }
                        }
                    } else {
                        i2 = i2;
                        longRef = longRef2;
                        z = zStartsWith$default;
                        i = 2;
                    }
                    if (z) {
                        str = str2;
                    } else {
                        Map map = examPrepMaterials2.documents;
                        String lowerCase2 = StringsKt.substringAfterLast$default((String) objectRef.element, '.', (String) null, i, (Object) null).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        str = (String) map.get(lowerCase2);
                        if (str == null) {
                            throw new ExamPrepOperations.Failure("UNSUPPORTED_TYPE");
                        }
                    }
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    File file2 = new File(examPrepMaterials2.directory, string2);
                    try {
                        InputStream inputStreamOpenInputStream = examPrepMaterials2.context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[32768];
                                long j3 = 0;
                                while (true) {
                                    JobKt.ensureActive(getContext());
                                    if (examPrepMaterials2.closed) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    int i3 = inputStreamOpenInputStream.read(bArr);
                                    if (i3 >= 0) {
                                        JsonArray jsonArray2 = jsonArray;
                                        Uri[] uriArr2 = uriArr;
                                        j3 += (long) i3;
                                        if (j3 > (z ? 524288000L : longRef.element)) {
                                            throw new ExamPrepOperations.Failure("FILE_TOO_LARGE");
                                        }
                                        fileOutputStream.write(bArr, 0, i3);
                                        jsonArray = jsonArray2;
                                        uriArr = uriArr2;
                                    }
                                }
                                JsonArray jsonArray3 = jsonArray;
                                Uri[] uriArr3 = uriArr;
                                if (j3 <= 0) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                Unit unit2 = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                CloseableKt.closeFinally(inputStreamOpenInputStream, (Throwable) null);
                                synchronized (examPrepMaterials2.registryLock) {
                                    if (examPrepMaterials2.closed) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    examPrepMaterials2.entries.put(string2, new Entry(file2, (String) objectRef.element, str, z));
                                    arrayList.add(string2);
                                }
                                JsonObject jsonObject = new JsonObject();
                                jsonObject.addProperty("handle", string2);
                                jsonObject.addProperty(RewardPlus.NAME, (String) objectRef.element);
                                jsonObject.addProperty("mime", str);
                                jsonObject.addProperty("size", Boxing.boxLong(file2.length()));
                                jsonObject.addProperty("image", Boxing.boxBoolean(z));
                                jsonArray3.add(jsonObject);
                                i2++;
                                r7 = 0;
                                jsonArray = jsonArray3;
                                uriArr = uriArr3;
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(fileOutputStream, th3);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                CloseableKt.closeFinally(inputStreamOpenInputStream, th5);
                                throw th6;
                            }
                        }
                    } catch (Exception e) {
                        file2.delete();
                        throw e;
                    }
                }
                return jsonArray;
            } catch (Exception e2) {
                examPrepMaterials = ExamPrepMaterials.this;
                it = arrayList.iterator();
                while (it.hasNext()) {
                    entry = (Entry) examPrepMaterials.entries.remove((String) it.next());
                    if (entry == null) {
                    }
                }
                throw e2;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonArray> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$uploadFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepMaterials.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepMaterials$uploadFile$2", f = "ExamPrepMaterials.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
        final /* synthetic */ String $handle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$handle = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExamPrepMaterials.this.new AnonymousClass2(this.$handle, continuation);
        }

        public final Object invokeSuspend(Object obj) throws ExamPrepOperations.Failure {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Entry entry = (Entry) ExamPrepMaterials.this.entries.get(this.$handle);
            if (entry == null) {
                throw new ExamPrepOperations.Failure("HANDLE_EXPIRED");
            }
            if (ExamPrepMaterials.this.closed) {
                throw new IllegalStateException("Check failed.");
            }
            return entry.getImage() ? TuplesKt.to(ExamPrepMaterials.this.a(entry.getFile()), "image/jpeg") : TuplesKt.to(entry.getFile(), entry.getMime());
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ExamPrepMaterials(@NotNull Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.studySet = z;
        this.entries = new ConcurrentHashMap<>();
        this.registryLock = new Object();
        File file = new File(context.getCacheDir(), "ep_materials/" + UUID.randomUUID());
        file.mkdirs();
        this.directory = file;
        Map<String, String> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("pdf", "application/pdf"), TuplesKt.to("ppt", "application/vnd.ms-powerpoint"), TuplesKt.to("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"), TuplesKt.to("doc", "application/msword"), TuplesKt.to("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"), TuplesKt.to("txt", "text/plain")});
        this.documents = z ? MapsKt.plus(mapMapOf, TuplesKt.to("apkg", "application/octet-stream")) : mapMapOf;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x013b A[Catch: all -> 0x005b, TRY_ENTER, TryCatch #6 {all -> 0x005b, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0029, B:11:0x003c, B:13:0x0040, B:14:0x0047, B:16:0x0056, B:19:0x005e, B:40:0x00fd, B:41:0x0100, B:68:0x013b, B:69:0x013e, B:70:0x0141, B:71:0x0142, B:72:0x0149, B:73:0x014a, B:74:0x0151, B:75:0x0152, B:76:0x0159), top: B:85:0x0001 }] */
    public final synchronized File a(File file) {
        Bitmap bitmap;
        try {
            if (this.closed) {
                throw new IllegalStateException("Check failed.");
            }
            File file2 = new File(this.directory, file.getName() + ".jpg");
            if (file2.exists()) {
                return file2;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getPath(), options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = 1;
            while (true) {
                int iMax = Math.max(options.outWidth, options.outHeight);
                int i = options2.inSampleSize;
                if (iMax / i <= 2048) {
                    break;
                }
                options2.inSampleSize = i * 2;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getPath(), options2);
            if (bitmapDecodeFile == null) {
                throw new ExamPrepOperations.Failure("IMAGE_DECODE_FAILED");
            }
            try {
                ExifInterface exifInterface = new ExifInterface(file.getPath());
                Matrix matrix = new Matrix();
                if (exifInterface.isFlipped()) {
                    matrix.postScale(-1.0f, 1.0f);
                }
                matrix.postRotate(exifInterface.getRotationDegrees());
                float fMin = Math.min(1.0f, 1024.0f / Math.max(bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight()));
                matrix.postScale(fMin, fMin);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, 0, 0, bitmapDecodeFile.getWidth(), bitmapDecodeFile.getHeight(), matrix, true);
                try {
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                    try {
                        Canvas canvas = new Canvas(bitmapCreateBitmap2);
                        canvas.drawColor(-1);
                        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
                        if (this.closed) {
                            throw new IllegalStateException("Check failed.");
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            if (!bitmapCreateBitmap2.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                            bitmapCreateBitmap2.recycle();
                            if (this.closed) {
                                throw new IllegalStateException("Check failed.");
                            }
                            if (bitmapCreateBitmap != bitmapDecodeFile) {
                                bitmapCreateBitmap.recycle();
                            }
                            bitmapDecodeFile.recycle();
                            return file2;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        bitmapCreateBitmap2.recycle();
                        throw th3;
                    }
                } catch (Exception e) {
                    bitmap = bitmapCreateBitmap;
                    e = e;
                    try {
                        file2.delete();
                        throw e;
                    } catch (Throwable th4) {
                        th = th4;
                        if (bitmap != bitmapDecodeFile) {
                            bitmap.recycle();
                        }
                        bitmapDecodeFile.recycle();
                        throw th;
                    }
                } catch (Throwable th5) {
                    bitmap = bitmapCreateBitmap;
                    th = th5;
                    if (bitmap != bitmapDecodeFile) {
                        bitmap.recycle();
                    }
                    bitmapDecodeFile.recycle();
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                bitmap = bitmapDecodeFile;
            } catch (Throwable th6) {
                th = th6;
                bitmap = bitmapDecodeFile;
            }
        } catch (Throwable th7) {
            throw th7;
        }
    }

    @Nullable
    public final Object body(@NotNull JsonObject jsonObject, @NotNull Continuation<? super RequestBody> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(jsonObject, null), continuation);
    }

    public final void close() {
        synchronized (this.registryLock) {
            this.closed = true;
            this.entries.clear();
            Unit unit = Unit.INSTANCE;
        }
        FilesKt.deleteRecursively(this.directory);
    }

    @Nullable
    public final File file(@NotNull String handle) {
        Entry entry;
        Intrinsics.checkNotNullParameter(handle, "handle");
        if (this.closed || (entry = this.entries.get(handle)) == null) {
            return null;
        }
        return entry.getFile();
    }

    @Nullable
    public final Object register(@NotNull Uri[] uriArr, @NotNull Continuation<? super JsonArray> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(uriArr, null), continuation);
    }

    public final void release(@NotNull JsonObject payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        JsonArray asJsonArray = payload.getAsJsonArray("handles");
        if (asJsonArray != null) {
            Iterator it = asJsonArray.iterator();
            while (it.hasNext()) {
                Entry entryRemove = this.entries.remove(((JsonElement) it.next()).getAsString());
                if (entryRemove != null) {
                    entryRemove.getFile().delete();
                    new File(this.directory, entryRemove.getFile().getName() + ".jpg").delete();
                }
            }
        }
    }

    @Nullable
    public final Object uploadFile(@NotNull String str, @NotNull Continuation<? super Pair<? extends File, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    public /* synthetic */ ExamPrepMaterials(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? false : z);
    }
}
