package com.mathsolvenow.panda.ui.welcome.onboarding;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import com.mathsolvenow.panda.app.network.DoHDnsProvider;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsApiServiceKt;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.ui.main.home.RecentLearning;
import com.mathsolvenow.panda.ui.main.home.RecentLearningRepository;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ2\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f0\u00062\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "state", "", "", "recommendations", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "keyword", "language", "Lkotlin/Pair;", "search", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "", "firstPlanPrefill", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "uploadPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/OkHttpClient;", "a", "Lokhttp3/OkHttpClient;", "client", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1761#3,3:108\n*S KotlinDebug\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository\n*L\n76#1:108,3\n*E\n"})
public final class OnboardingRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient client;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$firstPlanPrefill$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository", f = "OnboardingRepository.kt", i = {0}, l = {74}, m = "firstPlanPrefill", n = {"uid"}, s = {"L$0"})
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
            return OnboardingRepository.this.firstPlanPrefill(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$recommendations$2, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$recommendations$2", f = "OnboardingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nOnboardingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$recommendations$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1563#3:108\n1634#3,3:109\n774#3:112\n865#3,2:113\n295#3:115\n1761#3,3:116\n296#3:119\n295#3,2:120\n1563#3:122\n1634#3,3:123\n*S KotlinDebug\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$recommendations$2\n*L\n39#1:108\n39#1:109,3\n39#1:112\n39#1:113,2\n43#1:115\n43#1:116,3\n43#1:119\n44#1:120,2\n44#1:122\n44#1:123,3\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ OnboardingState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(OnboardingState onboardingState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$state = onboardingState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$state, continuation);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            Object next;
            JsonArray asJsonArray;
            Object next2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("university", "University & college"), TuplesKt.to("communityCollege", "Community college"), TuplesKt.to("highSchool", "High School"), TuplesKt.to("middleSchool", "Middle School"), TuplesKt.to("others", "Others")});
            Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("math", "Math"), TuplesKt.to("business_economics", "Business & Economics"), TuplesKt.to("medicine_health", "Medicine & Health"), TuplesKt.to("science_engineering", "Science & Engineering"), TuplesKt.to("social_science_humanities", "Social Science & Humanities"), TuplesKt.to("arts_media", "Arts & Media"), TuplesKt.to("general_studies", "General Studies")});
            String str = (String) mapMapOf.get(this.$state.getEducation());
            if (str == null) {
                return CollectionsKt.emptyList();
            }
            String str2 = (String) mapMapOf2.get(CollectionsKt.firstOrNull(this.$state.getSubjects()));
            if (str2 == null) {
                return CollectionsKt.emptyList();
            }
            InputStream inputStreamOpen = KtxKt.getAppContext().getAssets().open("onboarding/exam_prep_catalog.json");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                JsonObject asJsonObject = JsonParser.parseReader(bufferedReader).getAsJsonObject();
                List listTake = null;
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("groups");
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray2, 10));
                Iterator it = asJsonArray2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((JsonElement) it.next()).getAsJsonObject());
                }
                OnboardingState onboardingState = this.$state;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    JsonObject jsonObject = (JsonObject) obj2;
                    if (Intrinsics.areEqual(jsonObject.get("country_code").getAsString(), onboardingState.getCountry()) && Intrinsics.areEqual(jsonObject.get("language_code").getAsString(), onboardingState.getLanguage()) && Intrinsics.areEqual(jsonObject.get("grade").getAsString(), str)) {
                        arrayList2.add(obj2);
                    }
                }
                String str3 = this.$state.getSubjects().size() == 2 ? (String) mapMapOf2.get(this.$state.getSubjects().get(1)) : null;
                if (str3 != null) {
                    Iterator it2 = CollectionsKt.listOf(new String[]{str2 + " + " + str3, str3 + " + " + str2}).iterator();
                    loop2: while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        String str4 = (String) next2;
                        if (!arrayList2.isEmpty()) {
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                if (Intrinsics.areEqual(((JsonObject) it3.next()).get("subject").getAsString(), str4)) {
                                    break loop2;
                                }
                            }
                        }
                    }
                    String str5 = (String) next2;
                    if (str5 != null) {
                        str2 = str5;
                    }
                }
                Iterator it4 = arrayList2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!Intrinsics.areEqual(((JsonObject) next).get("subject").getAsString(), str2));
                JsonObject jsonObject2 = (JsonObject) next;
                if (jsonObject2 != null && (asJsonArray = jsonObject2.getAsJsonArray("exams")) != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
                    Iterator it5 = asJsonArray.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(((JsonElement) it5.next()).getAsString());
                    }
                    listTake = CollectionsKt.take(arrayList3, 10);
                }
                return listTake == null ? CollectionsKt.emptyList() : listTake;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$search$2, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$search$2", f = "OnboardingRepository.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {"uid"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nOnboardingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$search$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1#2:107\n1#2:120\n216#3,2:108\n1617#4,9:110\n1869#4:119\n1870#4:121\n1626#4:122\n*S KotlinDebug\n*F\n+ 1 OnboardingRepository.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository$search$2\n*L\n61#1:120\n55#1:108,2\n61#1:110,9\n61#1:119\n61#1:121\n61#1:122\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        final /* synthetic */ String $keyword;
        final /* synthetic */ String $language;
        Object L$0;
        int label;
        final /* synthetic */ OnboardingRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, OnboardingRepository onboardingRepository, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$keyword = str;
            this.$language = str2;
            this.this$0 = onboardingRepository;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$keyword, this.$language, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d9 A[LOOP:0: B:29:0x00d3->B:31:0x00d9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x0109 A[Catch: all -> 0x0114, TRY_ENTER, TryCatch #1 {all -> 0x0114, blocks: (B:33:0x0101, B:36:0x0109, B:38:0x010f, B:44:0x011b, B:46:0x012b, B:48:0x0131, B:50:0x0139, B:54:0x0142, B:56:0x0148, B:57:0x015c, B:59:0x0162, B:61:0x0174, B:63:0x017a, B:69:0x0185, B:71:0x018d, B:76:0x0197, B:80:0x01a0, B:83:0x01a8, B:87:0x01b0, B:88:0x01b5, B:89:0x01b6, B:90:0x01bb, B:91:0x01bc, B:92:0x01c1), top: B:99:0x0101 }] */
        /* JADX WARN: Code duplicated, block: B:38:0x010f A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:33:0x0101, B:36:0x0109, B:38:0x010f, B:44:0x011b, B:46:0x012b, B:48:0x0131, B:50:0x0139, B:54:0x0142, B:56:0x0148, B:57:0x015c, B:59:0x0162, B:61:0x0174, B:63:0x017a, B:69:0x0185, B:71:0x018d, B:76:0x0197, B:80:0x01a0, B:83:0x01a8, B:87:0x01b0, B:88:0x01b5, B:89:0x01b6, B:90:0x01bb, B:91:0x01bc, B:92:0x01c1), top: B:99:0x0101 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0117  */
        /* JADX WARN: Code duplicated, block: B:43:0x011a  */
        /* JADX WARN: Code duplicated, block: B:77:0x019c  */
        /* JADX WARN: Code duplicated, block: B:91:0x01bc A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:33:0x0101, B:36:0x0109, B:38:0x010f, B:44:0x011b, B:46:0x012b, B:48:0x0131, B:50:0x0139, B:54:0x0142, B:56:0x0148, B:57:0x015c, B:59:0x0162, B:61:0x0174, B:63:0x017a, B:69:0x0185, B:71:0x018d, B:76:0x0197, B:80:0x01a0, B:83:0x01a8, B:87:0x01b0, B:88:0x01b5, B:89:0x01b6, B:90:0x01bb, B:91:0x01bc, B:92:0x01c1), top: B:99:0x0101 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:27:0x00a7, please report this as an issue */
        public final Object invokeSuspend(Object obj) {
            String str;
            IdTokenResult.Success success;
            Request.Builder builderUrl;
            Response responseExecute;
            ResponseBody responseBodyBody;
            String strString;
            JsonElement jsonElement;
            Pair pair;
            String asString;
            String asString2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
                    String userId = userInfo != null ? userInfo.getUserId() : null;
                    if (userId == null) {
                        userId = "";
                    }
                    if (StringsKt.isBlank(userId)) {
                        str = userId;
                    } else {
                        FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
                        this.L$0 = userId;
                        this.label = 1;
                        Object idToken$default = FirebaseIdTokenProvider.getIdToken$default(firebaseIdTokenProvider, userId, false, this, 2, null);
                        if (idToken$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = userId;
                        obj = idToken$default;
                    }
                    HttpUrl.Builder builderNewBuilder = HttpUrl.Companion.get(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL(), new char[]{'/'}) + "/v3/exam-predictions/course/search").newBuilder();
                    String lowerCase = this.$keyword.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    builderUrl = new Request.Builder().url(builderNewBuilder.addQueryParameter("keywords", lowerCase).build());
                    if (success != null) {
                        builderUrl.header(FlashcardsHeaders.AUTHORIZATION, "Bearer " + success.getToken());
                    }
                    for (Map.Entry<String, String> entry : FlashcardsHeaders.INSTANCE.common(BuildConfig.VERSION_NAME, this.$language).entrySet()) {
                        builderUrl.header(entry.getKey(), entry.getValue());
                    }
                    responseExecute = FirebasePerfOkHttpClient.execute(this.this$0.client.newCall(builderUrl.build()));
                    if (responseExecute.isSuccessful()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    responseBodyBody = responseExecute.body();
                    if (responseBodyBody != null) {
                        strString = responseBodyBody.string();
                    } else {
                        strString = null;
                    }
                    if (strString == null) {
                        strString = "";
                    }
                    JsonObject asJsonObject = JsonParser.parseString(strString).getAsJsonObject();
                    jsonElement = asJsonObject.get("code");
                    if (jsonElement != null || jsonElement.getAsInt() != 0) {
                        throw new IllegalStateException("Check failed.");
                    }
                    IUserInfoProvider userInfo2 = UserManager.INSTANCE.getUserInfo();
                    String userId2 = userInfo2 != null ? userInfo2.getUserId() : null;
                    if (userId2 == null) {
                        userId2 = "";
                    }
                    if (!Intrinsics.areEqual(userId2, str)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    JsonArray asJsonArray = asJsonObject.getAsJsonArray(DataSchemeDataSource.SCHEME_DATA);
                    Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = asJsonArray.iterator();
                    while (it.hasNext()) {
                        JsonObject asJsonObject2 = ((JsonElement) it.next()).getAsJsonObject();
                        JsonElement jsonElement2 = asJsonObject2.get(RewardPlus.NAME);
                        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
                            pair = null;
                        } else {
                            if (StringsKt.isBlank(asString)) {
                                asString = null;
                            }
                            if (asString == null) {
                                pair = null;
                            } else {
                                JsonElement jsonElement3 = asJsonObject2.get("id");
                                if (jsonElement3 == null) {
                                    asString2 = null;
                                } else {
                                    if (jsonElement3.isJsonNull()) {
                                        jsonElement3 = null;
                                    }
                                    if (jsonElement3 != null) {
                                        asString2 = jsonElement3.getAsString();
                                    } else {
                                        asString2 = null;
                                    }
                                }
                                if (asString2 == null) {
                                    asString2 = "";
                                }
                                pair = TuplesKt.to(asString2, asString);
                            }
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    CloseableKt.closeFinally(responseExecute, (Throwable) null);
                    return arrayList;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (responseExecute.isSuccessful()) {
                    throw new IllegalStateException("Check failed.");
                }
                responseBodyBody = responseExecute.body();
                if (responseBodyBody != null) {
                    strString = responseBodyBody.string();
                } else {
                    strString = null;
                }
                if (strString == null) {
                    strString = "";
                }
                JsonObject asJsonObject3 = JsonParser.parseString(strString).getAsJsonObject();
                jsonElement = asJsonObject3.get("code");
                if (jsonElement != null) {
                }
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
            success = obj instanceof IdTokenResult.Success ? (IdTokenResult.Success) obj : null;
            HttpUrl.Builder builderNewBuilder2 = HttpUrl.Companion.get(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getFLASHCARDS_API_URL(), new char[]{'/'}) + "/v3/exam-predictions/course/search").newBuilder();
            String lowerCase2 = this.$keyword.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            builderUrl = new Request.Builder().url(builderNewBuilder2.addQueryParameter("keywords", lowerCase2).build());
            if (success != null) {
                builderUrl.header(FlashcardsHeaders.AUTHORIZATION, "Bearer " + success.getToken());
            }
            while (r12.hasNext()) {
                builderUrl.header(entry.getKey(), entry.getValue());
            }
            responseExecute = FirebasePerfOkHttpClient.execute(this.this$0.client.newCall(builderUrl.build()));
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Pair<String, String>>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository$uploadPending$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingRepository", f = "OnboardingRepository.kt", i = {0, 0, 0, 1, 1}, l = {86, 93}, m = "uploadPending", n = {"this", "uid", "state", "uid", "state"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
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
            return OnboardingRepository.this.uploadPending(this);
        }
    }

    public OnboardingRepository() {
        OkHttpClient.Builder builderCallTimeout = new OkHttpClient.Builder().cache((Cache) null).callTimeout(12L, TimeUnit.SECONDS);
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderCallTimeout.dns(dns);
        }
        this.client = builderCallTimeout.build();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object firstPlanPrefill(@NotNull String str, @NotNull Continuation<? super Map<String, String>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objLoad = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = true;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objLoad);
            OnboardingState onboardingStateClaim = OnboardingStore.INSTANCE.claim(str);
            if (onboardingStateClaim == null) {
                return MapsKt.emptyMap();
            }
            if (!onboardingStateClaim.getPendingPlan()) {
                return MapsKt.emptyMap();
            }
            RecentLearningRepository recentLearningRepository = new RecentLearningRepository(FlashcardsApiServiceKt.getFlashcardsApiService());
            anonymousClass1.L$0 = str;
            anonymousClass1.label = 1;
            objLoad = recentLearningRepository.load(anonymousClass1);
            if (objLoad == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objLoad);
        }
        List list = (List) objLoad;
        if (!AppWebSessions.INSTANCE.isCurrentUser(str)) {
            return MapsKt.emptyMap();
        }
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                RecentLearning recentLearning = (RecentLearning) it.next();
                if (recentLearning.getOwned() && recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP) {
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            OnboardingStore.INSTANCE.consumePlan(str);
        }
        return OnboardingStore.INSTANCE.prefill(str, z);
    }

    @Nullable
    public final Object recommendations(@NotNull OnboardingState onboardingState, @NotNull Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(onboardingState, null), continuation);
    }

    @Nullable
    public final Object search(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<Pair<String, String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Nullable
    public final Object uploadPending(@NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        OnboardingRepository onboardingRepository;
        OnboardingState onboardingState;
        String str;
        String str2;
        OnboardingState onboardingState2;
        OnboardingStore onboardingStore;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                OnboardingState onboardingState3 = (OnboardingState) anonymousClass1.L$2;
                String str3 = (String) anonymousClass1.L$1;
                OnboardingRepository onboardingRepository2 = (OnboardingRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
                onboardingState = onboardingState3;
                str = str3;
                onboardingRepository = onboardingRepository2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                onboardingState2 = (OnboardingState) anonymousClass1.L$1;
                str2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            if (((Boolean) objWithContext).booleanValue() && AppWebSessions.INSTANCE.isCurrentUser(str2)) {
                onboardingStore = OnboardingStore.INSTANCE;
                if (Intrinsics.areEqual(onboardingStore.read(), onboardingState2)) {
                    onboardingStore.save(OnboardingState.copy$default(onboardingState2, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 114687, null));
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objWithContext);
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        if (strCurrentUid == null) {
            return Unit.INSTANCE;
        }
        OnboardingState onboardingStateClaim = OnboardingStore.INSTANCE.claim(strCurrentUid);
        if (onboardingStateClaim == null) {
            return Unit.INSTANCE;
        }
        if (!onboardingStateClaim.getPendingUpload() || onboardingStateClaim.getEducation() == null || onboardingStateClaim.getRole() == null) {
            return Unit.INSTANCE;
        }
        FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
        anonymousClass1.L$0 = this;
        anonymousClass1.L$1 = strCurrentUid;
        anonymousClass1.L$2 = onboardingStateClaim;
        anonymousClass1.label = 1;
        Object idToken$default = FirebaseIdTokenProvider.getIdToken$default(firebaseIdTokenProvider, strCurrentUid, false, anonymousClass1, 2, null);
        if (idToken$default == coroutine_suspended) {
            return coroutine_suspended;
        }
        onboardingRepository = this;
        onboardingState = onboardingStateClaim;
        str = strCurrentUid;
        objWithContext = idToken$default;
        IdTokenResult.Success success = objWithContext instanceof IdTokenResult.Success ? (IdTokenResult.Success) objWithContext : null;
        if (success == null) {
            return Unit.INSTANCE;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("deviceId", str);
        jsonObject.addProperty("grade", onboardingState.getEducation());
        jsonObject.addProperty("role", onboardingState.getRole());
        if (Intrinsics.areEqual(onboardingState.getGoal(), "exam_prep")) {
            jsonObject.addProperty("educationLevel", onboardingState.getEducation());
            jsonObject.addProperty("subject", CollectionsKt.joinToString$default(onboardingState.getSubjects(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
            jsonObject.addProperty("examName", onboardingState.getExamName());
        }
        CoroutineDispatcher io = Dispatchers.getIO();
        OnboardingRepository$uploadPending$success$1 onboardingRepository$uploadPending$success$1 = new OnboardingRepository$uploadPending$success$1(success, jsonObject, onboardingRepository, str, null);
        anonymousClass1.L$0 = str;
        anonymousClass1.L$1 = onboardingState;
        anonymousClass1.L$2 = null;
        anonymousClass1.label = 2;
        objWithContext = BuildersKt.withContext(io, onboardingRepository$uploadPending$success$1, anonymousClass1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        str2 = str;
        onboardingState2 = onboardingState;
        if (((Boolean) objWithContext).booleanValue()) {
            onboardingStore = OnboardingStore.INSTANCE;
            if (Intrinsics.areEqual(onboardingStore.read(), onboardingState2)) {
                onboardingStore.save(OnboardingState.copy$default(onboardingState2, null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 114687, null));
            }
        }
        return Unit.INSTANCE;
    }
}
