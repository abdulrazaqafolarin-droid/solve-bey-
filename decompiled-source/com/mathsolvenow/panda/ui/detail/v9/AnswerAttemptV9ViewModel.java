package com.mathsolvenow.panda.ui.detail.v9;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.app.service.VisualAnnotationAutoTriggerTracker;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.bean.AnswerHighlightAnnotationFields;
import com.mathsolvenow.panda.data.model.bean.CommonGenerationState;
import com.mathsolvenow.panda.data.model.bean.QuestionVideoGeneratorResultBean;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveAskRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 H2\u00020\u0001:\u0002IHB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\n\u0010\bJ*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ]\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001f2\u0006\u0010!\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u00042\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060#¢\u0006\u0004\b\u001b\u0010%J\u001a\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b'\u0010\bJ\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b+\u0010\bJ)\u0010,\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b,\u0010-J+\u0010.\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b.\u0010-J+\u0010/\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b/\u0010-J3\u00100\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b0\u00101J\u0018\u00102\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b2\u0010\bJ&\u00104\u001a\b\u0012\u0004\u0012\u0002030\u001f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b4\u0010\u0013J \u00105\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b5\u0010\u0013J2\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010?\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "z", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answerId", "A", "Lcom/mathsolvenow/panda/data/model/bean/QuestionVideoGeneratorResultBean;", "result", "fallbackStatus", "", "l", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/QuestionVideoGeneratorResultBean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "status", "y", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "feedBack", "", "attemptNo", "Lkotlin/Function1;", "callback", "questionFeedback", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "feedback", "setFeedback", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "solveTime", "", CampaignEx.JSON_KEY_TITLE, "description", "starNumber", "Lkotlin/Function0;", "success", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "getAttemptByAnswerId", "updateUnreadStatus", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "getProblem", "requestQuestionVideoGeneration", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "requestQuestionVideoCoverGeneration", "requestQuestionVisualsGeneration", "requestVisualAnnotationGeneration", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "isAnswerStreaming", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "getConversationsWithMessagesByAnswerId", "hasAskHistory", "msg", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel$AskMessageData;", "prepareAskMessageData", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository$delegate", "Lkotlin/Lazy;", "s", "()Lcom/mathsolvenow/panda/data/repository/local/AnswerAttemptRepository;", "attemptRepository", "Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "askRepository$delegate", CampaignEx.JSON_KEY_AD_R, "()Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "askRepository", "Companion", "AskMessageData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnswerAttemptV9ViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: attemptRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy attemptRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.t1
        public final Object invoke() {
            return AnswerAttemptV9ViewModel.n();
        }
    });

    /* JADX INFO: renamed from: askRepository$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy askRepository = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.u1
        public final Object invoke() {
            return AnswerAttemptV9ViewModel.m();
        }
    });

    @NotNull
    private final SolveyRepository repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());

    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Parcelize
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\bJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\bHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel$AskMessageData;", "Landroid/os/Parcelable;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "questionText", "solveTime", "answerId", "answerPosition", "", "askMsg", "language", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "getQuestionText", "getSolveTime", "getAnswerId", "getAnswerPosition", "()I", "getAskMsg", "getLanguage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AskMessageData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<AskMessageData> CREATOR = new Creator();

        @NotNull
        private final String answerId;
        private final int answerPosition;

        @NotNull
        private final String askMsg;

        @NotNull
        private final String language;

        @NotNull
        private final String questionId;

        @NotNull
        private final String questionText;

        @NotNull
        private final String solveTime;

        /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AskMessageData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AskMessageData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AskMessageData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final AskMessageData[] newArray(int i) {
                return new AskMessageData[i];
            }
        }

        public AskMessageData(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull String str5, @NotNull String str6) {
            Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(str2, "questionText");
            Intrinsics.checkNotNullParameter(str3, "solveTime");
            Intrinsics.checkNotNullParameter(str4, "answerId");
            Intrinsics.checkNotNullParameter(str5, "askMsg");
            Intrinsics.checkNotNullParameter(str6, "language");
            this.questionId = str;
            this.questionText = str2;
            this.solveTime = str3;
            this.answerId = str4;
            this.answerPosition = i;
            this.askMsg = str5;
            this.language = str6;
        }

        public static /* synthetic */ AskMessageData copy$default(AskMessageData askMessageData, String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = askMessageData.questionId;
            }
            if ((i2 & 2) != 0) {
                str2 = askMessageData.questionText;
            }
            String str7 = str2;
            if ((i2 & 4) != 0) {
                str3 = askMessageData.solveTime;
            }
            String str8 = str3;
            if ((i2 & 8) != 0) {
                str4 = askMessageData.answerId;
            }
            String str9 = str4;
            if ((i2 & 16) != 0) {
                i = askMessageData.answerPosition;
            }
            int i3 = i;
            if ((i2 & 32) != 0) {
                str5 = askMessageData.askMsg;
            }
            String str10 = str5;
            if ((i2 & 64) != 0) {
                str6 = askMessageData.language;
            }
            return askMessageData.copy(str, str7, str8, str9, i3, str10, str6);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getQuestionId() {
            return this.questionId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getQuestionText() {
            return this.questionText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSolveTime() {
            return this.solveTime;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getAnswerId() {
            return this.answerId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getAnswerPosition() {
            return this.answerPosition;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAskMsg() {
            return this.askMsg;
        }

        @NotNull
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final AskMessageData copy(@NotNull String questionId, @NotNull String questionText, @NotNull String solveTime, @NotNull String answerId, int answerPosition, @NotNull String askMsg, @NotNull String language) {
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(questionText, "questionText");
            Intrinsics.checkNotNullParameter(solveTime, "solveTime");
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            Intrinsics.checkNotNullParameter(askMsg, "askMsg");
            Intrinsics.checkNotNullParameter(language, "language");
            return new AskMessageData(questionId, questionText, solveTime, answerId, answerPosition, askMsg, language);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AskMessageData)) {
                return false;
            }
            AskMessageData askMessageData = (AskMessageData) other;
            return Intrinsics.areEqual(this.questionId, askMessageData.questionId) && Intrinsics.areEqual(this.questionText, askMessageData.questionText) && Intrinsics.areEqual(this.solveTime, askMessageData.solveTime) && Intrinsics.areEqual(this.answerId, askMessageData.answerId) && this.answerPosition == askMessageData.answerPosition && Intrinsics.areEqual(this.askMsg, askMessageData.askMsg) && Intrinsics.areEqual(this.language, askMessageData.language);
        }

        @NotNull
        public final String getAnswerId() {
            return this.answerId;
        }

        public final int getAnswerPosition() {
            return this.answerPosition;
        }

        @NotNull
        public final String getAskMsg() {
            return this.askMsg;
        }

        @NotNull
        public final String getLanguage() {
            return this.language;
        }

        @NotNull
        public final String getQuestionId() {
            return this.questionId;
        }

        @NotNull
        public final String getQuestionText() {
            return this.questionText;
        }

        @NotNull
        public final String getSolveTime() {
            return this.solveTime;
        }

        public int hashCode() {
            return (((((((((((this.questionId.hashCode() * 31) + this.questionText.hashCode()) * 31) + this.solveTime.hashCode()) * 31) + this.answerId.hashCode()) * 31) + Integer.hashCode(this.answerPosition)) * 31) + this.askMsg.hashCode()) * 31) + this.language.hashCode();
        }

        @NotNull
        public String toString() {
            return "AskMessageData(questionId=" + this.questionId + ", questionText=" + this.questionText + ", solveTime=" + this.solveTime + ", answerId=" + this.answerId + ", answerPosition=" + this.answerPosition + ", askMsg=" + this.askMsg + ", language=" + this.language + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.questionId);
            dest.writeString(this.questionText);
            dest.writeString(this.solveTime);
            dest.writeString(this.answerId);
            dest.writeInt(this.answerPosition);
            dest.writeString(this.askMsg);
            dest.writeString(this.language);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$feedback$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Map<String, Object> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, Object> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$map = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$map, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(this.$map);
                this.label = 1;
                obj = apiService.feedback(mapAddCommonParts, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getAttemptByAnswerId$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getAttemptByAnswerId$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AnswerAttemptEntity>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryS = AnswerAttemptV9ViewModel.this.s();
                String str = this.$answerId;
                this.label = 1;
                obj = answerAttemptRepositoryS.getByAnswerId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AnswerAttemptEntity> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getConversationsWithMessagesByAnswerId$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getConversationsWithMessagesByAnswerId$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {393}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ConversationWithMessages>>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$answerId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$questionId, this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveAskRepository solveAskRepositoryR = AnswerAttemptV9ViewModel.this.r();
                String str = this.$questionId;
                String str2 = this.$answerId;
                this.label = 1;
                obj = solveAskRepositoryR.getConversationsWithMessagesByAnswerId(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<ConversationWithMessages>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getProblem$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$getProblem$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SolvedProblem>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveyRepository solveyRepository = AnswerAttemptV9ViewModel.this.repository;
                String str = this.$questionId;
                this.label = 1;
                obj = solveyRepository.getByQuestionId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SolvedProblem> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$hasAskHistory$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$hasAskHistory$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {403}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$answerId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$questionId, this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SolveAskRepository solveAskRepositoryR = AnswerAttemptV9ViewModel.this.r();
                String str = this.$questionId;
                String str2 = this.$answerId;
                this.label = 1;
                obj = solveAskRepositoryR.getConversationsWithMessagesByAnswerId(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(!((List) obj).isEmpty());
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$isAnswerStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$isAnswerStreaming$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {383}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $answerId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$answerId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptRepository answerAttemptRepositoryS = AnswerAttemptV9ViewModel.this.s();
                String str = this.$answerId;
                this.label = 1;
                obj = answerAttemptRepositoryS.getByAnswerId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null && SetsKt.setOf(Boxing.boxInt(SolvedProblemStatus.SUCCESS.getValue())).contains(Boxing.boxInt(answerAttemptEntity.getStatus()))) {
                z = false;
            }
            return Boxing.boxBoolean(z);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$prepareAskMessageData$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel$AskMessageData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$prepareAskMessageData$2", f = "AnswerAttemptV9ViewModel.kt", i = {1}, l = {414, 418}, m = "invokeSuspend", n = {"problem"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nAnswerAttemptV9ViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnswerAttemptV9ViewModel.kt\ncom/mathsolvenow/panda/ui/detail/v9/AnswerAttemptV9ViewModel$prepareAskMessageData$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,451:1\n1#2:452\n*E\n"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AskMessageData>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $msg;
        final /* synthetic */ String $questionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, int i, String str3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$answerId = str2;
            this.$attemptNo = i;
            this.$msg = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$questionId, this.$answerId, this.$attemptNo, this.$msg, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x006b  */
        /* JADX WARN: Code duplicated, block: B:33:0x0086  */
        /* JADX WARN: Code duplicated, block: B:34:0x0088  */
        /* JADX WARN: Code duplicated, block: B:37:0x008f  */
        /* JADX WARN: Code duplicated, block: B:38:0x0091  */
        public final Object invokeSuspend(Object obj) {
            SolvedProblem solvedProblem;
            AnswerAttemptEntity answerAttemptEntity;
            String solveLanguage;
            String questionText;
            String str;
            String solvelyTime;
            String str2;
            String solveLanguage2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    solvedProblem = (SolvedProblem) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                answerAttemptEntity = (AnswerAttemptEntity) obj;
                if (answerAttemptEntity != null || (solveLanguage2 = answerAttemptEntity.getSolveLanguage()) == null) {
                    solveLanguage = App.INSTANCE.getSolveVMV3().getSolveLanguage(solvedProblem.getLanguage());
                } else {
                    solveLanguage = solveLanguage2.length() > 0 ? solveLanguage2 : null;
                    if (solveLanguage == null) {
                        solveLanguage = App.INSTANCE.getSolveVMV3().getSolveLanguage(solvedProblem.getLanguage());
                    }
                }
                String str3 = solveLanguage;
                String str4 = this.$questionId;
                questionText = solvedProblem.getQuestionText();
                if (questionText == null) {
                    str = "";
                } else {
                    str = questionText;
                }
                solvelyTime = solvedProblem.getSolvelyTime();
                if (solvelyTime == null) {
                    str2 = "";
                } else {
                    str2 = solvelyTime;
                }
                return new AskMessageData(str4, str, str2, this.$answerId, this.$attemptNo, this.$msg, str3);
            }
            ResultKt.throwOnFailure(obj);
            SolveyRepository solveyRepository = AnswerAttemptV9ViewModel.this.repository;
            String str5 = this.$questionId;
            this.label = 1;
            obj = solveyRepository.getByQuestionId(str5, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem2 = (SolvedProblem) obj;
            if (solvedProblem2 == null) {
                return null;
            }
            AnswerAttemptDao answerAttemptDao = AppDatabase.INSTANCE.getDatabase().answerAttemptDao();
            String str6 = this.$answerId;
            this.L$0 = solvedProblem2;
            this.label = 2;
            Object byAnswerId = answerAttemptDao.getByAnswerId(str6, this);
            if (byAnswerId == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = solvedProblem2;
            obj = byAnswerId;
            answerAttemptEntity = (AnswerAttemptEntity) obj;
            if (answerAttemptEntity != null) {
                solveLanguage = App.INSTANCE.getSolveVMV3().getSolveLanguage(solvedProblem.getLanguage());
            } else {
                solveLanguage = App.INSTANCE.getSolveVMV3().getSolveLanguage(solvedProblem.getLanguage());
            }
            String str7 = solveLanguage;
            String str8 = this.$questionId;
            questionText = solvedProblem.getQuestionText();
            if (questionText == null) {
                str = "";
            } else {
                str = questionText;
            }
            solvelyTime = solvedProblem.getSolvelyTime();
            if (solvelyTime == null) {
                str2 = "";
            } else {
                str2 = solvelyTime;
            }
            return new AskMessageData(str8, str, str2, this.$answerId, this.$attemptNo, this.$msg, str7);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AskMessageData> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$questionFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$questionFeedback$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ int $attemptNo;
        final /* synthetic */ String $feedBack;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, int i, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$questionId = str;
            this.$feedBack = str2;
            this.$attemptNo = i;
            this.$answerId = str3;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$questionId, this.$feedBack, this.$attemptNo, this.$answerId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.$questionId), TuplesKt.to("feedBack", this.$feedBack), TuplesKt.to("answerPosition", Boxing.boxInt(this.$attemptNo)), TuplesKt.to("answerId", this.$answerId)}));
                this.label = 1;
                obj = apiService.questionFeedback(mapAddCommonParts, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {209}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $questionId;
        int label;
        final /* synthetic */ AnswerAttemptV9ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Boolean, Unit> function1, String str, AnswerAttemptV9ViewModel answerAttemptV9ViewModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$questionId = str;
            this.this$0 = answerAttemptV9ViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$questionId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1 answerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1 = new AnswerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1(this.$questionId, this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, answerAttemptV9ViewModel$requestQuestionVideoCoverGeneration$2$changed$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVideoGeneration$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVideoGeneration$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $questionId;
        int label;
        final /* synthetic */ AnswerAttemptV9ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Boolean, Unit> function1, String str, AnswerAttemptV9ViewModel answerAttemptV9ViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$questionId = str;
            this.this$0 = answerAttemptV9ViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$questionId, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnswerAttemptV9ViewModel$requestQuestionVideoGeneration$1$success$1 answerAttemptV9ViewModel$requestQuestionVideoGeneration$1$success$1 = new AnswerAttemptV9ViewModel$requestQuestionVideoGeneration$1$success$1(this.$questionId, this.this$0, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, answerAttemptV9ViewModel$requestQuestionVideoGeneration$1$success$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2", f = "AnswerAttemptV9ViewModel.kt", i = {1}, l = {243, 260}, m = "invokeSuspend", n = {"status"}, s = {"L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $questionId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(String str, Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$questionId = str;
            this.$callback = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass2(this.$questionId, this.$callback, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x005b  */
        public final Object invokeSuspend(Object obj) {
            String str;
            String str2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str2 = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                str = str2;
                this.$callback.invoke(Boxing.boxBoolean(str != null));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io = Dispatchers.getIO();
            AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1 answerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1 = new AnswerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1(this.$questionId, null);
            this.label = 1;
            obj = BuildersKt.withContext(io, answerAttemptV9ViewModel$requestQuestionVisualsGeneration$2$status$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = (String) obj;
            if (str != null && !StringsKt.isBlank(str)) {
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = AnswerAttemptV9ViewModel.this;
                String str3 = this.$questionId;
                this.L$0 = str;
                this.label = 2;
                if (answerAttemptV9ViewModel.y(str3, str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str2 = str;
                str = str2;
            }
            this.$callback.invoke(Boxing.boxBoolean(str != null));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $answerId;
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ String $questionId;
        int label;
        final /* synthetic */ AnswerAttemptV9ViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Boolean, Unit> function1, String str, AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$answerId = str;
            this.this$0 = answerAttemptV9ViewModel;
            this.$questionId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$answerId, this.this$0, this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io = Dispatchers.getIO();
                AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1 answerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1 = new AnswerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1(this.$answerId, this.this$0, this.$questionId, null);
                this.label = 1;
                obj = BuildersKt.withContext(io, answerAttemptV9ViewModel$requestVisualAnnotationGeneration$2$success$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$setFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$setFeedback$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {79, 82}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $attemptNo;
        final /* synthetic */ String $feedback;
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Integer num, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$feedback = str;
            this.$questionId = str2;
            this.$attemptNo = num;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass1(this.$feedback, this.$questionId, this.$attemptNo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SolveyRepository solveyRepository = AnswerAttemptV9ViewModel.this.repository;
            String str = this.$feedback;
            String str2 = this.$questionId;
            this.label = 1;
            if (solveyRepository.setFeedback(str, str2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            Integer intOrNull = StringsKt.toIntOrNull(this.$feedback);
            if (intOrNull != null) {
                AnswerAttemptRepository answerAttemptRepositoryS = AnswerAttemptV9ViewModel.this.s();
                String str3 = this.$questionId;
                Integer num = this.$attemptNo;
                int iIntValue = intOrNull.intValue();
                this.label = 2;
                if (answerAttemptRepositoryS.setFeedback(str3, num, iIntValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$updateUnreadStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnswerAttemptV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptV9ViewModel$updateUnreadStatus$1", f = "AnswerAttemptV9ViewModel.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_DTS, 142}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AnswerAttemptV9ViewModel.this.new AnonymousClass1(this.$questionId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Log.d(LogExtKt.TAG, "更新已读状态: questionId=" + this.$questionId + ", unread=false");
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                SolveyRepository solveyRepository = AnswerAttemptV9ViewModel.this.repository;
                String str = this.$questionId;
                this.label = 1;
                obj = solveyRepository.getByQuestionId(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SolvedProblem solvedProblem = (SolvedProblem) obj;
                if (solvedProblem != null) {
                    Integer status = solvedProblem.getStatus();
                    int value = SolvedProblemStatus.SUCCESS.getValue();
                    if (status != null && status.intValue() == value) {
                        SolveyRepository solveyRepository2 = AnswerAttemptV9ViewModel.this.repository;
                        String str2 = this.$questionId;
                        this.label = 2;
                        if (solveyRepository2.updateUnread(str2, false, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Log.d(LogExtKt.TAG, "更新已读状态: questionId=" + this.$questionId + ", unread=false");
                    }
                }
            } catch (Exception e) {
                Log.d(LogExtKt.TAG, "更新已读状态失败: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final SolveAskRepository m() {
        return new SolveAskRepository(AppDatabase.INSTANCE.getDatabase().problemMessageDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnswerAttemptRepository n() {
        return new AnswerAttemptRepository(AppDatabase.INSTANCE.getDatabase().answerAttemptDao());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function0 function0, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        ToastUtils.showShort(appException.getMessage(), new Object[0]);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestQuestionVideoCoverGeneration$default(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.s1
                public final Object invoke(Object obj2) {
                    return AnswerAttemptV9ViewModel.v(((Boolean) obj2).booleanValue());
                }
            };
        }
        answerAttemptV9ViewModel.requestQuestionVideoCoverGeneration(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestQuestionVisualsGeneration$default(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.v1
                public final Object invoke(Object obj2) {
                    return AnswerAttemptV9ViewModel.w(((Boolean) obj2).booleanValue());
                }
            };
        }
        answerAttemptV9ViewModel.requestQuestionVisualsGeneration(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestVisualAnnotationGeneration$default(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.o1
                public final Object invoke(Object obj2) {
                    return AnswerAttemptV9ViewModel.x(((Boolean) obj2).booleanValue());
                }
            };
        }
        answerAttemptV9ViewModel.requestVisualAnnotationGeneration(str, str2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AnswerAttemptRepository s() {
        return (AnswerAttemptRepository) this.attemptRepository.getValue();
    }

    public static /* synthetic */ void setFeedback$default(AnswerAttemptV9ViewModel answerAttemptV9ViewModel, String str, String str2, Integer num, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        answerAttemptV9ViewModel.setFeedback(str, str2, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function1.invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function1 function1, AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        function1.invoke(Boolean.FALSE);
        Log.d(LogExtKt.TAG, "questionFeedback: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit v(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit w(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit x(boolean z) {
        return Unit.INSTANCE;
    }

    public final Object A(String str, Continuation<? super Unit> continuation) {
        VisualAnnotationAutoTriggerTracker.INSTANCE.clearWaiting(str);
        Object objUpdateHighlightAnnotationForAnswerId = s().updateHighlightAnnotationForAnswerId(str, new AnswerHighlightAnnotationFields(null, CommonGenerationState.FAILED.getRawValue(), null, null, 13, null), continuation);
        return objUpdateHighlightAnnotationForAnswerId == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateHighlightAnnotationForAnswerId : Unit.INSTANCE;
    }

    public final void feedback(@NotNull String questionId, @NotNull String solveTime, @NotNull List<String> title, @NotNull String description, @Nullable Integer starNumber, int attemptNo, @NotNull String answerId, @NotNull final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(solveTime, "solveTime");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(success, "success");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!title.isEmpty()) {
            linkedHashMap.put(CampaignEx.JSON_KEY_TITLE, CollectionsKt.joinToString$default(title, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (description.length() > 0) {
            linkedHashMap.put("description", description);
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        if (starNumber != null) {
            linkedHashMap.put("star", starNumber);
        }
        linkedHashMap.put("scene", "solve");
        linkedHashMap.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
        linkedHashMap.put("solvelyTime", solveTime);
        linkedHashMap.put("answerPosition", Integer.valueOf(attemptNo));
        linkedHashMap.put("answerId", answerId);
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(linkedHashMap, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.q1
            public final Object invoke(Object obj) {
                return AnswerAttemptV9ViewModel.p(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.r1
            public final Object invoke(Object obj) {
                return AnswerAttemptV9ViewModel.q((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @Nullable
    public final Object getAttemptByAnswerId(@NotNull String str, @NotNull Continuation<? super AnswerAttemptEntity> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object getConversationsWithMessagesByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<ConversationWithMessages>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    @Nullable
    public final Object getProblem(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    @Nullable
    public final Object hasAskHistory(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, null), continuation);
    }

    @Nullable
    public final Object isAnswerStreaming(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    public final Object l(String str, QuestionVideoGeneratorResultBean questionVideoGeneratorResultBean, String str2, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnswerAttemptV9ViewModel$applyQuestionVideoGeneratorResult$2(this, str, questionVideoGeneratorResultBean, str2, null), continuation);
    }

    @Nullable
    public final Object prepareAskMessageData(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull Continuation<? super AskMessageData> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, str2, i, str3, null), continuation);
    }

    public final void questionFeedback(@NotNull String questionId, @NotNull String feedBack, int attemptNo, @NotNull String answerId, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(feedBack, "feedBack");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(questionId, feedBack, attemptNo, answerId, null), new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.m1
            public final Object invoke(Object obj) {
                return AnswerAttemptV9ViewModel.t(callback, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.n1
            public final Object invoke(Object obj) {
                return AnswerAttemptV9ViewModel.u(callback, (AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final SolveAskRepository r() {
        return (SolveAskRepository) this.askRepository.getValue();
    }

    public final void requestQuestionVideoCoverGeneration(@NotNull String questionId, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(callback, questionId, this, null), 3, (Object) null);
    }

    public final void requestQuestionVideoGeneration(@NotNull String questionId, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(callback, questionId, this, null), 3, (Object) null);
    }

    public final void requestQuestionVisualsGeneration(@NotNull String questionId, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(questionId, callback, null), 3, (Object) null);
    }

    public final void requestVisualAnnotationGeneration(@NotNull String questionId, @NotNull String answerId, @NotNull Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(callback, answerId, this, questionId, null), 3, (Object) null);
    }

    public final void setFeedback(@NotNull String feedback, @NotNull String questionId, @Nullable Integer attemptNo) {
        Intrinsics.checkNotNullParameter(feedback, "feedback");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(feedback, questionId, attemptNo, null), 3, (Object) null);
    }

    public final void updateUnreadStatus(@NotNull String questionId) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(questionId, null), 2, (Object) null);
    }

    public final Object y(String str, String str2, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnswerAttemptV9ViewModel$updateQuestionImageStatus$2(this, str, str2, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object z(String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnswerAttemptV9ViewModel$updateQuestionVideoGeneratingStatus$2(this, str, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
