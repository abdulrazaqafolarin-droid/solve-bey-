package com.mathsolvenow.panda.ui.main.aitutor;

import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import cn.jpush.android.api.JPushInterface;
import com.blankj.utilcode.util.GsonUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.network.SolveStreamHelper;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.data.repository.local.AiTutorRepository;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.StreamDataInfoV2;
import com.mathsolvenow.panda.ui.detail.StreamResponseDataV2;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 s2\u00020\u0001:\u0001sB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\bJ\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001e\u0010\u0003J/\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001f0!j\u0002`\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\u00062\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001f0!j\u0002`\"H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\bJ'\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b1\u00102J+\u00109\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00042\n\u00106\u001a\u000604j\u0002`52\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0003J\u000f\u0010<\u001a\u00020\u0006H\u0002¢\u0006\u0004\b<\u0010\u0003J\u001d\u0010?\u001a\u00020\u00062\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00060=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010\u0003J\u0017\u0010H\u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u0013H\u0002¢\u0006\u0004\bH\u0010\u0016R\u0017\u0010J\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR.\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b0N8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR6\u0010[\u001a$\u0012 \u0012\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001f0!j\u0002`\"\u0012\u0004\u0012\u00020Z0Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00190]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R9\u0010a\u001a$\u0012 \u0012\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001f0!j\u0002`\"\u0012\u0004\u0012\u00020Z0Y0`8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR&\u0010e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002070!0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010\\R)\u0010f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002070!0`8\u0006¢\u0006\f\n\u0004\bf\u0010b\u001a\u0004\bf\u0010dR\u0018\u0010g\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u001c\u0010k\u001a\n j*\u0004\u0018\u00010i0i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006t"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "aiTutor", "", "requestAiTutorAnswer", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;)V", "requestBean", "streamChatData", "", "tutors", "addDateItems", "(Ljava/util/List;)Ljava/util/List;", "getAll", "Landroidx/lifecycle/LiveData;", "allMessages", "()Landroidx/lifecycle/LiveData;", "", "message", "sendMessage", "(Ljava/lang/String;)V", "addDefaultItem", "updateMessage", "", "askTime", "tryAgain", "(J)V", "refushAiTutorState", "onCleared", "", "messageType", "Lkotlin/Pair;", "Lcom/mathsolvenow/panda/ui/main/aitutor/MessageKey;", "g", "(JI)Lkotlin/Pair;", "key", "h", "(Lkotlin/Pair;)V", "t", CampaignEx.JSON_KEY_AD_Q, "Lokhttp3/Call;", "call", "Lokhttp3/Response;", "response", "j", "(Lokhttp3/Call;Lokhttp3/Response;Lcom/mathsolvenow/panda/data/model/entity/AiTutor;)V", "line", CampaignEx.JSON_KEY_AD_K, "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;Ljava/lang/String;)V", "sendAiTutor", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "", "isNetError", "s", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;Ljava/lang/Exception;Z)V", "interruptCurrentStreaming", "m", "Lkotlin/Function0;", "block", "o", "(Lkotlin/jvm/functions/Function0;)V", "Lokhttp3/RequestBody;", "f", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;)Lokhttp3/RequestBody;", "i", "()Ljava/lang/String;", "n", "sessionId", TtmlNode.TAG_P, "Lcom/mathsolvenow/panda/data/repository/local/AiTutorRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/AiTutorRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/AiTutorRepository;", "Landroidx/lifecycle/MutableLiveData;", "aiTutors", "Landroidx/lifecycle/MutableLiveData;", "getAiTutors", "()Landroidx/lifecycle/MutableLiveData;", "setAiTutors", "(Landroidx/lifecycle/MutableLiveData;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "uploadChatSend", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/mathsolvenow/panda/ui/main/aitutor/StreamingState;", "_streamingStates", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "resetSessionIdAskTimes", "Ljava/util/Set;", "Lkotlinx/coroutines/flow/StateFlow;", "streamingStates", "Lkotlinx/coroutines/flow/StateFlow;", "getStreamingStates", "()Lkotlinx/coroutines/flow/StateFlow;", "_isStreaming", "isStreaming", "currentCall", "Lokhttp3/Call;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "callStateExecutor", "Ljava/util/concurrent/ExecutorService;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "callStateDispatcher", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineScope;", "callStateScope", "Lkotlinx/coroutines/CoroutineScope;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiTutorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiTutorViewModel.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,774:1\n230#2,3:775\n233#2,2:779\n230#2,5:781\n1#3:778\n*S KotlinDebug\n*F\n+ 1 AiTutorViewModel.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel\n*L\n114#1:775,3\n114#1:779,2\n334#1:781,5\n*E\n"})
public final class AiTutorViewModel extends BaseViewModel {

    @NotNull
    public static final String CHAT_CONVERSATION_SESSION_ID = "chat_conversation_session_id";

    @NotNull
    public static final String CHAT_SESSION_ID_START = "session-";
    public static final int MESSAGE_TYPE_DATE = 3;
    public static final int MESSAGE_TYPE_RECEIVED = 2;
    public static final int MESSAGE_TYPE_RECEIVED_WEB = 4;
    public static final int MESSAGE_TYPE_SENT = 1;
    public static final int STATUS_PENDING = 0;
    public static final int STATUS_RECEIVED = 2;
    public static final int STATUS_RECEIVED_STREAM = 3;
    public static final int STATUS_SENT = 1;

    @NotNull
    private final MutableStateFlow<Pair<Long, Boolean>> _isStreaming;

    @NotNull
    private final MutableStateFlow<Map<Pair<Long, Integer>, StreamingState>> _streamingStates;

    @NotNull
    private final ExecutorCoroutineDispatcher callStateDispatcher;
    private final ExecutorService callStateExecutor;

    @NotNull
    private final CoroutineScope callStateScope;

    @Nullable
    private Call currentCall;

    @NotNull
    private final StateFlow<Pair<Long, Boolean>> isStreaming;

    @NotNull
    private final AiTutorRepository repository;

    @NotNull
    private final Set<Long> resetSessionIdAskTimes;

    @NotNull
    private final StateFlow<Map<Pair<Long, Integer>, StreamingState>> streamingStates;

    @NotNull
    private MutableLiveData<List<AiTutor>> aiTutors = new MutableLiveData<>();

    @NotNull
    private final AtomicBoolean uploadChatSend = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$addDefaultItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$addDefaultItem$1", f = "AiTutorViewModel.kt", i = {}, l = {640}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiTutor $userMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiTutor aiTutor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userMessage = aiTutor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(this.$userMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorRepository repository = AiTutorViewModel.this.getRepository();
                AiTutor aiTutor = this.$userMessage;
                this.label = 1;
                if (repository.insert(aiTutor, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$getAll$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$getAll$1", f = "AiTutorViewModel.kt", i = {}, l = {486}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            AiTutorViewModel aiTutorViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorViewModel aiTutorViewModel2 = AiTutorViewModel.this;
                AiTutorRepository repository = aiTutorViewModel2.getRepository();
                this.L$0 = aiTutorViewModel2;
                this.label = 1;
                Object all = repository.getAll(this);
                if (all == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aiTutorViewModel = aiTutorViewModel2;
                obj = all;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aiTutorViewModel = (AiTutorViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            List<AiTutor> listAddDateItems = aiTutorViewModel.addDateItems((List) obj);
            AiTutorViewModel.this.getAiTutors().setValue(listAddDateItems);
            int size = listAddDateItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                AiTutor aiTutor = listAddDateItems.get(i2);
                if (aiTutor.getMessageType() == 2 && aiTutor.getNativeStatus() == 0) {
                    aiTutor.setNativeStatus(2);
                    AiTutorViewModel.this.updateMessage(aiTutor);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$refushAiTutorState$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$refushAiTutorState$1", f = "AiTutorViewModel.kt", i = {}, l = {690}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAiTutorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiTutorViewModel.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel$refushAiTutorState$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,774:1\n1208#2,2:775\n1236#2,4:777\n1563#2:781\n1634#2,3:782\n*S KotlinDebug\n*F\n+ 1 AiTutorViewModel.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel$refushAiTutorState$1\n*L\n691#1:775,2\n691#1:777,4\n692#1:781\n692#1:782,3\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$refushAiTutorState$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AiTutorViewModel.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$refushAiTutorState$1$1", f = "AiTutorViewModel.kt", i = {}, l = {693}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00471 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends AiTutor>>>, Object> {
            final /* synthetic */ List<Long> $askTimeList;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00471(List<Long> list, Continuation<? super C00471> continuation) {
                super(1, continuation);
                this.$askTimeList = list;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C00471(this.$askTimeList, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ApiService apiService = ApiServiceKt.getApiService();
                    Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(TuplesKt.to("askTime", this.$askTimeList)));
                    this.label = 1;
                    obj = apiService.aiTutorStatus(mapAddCommonParts, this);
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

            public final Object invoke(Continuation<? super BaseResponse<List<AiTutor>>> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public static final Unit c(Map map, AiTutorViewModel aiTutorViewModel, List list) {
            AiTutor aiTutor;
            LogUtils.INSTANCE.debugInfo("aiTutorStatus: " + list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AiTutor aiTutor2 = (AiTutor) it.next();
                if (aiTutor2.getDialogueText().length() > 0 && (aiTutor = (AiTutor) map.get(Long.valueOf(aiTutor2.getAskTime()))) != null) {
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(aiTutorViewModel), (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$refushAiTutorState$1$2$1(aiTutorViewModel, aiTutor, aiTutor2, null), 3, (Object) null);
                }
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorRepository repository = AiTutorViewModel.this.getRepository();
                this.label = 1;
                obj = repository.findPendingAnswers(this);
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
            final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj2 : list) {
                linkedHashMap.put(Boxing.boxLong(((AiTutor) obj2).getAskTime()), obj2);
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxLong(((AiTutor) it.next()).getAskTime()));
            }
            AiTutorViewModel aiTutorViewModel = AiTutorViewModel.this;
            C00471 c00471 = new C00471(arrayList, null);
            final AiTutorViewModel aiTutorViewModel2 = AiTutorViewModel.this;
            BaseViewModelExtKt.request$default(aiTutorViewModel, c00471, new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.r
                public final Object invoke(Object obj3) {
                    return AiTutorViewModel.AnonymousClass1.c(linkedHashMap, aiTutorViewModel2, (List) obj3);
                }
            }, null, false, null, 28, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$sendMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$sendMessage$1", f = "AiTutorViewModel.kt", i = {}, l = {606}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiTutor $userMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiTutor aiTutor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userMessage = aiTutor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(this.$userMessage, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorRepository repository = AiTutorViewModel.this.getRepository();
                AiTutor aiTutor = this.$userMessage;
                this.label = 1;
                if (repository.insert(aiTutor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AiTutorViewModel.this.requestAiTutorAnswer(this.$userMessage);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$sendMessage$2, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$sendMessage$2", f = "AiTutorViewModel.kt", i = {}, l = {622}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiTutor $pendingReply;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(AiTutor aiTutor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pendingReply = aiTutor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass2(this.$pendingReply, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorRepository repository = AiTutorViewModel.this.getRepository();
                AiTutor aiTutor = this.$pendingReply;
                this.label = 1;
                if (repository.insert(aiTutor, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$tryAgain$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$tryAgain$1", f = "AiTutorViewModel.kt", i = {}, l = {672, 677}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $askTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$askTime = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(this.$askTime, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0054  */
        public final Object invokeSuspend(Object obj) {
            AiTutor aiTutor;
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
                aiTutor = (AiTutor) obj;
                if (aiTutor != null) {
                    AiTutorViewModel.this.requestAiTutorAnswer(aiTutor);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AiTutorRepository repository = AiTutorViewModel.this.getRepository();
            long j = this.$askTime;
            this.label = 1;
            obj = repository.findAiTutor(j, 2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            AiTutor aiTutor2 = (AiTutor) obj;
            if (aiTutor2 != null) {
                AiTutorViewModel aiTutorViewModel = AiTutorViewModel.this;
                aiTutor2.setNativeStatus(0);
                aiTutorViewModel.updateMessage(aiTutor2);
            }
            AiTutorRepository repository2 = AiTutorViewModel.this.getRepository();
            long j2 = this.$askTime;
            this.label = 2;
            obj = repository2.findAiTutor(j2, 1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            aiTutor = (AiTutor) obj;
            if (aiTutor != null) {
                AiTutorViewModel.this.requestAiTutorAnswer(aiTutor);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$updateMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$updateMessage$1", f = "AiTutorViewModel.kt", i = {}, l = {649}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AiTutor $aiTutor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiTutor aiTutor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$aiTutor = aiTutor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AiTutorViewModel.this.new AnonymousClass1(this.$aiTutor, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiTutorRepository repository = AiTutorViewModel.this.getRepository();
                AiTutor aiTutor = this.$aiTutor;
                this.label = 1;
                if (repository.update(aiTutor, this) == coroutine_suspended) {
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

    public AiTutorViewModel() {
        MutableStateFlow<Map<Pair<Long, Integer>, StreamingState>> MutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._streamingStates = MutableStateFlow;
        this.resetSessionIdAskTimes = new LinkedHashSet();
        this.streamingStates = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<Pair<Long, Boolean>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new Pair(0L, Boolean.FALSE));
        this._isStreaming = MutableStateFlow2;
        this.isStreaming = FlowKt.asStateFlow(MutableStateFlow2);
        this.repository = new AiTutorRepository(AppDatabase.INSTANCE.getDatabase().aiTutorDao());
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.callStateExecutor = executorServiceNewSingleThreadExecutor;
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "callStateExecutor");
        ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        this.callStateDispatcher = executorCoroutineDispatcherFrom;
        this.callStateScope = CoroutineScopeKt.CoroutineScope(executorCoroutineDispatcherFrom.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }

    public static final Unit e(MutableLiveData mutableLiveData, AiTutorViewModel aiTutorViewModel, List list) {
        Intrinsics.checkNotNull(list);
        mutableLiveData.setValue(aiTutorViewModel.addDateItems(list));
        return Unit.INSTANCE;
    }

    private final void interruptCurrentStreaming() {
        o(new Function0() { // from class: com.mathsolvenow.panda.ui.main.aitutor.p
            public final Object invoke() {
                return AiTutorViewModel.l(this.a);
            }
        });
    }

    public static final Unit l(AiTutorViewModel aiTutorViewModel) {
        aiTutorViewModel.m();
        return Unit.INSTANCE;
    }

    public static final Unit r(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor) throws JSONException {
        aiTutorViewModel.q(aiTutor);
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<AiTutor> addDateItems(@NotNull List<AiTutor> tutors) {
        Intrinsics.checkNotNullParameter(tutors, "tutors");
        ArrayList arrayList = new ArrayList();
        Calendar calendar = null;
        for (AiTutor aiTutor : tutors) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(aiTutor.getAskTime());
            if (calendar == null || calendar.get(1) != calendar2.get(1) || calendar.get(6) != calendar2.get(6)) {
                arrayList.add(new AiTutor(3, aiTutor.getAskTime(), 0, 2, null, null, null, null, System.currentTimeMillis(), System.currentTimeMillis(), 244, null));
                calendar = calendar2;
            }
            arrayList.add(aiTutor);
        }
        return arrayList;
    }

    public final void addDefaultItem(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(new AiTutor(2, System.currentTimeMillis(), 0, 2, null, null, message, null, System.currentTimeMillis(), System.currentTimeMillis(), 176, null), null), 3, (Object) null);
    }

    @NotNull
    public final LiveData<List<AiTutor>> allMessages() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.repository.observeData().observeForever(new AiTutorViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.q
            public final Object invoke(Object obj) {
                return AiTutorViewModel.e(mutableLiveData, this, (List) obj);
            }
        }));
        return mutableLiveData;
    }

    public final RequestBody f(AiTutor requestBean) throws JSONException {
        String userId;
        JSONObject jSONObject = new JSONObject();
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        jSONObject.put("deviceId", userId);
        jSONObject.put("sessionId", i());
        jSONObject.put("dialogueText", requestBean.getDialogueText());
        jSONObject.put("askTime", String.valueOf(requestBean.getAskTime()));
        jSONObject.put("pushToken", JPushInterface.getRegistrationID(App.INSTANCE.getInstance()));
        jSONObject.put("system", "Android");
        jSONObject.put("experimental", ABTest.INSTANCE.getABTestParams());
        RequestBody.Companion companion = RequestBody.Companion;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.create(string, MediaType.Companion.parse("application/json; charset=utf-8"));
    }

    public final Pair<Long, Integer> g(long askTime, int messageType) {
        return new Pair<>(Long.valueOf(askTime), Integer.valueOf(messageType));
    }

    @NotNull
    public final MutableLiveData<List<AiTutor>> getAiTutors() {
        return this.aiTutors;
    }

    public final void getAll() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final AiTutorRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final StateFlow<Map<Pair<Long, Integer>, StreamingState>> getStreamingStates() {
        return this.streamingStates;
    }

    public final void h(Pair<Long, Integer> key) {
        Object value;
        Map mutableMap;
        MutableStateFlow<Map<Pair<Long, Integer>, StreamingState>> mutableStateFlow = this._streamingStates;
        do {
            value = mutableStateFlow.getValue();
            mutableMap = (Map) value;
            if (mutableMap.containsKey(key)) {
                mutableMap = MapsKt.toMutableMap(mutableMap);
                mutableMap.remove(key);
            }
        } while (!mutableStateFlow.compareAndSet(value, mutableMap));
    }

    public final String i() {
        String string = Preferences.INSTANCE.getGlobal().getString(CHAT_CONVERSATION_SESSION_ID, "");
        if (string != null && string.length() != 0) {
            return string;
        }
        String str = CHAT_SESSION_ID_START + System.currentTimeMillis();
        p(str);
        return str;
    }

    @NotNull
    public final StateFlow<Pair<Long, Boolean>> isStreaming() {
        return this.isStreaming;
    }

    public final void j(Call call, Response response, AiTutor requestBean) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AiTutorViewModel$handleStreamResponse$1(response, call, this, requestBean, null), 2, (Object) null);
    }

    public final void k(AiTutor requestBean, String line) {
        Object value;
        Map mutableMap;
        try {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo("AiTutorViewModel", "handlerStreamChatData: line=" + line);
            StreamResponseDataV2 streamResponseDataV2 = (StreamResponseDataV2) GsonUtils.fromJson(line, StreamResponseDataV2.class);
            if (streamResponseDataV2 == null) {
                logUtils.debugInfo("AiTutorViewModel", "解析流式数据失败: line=" + line);
                return;
            }
            if (!streamResponseDataV2.isSuccess()) {
                logUtils.debugInfo("AiTutorViewModel", "流式数据 statusCode 异常: " + streamResponseDataV2.getStatusCode() + ", message=" + streamResponseDataV2.getData().getMessage());
                int statusCode = streamResponseDataV2.getStatusCode();
                StringBuilder sb = new StringBuilder();
                sb.append("服务端返回错误，statusCode=");
                sb.append(statusCode);
                s(requestBean, new Exception(sb.toString()), false);
                return;
            }
            StreamDataInfoV2 data = streamResponseDataV2.getData();
            String content = data.getContent();
            String command = data.getCommand();
            long askTime = requestBean.getAskTime();
            logUtils.debugInfo("AiTutorViewModel", "解析流式数据: content=" + content + ", command=" + command + ", askTime=" + askTime);
            if (content != null && content.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(content);
                    boolean zOptBoolean = jSONObject.optBoolean("Connect", true);
                    String strOptString = jSONObject.optString("Answer", "");
                    logUtils.debugInfo("AiTutorViewModel", "解析 content: Connect=" + zOptBoolean + ", Answer长度=" + strOptString.length());
                    if (!zOptBoolean) {
                        if (this.resetSessionIdAskTimes.add(Long.valueOf(askTime))) {
                            logUtils.debugInfo("AiTutorViewModel", "Connect=false，重置 sessionId: askTime=" + askTime);
                            n();
                        } else {
                            logUtils.debugInfo("AiTutorViewModel", "Connect=false，已重置过 sessionId，跳过: askTime=" + askTime);
                        }
                    }
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        Pair<Long, Integer> pairG = g(askTime, 2);
                        MutableStateFlow<Map<Pair<Long, Integer>, StreamingState>> mutableStateFlow = this._streamingStates;
                        do {
                            value = mutableStateFlow.getValue();
                            mutableMap = MapsKt.toMutableMap((Map) value);
                            mutableMap.put(pairG, new StreamingState(strOptString));
                        } while (!mutableStateFlow.compareAndSet(value, mutableMap));
                        LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "✅ 更新流式 answer: askTime=" + askTime + ", 长度=" + strOptString.length());
                    }
                } catch (Exception e) {
                    LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "解析 content JSON 失败: " + e.getMessage());
                    e.printStackTrace();
                }
            }
            if (Intrinsics.areEqual(command, V9EventType.Command.DONE)) {
                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "流式数据接收完成，askTime=" + askTime + "，写入数据库");
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$handlerStreamChatData$2(this, askTime, requestBean, null), 3, (Object) null);
            }
        } catch (Exception e2) {
            LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "handlerStreamChatData 异常: " + e2.getMessage());
            e2.printStackTrace();
            this.resetSessionIdAskTimes.remove(Long.valueOf(requestBean.getAskTime()));
            s(requestBean, e2, false);
        }
    }

    public final void m() {
        long jLongValue = ((Number) ((Pair) this._isStreaming.getValue()).getFirst()).longValue();
        if (!((Boolean) ((Pair) this._isStreaming.getValue()).getSecond()).booleanValue() || jLongValue == 0) {
            return;
        }
        LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "🛑 中断当前流式请求: askTime=" + jLongValue);
        BuildersKt.launch$default(this.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$interruptCurrentStreamingOnMain$1(this, null), 3, (Object) null);
        Pair<Long, Integer> pairG = g(jLongValue, 2);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$interruptCurrentStreamingOnMain$2(this, jLongValue, pairG, (StreamingState) ((Map) this._streamingStates.getValue()).get(pairG), null), 3, (Object) null);
    }

    public final void n() {
        p(CHAT_SESSION_ID_START + System.currentTimeMillis());
    }

    public final void o(Function0<Unit> block) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain().getImmediate(), (CoroutineStart) null, new AiTutorViewModel$runOnMain$1(block, null), 2, (Object) null);
        }
    }

    public void onCleared() {
        super.onCleared();
        CoroutineScopeKt.cancel$default(this.callStateScope, (CancellationException) null, 1, (Object) null);
        this.callStateDispatcher.close();
        this.callStateExecutor.shutdownNow();
    }

    public final void p(String sessionId) {
        Preferences.INSTANCE.getGlobal().putString(CHAT_CONVERSATION_SESSION_ID, sessionId);
    }

    public final void q(final AiTutor requestBean) throws JSONException {
        this.resetSessionIdAskTimes.remove(Long.valueOf(requestBean.getAskTime()));
        Call callNewCall = SolveStreamHelper.INSTANCE.getV9OkHttpClient().newCall(new Request.Builder().url(AppUrlConfig.INSTANCE.getBASE_API_URL() + SolveStreamHelper.CHAT_QUESTION_URL).post(f(requestBean)).build());
        BuildersKt.launch$default(this.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$startStreamChatData$1(this, callNewCall, null), 3, (Object) null);
        this._isStreaming.setValue(new Pair(Long.valueOf(requestBean.getAskTime()), Boolean.TRUE));
        h(g(requestBean.getAskTime(), 2));
        LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "🔄 开始流式解析，禁用发送按钮");
        FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$startStreamChatData$2
            public void onFailure(Call call, IOException e) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e, "e");
                BuildersKt.launch$default(this.a.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$startStreamChatData$2$onFailure$1(call, this.a, requestBean, e, null), 3, (Object) null);
            }

            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                BuildersKt.launch$default(this.a.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$startStreamChatData$2$onResponse$1(call, this.a, response, requestBean, null), 3, (Object) null);
            }
        });
    }

    public final void refushAiTutorState() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void requestAiTutorAnswer(@NotNull AiTutor aiTutor) {
        Intrinsics.checkNotNullParameter(aiTutor, "aiTutor");
        this.uploadChatSend.set(false);
        streamChatData(aiTutor);
    }

    public final void s(AiTutor sendAiTutor, Exception exception, boolean isNetError) {
        h(g(sendAiTutor.getAskTime(), 2));
        this.resetSessionIdAskTimes.remove(Long.valueOf(sendAiTutor.getAskTime()));
        this._isStreaming.setValue(new Pair(Long.valueOf(sendAiTutor.getAskTime()), Boolean.FALSE));
        if (((Map) this._streamingStates.getValue()).isEmpty()) {
            LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "✅ 流式失败，恢复发送按钮");
        }
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AiTutorViewModel$updateMsgFail$1(this, sendAiTutor, null), 3, (Object) null);
        if (isNetError) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.Purchase_TryToPurchase, MapsKt.mapOf(new Pair[]{TuplesKt.to("trigger", "AItutor"), TuplesKt.to("PurchaseStatus", "ConnectFail")}));
            Pair pair = TuplesKt.to("PurchaseStatus", "ConnectFail");
            String message = exception.getMessage();
            firebaseLogger.logEvent(FirebaseEvent.Chat_Send, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("errorMsg", message != null ? message : "")}));
            return;
        }
        FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
        firebaseLogger2.logEvent(FirebaseEvent.Purchase_TryToPurchase, MapsKt.mapOf(new Pair[]{TuplesKt.to("trigger", "AItutor"), TuplesKt.to("PurchaseStatus", "Fail")}));
        Pair pair2 = TuplesKt.to("PurchaseStatus", "Fail");
        String message2 = exception.getMessage();
        firebaseLogger2.logEvent(FirebaseEvent.Chat_Send, MapsKt.mapOf(new Pair[]{pair2, TuplesKt.to("errorMsg", message2 != null ? message2 : "")}));
    }

    public final void sendMessage(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (((Boolean) ((Pair) this._isStreaming.getValue()).getSecond()).booleanValue()) {
            interruptCurrentStreaming();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(new AiTutor(1, jCurrentTimeMillis, 0, 1, null, message, null, null, System.currentTimeMillis(), System.currentTimeMillis(), 212, null), null), 3, (Object) null);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(new AiTutor(2, jCurrentTimeMillis, 0, 0, null, null, null, null, System.currentTimeMillis(), System.currentTimeMillis(), 244, null), null), 3, (Object) null);
    }

    public final void setAiTutors(@NotNull MutableLiveData<List<AiTutor>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.aiTutors = mutableLiveData;
    }

    public final void streamChatData(@NotNull final AiTutor requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        o(new Function0() { // from class: com.mathsolvenow.panda.ui.main.aitutor.o
            public final Object invoke() {
                return AiTutorViewModel.r(this.a, requestBean);
            }
        });
    }

    public final void t() {
        if (this.uploadChatSend.get()) {
            return;
        }
        this.uploadChatSend.set(true);
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Purchase_TryToPurchase, MapsKt.mapOf(new Pair[]{TuplesKt.to("trigger", "AItutor"), TuplesKt.to("PurchaseStatus", InitializationStatus.SUCCESS)}));
        firebaseLogger.logEvent(FirebaseEvent.Chat_Send, MapsKt.mapOf(TuplesKt.to("PurchaseStatus", InitializationStatus.SUCCESS)));
    }

    public final void tryAgain(long askTime) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(askTime, null), 3, (Object) null);
    }

    public final void updateMessage(@NotNull AiTutor aiTutor) {
        Intrinsics.checkNotNullParameter(aiTutor, "aiTutor");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(aiTutor, null), 3, (Object) null);
    }
}
