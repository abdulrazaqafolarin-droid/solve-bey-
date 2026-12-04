package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.blankj.utilcode.util.LanguageUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionAnwserRequest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\bO\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010 J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0003HÆ\u0003J\t\u0010\\\u001a\u00020\u0003HÆ\u0003J\t\u0010]\u001a\u00020\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0003HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001dHÆ\u0003J\t\u0010j\u001a\u00020\u0003HÆ\u0003J©\u0002\u0010k\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u0003HÆ\u0001J\u0006\u0010l\u001a\u00020mJ\u0013\u0010n\u001a\u00020o2\b\u0010p\u001a\u0004\u0018\u00010qHÖ\u0003J\t\u0010r\u001a\u00020mHÖ\u0001J\t\u0010s\u001a\u00020\u0003HÖ\u0001J\u0016\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020mR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\"\"\u0004\b&\u0010$R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\"\"\u0004\b,\u0010$R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\"\"\u0004\b2\u0010$R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\"\"\u0004\b4\u0010$R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\"\"\u0004\b6\u0010$R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\"\"\u0004\b8\u0010$R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\"\"\u0004\b>\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\"\"\u0004\b@\u0010$R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\"\"\u0004\bB\u0010$R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\"\"\u0004\bD\u0010$R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\"R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\"R\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\"R\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\"R\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\"R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\"R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\"R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\bM\u0010NR\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\"¨\u0006y"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionAnwserRequest;", "Landroid/os/Parcelable;", "solvelyTime", "", "pushToken", "abTest", "requestTime", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "questionText", "subject", "language", "curLanguage", "system", "deviceId", "solveModel", FlashcardsHeaders.APP_VERSION, "pictureKey", "experimental", "realSubject", "questionCategory", "platform", "fromAnswerId", "answerId", "answerStyle", "answerLanguage", "answerType", "regenerateReason", "regenerateTag", "regeneratePictureKeys", "", "displayModelId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getSolvelyTime", "()Ljava/lang/String;", "setSolvelyTime", "(Ljava/lang/String;)V", "getPushToken", "setPushToken", "getAbTest", "setAbTest", "getRequestTime", "setRequestTime", "getQuestionId", "setQuestionId", "getQuestionText", "setQuestionText", "getSubject", "setSubject", "getLanguage", "setLanguage", "getCurLanguage", "setCurLanguage", "getSystem", "setSystem", "getDeviceId", "setDeviceId", "getSolveModel", "setSolveModel", "getAppVersion", "setAppVersion", "getPictureKey", "setPictureKey", "getExperimental", "setExperimental", "getRealSubject", "setRealSubject", "getQuestionCategory", "setQuestionCategory", "getPlatform", "getFromAnswerId", "getAnswerId", "getAnswerStyle", "getAnswerLanguage", "getAnswerType", "getRegenerateReason", "getRegenerateTag", "getRegeneratePictureKeys", "()Ljava/util/List;", "getDisplayModelId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class QuestionAnwserRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuestionAnwserRequest> CREATOR = new Creator();

    @NotNull
    private String abTest;

    @NotNull
    private final String answerId;

    @NotNull
    private final String answerLanguage;

    @NotNull
    private final String answerStyle;

    @NotNull
    private final String answerType;

    @NotNull
    private String appVersion;

    @NotNull
    private String curLanguage;

    @NotNull
    private String deviceId;

    @NotNull
    private final String displayModelId;

    @Nullable
    private String experimental;

    @NotNull
    private final String fromAnswerId;

    @NotNull
    private String language;

    @NotNull
    private String pictureKey;

    @NotNull
    private final String platform;

    @NotNull
    private String pushToken;

    @Nullable
    private String questionCategory;

    @NotNull
    private String questionId;

    @NotNull
    private String questionText;

    @Nullable
    private String realSubject;

    @Nullable
    private final List<String> regeneratePictureKeys;

    @Nullable
    private final String regenerateReason;

    @Nullable
    private final String regenerateTag;

    @NotNull
    private String requestTime;

    @NotNull
    private String solveModel;

    @NotNull
    private String solvelyTime;

    @NotNull
    private String subject;

    @NotNull
    private String system;

    /* JADX INFO: compiled from: QuestionAnwserRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuestionAnwserRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionAnwserRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QuestionAnwserRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionAnwserRequest[] newArray(int i) {
            return new QuestionAnwserRequest[i];
        }
    }

    public QuestionAnwserRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @NotNull String str18, @NotNull String str19, @NotNull String str20, @NotNull String str21, @NotNull String str22, @NotNull String str23, @Nullable String str24, @Nullable String str25, @Nullable List<String> list, @NotNull String str26) {
        Intrinsics.checkNotNullParameter(str, "solvelyTime");
        Intrinsics.checkNotNullParameter(str2, "pushToken");
        Intrinsics.checkNotNullParameter(str3, "abTest");
        Intrinsics.checkNotNullParameter(str4, "requestTime");
        Intrinsics.checkNotNullParameter(str5, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str6, "questionText");
        Intrinsics.checkNotNullParameter(str7, "subject");
        Intrinsics.checkNotNullParameter(str8, "language");
        Intrinsics.checkNotNullParameter(str9, "curLanguage");
        Intrinsics.checkNotNullParameter(str10, "system");
        Intrinsics.checkNotNullParameter(str11, "deviceId");
        Intrinsics.checkNotNullParameter(str12, "solveModel");
        Intrinsics.checkNotNullParameter(str13, FlashcardsHeaders.APP_VERSION);
        Intrinsics.checkNotNullParameter(str14, "pictureKey");
        Intrinsics.checkNotNullParameter(str18, "platform");
        Intrinsics.checkNotNullParameter(str19, "fromAnswerId");
        Intrinsics.checkNotNullParameter(str20, "answerId");
        Intrinsics.checkNotNullParameter(str21, "answerStyle");
        Intrinsics.checkNotNullParameter(str22, "answerLanguage");
        Intrinsics.checkNotNullParameter(str23, "answerType");
        Intrinsics.checkNotNullParameter(str26, "displayModelId");
        this.solvelyTime = str;
        this.pushToken = str2;
        this.abTest = str3;
        this.requestTime = str4;
        this.questionId = str5;
        this.questionText = str6;
        this.subject = str7;
        this.language = str8;
        this.curLanguage = str9;
        this.system = str10;
        this.deviceId = str11;
        this.solveModel = str12;
        this.appVersion = str13;
        this.pictureKey = str14;
        this.experimental = str15;
        this.realSubject = str16;
        this.questionCategory = str17;
        this.platform = str18;
        this.fromAnswerId = str19;
        this.answerId = str20;
        this.answerStyle = str21;
        this.answerLanguage = str22;
        this.answerType = str23;
        this.regenerateReason = str24;
        this.regenerateTag = str25;
        this.regeneratePictureKeys = list;
        this.displayModelId = str26;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSystem() {
        return this.system;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSolveModel() {
        return this.solveModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getExperimental() {
        return this.experimental;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getQuestionCategory() {
        return this.questionCategory;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPushToken() {
        return this.pushToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getAnswerStyle() {
        return this.answerStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getAnswerLanguage() {
        return this.answerLanguage;
    }

    @NotNull
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getAnswerType() {
        return this.answerType;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getRegenerateReason() {
        return this.regenerateReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getRegenerateTag() {
        return this.regenerateTag;
    }

    @Nullable
    public final List<String> component26() {
        return this.regeneratePictureKeys;
    }

    @NotNull
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getDisplayModelId() {
        return this.displayModelId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAbTest() {
        return this.abTest;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @NotNull
    public final QuestionAnwserRequest copy(@NotNull String solvelyTime, @NotNull String pushToken, @NotNull String abTest, @NotNull String requestTime, @NotNull String questionId, @NotNull String questionText, @NotNull String subject, @NotNull String language, @NotNull String curLanguage, @NotNull String system, @NotNull String deviceId, @NotNull String solveModel, @NotNull String appVersion, @NotNull String pictureKey, @Nullable String experimental, @Nullable String realSubject, @Nullable String questionCategory, @NotNull String platform, @NotNull String fromAnswerId, @NotNull String answerId, @NotNull String answerStyle, @NotNull String answerLanguage, @NotNull String answerType, @Nullable String regenerateReason, @Nullable String regenerateTag, @Nullable List<String> regeneratePictureKeys, @NotNull String displayModelId) {
        Intrinsics.checkNotNullParameter(solvelyTime, "solvelyTime");
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        Intrinsics.checkNotNullParameter(abTest, "abTest");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(curLanguage, "curLanguage");
        Intrinsics.checkNotNullParameter(system, "system");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(solveModel, "solveModel");
        Intrinsics.checkNotNullParameter(appVersion, FlashcardsHeaders.APP_VERSION);
        Intrinsics.checkNotNullParameter(pictureKey, "pictureKey");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(fromAnswerId, "fromAnswerId");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(answerStyle, "answerStyle");
        Intrinsics.checkNotNullParameter(answerLanguage, "answerLanguage");
        Intrinsics.checkNotNullParameter(answerType, "answerType");
        Intrinsics.checkNotNullParameter(displayModelId, "displayModelId");
        return new QuestionAnwserRequest(solvelyTime, pushToken, abTest, requestTime, questionId, questionText, subject, language, curLanguage, system, deviceId, solveModel, appVersion, pictureKey, experimental, realSubject, questionCategory, platform, fromAnswerId, answerId, answerStyle, answerLanguage, answerType, regenerateReason, regenerateTag, regeneratePictureKeys, displayModelId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionAnwserRequest)) {
            return false;
        }
        QuestionAnwserRequest questionAnwserRequest = (QuestionAnwserRequest) other;
        return Intrinsics.areEqual(this.solvelyTime, questionAnwserRequest.solvelyTime) && Intrinsics.areEqual(this.pushToken, questionAnwserRequest.pushToken) && Intrinsics.areEqual(this.abTest, questionAnwserRequest.abTest) && Intrinsics.areEqual(this.requestTime, questionAnwserRequest.requestTime) && Intrinsics.areEqual(this.questionId, questionAnwserRequest.questionId) && Intrinsics.areEqual(this.questionText, questionAnwserRequest.questionText) && Intrinsics.areEqual(this.subject, questionAnwserRequest.subject) && Intrinsics.areEqual(this.language, questionAnwserRequest.language) && Intrinsics.areEqual(this.curLanguage, questionAnwserRequest.curLanguage) && Intrinsics.areEqual(this.system, questionAnwserRequest.system) && Intrinsics.areEqual(this.deviceId, questionAnwserRequest.deviceId) && Intrinsics.areEqual(this.solveModel, questionAnwserRequest.solveModel) && Intrinsics.areEqual(this.appVersion, questionAnwserRequest.appVersion) && Intrinsics.areEqual(this.pictureKey, questionAnwserRequest.pictureKey) && Intrinsics.areEqual(this.experimental, questionAnwserRequest.experimental) && Intrinsics.areEqual(this.realSubject, questionAnwserRequest.realSubject) && Intrinsics.areEqual(this.questionCategory, questionAnwserRequest.questionCategory) && Intrinsics.areEqual(this.platform, questionAnwserRequest.platform) && Intrinsics.areEqual(this.fromAnswerId, questionAnwserRequest.fromAnswerId) && Intrinsics.areEqual(this.answerId, questionAnwserRequest.answerId) && Intrinsics.areEqual(this.answerStyle, questionAnwserRequest.answerStyle) && Intrinsics.areEqual(this.answerLanguage, questionAnwserRequest.answerLanguage) && Intrinsics.areEqual(this.answerType, questionAnwserRequest.answerType) && Intrinsics.areEqual(this.regenerateReason, questionAnwserRequest.regenerateReason) && Intrinsics.areEqual(this.regenerateTag, questionAnwserRequest.regenerateTag) && Intrinsics.areEqual(this.regeneratePictureKeys, questionAnwserRequest.regeneratePictureKeys) && Intrinsics.areEqual(this.displayModelId, questionAnwserRequest.displayModelId);
    }

    @NotNull
    public final String getAbTest() {
        return this.abTest;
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
    public final String getAnswerType() {
        return this.answerType;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getCurLanguage() {
        return this.curLanguage;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getDisplayModelId() {
        return this.displayModelId;
    }

    @Nullable
    public final String getExperimental() {
        return this.experimental;
    }

    @NotNull
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    @NotNull
    public final String getPushToken() {
        return this.pushToken;
    }

    @Nullable
    public final String getQuestionCategory() {
        return this.questionCategory;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    public final List<String> getRegeneratePictureKeys() {
        return this.regeneratePictureKeys;
    }

    @Nullable
    public final String getRegenerateReason() {
        return this.regenerateReason;
    }

    @Nullable
    public final String getRegenerateTag() {
        return this.regenerateTag;
    }

    @NotNull
    public final String getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    public final String getSolveModel() {
        return this.solveModel;
    }

    @NotNull
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @NotNull
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    public final String getSystem() {
        return this.system;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((this.solvelyTime.hashCode() * 31) + this.pushToken.hashCode()) * 31) + this.abTest.hashCode()) * 31) + this.requestTime.hashCode()) * 31) + this.questionId.hashCode()) * 31) + this.questionText.hashCode()) * 31) + this.subject.hashCode()) * 31) + this.language.hashCode()) * 31) + this.curLanguage.hashCode()) * 31) + this.system.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.solveModel.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.pictureKey.hashCode()) * 31;
        String str = this.experimental;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.realSubject;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.questionCategory;
        int iHashCode4 = (((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.platform.hashCode()) * 31) + this.fromAnswerId.hashCode()) * 31) + this.answerId.hashCode()) * 31) + this.answerStyle.hashCode()) * 31) + this.answerLanguage.hashCode()) * 31) + this.answerType.hashCode()) * 31;
        String str4 = this.regenerateReason;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.regenerateTag;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.regeneratePictureKeys;
        return ((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + this.displayModelId.hashCode();
    }

    public final void setAbTest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.abTest = str;
    }

    public final void setAppVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final void setCurLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.curLanguage = str;
    }

    public final void setDeviceId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setExperimental(@Nullable String str) {
        this.experimental = str;
    }

    public final void setLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.language = str;
    }

    public final void setPictureKey(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pictureKey = str;
    }

    public final void setPushToken(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pushToken = str;
    }

    public final void setQuestionCategory(@Nullable String str) {
        this.questionCategory = str;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionText = str;
    }

    public final void setRealSubject(@Nullable String str) {
        this.realSubject = str;
    }

    public final void setRequestTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestTime = str;
    }

    public final void setSolveModel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.solveModel = str;
    }

    public final void setSolvelyTime(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.solvelyTime = str;
    }

    public final void setSubject(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subject = str;
    }

    public final void setSystem(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.system = str;
    }

    @NotNull
    public String toString() {
        return "QuestionAnwserRequest(solvelyTime=" + this.solvelyTime + ", pushToken=" + this.pushToken + ", abTest=" + this.abTest + ", requestTime=" + this.requestTime + ", questionId=" + this.questionId + ", questionText=" + this.questionText + ", subject=" + this.subject + ", language=" + this.language + ", curLanguage=" + this.curLanguage + ", system=" + this.system + ", deviceId=" + this.deviceId + ", solveModel=" + this.solveModel + ", appVersion=" + this.appVersion + ", pictureKey=" + this.pictureKey + ", experimental=" + this.experimental + ", realSubject=" + this.realSubject + ", questionCategory=" + this.questionCategory + ", platform=" + this.platform + ", fromAnswerId=" + this.fromAnswerId + ", answerId=" + this.answerId + ", answerStyle=" + this.answerStyle + ", answerLanguage=" + this.answerLanguage + ", answerType=" + this.answerType + ", regenerateReason=" + this.regenerateReason + ", regenerateTag=" + this.regenerateTag + ", regeneratePictureKeys=" + this.regeneratePictureKeys + ", displayModelId=" + this.displayModelId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.solvelyTime);
        dest.writeString(this.pushToken);
        dest.writeString(this.abTest);
        dest.writeString(this.requestTime);
        dest.writeString(this.questionId);
        dest.writeString(this.questionText);
        dest.writeString(this.subject);
        dest.writeString(this.language);
        dest.writeString(this.curLanguage);
        dest.writeString(this.system);
        dest.writeString(this.deviceId);
        dest.writeString(this.solveModel);
        dest.writeString(this.appVersion);
        dest.writeString(this.pictureKey);
        dest.writeString(this.experimental);
        dest.writeString(this.realSubject);
        dest.writeString(this.questionCategory);
        dest.writeString(this.platform);
        dest.writeString(this.fromAnswerId);
        dest.writeString(this.answerId);
        dest.writeString(this.answerStyle);
        dest.writeString(this.answerLanguage);
        dest.writeString(this.answerType);
        dest.writeString(this.regenerateReason);
        dest.writeString(this.regenerateTag);
        dest.writeStringList(this.regeneratePictureKeys);
        dest.writeString(this.displayModelId);
    }

    public /* synthetic */ QuestionAnwserRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, List list, String str26, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? String.valueOf(System.currentTimeMillis() / ((long) 1000)) : str, str2, (i & 4) != 0 ? "tuling" : str3, (i & 8) != 0 ? String.valueOf(System.currentTimeMillis()) : str4, str5, str6, (i & 64) != 0 ? "math" : str7, (i & 128) != 0 ? LanguageUtil.INSTANCE.getLanguage() : str8, (i & 256) != 0 ? LanguageUtils.getSystemLanguage().getLanguage() : str9, (i & 512) != 0 ? "Android" : str10, (i & 1024) != 0 ? "" : str11, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? "ad" : str12, (i & 4096) != 0 ? BuildConfig.VERSION_NAME : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (32768 & i) != 0 ? "" : str16, (65536 & i) != 0 ? "" : str17, (131072 & i) != 0 ? "android" : str18, (262144 & i) != 0 ? "" : str19, (524288 & i) != 0 ? "" : str20, (1048576 & i) != 0 ? "standard" : str21, (2097152 & i) != 0 ? LanguageUtil.INSTANCE.getLanguage() : str22, (4194304 & i) != 0 ? AnswerType.GENERATION.getTypeName() : str23, (8388608 & i) != 0 ? "" : str24, (16777216 & i) != 0 ? "" : str25, (33554432 & i) != 0 ? null : list, (i & 67108864) != 0 ? MoreAIType.Solvely.getRealValue() : str26);
    }
}
