package com.mathsolvenow.panda.ui.detail.v9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.blankj.utilcode.util.LanguageUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveV9RequestBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Keep
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\bG\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J÷\u0001\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0006\u0010^\u001a\u00020_J\u0013\u0010`\u001a\u00020a2\b\u0010b\u001a\u0004\u0018\u00010cHÖ\u0003J\t\u0010d\u001a\u00020_HÖ\u0001J\t\u0010e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020_R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001c\"\u0004\b$\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u001c\"\u0004\b/\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001c\"\u0004\b1\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001c\"\u0004\b3\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001c\"\u0004\b7\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010\u001eR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010\u001eR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010\u001eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001c\"\u0004\bA\u0010\u001eR\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001c\"\u0004\bG\u0010\u001e¨\u0006k"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/SolveV9RequestBean;", "Landroid/os/Parcelable;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "answerId", "answerLanguage", "answerStyle", "solveModel", "questionText", "instructions", "pictureKey", "experimental", "isResumingQuestion", "displayModelId", "pushToken", "adid", "deviceId", "curLanguage", "language", "system", FlashcardsHeaders.APP_VERSION, "systemLanguage", "multiPictureKey", "", "renderProtocol", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "setQuestionId", "(Ljava/lang/String;)V", "getAnswerId", "setAnswerId", "getAnswerLanguage", "setAnswerLanguage", "getAnswerStyle", "setAnswerStyle", "getSolveModel", "setSolveModel", "getQuestionText", "setQuestionText", "getInstructions", "setInstructions", "getPictureKey", "setPictureKey", "getExperimental", "setExperimental", "setResumingQuestion", "getDisplayModelId", "setDisplayModelId", "getPushToken", "setPushToken", "getAdid", "setAdid", "getDeviceId", "setDeviceId", "getCurLanguage", "setCurLanguage", "getLanguage", "setLanguage", "getSystem", "setSystem", "getAppVersion", "setAppVersion", "getSystemLanguage", "setSystemLanguage", "getMultiPictureKey", "()Ljava/util/List;", "setMultiPictureKey", "(Ljava/util/List;)V", "getRenderProtocol", "setRenderProtocol", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SolveV9RequestBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SolveV9RequestBean> CREATOR = new Creator();

    @Nullable
    private String adid;

    @NotNull
    private String answerId;

    @NotNull
    private String answerLanguage;

    @NotNull
    private String answerStyle;

    @NotNull
    private String appVersion;

    @NotNull
    private String curLanguage;

    @Nullable
    private String deviceId;

    @Nullable
    private String displayModelId;

    @Nullable
    private String experimental;

    @Nullable
    private String instructions;

    @Nullable
    private String isResumingQuestion;

    @NotNull
    private String language;

    @Nullable
    private List<String> multiPictureKey;

    @Nullable
    private String pictureKey;

    @Nullable
    private String pushToken;

    @NotNull
    private String questionId;

    @Nullable
    private String questionText;

    @NotNull
    private String renderProtocol;

    @NotNull
    private String solveModel;

    @NotNull
    private String system;

    @Nullable
    private String systemLanguage;

    /* JADX INFO: compiled from: SolveV9RequestBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SolveV9RequestBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SolveV9RequestBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SolveV9RequestBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SolveV9RequestBean[] newArray(int i) {
            return new SolveV9RequestBean[i];
        }
    }

    public SolveV9RequestBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIsResumingQuestion() {
        return this.isResumingQuestion;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDisplayModelId() {
        return this.displayModelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPushToken() {
        return this.pushToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAdid() {
        return this.adid;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSystem() {
        return this.system;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSystemLanguage() {
        return this.systemLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final List<String> component20() {
        return this.multiPictureKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerLanguage() {
        return this.answerLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerStyle() {
        return this.answerStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSolveModel() {
        return this.solveModel;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getExperimental() {
        return this.experimental;
    }

    @NotNull
    public final SolveV9RequestBean copy(@NotNull String questionId, @NotNull String answerId, @NotNull String answerLanguage, @NotNull String answerStyle, @NotNull String solveModel, @Nullable String questionText, @Nullable String instructions, @Nullable String pictureKey, @Nullable String experimental, @Nullable String isResumingQuestion, @Nullable String displayModelId, @Nullable String pushToken, @Nullable String adid, @Nullable String deviceId, @NotNull String curLanguage, @NotNull String language, @NotNull String system, @NotNull String appVersion, @Nullable String systemLanguage, @Nullable List<String> multiPictureKey, @NotNull String renderProtocol) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(answerLanguage, "answerLanguage");
        Intrinsics.checkNotNullParameter(answerStyle, "answerStyle");
        Intrinsics.checkNotNullParameter(solveModel, "solveModel");
        Intrinsics.checkNotNullParameter(curLanguage, "curLanguage");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(appVersion, FlashcardsHeaders.APP_VERSION);
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return new SolveV9RequestBean(questionId, answerId, answerLanguage, answerStyle, solveModel, questionText, instructions, pictureKey, experimental, isResumingQuestion, displayModelId, pushToken, adid, deviceId, curLanguage, language, system, appVersion, systemLanguage, multiPictureKey, renderProtocol);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolveV9RequestBean)) {
            return false;
        }
        SolveV9RequestBean solveV9RequestBean = (SolveV9RequestBean) other;
        return Intrinsics.areEqual(this.questionId, solveV9RequestBean.questionId) && Intrinsics.areEqual(this.answerId, solveV9RequestBean.answerId) && Intrinsics.areEqual(this.answerLanguage, solveV9RequestBean.answerLanguage) && Intrinsics.areEqual(this.answerStyle, solveV9RequestBean.answerStyle) && Intrinsics.areEqual(this.solveModel, solveV9RequestBean.solveModel) && Intrinsics.areEqual(this.questionText, solveV9RequestBean.questionText) && Intrinsics.areEqual(this.instructions, solveV9RequestBean.instructions) && Intrinsics.areEqual(this.pictureKey, solveV9RequestBean.pictureKey) && Intrinsics.areEqual(this.experimental, solveV9RequestBean.experimental) && Intrinsics.areEqual(this.isResumingQuestion, solveV9RequestBean.isResumingQuestion) && Intrinsics.areEqual(this.displayModelId, solveV9RequestBean.displayModelId) && Intrinsics.areEqual(this.pushToken, solveV9RequestBean.pushToken) && Intrinsics.areEqual(this.adid, solveV9RequestBean.adid) && Intrinsics.areEqual(this.deviceId, solveV9RequestBean.deviceId) && Intrinsics.areEqual(this.curLanguage, solveV9RequestBean.curLanguage) && Intrinsics.areEqual(this.language, solveV9RequestBean.language) && Intrinsics.areEqual(this.system, solveV9RequestBean.system) && Intrinsics.areEqual(this.appVersion, solveV9RequestBean.appVersion) && Intrinsics.areEqual(this.systemLanguage, solveV9RequestBean.systemLanguage) && Intrinsics.areEqual(this.multiPictureKey, solveV9RequestBean.multiPictureKey) && Intrinsics.areEqual(this.renderProtocol, solveV9RequestBean.renderProtocol);
    }

    @Nullable
    public final String getAdid() {
        return this.adid;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getAnswerLanguage() {
        return this.answerLanguage;
    }

    @NotNull
    public final String getAnswerStyle() {
        return this.answerStyle;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @Nullable
    public final String getDisplayModelId() {
        return this.displayModelId;
    }

    @Nullable
    public final String getExperimental() {
        return this.experimental;
    }

    @Nullable
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final List<String> getMultiPictureKey() {
        return this.multiPictureKey;
    }

    @Nullable
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    public final String getPushToken() {
        return this.pushToken;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    @NotNull
    public final String getSolveModel() {
        return this.solveModel;
    }

    @NotNull
    public final String getSystem() {
        return this.system;
    }

    @Nullable
    public final String getSystemLanguage() {
        return this.systemLanguage;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + this.answerLanguage.hashCode()) * 31) + this.answerStyle.hashCode()) * 31) + this.solveModel.hashCode()) * 31;
        String str = this.questionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.instructions;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.pictureKey;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.experimental;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.isResumingQuestion;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayModelId;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.pushToken;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.adid;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.deviceId;
        int iHashCode10 = (((((((((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.curLanguage.hashCode()) * 31) + this.language.hashCode()) * 31) + this.system.hashCode()) * 31) + this.appVersion.hashCode()) * 31;
        String str10 = this.systemLanguage;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<String> list = this.multiPictureKey;
        return ((iHashCode11 + (list != null ? list.hashCode() : 0)) * 31) + this.renderProtocol.hashCode();
    }

    @Nullable
    public final String isResumingQuestion() {
        return this.isResumingQuestion;
    }

    public final void setAdid(@Nullable String str) {
        this.adid = str;
    }

    public final void setAnswerId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answerId = str;
    }

    public final void setAnswerLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answerLanguage = str;
    }

    public final void setAnswerStyle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.answerStyle = str;
    }

    public final void setAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCurLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curLanguage = str;
    }

    public final void setDeviceId(@Nullable String str) {
        this.deviceId = str;
    }

    public final void setDisplayModelId(@Nullable String str) {
        this.displayModelId = str;
    }

    public final void setExperimental(@Nullable String str) {
        this.experimental = str;
    }

    public final void setInstructions(@Nullable String str) {
        this.instructions = str;
    }

    public final void setLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.language = str;
    }

    public final void setMultiPictureKey(@Nullable List<String> list) {
        this.multiPictureKey = list;
    }

    public final void setPictureKey(@Nullable String str) {
        this.pictureKey = str;
    }

    public final void setPushToken(@Nullable String str) {
        this.pushToken = str;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionText(@Nullable String str) {
        this.questionText = str;
    }

    public final void setRenderProtocol(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.renderProtocol = str;
    }

    public final void setResumingQuestion(@Nullable String str) {
        this.isResumingQuestion = str;
    }

    public final void setSolveModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.solveModel = str;
    }

    public final void setSystem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.system = str;
    }

    public final void setSystemLanguage(@Nullable String str) {
        this.systemLanguage = str;
    }

    @NotNull
    public String toString() {
        return "SolveV9RequestBean(questionId=" + this.questionId + ", answerId=" + this.answerId + ", answerLanguage=" + this.answerLanguage + ", answerStyle=" + this.answerStyle + ", solveModel=" + this.solveModel + ", questionText=" + this.questionText + ", instructions=" + this.instructions + ", pictureKey=" + this.pictureKey + ", experimental=" + this.experimental + ", isResumingQuestion=" + this.isResumingQuestion + ", displayModelId=" + this.displayModelId + ", pushToken=" + this.pushToken + ", adid=" + this.adid + ", deviceId=" + this.deviceId + ", curLanguage=" + this.curLanguage + ", language=" + this.language + ", system=" + this.system + ", appVersion=" + this.appVersion + ", systemLanguage=" + this.systemLanguage + ", multiPictureKey=" + this.multiPictureKey + ", renderProtocol=" + this.renderProtocol + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.questionId);
        dest.writeString(this.answerId);
        dest.writeString(this.answerLanguage);
        dest.writeString(this.answerStyle);
        dest.writeString(this.solveModel);
        dest.writeString(this.questionText);
        dest.writeString(this.instructions);
        dest.writeString(this.pictureKey);
        dest.writeString(this.experimental);
        dest.writeString(this.isResumingQuestion);
        dest.writeString(this.displayModelId);
        dest.writeString(this.pushToken);
        dest.writeString(this.adid);
        dest.writeString(this.deviceId);
        dest.writeString(this.curLanguage);
        dest.writeString(this.language);
        dest.writeString(this.system);
        dest.writeString(this.appVersion);
        dest.writeString(this.systemLanguage);
        dest.writeStringList(this.multiPictureKey);
        dest.writeString(this.renderProtocol);
    }

    public SolveV9RequestBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, @NotNull String str18, @Nullable String str19, @Nullable List<String> list, @NotNull String str20) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        Intrinsics.checkNotNullParameter(str3, "answerLanguage");
        Intrinsics.checkNotNullParameter(str4, "answerStyle");
        Intrinsics.checkNotNullParameter(str5, "solveModel");
        Intrinsics.checkNotNullParameter(str15, "curLanguage");
        Intrinsics.checkNotNullParameter(str16, "language");
        Intrinsics.checkNotNullParameter(str17, "system");
        Intrinsics.checkNotNullParameter(str18, FlashcardsHeaders.APP_VERSION);
        Intrinsics.checkNotNullParameter(str20, "renderProtocol");
        this.questionId = str;
        this.answerId = str2;
        this.answerLanguage = str3;
        this.answerStyle = str4;
        this.solveModel = str5;
        this.questionText = str6;
        this.instructions = str7;
        this.pictureKey = str8;
        this.experimental = str9;
        this.isResumingQuestion = str10;
        this.displayModelId = str11;
        this.pushToken = str12;
        this.adid = str13;
        this.deviceId = str14;
        this.curLanguage = str15;
        this.language = str16;
        this.system = str17;
        this.appVersion = str18;
        this.systemLanguage = str19;
        this.multiPictureKey = list;
        this.renderProtocol = str20;
    }

    public /* synthetic */ SolveV9RequestBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, List list, String str20, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? LanguageUtil.INSTANCE.getLanguage() : str3, (i & 8) != 0 ? "standard" : str4, (i & 16) != 0 ? "ad" : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "false" : str10, (i & 1024) != 0 ? null : str11, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? null : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) == 0 ? str14 : "", (i & 16384) != 0 ? LanguageUtils.getSystemLanguage().getLanguage() : str15, (i & 32768) != 0 ? LanguageUtil.INSTANCE.getLanguage() : str16, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? "Android" : str17, (i & 131072) != 0 ? BuildConfig.VERSION_NAME : str18, (i & 262144) != 0 ? LanguageUtils.getSystemLanguage().getLanguage() : str19, (i & 524288) != 0 ? null : list, (i & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? RenderProtocol.LEGACY_V4 : str20);
    }
}
