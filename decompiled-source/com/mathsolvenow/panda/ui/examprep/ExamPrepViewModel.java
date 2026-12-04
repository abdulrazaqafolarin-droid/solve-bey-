package com.mathsolvenow.panda.ui.examprep;

import android.content.SharedPreferences;
import android.net.Uri;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.app.network.AppBusinessNetwork;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.appweb.AppWebSessionPolicy;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingStore;
import com.mathsolvenow.web.enhance.business.BusinessHttpIdentity;
import com.mathsolvenow.web.enhance.business.BusinessHttpResponse;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u0014\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0006J\u0019\u0010%\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b#\u0010$J\u0015\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020&¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b/\u0010\u0018J\u0018\u00102\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!H\u0080@¢\u0006\u0004\b0\u00101J\u0018\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\fH\u0086@¢\u0006\u0004\b5\u00106J \u0010:\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00108\u001a\u000207H\u0082@¢\u0006\u0004\b:\u0010;R\u0017\u0010<\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR#\u0010I\u001a\n D*\u0004\u0018\u00010C0C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "validSession", "()Z", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlin/Function0;", "current", "Lkotlin/Function1;", "", "", "send", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;", "materials", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRequests;", "requests$Solvely_v3_0_6_11_27_00_41_release", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/mathsolvenow/panda/ui/examprep/ExamPrepMaterials;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRequests;", "requests", "", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepCourse;", "catalog", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/Request;", "request", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;", "response", "afterHttp$Solvely_v3_0_6_11_27_00_41_release", "(Lokhttp3/Request;Lcom/mathsolvenow/web/enhance/business/BusinessHttpResponse;)Z", "afterHttp", "insightDismissed", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;", "action", "preferenceAction$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;)Ljava/lang/String;", "preferenceAction", "Lcom/google/gson/JsonObject;", "payload", "reportEvent", "(Lcom/google/gson/JsonObject;)V", "isStudyToolFree$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;)Z", "isStudyToolFree", "environment", "()Lcom/google/gson/JsonObject;", "hasAccess", "allows$Solvely_v3_0_6_11_27_00_41_release", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepHostPolicy$Action;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "allows", "html", "Ljava/io/File;", "exportPdf", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "e", "(Lokhttp3/Request;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "Ljava/lang/String;", "getUid", "()Ljava/lang/String;", "Lokhttp3/OkHttpClient;", "client", "Lokhttp3/OkHttpClient;", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "preferences$delegate", "Lkotlin/Lazy;", "f", "()Landroid/content/SharedPreferences;", "preferences", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,205:1\n1#2:206\n774#3:207\n865#3,2:208\n1193#3,2:210\n1267#3,4:212\n426#4,11:216\n*S KotlinDebug\n*F\n+ 1 ExamPrepViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel\n*L\n122#1:207\n122#1:208,2\n122#1:210,2\n122#1:212,4\n181#1:216,11\n*E\n"})
public final class ExamPrepViewModel extends BaseViewModel {

    @NotNull
    private final OkHttpClient client;

    /* JADX INFO: renamed from: preferences$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy preferences;

    @NotNull
    private final String uid;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$catalog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel", f = "ExamPrepViewModel.kt", i = {0, 0, 0}, l = {52}, m = "catalog", n = {"this", "stage", "host"}, s = {"L$0", "L$1", "L$2"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExamPrepViewModel.this.catalog(this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$exportPdf$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel", f = "ExamPrepViewModel.kt", i = {0, 1}, l = {163, 170, 173}, m = "exportPdf", n = {"this", "this"}, s = {"L$0", "L$0"})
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
            return ExamPrepViewModel.this.exportPdf(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$exportPdf$3, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$exportPdf$3", f = "ExamPrepViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nExamPrepViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel$exportPdf$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1#2:206\n3829#3:207\n4344#3,2:208\n1869#4,2:210\n*S KotlinDebug\n*F\n+ 1 ExamPrepViewModel.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepViewModel$exportPdf$3\n*L\n176#1:207\n176#1:208,2\n176#1:210,2\n*E\n"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
        final /* synthetic */ byte[] $bytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(byte[] bArr, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$bytes = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$bytes, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            File file = new File(KtxKt.getAppContext().getCacheDir(), "ep_exports");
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
            File fileCreateTempFile = File.createTempFile("Exam-", ".pdf", file);
            byte[] bArr = this.$bytes;
            Intrinsics.checkNotNull(fileCreateTempFile);
            FilesKt.writeBytes(fileCreateTempFile, bArr);
            return fileCreateTempFile;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$hasAccess$2, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Boolean> {
        public AnonymousClass2(Object obj) {
            super(0, obj, ExamPrepViewModel.class, "validSession", "validSession()Z", 0);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((ExamPrepViewModel) ((CallableReference) this).receiver).validSession());
        }
    }

    public ExamPrepViewModel() {
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        this.uid = strCurrentUid == null ? "" : strCurrentUid;
        this.client = AppBusinessNetwork.INSTANCE.getClient();
        this.preferences = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.examprep.o0
            public final Object invoke() {
                return ExamPrepViewModel.i(this.a);
            }
        });
    }

    public static final String g(ExamPrepViewModel examPrepViewModel, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return examPrepViewModel.f().getString(str, null);
    }

    public static final Unit h(ExamPrepViewModel examPrepViewModel, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        if (examPrepViewModel.f().edit().putString(str, str2).commit()) {
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final SharedPreferences i(ExamPrepViewModel examPrepViewModel) throws NoSuchAlgorithmException {
        return KtxKt.getAppContext().getSharedPreferences("ep_preferences_" + AppWebSessionPolicy.INSTANCE.accountKey(examPrepViewModel.uid), 0);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    public final boolean afterHttp$Solvely_v3_0_6_11_27_00_41_release(@NotNull Request request, @NotNull BusinessHttpResponse response) {
        int status;
        boolean z;
        Object obj;
        Integer numValueOf;
        Object obj2;
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        if (!validSession() || 200 > (status = response.getStatus()) || status >= 300) {
            return false;
        }
        HttpUrl.Companion companion = HttpUrl.Companion;
        AppUrlConfig appUrlConfig = AppUrlConfig.INSTANCE;
        HttpUrl httpUrl = companion.get(StringsKt.trimEnd(appUrlConfig.getPURCHASE_INFO_API_URL(), new char[]{'/'}) + "/solveNowServer");
        if (Intrinsics.areEqual(request.url().scheme(), httpUrl.scheme()) && Intrinsics.areEqual(request.url().host(), httpUrl.host()) && request.url().port() == httpUrl.port()) {
            if (StringsKt.startsWith$default(request.url().encodedPath(), httpUrl.encodedPath() + "/", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        HttpUrl httpUrl2 = companion.get(appUrlConfig.getFLASHCARDS_API_URL());
        boolean z2 = Intrinsics.areEqual(request.url().scheme(), httpUrl2.scheme()) && Intrinsics.areEqual(request.url().host(), httpUrl2.host()) && request.url().port() == httpUrl2.port();
        if (!z && !z2) {
            return false;
        }
        try {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(JsonParser.parseString(response.getBody()).getAsJsonObject());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        JsonObject jsonObject = (JsonObject) obj;
        if (!StringsKt.isBlank(response.getBody()) && jsonObject == null) {
            return false;
        }
        if (jsonObject == null) {
            numValueOf = null;
            obj2 = Result.constructor-impl(numValueOf);
        } else {
            try {
                JsonElement jsonElement2 = jsonObject.get(z ? "statusCode" : "code");
                if (jsonElement2 != null) {
                    numValueOf = Integer.valueOf(jsonElement2.getAsInt());
                } else {
                    numValueOf = null;
                }
                obj2 = Result.constructor-impl(numValueOf);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        Integer num = (Integer) obj2;
        if (num != null && (!z ? num.intValue() == 0 : new IntRange(CrashConfig.DEFAULT_MAX_NO_OF_LINES, 299).contains(num.intValue()))) {
            return false;
        }
        String strEncodedPath = request.url().encodedPath();
        if (z) {
            strEncodedPath = StringsKt.removePrefix(strEncodedPath, httpUrl.encodedPath());
        }
        if (z && Intrinsics.areEqual(request.method(), "POST") && Intrinsics.areEqual(strEncodedPath, "/ep/outline/generate") && jsonObject != null && (jsonElement = jsonObject.get(DataSchemeDataSource.SCHEME_DATA)) != null && !jsonElement.isJsonNull()) {
            OnboardingStore.INSTANCE.consumePlan(this.uid);
        }
        if (!SetsKt.setOf(new String[]{"GET", "HEAD", "OPTIONS"}).contains(request.method())) {
            if (z && StringsKt.startsWith$default(strEncodedPath, "/ep/", false, 2, (Object) null)) {
                return true;
            }
            if (z2 && StringsKt.startsWith$default(strEncodedPath, "/v1/exam-predictions/pub/", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    @Nullable
    public final Object allows$Solvely_v3_0_6_11_27_00_41_release(@NotNull ExamPrepHostPolicy.Action action, @NotNull Continuation<? super Boolean> continuation) {
        boolean zContains = SetsKt.setOf(new String[]{"getStudyToolAccess", "requestStudyToolAccess"}).contains(action.getType());
        String queryParameter = Uri.parse(action.getPage()).getQueryParameter("packageId");
        boolean zIsStudyToolFree$Solvely_v3_0_6_11_27_00_41_release = false;
        boolean z = (queryParameter != null ? StringsKt.toLongOrNull(queryParameter) : null) != null;
        if (zContains) {
            zIsStudyToolFree$Solvely_v3_0_6_11_27_00_41_release = isStudyToolFree$Solvely_v3_0_6_11_27_00_41_release(action);
        } else if (z) {
            if (Intrinsics.areEqual(action.getType(), "requestMockExamAccess")) {
                JsonElement jsonElement = action.getPayload().get("action");
                if (Intrinsics.areEqual(jsonElement != null ? jsonElement.getAsString() : null, "practice_weak_topics")) {
                    zIsStudyToolFree$Solvely_v3_0_6_11_27_00_41_release = true;
                }
            } else {
                zIsStudyToolFree$Solvely_v3_0_6_11_27_00_41_release = true;
            }
        }
        return !zIsStudyToolFree$Solvely_v3_0_6_11_27_00_41_release ? hasAccess(continuation) : Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0091 A[Catch: Exception -> 0x0035, CancellationException -> 0x0038, TryCatch #1 {CancellationException -> 0x0038, blocks: (B:12:0x0031, B:25:0x007f, B:27:0x0091, B:29:0x00a1, B:30:0x00a8, B:21:0x0058), top: B:46:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a1 A[Catch: Exception -> 0x0035, CancellationException -> 0x0038, TryCatch #1 {CancellationException -> 0x0038, blocks: (B:12:0x0031, B:25:0x007f, B:27:0x0091, B:29:0x00a1, B:30:0x00a8, B:21:0x0058), top: B:46:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object catalog(@NotNull Continuation<? super List<ExamPrepCourse>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str;
        String str2;
        Exception e;
        ExamPrepViewModel examPrepViewModel;
        ExamPrepOperations.Failure failure;
        String simpleName;
        String str3;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) anonymousClass1.L$2;
                str = (String) anonymousClass1.L$1;
                examPrepViewModel = (ExamPrepViewModel) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    str3 = new String((byte[]) obj, Charsets.UTF_8);
                    if (examPrepViewModel.validSession()) {
                        return ExamPrepCourse.INSTANCE.parse(ExamPrepOperations.INSTANCE.unwrap(str3, false, false));
                    }
                    throw new IllegalStateException("Check failed.");
                } catch (Exception e2) {
                    e = e2;
                    if (e instanceof ExamPrepOperations.Failure) {
                        failure = (ExamPrepOperations.Failure) e;
                    } else {
                        failure = null;
                    }
                    if (failure != null) {
                        simpleName = e.getClass().getSimpleName();
                    } else {
                        simpleName = e.getClass().getSimpleName();
                    }
                    LogUtils.INSTANCE.debugInfo("ExamPrepCatalog", "failed stage=" + str + " host=" + str2 + " code=" + simpleName);
                    throw e;
                }
            }
            ResultKt.throwOnFailure(obj);
            str = "context";
            String strHost = HttpUrl.Companion.get(AppUrlConfig.INSTANCE.getPURCHASE_INFO_API_URL()).host();
            try {
                Request requestBuildExamPrepCatalogRequest = ExamPrepCatalogRequestKt.buildExamPrepCatalogRequest(environment());
                strHost = requestBuildExamPrepCatalogRequest.url().host();
                str = "http";
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = "http";
                anonymousClass1.L$2 = strHost;
                anonymousClass1.label = 1;
                Object objE = e(requestBuildExamPrepCatalogRequest, 4000000L, anonymousClass1);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objE;
                examPrepViewModel = this;
                str3 = new String((byte[]) obj, Charsets.UTF_8);
                if (examPrepViewModel.validSession()) {
                    return ExamPrepCourse.INSTANCE.parse(ExamPrepOperations.INSTANCE.unwrap(str3, false, false));
                }
                throw new IllegalStateException("Check failed.");
            } catch (Exception e3) {
                str2 = strHost;
                e = e3;
                if (e instanceof ExamPrepOperations.Failure) {
                    failure = (ExamPrepOperations.Failure) e;
                } else {
                    failure = null;
                }
                if (failure != null || (simpleName = failure.getCode()) == null) {
                    simpleName = e.getClass().getSimpleName();
                }
                LogUtils.INSTANCE.debugInfo("ExamPrepCatalog", "failed stage=" + str + " host=" + str2 + " code=" + simpleName);
                throw e;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    public final Object e(Request request, final long j, Continuation<? super byte[]> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final Call callNewCall = this.client.newCall(request.newBuilder().tag(BusinessHttpIdentity.class, new BusinessHttpIdentity(getUid(), new ExamPrepViewModel$execute$2$call$1(this))).build());
        callNewCall.timeout().timeout(60L, TimeUnit.SECONDS);
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$execute$2$1
            public final void a(Throwable th) {
                callNewCall.cancel();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return Unit.INSTANCE;
            }
        });
        FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.examprep.ExamPrepViewModel$execute$2$2
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                if (cancellableContinuationImpl.isActive()) {
                    CancellableContinuation<byte[]> cancellableContinuation = cancellableContinuationImpl;
                    Result.Companion companion = Result.Companion;
                    cancellableContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                }
            }

            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    long j2 = j;
                    CancellableContinuation<byte[]> cancellableContinuation = cancellableContinuationImpl;
                    try {
                        if (!response.isSuccessful()) {
                            throw new ExamPrepOperations.Failure("HTTP_" + response.code());
                        }
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        BufferedSource bufferedSourceSource = responseBodyBody.source();
                        if (bufferedSourceSource.request(j2 + 1)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        byte[] byteArray = bufferedSourceSource.readByteArray();
                        if (cancellableContinuation.isActive()) {
                            cancellableContinuation.resumeWith(Result.constructor-impl(byteArray));
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(response, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<byte[]> cancellableContinuation2 = cancellableContinuationImpl;
                        Result.Companion companion = Result.Companion;
                        cancellableContinuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                    }
                }
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public final JsonObject environment() {
        JsonObject jsonObject = new JsonObject();
        AppUrlConfig appUrlConfig = AppUrlConfig.INSTANCE;
        jsonObject.addProperty("solvingApiBase", StringsKt.trimEnd(appUrlConfig.getPURCHASE_INFO_API_URL(), new char[]{'/'}) + "/solveNowServer");
        jsonObject.addProperty("courseApiBase", StringsKt.trimEnd(appUrlConfig.getFLASHCARDS_API_URL(), new char[]{'/'}));
        return jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0192  */
    /* JADX WARN: Code duplicated, block: B:60:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Nullable
    public final Object exportPdf(@NotNull String str, @NotNull Continuation<? super File> continuation) {
        AnonymousClass1 anonymousClass1;
        ExamPrepViewModel examPrepViewModel;
        String host;
        JsonObject asJsonObject;
        byte[] bArr;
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
        Object objE = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                examPrepViewModel = (ExamPrepViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objE);
            } else if (i2 == 2) {
                examPrepViewModel = (ExamPrepViewModel) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objE);
                bArr = (byte[]) objE;
                if (Intrinsics.areEqual(new String(CollectionsKt.toByteArray(ArraysKt.take(bArr, 5)), Charsets.US_ASCII), "%PDF-")) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (examPrepViewModel.validSession()) {
                    throw new IllegalStateException("Check failed.");
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(bArr, null);
                anonymousClass1.L$0 = null;
                anonymousClass1.label = 3;
                objE = BuildersKt.withContext(io, anonymousClass3, anonymousClass1);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
            Intrinsics.checkNotNullExpressionValue(objE, "withContext(...)");
            return objE;
        }
        ResultKt.throwOnFailure(objE);
        int length = str.length();
        if (1 > length || length >= 1900001) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Request.Builder builderUrl = new Request.Builder().url(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL(), new char[]{'/'}) + "/v1/utility/html2pdf");
        RequestBody.Companion companion = RequestBody.Companion;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("content", str);
        Unit unit = Unit.INSTANCE;
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request requestBuild = builderUrl.post(companion.create(string, MediaType.Companion.get("application/json"))).build();
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        objE = e(requestBuild, 1000000L, anonymousClass1);
        if (objE == coroutine_suspended) {
            return coroutine_suspended;
        }
        examPrepViewModel = this;
        String str2 = new String((byte[]) objE, Charsets.UTF_8);
        if (!examPrepViewModel.validSession()) {
            throw new IllegalStateException("Check failed.");
        }
        JsonObject asJsonObject2 = JsonParser.parseString(str2).getAsJsonObject();
        JsonElement jsonElement = asJsonObject2.get(DataSchemeDataSource.SCHEME_DATA);
        if (jsonElement != null) {
            if (!jsonElement.isJsonObject()) {
                jsonElement = null;
            }
            if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                asJsonObject2 = asJsonObject;
            }
        }
        URI uri = new URI(asJsonObject2.get("url").getAsString());
        if (!Intrinsics.areEqual(uri.getScheme(), "https") || uri.getRawUserInfo() != null || !SetsKt.setOf(new Integer[]{Boxing.boxInt(-1), Boxing.boxInt(443)}).contains(Boxing.boxInt(uri.getPort())) || (host = uri.getHost()) == null || (!StringsKt.endsWith$default(host, ".amazonaws.com", false, 2, (Object) null) && !StringsKt.endsWith$default(host, ".solvely.ai", false, 2, (Object) null) && !StringsKt.endsWith$default(host, ".justsolvely.com", false, 2, (Object) null))) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Request.Builder builder = new Request.Builder();
        String string2 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        Request requestBuild2 = builder.url(string2).build();
        anonymousClass1.L$0 = examPrepViewModel;
        anonymousClass1.label = 2;
        objE = examPrepViewModel.e(requestBuild2, 20000000L, anonymousClass1);
        if (objE == coroutine_suspended) {
            return coroutine_suspended;
        }
        bArr = (byte[]) objE;
        if (Intrinsics.areEqual(new String(CollectionsKt.toByteArray(ArraysKt.take(bArr, 5)), Charsets.US_ASCII), "%PDF-")) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (examPrepViewModel.validSession()) {
            throw new IllegalStateException("Check failed.");
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        AnonymousClass3 anonymousClass4 = new AnonymousClass3(bArr, null);
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 3;
        objE = BuildersKt.withContext(io2, anonymousClass4, anonymousClass1);
        if (objE == coroutine_suspended) {
            return coroutine_suspended;
        }
        Intrinsics.checkNotNullExpressionValue(objE, "withContext(...)");
        return objE;
    }

    public final SharedPreferences f() {
        return (SharedPreferences) this.preferences.getValue();
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    @Nullable
    public final Object hasAccess(@NotNull Continuation<? super Boolean> continuation) {
        return RemotePurchaseInfoManager.INSTANCE.confirmedMembership(this.uid, "exam_prep_access", (4 & 4) != 0 ? false : true, (4 & 8) != 0 ? false : false, new AnonymousClass2(this), continuation);
    }

    public final boolean insightDismissed() {
        return f().getBoolean("insightDismissed", false);
    }

    public final boolean isStudyToolFree$Solvely_v3_0_6_11_27_00_41_release(@NotNull ExamPrepHostPolicy.Action action) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!validSession()) {
            throw new IllegalStateException("Check failed.");
        }
        JsonObject payload = action.getPayload();
        JsonElement jsonElement2 = payload.get("isExamPackage");
        boolean z = true;
        if ((jsonElement2 == null || !jsonElement2.getAsBoolean()) && ((jsonElement = payload.get("packageId")) == null || !(!jsonElement.isJsonNull()))) {
            z = false;
        }
        boolean z2 = z;
        ExamPrepStudyAccess examPrepStudyAccess = new ExamPrepStudyAccess(new Function1() { // from class: com.mathsolvenow.panda.ui.examprep.p0
            public final Object invoke(Object obj) {
                return ExamPrepViewModel.g(this.a, (String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.examprep.q0
            public final Object invoke(Object obj, Object obj2) {
                return ExamPrepViewModel.h(this.a, (String) obj, (String) obj2);
            }
        });
        String asString = payload.get("epId").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        long asLong = payload.get("topicGroupId").getAsLong();
        long asLong2 = payload.get("topicId").getAsLong();
        String asString2 = payload.get("tool").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
        return examPrepStudyAccess.isFree(asString, asLong, asLong2, asString2, z2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final String preferenceAction$Solvely_v3_0_6_11_27_00_41_release(@NotNull ExamPrepHostPolicy.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!validSession()) {
            return null;
        }
        JsonElement jsonElement = action.getPayload().get("id");
        String asString = jsonElement != null ? jsonElement.getAsString() : null;
        if (asString == null) {
            asString = "";
        }
        String type = action.getType();
        switch (type.hashCode()) {
            case -1152951395:
                if (!type.equals("dismissDetailInsight")) {
                    return null;
                }
                f().edit().putBoolean("insightDismissed", true).apply();
                return null;
            case 954829964:
                if (!type.equals("setLastUsedStudyTool")) {
                    return null;
                }
                f().edit().putString("tool_" + asString, action.getPayload().get("tool").getAsString()).apply();
                return null;
            case 1565753368:
                if (!type.equals("getLastUsedStudyTool")) {
                    return null;
                }
                WebkitBridgeScripts webkitBridgeScripts = WebkitBridgeScripts.INSTANCE;
                String id = action.getId();
                if (id == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String string = f().getString("tool_" + asString, null);
                return webkitBridgeScripts.resolverCall("SolvelyEPHost", webkitBridgeScripts.legacy(id, string != null ? new JsonPrimitive(string) : null, null));
            case 1753261116:
                if (!type.equals("getAIConsent")) {
                    return null;
                }
                break;
            case 1897157033:
                if (!type.equals("allowAIConsent")) {
                    return null;
                }
                break;
            default:
                return null;
        }
        IPreferences global = Preferences.INSTANCE.getGlobal();
        if (Intrinsics.areEqual(action.getType(), "allowAIConsent")) {
            global.putBoolean("solvely.ai.providerConsent.v1", true);
        }
        WebkitBridgeScripts webkitBridgeScripts2 = WebkitBridgeScripts.INSTANCE;
        String id2 = action.getId();
        if (id2 != null) {
            return webkitBridgeScripts2.resolverCall("SolvelyEPHost", webkitBridgeScripts2.legacy(id2, new JsonPrimitive(Boolean.valueOf(global.getBoolean("solvely.ai.providerConsent.v1", false))), null));
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void reportEvent(@NotNull JsonObject payload) {
        String asString;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(payload, "payload");
        JsonElement jsonElement = payload.get(RewardPlus.NAME);
        if (jsonElement != null) {
            Set setEmptySet = null;
            if (!jsonElement.isJsonPrimitive()) {
                jsonElement = null;
            }
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null || !new Regex("[A-Za-z][A-Za-z0-9_]{0,39}").matches(asString)) {
                return;
            }
            Set of = SetsKt.setOf(new String[]{"source", "action", "tool_type", "gate_source", "resume_action", "generation_status", "entitlement_type", "is_preview_expanded", "status", "error_code", "content", "experiment_group", "package_id", "plan_id", "ep_id", "outline_id", "mock_exam_id", "topic_id", "topic_group_id"});
            JsonElement jsonElement2 = payload.get("params");
            if (jsonElement2 != null) {
                if (!jsonElement2.isJsonObject()) {
                    jsonElement2 = null;
                }
                if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null) {
                    setEmptySet = asJsonObject.entrySet();
                }
            }
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            ArrayList<Map.Entry> arrayList = new ArrayList();
            for (Object obj : setEmptySet) {
                Map.Entry entry = (Map.Entry) obj;
                if (of.contains(entry.getKey()) && ((JsonElement) entry.getValue()).isJsonPrimitive()) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Map.Entry entry2 : arrayList) {
                Object key = entry2.getKey();
                String asString2 = ((JsonElement) entry2.getValue()).getAsString();
                Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                Pair pair = TuplesKt.to(key, StringsKt.take(asString2, 100));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            FirebaseLogger.INSTANCE.logEvent(asString, linkedHashMap);
        }
    }

    @NotNull
    public final ExamPrepRequests requests$Solvely_v3_0_6_11_27_00_41_release(@NotNull CoroutineScope scope, @NotNull Function0<Boolean> current, @NotNull Function1<? super String, Unit> send, @NotNull ExamPrepMaterials materials) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(send, "send");
        Intrinsics.checkNotNullParameter(materials, "materials");
        OkHttpClient okHttpClient = this.client;
        String asString = environment().get("solvingApiBase").getAsString();
        Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
        return new ExamPrepRequests(scope, okHttpClient, asString, this.uid, current, send, materials);
    }

    public final boolean validSession() {
        return AppWebSessions.INSTANCE.isCurrentUser(this.uid);
    }
}
