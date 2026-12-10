package com.mathsolvenow.panda.ui.main.aitutor;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.StringUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.service.JPushReceiverKt;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.DevicePerformanceDetector;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.databinding.FragmentAiTutorBinding;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AITutorFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\"\u0010\u000f\u001a\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r\u0012\u0004\u0012\u00020\u000e0\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u0005R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0010R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u0010R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u0018R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/aitutor/AITutorFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "Lcom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentAiTutorBinding;", "<init>", "()V", "", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "dbMessages", "", "Lkotlin/Pair;", "", "", "Lcom/mathsolvenow/panda/ui/main/aitutor/MessageKey;", "Lcom/mathsolvenow/panda/ui/main/aitutor/StreamingState;", "streamingMap", "I", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "", "x", "O", "imeBottom", "v", "(I)V", "J", "M", "w", "()I", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "Ljava/util/concurrent/atomic/AtomicBoolean;", "a", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFirst", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "MAX_DISPLAY_MESSAGES", "c", "systemBarBottom", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isUserScrolled", "e", "lastMessageAskTime", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "scrollJob", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAITutorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AITutorFragment.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AITutorFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,493:1\n1563#2:494\n1634#2,3:495\n157#3,8:498\n310#3:506\n326#3,4:507\n311#3:511\n*S KotlinDebug\n*F\n+ 1 AITutorFragment.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AITutorFragment\n*L\n244#1:494\n244#1:495,3\n357#1:498,8\n333#1:506\n333#1:507,4\n333#1:511\n*E\n"})
public final class AITutorFragment extends BaseFragment<AiTutorViewModel, FragmentAiTutorBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isFirst = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int MAX_DISPLAY_MESSAGES;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int systemBarBottom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isUserScrolled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long lastMessageAskTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Job scrollJob;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment$initView$4, reason: invalid class name */
    /* JADX INFO: compiled from: AITutorFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment$initView$4", f = "AITutorFragment.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = AITutorFragment.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                StateFlow<Map<Pair<Long, Integer>, StreamingState>> streamingStates = ((AiTutorViewModel) AITutorFragment.this.getMViewModel()).getStreamingStates();
                final AITutorFragment aITutorFragment = AITutorFragment.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment.initView.4.1

                    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment$initView$4$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: AITutorFragment.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment$initView$4$1$2", f = "AITutorFragment.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
                    @SourceDebugExtension({"SMAP\nAITutorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AITutorFragment.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AITutorFragment$initView$4$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,493:1\n1#2:494\n*E\n"})
                    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ Map<Pair<Long, Integer>, StreamingState> $streamingMap;
                        int label;
                        final /* synthetic */ AITutorFragment this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public AnonymousClass2(Map<Pair<Long, Integer>, StreamingState> map, AITutorFragment aITutorFragment, Continuation<? super AnonymousClass2> continuation) {
                            super(2, continuation);
                            this.$streamingMap = map;
                            this.this$0 = aITutorFragment;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass2(this.$streamingMap, this.this$0, continuation);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Object invokeSuspend(Object obj) {
                            Long l;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.label = 1;
                                if (DelayKt.delay(300L, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            Iterator<T> it = this.$streamingMap.keySet().iterator();
                            if (it.hasNext()) {
                                Long lBoxLong = Boxing.boxLong(((Number) ((Pair) it.next()).getFirst()).longValue());
                                while (it.hasNext()) {
                                    Long lBoxLong2 = Boxing.boxLong(((Number) ((Pair) it.next()).getFirst()).longValue());
                                    if (lBoxLong.compareTo(lBoxLong2) < 0) {
                                        lBoxLong = lBoxLong2;
                                    }
                                }
                                l = lBoxLong;
                            } else {
                                l = null;
                            }
                            long jLongValue = l != null ? l.longValue() : 0L;
                            boolean z = jLongValue >= this.this$0.lastMessageAskTime;
                            if (!this.this$0.isUserScrolled && z) {
                                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "📜 [streamingStates] 流式更新，延迟滚动到底部 curAskTime=" + jLongValue + ", lastMessageAskTime=" + this.this$0.lastMessageAskTime);
                                ((FragmentAiTutorBinding) this.this$0.getMDatabind()).chatWebView.scrollToBottom();
                            } else if (this.this$0.isUserScrolled) {
                                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⏸️ [streamingStates] 用户已手动滚动，跳过自动滚动");
                            } else {
                                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⏸️ [streamingStates] 不是最后一条消息，跳过自动滚动 curAskTime=" + jLongValue + ", lastMessageAskTime=" + this.this$0.lastMessageAskTime);
                            }
                            return Unit.INSTANCE;
                        }

                        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(Map<Pair<Long, Integer>, StreamingState> map, Continuation<? super Unit> continuation) {
                        if (map.isEmpty()) {
                            aITutorFragment.isUserScrolled = false;
                            return Unit.INSTANCE;
                        }
                        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🌊 [streamingStates] 收到流式数据更新，数量=" + map.size() + ", isUserScrolled=" + aITutorFragment.isUserScrolled);
                        AITutorFragment aITutorFragment2 = aITutorFragment;
                        for (Map.Entry<Pair<Long, Integer>, StreamingState> entry : map.entrySet()) {
                            Pair<Long, Integer> key = entry.getKey();
                            StreamingState value = entry.getValue();
                            String str = "msg-" + key.getFirst() + "-" + key.getSecond();
                            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🌊 [streamingStates] 流式更新 messageId=" + str + ", 内容长度=" + value.getAnswer().length());
                            ((FragmentAiTutorBinding) aITutorFragment2.getMDatabind()).chatWebView.appendStreamingContent(str, value.getAnswer());
                        }
                        Job job = aITutorFragment.scrollJob;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        AITutorFragment aITutorFragment3 = aITutorFragment;
                        aITutorFragment3.scrollJob = BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(map, aITutorFragment3, null), 3, (Object) null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (streamingStates.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AITutorFragment() {
        this.MAX_DISPLAY_MESSAGES = DevicePerformanceDetector.INSTANCE.isLowEndDevice() ? 50 : 100;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A(AITutorFragment aITutorFragment) {
        if (aITutorFragment.isActive()) {
            ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).chatWebView.scrollToBottom();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean B(AITutorFragment aITutorFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 || ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.getIsLocked() || ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.getIsVoiceMode()) {
            return false;
        }
        ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.showKeyboard();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit C(AITutorFragment aITutorFragment, String str) {
        Intrinsics.checkNotNullParameter(str, MimeTypes.BASE_TYPE_TEXT);
        if (str.length() > 0) {
            ((AiTutorViewModel) aITutorFragment.getMViewModel()).sendMessage(str);
            ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.clearText();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit D(AITutorFragment aITutorFragment, long j) {
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🔄 [initView] Try Again 点击，askTime=" + j);
        ((AiTutorViewModel) aITutorFragment.getMViewModel()).tryAgain(j);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E(AITutorFragment aITutorFragment, boolean z, boolean z2) {
        if (!((Map) ((AiTutorViewModel) aITutorFragment.getMViewModel()).getStreamingStates().getValue()).isEmpty()) {
            if (z2) {
                aITutorFragment.isUserScrolled = false;
                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [onUserScroll] 用户滚动到底部，恢复自动滚动 isScrolled=" + z + ", isAtBottom=" + z2);
            } else if (z) {
                aITutorFragment.isUserScrolled = true;
                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "👆 [onUserScroll] 用户手动滚动，停止自动滚动 isScrolled=" + z + ", isAtBottom=" + z2);
            } else {
                LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "ℹ️ [onUserScroll] 滚动事件但非用户滚动 isScrolled=" + z + ", isAtBottom=" + z2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit F(AITutorFragment aITutorFragment, List list) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "📨 [allMessages] 收到数据变化通知，消息数量=" + list.size());
        Intrinsics.checkNotNull(list);
        List<AiTutor> listI = aITutorFragment.I(list, (Map) ((AiTutorViewModel) aITutorFragment.getMViewModel()).getStreamingStates().getValue());
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "🔄 [allMessages] 合并后消息数量=" + listI.size());
        int size = listI.size();
        int i = aITutorFragment.MAX_DISPLAY_MESSAGES;
        if (size > i) {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [allMessages] 消息数量超过" + i + "条，只显示最后" + i + "条");
            listI = CollectionsKt.takeLast(listI, aITutorFragment.MAX_DISPLAY_MESSAGES);
        }
        boolean z = aITutorFragment.isFirst.get();
        AiTutor aiTutor = (AiTutor) CollectionsKt.lastOrNull(listI);
        boolean z2 = true;
        boolean z3 = aiTutor != null && aiTutor.getAskTime() > aITutorFragment.lastMessageAskTime;
        if (!z && !z3) {
            z2 = false;
        }
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "🌐 [allMessages] 调用 ChatWebView.updateMessages，数量=" + listI.size() + ", isFirstLoad=" + z + ", hasNewMessage=" + z3 + ", shouldScroll=" + z2 + ", lastMessageAskTime=" + aITutorFragment.lastMessageAskTime + ", currentLastAskTime=" + (aiTutor != null ? Long.valueOf(aiTutor.getAskTime()) : null));
        ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).chatWebView.updateMessages(listI, z2);
        if (aiTutor != null) {
            aITutorFragment.lastMessageAskTime = aiTutor.getAskTime();
        }
        if (z) {
            aITutorFragment.isFirst.set(false);
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "📜 [allMessages] 首次加载完成，JS 端会自动滚动到底部");
        } else if (z3) {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "📜 [allMessages] 检测到新消息，JS 端会自动滚动到底部");
        } else {
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "⏸️ [allMessages] 无新消息（可能是 Try Again 更新），跳过自动滚动");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void G(AITutorFragment aITutorFragment, JPushMessageBean jPushMessageBean) {
        Long longOrNull;
        long j = Long.parseLong(jPushMessageBean.getExtras().getAskTime());
        int requestStatus = jPushMessageBean.getExtras().getRequestStatus();
        String answerText = jPushMessageBean.getExtras().getAnswer().getAnswerText();
        if (answerText == null) {
            answerText = "";
        }
        String str = answerText;
        long responseTime = jPushMessageBean.getExtras().getResponseTime();
        String requestTime = jPushMessageBean.getExtras().getRequestTime();
        ((AiTutorViewModel) aITutorFragment.getMViewModel()).updateMessage(new AiTutor(2, j, requestStatus, 2, null, null, str, null, responseTime, (requestTime == null || (longOrNull = StringsKt.toLongOrNull(requestTime)) == null) ? 0L : longOrNull.longValue(), 176, null));
        if (jPushMessageBean.getExtras().getRequestStatus() != 0 || StringUtils.isEmpty(jPushMessageBean.getExtras().getAnswer().getAnswerText())) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Chat_Send_Fail, MapsKt.mapOf(TuplesKt.to("status", String.valueOf(jPushMessageBean.getExtras().getRequestStatus()))));
        } else {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Chat_Send_Success);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(AITutorFragment aITutorFragment, Long l) {
        AiTutorViewModel aiTutorViewModel = (AiTutorViewModel) aITutorFragment.getMViewModel();
        Intrinsics.checkNotNull(l);
        aiTutorViewModel.tryAgain(l.longValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void K(AITutorFragment aITutorFragment, int i) {
        if (aITutorFragment.isActive()) {
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "监听软键盘隐藏显示：height：" + i);
            FragmentActivity activity = aITutorFragment.getActivity();
            final View viewFindViewById = activity != null ? activity.findViewById(R.id.viewPager) : null;
            FragmentActivity activity2 = aITutorFragment.getActivity();
            View viewFindViewById2 = activity2 != null ? activity2.findViewById(R.id.bottomNavigationChat) : null;
            if (i > 0) {
                ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.setVoicePanelHeight(i);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setPadding(0, 0, 0, 0);
                }
                aITutorFragment.v(Math.max(((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).layoutContent.getPaddingBottom(), i));
                logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "软键盘弹出，抬起 layoutContent bottom=" + i);
                return;
            }
            if (((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.isVoicePanelVisible()) {
                return;
            }
            aITutorFragment.v(aITutorFragment.getActivity() instanceof MainActivity ? 0 : aITutorFragment.systemBarBottom);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(0);
            }
            final int iW = aITutorFragment.w();
            if (viewFindViewById != null) {
                viewFindViewById.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AITutorFragment.L(viewFindViewById, iW);
                    }
                });
            }
            logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "软键盘隐藏，恢复 ViewPager paddingBottom=" + iW);
        }
    }

    public static final void L(View view, int i) {
        view.setPadding(0, 0, 0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit N(Ref.FloatRef floatRef, float f, AITutorFragment aITutorFragment, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        int action = motionEvent.getAction();
        if (action == 0) {
            floatRef.element = motionEvent.getRawY();
        } else if (action == 1 && Math.abs(motionEvent.getRawY() - floatRef.element) < f) {
            ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.handleOutsideTouch(motionEvent);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final WindowInsetsCompat P(AITutorFragment aITutorFragment, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        Insets insets2 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        Insets insets3 = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets3, "getInsets(...)");
        aITutorFragment.systemBarBottom = insets2.bottom;
        View view2 = ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).statusBarPlaceholder;
        Intrinsics.checkNotNullExpressionValue(view2, "statusBarPlaceholder");
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = insets.top;
        view2.setLayoutParams(layoutParams);
        ((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).statusBarPlaceholder.setVisibility(insets.top > 0 ? 0 : 8);
        int i = insets3.bottom;
        if (i > 0) {
            aITutorFragment.v(i);
        } else if (!(aITutorFragment.getActivity() instanceof MainActivity) && !((FragmentAiTutorBinding) aITutorFragment.getMDatabind()).solvelyInputView.isVoicePanelVisible()) {
            aITutorFragment.v(aITutorFragment.systemBarBottom);
        }
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "insets statusTop=" + insets.top + ", navBottom=" + insets2.bottom + ", imeBottom=" + insets3.bottom);
        return windowInsetsCompat;
    }

    public static final Unit y(AITutorFragment aITutorFragment, boolean z, int i) {
        if (aITutorFragment.isActive()) {
            FragmentActivity activity = aITutorFragment.getActivity();
            final View viewFindViewById = activity != null ? activity.findViewById(R.id.viewPager) : null;
            FragmentActivity activity2 = aITutorFragment.getActivity();
            View viewFindViewById2 = activity2 != null ? activity2.findViewById(R.id.bottomNavigationChat) : null;
            if (z) {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(8);
                }
                if (viewFindViewById != null) {
                    viewFindViewById.setPadding(0, 0, 0, 0);
                }
            } else {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                }
                final int iW = aITutorFragment.w();
                if (viewFindViewById != null) {
                    viewFindViewById.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            AITutorFragment.z(viewFindViewById, iW);
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final void z(View view, int i) {
        view.setPadding(0, 0, 0, i);
    }

    public final List<AiTutor> I(List<AiTutor> dbMessages, Map<Pair<Long, Integer>, StreamingState> streamingMap) {
        StreamingState streamingState;
        if (streamingMap.isEmpty()) {
            return dbMessages;
        }
        List<AiTutor> list = dbMessages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AiTutor aiTutorCopy : list) {
            if (aiTutorCopy.getMessageType() == 2 && (streamingState = streamingMap.get(new Pair(Long.valueOf(aiTutorCopy.getAskTime()), Integer.valueOf(aiTutorCopy.getMessageType())))) != null) {
                aiTutorCopy = aiTutorCopy.copy((947 & 1) != 0 ? aiTutorCopy.messageType : 0, (947 & 2) != 0 ? aiTutorCopy.askTime : 0L, (947 & 4) != 0 ? aiTutorCopy.requestStatus : 0, (947 & 8) != 0 ? aiTutorCopy.nativeStatus : 3, (947 & 16) != 0 ? aiTutorCopy.title : null, (947 & 32) != 0 ? aiTutorCopy.dialogueText : null, (947 & 64) != 0 ? aiTutorCopy.answer : streamingState.getAnswer(), (947 & 128) != 0 ? aiTutorCopy.emoji : null, (947 & 256) != 0 ? aiTutorCopy.responseTime : 0L, (947 & 512) != 0 ? aiTutorCopy.requestTime : 0L);
            }
            arrayList.add(aiTutorCopy);
        }
        return arrayList;
    }

    public final void J() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        KeyboardUtils.registerSoftInputChangedListener(window, new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.mathsolvenow.panda.ui.main.aitutor.d
            public final void onSoftInputChanged(int i) {
                AITutorFragment.K(this.a, i);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        final float f = 10 * getResources().getDisplayMetrics().density;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        ((FragmentAiTutorBinding) getMDatabind()).chatWebView.setOnTapEventListener(new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.b
            public final Object invoke(Object obj) {
                return AITutorFragment.N(floatRef, f, this, (MotionEvent) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        ViewCompat.setOnApplyWindowInsetsListener(((FragmentAiTutorBinding) getMDatabind()).getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.aitutor.n
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AITutorFragment.P(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(((FragmentAiTutorBinding) getMDatabind()).getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment, com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        FirebaseLogger.INSTANCE.logEvent("Home_AITutor");
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        if (cacheUtil.isFirstInAitutor()) {
            AiTutorViewModel aiTutorViewModel = (AiTutorViewModel) getMViewModel();
            String string = getString(R.string.hi_there_need_help_with_maths);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aiTutorViewModel.addDefaultItem(string);
            AiTutorViewModel aiTutorViewModel2 = (AiTutorViewModel) getMViewModel();
            String string2 = getString(R.string.how_to_understand_the_least);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            aiTutorViewModel2.addDefaultItem(string2);
            cacheUtil.setFirstInAitutor(false);
        }
        O();
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "🌐 [initView] 初始化 ChatWebView（HTML 渲染方案）");
        ((FragmentAiTutorBinding) getMDatabind()).chatWebView.setOnTryAgainClickListener(new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.a
            public final Object invoke(Object obj) {
                return AITutorFragment.D(this.a, ((Long) obj).longValue());
            }
        });
        ((FragmentAiTutorBinding) getMDatabind()).chatWebView.setOnUserScrollListener(new Function2() { // from class: com.mathsolvenow.panda.ui.main.aitutor.f
            public final Object invoke(Object obj, Object obj2) {
                return AITutorFragment.E(this.a, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
            }
        });
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [initView] ChatWebView 已添加到布局");
        TitleView titleView = ((FragmentAiTutorBinding) getMDatabind()).titleView;
        String string3 = getString(R.string.chat);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        titleView.setText(string3);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("standalone")) {
            ((FragmentAiTutorBinding) getMDatabind()).titleView.setVisibility(8);
        }
        ((AiTutorViewModel) getMViewModel()).getAll();
        ((AiTutorViewModel) getMViewModel()).allMessages().observe(getViewLifecycleOwner(), new AITutorFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.g
            public final Object invoke(Object obj) {
                return AITutorFragment.F(this.a, (List) obj);
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass4(null), 3, (Object) null);
        x();
        LiveEventBus.get(JPushReceiverKt.PUSH_AITUTOR_KEY, JPushMessageBean.class).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.main.aitutor.h
            public final void onChanged(Object obj) {
                AITutorFragment.G(this.a, (JPushMessageBean) obj);
            }
        });
        LiveEventBus.get(AITutorFragmentKt.AITUTOR_TRY_AGAIN_KEY, Long.TYPE).observe(getViewLifecycleOwner(), new Observer() { // from class: com.mathsolvenow.panda.ui.main.aitutor.i
            public final void onChanged(Object obj) {
                AITutorFragment.H(this.a, (Long) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.fragment.BaseVmDbFragment
    public void onDestroyView() {
        Window window;
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "🗑️ [onDestroyView] Fragment destroy view");
        Job job = this.scrollJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.scrollJob = null;
        try {
            if (isActive()) {
                ((FragmentAiTutorBinding) getMDatabind()).chatWebView.onDestroy();
                logUtils.debugInfo(AITutorAdapter.CHAT_TAG, "✅ [onDestroyView] ChatWebView 已清理");
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [onDestroyView] ChatWebView.onDestroy 失败: " + e.getMessage());
        }
        ((FragmentAiTutorBinding) getMDatabind()).solvelyInputView.release();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            KeyboardUtils.unregisterSoftInputChangedListener(window);
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "注销软键盘监听器");
        }
        super.onDestroyView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseFragment
    public void onPause() {
        super.onPause();
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⏸️ [onPause] Fragment pause");
        try {
            if (isActive()) {
                ((FragmentAiTutorBinding) getMDatabind()).chatWebView.onPause();
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [onPause] ChatWebView.onPause 失败: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        super.onResume();
        LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "🔄 [onResume] Fragment resume");
        ((AiTutorViewModel) getMViewModel()).refushAiTutorState();
        try {
            if (isActive()) {
                ((FragmentAiTutorBinding) getMDatabind()).chatWebView.onResume();
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(AITutorAdapter.CHAT_TAG, "⚠️ [onResume] ChatWebView.onResume 失败: " + e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v(int imeBottom) {
        if (((FragmentAiTutorBinding) getMDatabind()).layoutContent.getPaddingBottom() != imeBottom) {
            LinearLayout linearLayout = ((FragmentAiTutorBinding) getMDatabind()).layoutContent;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "layoutContent");
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), imeBottom);
        }
    }

    public final int w() {
        MainActivity activity = getActivity();
        MainActivity mainActivity = activity instanceof MainActivity ? activity : null;
        int bottomNavigationHeight = mainActivity != null ? mainActivity.getBottomNavigationHeight() : 0;
        return bottomNavigationHeight > 0 ? bottomNavigationHeight : this.systemBarBottom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x() {
        ((FragmentAiTutorBinding) getMDatabind()).chatWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.aitutor.j
            @Override // java.lang.Runnable
            public final void run() {
                AITutorFragment.A(this.a);
            }
        });
        ((FragmentAiTutorBinding) getMDatabind()).solvelyInputView.setHint(R.string.enter_text);
        ((FragmentAiTutorBinding) getMDatabind()).solvelyInputView.getEditTextView().setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.main.aitutor.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return AITutorFragment.B(this.a, view, motionEvent);
            }
        });
        ((FragmentAiTutorBinding) getMDatabind()).solvelyInputView.setOnSendClick(new Function1() { // from class: com.mathsolvenow.panda.ui.main.aitutor.l
            public final Object invoke(Object obj) {
                return AITutorFragment.C(this.a, (String) obj);
            }
        });
        ((FragmentAiTutorBinding) getMDatabind()).solvelyInputView.setOnVoicePanelVisibilityChanged(new Function2() { // from class: com.mathsolvenow.panda.ui.main.aitutor.m
            public final Object invoke(Object obj, Object obj2) {
                return AITutorFragment.y(this.a, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
        J();
        M();
    }
}
