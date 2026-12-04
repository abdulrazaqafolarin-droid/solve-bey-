package com.mathsolvenow.panda.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithConversations;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvedProblemDao.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Dao
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0007H'J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H§@¢\u0006\u0002\u0010\nJ\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H'J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aH§@¢\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001d\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u001f\u001a\u00020 H§@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0017J\u000e\u0010#\u001a\u00020 H§@¢\u0006\u0002\u0010\nJ\u001e\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u0003H'J\u001e\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016H§@¢\u0006\u0002\u0010&J>\u0010*\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u0016H§@¢\u0006\u0002\u00100J\u001e\u00101\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H§@¢\u0006\u0002\u0010&J\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H§@¢\u0006\u0002\u0010\n¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "", "observeSolvedMsgData", "Landroidx/lifecycle/LiveData;", "", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "observeSelectionHistory", "Lkotlinx/coroutines/flow/Flow;", "getSolvedProblemsWithConversations", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithConversations;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "", "solvedProblem", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "delete", "getAll", "observeData", "getByQuestionId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUnread", "unread", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBySolvelyTime", "solvelyTime", "getSolvedProblemByState", "status", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readProblem", "getUnreadCount", "setFeedback", "feedback", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeUnreadCount", "updateStreamContent", "streamContent", "updateQuestionMedia", "htmlVideoStatus", "htmlVideoUrl", "htmlVideoCoverUrl", "htmlImageStatus", "htmlImages", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateQuestionRenderRoute", "renderProtocol", "getStreamSolvedProblems", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SolvedProblemDao {
    @Delete
    @Nullable
    Object delete(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM SolvedProblem order by timestamp desc limit 50")
    @Nullable
    Object getAll(@NotNull Continuation<? super List<SolvedProblem>> continuation);

    @Query("SELECT * FROM SolvedProblem WHERE question_id=:questionId")
    @Nullable
    Object getByQuestionId(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation);

    @Query("SELECT * FROM SolvedProblem WHERE solvelyTime=:solvelyTime")
    @Nullable
    Object getBySolvelyTime(@NotNull String str, @NotNull Continuation<? super SolvedProblem> continuation);

    @Query("SELECT * FROM SolvedProblem WHERE status=:status limit 50")
    @Nullable
    Object getSolvedProblemByState(int i, @NotNull Continuation<? super List<SolvedProblem>> continuation);

    @Query("SELECT * FROM SolvedProblem")
    @Transaction
    @Nullable
    Object getSolvedProblemsWithConversations(@NotNull Continuation<? super List<SolvedProblemWithConversations>> continuation);

    @Query("SELECT * FROM SolvedProblem WHERE isStream=1 order by timestamp desc limit 50")
    @Nullable
    Object getStreamSolvedProblems(@NotNull Continuation<? super List<SolvedProblem>> continuation);

    @Query("SELECT COUNT(*) FROM SolvedProblem WHERE unread = 1 ")
    @Nullable
    Object getUnreadCount(@NotNull Continuation<? super Integer> continuation);

    @Query("SELECT * FROM SolvedProblem order by timestamp desc limit 50")
    @NotNull
    LiveData<List<SolvedProblem>> observeData();

    @Query("\n    SELECT sp.*, pm.*\n    FROM SolvedProblem sp\n    LEFT JOIN problem_message pm\n      ON pm.pm_id = COALESCE(\n        (\n          SELECT MIN(pm2.pm_id)\n          FROM problem_message pm2\n          WHERE pm2.pm_role = 'assistant'\n            AND pm2.pm_question_id = sp.question_id\n            AND pm2.pm_answer_id = (\n              SELECT aa1.answerId FROM answer_attempts aa1\n              WHERE aa1.questionId = sp.question_id\n                AND EXISTS (\n                  SELECT 1 FROM problem_message pmx\n                  WHERE pmx.pm_question_id = aa1.questionId AND pmx.pm_answer_id = aa1.answerId\n                )\n              ORDER BY aa1.createdAt DESC\n              LIMIT 1\n            )\n        ),\n        (\n          SELECT MIN(pm3.pm_id)\n          FROM problem_message pm3\n          WHERE pm3.pm_role = 'assistant'\n            AND pm3.pm_question_id = sp.question_id\n            AND (pm3.pm_answer_id IS NULL OR pm3.pm_answer_id = '')\n        )\n      )\n    ORDER BY sp.timestamp DESC\n")
    @NotNull
    Flow<List<SolvedProblemWithMessageSummary>> observeSelectionHistory();

    @Query("\n    SELECT sp.*, pm.*\n    FROM SolvedProblem sp\n    LEFT JOIN problem_message pm\n      ON pm.pm_id = COALESCE(\n        (\n          SELECT MIN(pm2.pm_id)\n          FROM problem_message pm2\n          WHERE pm2.pm_role = 'assistant'\n            AND pm2.pm_question_id = sp.question_id\n            AND pm2.pm_answer_id = (\n              SELECT aa1.answerId FROM answer_attempts aa1\n              WHERE aa1.questionId = sp.question_id\n                AND EXISTS (\n                  SELECT 1 FROM problem_message pmx\n                  WHERE pmx.pm_question_id = aa1.questionId AND pmx.pm_answer_id = aa1.answerId\n                )\n              ORDER BY aa1.createdAt DESC\n              LIMIT 1\n            )\n        ),\n        (\n          SELECT MIN(pm3.pm_id)\n          FROM problem_message pm3\n          WHERE pm3.pm_role = 'assistant'\n            AND pm3.pm_question_id = sp.question_id\n            AND (pm3.pm_answer_id IS NULL OR pm3.pm_answer_id = '')\n        )\n      )\n    ORDER BY sp.timestamp DESC\n LIMIT 50")
    @NotNull
    LiveData<List<SolvedProblemWithMessageSummary>> observeSolvedMsgData();

    @Query("SELECT COUNT(*) FROM SolvedProblem WHERE unread = 1 and status= 0 ")
    @NotNull
    LiveData<Integer> observeUnreadCount();

    @Query("UPDATE SolvedProblem SET unread = 0 WHERE question_id=:questionId")
    @Nullable
    Object readProblem(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object save(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE SolvedProblem SET feedback = :feedback WHERE question_id=:questionId")
    @Nullable
    Object setFeedback(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @Update
    @Nullable
    Object update(@NotNull SolvedProblem solvedProblem, @NotNull Continuation<? super Unit> continuation);

    @Query("\n        UPDATE SolvedProblem\n        SET html_video_status=:htmlVideoStatus,\n            html_video_url=:htmlVideoUrl,\n            html_video_cover_url=:htmlVideoCoverUrl,\n            html_image_status=:htmlImageStatus,\n            html_images=:htmlImages\n        WHERE question_id=:questionId\n        ")
    @Nullable
    Object updateQuestionMedia(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE SolvedProblem SET question_render_protocol=:renderProtocol WHERE question_id=:questionId")
    @Nullable
    Object updateQuestionRenderRoute(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE SolvedProblem SET stream_content = :streamContent WHERE question_id=:questionId")
    @Nullable
    Object updateStreamContent(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE SolvedProblem SET unread=:unread WHERE question_id=:questionId")
    @Nullable
    Object updateUnread(@NotNull String str, boolean z, @NotNull Continuation<? super Unit> continuation);
}
