package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.SolveAIModelConfig;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewOnboardingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\bJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J\r\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0018R\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R%\u0010&\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u00160\u00160$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040*0$8\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010)R/\u0010.\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040-0*0$8\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010)R%\u00100\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u000b0\u000b0$8\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010)R%\u00102\u001a\u0010\u0012\f\u0012\n %*\u0004\u0018\u00010\u000b0\u000b0$8\u0006¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b3\u0010)R\u001f\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001040$8\u0006¢\u0006\f\n\u0004\b5\u0010'\u001a\u0004\b6\u0010)R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010#¨\u0006="}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "value", "", "select", "(Ljava/lang/String;)V", RewardPlus.NAME, "id", "", "custom", "selectExam", "(Ljava/lang/String;Ljava/lang/String;Z)V", "selectCalendarDate", MBridgeConstans.DYNAMIC_VIEW_WX_QUERY, "search", "canContinue", "()Z", "next", "back", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "e", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "action", "current", "c", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository;", "repository", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository;", "multiModelEnabled", "Z", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "state", "Landroidx/lifecycle/MutableLiveData;", "getState", "()Landroidx/lifecycle/MutableLiveData;", "", "recommendations", "getRecommendations", "Lkotlin/Pair;", "searchResults", "getSearchResults", "searchFailed", "getSearchFailed", "searching", "getSearching", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel$Destination;", "destination", "getDestination", "Lkotlinx/coroutines/Job;", "advanceJob", "Lkotlinx/coroutines/Job;", "searchJob", "finishing", "Destination", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewOnboardingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewOnboardingViewModel.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1056#2:197\n1#3:198\n*S KotlinDebug\n*F\n+ 1 NewOnboardingViewModel.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel\n*L\n54#1:197\n*E\n"})
public final class NewOnboardingViewModel extends BaseViewModel {

    @Nullable
    private Job advanceJob;

    @NotNull
    private final MutableLiveData<Destination> destination;
    private boolean finishing;
    private final boolean multiModelEnabled;

    @NotNull
    private final MutableLiveData<List<String>> recommendations;

    @NotNull
    private final OnboardingRepository repository = new OnboardingRepository();

    @NotNull
    private final MutableLiveData<Boolean> searchFailed;

    @Nullable
    private Job searchJob;

    @NotNull
    private final MutableLiveData<List<Pair<String, String>>> searchResults;

    @NotNull
    private final MutableLiveData<Boolean> searching;

    @NotNull
    private final MutableLiveData<OnboardingState> state;

    /* JADX INFO: compiled from: NewOnboardingViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0004\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel$Destination;", "", "", "showPaywall", "isUsPrice", "gradeAllowed", "<init>", "(ZZZ)V", "component1", "()Z", "component2", "component3", "copy", "(ZZZ)Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel$Destination;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getShowPaywall", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "getGradeAllowed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Destination {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean showPaywall;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isUsPrice;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean gradeAllowed;

        public Destination(boolean z, boolean z2, boolean z3) {
            this.showPaywall = z;
            this.isUsPrice = z2;
            this.gradeAllowed = z3;
        }

        public static /* synthetic */ Destination copy$default(Destination destination, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = destination.showPaywall;
            }
            if ((i & 2) != 0) {
                z2 = destination.isUsPrice;
            }
            if ((i & 4) != 0) {
                z3 = destination.gradeAllowed;
            }
            return destination.copy(z, z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowPaywall() {
            return this.showPaywall;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsUsPrice() {
            return this.isUsPrice;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getGradeAllowed() {
            return this.gradeAllowed;
        }

        @NotNull
        public final Destination copy(boolean showPaywall, boolean isUsPrice, boolean gradeAllowed) {
            return new Destination(showPaywall, isUsPrice, gradeAllowed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Destination)) {
                return false;
            }
            Destination destination = (Destination) other;
            return this.showPaywall == destination.showPaywall && this.isUsPrice == destination.isUsPrice && this.gradeAllowed == destination.gradeAllowed;
        }

        public final boolean getGradeAllowed() {
            return this.gradeAllowed;
        }

        public final boolean getShowPaywall() {
            return this.showPaywall;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.showPaywall) * 31) + Boolean.hashCode(this.isUsPrice)) * 31) + Boolean.hashCode(this.gradeAllowed);
        }

        public final boolean isUsPrice() {
            return this.isUsPrice;
        }

        @NotNull
        public String toString() {
            return "Destination(showPaywall=" + this.showPaywall + ", isUsPrice=" + this.isUsPrice + ", gradeAllowed=" + this.gradeAllowed + ")";
        }

        public /* synthetic */ Destination(boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3);
        }
    }

    /* JADX INFO: compiled from: NewOnboardingViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            try {
                iArr[OnboardingStep.ROLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingStep.EDUCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OnboardingStep.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OnboardingStep.SUBJECTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OnboardingStep.GOAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OnboardingStep.DATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OnboardingStep.EXAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OnboardingStep.WELCOME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OnboardingStep.EP_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OnboardingStep.SOCIAL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OnboardingStep.SNAP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[OnboardingStep.MODELS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[OnboardingStep.TUTOR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[OnboardingStep.AIO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[OnboardingStep.SUBJECT_VALUE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[OnboardingStep.WRITING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$search$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewOnboardingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$search$1", f = "NewOnboardingViewModel.kt", i = {}, l = {86, 88}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $query;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewOnboardingViewModel.this.new AnonymousClass1(this.$query, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            MutableLiveData<List<Pair<String, String>>> mutableLiveData;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutableLiveData = (MutableLiveData) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        mutableLiveData.setValue(obj);
                        NewOnboardingViewModel.this.getSearching().setValue(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(500L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    NewOnboardingViewModel.this.getSearching().setValue(Boxing.boxBoolean(true));
                    MutableLiveData<List<Pair<String, String>>> searchResults = NewOnboardingViewModel.this.getSearchResults();
                    OnboardingRepository onboardingRepository = NewOnboardingViewModel.this.repository;
                    String str = this.$query;
                    Object value = NewOnboardingViewModel.this.getState().getValue();
                    if (value == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    String language = ((OnboardingState) value).getLanguage();
                    this.L$0 = searchResults;
                    this.label = 2;
                    Object objSearch = onboardingRepository.search(str, language, this);
                    if (objSearch == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableLiveData = searchResults;
                    obj = objSearch;
                    mutableLiveData.setValue(obj);
                    NewOnboardingViewModel.this.getSearching().setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    NewOnboardingViewModel.this.getSearchFailed().setValue(Boxing.boxBoolean(true));
                }
            } catch (Throwable th) {
                NewOnboardingViewModel.this.getSearching().setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$select$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewOnboardingViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$select$1", f = "NewOnboardingViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ OnboardingState $current;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(OnboardingState onboardingState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$current = onboardingState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewOnboardingViewModel.this.new AnonymousClass1(this.$current, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            OnboardingState onboardingState = (OnboardingState) NewOnboardingViewModel.this.getState().getValue();
            if ((onboardingState != null ? onboardingState.getStep() : null) == this.$current.getStep()) {
                NewOnboardingViewModel.this.next();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public NewOnboardingViewModel() throws NoWhenBranchMatchedException {
        boolean zShouldEnableMultiModelForNewSolve = SolveAIModelConfig.INSTANCE.shouldEnableMultiModelForNewSolve();
        this.multiModelEnabled = zShouldEnableMultiModelForNewSolve;
        OnboardingState onboardingStateCopy$default = OnboardingStore.INSTANCE.read();
        if (StringsKt.isBlank(onboardingStateCopy$default.getCountry())) {
            String upperCase = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext()).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            onboardingStateCopy$default = OnboardingState.copy$default(onboardingStateCopy$default, null, upperCase, LanguageUtil.INSTANCE.getLanguage(), null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131065, null);
        }
        this.state = new MutableLiveData<>(onboardingStateCopy$default.restoreStep(zShouldEnableMultiModelForNewSolve));
        this.recommendations = new MutableLiveData<>(CollectionsKt.emptyList());
        this.searchResults = new MutableLiveData<>(CollectionsKt.emptyList());
        Boolean bool = Boolean.FALSE;
        this.searchFailed = new MutableLiveData<>(bool);
        this.searching = new MutableLiveData<>(bool);
        this.destination = new MutableLiveData<>();
        d();
    }

    public static /* synthetic */ void selectExam$default(NewOnboardingViewModel newOnboardingViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        newOnboardingViewModel.selectExam(str, str2, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    public final void b(OnboardingState current) {
        int i;
        this.finishing = true;
        e(OnboardingState.copy$default(current, null, null, null, null, null, null, null, null, null, null, false, null, false, true, true, Intrinsics.areEqual(current.getGoal(), "exam_prep"), null, 73727, null));
        Preferences preferences = Preferences.INSTANCE;
        IPreferences global = preferences.getGlobal();
        Integer role = current.getRole();
        global.putString("KEY_USER_ROLE", String.valueOf((role != null ? role.intValue() : 0) + 1));
        String education = current.getEducation();
        if (education != null) {
            switch (education) {
                case "highSchool":
                    i = 3;
                    break;
                case "middleSchool":
                    i = 2;
                    break;
                case "university":
                    i = 4;
                    break;
                case "elementarySchool":
                    i = 1;
                    break;
                case "communityCollege":
                    i = 4;
                    break;
                default:
                    i = 5;
                    break;
            }
        } else {
            i = 5;
        }
        preferences.getGlobal().putString("KEY_USER_GRADE", String.valueOf(i));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new NewOnboardingViewModel$complete$1(this, null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new NewOnboardingViewModel$complete$2(this, i, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean back() throws NoWhenBranchMatchedException {
        if (this.finishing) {
            return true;
        }
        Job job = this.advanceJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.searchJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Object value = this.state.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        OnboardingState onboardingState = (OnboardingState) value;
        List<OnboardingStep> listFlow = onboardingState.flow(this.multiModelEnabled);
        OnboardingStep onboardingStep = (OnboardingStep) CollectionsKt.getOrNull(listFlow, listFlow.indexOf(onboardingState.getStep()) - 1);
        if (onboardingStep == null) {
            return false;
        }
        e(OnboardingState.copy$default(onboardingState, onboardingStep, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131070, null));
        d();
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(String action, OnboardingState current) throws NoWhenBranchMatchedException {
        String str;
        if (current.getStep() == OnboardingStep.WELCOME) {
            FirebaseLogger.INSTANCE.logEvent(Intrinsics.areEqual(action, "Show") ? "Onboarding_Welcome_Viewed" : "Onboarding_GetStarted_Clicked");
            return;
        }
        if (current.getStep() == OnboardingStep.ROLE && Intrinsics.areEqual(action, "Click")) {
            String str2 = (String) MapsKt.mapOf(new Pair[]{TuplesKt.to(0, "Full_time_student"), TuplesKt.to(1, "Parent"), TuplesKt.to(2, "Educator"), TuplesKt.to(3, "Part_time_learner")}).get(current.getRole());
            FirebaseLogger.INSTANCE.logEvent("Onboarding_Role_Select", MapsKt.mapOf(TuplesKt.to("role", str2 != null ? str2 : "")));
            return;
        }
        if (current.getStep() == OnboardingStep.TUTOR) {
            FirebaseLogger.INSTANCE.logEvent(Intrinsics.areEqual(action, "Show") ? "tutor_onboarding_view" : "tutor_onboarding_continue_click", MapsKt.mapOf(TuplesKt.to("scene", "global_pre_app")));
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[current.getStep().ordinal()]) {
            case 1:
                str = "Onboarding_Role_Page";
                break;
            case 2:
                str = "EducationLevel_Page";
                break;
            case 3:
                str = "Onboarding_Source";
                break;
            case 4:
                str = "Onboarding_Subject";
                break;
            case 5:
                str = "Onboarding_Study_Goal";
                break;
            case 6:
                str = "Onboarding_Exam_Date";
                break;
            case 7:
                str = "Onboarding_Exam_Select";
                break;
            case 8:
                str = "Onboarding_Welcome_Page";
                break;
            case 9:
                str = "Onboarding_ExamPrep_Value_Intro";
                break;
            case 10:
                str = "Onboarding_Social_Proof";
                break;
            case 11:
                str = "Onboarding_Snap_Page";
                break;
            case 12:
                str = "Multi_Model_Page";
                break;
            case 13:
                str = "Onboarding_AITutor";
                break;
            case 14:
                str = "Onboarding_AIO_Page";
                break;
            case 15:
                str = "Onboarding_Value";
                break;
            case 16:
                str = "Onboarding_Writing";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String str3 = str + "_" + action;
        Integer role = current.getRole();
        Pair pair = TuplesKt.to("role", Integer.valueOf(role != null ? role.intValue() : -1));
        String goal = current.getGoal();
        firebaseLogger.logEvent(str3, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("goal", goal != null ? goal : ""), TuplesKt.to("subject", CollectionsKt.joinToString$default(current.getSubjects(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("category", current.category()), TuplesKt.to("entrance", "onboarding")}));
    }

    public final boolean canContinue() {
        OnboardingState onboardingState = (OnboardingState) this.state.getValue();
        if (onboardingState == null) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[onboardingState.getStep().ordinal()]) {
            case 1:
                return onboardingState.getRole() != null;
            case 2:
                return onboardingState.getEducation() != null;
            case 3:
                return onboardingState.getSource() != null;
            case 4:
                return !onboardingState.getSubjects().isEmpty();
            case 5:
                return onboardingState.getGoal() != null;
            case 6:
                String examDate = onboardingState.getExamDate();
                if (examDate == null) {
                    return false;
                }
                String string = LocalDate.now().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return examDate.compareTo(string) > 0;
            case 7:
                return !StringsKt.isBlank(onboardingState.getExamName());
            default:
                return true;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void d() throws NoWhenBranchMatchedException {
        Object value = this.state.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        OnboardingState onboardingState = (OnboardingState) value;
        c("Show", onboardingState);
        if (onboardingState.getStep() == OnboardingStep.EXAM) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new NewOnboardingViewModel$showStep$1(this, onboardingState, null), 3, (Object) null);
        }
    }

    public final void e(OnboardingState next) {
        OnboardingStore.INSTANCE.save(next);
        this.state.setValue(next);
    }

    @NotNull
    public final MutableLiveData<Destination> getDestination() {
        return this.destination;
    }

    @NotNull
    public final MutableLiveData<List<String>> getRecommendations() {
        return this.recommendations;
    }

    @NotNull
    public final MutableLiveData<Boolean> getSearchFailed() {
        return this.searchFailed;
    }

    @NotNull
    public final MutableLiveData<List<Pair<String, String>>> getSearchResults() {
        return this.searchResults;
    }

    @NotNull
    public final MutableLiveData<Boolean> getSearching() {
        return this.searching;
    }

    @NotNull
    public final MutableLiveData<OnboardingState> getState() {
        return this.state;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void next() throws NoWhenBranchMatchedException {
        if (this.finishing || !canContinue()) {
            return;
        }
        Job job = this.advanceJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.searchJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        Object value = this.state.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        OnboardingState onboardingStateCopy$default = (OnboardingState) value;
        c("Click", onboardingStateCopy$default);
        if (onboardingStateCopy$default.getStep() == OnboardingStep.SUBJECTS && Intrinsics.areEqual(onboardingStateCopy$default.getCountry(), "US")) {
            onboardingStateCopy$default = OnboardingState.copy$default(onboardingStateCopy$default, null, null, null, null, null, null, null, "daily_study", null, null, false, null, false, false, false, false, null, 130943, null);
        }
        OnboardingState onboardingState = onboardingStateCopy$default;
        if (onboardingState.getStep() == OnboardingStep.WRITING) {
            b(onboardingState);
            return;
        }
        List<OnboardingStep> listFlow = onboardingState.flow(this.multiModelEnabled);
        OnboardingStep onboardingStep = (OnboardingStep) CollectionsKt.getOrNull(listFlow, listFlow.indexOf(onboardingState.getStep()) + 1);
        if (onboardingStep == null) {
            return;
        }
        e(OnboardingState.copy$default(onboardingState, onboardingStep, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131070, null));
        d();
    }

    public final void search(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, MBridgeConstans.DYNAMIC_VIEW_WX_QUERY);
        Job job = this.searchJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        MutableLiveData<Boolean> mutableLiveData = this.searchFailed;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.searchResults.setValue(CollectionsKt.emptyList());
        this.searching.setValue(bool);
        selectExam$default(this, query, null, true, 2, null);
        if (StringsKt.isBlank(query)) {
            return;
        }
        this.searchJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(query, null), 3, (Object) null);
    }

    public final void select(@NotNull String value) {
        OnboardingState onboardingState;
        OnboardingState onboardingStateCopy$default;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.finishing) {
            return;
        }
        Object value2 = this.state.getValue();
        if (value2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        OnboardingState onboardingState2 = (OnboardingState) value2;
        switch (WhenMappings.$EnumSwitchMapping$0[onboardingState2.getStep().ordinal()]) {
            case 1:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState, null, null, null, Integer.valueOf(Integer.parseInt(value)), null, null, null, null, null, null, false, null, false, false, false, false, null, 131047, null);
                break;
            case 2:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState2, null, null, null, null, value, null, null, null, null, null, false, null, false, false, false, false, null, 131055, null);
                break;
            case 3:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState, null, null, null, null, null, value, null, null, null, null, false, null, false, false, false, false, null, 131039, null);
                break;
            case 4:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState, null, null, null, null, null, null, onboardingState.getSubjects().contains(value) ? CollectionsKt.minus(onboardingState.getSubjects(), value) : CollectionsKt.sortedWith(CollectionsKt.plus(onboardingState.getSubjects(), value), new Comparator() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$select$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Integer.valueOf(CollectionsKt.listOf(new String[]{"math", "business_economics", "medicine_health", "science_engineering", "social_science_humanities", "arts_media", "general_studies"}).indexOf((String) t)), Integer.valueOf(CollectionsKt.listOf(new String[]{"math", "business_economics", "medicine_health", "science_engineering", "social_science_humanities", "arts_media", "general_studies"}).indexOf((String) t2)));
                    }
                }), null, null, null, false, null, false, false, false, false, null, 131007, null);
                break;
            case 5:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState, null, null, null, null, null, null, null, value, "", null, false, null, false, false, false, false, null, 91263, null);
                break;
            case 6:
                onboardingState = onboardingState2;
                onboardingStateCopy$default = OnboardingState.copy$default(onboardingState2, null, null, null, null, null, null, null, null, null, null, false, value, false, false, false, false, null, 124927, null);
                break;
            default:
                return;
        }
        e(onboardingStateCopy$default);
        if (onboardingState.getStep() == OnboardingStep.ROLE || onboardingState.getStep() == OnboardingStep.EDUCATION) {
            Job job = this.advanceJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.advanceJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(onboardingState, null), 3, (Object) null);
        }
    }

    public final void selectCalendarDate(@NotNull String value) {
        Object obj;
        Intrinsics.checkNotNullParameter(value, "value");
        OnboardingState onboardingState = (OnboardingState) this.state.getValue();
        if (onboardingState == null) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(LocalDate.parse(value));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        LocalDate localDate = (LocalDate) obj;
        if (localDate != null && !this.finishing && onboardingState.getStep() == OnboardingStep.DATE && localDate.compareTo((ChronoLocalDate) LocalDate.now()) > 0) {
            e(OnboardingState.copy$default(onboardingState, null, null, null, null, null, null, null, null, null, null, false, localDate.toString(), true, false, false, false, null, 124927, null));
        }
    }

    public final void selectExam(@NotNull String name, @Nullable String id, boolean custom) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Object value = this.state.getValue();
        if (value == null) {
            throw new IllegalStateException("Required value was null.");
        }
        e(OnboardingState.copy$default((OnboardingState) value, null, null, null, null, null, null, null, null, StringsKt.take(name, CrashConfig.DEFAULT_MAX_NO_OF_LINES), (id == null || StringsKt.isBlank(id)) ? null : id, custom, null, false, false, false, false, null, 123135, null));
    }
}
