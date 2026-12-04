package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.mathsolvenow.panda.data.model.bean.QuestionStatusFieldMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "", "answerChemistryPic", "Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPic;", "finalAnswer", "Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswer;", "questionsStepStyle", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionsStepStyle;", "animatedIllustration", "Lcom/mathsolvenow/panda/ui/detail/v9/V9AnimatedIllustration;", "videoEntry", "Lcom/mathsolvenow/panda/ui/detail/v9/V9VideoEntry;", QuestionStatusFieldMapper.MODULE_IMAGE_GALLERY, "Lcom/mathsolvenow/panda/ui/detail/v9/V9ImageGallery;", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPic;Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswer;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionsStepStyle;Lcom/mathsolvenow/panda/ui/detail/v9/V9AnimatedIllustration;Lcom/mathsolvenow/panda/ui/detail/v9/V9VideoEntry;Lcom/mathsolvenow/panda/ui/detail/v9/V9ImageGallery;)V", "getAnswerChemistryPic", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPic;", "getFinalAnswer", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswer;", "getQuestionsStepStyle", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionsStepStyle;", "getAnimatedIllustration", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9AnimatedIllustration;", "getVideoEntry", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9VideoEntry;", "getImageGallery", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9ImageGallery;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9SolvingData {

    @SerializedName("animated_illustration")
    @Nullable
    private final V9AnimatedIllustration animatedIllustration;

    @SerializedName("answer_chemistry_pic")
    @Nullable
    private final V9AnswerChemistryPic answerChemistryPic;

    @SerializedName("final_answer")
    @Nullable
    private final V9FinalAnswer finalAnswer;

    @SerializedName("image_gallery")
    @Nullable
    private final V9ImageGallery imageGallery;

    @SerializedName("questions_step_style")
    @Nullable
    private final V9QuestionsStepStyle questionsStepStyle;

    @SerializedName("video_entry")
    @Nullable
    private final V9VideoEntry videoEntry;

    public V9SolvingData(@Nullable V9AnswerChemistryPic v9AnswerChemistryPic, @Nullable V9FinalAnswer v9FinalAnswer, @Nullable V9QuestionsStepStyle v9QuestionsStepStyle, @Nullable V9AnimatedIllustration v9AnimatedIllustration, @Nullable V9VideoEntry v9VideoEntry, @Nullable V9ImageGallery v9ImageGallery) {
        this.answerChemistryPic = v9AnswerChemistryPic;
        this.finalAnswer = v9FinalAnswer;
        this.questionsStepStyle = v9QuestionsStepStyle;
        this.animatedIllustration = v9AnimatedIllustration;
        this.videoEntry = v9VideoEntry;
        this.imageGallery = v9ImageGallery;
    }

    public static /* synthetic */ V9SolvingData copy$default(V9SolvingData v9SolvingData, V9AnswerChemistryPic v9AnswerChemistryPic, V9FinalAnswer v9FinalAnswer, V9QuestionsStepStyle v9QuestionsStepStyle, V9AnimatedIllustration v9AnimatedIllustration, V9VideoEntry v9VideoEntry, V9ImageGallery v9ImageGallery, int i, Object obj) {
        if ((i & 1) != 0) {
            v9AnswerChemistryPic = v9SolvingData.answerChemistryPic;
        }
        if ((i & 2) != 0) {
            v9FinalAnswer = v9SolvingData.finalAnswer;
        }
        V9FinalAnswer v9FinalAnswer2 = v9FinalAnswer;
        if ((i & 4) != 0) {
            v9QuestionsStepStyle = v9SolvingData.questionsStepStyle;
        }
        V9QuestionsStepStyle v9QuestionsStepStyle2 = v9QuestionsStepStyle;
        if ((i & 8) != 0) {
            v9AnimatedIllustration = v9SolvingData.animatedIllustration;
        }
        V9AnimatedIllustration v9AnimatedIllustration2 = v9AnimatedIllustration;
        if ((i & 16) != 0) {
            v9VideoEntry = v9SolvingData.videoEntry;
        }
        V9VideoEntry v9VideoEntry2 = v9VideoEntry;
        if ((i & 32) != 0) {
            v9ImageGallery = v9SolvingData.imageGallery;
        }
        return v9SolvingData.copy(v9AnswerChemistryPic, v9FinalAnswer2, v9QuestionsStepStyle2, v9AnimatedIllustration2, v9VideoEntry2, v9ImageGallery);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final V9AnswerChemistryPic getAnswerChemistryPic() {
        return this.answerChemistryPic;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V9FinalAnswer getFinalAnswer() {
        return this.finalAnswer;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final V9QuestionsStepStyle getQuestionsStepStyle() {
        return this.questionsStepStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final V9AnimatedIllustration getAnimatedIllustration() {
        return this.animatedIllustration;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final V9VideoEntry getVideoEntry() {
        return this.videoEntry;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final V9ImageGallery getImageGallery() {
        return this.imageGallery;
    }

    @NotNull
    public final V9SolvingData copy(@Nullable V9AnswerChemistryPic answerChemistryPic, @Nullable V9FinalAnswer finalAnswer, @Nullable V9QuestionsStepStyle questionsStepStyle, @Nullable V9AnimatedIllustration animatedIllustration, @Nullable V9VideoEntry videoEntry, @Nullable V9ImageGallery imageGallery) {
        return new V9SolvingData(answerChemistryPic, finalAnswer, questionsStepStyle, animatedIllustration, videoEntry, imageGallery);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9SolvingData)) {
            return false;
        }
        V9SolvingData v9SolvingData = (V9SolvingData) other;
        return Intrinsics.areEqual(this.answerChemistryPic, v9SolvingData.answerChemistryPic) && Intrinsics.areEqual(this.finalAnswer, v9SolvingData.finalAnswer) && Intrinsics.areEqual(this.questionsStepStyle, v9SolvingData.questionsStepStyle) && Intrinsics.areEqual(this.animatedIllustration, v9SolvingData.animatedIllustration) && Intrinsics.areEqual(this.videoEntry, v9SolvingData.videoEntry) && Intrinsics.areEqual(this.imageGallery, v9SolvingData.imageGallery);
    }

    @Nullable
    public final V9AnimatedIllustration getAnimatedIllustration() {
        return this.animatedIllustration;
    }

    @Nullable
    public final V9AnswerChemistryPic getAnswerChemistryPic() {
        return this.answerChemistryPic;
    }

    @Nullable
    public final V9FinalAnswer getFinalAnswer() {
        return this.finalAnswer;
    }

    @Nullable
    public final V9ImageGallery getImageGallery() {
        return this.imageGallery;
    }

    @Nullable
    public final V9QuestionsStepStyle getQuestionsStepStyle() {
        return this.questionsStepStyle;
    }

    @Nullable
    public final V9VideoEntry getVideoEntry() {
        return this.videoEntry;
    }

    public int hashCode() {
        V9AnswerChemistryPic v9AnswerChemistryPic = this.answerChemistryPic;
        int iHashCode = (v9AnswerChemistryPic == null ? 0 : v9AnswerChemistryPic.hashCode()) * 31;
        V9FinalAnswer v9FinalAnswer = this.finalAnswer;
        int iHashCode2 = (iHashCode + (v9FinalAnswer == null ? 0 : v9FinalAnswer.hashCode())) * 31;
        V9QuestionsStepStyle v9QuestionsStepStyle = this.questionsStepStyle;
        int iHashCode3 = (iHashCode2 + (v9QuestionsStepStyle == null ? 0 : v9QuestionsStepStyle.hashCode())) * 31;
        V9AnimatedIllustration v9AnimatedIllustration = this.animatedIllustration;
        int iHashCode4 = (iHashCode3 + (v9AnimatedIllustration == null ? 0 : v9AnimatedIllustration.hashCode())) * 31;
        V9VideoEntry v9VideoEntry = this.videoEntry;
        int iHashCode5 = (iHashCode4 + (v9VideoEntry == null ? 0 : v9VideoEntry.hashCode())) * 31;
        V9ImageGallery v9ImageGallery = this.imageGallery;
        return iHashCode5 + (v9ImageGallery != null ? v9ImageGallery.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9SolvingData(answerChemistryPic=" + this.answerChemistryPic + ", finalAnswer=" + this.finalAnswer + ", questionsStepStyle=" + this.questionsStepStyle + ", animatedIllustration=" + this.animatedIllustration + ", videoEntry=" + this.videoEntry + ", imageGallery=" + this.imageGallery + ")";
    }

    public /* synthetic */ V9SolvingData(V9AnswerChemistryPic v9AnswerChemistryPic, V9FinalAnswer v9FinalAnswer, V9QuestionsStepStyle v9QuestionsStepStyle, V9AnimatedIllustration v9AnimatedIllustration, V9VideoEntry v9VideoEntry, V9ImageGallery v9ImageGallery, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(v9AnswerChemistryPic, v9FinalAnswer, v9QuestionsStepStyle, (i & 8) != 0 ? null : v9AnimatedIllustration, (i & 16) != 0 ? null : v9VideoEntry, (i & 32) != 0 ? null : v9ImageGallery);
    }
}
