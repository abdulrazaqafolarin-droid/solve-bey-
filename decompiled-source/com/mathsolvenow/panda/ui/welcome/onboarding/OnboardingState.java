package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.annotation.Keep;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b<\b\u0087\b\u0018\u00002\u00020\u0001BÅ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\fJ\u0006\u00102\u001a\u00020\u0005J\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u00104\u001a\u00020\u0011J\u000e\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u0011J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\fHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0011HÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0011HÆ\u0003J\t\u0010E\u001a\u00020\u0011HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003JÌ\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\u00112\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\bHÖ\u0001J\t\u0010L\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001d¨\u0006M"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "", "step", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;", "country", "", "language", "role", "", "education", "source", "subjects", "", "goal", "examName", "examId", "examCustom", "", "examDate", "examDateCustom", "completed", "pendingUpload", "pendingPlan", "ownerUid", "<init>", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZLjava/lang/String;)V", "getStep", "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;", "getCountry", "()Ljava/lang/String;", "getLanguage", "getRole", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEducation", "getSource", "getSubjects", "()Ljava/util/List;", "getGoal", "getExamName", "getExamId", "getExamCustom", "()Z", "getExamDate", "getExamDateCustom", "getCompleted", "getPendingUpload", "getPendingPlan", "getOwnerUid", "educationOptions", "category", "flow", "multiModelEnabled", "restoreStep", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZLjava/lang/String;)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "equals", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOnboardingState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingState.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n774#2:63\n865#2,2:64\n1740#2,3:66\n1740#2,3:69\n*S KotlinDebug\n*F\n+ 1 OnboardingState.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState\n*L\n37#1:63\n37#1:64,2\n39#1:66,3\n40#1:69,3\n*E\n"})
public final /* data */ class OnboardingState {
    private final boolean completed;

    @NotNull
    private final String country;

    @Nullable
    private final String education;
    private final boolean examCustom;

    @Nullable
    private final String examDate;
    private final boolean examDateCustom;

    @Nullable
    private final String examId;

    @NotNull
    private final String examName;

    @Nullable
    private final String goal;

    @NotNull
    private final String language;

    @Nullable
    private final String ownerUid;
    private final boolean pendingPlan;
    private final boolean pendingUpload;

    @Nullable
    private final Integer role;

    @Nullable
    private final String source;

    @NotNull
    private final OnboardingStep step;

    @NotNull
    private final List<String> subjects;

    public OnboardingState() {
        this(null, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131071, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnboardingState copy$default(OnboardingState onboardingState, OnboardingStep onboardingStep, String str, String str2, Integer num, String str3, String str4, List list, String str5, String str6, String str7, boolean z, String str8, boolean z2, boolean z3, boolean z4, boolean z5, String str9, int i, Object obj) {
        return onboardingState.copy((i & 1) != 0 ? onboardingState.step : onboardingStep, (i & 2) != 0 ? onboardingState.country : str, (i & 4) != 0 ? onboardingState.language : str2, (i & 8) != 0 ? onboardingState.role : num, (i & 16) != 0 ? onboardingState.education : str3, (i & 32) != 0 ? onboardingState.source : str4, (i & 64) != 0 ? onboardingState.subjects : list, (i & 128) != 0 ? onboardingState.goal : str5, (i & 256) != 0 ? onboardingState.examName : str6, (i & 512) != 0 ? onboardingState.examId : str7, (i & 1024) != 0 ? onboardingState.examCustom : z, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? onboardingState.examDate : str8, (i & 4096) != 0 ? onboardingState.examDateCustom : z2, (i & 8192) != 0 ? onboardingState.completed : z3, (i & 16384) != 0 ? onboardingState.pendingUpload : z4, (i & 32768) != 0 ? onboardingState.pendingPlan : z5, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? onboardingState.ownerUid : str9);
    }

    @NotNull
    public final String category() {
        Integer num = this.role;
        if (num != null && num.intValue() == 1) {
            return "general";
        }
        List<String> list = this.subjects;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual((String) obj, "math")) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!Intrinsics.areEqual((String) it.next(), "business_economics")) {
                    }
                }
            }
            return "business";
        }
        if (arrayList.isEmpty()) {
            return "general";
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual((String) it2.next(), "medicine_health")) {
                    return "general";
                }
            }
        }
        return "medicine";
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OnboardingStep getStep() {
        return this.step;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getExamId() {
        return this.examId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getExamCustom() {
        return this.examCustom;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getExamDate() {
        return this.examDate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getExamDateCustom() {
        return this.examDateCustom;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getCompleted() {
        return this.completed;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getPendingUpload() {
        return this.pendingUpload;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getPendingPlan() {
        return this.pendingPlan;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOwnerUid() {
        return this.ownerUid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getRole() {
        return this.role;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEducation() {
        return this.education;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final List<String> component7() {
        return this.subjects;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExamName() {
        return this.examName;
    }

    @NotNull
    public final OnboardingState copy(@NotNull OnboardingStep step, @NotNull String country, @NotNull String language, @Nullable Integer role, @Nullable String education, @Nullable String source, @NotNull List<String> subjects, @Nullable String goal, @NotNull String examName, @Nullable String examId, boolean examCustom, @Nullable String examDate, boolean examDateCustom, boolean completed, boolean pendingUpload, boolean pendingPlan, @Nullable String ownerUid) {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(subjects, "subjects");
        Intrinsics.checkNotNullParameter(examName, "examName");
        return new OnboardingState(step, country, language, role, education, source, subjects, goal, examName, examId, examCustom, examDate, examDateCustom, completed, pendingUpload, pendingPlan, ownerUid);
    }

    @NotNull
    public final List<String> educationOptions() {
        List listListOf = CollectionsKt.listOf(new String[]{"university", "communityCollege", "highSchool", "middleSchool"});
        Integer num = this.role;
        return CollectionsKt.plus(CollectionsKt.plus(listListOf, (num != null && num.intValue() == 1) ? CollectionsKt.listOf("elementarySchool") : CollectionsKt.emptyList()), "others");
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingState)) {
            return false;
        }
        OnboardingState onboardingState = (OnboardingState) other;
        return this.step == onboardingState.step && Intrinsics.areEqual(this.country, onboardingState.country) && Intrinsics.areEqual(this.language, onboardingState.language) && Intrinsics.areEqual(this.role, onboardingState.role) && Intrinsics.areEqual(this.education, onboardingState.education) && Intrinsics.areEqual(this.source, onboardingState.source) && Intrinsics.areEqual(this.subjects, onboardingState.subjects) && Intrinsics.areEqual(this.goal, onboardingState.goal) && Intrinsics.areEqual(this.examName, onboardingState.examName) && Intrinsics.areEqual(this.examId, onboardingState.examId) && this.examCustom == onboardingState.examCustom && Intrinsics.areEqual(this.examDate, onboardingState.examDate) && this.examDateCustom == onboardingState.examDateCustom && this.completed == onboardingState.completed && this.pendingUpload == onboardingState.pendingUpload && this.pendingPlan == onboardingState.pendingPlan && Intrinsics.areEqual(this.ownerUid, onboardingState.ownerUid);
    }

    @NotNull
    public final List<OnboardingStep> flow(boolean multiModelEnabled) {
        List listListOf = CollectionsKt.listOf(new OnboardingStep[]{OnboardingStep.WELCOME, OnboardingStep.ROLE, OnboardingStep.EDUCATION, OnboardingStep.SOURCE, OnboardingStep.SUBJECTS});
        List listEmptyList = Intrinsics.areEqual(this.country, "US") ? CollectionsKt.emptyList() : CollectionsKt.listOf(OnboardingStep.GOAL);
        boolean z = Intrinsics.areEqual(this.goal, "exam_prep") && !Intrinsics.areEqual(this.country, "US");
        return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(listListOf, listEmptyList), z ? CollectionsKt.listOf(new OnboardingStep[]{OnboardingStep.EXAM, OnboardingStep.DATE, OnboardingStep.EP_VALUE}) : CollectionsKt.emptyList()), CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.listOf(new OnboardingStep[]{OnboardingStep.SOCIAL, OnboardingStep.SNAP}), multiModelEnabled ? CollectionsKt.listOf(OnboardingStep.MODELS) : CollectionsKt.emptyList()), CollectionsKt.listOf(OnboardingStep.TUTOR))), z ? CollectionsKt.emptyList() : CollectionsKt.listOf(new OnboardingStep[]{OnboardingStep.AIO, OnboardingStep.EP_VALUE})), CollectionsKt.listOf(new OnboardingStep[]{OnboardingStep.SUBJECT_VALUE, OnboardingStep.WRITING}));
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getEducation() {
        return this.education;
    }

    public final boolean getExamCustom() {
        return this.examCustom;
    }

    @Nullable
    public final String getExamDate() {
        return this.examDate;
    }

    public final boolean getExamDateCustom() {
        return this.examDateCustom;
    }

    @Nullable
    public final String getExamId() {
        return this.examId;
    }

    @NotNull
    public final String getExamName() {
        return this.examName;
    }

    @Nullable
    public final String getGoal() {
        return this.goal;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final String getOwnerUid() {
        return this.ownerUid;
    }

    public final boolean getPendingPlan() {
        return this.pendingPlan;
    }

    public final boolean getPendingUpload() {
        return this.pendingUpload;
    }

    @Nullable
    public final Integer getRole() {
        return this.role;
    }

    @Nullable
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final OnboardingStep getStep() {
        return this.step;
    }

    @NotNull
    public final List<String> getSubjects() {
        return this.subjects;
    }

    public int hashCode() {
        int iHashCode = ((((this.step.hashCode() * 31) + this.country.hashCode()) * 31) + this.language.hashCode()) * 31;
        Integer num = this.role;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.education;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.source;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.subjects.hashCode()) * 31;
        String str3 = this.goal;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.examName.hashCode()) * 31;
        String str4 = this.examId;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.examCustom)) * 31;
        String str5 = this.examDate;
        int iHashCode7 = (((((((((iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.examDateCustom)) * 31) + Boolean.hashCode(this.completed)) * 31) + Boolean.hashCode(this.pendingUpload)) * 31) + Boolean.hashCode(this.pendingPlan)) * 31;
        String str6 = this.ownerUid;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public final OnboardingState restoreStep(boolean multiModelEnabled) {
        return (this.step != OnboardingStep.MODELS || multiModelEnabled) ? this : copy$default(this, OnboardingStep.TUTOR, null, null, null, null, null, null, null, null, null, false, null, false, false, false, false, null, 131070, null);
    }

    @NotNull
    public String toString() {
        return "OnboardingState(step=" + this.step + ", country=" + this.country + ", language=" + this.language + ", role=" + this.role + ", education=" + this.education + ", source=" + this.source + ", subjects=" + this.subjects + ", goal=" + this.goal + ", examName=" + this.examName + ", examId=" + this.examId + ", examCustom=" + this.examCustom + ", examDate=" + this.examDate + ", examDateCustom=" + this.examDateCustom + ", completed=" + this.completed + ", pendingUpload=" + this.pendingUpload + ", pendingPlan=" + this.pendingPlan + ", ownerUid=" + this.ownerUid + ")";
    }

    public OnboardingState(@NotNull OnboardingStep onboardingStep, @NotNull String str, @NotNull String str2, @Nullable Integer num, @Nullable String str3, @Nullable String str4, @NotNull List<String> list, @Nullable String str5, @NotNull String str6, @Nullable String str7, boolean z, @Nullable String str8, boolean z2, boolean z3, boolean z4, boolean z5, @Nullable String str9) {
        Intrinsics.checkNotNullParameter(onboardingStep, "step");
        Intrinsics.checkNotNullParameter(str, "country");
        Intrinsics.checkNotNullParameter(str2, "language");
        Intrinsics.checkNotNullParameter(list, "subjects");
        Intrinsics.checkNotNullParameter(str6, "examName");
        this.step = onboardingStep;
        this.country = str;
        this.language = str2;
        this.role = num;
        this.education = str3;
        this.source = str4;
        this.subjects = list;
        this.goal = str5;
        this.examName = str6;
        this.examId = str7;
        this.examCustom = z;
        this.examDate = str8;
        this.examDateCustom = z2;
        this.completed = z3;
        this.pendingUpload = z4;
        this.pendingPlan = z5;
        this.ownerUid = str9;
    }

    public /* synthetic */ OnboardingState(OnboardingStep onboardingStep, String str, String str2, Integer num, String str3, String str4, List list, String str5, String str6, String str7, boolean z, String str8, boolean z2, boolean z3, boolean z4, boolean z5, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? OnboardingStep.WELCOME : onboardingStep, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "en" : str2, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? CollectionsKt.emptyList() : list, (i & 128) != 0 ? null : str5, (i & 256) == 0 ? str6 : "", (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? false : z, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? null : str8, (i & 4096) != 0 ? false : z2, (i & 8192) != 0 ? false : z3, (i & 16384) != 0 ? false : z4, (i & 32768) != 0 ? false : z5, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str9);
    }
}
