package com.unity3d.ads.core.data.datasource;

import com.unity3d.ads.core.data.model.CacheError;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CacheSource;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetFileExtensionFromUrl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.HttpClientProvider;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.network.model.HttpResponseKt;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.ConstantsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import okio.BufferedSink;
import okio.Okio;
import okio.Sink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ5\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidRemoteCacheDataSource;", "Lcom/unity3d/ads/core/data/datasource/CacheDataSource;", "ioDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "createFile", "Lcom/unity3d/ads/core/domain/CreateFile;", "getFileExtensionFromUrl", "Lcom/unity3d/ads/core/domain/GetFileExtensionFromUrl;", "httpClientProvider", "Lcom/unity3d/ads/core/domain/HttpClientProvider;", "(Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/domain/CreateFile;Lcom/unity3d/ads/core/domain/GetFileExtensionFromUrl;Lcom/unity3d/ads/core/domain/HttpClientProvider;)V", "getFile", "Lcom/unity3d/ads/core/data/model/CacheResult;", "cachePath", "Ljava/io/File;", "fileName", "", "url", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidRemoteCacheDataSource implements CacheDataSource {

    @NotNull
    private final CreateFile createFile;

    @NotNull
    private final GetFileExtensionFromUrl getFileExtensionFromUrl;

    @NotNull
    private final HttpClientProvider httpClientProvider;

    @NotNull
    private final CoroutineDispatcher ioDispatcher;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidRemoteCacheDataSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/unity3d/ads/core/data/model/CacheResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AndroidRemoteCacheDataSource$getFile$2", f = "AndroidRemoteCacheDataSource.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {51, 52}, m = "invokeSuspend", n = {"$this$withContext", "file", "etagFile", AdActivity.REQUEST_KEY_EXTRA, "fileSizeBefore", "$this$withContext", "file", "etagFile", "fileSizeBefore"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "J$0"})
    @SourceDebugExtension({"SMAP\nAndroidRemoteCacheDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidRemoteCacheDataSource.kt\ncom/unity3d/ads/core/data/datasource/AndroidRemoteCacheDataSource$getFile$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,153:1\n1#2:154\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CacheResult>, Object> {
        final /* synthetic */ File $cachePath;
        final /* synthetic */ String $fileName;
        final /* synthetic */ Integer $priority;
        final /* synthetic */ String $url;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ AndroidRemoteCacheDataSource this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, AndroidRemoteCacheDataSource androidRemoteCacheDataSource, File file, String str2, Integer num, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = androidRemoteCacheDataSource;
            this.$cachePath = file;
            this.$fileName = str2;
            this.$priority = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.this$0, this.$cachePath, this.$fileName, this.$priority, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:110:0x026f  */
        /* JADX WARN: Code duplicated, block: B:112:0x0279  */
        /* JADX WARN: Code duplicated, block: B:177:0x0230 A[EDGE_INSN: B:177:0x0230->B:81:0x0230 BREAK  A[LOOP:0: B:174:0x0219->B:78:0x0220], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:44:0x017d  */
        /* JADX WARN: Code duplicated, block: B:46:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:52:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:56:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:58:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:66:0x01ee  */
        /* JADX WARN: Code duplicated, block: B:67:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:69:0x01f5  */
        /* JADX WARN: Code duplicated, block: B:71:0x0206  */
        /* JADX WARN: Code duplicated, block: B:78:0x0220 A[Catch: all -> 0x022d, LOOP:0: B:174:0x0219->B:78:0x0220, LOOP_END, TryCatch #6 {all -> 0x022d, blocks: (B:76:0x0219, B:78:0x0220, B:81:0x0230), top: B:174:0x0219, outer: #3 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:44:0x017d, please report this as an issue */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IOException {
            CoroutineScope coroutineScope;
            long length;
            File fileInvoke;
            Object objInvoke;
            File file;
            HttpRequest httpRequest;
            Object objExecute;
            File file2;
            HttpResponse httpResponse;
            List<String> list;
            String strTrim;
            Object body;
            InputStream inputStream;
            Ref.IntRef intRef;
            Object objM282constructorimpl;
            Throwable thM285exceptionOrNullimpl;
            Object objM282constructorimpl2;
            byte[] bArr;
            Sink sinkAppendingSink;
            BufferedSink bufferedSinkBuffer;
            int i;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    length = this.J$0;
                    httpRequest = (HttpRequest) this.L$3;
                    File file3 = (File) this.L$2;
                    file = (File) this.L$1;
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objInvoke = obj;
                    fileInvoke = file3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j = this.J$0;
                    File file4 = (File) this.L$2;
                    File file5 = (File) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    file = file5;
                    objExecute = obj;
                    file2 = file4;
                    length = j;
                }
                httpResponse = (HttpResponse) objExecute;
                if (!HttpResponseKt.isSuccessful(httpResponse)) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Request failed with status code " + httpResponse.getStatusCode()));
                }
                list = httpResponse.getHeaders().get("ETag");
                if (list != null || (str = (String) CollectionsKt.firstOrNull((List) list)) == null || (strTrim = StringsKt.trim(str, new char[]{'\"'})) == null) {
                    strTrim = "";
                }
                if (strTrim.length() <= 0) {
                    strTrim = null;
                }
                if (strTrim != null) {
                    FilesKt.writeText$default(file2, strTrim, null, 2, null);
                }
                if (length > 0 && httpResponse.getStatusCode() == 200) {
                    file.delete();
                    file.createNewFile();
                }
                body = httpResponse.getBody();
                if (body instanceof InputStream) {
                    inputStream = (InputStream) body;
                } else {
                    inputStream = null;
                }
                if (inputStream == null) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Response body is not an InputStream"));
                }
                intRef = new Ref.IntRef();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    try {
                        bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
                        sinkAppendingSink = Okio.appendingSink(file);
                        try {
                            bufferedSinkBuffer = Okio.buffer(sinkAppendingSink);
                            while (true) {
                                try {
                                    i = inputStream.read(bArr);
                                    if (i != -1) {
                                        break;
                                    }
                                    bufferedSinkBuffer.write(bArr, 0, i);
                                    bufferedSinkBuffer.flush();
                                    intRef.element += i;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(bufferedSinkBuffer, th);
                                        throw th2;
                                    }
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(bufferedSinkBuffer, null);
                            CloseableKt.closeFinally(sinkAppendingSink, null);
                            CloseableKt.closeFinally(inputStream, null);
                            objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                CloseableKt.closeFinally(sinkAppendingSink, th3);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            CloseableKt.closeFinally(inputStream, th5);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th7));
                }
                thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                if (thM285exceptionOrNullimpl != null) {
                    return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, thM285exceptionOrNullimpl);
                }
                if (httpResponse.getStatusCode() == 206 ? !(httpResponse.getContentSize() == -1 ? file.length() <= 0 : file.length() != httpResponse.getContentSize()) : file.length() == httpResponse.getContentSize() + length) {
                    File file6 = new File(this.$cachePath, this.$fileName);
                    try {
                        if (file6.exists() && !file6.delete()) {
                            throw new IllegalStateException("Final file exists and could not be deleted before overwriting");
                        }
                        if (!file.renameTo(file6)) {
                            throw new IllegalStateException("Could not rename temporary file to final file");
                        }
                        if (file2.exists() && !file2.delete()) {
                            throw new IllegalStateException("Could not delete Etag file after successful download");
                        }
                        objM282constructorimpl2 = Result.m282constructorimpl(Unit.INSTANCE);
                        Throwable thM285exceptionOrNullimpl2 = Result.m285exceptionOrNullimpl(objM282constructorimpl2);
                        if (thM285exceptionOrNullimpl2 != null) {
                            return new CacheResult.Failure(CacheError.FILE_STATE_WRONG, CacheSource.REMOTE, thM285exceptionOrNullimpl2);
                        }
                        String str2 = this.$url;
                        String str3 = this.$fileName;
                        String strInvoke = this.this$0.getFileExtensionFromUrl.invoke(this.$url);
                        String str4 = strInvoke == null ? "" : strInvoke;
                        long j2 = intRef.element;
                        String protocol = httpResponse.getProtocol();
                        Integer num = this.$priority;
                        return new CacheResult.Success(new CachedFile(str2, str3, file6, str4, j2, protocol, num != null ? num.intValue() : IntCompanionObject.MAX_VALUE), CacheSource.REMOTE);
                    } catch (Throwable th8) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th8));
                    }
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                String str5 = this.$url;
                if (str5 == null || str5.length() == 0) {
                    return new CacheResult.Failure(CacheError.MALFORMED_URL, CacheSource.REMOTE, null, 4, null);
                }
                File fileInvoke2 = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".part");
                if (!fileInvoke2.exists()) {
                    fileInvoke2.createNewFile();
                }
                length = fileInvoke2.length();
                fileInvoke = this.this$0.createFile.invoke(this.$cachePath, this.$fileName + ".etag");
                File file7 = fileInvoke.exists() ? fileInvoke : null;
                String text$default = file7 != null ? FilesKt.readText$default(file7, null, 1, null) : null;
                Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                if (length > 0) {
                    mapCreateMapBuilder.put("Range", CollectionsKt.listOf("bytes=" + length + '-'));
                }
                if (text$default != null) {
                    mapCreateMapBuilder.put("If-Range", CollectionsKt.listOf('\"' + text$default + '\"'));
                }
                Map mapBuild = MapsKt.build(mapCreateMapBuilder);
                Integer num2 = this.$priority;
                HttpRequest httpRequest2 = new HttpRequest(this.$url, null, null, null, mapBuild, null, null, null, null, 0, 0, 0, 0, false, null, null, num2 != null ? num2.intValue() : IntCompanionObject.MAX_VALUE, 65518, null);
                HttpClientProvider httpClientProvider = this.this$0.httpClientProvider;
                this.L$0 = coroutineScope;
                this.L$1 = fileInvoke2;
                this.L$2 = fileInvoke;
                this.L$3 = httpRequest2;
                this.J$0 = length;
                this.label = 1;
                objInvoke = httpClientProvider.invoke(this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                file = fileInvoke2;
                httpRequest = httpRequest2;
            }
            this.L$0 = coroutineScope;
            this.L$1 = file;
            this.L$2 = fileInvoke;
            this.L$3 = null;
            this.J$0 = length;
            this.label = 2;
            objExecute = ((HttpClient) objInvoke).execute(httpRequest, true, this);
            if (objExecute == coroutine_suspended) {
                return coroutine_suspended;
            }
            file2 = fileInvoke;
            httpResponse = (HttpResponse) objExecute;
            if (!HttpResponseKt.isSuccessful(httpResponse)) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Request failed with status code " + httpResponse.getStatusCode()));
            }
            list = httpResponse.getHeaders().get("ETag");
            if (list != null) {
                strTrim = "";
            } else {
                strTrim = "";
            }
            if (strTrim.length() <= 0) {
                strTrim = null;
            }
            if (strTrim != null) {
                FilesKt.writeText$default(file2, strTrim, null, 2, null);
            }
            if (length > 0) {
                file.delete();
                file.createNewFile();
            }
            body = httpResponse.getBody();
            if (body instanceof InputStream) {
                inputStream = (InputStream) body;
            } else {
                inputStream = null;
            }
            if (inputStream == null) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, new Exception("Response body is not an InputStream"));
            }
            intRef = new Ref.IntRef();
            Result.Companion companion4 = Result.INSTANCE;
            bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
            sinkAppendingSink = Okio.appendingSink(file);
            bufferedSinkBuffer = Okio.buffer(sinkAppendingSink);
            while (true) {
                i = inputStream.read(bArr);
                if (i != -1) {
                    break;
                    break;
                }
                bufferedSinkBuffer.write(bArr, 0, i);
                bufferedSinkBuffer.flush();
                intRef.element += i;
                throw th3;
            }
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedSinkBuffer, null);
            CloseableKt.closeFinally(sinkAppendingSink, null);
            CloseableKt.closeFinally(inputStream, null);
            objM282constructorimpl = Result.m282constructorimpl(Unit.INSTANCE);
            thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
            if (thM285exceptionOrNullimpl != null) {
                return new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, thM285exceptionOrNullimpl);
            }
            return httpResponse.getStatusCode() == 206 ? new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, null, 4, null) : new CacheResult.Failure(CacheError.NETWORK_ERROR, CacheSource.REMOTE, null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super CacheResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AndroidRemoteCacheDataSource(@NotNull CoroutineDispatcher ioDispatcher, @NotNull CreateFile createFile, @NotNull GetFileExtensionFromUrl getFileExtensionFromUrl, @NotNull HttpClientProvider httpClientProvider) {
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(createFile, "createFile");
        Intrinsics.checkNotNullParameter(getFileExtensionFromUrl, "getFileExtensionFromUrl");
        Intrinsics.checkNotNullParameter(httpClientProvider, "httpClientProvider");
        this.ioDispatcher = ioDispatcher;
        this.createFile = createFile;
        this.getFileExtensionFromUrl = getFileExtensionFromUrl;
        this.httpClientProvider = httpClientProvider;
    }

    @Override // com.unity3d.ads.core.data.datasource.CacheDataSource
    @Nullable
    public Object getFile(@NotNull File file, @NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull Continuation<? super CacheResult> continuation) {
        return BuildersKt.withContext(this.ioDispatcher, new AnonymousClass2(str2, this, file, str, num, null), continuation);
    }
}
