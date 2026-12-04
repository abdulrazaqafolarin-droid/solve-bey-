package com.mathsolvenow.panda.ui.ask;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.EncryptUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.LanguageUtils;
import com.blankj.utilcode.util.StringUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.AskMsgStatus;
import com.mathsolvenow.panda.data.model.bean.AskRequestData;
import com.mathsolvenow.panda.data.model.bean.Conversation;
import com.mathsolvenow.panda.data.model.bean.Message;
import com.mathsolvenow.panda.data.model.bean.MessageUiEvent;
import com.mathsolvenow.panda.data.model.bean.StepOrAnswer;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgCommand;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgType;
import com.mathsolvenow.panda.data.repository.local.SolveAskRepository;
import com.mathsolvenow.panda.ui.detail.StreamDataInfoV2;
import com.mathsolvenow.panda.ui.detail.StreamResponseDataV2;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveAskViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010\"\u001a\u00020\b2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\b¢\u0006\u0004\b(\u0010\u0003J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010+\u001a\u0004\u0018\u00010\u000e2\u0006\u0010*\u001a\u00020\u000e¢\u0006\u0004\b+\u0010,J\u001d\u00100\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0014¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\b\u0012\u0004\u0012\u00020-0 ¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0004¢\u0006\u0004\b4\u0010\u0006J\r\u00105\u001a\u00020\u0014¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\b¢\u0006\u0004\b7\u0010\u0003J\u000f\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u0004\u0018\u00010-¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b=\u0010>JI\u0010D\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0006\u0012\u0004\u0018\u00010-0B2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020?0 2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 H\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010I\u001a\u00020H2\u0006\u0010F\u001a\u00020-2\u0006\u0010G\u001a\u00020\u0004H\u0002¢\u0006\u0004\bI\u0010JJ\u001a\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010K\u001a\u00020CH\u0082@¢\u0006\u0004\bM\u0010NJ\u0019\u0010P\u001a\u00020\b2\b\u0010O\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bP\u0010>J\u000f\u0010Q\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010\u0003J\u0017\u0010R\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u0014H\u0002¢\u0006\u0004\bU\u0010\u001bR\u0017\u0010W\u001a\u00020V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR#\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0 0b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020h0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u00020h0k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0018\u0010p\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001a\u0010z\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}¨\u0006~"}, d2 = {"Lcom/mathsolvenow/panda/ui/ask/SolveAskViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "isSolveStreaming", "()Z", "isSendNetWork", "", "getMsgData", "(Ljava/lang/Boolean;)V", "handleNonStepAsk", "", "askMsg", "", "currentConversationId", "addNonStepMessagesToLastConversation", "(Ljava/lang/String;Ljava/lang/Long;)V", "stepTitle", "stepContent", "", "stepLength", "processStepInteraction", "(Ljava/lang/String;Ljava/lang/String;I)V", "messageId", "height", "updateMessageViewLength", "(JI)V", "fastType", "processFastAsk", "(I)V", "timestamp", "", "skipMessage", "sendFollowUpRequest", "(Ljava/lang/Long;Ljava/util/List;)V", "Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;", "streamData", "parseLineData", "(Lcom/mathsolvenow/panda/ui/detail/StreamResponseDataV2;)V", "interruptCurrentStreaming", "saveUnsavedChanges", "curMsgTimestamp", "addAssistantMessagePending", "(J)Ljava/lang/Long;", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "message", "feedback", "setMessageFeedback", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;I)V", "getCurrentConversationMessages", "()Ljava/util/List;", "hasConversations", "getCurrentConversationPendingCount", "()I", "deleteAllConversations", "Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "getLatestConversation", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "getLatestMessage", "()Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "c", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "dbConversations", "targetTimestamp", "Lkotlin/Pair;", "Lcom/mathsolvenow/panda/data/model/bean/AskRequestData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Ljava/lang/Long;Ljava/util/List;)Lkotlin/Pair;", "dbMessage", "isLast", "Lcom/mathsolvenow/panda/data/model/bean/Message;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Z)Lcom/mathsolvenow/panda/data/model/bean/Message;", "requestData", "", "i", "(Lcom/mathsolvenow/panda/data/model/bean/AskRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "errorMsg", "e", "f", "h", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "id", "g", "Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "askData", "Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "getAskData", "()Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "setAskData", "(Lcom/mathsolvenow/panda/ui/ask/AskIntentData;)V", "Landroidx/lifecycle/MutableLiveData;", "conversationsData", "Landroidx/lifecycle/MutableLiveData;", "getConversationsData", "()Landroidx/lifecycle/MutableLiveData;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mathsolvenow/panda/data/model/bean/MessageUiEvent;", "_messageUpdateFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "messageUpdateFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "getMessageUpdateFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "currentTargetMessage", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "Ljava/lang/Long;", "getCurrentConversationId", "()Ljava/lang/Long;", "setCurrentConversationId", "(Ljava/lang/Long;)V", "Lkotlinx/coroutines/Job;", "currentStreamingJob", "Lkotlinx/coroutines/Job;", "MESSAGE_ID_PREFIX", "Ljava/lang/String;", "getMESSAGE_ID_PREFIX", "()Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveAskViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveAskViewModel.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskViewModel\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,885:1\n426#2,11:886\n1#3:897\n1788#4,4:898\n1999#4,14:902\n*S KotlinDebug\n*F\n+ 1 SolveAskViewModel.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskViewModel\n*L\n541#1:886,11\n848#1:898,4\n882#1:902,14\n*E\n"})
public final class SolveAskViewModel extends BaseViewModel {

    @NotNull
    private final String MESSAGE_ID_PREFIX;

    @NotNull
    private final MutableSharedFlow<MessageUiEvent> _messageUpdateFlow;
    public AskIntentData askData;

    @NotNull
    private final MutableLiveData<List<ConversationWithMessages>> conversationsData = new MutableLiveData<>();

    @Nullable
    private Long currentConversationId;

    @Nullable
    private Job currentStreamingJob;

    @Nullable
    private ProblemMessage currentTargetMessage;

    @NotNull
    private final SharedFlow<MessageUiEvent> messageUpdateFlow;

    @NotNull
    private final SolveAskRepository repository;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$addAssistantMessagePending$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$addAssistantMessagePending$1", f = "SolveAskViewModel.kt", i = {}, l = {767, 770}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $curMsgTimestamp;
        final /* synthetic */ Ref.ObjectRef<Long> $messageId;
        Object L$0;
        int label;
        final /* synthetic */ SolveAskViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<Long> objectRef, SolveAskViewModel solveAskViewModel, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$messageId = objectRef;
            this.this$0 = solveAskViewModel;
            this.$curMsgTimestamp = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$messageId, this.this$0, this.$curMsgTimestamp, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objAddAssistantMessagePending;
            Ref.ObjectRef<Long> objectRef;
            Object conversationsWithMessagesByAnswerId;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        Ref.ObjectRef<Long> objectRef2 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objectRef = objectRef2;
                        objAddAssistantMessagePending = obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        conversationsWithMessagesByAnswerId = obj;
                    }
                    this.this$0.getConversationsData().setValue((List) conversationsWithMessagesByAnswerId);
                    SolveAskViewModel.sendFollowUpRequest$default(this.this$0, null, CollectionsKt.listOf(Boxing.boxLong(this.$curMsgTimestamp)), 1, null);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Ref.ObjectRef<Long> objectRef3 = this.$messageId;
                SolveAskRepository repository = this.this$0.getRepository();
                Long currentConversationId = this.this$0.getCurrentConversationId();
                Intrinsics.checkNotNull(currentConversationId);
                long jLongValue = currentConversationId.longValue();
                String questionId = this.this$0.getAskData().getQuestionId();
                String answerId = this.this$0.getAskData().getAnswerId();
                this.L$0 = objectRef3;
                this.label = 1;
                objAddAssistantMessagePending = repository.addAssistantMessagePending(jLongValue, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId, (38 & 16) != 0 ? null : answerId, (38 & 32) != 0 ? -1 : null, this);
                if (objAddAssistantMessagePending == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef3;
                objectRef.element = objAddAssistantMessagePending;
                SolveAskRepository repository2 = this.this$0.getRepository();
                String questionId2 = this.this$0.getAskData().getQuestionId();
                String answerId2 = this.this$0.getAskData().getAnswerId();
                this.L$0 = null;
                this.label = 2;
                conversationsWithMessagesByAnswerId = repository2.getConversationsWithMessagesByAnswerId(questionId2, answerId2, this);
                if (conversationsWithMessagesByAnswerId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.this$0.getConversationsData().setValue((List) conversationsWithMessagesByAnswerId);
                SolveAskViewModel.sendFollowUpRequest$default(this.this$0, null, CollectionsKt.listOf(Boxing.boxLong(this.$curMsgTimestamp)), 1, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$addNonStepMessagesToLastConversation$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$addNonStepMessagesToLastConversation$1", f = "SolveAskViewModel.kt", i = {}, l = {188, PsExtractor.AUDIO_STREAM}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $askMsg;
        final /* synthetic */ Long $currentConversationId;
        int label;
        final /* synthetic */ SolveAskViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l, SolveAskViewModel solveAskViewModel, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentConversationId = l;
            this.this$0 = solveAskViewModel;
            this.$askMsg = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$currentConversationId, this.this$0, this.$askMsg, continuation);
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
                    SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$currentConversationId != null) {
                    SolveAskRepository repository = this.this$0.getRepository();
                    long jLongValue = this.$currentConversationId.longValue();
                    String str = this.$askMsg;
                    int value = ProblemMsgType.InputMsg.getValue();
                    String questionId = this.this$0.getAskData().getQuestionId();
                    String answerId = this.this$0.getAskData().getAnswerId();
                    this.label = 1;
                    if (repository.addUserMessage(jLongValue, str, value, (72 & 8) != 0 ? null : null, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
                SolveAskRepository repository2 = this.this$0.getRepository();
                Long l = this.$currentConversationId;
                Intrinsics.checkNotNull(l);
                long jLongValue2 = l.longValue();
                String questionId2 = this.this$0.getAskData().getQuestionId();
                String answerId2 = this.this$0.getAskData().getAnswerId();
                this.label = 2;
                if (repository2.addAssistantMessagePending(jLongValue2, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId2, (38 & 16) != 0 ? null : answerId2, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$deleteAllConversations$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$deleteAllConversations$1", f = "SolveAskViewModel.kt", i = {}, l = {860}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SolveAskRepository repository = SolveAskViewModel.this.getRepository();
                    String questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                    this.label = 1;
                    if (repository.deleteAllConversationsByQuestionId(questionId, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SolveAskViewModel.this.getConversationsData().setValue(CollectionsKt.emptyList());
                SolveAskViewModel.this.setCurrentConversationId(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$getMsgData$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$getMsgData$1", f = "SolveAskViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Boolean $isSendNetWork;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Boolean bool, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isSendNetWork = bool;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$isSendNetWork, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            ProblemConversation conversation;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SolveAskRepository repository = SolveAskViewModel.this.getRepository();
                    String questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                    String answerId = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.label = 1;
                    obj = repository.getConversationsWithMessagesByAnswerId(questionId, answerId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                List list = (List) obj;
                SolveAskViewModel.this.getConversationsData().setValue(list);
                if (!list.isEmpty()) {
                    SolveAskViewModel solveAskViewModel = SolveAskViewModel.this;
                    ConversationWithMessages conversationWithMessages = (ConversationWithMessages) CollectionsKt.lastOrNull(list);
                    solveAskViewModel.setCurrentConversationId((conversationWithMessages == null || (conversation = conversationWithMessages.getConversation()) == null) ? null : Boxing.boxLong(conversation.getId()));
                }
                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "刷新UI，从数据库中获取追问数据，活跃的对话id isSendNetWork：" + this.$isSendNetWork + " currentConversationId:" + SolveAskViewModel.this.getCurrentConversationId() + " conversations：" + list.size());
                if (Intrinsics.areEqual(this.$isSendNetWork, Boxing.boxBoolean(true))) {
                    SolveAskViewModel.sendFollowUpRequest$default(SolveAskViewModel.this, null, null, 3, null);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$handleNonStepAsk$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$handleNonStepAsk$1", f = "SolveAskViewModel.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!TextUtils.isEmpty(SolveAskViewModel.this.getAskData().getAskMsg())) {
                    SolveAskRepository repository = SolveAskViewModel.this.getRepository();
                    String questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                    String answerId = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.label = 1;
                    obj = repository.getLatestConversationByAnswerId(questionId, answerId, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ProblemConversation problemConversation = (ProblemConversation) obj;
            if (problemConversation == null) {
                SolveAskViewModel solveAskViewModel = SolveAskViewModel.this;
                String askMsg = solveAskViewModel.getAskData().getAskMsg();
                Intrinsics.checkNotNull(askMsg);
                solveAskViewModel.c(askMsg);
            } else {
                SolveAskViewModel solveAskViewModel2 = SolveAskViewModel.this;
                String askMsg2 = solveAskViewModel2.getAskData().getAskMsg();
                Intrinsics.checkNotNull(askMsg2);
                solveAskViewModel2.addNonStepMessagesToLastConversation(askMsg2, Boxing.boxLong(problemConversation.getId()));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$parseLineData$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$parseLineData$1", f = "SolveAskViewModel.kt", i = {}, l = {652}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProblemMessage $targetMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProblemMessage problemMessage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$targetMessage = problemMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$targetMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = SolveAskViewModel.this._messageUpdateFlow;
                ProblemMessage problemMessage = this.$targetMessage;
                MessageUiEvent.AppendContent appendContent = new MessageUiEvent.AppendContent(problemMessage, problemMessage.getContent());
                this.label = 1;
                if (mutableSharedFlow.emit(appendContent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$parseLineData$2, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$parseLineData$2", f = "SolveAskViewModel.kt", i = {}, l = {659}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProblemMessage $targetMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ProblemMessage problemMessage, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$targetMessage = problemMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass2(this.$targetMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = SolveAskViewModel.this._messageUpdateFlow;
                MessageUiEvent.StreamDone streamDone = new MessageUiEvent.StreamDone(this.$targetMessage);
                this.label = 1;
                if (mutableSharedFlow.emit(streamDone, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolveAskViewModel.this.h(this.$targetMessage);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$processFastAsk$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$processFastAsk$1", f = "SolveAskViewModel.kt", i = {2}, l = {290, 293, 318, 321}, m = "invokeSuspend", n = {"conversationId"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $fastType;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$fastType = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$fastType, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00d4 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:50:0x0186, B:15:0x002b, B:47:0x0150, B:16:0x0030, B:30:0x00a6, B:33:0x00bd, B:35:0x00d4, B:43:0x0110, B:37:0x00e4, B:39:0x00ec, B:40:0x00fa, B:42:0x0102, B:17:0x0037, B:25:0x006b, B:27:0x006f, B:32:0x00af, B:20:0x0040, B:22:0x0048), top: B:55:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00e4 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:50:0x0186, B:15:0x002b, B:47:0x0150, B:16:0x0030, B:30:0x00a6, B:33:0x00bd, B:35:0x00d4, B:43:0x0110, B:37:0x00e4, B:39:0x00ec, B:40:0x00fa, B:42:0x0102, B:17:0x0037, B:25:0x006b, B:27:0x006f, B:32:0x00af, B:20:0x0040, B:22:0x0048), top: B:55:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00ec A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:50:0x0186, B:15:0x002b, B:47:0x0150, B:16:0x0030, B:30:0x00a6, B:33:0x00bd, B:35:0x00d4, B:43:0x0110, B:37:0x00e4, B:39:0x00ec, B:40:0x00fa, B:42:0x0102, B:17:0x0037, B:25:0x006b, B:27:0x006f, B:32:0x00af, B:20:0x0040, B:22:0x0048), top: B:55:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:40:0x00fa A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:50:0x0186, B:15:0x002b, B:47:0x0150, B:16:0x0030, B:30:0x00a6, B:33:0x00bd, B:35:0x00d4, B:43:0x0110, B:37:0x00e4, B:39:0x00ec, B:40:0x00fa, B:42:0x0102, B:17:0x0037, B:25:0x006b, B:27:0x006f, B:32:0x00af, B:20:0x0040, B:22:0x0048), top: B:55:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0102 A[Catch: Exception -> 0x001c, TryCatch #0 {Exception -> 0x001c, blocks: (B:8:0x0017, B:50:0x0186, B:15:0x002b, B:47:0x0150, B:16:0x0030, B:30:0x00a6, B:33:0x00bd, B:35:0x00d4, B:43:0x0110, B:37:0x00e4, B:39:0x00ec, B:40:0x00fa, B:42:0x0102, B:17:0x0037, B:25:0x006b, B:27:0x006f, B:32:0x00af, B:20:0x0040, B:22:0x0048), top: B:55:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:45:0x014d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x014e  */
        /* JADX WARN: Code duplicated, block: B:49:0x0185 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            Long currentConversationId;
            Object latestConversationByAnswerId;
            Object objCreateNewConversation;
            Long l;
            int value;
            String string;
            int i;
            int i2;
            String str;
            SolveAskRepository repository;
            long jLongValue;
            Integer numBoxInt;
            String questionId;
            String answerId;
            Long l2;
            SolveAskRepository repository2;
            long jLongValue2;
            String questionId2;
            String answerId2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    currentConversationId = SolveAskViewModel.this.getCurrentConversationId();
                    if (currentConversationId == null) {
                        SolveAskRepository repository3 = SolveAskViewModel.this.getRepository();
                        String questionId3 = SolveAskViewModel.this.getAskData().getQuestionId();
                        String answerId3 = SolveAskViewModel.this.getAskData().getAnswerId();
                        this.label = 1;
                        latestConversationByAnswerId = repository3.getLatestConversationByAnswerId(questionId3, answerId3, this);
                        if (latestConversationByAnswerId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    l = currentConversationId;
                    value = ProblemMsgType.FastWrongStepMsg.getValue();
                    string = StringUtils.getString(R.string.ask_fast_wrong_step);
                    i = this.$fastType;
                    if (i == ProblemMsgCommand.ExplainStep.getValue()) {
                        value = ProblemMsgType.FastExplainMsg.getValue();
                        string = StringUtils.getString(R.string.ask_fast_explain_step);
                    } else if (i == ProblemMsgCommand.MoreConcise.getValue()) {
                        value = ProblemMsgType.InputMsg.getValue();
                        string = StringUtils.getString(R.string.simplify);
                    } else if (i == ProblemMsgCommand.MoreDetailed.getValue()) {
                        value = ProblemMsgType.InputMsg.getValue();
                        string = StringUtils.getString(R.string.more_detailed);
                    }
                    i2 = value;
                    str = string;
                    repository = SolveAskViewModel.this.getRepository();
                    jLongValue = l.longValue();
                    Intrinsics.checkNotNull(str);
                    numBoxInt = Boxing.boxInt(this.$fastType);
                    questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                    answerId = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.L$0 = l;
                    this.label = 3;
                    if (repository.addUserMessage(jLongValue, str, i2, (72 & 8) != 0 ? null : numBoxInt, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    l2 = l;
                    repository2 = SolveAskViewModel.this.getRepository();
                    jLongValue2 = l2.longValue();
                    questionId2 = SolveAskViewModel.this.getAskData().getQuestionId();
                    answerId2 = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.L$0 = null;
                    this.label = 4;
                    if (repository2.addAssistantMessagePending(jLongValue2, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId2, (38 & 16) != 0 ? null : answerId2, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    SolveAskViewModel.getMsgData$default(SolveAskViewModel.this, null, 1, null);
                    return Unit.INSTANCE;
                }
                if (i3 == 1) {
                    ResultKt.throwOnFailure(obj);
                    latestConversationByAnswerId = obj;
                } else if (i3 == 2) {
                    ResultKt.throwOnFailure(obj);
                    objCreateNewConversation = obj;
                    currentConversationId = (Long) objCreateNewConversation;
                    SolveAskViewModel.this.setCurrentConversationId(currentConversationId);
                    l = currentConversationId;
                    value = ProblemMsgType.FastWrongStepMsg.getValue();
                    string = StringUtils.getString(R.string.ask_fast_wrong_step);
                    i = this.$fastType;
                    if (i == ProblemMsgCommand.ExplainStep.getValue()) {
                        value = ProblemMsgType.FastExplainMsg.getValue();
                        string = StringUtils.getString(R.string.ask_fast_explain_step);
                    } else if (i == ProblemMsgCommand.MoreConcise.getValue()) {
                        value = ProblemMsgType.InputMsg.getValue();
                        string = StringUtils.getString(R.string.simplify);
                    } else if (i == ProblemMsgCommand.MoreDetailed.getValue()) {
                        value = ProblemMsgType.InputMsg.getValue();
                        string = StringUtils.getString(R.string.more_detailed);
                    }
                    i2 = value;
                    str = string;
                    repository = SolveAskViewModel.this.getRepository();
                    jLongValue = l.longValue();
                    Intrinsics.checkNotNull(str);
                    numBoxInt = Boxing.boxInt(this.$fastType);
                    questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                    answerId = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.L$0 = l;
                    this.label = 3;
                    if (repository.addUserMessage(jLongValue, str, i2, (72 & 8) != 0 ? null : numBoxInt, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    l2 = l;
                    repository2 = SolveAskViewModel.this.getRepository();
                    jLongValue2 = l2.longValue();
                    questionId2 = SolveAskViewModel.this.getAskData().getQuestionId();
                    answerId2 = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.L$0 = null;
                    this.label = 4;
                    if (repository2.addAssistantMessagePending(jLongValue2, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId2, (38 & 16) != 0 ? null : answerId2, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i3 == 3) {
                    l2 = (Long) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    repository2 = SolveAskViewModel.this.getRepository();
                    jLongValue2 = l2.longValue();
                    questionId2 = SolveAskViewModel.this.getAskData().getQuestionId();
                    answerId2 = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.L$0 = null;
                    this.label = 4;
                    if (repository2.addAssistantMessagePending(jLongValue2, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId2, (38 & 16) != 0 ? null : answerId2, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                SolveAskViewModel.getMsgData$default(SolveAskViewModel.this, null, 1, null);
                return Unit.INSTANCE;
                ProblemConversation problemConversation = (ProblemConversation) latestConversationByAnswerId;
                if (problemConversation == null) {
                    SolveAskRepository repository4 = SolveAskViewModel.this.getRepository();
                    String questionId4 = SolveAskViewModel.this.getAskData().getQuestionId();
                    String answerId4 = SolveAskViewModel.this.getAskData().getAnswerId();
                    this.label = 2;
                    objCreateNewConversation = repository4.createNewConversation(questionId4, (124 & 2) != 0 ? null : answerId4, (124 & 4) != 0 ? null : null, (124 & 8) != 0 ? null : null, (124 & 16) != 0 ? null : null, (124 & 32) != 0 ? null : null, (124 & 64) != 0 ? null : null, this);
                    if (objCreateNewConversation == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    currentConversationId = (Long) objCreateNewConversation;
                    SolveAskViewModel.this.setCurrentConversationId(currentConversationId);
                } else {
                    currentConversationId = Boxing.boxLong(problemConversation.getId());
                    SolveAskViewModel.this.setCurrentConversationId(currentConversationId);
                }
                l = currentConversationId;
                value = ProblemMsgType.FastWrongStepMsg.getValue();
                string = StringUtils.getString(R.string.ask_fast_wrong_step);
                i = this.$fastType;
                if (i == ProblemMsgCommand.ExplainStep.getValue()) {
                    value = ProblemMsgType.FastExplainMsg.getValue();
                    string = StringUtils.getString(R.string.ask_fast_explain_step);
                } else if (i == ProblemMsgCommand.MoreConcise.getValue()) {
                    value = ProblemMsgType.InputMsg.getValue();
                    string = StringUtils.getString(R.string.simplify);
                } else if (i == ProblemMsgCommand.MoreDetailed.getValue()) {
                    value = ProblemMsgType.InputMsg.getValue();
                    string = StringUtils.getString(R.string.more_detailed);
                }
                i2 = value;
                str = string;
                repository = SolveAskViewModel.this.getRepository();
                jLongValue = l.longValue();
                Intrinsics.checkNotNull(str);
                numBoxInt = Boxing.boxInt(this.$fastType);
                questionId = SolveAskViewModel.this.getAskData().getQuestionId();
                answerId = SolveAskViewModel.this.getAskData().getAnswerId();
                this.L$0 = l;
                this.label = 3;
                if (repository.addUserMessage(jLongValue, str, i2, (72 & 8) != 0 ? null : numBoxInt, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                l2 = l;
                repository2 = SolveAskViewModel.this.getRepository();
                jLongValue2 = l2.longValue();
                questionId2 = SolveAskViewModel.this.getAskData().getQuestionId();
                answerId2 = SolveAskViewModel.this.getAskData().getAnswerId();
                this.L$0 = null;
                this.label = 4;
                if (repository2.addAssistantMessagePending(jLongValue2, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId2, (38 & 16) != 0 ? null : answerId2, (38 & 32) != 0 ? -1 : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SolveAskViewModel.getMsgData$default(SolveAskViewModel.this, null, 1, null);
                return Unit.INSTANCE;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$processStepInteraction$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$processStepInteraction$1", f = "SolveAskViewModel.kt", i = {0, 0, 1, 3, 4, 5}, l = {215, 224, 227, 232, 244, 247, 250}, m = "invokeSuspend", n = {"combinedStepContent", "newStepKey", "conversationId", "combinedStepContent", "conversationId", "conversationId"}, s = {"L$0", "L$1", "J$0", "L$0", "J$0", "J$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $stepContent;
        final /* synthetic */ int $stepLength;
        final /* synthetic */ String $stepTitle;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SolveAskViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, SolveAskViewModel solveAskViewModel, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$stepTitle = str;
            this.$stepContent = str2;
            this.this$0 = solveAskViewModel;
            this.$stepLength = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$stepTitle, this.$stepContent, this.this$0, this.$stepLength, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x014e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:45:0x0183 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:6:0x001a, B:62:0x0267, B:63:0x026c, B:11:0x0026, B:59:0x023b, B:14:0x002e, B:55:0x01f6, B:17:0x0038, B:51:0x01a1, B:18:0x0040, B:42:0x014f, B:21:0x004b, B:39:0x0123, B:24:0x005b, B:31:0x00ba, B:33:0x00be, B:35:0x00c8, B:43:0x0156, B:45:0x0183, B:47:0x0189, B:28:0x0066), top: B:68:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0188  */
        /* JADX WARN: Code duplicated, block: B:49:0x019f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:53:0x01f3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:54:0x01f4  */
        /* JADX WARN: Code duplicated, block: B:57:0x0238 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0239  */
        /* JADX WARN: Code duplicated, block: B:61:0x0266 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            String str;
            String lowerCase;
            Object latestConversationByAnswerId;
            String str2;
            String str3;
            ProblemConversation problemConversation;
            List list;
            int size;
            Object objCreateNewConversation;
            String str4;
            long j;
            Object objAddAssistantMessagePending;
            long jLongValue;
            SolveAskRepository repository;
            int value;
            String questionId;
            String answerId;
            Integer numBoxInt;
            long j2;
            SolveAskRepository repository2;
            String string;
            int value2;
            String questionId2;
            String answerId2;
            long j3;
            long j4;
            Object objAddAssistantMessagePending2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        str = this.$stepTitle + "\n" + this.$stepContent;
                        String strEncryptMD5ToString = EncryptUtils.encryptMD5ToString(str);
                        Intrinsics.checkNotNullExpressionValue(strEncryptMD5ToString, "encryptMD5ToString(...)");
                        lowerCase = strEncryptMD5ToString.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        SolveAskRepository repository3 = this.this$0.getRepository();
                        String questionId3 = this.this$0.getAskData().getQuestionId();
                        String answerId3 = this.this$0.getAskData().getAnswerId();
                        this.L$0 = str;
                        this.L$1 = lowerCase;
                        this.label = 1;
                        latestConversationByAnswerId = repository3.getLatestConversationByAnswerId(questionId3, answerId3, this);
                        if (latestConversationByAnswerId == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str2 = lowerCase;
                        str3 = str;
                        problemConversation = (ProblemConversation) latestConversationByAnswerId;
                        if (problemConversation == null && Intrinsics.areEqual(problemConversation.getStepKey(), str2)) {
                            long id = problemConversation.getId();
                            this.this$0.setCurrentConversationId(Boxing.boxLong(id));
                            SolveAskRepository repository4 = this.this$0.getRepository();
                            String string2 = KtxKt.getAppContext().getString(R.string.explain_step);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            int value3 = ProblemMsgType.FollowExplainStep.getValue();
                            String questionId4 = this.this$0.getAskData().getQuestionId();
                            String answerId4 = this.this$0.getAskData().getAnswerId();
                            this.L$0 = null;
                            this.L$1 = null;
                            this.J$0 = id;
                            this.label = 2;
                            if (repository4.addUserMessage(id, string2, value3, (72 & 8) != 0 ? null : null, questionId4, (72 & 32) != 0 ? null : answerId4, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            j = id;
                            SolveAskRepository repository5 = this.this$0.getRepository();
                            String questionId5 = this.this$0.getAskData().getQuestionId();
                            String answerId5 = this.this$0.getAskData().getAnswerId();
                            this.label = 3;
                            objAddAssistantMessagePending = repository5.addAssistantMessagePending(j, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId5, (38 & 16) != 0 ? null : answerId5, (38 & 32) != 0 ? -1 : null, this);
                            if (objAddAssistantMessagePending == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ((Number) objAddAssistantMessagePending).longValue();
                            SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                            return Unit.INSTANCE;
                        }
                        SolveAskRepository repository6 = this.this$0.getRepository();
                        String questionId6 = this.this$0.getAskData().getQuestionId();
                        String answerId6 = this.this$0.getAskData().getAnswerId();
                        String str5 = this.$stepContent;
                        list = (List) this.this$0.getConversationsData().getValue();
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        Integer numBoxInt2 = Boxing.boxInt(size + 1);
                        String str6 = this.$stepTitle;
                        this.L$0 = str3;
                        this.L$1 = null;
                        this.label = 4;
                        objCreateNewConversation = repository6.createNewConversation(questionId6, answerId6, str2, str5, "step", numBoxInt2, str6, this);
                        if (objCreateNewConversation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str3;
                        jLongValue = ((Number) objCreateNewConversation).longValue();
                        this.this$0.setCurrentConversationId(Boxing.boxLong(jLongValue));
                        repository = this.this$0.getRepository();
                        value = ProblemMsgType.StepMsg.getValue();
                        questionId = this.this$0.getAskData().getQuestionId();
                        answerId = this.this$0.getAskData().getAnswerId();
                        numBoxInt = Boxing.boxInt(this.$stepLength);
                        this.L$0 = null;
                        this.J$0 = jLongValue;
                        this.label = 5;
                        if (repository.addUserMessage(jLongValue, str4, value, (72 & 8) != 0 ? null : null, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jLongValue;
                        repository2 = this.this$0.getRepository();
                        string = KtxKt.getAppContext().getString(R.string.explain_step);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        value2 = ProblemMsgType.FollowExplainStep.getValue();
                        questionId2 = this.this$0.getAskData().getQuestionId();
                        answerId2 = this.this$0.getAskData().getAnswerId();
                        this.J$0 = j2;
                        this.label = 6;
                        j3 = j2;
                        if (repository2.addUserMessage(j2, string, value2, (72 & 8) != 0 ? null : null, questionId2, (72 & 32) != 0 ? null : answerId2, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j4 = j3;
                        SolveAskRepository repository7 = this.this$0.getRepository();
                        String questionId7 = this.this$0.getAskData().getQuestionId();
                        String answerId7 = this.this$0.getAskData().getAnswerId();
                        this.label = 7;
                        objAddAssistantMessagePending2 = repository7.addAssistantMessagePending(j4, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId7, (38 & 16) != 0 ? null : answerId7, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 1:
                        lowerCase = (String) this.L$1;
                        str = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        latestConversationByAnswerId = obj;
                        str2 = lowerCase;
                        str3 = str;
                        problemConversation = (ProblemConversation) latestConversationByAnswerId;
                        if (problemConversation == null) {
                            break;
                        }
                        SolveAskRepository repository8 = this.this$0.getRepository();
                        String questionId8 = this.this$0.getAskData().getQuestionId();
                        String answerId8 = this.this$0.getAskData().getAnswerId();
                        String str7 = this.$stepContent;
                        list = (List) this.this$0.getConversationsData().getValue();
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 0;
                        }
                        Integer numBoxInt3 = Boxing.boxInt(size + 1);
                        String str8 = this.$stepTitle;
                        this.L$0 = str3;
                        this.L$1 = null;
                        this.label = 4;
                        objCreateNewConversation = repository8.createNewConversation(questionId8, answerId8, str2, str7, "step", numBoxInt3, str8, this);
                        if (objCreateNewConversation == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str4 = str3;
                        jLongValue = ((Number) objCreateNewConversation).longValue();
                        this.this$0.setCurrentConversationId(Boxing.boxLong(jLongValue));
                        repository = this.this$0.getRepository();
                        value = ProblemMsgType.StepMsg.getValue();
                        questionId = this.this$0.getAskData().getQuestionId();
                        answerId = this.this$0.getAskData().getAnswerId();
                        numBoxInt = Boxing.boxInt(this.$stepLength);
                        this.L$0 = null;
                        this.J$0 = jLongValue;
                        this.label = 5;
                        if (repository.addUserMessage(jLongValue, str4, value, (72 & 8) != 0 ? null : null, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jLongValue;
                        repository2 = this.this$0.getRepository();
                        string = KtxKt.getAppContext().getString(R.string.explain_step);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        value2 = ProblemMsgType.FollowExplainStep.getValue();
                        questionId2 = this.this$0.getAskData().getQuestionId();
                        answerId2 = this.this$0.getAskData().getAnswerId();
                        this.J$0 = j2;
                        this.label = 6;
                        j3 = j2;
                        if (repository2.addUserMessage(j2, string, value2, (72 & 8) != 0 ? null : null, questionId2, (72 & 32) != 0 ? null : answerId2, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j4 = j3;
                        SolveAskRepository repository9 = this.this$0.getRepository();
                        String questionId9 = this.this$0.getAskData().getQuestionId();
                        String answerId9 = this.this$0.getAskData().getAnswerId();
                        this.label = 7;
                        objAddAssistantMessagePending2 = repository9.addAssistantMessagePending(j4, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId9, (38 & 16) != 0 ? null : answerId9, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 2:
                        long j5 = this.J$0;
                        ResultKt.throwOnFailure(obj);
                        j = j5;
                        SolveAskRepository repository10 = this.this$0.getRepository();
                        String questionId10 = this.this$0.getAskData().getQuestionId();
                        String answerId10 = this.this$0.getAskData().getAnswerId();
                        this.label = 3;
                        objAddAssistantMessagePending = repository10.addAssistantMessagePending(j, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId10, (38 & 16) != 0 ? null : answerId10, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 3:
                        ResultKt.throwOnFailure(obj);
                        objAddAssistantMessagePending = obj;
                        ((Number) objAddAssistantMessagePending).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 4:
                        String str9 = (String) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        str4 = str9;
                        objCreateNewConversation = obj;
                        jLongValue = ((Number) objCreateNewConversation).longValue();
                        this.this$0.setCurrentConversationId(Boxing.boxLong(jLongValue));
                        repository = this.this$0.getRepository();
                        value = ProblemMsgType.StepMsg.getValue();
                        questionId = this.this$0.getAskData().getQuestionId();
                        answerId = this.this$0.getAskData().getAnswerId();
                        numBoxInt = Boxing.boxInt(this.$stepLength);
                        this.L$0 = null;
                        this.J$0 = jLongValue;
                        this.label = 5;
                        if (repository.addUserMessage(jLongValue, str4, value, (72 & 8) != 0 ? null : null, questionId, (72 & 32) != 0 ? null : answerId, (72 & 64) != 0 ? -1 : numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j2 = jLongValue;
                        repository2 = this.this$0.getRepository();
                        string = KtxKt.getAppContext().getString(R.string.explain_step);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        value2 = ProblemMsgType.FollowExplainStep.getValue();
                        questionId2 = this.this$0.getAskData().getQuestionId();
                        answerId2 = this.this$0.getAskData().getAnswerId();
                        this.J$0 = j2;
                        this.label = 6;
                        j3 = j2;
                        if (repository2.addUserMessage(j2, string, value2, (72 & 8) != 0 ? null : null, questionId2, (72 & 32) != 0 ? null : answerId2, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j4 = j3;
                        SolveAskRepository repository11 = this.this$0.getRepository();
                        String questionId11 = this.this$0.getAskData().getQuestionId();
                        String answerId11 = this.this$0.getAskData().getAnswerId();
                        this.label = 7;
                        objAddAssistantMessagePending2 = repository11.addAssistantMessagePending(j4, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId11, (38 & 16) != 0 ? null : answerId11, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 5:
                        long j6 = this.J$0;
                        ResultKt.throwOnFailure(obj);
                        j2 = j6;
                        repository2 = this.this$0.getRepository();
                        string = KtxKt.getAppContext().getString(R.string.explain_step);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        value2 = ProblemMsgType.FollowExplainStep.getValue();
                        questionId2 = this.this$0.getAskData().getQuestionId();
                        answerId2 = this.this$0.getAskData().getAnswerId();
                        this.J$0 = j2;
                        this.label = 6;
                        j3 = j2;
                        if (repository2.addUserMessage(j2, string, value2, (72 & 8) != 0 ? null : null, questionId2, (72 & 32) != 0 ? null : answerId2, (72 & 64) != 0 ? -1 : null, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        j4 = j3;
                        SolveAskRepository repository12 = this.this$0.getRepository();
                        String questionId12 = this.this$0.getAskData().getQuestionId();
                        String answerId12 = this.this$0.getAskData().getAnswerId();
                        this.label = 7;
                        objAddAssistantMessagePending2 = repository12.addAssistantMessagePending(j4, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId12, (38 & 16) != 0 ? null : answerId12, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 6:
                        long j7 = this.J$0;
                        ResultKt.throwOnFailure(obj);
                        j4 = j7;
                        SolveAskRepository repository13 = this.this$0.getRepository();
                        String questionId13 = this.this$0.getAskData().getQuestionId();
                        String answerId13 = this.this$0.getAskData().getAnswerId();
                        this.label = 7;
                        objAddAssistantMessagePending2 = repository13.addAssistantMessagePending(j4, (38 & 2) != 0 ? ProblemMsgType.ServerMsg.getValue() : 0, (38 & 4) != 0 ? "" : null, questionId13, (38 & 16) != 0 ? null : answerId13, (38 & 32) != 0 ? -1 : null, this);
                        if (objAddAssistantMessagePending2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    case 7:
                        ResultKt.throwOnFailure(obj);
                        objAddAssistantMessagePending2 = obj;
                        ((Number) objAddAssistantMessagePending2).longValue();
                        SolveAskViewModel.getMsgData$default(this.this$0, null, 1, null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$saveUnsavedChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$saveUnsavedChanges$1", f = "SolveAskViewModel.kt", i = {0, 0}, l = {732, 734, 736}, m = "invokeSuspend", n = {"newData", "independentRepository"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ProblemMessage $messageToSave;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProblemMessage problemMessage, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$messageToSave = problemMessage;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$messageToSave, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object messageById;
            ProblemMessage problemMessage;
            SolveAskRepository solveAskRepository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        solveAskRepository = (SolveAskRepository) this.L$1;
                        ProblemMessage problemMessage2 = (ProblemMessage) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        problemMessage = problemMessage2;
                        messageById = obj;
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                int status = AskMsgStatus.Interrupted.getStatus();
                ProblemMessage problemMessage3 = this.$messageToSave;
                ProblemMessage problemMessageCopy = problemMessage3.copy((7807 & 1) != 0 ? problemMessage3.id : 0L, (7807 & 2) != 0 ? problemMessage3.conversationId : 0L, (7807 & 4) != 0 ? problemMessage3.questionId : null, (7807 & 8) != 0 ? problemMessage3.answerId : null, (7807 & 16) != 0 ? problemMessage3.content : null, (7807 & 32) != 0 ? problemMessage3.msgType : 0, (7807 & 64) != 0 ? problemMessage3.role : null, (7807 & 128) != 0 ? problemMessage3.status : 2, (7807 & 256) != 0 ? problemMessage3.localStatus : status, (7807 & 512) != 0 ? problemMessage3.command : null, (7807 & 1024) != 0 ? problemMessage3.timestamp : 0L, (7807 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? problemMessage3.feedback : null, (7807 & 4096) != 0 ? problemMessage3.viewLength : null);
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo("SaveMessage", "消息保存: " + problemMessageCopy);
                SolveAskRepository solveAskRepository2 = new SolveAskRepository(AppDatabase.INSTANCE.getDatabase().problemMessageDao());
                logUtils.debugInfo("SaveMessage", "消息保存成功: " + problemMessageCopy.getId());
                long id = problemMessageCopy.getId();
                this.L$0 = problemMessageCopy;
                this.L$1 = solveAskRepository2;
                this.label = 1;
                messageById = solveAskRepository2.getMessageById(id, this);
                if (messageById == coroutine_suspended) {
                    return coroutine_suspended;
                }
                problemMessage = problemMessageCopy;
                solveAskRepository = solveAskRepository2;
                if (((ProblemMessage) messageById) != null) {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (solveAskRepository.updateMessage(problemMessage, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 3;
                    if (solveAskRepository.insertMessage(problemMessage, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SaveMessage", "消息保存失败: " + e.getMessage());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$sendFollowUpRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$sendFollowUpRequest$1", f = "SolveAskViewModel.kt", i = {0}, l = {363}, m = "invokeSuspend", n = {"requestData"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nSolveAskViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveAskViewModel.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskViewModel$sendFollowUpRequest$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,885:1\n543#2,6:886\n*S KotlinDebug\n*F\n+ 1 SolveAskViewModel.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskViewModel$sendFollowUpRequest$1\n*L\n359#1:886,6\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Long> $skipMessage;
        final /* synthetic */ Long $timestamp;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$sendFollowUpRequest$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: SolveAskViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$sendFollowUpRequest$1$3", f = "SolveAskViewModel.kt", i = {}, l = {369}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AskRequestData $requestData;
            int label;
            final /* synthetic */ SolveAskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SolveAskViewModel solveAskViewModel, AskRequestData askRequestData, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = solveAskViewModel;
                this.$requestData = askRequestData;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.this$0, this.$requestData, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SolveAskViewModel solveAskViewModel = this.this$0;
                        AskRequestData askRequestData = this.$requestData;
                        this.label = 1;
                        if (solveAskViewModel.i(askRequestData, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (CancellationException unused) {
                    this.this$0.currentTargetMessage = null;
                    this.this$0.f();
                } catch (Exception e) {
                    this.this$0.e(e.toString());
                    this.this$0.currentTargetMessage = null;
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Long l, List<Long> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$timestamp = l;
            this.$skipMessage = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$timestamp, this.$skipMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            AskRequestData askRequestData;
            AskRequestData askRequestData2;
            ProblemMessage problemMessage;
            List<ProblemMessage> messages;
            ProblemMessage problemMessagePrevious;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) SolveAskViewModel.this.getConversationsData().getValue();
                    List list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        Pair pairB = SolveAskViewModel.this.b(list, this.$timestamp, this.$skipMessage);
                        askRequestData = (AskRequestData) pairB.component1();
                        ProblemMessage problemMessage2 = (ProblemMessage) pairB.component2();
                        SolveAskViewModel.this.currentTargetMessage = problemMessage2;
                        LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "发起请求， foundMessage：" + problemMessage2);
                        if (SolveAskViewModel.this.currentTargetMessage == null) {
                            SolveAskViewModel solveAskViewModel = SolveAskViewModel.this;
                            ConversationWithMessages conversationWithMessages = (ConversationWithMessages) CollectionsKt.lastOrNull(list);
                            if (conversationWithMessages == null || (messages = conversationWithMessages.getMessages()) == null) {
                                problemMessage = null;
                            } else {
                                ListIterator<ProblemMessage> listIterator = messages.listIterator(messages.size());
                                while (true) {
                                    if (!listIterator.hasPrevious()) {
                                        problemMessagePrevious = null;
                                        break;
                                    }
                                    problemMessagePrevious = listIterator.previous();
                                    ProblemMessage problemMessage3 = problemMessagePrevious;
                                    if (Intrinsics.areEqual(problemMessage3.getRole(), "assistant") && problemMessage3.getStatus() == 1) {
                                        break;
                                    }
                                }
                                problemMessage = problemMessagePrevious;
                            }
                            solveAskViewModel.currentTargetMessage = problemMessage;
                        }
                        ProblemMessage problemMessage4 = SolveAskViewModel.this.currentTargetMessage;
                        if (problemMessage4 != null) {
                            MutableSharedFlow mutableSharedFlow = SolveAskViewModel.this._messageUpdateFlow;
                            MessageUiEvent.StartRequest startRequest = new MessageUiEvent.StartRequest(problemMessage4);
                            this.L$0 = askRequestData;
                            this.label = 1;
                            if (mutableSharedFlow.emit(startRequest, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            askRequestData2 = askRequestData;
                        }
                        SolveAskViewModel solveAskViewModel2 = SolveAskViewModel.this;
                        solveAskViewModel2.currentStreamingJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel2), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(SolveAskViewModel.this, askRequestData, null), 3, (Object) null);
                        return Unit.INSTANCE;
                    }
                    LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "没有对话，无法发送请求");
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                askRequestData2 = (AskRequestData) this.L$0;
                ResultKt.throwOnFailure(obj);
                askRequestData = askRequestData2;
                SolveAskViewModel solveAskViewModel3 = SolveAskViewModel.this;
                solveAskViewModel3.currentStreamingJob = BuildersKt.launch$default(ViewModelKt.getViewModelScope(solveAskViewModel3), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(SolveAskViewModel.this, askRequestData, null), 3, (Object) null);
            } catch (Exception e) {
                e.printStackTrace();
                SolveAskViewModel.this.currentTargetMessage = null;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$setMessageFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$setMessageFeedback$1", f = "SolveAskViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $feedback;
        final /* synthetic */ ProblemMessage $message;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$setMessageFeedback$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SolveAskViewModel.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$setMessageFeedback$1$1", f = "SolveAskViewModel.kt", i = {}, l = {794}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00341 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
            final /* synthetic */ ConversationWithMessages $conversation;
            final /* synthetic */ int $feedback;
            final /* synthetic */ ProblemMessage $message;
            int label;
            final /* synthetic */ SolveAskViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00341(ConversationWithMessages conversationWithMessages, SolveAskViewModel solveAskViewModel, ProblemMessage problemMessage, int i, Continuation<? super C00341> continuation) {
                super(1, continuation);
                this.$conversation = conversationWithMessages;
                this.this$0 = solveAskViewModel;
                this.$message = problemMessage;
                this.$feedback = i;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00341(this.$conversation, this.this$0, this.$message, this.$feedback, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                String conversationTime;
                ProblemConversation conversation;
                String conversationTime2;
                ProblemConversation conversation2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ApiService apiService = ApiServiceKt.getApiService();
                    ConversationWithMessages conversationWithMessages = this.$conversation;
                    String str = "";
                    if (conversationWithMessages == null || (conversation2 = conversationWithMessages.getConversation()) == null || (conversationTime = conversation2.getConversationTime()) == null) {
                        conversationTime = "";
                    }
                    Pair pair = TuplesKt.to("sessionId", conversationTime);
                    Pair pair2 = TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.this$0.getAskData().getQuestionId());
                    ConversationWithMessages conversationWithMessages2 = this.$conversation;
                    if (conversationWithMessages2 != null && (conversation = conversationWithMessages2.getConversation()) != null && (conversationTime2 = conversation.getConversationTime()) != null) {
                        str = conversationTime2;
                    }
                    Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to("conversationId", str), TuplesKt.to("messageId", this.this$0.getMESSAGE_ID_PREFIX() + this.$message.getTimestamp()), TuplesKt.to("feedback", Boxing.boxInt(this.$feedback))}));
                    this.label = 1;
                    obj = apiService.askFeedBack(mapAddCommonParts, this);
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

            public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProblemMessage problemMessage, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$message = problemMessage;
            this.$feedback = i;
        }

        public static final Unit d(SolveAskViewModel solveAskViewModel, ProblemMessage problemMessage, int i, Map map) {
            solveAskViewModel.g(problemMessage.getId(), i);
            return Unit.INSTANCE;
        }

        public static final Unit e(AppException appException) {
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$message, this.$feedback, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                List list = (List) SolveAskViewModel.this.getConversationsData().getValue();
                Object obj2 = null;
                if (list != null) {
                    ProblemMessage problemMessage = this.$message;
                    for (Object obj3 : list) {
                        if (((ConversationWithMessages) obj3).getConversation().getId() == problemMessage.getConversationId()) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    obj2 = (ConversationWithMessages) obj2;
                }
                SolveAskViewModel solveAskViewModel = SolveAskViewModel.this;
                C00341 c00341 = new C00341(obj2, solveAskViewModel, this.$message, this.$feedback, null);
                final SolveAskViewModel solveAskViewModel2 = SolveAskViewModel.this;
                final ProblemMessage problemMessage2 = this.$message;
                final int i = this.$feedback;
                BaseViewModelExtKt.request$default(solveAskViewModel, c00341, new Function1() { // from class: com.mathsolvenow.panda.ui.ask.z
                    public final Object invoke(Object obj4) {
                        return SolveAskViewModel.AnonymousClass1.d(solveAskViewModel2, problemMessage2, i, (Map) obj4);
                    }
                }, new Function1() { // from class: com.mathsolvenow.panda.ui.ask.a0
                    public final Object invoke(Object obj4) {
                        return SolveAskViewModel.AnonymousClass1.e((AppException) obj4);
                    }
                }, false, null, 24, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$updateMessageViewLength$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskViewModel$updateMessageViewLength$1", f = "SolveAskViewModel.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $height;
        final /* synthetic */ long $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$messageId = j;
            this.$height = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskViewModel.this.new AnonymousClass1(this.$messageId, this.$height, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SolveAskRepository repository = SolveAskViewModel.this.getRepository();
                    long j = this.$messageId;
                    int i2 = this.$height;
                    this.label = 1;
                    if (repository.setMessageLength(j, i2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "数据库更新消息高度成功: messageId=" + this.$messageId + ", height=" + this.$height);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "数据库更新消息高度失败: " + e.getMessage());
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SolveAskViewModel() {
        MutableSharedFlow<MessageUiEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._messageUpdateFlow = mutableSharedFlowMutableSharedFlow$default;
        this.messageUpdateFlow = mutableSharedFlowMutableSharedFlow$default;
        this.MESSAGE_ID_PREFIX = "message_";
        this.repository = new SolveAskRepository(AppDatabase.INSTANCE.getDatabase().problemMessageDao());
    }

    public static /* synthetic */ void getMsgData$default(SolveAskViewModel solveAskViewModel, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = Boolean.TRUE;
        }
        solveAskViewModel.getMsgData(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendFollowUpRequest$default(SolveAskViewModel solveAskViewModel, Long l, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            list = null;
        }
        solveAskViewModel.sendFollowUpRequest(l, list);
    }

    @Nullable
    public final Long addAssistantMessagePending(long curMsgTimestamp) {
        if (this.currentConversationId == null) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(objectRef, this, curMsgTimestamp, null), 3, (Object) null);
        return (Long) objectRef.element;
    }

    public final void addNonStepMessagesToLastConversation(@NotNull String askMsg, @Nullable Long currentConversationId) {
        Intrinsics.checkNotNullParameter(askMsg, "askMsg");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(currentConversationId, this, askMsg, null), 3, (Object) null);
    }

    public final Pair<AskRequestData, ProblemMessage> b(List<ConversationWithMessages> dbConversations, Long targetTimestamp, List<Long> skipMessage) {
        String userId;
        StepOrAnswer stepOrAnswer;
        ArrayList arrayList = new ArrayList();
        ProblemMessage problemMessage = null;
        for (ConversationWithMessages conversationWithMessages : dbConversations) {
            ArrayList arrayList2 = new ArrayList();
            List<ProblemMessage> messages = conversationWithMessages.getMessages();
            List<ProblemMessage> list = messages;
            if (list.isEmpty() || ProblemMsgType.INSTANCE.fromValue(Integer.valueOf(((ProblemMessage) CollectionsKt.first(messages)).getMsgType())) != ProblemMsgType.StepMsg) {
                int size = list.size();
                int i = 0;
                while (i < size) {
                    ProblemMessage problemMessage2 = messages.get(i);
                    if (skipMessage == null || !skipMessage.contains(Long.valueOf(problemMessage2.getTimestamp()))) {
                        boolean z = targetTimestamp != null && problemMessage2.getTimestamp() == targetTimestamp.longValue();
                        arrayList2.add(d(problemMessage2, z || i == messages.size() - 1));
                        if (z) {
                            problemMessage = problemMessage2;
                            break;
                        }
                    }
                    i++;
                }
            } else {
                arrayList2.add(new Message(((ProblemMessage) CollectionsKt.first(messages)).getCommand(), "<quote>" + conversationWithMessages.getConversation().getStepTitle() + ": " + conversationWithMessages.getConversation().getStepContent() + "</quote>Explain", null, this.MESSAGE_ID_PREFIX + ((ProblemMessage) CollectionsKt.first(messages)).getTimestamp(), "user", 2, ((ProblemMessage) CollectionsKt.first(messages)).getTimestamp()));
                int size2 = messages.size();
                int i2 = 1;
                int i3 = 0;
                while (i2 < size2) {
                    ProblemMessage problemMessage3 = messages.get(i2);
                    if (i3 == 0 && ProblemMsgType.INSTANCE.fromValue(Integer.valueOf(problemMessage3.getMsgType())) == ProblemMsgType.FollowExplainStep) {
                        i3++;
                    } else if (skipMessage == null || !skipMessage.contains(Long.valueOf(problemMessage3.getTimestamp()))) {
                        boolean z2 = targetTimestamp != null && problemMessage3.getTimestamp() == targetTimestamp.longValue();
                        arrayList2.add(d(problemMessage3, z2 || i2 == messages.size() - 1));
                        if (z2) {
                            problemMessage = problemMessage3;
                            break;
                        }
                    }
                    i2++;
                }
            }
            String conversationTime = conversationWithMessages.getConversation().getConversationTime();
            if (conversationWithMessages.getConversation().getStepKey() != null) {
                String stepContent = conversationWithMessages.getConversation().getStepContent();
                if (stepContent == null) {
                    stepContent = "";
                }
                String stepTitle = conversationWithMessages.getConversation().getStepTitle();
                if (stepTitle == null) {
                    stepTitle = "";
                }
                stepOrAnswer = new StepOrAnswer(stepContent, stepTitle, conversationWithMessages.getConversation().getStepSequence(), "step");
            } else {
                stepOrAnswer = null;
            }
            arrayList.add(new Conversation(conversationTime, arrayList2, stepOrAnswer));
            if (problemMessage != null) {
                break;
            }
        }
        ProblemMessage problemMessage4 = problemMessage;
        String questionId = getAskData().getQuestionId();
        String answerId = getAskData().getAnswerId();
        String str = getAskData().getQuestionId() + "#" + getAskData().getSolveTime();
        String language = getAskData().getLanguage();
        if (language == null) {
            language = LanguageUtil.INSTANCE.getLanguage();
        }
        String str2 = language;
        String language2 = LanguageUtils.getSystemLanguage().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
        String questionText = getAskData().getQuestionText();
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        return new Pair<>(new AskRequestData(arrayList, (userInfo == null || (userId = userInfo.getUserId()) == null) ? "" : userId, null, str2, language2, questionText, questionId, answerId, str, 4, null), problemMessage4);
    }

    public final void c(String askMsg) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$createNonStepConversationFirstTime$1(this, askMsg, null), 3, (Object) null);
    }

    public final Message d(ProblemMessage dbMessage, boolean isLast) {
        int status = dbMessage.getStatus();
        if (status == 0) {
            status = isLast ? 1 : 2;
        }
        int i = status;
        return new Message(dbMessage.getCommand(), dbMessage.getContent(), dbMessage.getFeedback(), this.MESSAGE_ID_PREFIX + dbMessage.getTimestamp(), dbMessage.getRole(), i, dbMessage.getTimestamp());
    }

    public final void deleteAllConversations() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void e(String errorMsg) {
        ProblemMessage problemMessage = this.currentTargetMessage;
        if (problemMessage != null) {
            problemMessage.setStatus(0);
            problemMessage.setLocalStatus(AskMsgStatus.Error.getStatus());
            h(problemMessage);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$saveErrorData$1$1(this, problemMessage, errorMsg, null), 3, (Object) null);
        }
    }

    public final void f() {
        ProblemMessage problemMessage = this.currentTargetMessage;
        if (problemMessage != null) {
            problemMessage.setStatus(0);
            problemMessage.setLocalStatus(AskMsgStatus.Interrupted.getStatus());
            h(problemMessage);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$saveInterruptedData$1$1(this, problemMessage, null), 3, (Object) null);
        }
    }

    public final void g(long id, int feedback) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$saveMessageFeedback$1(this, id, feedback, null), 3, (Object) null);
    }

    @NotNull
    public final AskIntentData getAskData() {
        AskIntentData askIntentData = this.askData;
        if (askIntentData != null) {
            return askIntentData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("askData");
        return null;
    }

    @NotNull
    public final MutableLiveData<List<ConversationWithMessages>> getConversationsData() {
        return this.conversationsData;
    }

    @Nullable
    public final Long getCurrentConversationId() {
        return this.currentConversationId;
    }

    @NotNull
    public final List<ProblemMessage> getCurrentConversationMessages() {
        Object next;
        List<ProblemMessage> messages;
        List list = (List) this.conversationsData.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                long id = ((ConversationWithMessages) next).getConversation().getId();
                Long l = this.currentConversationId;
                if (l != null && id == l.longValue()) {
                    break;
                }
            }
            ConversationWithMessages conversationWithMessages = (ConversationWithMessages) next;
            if (conversationWithMessages != null && (messages = conversationWithMessages.getMessages()) != null) {
                return messages;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final int getCurrentConversationPendingCount() {
        int i = 0;
        if (this.currentConversationId != null) {
            List<ProblemMessage> currentConversationMessages = getCurrentConversationMessages();
            if (!(currentConversationMessages instanceof Collection) || !currentConversationMessages.isEmpty()) {
                Iterator<T> it = currentConversationMessages.iterator();
                while (it.hasNext()) {
                    if (((ProblemMessage) it.next()).getStatus() == 1 && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i;
    }

    @Nullable
    public final ProblemConversation getLatestConversation() {
        ConversationWithMessages conversationWithMessages;
        List list = (List) this.conversationsData.getValue();
        if (list == null || (conversationWithMessages = (ConversationWithMessages) CollectionsKt.lastOrNull(list)) == null) {
            return null;
        }
        return conversationWithMessages.getConversation();
    }

    @Nullable
    public final ProblemMessage getLatestMessage() {
        Object obj;
        Iterator<T> it = getCurrentConversationMessages().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long timestamp = ((ProblemMessage) next).getTimestamp();
                do {
                    Object next2 = it.next();
                    long timestamp2 = ((ProblemMessage) next2).getTimestamp();
                    if (timestamp < timestamp2) {
                        next = next2;
                        timestamp = timestamp2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (ProblemMessage) obj;
    }

    @NotNull
    public final String getMESSAGE_ID_PREFIX() {
        return this.MESSAGE_ID_PREFIX;
    }

    @NotNull
    public final SharedFlow<MessageUiEvent> getMessageUpdateFlow() {
        return this.messageUpdateFlow;
    }

    public final void getMsgData(@Nullable Boolean isSendNetWork) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(isSendNetWork, null), 3, (Object) null);
    }

    @NotNull
    public final SolveAskRepository getRepository() {
        return this.repository;
    }

    public final void h(ProblemMessage message) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$saveMessageToDb$1(this, message, null), 3, (Object) null);
    }

    public final void handleNonStepAsk() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final boolean hasConversations() {
        List list = (List) this.conversationsData.getValue();
        return list != null && (list.isEmpty() ^ true);
    }

    public final Object i(AskRequestData askRequestData, Continuation<Object> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        String base_api_url = AppUrlConfig.INSTANCE.getBASE_API_URL();
        SolveStreamHelper solveStreamHelper = SolveStreamHelper.INSTANCE;
        String str = base_api_url + solveStreamHelper.getSOLVE_ASK_URL();
        String json = GsonUtils.toJson(askRequestData);
        RequestBody.Companion companion = RequestBody.Companion;
        Intrinsics.checkNotNull(json);
        final Call callNewCall = solveStreamHelper.getOkHttpClient().newCall(new Request.Builder().url(str).post(companion.create(json, MediaType.Companion.parse("application/json; charset=utf-8"))).build());
        cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$streamFollowUpAnswer$2$1
            public final void a(Throwable th) {
                callNewCall.cancel();
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Throwable) obj);
                return Unit.INSTANCE;
            }
        });
        FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskViewModel$streamFollowUpAnswer$2$2
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "onFailure错误：" + e);
                if (cancellableContinuationImpl.isActive()) {
                    if (call.isCanceled()) {
                        CancellableContinuation<Object> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion2 = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(new CancellationException())));
                    } else {
                        CancellableContinuation<Object> cancellableContinuation2 = cancellableContinuationImpl;
                        Result.Companion companion3 = Result.Companion;
                        cancellableContinuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                    }
                }
            }

            /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
            /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
            /* JADX WARN: Code duplicated, block: B:43:0x0100  */
            /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
            public void onResponse(Call call, Response response) {
                Reader readerCharStream;
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.isSuccessful()) {
                    LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "response 错误：" + response);
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Object> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion2 = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(new IOException("Unexpected code " + response))));
                        return;
                    }
                    return;
                }
                try {
                    ResponseBody responseBodyBody = response.body();
                    if (responseBodyBody == null || (readerCharStream = responseBodyBody.charStream()) == null) {
                        return;
                    }
                    BufferedReader bufferedReader = readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192);
                    SolveAskViewModel solveAskViewModel = this;
                    CancellableContinuation<Object> cancellableContinuation2 = cancellableContinuationImpl;
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                                return;
                            }
                            try {
                                StreamResponseDataV2 streamResponseDataV2 = (StreamResponseDataV2) GsonUtils.fromJson(line, StreamResponseDataV2.class);
                                Intrinsics.checkNotNull(streamResponseDataV2);
                                solveAskViewModel.parseLineData(streamResponseDataV2);
                            } catch (Exception e) {
                                if (cancellableContinuation2.isActive()) {
                                    Result.Companion companion3 = Result.Companion;
                                    cancellableContinuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                                }
                                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "获取错误：" + e);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(bufferedReader, th);
                                throw th2;
                            }
                        }
                        LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "解析数据异常：" + e);
                        if (cancellableContinuationImpl.isActive()) {
                            if (e instanceof StreamResetException) {
                                CancellableContinuation<Object> cancellableContinuation3 = cancellableContinuationImpl;
                                Result.Companion companion4 = Result.Companion;
                                cancellableContinuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(new CancellationException())));
                            } else {
                                CancellableContinuation<Object> cancellableContinuation4 = cancellableContinuationImpl;
                                Result.Companion companion5 = Result.Companion;
                                cancellableContinuation4.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
                            }
                        }
                    }
                } catch (Exception e2) {
                    LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "解析数据异常：" + e2);
                    if (cancellableContinuationImpl.isActive()) {
                        if (e2 instanceof StreamResetException) {
                            CancellableContinuation<Object> cancellableContinuation5 = cancellableContinuationImpl;
                            Result.Companion companion6 = Result.Companion;
                            cancellableContinuation5.resumeWith(Result.constructor-impl(ResultKt.createFailure(new CancellationException())));
                        } else {
                            CancellableContinuation<Object> cancellableContinuation6 = cancellableContinuationImpl;
                            Result.Companion companion7 = Result.Companion;
                            cancellableContinuation6.resumeWith(Result.constructor-impl(ResultKt.createFailure(e2)));
                        }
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

    public final void interruptCurrentStreaming() {
        LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "中断当前流式输出，currentStreamingJob：" + this.currentStreamingJob + ",currentTargetMessage:" + this.currentTargetMessage);
        Job job = this.currentStreamingJob;
        if (job != null) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new SolveAskViewModel$interruptCurrentStreaming$1$1(this, job, null), 3, (Object) null);
        }
        this.currentStreamingJob = null;
        this.currentTargetMessage = null;
    }

    public final boolean isSolveStreaming() {
        return this.currentTargetMessage != null;
    }

    public final void parseLineData(@NotNull StreamResponseDataV2 streamData) {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        ProblemMessage problemMessage = this.currentTargetMessage;
        if (problemMessage != null) {
            if (!streamData.isSuccess()) {
                e("code:" + streamData.getStatusCode() + "，msg:" + streamData.getData().getMessage());
                this.currentTargetMessage = null;
                return;
            }
            StreamDataInfoV2 data = streamData.getData();
            String content = data.getContent();
            String command = data.getCommand();
            if (content != null && content.length() != 0) {
                problemMessage.setContent(problemMessage.getContent() + content);
                problemMessage.setStatus(2);
                problemMessage.setLocalStatus(AskMsgStatus.Streaming.getStatus());
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(problemMessage, null), 3, (Object) null);
            }
            if (Intrinsics.areEqual(command, V9EventType.Command.DONE)) {
                problemMessage.setLocalStatus(AskMsgStatus.Done.getStatus());
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(problemMessage, null), 3, (Object) null);
                this.currentTargetMessage = null;
                this.currentStreamingJob = null;
            }
        }
    }

    public final void processFastAsk(int fastType) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(fastType, null), 3, (Object) null);
    }

    public final void processStepInteraction(@NotNull String stepTitle, @NotNull String stepContent, int stepLength) {
        Intrinsics.checkNotNullParameter(stepTitle, "stepTitle");
        Intrinsics.checkNotNullParameter(stepContent, "stepContent");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(stepTitle, stepContent, this, stepLength, null), 3, (Object) null);
    }

    public final void saveUnsavedChanges() {
        ProblemMessage problemMessage = this.currentTargetMessage;
        if (problemMessage == null) {
            return;
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(App.INSTANCE.getAppResolveDetailViewModelV2()), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(problemMessage, null), 3, (Object) null);
    }

    public final void sendFollowUpRequest(@Nullable Long timestamp, @Nullable List<Long> skipMessage) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(timestamp, skipMessage, null), 3, (Object) null);
    }

    public final void setAskData(@NotNull AskIntentData askIntentData) {
        Intrinsics.checkNotNullParameter(askIntentData, "<set-?>");
        this.askData = askIntentData;
    }

    public final void setCurrentConversationId(@Nullable Long l) {
        this.currentConversationId = l;
    }

    public final void setMessageFeedback(@NotNull ProblemMessage message, int feedback) {
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(message, feedback, null), 3, (Object) null);
    }

    public final void updateMessageViewLength(long messageId, int height) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(messageId, height, null), 3, (Object) null);
    }
}
