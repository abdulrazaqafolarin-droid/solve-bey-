package com.mathsolvenow.panda.data.dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProblemMessageDao.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Dao
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011H§@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\nJ\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0019\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001cH§@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cH§@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001cH§@¢\u0006\u0002\u0010\u001dJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\u0006\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000e¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/data/dao/ProblemMessageDao;", "", "getConversationsWithMessagesByQuestionId", "", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConversationsWithMessagesByAnswerId", "answerId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getConversationWithMessagesById", "conversationId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertConversation", "conversation", "Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConversation", "", "deleteConversation", "getConversationsByQuestionId", "getConversationsByAnswerId", "getConversationById", "id", "insertMessage", "message", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMessage", "deleteMessage", "getMessagesByConversationId", "getMessagesByConversationIdAndAnswerId", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMessageById", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ProblemMessageDao {
    @Delete
    @Nullable
    Object deleteConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Unit> continuation);

    @Delete
    @Nullable
    Object deleteMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM problem_conversation WHERE id = :id")
    @Nullable
    Object getConversationById(long j, @NotNull Continuation<? super ProblemConversation> continuation);

    @Query("SELECT * FROM problem_conversation WHERE id = :conversationId")
    @Transaction
    @Nullable
    Object getConversationWithMessagesById(long j, @NotNull Continuation<? super ConversationWithMessages> continuation);

    @Query("SELECT * FROM problem_conversation WHERE question_id = :questionId AND (answerId = :answerId OR :answerId = '')")
    @Nullable
    Object getConversationsByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<ProblemConversation>> continuation);

    @Query("SELECT * FROM problem_conversation WHERE question_id = :questionId")
    @Nullable
    Object getConversationsByQuestionId(@NotNull String str, @NotNull Continuation<? super List<ProblemConversation>> continuation);

    @Query("SELECT * FROM problem_conversation WHERE question_id = :questionId AND (answerId = :answerId OR :answerId = '')")
    @Transaction
    @Nullable
    Object getConversationsWithMessagesByAnswerId(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<ConversationWithMessages>> continuation);

    @Query("SELECT * FROM problem_conversation WHERE question_id = :questionId")
    @Transaction
    @Nullable
    Object getConversationsWithMessagesByQuestionId(@NotNull String str, @NotNull Continuation<? super List<ConversationWithMessages>> continuation);

    @Query("SELECT * FROM problem_message WHERE pm_id = :id")
    @Nullable
    Object getMessageById(long j, @NotNull Continuation<? super ProblemMessage> continuation);

    @Query("SELECT * FROM problem_message WHERE pm_conversationId = :conversationId ORDER BY pm_timestamp ASC")
    @Nullable
    Object getMessagesByConversationId(long j, @NotNull Continuation<? super List<ProblemMessage>> continuation);

    @Query("SELECT * FROM problem_message WHERE pm_conversationId = :conversationId AND (pm_answer_id = :answerId OR :answerId = '') ORDER BY pm_timestamp ASC")
    @Nullable
    Object getMessagesByConversationIdAndAnswerId(long j, @NotNull String str, @NotNull Continuation<? super List<ProblemMessage>> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insertConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Long> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insertMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Long> continuation);

    @Update
    @Nullable
    Object updateConversation(@NotNull ProblemConversation problemConversation, @NotNull Continuation<? super Unit> continuation);

    @Update
    @Nullable
    Object updateMessage(@NotNull ProblemMessage problemMessage, @NotNull Continuation<? super Unit> continuation);
}
