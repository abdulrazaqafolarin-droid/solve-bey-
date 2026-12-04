package com.mathsolvenow.panda.data.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AiTutorDao.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Dao
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u000bH'J \u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\bH§@¢\u0006\u0002\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/data/dao/AiTutorDao;", "", "insert", "", "aiTutor", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllAiTutors", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeData", "Landroidx/lifecycle/LiveData;", "findAiTutor", "askTime", "", "messageType", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findPendingAnswers", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AiTutorDao {
    @Query("SELECT * FROM AiTutor WHERE messageType = :messageType and askTime=:askTime")
    @Nullable
    Object findAiTutor(long j, int i, @NotNull Continuation<? super AiTutor> continuation);

    @Query("SELECT * FROM AiTutor WHERE messageType = 2 and nativeStatus=0")
    @Nullable
    Object findPendingAnswers(@NotNull Continuation<? super List<AiTutor>> continuation);

    @Query("SELECT * FROM AiTutor ORDER BY askTime")
    @Nullable
    Object getAllAiTutors(@NotNull Continuation<? super List<AiTutor>> continuation);

    @Insert(onConflict = 1)
    @Nullable
    Object insert(@NotNull AiTutor aiTutor, @NotNull Continuation<? super Unit> continuation);

    @Query("SELECT * FROM AiTutor order by askTime")
    @NotNull
    LiveData<List<AiTutor>> observeData();
}
