package com.mathsolvenow.panda.data.repository.local;

import com.blankj.utilcode.util.TimeUtils;
import com.mathsolvenow.panda.data.dao.ProblemMessageDao;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveAskRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\f\u0010\nJ\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\r\u0010\nJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u001b\u0010\u0019J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u001c\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001d\u0010\u0015J\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001e\u0010\u0015J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b \u0010\u0012J&\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\"\u0010#J\u001a\u0010$\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\bH\u0086@¢\u0006\u0004\b$\u0010\u0015J`\u0010+\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000eH\u0086@¢\u0006\u0004\b+\u0010,JT\u00101\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020(2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010(2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0004\b1\u00102JL\u00103\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020(2\b\b\u0002\u0010-\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0004\b3\u00104J \u00107\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\b2\u0006\u00106\u001a\u00020(H\u0086@¢\u0006\u0004\b7\u00108J \u0010:\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\b2\u0006\u00109\u001a\u00020(H\u0086@¢\u0006\u0004\b:\u00108J\u001a\u0010;\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b;\u0010\u0012J\"\u0010<\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b<\u0010#J\u001a\u0010=\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001c\u001a\u00020\bH\u0086@¢\u0006\u0004\b=\u0010\u0015J\u0018\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b?\u0010\u0012J\u0018\u0010@\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b@\u0010\u0012J \u0010A\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bA\u0010#J\u0018\u0010B\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\bH\u0086@¢\u0006\u0004\bB\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/mathsolvenow/panda/data/repository/local/SolveAskRepository;", "", "Lcom/mathsolvenow/panda/data/dao/ProblemMessageDao;", "dao", "<init>", "(Lcom/mathsolvenow/panda/data/dao/ProblemMessageDao;)V", "Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "conversation", "", "insertConversation", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "updateConversation", "deleteConversation", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "getConversationsByQuestionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "getConversationById", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "message", "insertMessage", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessage", "deleteMessage", "conversationId", "getMessagesByConversationId", "getMessageById", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "getConversationsWithMessagesByQuestionId", "answerId", "getConversationsWithMessagesByAnswerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConversationWithMessagesById", "stepKey", "stepContent", "stepType", "", "stepSequence", "stepTitle", "createNewConversation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "content", "msgType", "command", "stepLength", "addUserMessage", "(JLjava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addAssistantMessagePending", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "messageId", "feedback", "setMessageFeedback", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "length", "setMessageLength", "getLatestConversation", "getLatestConversationByAnswerId", "getLatestMessage", "", "hasConversations", "deleteAllConversationsByQuestionId", "deleteAllConversationsByAnswerId", "getPendingMessageCount", "a", "Lcom/mathsolvenow/panda/data/dao/ProblemMessageDao;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveAskRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveAskRepository.kt\ncom/mathsolvenow/panda/data/repository/local/SolveAskRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,348:1\n1999#2,14:349\n1999#2,14:363\n1999#2,14:377\n1869#2,2:391\n1869#2,2:393\n1788#2,4:395\n*S KotlinDebug\n*F\n+ 1 SolveAskRepository.kt\ncom/mathsolvenow/panda/data/repository/local/SolveAskRepository\n*L\n293#1:349,14\n298#1:363,14\n308#1:377,14\n327#1:391,2\n334#1:393,2\n346#1:395,4\n*E\n"})
public final class SolveAskRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ProblemMessageDao dao;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$deleteAllConversationsByAnswerId$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {0, 1}, l = {333, 335}, m = "deleteAllConversationsByAnswerId", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.deleteAllConversationsByAnswerId(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$deleteAllConversationsByQuestionId$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {0, 1}, l = {326, 328}, m = "deleteAllConversationsByQuestionId", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.deleteAllConversationsByQuestionId(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$getLatestConversation$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {}, l = {292}, m = "getLatestConversation", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.getLatestConversation(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$getLatestConversationByAnswerId$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {}, l = {297}, m = "getLatestConversationByAnswerId", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.getLatestConversationByAnswerId(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$getLatestMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {}, l = {307}, m = "getLatestMessage", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.getLatestMessage(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$getPendingMessageCount$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {}, l = {345}, m = "getPendingMessageCount", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.getPendingMessageCount(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$hasConversations$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {}, l = {317}, m = "hasConversations", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SolveAskRepository.this.hasConversations(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$setMessageFeedback$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {0, 0}, l = {266, 269}, m = "setMessageFeedback", n = {"this", "feedback"}, s = {"L$0", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return SolveAskRepository.this.setMessageFeedback(0L, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.data.repository.local.SolveAskRepository$setMessageLength$1, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.data.repository.local.SolveAskRepository", f = "SolveAskRepository.kt", i = {0, 0}, l = {279, 282}, m = "setMessageLength", n = {"this", "length"}, s = {"L$0", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return SolveAskRepository.this.setMessageLength(0L, 0, this);
        }
    }

    public SolveAskRepository(@NotNull ProblemMessageDao problemMessageDao) {
        Intrinsics.checkNotNullParameter(problemMessageDao, "dao");
        this.dao = problemMessageDao;
    }

    @Nullable
    public final Object addAssistantMessagePending(long j, int i, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Integer num, @NotNull Continuation<? super Long> continuation) {
        return insertMessage(new ProblemMessage(0L, j, str2, str3, str, i, "assistant", 1, 1, null, System.currentTimeMillis(), null, num, 1, null), continuation);
    }

    @Nullable
    public final Object addUserMessage(long j, @NotNull String str, int i, @Nullable Integer num, @NotNull String str2, @Nullable String str3, @Nullable Integer num2, @NotNull Continuation<? super Long> continuation) {
        return insertMessage(new ProblemMessage(0L, j, str2, str3, str, i, "user", 2, 2, num, System.currentTimeMillis(), null, num2, 1, null), continuation);
    }

    @Nullable
    public final Object createNewConversation(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num, @Nullable String str6, @NotNull Continuation<? super Long> continuation) {
        return insertConversation(new ProblemConversation(0L, str, str2, "conversation_" + TimeUtils.millis2String(System.currentTimeMillis(), "yyyy_MM_dd") + "_" + System.currentTimeMillis(), str3, str4, str5, num, str6, 1, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[LOOP:0: B:21:0x0060->B:31:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object deleteAllConversationsByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SolveAskRepository solveAskRepository;
        SolveAskRepository solveAskRepository2;
        Iterator it;
        ProblemConversation problemConversation;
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
        Object conversationsByAnswerId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                solveAskRepository = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(conversationsByAnswerId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) anonymousClass1.L$1;
                solveAskRepository2 = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(conversationsByAnswerId);
            }
            while (it.hasNext()) {
                problemConversation = (ProblemConversation) it.next();
                anonymousClass1.L$0 = solveAskRepository2;
                anonymousClass1.L$1 = it;
                anonymousClass1.label = 2;
                if (solveAskRepository2.deleteConversation(problemConversation, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(conversationsByAnswerId);
        ProblemMessageDao problemMessageDao = this.dao;
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        conversationsByAnswerId = problemMessageDao.getConversationsByAnswerId(str, str2, anonymousClass1);
        if (conversationsByAnswerId == coroutine_suspended) {
            return coroutine_suspended;
        }
        solveAskRepository = this;
        solveAskRepository2 = solveAskRepository;
        it = ((List) conversationsByAnswerId).iterator();
        while (it.hasNext()) {
            problemConversation = (ProblemConversation) it.next();
            anonymousClass1.L$0 = solveAskRepository2;
            anonymousClass1.L$1 = it;
            anonymousClass1.label = 2;
            if (solveAskRepository2.deleteConversation(problemConversation, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:? A[LOOP:0: B:21:0x005d->B:31:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object deleteAllConversationsByQuestionId(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SolveAskRepository solveAskRepository;
        SolveAskRepository solveAskRepository2;
        Iterator it;
        ProblemConversation problemConversation;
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
        Object conversationsByQuestionId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                solveAskRepository = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(conversationsByQuestionId);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) anonymousClass1.L$1;
                solveAskRepository2 = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(conversationsByQuestionId);
            }
            while (it.hasNext()) {
                problemConversation = (ProblemConversation) it.next();
                anonymousClass1.L$0 = solveAskRepository2;
                anonymousClass1.L$1 = it;
                anonymousClass1.label = 2;
                if (solveAskRepository2.deleteConversation(problemConversation, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(conversationsByQuestionId);
        anonymousClass1.L$0 = this;
        anonymousClass1.label = 1;
        conversationsByQuestionId = getConversationsByQuestionId(str, anonymousClass1);
        if (conversationsByQuestionId == coroutine_suspended) {
            return coroutine_suspended;
        }
        solveAskRepository = this;
        solveAskRepository2 = solveAskRepository;
        it = ((List) conversationsByQuestionId).iterator();
        while (it.hasNext()) {
            problemConversation = (ProblemConversation) it.next();
            anonymousClass1.L$0 = solveAskRepository2;
            anonymousClass1.L$1 = it;
            anonymousClass1.label = 2;
            if (solveAskRepository2.deleteConversation(problemConversation, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object deleteConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Unit> continuation) {
        Object objDeleteConversation = this.dao.deleteConversation(problemConversation, continuation);
        return objDeleteConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteConversation : Unit.INSTANCE;
    }

    @Nullable
    public final Object deleteMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Unit> continuation) {
        Object objDeleteMessage = this.dao.deleteMessage(problemMessage, continuation);
        return objDeleteMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteMessage : Unit.INSTANCE;
    }

    @Nullable
    public final Object getConversationById(long j, @NotNull Continuation<? super ProblemConversation> continuation) {
        return this.dao.getConversationById(j, continuation);
    }

    @Nullable
    public final Object getConversationWithMessagesById(long j, @NotNull Continuation<? super ConversationWithMessages> continuation) {
        return this.dao.getConversationWithMessagesById(j, continuation);
    }

    @Nullable
    public final Object getConversationsByQuestionId(@NotNull String str, @NotNull Continuation<? super List<ProblemConversation>> continuation) {
        return this.dao.getConversationsByQuestionId(str, continuation);
    }

    @Nullable
    public final Object getConversationsWithMessagesByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<ConversationWithMessages>> continuation) {
        return this.dao.getConversationsWithMessagesByAnswerId(str, str2, continuation);
    }

    @Nullable
    public final Object getConversationsWithMessagesByQuestionId(@NotNull String str, @NotNull Continuation<? super List<ConversationWithMessages>> continuation) {
        return this.dao.getConversationsWithMessagesByQuestionId(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLatestConversation(@NotNull String str, @NotNull Continuation<? super ProblemConversation> continuation) {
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
        Object conversationsByQuestionId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(conversationsByQuestionId);
            anonymousClass1.label = 1;
            conversationsByQuestionId = getConversationsByQuestionId(str, anonymousClass1);
            if (conversationsByQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(conversationsByQuestionId);
        }
        Iterator it = ((List) conversationsByQuestionId).iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long id = ((ProblemConversation) next).getId();
            do {
                Object next2 = it.next();
                long id2 = ((ProblemConversation) next2).getId();
                if (id < id2) {
                    next = next2;
                    id = id2;
                }
            } while (it.hasNext());
        }
        return next;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLatestConversationByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super ProblemConversation> continuation) {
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
        Object conversationsByAnswerId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(conversationsByAnswerId);
            ProblemMessageDao problemMessageDao = this.dao;
            anonymousClass1.label = 1;
            conversationsByAnswerId = problemMessageDao.getConversationsByAnswerId(str, str2, anonymousClass1);
            if (conversationsByAnswerId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(conversationsByAnswerId);
        }
        Iterator it = ((List) conversationsByAnswerId).iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long id = ((ProblemConversation) next).getId();
            do {
                Object next2 = it.next();
                long id2 = ((ProblemConversation) next2).getId();
                if (id < id2) {
                    next = next2;
                    id = id2;
                }
            } while (it.hasNext());
        }
        return next;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getLatestMessage(long j, @NotNull Continuation<? super ProblemMessage> continuation) {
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
        Object messagesByConversationId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(messagesByConversationId);
            anonymousClass1.label = 1;
            messagesByConversationId = getMessagesByConversationId(j, anonymousClass1);
            if (messagesByConversationId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(messagesByConversationId);
        }
        Iterator it = ((List) messagesByConversationId).iterator();
        if (!it.hasNext()) {
            return null;
        }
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
        return next;
    }

    @Nullable
    public final Object getMessageById(long j, @NotNull Continuation<? super ProblemMessage> continuation) {
        return this.dao.getMessageById(j, continuation);
    }

    @Nullable
    public final Object getMessagesByConversationId(long j, @NotNull Continuation<? super List<ProblemMessage>> continuation) {
        return this.dao.getMessagesByConversationId(j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getPendingMessageCount(long j, @NotNull Continuation<? super Integer> continuation) {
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
        Object messagesByConversationId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(messagesByConversationId);
            anonymousClass1.label = 1;
            messagesByConversationId = getMessagesByConversationId(j, anonymousClass1);
            if (messagesByConversationId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(messagesByConversationId);
        }
        List list = (List) messagesByConversationId;
        int i3 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ProblemMessage) it.next()).getStatus() == 1 && (i3 = i3 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return Boxing.boxInt(i3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object hasConversations(@NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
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
        Object conversationsByQuestionId = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(conversationsByQuestionId);
            anonymousClass1.label = 1;
            conversationsByQuestionId = getConversationsByQuestionId(str, anonymousClass1);
            if (conversationsByQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(conversationsByQuestionId);
        }
        return Boxing.boxBoolean(!((List) conversationsByQuestionId).isEmpty());
    }

    @Nullable
    public final Object insertConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Long> continuation) {
        return this.dao.insertConversation(problemConversation, continuation);
    }

    @Nullable
    public final Object insertMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Long> continuation) {
        return this.dao.insertMessage(problemMessage, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object setMessageFeedback(long j, int i, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SolveAskRepository solveAskRepository;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object messageById = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = anonymousClass1.I$0;
                solveAskRepository = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(messageById);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageById);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(messageById);
        anonymousClass1.L$0 = this;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 1;
        messageById = getMessageById(j, anonymousClass1);
        if (messageById == coroutine_suspended) {
            return coroutine_suspended;
        }
        solveAskRepository = this;
        ProblemMessage problemMessage = (ProblemMessage) messageById;
        if (problemMessage != null) {
            problemMessage.setFeedback(Boxing.boxInt(i));
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            if (solveAskRepository.updateMessage(problemMessage, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object setMessageLength(long j, int i, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        SolveAskRepository solveAskRepository;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object messageById = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = anonymousClass1.I$0;
                solveAskRepository = (SolveAskRepository) anonymousClass1.L$0;
                ResultKt.throwOnFailure(messageById);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(messageById);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(messageById);
        anonymousClass1.L$0 = this;
        anonymousClass1.I$0 = i;
        anonymousClass1.label = 1;
        messageById = getMessageById(j, anonymousClass1);
        if (messageById == coroutine_suspended) {
            return coroutine_suspended;
        }
        solveAskRepository = this;
        ProblemMessage problemMessage = (ProblemMessage) messageById;
        if (problemMessage != null) {
            problemMessage.setViewLength(Boxing.boxInt(i));
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            if (solveAskRepository.updateMessage(problemMessage, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object updateConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateConversation = this.dao.updateConversation(problemConversation, continuation);
        return objUpdateConversation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateConversation : Unit.INSTANCE;
    }

    @Nullable
    public final Object updateMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateMessage = this.dao.updateMessage(problemMessage, continuation);
        return objUpdateMessage == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateMessage : Unit.INSTANCE;
    }
}
