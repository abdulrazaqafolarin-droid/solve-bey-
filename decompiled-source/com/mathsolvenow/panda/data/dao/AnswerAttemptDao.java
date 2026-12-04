package com.mathsolvenow.panda.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.AttemptKey;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswerAttemptDao.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Dao
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J \u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0012J\u001e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0012J8\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\nH§@¢\u0006\u0002\u0010\u001dJT\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\"J&\u0010#\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u0010$J>\u0010%\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u0010+J&\u0010,\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u0010-J.\u0010.\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u00100J&\u00101\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u0010-JD\u00102\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u00010\u00062\b\u00104\u001a\u0004\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001c\u001a\u00020\u0016H§@¢\u0006\u0002\u00106J\u001c\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00032\u0006\u0010\u001a\u001a\u00020\nH§@¢\u0006\u0002\u00109J\u001c\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u00032\u0006\u0010\u001a\u001a\u00020\nH§@¢\u0006\u0002\u00109J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010<J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u0002080\u0003H§@¢\u0006\u0002\u0010<J\u0014\u0010>\u001a\b\u0012\u0004\u0012\u0002080\u0003H§@¢\u0006\u0002\u0010<J$\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u0006H§@¢\u0006\u0002\u0010AJ \u0010B\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u0006H§@¢\u0006\u0002\u0010AJ\u001c\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010D\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010@\u001a\u00020\u0006H§@¢\u0006\u0002\u0010AJ\u0016\u0010E\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007J\u0016\u0010G\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0007¨\u0006H"}, d2 = {"Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "", "getAttempts", "", "Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;", "qid", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttempt", "no", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countByQid", "getByAnswerId", "answerId", "update", "", "solvedProblem", "(Lcom/mathsolvenow/panda/data/model/entity/AnswerAttemptEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateQuestionTypeForAnswerId", V9EventType.ContentSection.QUESTION_TYPE, "insertAttempt", "", "e", "updateStream", "id", "status", "content", "t", "(JILjava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStreamForAnswerId", V9EventType.ContentSection.THINKING, "solveLanguage", "displayModules", "(Ljava/lang/String;ILjava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDisplayModulesForAnswerId", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHighlightAnnotationForAnswerId", "hasHighlightAnnotation", "", "visualAnnotationsStatus", "visualAnnotations", "answerJsonWithReferences", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatusForAnswerId", "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAttemptFeedback", "feedback", "(Ljava/lang/String;IIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLatestAttemptFeedback", "updateUserInputs", "selectedTags", "userInput", "imageUrls", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttemptKeysByStatus", "Lcom/mathsolvenow/panda/data/model/entity/AttemptKey;", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAttemptKeysByStatusNotEqual", "getSuccessAttemptsWithChemistryPic", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQuestionMediaGeneratingAttemptKeys", "getHighlightAnnotationGeneratingAttemptKeys", "getAttemptsByModel", "modelType", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestAttemptByModel", "getAllModelAttempts", "countByModel", "deleteByQuestionId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "deleteByAnswerId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AnswerAttemptDao {
    @Query("SELECT COUNT(*) FROM answer_attempts WHERE questionId=:qid AND answerDisplayModel=:modelType")
    @Nullable
    Object countByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Integer> continuation);

    @Query("SELECT COUNT(*) FROM answer_attempts WHERE questionId=:qid")
    @Nullable
    Object countByQid(@NotNull String str, @NotNull Continuation<? super Integer> continuation);

    @Query("DELETE FROM answer_attempts WHERE answerId=:answerId")
    @Nullable
    Object deleteByAnswerId(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Query("DELETE FROM answer_attempts WHERE questionId=:questionId")
    @Nullable
    Object deleteByQuestionId(@NotNull String str, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM answer_attempts WHERE questionId=:qid ORDER BY answerDisplayModel, attemptNo ASC")
    @Nullable
    Object getAllModelAttempts(@NotNull String str, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE questionId=:qid AND attemptNo=:no LIMIT 1")
    @Nullable
    Object getAttempt(@NotNull String str, int i, @NotNull Continuation<? super AnswerAttemptEntity> continuation);

    @Query("SELECT questionId, answerId FROM answer_attempts WHERE status=:status ORDER BY updatedAt DESC")
    @Nullable
    Object getAttemptKeysByStatus(int i, @NotNull Continuation<? super List<AttemptKey>> continuation);

    @Query("SELECT questionId, answerId FROM answer_attempts WHERE status != :status ORDER BY updatedAt DESC")
    @Nullable
    Object getAttemptKeysByStatusNotEqual(int i, @NotNull Continuation<? super List<AttemptKey>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE questionId=:qid ORDER BY attemptNo ASC")
    @Nullable
    Object getAttempts(@NotNull String str, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE questionId=:qid AND answerDisplayModel=:modelType ORDER BY attemptNo ASC")
    @Nullable
    Object getAttemptsByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<AnswerAttemptEntity>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE answerId=:answerId")
    @Nullable
    Object getByAnswerId(@NotNull String str, @NotNull Continuation<? super AnswerAttemptEntity> continuation);

    @Query("\n        SELECT questionId, answerId\n        FROM answer_attempts\n        WHERE hasHighlightAnnotation = 1\n          AND visualAnnotationsStatus IN ('processing', 'generating')\n        ORDER BY updatedAt DESC\n        LIMIT 50\n        ")
    @Nullable
    Object getHighlightAnnotationGeneratingAttemptKeys(@NotNull Continuation<? super List<AttemptKey>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE questionId=:qid AND answerDisplayModel=:modelType ORDER BY attemptNo DESC LIMIT 1")
    @Nullable
    Object getLatestAttemptByModel(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super AnswerAttemptEntity> continuation);

    @Query("\n        SELECT a.questionId, a.answerId\n        FROM answer_attempts a\n        INNER JOIN SolvedProblem s ON s.question_id = a.questionId\n        WHERE (s.html_video_status = 'generating' OR s.html_image_status = 'generating')\n          AND a.attemptNo = (\n              SELECT MAX(a2.attemptNo)\n              FROM answer_attempts a2\n              WHERE a2.questionId = a.questionId\n          )\n        ORDER BY a.updatedAt DESC\n        LIMIT 50\n        ")
    @Nullable
    Object getQuestionMediaGeneratingAttemptKeys(@NotNull Continuation<? super List<AttemptKey>> continuation);

    @Query("SELECT * FROM answer_attempts WHERE status = 0 AND streamContent LIKE '%answer_chemistry_pic%' ORDER BY updatedAt DESC LIMIT 50")
    @Nullable
    Object getSuccessAttemptsWithChemistryPic(@NotNull Continuation<? super List<AnswerAttemptEntity>> continuation);

    @Insert
    @Nullable
    Object insertAttempt(@NotNull AnswerAttemptEntity answerAttemptEntity, @NotNull Continuation<? super Long> continuation);

    @Query("UPDATE answer_attempts SET feedback=:feedback, updatedAt=:t WHERE questionId=:qid AND attemptNo=:no")
    @Nullable
    Object setAttemptFeedback(@NotNull String str, int i, int i2, long j, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET feedback=:feedback, updatedAt=:t WHERE questionId=:qid AND attemptNo=(SELECT MAX(attemptNo) FROM answer_attempts WHERE questionId=:qid)")
    @Nullable
    Object setLatestAttemptFeedback(@NotNull String str, int i, long j, @NotNull Continuation<? super Unit> continuation);

    @Update
    @Nullable
    Object update(@NotNull AnswerAttemptEntity answerAttemptEntity, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET displayModules=:displayModules, updatedAt=:t WHERE answerId=:answerId")
    @Nullable
    Object updateDisplayModulesForAnswerId(@NotNull String str, @NotNull String str2, long j, @NotNull Continuation<? super Unit> continuation);

    @Query("\n        UPDATE answer_attempts\n        SET hasHighlightAnnotation=:hasHighlightAnnotation,\n            visualAnnotationsStatus=:visualAnnotationsStatus,\n            visualAnnotations=:visualAnnotations,\n            answerJsonWithReferences=:answerJsonWithReferences,\n            updatedAt=:t\n        WHERE answerId=:answerId\n        ")
    @Nullable
    Object updateHighlightAnnotationForAnswerId(@NotNull String str, boolean z, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET questionType=:questionType WHERE answerId=:answerId")
    @Nullable
    Object updateQuestionTypeForAnswerId(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET status=:status, updatedAt=:t  WHERE answerId=:answerId")
    @Nullable
    Object updateStatusForAnswerId(@NotNull String str, int i, long j, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET status=:status, streamContent=:content, updatedAt=:t ,questionType=:questionType WHERE id=:id")
    @Nullable
    Object updateStream(long j, int i, @Nullable String str, long j2, int i2, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET status=:status, streamContent=:content, updatedAt=:t ,questionType=:questionType, thinking=:thinking, solve_language=:solveLanguage, displayModules=:displayModules WHERE answerId=:answerId")
    @Nullable
    Object updateStreamForAnswerId(@NotNull String str, int i, @Nullable String str2, long j, int i2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @NotNull Continuation<? super Unit> continuation);

    @Query("UPDATE answer_attempts SET selectedTags=:selectedTags, userInput=:userInput, imageUrls=:imageUrls, updatedAt=:t WHERE questionId=:qid AND answerId=:answerId")
    @Nullable
    Object updateUserInputs(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, long j, @NotNull Continuation<? super Unit> continuation);
}
