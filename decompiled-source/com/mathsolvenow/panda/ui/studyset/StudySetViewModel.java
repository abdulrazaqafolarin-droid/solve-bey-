package com.mathsolvenow.panda.ui.studyset;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.app.network.DoHDnsProvider;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tJ\u0018\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\"\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "uid", "", "getUid", "()Ljava/lang/String;", "validSession", "", "env", "getEnv", "client", "Lokhttp3/OkHttpClient;", "purchasedStudySets", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPurchaseAccess;", BidResponsed.KEY_TOKEN, "forceRefresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bootstrap", "Lcom/google/gson/JsonObject;", "dark", "refreshMembership", "backendOnly", "grantStudySetContent", "", "deckId", "", "canBypassStudySetMembership", "method", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "download", "url", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloaded", "Ljava/io/File;", "fileRef", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
public final class StudySetViewModel extends BaseViewModel {

    @NotNull
    public static final String DOWNLOAD_DIR = "study_set_files";
    private static final long MAX_DOWNLOAD = 52428800;

    @NotNull
    private final OkHttpClient client;

    @NotNull
    private final StudySetPurchaseAccess purchasedStudySets;

    @NotNull
    private final String uid;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetViewModel$download$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetViewModel$download$2", f = "StudySetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nStudySetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetViewModel$download$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1#2:94\n3829#3:95\n4344#3,2:96\n1869#4,2:98\n*S KotlinDebug\n*F\n+ 1 StudySetViewModel.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetViewModel$download$2\n*L\n59#1:95\n59#1:96,2\n59#1:98,2\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $fileName;
        final /* synthetic */ String $url;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StudySetViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, StudySetViewModel studySetViewModel, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fileName = str;
            this.this$0 = studySetViewModel;
            this.$url = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$fileName, this.this$0, this.$url, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x001f  */
        /* JADX WARN: Code duplicated, block: B:69:0x012c  */
        /* JADX WARN: Instruction removed from duplicated block: B:11:0x001f, please report this as an issue */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String str;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str2 = this.$fileName;
            if (str2 == null) {
                str2 = "Solvely-" + System.currentTimeMillis();
            } else {
                if (!StudySetHostPolicy.INSTANCE.safeFileName(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "Solvely-" + System.currentTimeMillis();
                }
            }
            File file = new File(KtxKt.getAppContext().getCacheDir(), StudySetViewModel.DOWNLOAD_DIR);
            file.mkdirs();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    if (System.currentTimeMillis() - file2.lastModified() > 86400000) {
                        arrayList.add(file2);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
            StudySetViewModel studySetViewModel = this.this$0;
            String str3 = this.$url;
            try {
                Result.Companion companion = Result.Companion;
                Response responseExecute = FirebasePerfOkHttpClient.execute(studySetViewModel.client.newCall(new Request.Builder().url(str3).build()));
                try {
                    if (!responseExecute.isSuccessful()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ResponseBody responseBodyBody = responseExecute.body();
                    if (responseBodyBody == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (responseBodyBody.contentLength() > StudySetViewModel.MAX_DOWNLOAD) {
                        throw new IllegalStateException("Check failed.");
                    }
                    File file3 = new File(file, str2);
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        InputStream inputStreamByteStream = responseBodyBody.byteStream();
                        byte[] bArr = new byte[C.DEFAULT_BUFFER_SEGMENT_SIZE];
                        long j = 0;
                        while (true) {
                            int i = inputStreamByteStream.read(bArr);
                            if (i < 0) {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                                String name = file3.getName();
                                CloseableKt.closeFinally(responseExecute, (Throwable) null);
                                obj2 = Result.constructor-impl(name);
                                break;
                            }
                            j += (long) i;
                            if (j > StudySetViewModel.MAX_DOWNLOAD) {
                                throw new IllegalStateException("Check failed.");
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = null;
                        }
                        str = (String) obj2;
                        if (str == null && this.this$0.validSession()) {
                            return str;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(responseExecute, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th5));
            }
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th5));
            if (Result.isFailure-impl(obj2)) {
                obj2 = null;
            }
            str = (String) obj2;
            return str == null ? null : null;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetViewModel$refreshMembership$2, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass2(Object obj) {
            super(0, obj, StudySetViewModel.class, "validSession", "validSession()Z", 0);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((StudySetViewModel) ((CallableReference) this).receiver).validSession());
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetViewModel$token$1, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetViewModel", f = "StudySetViewModel.kt", i = {0}, l = {37}, m = BidResponsed.KEY_TOKEN, n = {"this"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return StudySetViewModel.this.token(false, this);
        }
    }

    public StudySetViewModel() {
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        this.uid = strCurrentUid == null ? "" : strCurrentUid;
        OkHttpClient.Builder builderCallTimeout = new OkHttpClient.Builder().followRedirects(false).followSslRedirects(false).callTimeout(120L, TimeUnit.SECONDS);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderCallTimeout.dns(dns);
        }
        this.client = builderCallTimeout.build();
        this.purchasedStudySets = new StudySetPurchaseAccess(new StudySetViewModel$purchasedStudySets$1(this));
    }

    public static /* synthetic */ Object refreshMembership$default(StudySetViewModel studySetViewModel, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return studySetViewModel.refreshMembership(z, continuation);
    }

    @NotNull
    public final JsonObject bootstrap(boolean dark) {
        return StudySetHostPolicy.INSTANCE.bootstrap(new StudySetHostPolicy.Bootstrap(BuildConfig.VERSION_NAME, getEnv(), LanguageUtil.INSTANCE.getLanguage(), dark, this.uid, CacheUtil.INSTANCE.isPlusUser()));
    }

    public final boolean canBypassStudySetMembership(@NotNull String method, @NotNull String path) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return this.purchasedStudySets.allows(method, path);
    }

    @Nullable
    public final Object download(@NotNull String str, @Nullable String str2, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str2, this, str, null), continuation);
    }

    @Nullable
    public final File downloaded(@NotNull String fileRef) {
        Intrinsics.checkNotNullParameter(fileRef, "fileRef");
        if (!StudySetHostPolicy.INSTANCE.safeFileName(fileRef)) {
            return null;
        }
        File file = new File(new File(KtxKt.getAppContext().getCacheDir(), DOWNLOAD_DIR), fileRef);
        if (file.isFile()) {
            return file;
        }
        return null;
    }

    @NotNull
    public final String getEnv() {
        return StudySetHostPolicy.INSTANCE.env(AppConstantInfo.INSTANCE.getNetEnvironment());
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final void grantStudySetContent(long deckId) {
        this.purchasedStudySets.grant(deckId);
    }

    @Nullable
    public final Object refreshMembership(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        return RemotePurchaseInfoManager.INSTANCE.confirmedMembership(this.uid, "study_set_paywall_return", (4 & 4) != 0 ? false : false, (4 & 8) != 0 ? false : z, new AnonymousClass2(this), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object token(boolean z, @NotNull Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        StudySetViewModel studySetViewModel;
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
        Object idToken = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(idToken);
            if (!validSession()) {
                return null;
            }
            FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
            String str = this.uid;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            idToken = firebaseIdTokenProvider.getIdToken(str, z, anonymousClass1);
            if (idToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            studySetViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            studySetViewModel = (StudySetViewModel) anonymousClass1.L$0;
            ResultKt.throwOnFailure(idToken);
        }
        IdTokenResult.Success success = idToken instanceof IdTokenResult.Success ? (IdTokenResult.Success) idToken : null;
        if (success == null) {
            return null;
        }
        String token = success.getToken();
        if (studySetViewModel.validSession()) {
            return token;
        }
        return null;
    }

    public final boolean validSession() {
        return AppWebSessions.INSTANCE.isCurrentUser(this.uid);
    }
}
