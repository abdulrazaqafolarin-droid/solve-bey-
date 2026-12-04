package com.mathsolvenow.panda.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ProblemMessageDao_Impl implements ProblemMessageDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<ProblemConversation> b;
    public final EntityInsertionAdapter<ProblemMessage> c;
    public final EntityDeletionOrUpdateAdapter<ProblemConversation> d;
    public final EntityDeletionOrUpdateAdapter<ProblemMessage> e;
    public final EntityDeletionOrUpdateAdapter<ProblemConversation> f;
    public final EntityDeletionOrUpdateAdapter<ProblemMessage> g;

    public ProblemMessageDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<ProblemConversation>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemConversation problemConversation) {
                supportSQLiteStatement.bindLong(1, problemConversation.getId());
                supportSQLiteStatement.bindString(2, problemConversation.getQuestionId());
                if (problemConversation.getAnswerId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, problemConversation.getAnswerId());
                }
                supportSQLiteStatement.bindString(4, problemConversation.getConversationTime());
                if (problemConversation.getStepKey() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, problemConversation.getStepKey());
                }
                if (problemConversation.getStepContent() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, problemConversation.getStepContent());
                }
                if (problemConversation.getStepType() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, problemConversation.getStepType());
                }
                if (problemConversation.getStepSequence() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindLong(8, problemConversation.getStepSequence().intValue());
                }
                if (problemConversation.getStepTitle() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, problemConversation.getStepTitle());
                }
            }

            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `problem_conversation` (`id`,`question_id`,`answerId`,`conversationTime`,`stepKey`,`stepContent`,`stepType`,`stepSequence`,`stepTitle`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            }
        };
        this.c = new EntityInsertionAdapter<ProblemMessage>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemMessage problemMessage) {
                supportSQLiteStatement.bindLong(1, problemMessage.getId());
                supportSQLiteStatement.bindLong(2, problemMessage.getConversationId());
                supportSQLiteStatement.bindString(3, problemMessage.getQuestionId());
                if (problemMessage.getAnswerId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, problemMessage.getAnswerId());
                }
                supportSQLiteStatement.bindString(5, problemMessage.getContent());
                supportSQLiteStatement.bindLong(6, problemMessage.getMsgType());
                supportSQLiteStatement.bindString(7, problemMessage.getRole());
                supportSQLiteStatement.bindLong(8, problemMessage.getStatus());
                supportSQLiteStatement.bindLong(9, problemMessage.getLocalStatus());
                if (problemMessage.getCommand() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, problemMessage.getCommand().intValue());
                }
                supportSQLiteStatement.bindLong(11, problemMessage.getTimestamp());
                if (problemMessage.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, problemMessage.getFeedback().intValue());
                }
                if (problemMessage.getViewLength() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindLong(13, problemMessage.getViewLength().intValue());
                }
            }

            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `problem_message` (`pm_id`,`pm_conversationId`,`pm_question_id`,`pm_answer_id`,`pm_content`,`pm_msgType`,`pm_role`,`pm_status`,`pm_localStatus`,`pm_command`,`pm_timestamp`,`pm_feedback`,`pm_view_length`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<ProblemConversation>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemConversation problemConversation) {
                supportSQLiteStatement.bindLong(1, problemConversation.getId());
            }

            @NonNull
            public String createQuery() {
                return "DELETE FROM `problem_conversation` WHERE `id` = ?";
            }
        };
        this.e = new EntityDeletionOrUpdateAdapter<ProblemMessage>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.4
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemMessage problemMessage) {
                supportSQLiteStatement.bindLong(1, problemMessage.getId());
            }

            @NonNull
            public String createQuery() {
                return "DELETE FROM `problem_message` WHERE `pm_id` = ?";
            }
        };
        this.f = new EntityDeletionOrUpdateAdapter<ProblemConversation>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.5
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemConversation problemConversation) {
                supportSQLiteStatement.bindLong(1, problemConversation.getId());
                supportSQLiteStatement.bindString(2, problemConversation.getQuestionId());
                if (problemConversation.getAnswerId() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, problemConversation.getAnswerId());
                }
                supportSQLiteStatement.bindString(4, problemConversation.getConversationTime());
                if (problemConversation.getStepKey() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, problemConversation.getStepKey());
                }
                if (problemConversation.getStepContent() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, problemConversation.getStepContent());
                }
                if (problemConversation.getStepType() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, problemConversation.getStepType());
                }
                if (problemConversation.getStepSequence() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindLong(8, problemConversation.getStepSequence().intValue());
                }
                if (problemConversation.getStepTitle() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, problemConversation.getStepTitle());
                }
                supportSQLiteStatement.bindLong(10, problemConversation.getId());
            }

            @NonNull
            public String createQuery() {
                return "UPDATE OR ABORT `problem_conversation` SET `id` = ?,`question_id` = ?,`answerId` = ?,`conversationTime` = ?,`stepKey` = ?,`stepContent` = ?,`stepType` = ?,`stepSequence` = ?,`stepTitle` = ? WHERE `id` = ?";
            }
        };
        this.g = new EntityDeletionOrUpdateAdapter<ProblemMessage>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.6
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull ProblemMessage problemMessage) {
                supportSQLiteStatement.bindLong(1, problemMessage.getId());
                supportSQLiteStatement.bindLong(2, problemMessage.getConversationId());
                supportSQLiteStatement.bindString(3, problemMessage.getQuestionId());
                if (problemMessage.getAnswerId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, problemMessage.getAnswerId());
                }
                supportSQLiteStatement.bindString(5, problemMessage.getContent());
                supportSQLiteStatement.bindLong(6, problemMessage.getMsgType());
                supportSQLiteStatement.bindString(7, problemMessage.getRole());
                supportSQLiteStatement.bindLong(8, problemMessage.getStatus());
                supportSQLiteStatement.bindLong(9, problemMessage.getLocalStatus());
                if (problemMessage.getCommand() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, problemMessage.getCommand().intValue());
                }
                supportSQLiteStatement.bindLong(11, problemMessage.getTimestamp());
                if (problemMessage.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindLong(12, problemMessage.getFeedback().intValue());
                }
                if (problemMessage.getViewLength() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindLong(13, problemMessage.getViewLength().intValue());
                }
                supportSQLiteStatement.bindLong(14, problemMessage.getId());
            }

            @NonNull
            public String createQuery() {
                return "UPDATE OR ABORT `problem_message` SET `pm_id` = ?,`pm_conversationId` = ?,`pm_question_id` = ?,`pm_answer_id` = ?,`pm_content` = ?,`pm_msgType` = ?,`pm_role` = ?,`pm_status` = ?,`pm_localStatus` = ?,`pm_command` = ?,`pm_timestamp` = ?,`pm_feedback` = ?,`pm_view_length` = ? WHERE `pm_id` = ?";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object deleteConversation(final ProblemConversation problemConversation, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.9
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    ProblemMessageDao_Impl.this.d.handle(problemConversation);
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object deleteMessage(final ProblemMessage problemMessage, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.10
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    ProblemMessageDao_Impl.this.e.handle(problemMessage);
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationById(long j, Continuation<? super ProblemConversation> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE id = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<ProblemConversation>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.18
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ProblemConversation call() throws Exception {
                ProblemConversation problemConversation = null;
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                    if (cursorQuery.moveToFirst()) {
                        problemConversation = new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    }
                    return problemConversation;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationWithMessagesById(long j, Continuation<? super ConversationWithMessages> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE id = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        return CoroutinesRoom.execute(this.a, true, DBUtil.createCancellationSignal(), new Callable<ConversationWithMessages>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.15
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ConversationWithMessages call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    ConversationWithMessages conversationWithMessages = null;
                    Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                        LongSparseArray longSparseArray = new LongSparseArray();
                        while (cursorQuery.moveToNext()) {
                            long j2 = cursorQuery.getLong(columnIndexOrThrow);
                            if (!longSparseArray.containsKey(j2)) {
                                longSparseArray.put(j2, new ArrayList());
                            }
                        }
                        cursorQuery.moveToPosition(-1);
                        ProblemMessageDao_Impl.this.j(longSparseArray);
                        if (cursorQuery.moveToFirst()) {
                            conversationWithMessages = new ConversationWithMessages(new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9)), (ArrayList) longSparseArray.get(cursorQuery.getLong(columnIndexOrThrow)));
                        }
                        ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        ProblemMessageDao_Impl.this.a.endTransaction();
                        return conversationWithMessages;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                    throw th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationsByAnswerId(String str, String str2, Continuation<? super List<ProblemConversation>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE question_id = ? AND (answerId = ? OR ? = '')", 3);
        roomSQLiteQueryAcquire.bindString(1, str);
        roomSQLiteQueryAcquire.bindString(2, str2);
        roomSQLiteQueryAcquire.bindString(3, str2);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<ProblemConversation>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.17
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ProblemConversation> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationsByQuestionId(String str, Continuation<? super List<ProblemConversation>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE question_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<ProblemConversation>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.16
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ProblemConversation> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9)));
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationsWithMessagesByAnswerId(String str, String str2, Continuation<? super List<ConversationWithMessages>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE question_id = ? AND (answerId = ? OR ? = '')", 3);
        roomSQLiteQueryAcquire.bindString(1, str);
        roomSQLiteQueryAcquire.bindString(2, str2);
        roomSQLiteQueryAcquire.bindString(3, str2);
        return CoroutinesRoom.execute(this.a, true, DBUtil.createCancellationSignal(), new Callable<List<ConversationWithMessages>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.14
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ConversationWithMessages> call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    String str3 = null;
                    Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                        LongSparseArray longSparseArray = new LongSparseArray();
                        while (cursorQuery.moveToNext()) {
                            long j = cursorQuery.getLong(columnIndexOrThrow);
                            if (!longSparseArray.containsKey(j)) {
                                longSparseArray.put(j, new ArrayList());
                            }
                        }
                        cursorQuery.moveToPosition(-1);
                        ProblemMessageDao_Impl.this.j(longSparseArray);
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new ConversationWithMessages(new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? str3 : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? str3 : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? str3 : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? str3 : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? str3 : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? str3 : cursorQuery.getString(columnIndexOrThrow9)), (ArrayList) longSparseArray.get(cursorQuery.getLong(columnIndexOrThrow))));
                            columnIndexOrThrow3 = columnIndexOrThrow3;
                            str3 = null;
                        }
                        ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        ProblemMessageDao_Impl.this.a.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                    throw th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getConversationsWithMessagesByQuestionId(String str, Continuation<? super List<ConversationWithMessages>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_conversation WHERE question_id = ?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        return CoroutinesRoom.execute(this.a, true, DBUtil.createCancellationSignal(), new Callable<List<ConversationWithMessages>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.13
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ConversationWithMessages> call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    String str2 = null;
                    Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                    try {
                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversationTime");
                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepKey");
                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepContent");
                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepType");
                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepSequence");
                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stepTitle");
                        LongSparseArray longSparseArray = new LongSparseArray();
                        while (cursorQuery.moveToNext()) {
                            long j = cursorQuery.getLong(columnIndexOrThrow);
                            if (!longSparseArray.containsKey(j)) {
                                longSparseArray.put(j, new ArrayList());
                            }
                        }
                        cursorQuery.moveToPosition(-1);
                        ProblemMessageDao_Impl.this.j(longSparseArray);
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new ConversationWithMessages(new ProblemConversation(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.isNull(columnIndexOrThrow3) ? str2 : cursorQuery.getString(columnIndexOrThrow3), cursorQuery.getString(columnIndexOrThrow4), cursorQuery.isNull(columnIndexOrThrow5) ? str2 : cursorQuery.getString(columnIndexOrThrow5), cursorQuery.isNull(columnIndexOrThrow6) ? str2 : cursorQuery.getString(columnIndexOrThrow6), cursorQuery.isNull(columnIndexOrThrow7) ? str2 : cursorQuery.getString(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? str2 : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow8)), cursorQuery.isNull(columnIndexOrThrow9) ? str2 : cursorQuery.getString(columnIndexOrThrow9)), (ArrayList) longSparseArray.get(cursorQuery.getLong(columnIndexOrThrow))));
                            columnIndexOrThrow3 = columnIndexOrThrow3;
                            str2 = null;
                        }
                        ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        ProblemMessageDao_Impl.this.a.endTransaction();
                        return arrayList;
                    } catch (Throwable th) {
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                    throw th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getMessageById(long j, Continuation<? super ProblemMessage> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_message WHERE pm_id = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<ProblemMessage>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.21
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ProblemMessage call() throws Exception {
                ProblemMessage problemMessage = null;
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_conversationId");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_question_id");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_answer_id");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_content");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_msgType");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_role");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_status");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_localStatus");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_command");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_timestamp");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_feedback");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_view_length");
                    if (cursorQuery.moveToFirst()) {
                        problemMessage = new ProblemMessage(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10)), cursorQuery.getLong(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)), cursorQuery.isNull(columnIndexOrThrow13) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow13)));
                    }
                    return problemMessage;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getMessagesByConversationId(long j, Continuation<? super List<ProblemMessage>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_message WHERE pm_conversationId = ? ORDER BY pm_timestamp ASC", 1);
        roomSQLiteQueryAcquire.bindLong(1, j);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<ProblemMessage>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.19
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ProblemMessage> call() throws Exception {
                AnonymousClass19 anonymousClass19 = this;
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_conversationId");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_question_id");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_answer_id");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_content");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_msgType");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_role");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_status");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_localStatus");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_command");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_timestamp");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_feedback");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_view_length");
                    try {
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new ProblemMessage(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10)), cursorQuery.getLong(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)), cursorQuery.isNull(columnIndexOrThrow13) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow13))));
                        }
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass19 = this;
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object getMessagesByConversationIdAndAnswerId(long j, String str, Continuation<? super List<ProblemMessage>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM problem_message WHERE pm_conversationId = ? AND (pm_answer_id = ? OR ? = '') ORDER BY pm_timestamp ASC", 3);
        roomSQLiteQueryAcquire.bindLong(1, j);
        roomSQLiteQueryAcquire.bindString(2, str);
        roomSQLiteQueryAcquire.bindString(3, str);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<ProblemMessage>>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.20
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<ProblemMessage> call() throws Exception {
                AnonymousClass20 anonymousClass20 = this;
                Cursor cursorQuery = DBUtil.query(ProblemMessageDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_conversationId");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_question_id");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_answer_id");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_content");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_msgType");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_role");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_status");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_localStatus");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_command");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_timestamp");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_feedback");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_view_length");
                    try {
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            arrayList.add(new ProblemMessage(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getInt(columnIndexOrThrow8), cursorQuery.getInt(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10)), cursorQuery.getLong(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow12)), cursorQuery.isNull(columnIndexOrThrow13) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow13))));
                        }
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass20 = this;
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object insertConversation(final ProblemConversation problemConversation, Continuation<? super Long> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Long>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.7
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(ProblemMessageDao_Impl.this.b.insertAndReturnId(problemConversation));
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object insertMessage(final ProblemMessage problemMessage, Continuation<? super Long> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Long>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.8
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    Long lValueOf = Long.valueOf(ProblemMessageDao_Impl.this.c.insertAndReturnId(problemMessage));
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return lValueOf;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    public final void j(@NonNull LongSparseArray<ArrayList<ProblemMessage>> longSparseArray) {
        if (longSparseArray.isEmpty()) {
            return;
        }
        if (longSparseArray.size() > 999) {
            RelationUtil.recursiveFetchLongSparseArray(longSparseArray, true, new Function1() { // from class: com.mathsolvenow.panda.data.dao.a
                public final Object invoke(Object obj) {
                    return this.a.k((LongSparseArray) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `pm_id`,`pm_conversationId`,`pm_question_id`,`pm_answer_id`,`pm_content`,`pm_msgType`,`pm_role`,`pm_status`,`pm_localStatus`,`pm_command`,`pm_timestamp`,`pm_feedback`,`pm_view_length` FROM `problem_message` WHERE `pm_conversationId` IN (");
        int size = longSparseArray.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        int i = 1;
        for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
            roomSQLiteQueryAcquire.bindLong(i, longSparseArray.keyAt(i2));
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "pm_conversationId");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList arrayList = (ArrayList) longSparseArray.get(cursorQuery.getLong(columnIndex));
                if (arrayList != null) {
                    arrayList.add(new ProblemMessage(cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getString(2), cursorQuery.isNull(3) ? null : cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getString(6), cursorQuery.getInt(7), cursorQuery.getInt(8), cursorQuery.isNull(9) ? null : Integer.valueOf(cursorQuery.getInt(9)), cursorQuery.getLong(10), cursorQuery.isNull(11) ? null : Integer.valueOf(cursorQuery.getInt(11)), cursorQuery.isNull(12) ? null : Integer.valueOf(cursorQuery.getInt(12))));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    public final /* synthetic */ Unit k(LongSparseArray longSparseArray) {
        j(longSparseArray);
        return Unit.INSTANCE;
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object updateConversation(final ProblemConversation problemConversation, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.11
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    ProblemMessageDao_Impl.this.f.handle(problemConversation);
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.ProblemMessageDao
    public Object updateMessage(final ProblemMessage problemMessage, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl.12
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                ProblemMessageDao_Impl.this.a.beginTransaction();
                try {
                    ProblemMessageDao_Impl.this.g.handle(problemMessage);
                    ProblemMessageDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    ProblemMessageDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }
}
