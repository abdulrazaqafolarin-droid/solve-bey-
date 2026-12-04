package com.mathsolvenow.panda.data.repository.local;

import androidx.lifecycle.LiveData;
import com.mathsolvenow.panda.data.dao.AiTutorDao;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AiTutorRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0086@¢\u0006\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/data/repository/local/AiTutorRepository;", "", "Lcom/mathsolvenow/panda/data/dao/AiTutorDao;", "dao", "<init>", "(Lcom/mathsolvenow/panda/data/dao/AiTutorDao;)V", "Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "aiTutor", "", "insert", "(Lcom/mathsolvenow/panda/data/model/entity/AiTutor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/LiveData;", "observeData", "()Landroidx/lifecycle/LiveData;", "", "askTime", "", "messageType", "findAiTutor", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findPendingAnswers", "a", "Lcom/mathsolvenow/panda/data/dao/AiTutorDao;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AiTutorRepository {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AiTutorDao dao;

    public AiTutorRepository(@NotNull AiTutorDao aiTutorDao) {
        Intrinsics.checkNotNullParameter(aiTutorDao, "dao");
        this.dao = aiTutorDao;
    }

    @Nullable
    public final Object findAiTutor(long j, int i, @NotNull Continuation<? super AiTutor> continuation) {
        return this.dao.findAiTutor(j, i, continuation);
    }

    @Nullable
    public final Object findPendingAnswers(@NotNull Continuation<? super List<AiTutor>> continuation) {
        return this.dao.findPendingAnswers(continuation);
    }

    @Nullable
    public final Object getAll(@NotNull Continuation<? super List<AiTutor>> continuation) {
        return this.dao.getAllAiTutors(continuation);
    }

    @Nullable
    public final Object insert(@NotNull AiTutor aiTutor, @NotNull Continuation<? super Unit> continuation) {
        Object objInsert = this.dao.insert(aiTutor, continuation);
        return objInsert == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsert : Unit.INSTANCE;
    }

    @NotNull
    public final LiveData<List<AiTutor>> observeData() {
        return this.dao.observeData();
    }

    @Nullable
    public final Object update(@NotNull AiTutor aiTutor, @NotNull Continuation<? super Unit> continuation) {
        Object objInsert = this.dao.insert(aiTutor, continuation);
        return objInsert == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsert : Unit.INSTANCE;
    }
}
