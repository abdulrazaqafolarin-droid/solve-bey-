package com.mathsolvenow.panda.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.AttemptKey;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class AnswerAttemptDao_Impl implements AnswerAttemptDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<AnswerAttemptEntity> b;
    public final EntityDeletionOrUpdateAdapter<AnswerAttemptEntity> c;
    public final SharedSQLiteStatement d;
    public final SharedSQLiteStatement e;
    public final SharedSQLiteStatement f;
    public final SharedSQLiteStatement g;
    public final SharedSQLiteStatement h;
    public final SharedSQLiteStatement i;
    public final SharedSQLiteStatement j;
    public final SharedSQLiteStatement k;
    public final SharedSQLiteStatement l;
    public final SharedSQLiteStatement m;
    public final SharedSQLiteStatement n;

    public AnswerAttemptDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<AnswerAttemptEntity>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull AnswerAttemptEntity answerAttemptEntity) {
                supportSQLiteStatement.bindLong(1, answerAttemptEntity.getId());
                supportSQLiteStatement.bindString(2, answerAttemptEntity.getQuestionId());
                supportSQLiteStatement.bindString(3, answerAttemptEntity.getAnswerId());
                if (answerAttemptEntity.getFromAnswerId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, answerAttemptEntity.getFromAnswerId());
                }
                supportSQLiteStatement.bindLong(5, answerAttemptEntity.getAttemptNo());
                supportSQLiteStatement.bindLong(6, answerAttemptEntity.getStatus());
                supportSQLiteStatement.bindLong(7, answerAttemptEntity.getQuestionType());
                if (answerAttemptEntity.getRenderType() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, answerAttemptEntity.getRenderType());
                }
                if (answerAttemptEntity.getStreamContent() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, answerAttemptEntity.getStreamContent());
                }
                if (answerAttemptEntity.getThinking() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, answerAttemptEntity.getThinking());
                }
                if (answerAttemptEntity.getSelectedTags() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, answerAttemptEntity.getSelectedTags());
                }
                if (answerAttemptEntity.getUserInput() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, answerAttemptEntity.getUserInput());
                }
                if (answerAttemptEntity.getImageUrls() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, answerAttemptEntity.getImageUrls());
                }
                if (answerAttemptEntity.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, answerAttemptEntity.getFeedback());
                }
                if (answerAttemptEntity.getAnswerDisplayModel() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, answerAttemptEntity.getAnswerDisplayModel());
                }
                supportSQLiteStatement.bindLong(16, answerAttemptEntity.getCreatedAt());
                supportSQLiteStatement.bindLong(17, answerAttemptEntity.getUpdatedAt());
                if (answerAttemptEntity.getExtra() == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, answerAttemptEntity.getExtra());
                }
                supportSQLiteStatement.bindLong(19, answerAttemptEntity.getSchemaVersion());
                supportSQLiteStatement.bindLong(20, answerAttemptEntity.isLegacyData());
                if (answerAttemptEntity.getSolveLanguage() == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindString(21, answerAttemptEntity.getSolveLanguage());
                }
                supportSQLiteStatement.bindString(22, answerAttemptEntity.getDisplayModules());
                supportSQLiteStatement.bindLong(23, answerAttemptEntity.getHasHighlightAnnotation() ? 1L : 0L);
                supportSQLiteStatement.bindString(24, answerAttemptEntity.getVisualAnnotationsStatus());
                supportSQLiteStatement.bindString(25, answerAttemptEntity.getVisualAnnotations());
                supportSQLiteStatement.bindString(26, answerAttemptEntity.getAnswerJsonWithReferences());
            }

            @NonNull
            public String createQuery() {
                return "INSERT OR ABORT INTO `answer_attempts` (`id`,`questionId`,`answerId`,`fromAnswerId`,`attemptNo`,`status`,`questionType`,`renderType`,`streamContent`,`thinking`,`selectedTags`,`userInput`,`imageUrls`,`feedback`,`answerDisplayModel`,`createdAt`,`updatedAt`,`extra`,`schemaVersion`,`isLegacyData`,`solve_language`,`displayModules`,`hasHighlightAnnotation`,`visualAnnotationsStatus`,`visualAnnotations`,`answerJsonWithReferences`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.c = new EntityDeletionOrUpdateAdapter<AnswerAttemptEntity>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull AnswerAttemptEntity answerAttemptEntity) {
                supportSQLiteStatement.bindLong(1, answerAttemptEntity.getId());
                supportSQLiteStatement.bindString(2, answerAttemptEntity.getQuestionId());
                supportSQLiteStatement.bindString(3, answerAttemptEntity.getAnswerId());
                if (answerAttemptEntity.getFromAnswerId() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, answerAttemptEntity.getFromAnswerId());
                }
                supportSQLiteStatement.bindLong(5, answerAttemptEntity.getAttemptNo());
                supportSQLiteStatement.bindLong(6, answerAttemptEntity.getStatus());
                supportSQLiteStatement.bindLong(7, answerAttemptEntity.getQuestionType());
                if (answerAttemptEntity.getRenderType() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, answerAttemptEntity.getRenderType());
                }
                if (answerAttemptEntity.getStreamContent() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, answerAttemptEntity.getStreamContent());
                }
                if (answerAttemptEntity.getThinking() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, answerAttemptEntity.getThinking());
                }
                if (answerAttemptEntity.getSelectedTags() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, answerAttemptEntity.getSelectedTags());
                }
                if (answerAttemptEntity.getUserInput() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, answerAttemptEntity.getUserInput());
                }
                if (answerAttemptEntity.getImageUrls() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, answerAttemptEntity.getImageUrls());
                }
                if (answerAttemptEntity.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindString(14, answerAttemptEntity.getFeedback());
                }
                if (answerAttemptEntity.getAnswerDisplayModel() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, answerAttemptEntity.getAnswerDisplayModel());
                }
                supportSQLiteStatement.bindLong(16, answerAttemptEntity.getCreatedAt());
                supportSQLiteStatement.bindLong(17, answerAttemptEntity.getUpdatedAt());
                if (answerAttemptEntity.getExtra() == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, answerAttemptEntity.getExtra());
                }
                supportSQLiteStatement.bindLong(19, answerAttemptEntity.getSchemaVersion());
                supportSQLiteStatement.bindLong(20, answerAttemptEntity.isLegacyData());
                if (answerAttemptEntity.getSolveLanguage() == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindString(21, answerAttemptEntity.getSolveLanguage());
                }
                supportSQLiteStatement.bindString(22, answerAttemptEntity.getDisplayModules());
                supportSQLiteStatement.bindLong(23, answerAttemptEntity.getHasHighlightAnnotation() ? 1L : 0L);
                supportSQLiteStatement.bindString(24, answerAttemptEntity.getVisualAnnotationsStatus());
                supportSQLiteStatement.bindString(25, answerAttemptEntity.getVisualAnnotations());
                supportSQLiteStatement.bindString(26, answerAttemptEntity.getAnswerJsonWithReferences());
                supportSQLiteStatement.bindLong(27, answerAttemptEntity.getId());
            }

            @NonNull
            public String createQuery() {
                return "UPDATE OR ABORT `answer_attempts` SET `id` = ?,`questionId` = ?,`answerId` = ?,`fromAnswerId` = ?,`attemptNo` = ?,`status` = ?,`questionType` = ?,`renderType` = ?,`streamContent` = ?,`thinking` = ?,`selectedTags` = ?,`userInput` = ?,`imageUrls` = ?,`feedback` = ?,`answerDisplayModel` = ?,`createdAt` = ?,`updatedAt` = ?,`extra` = ?,`schemaVersion` = ?,`isLegacyData` = ?,`solve_language` = ?,`displayModules` = ?,`hasHighlightAnnotation` = ?,`visualAnnotationsStatus` = ?,`visualAnnotations` = ?,`answerJsonWithReferences` = ? WHERE `id` = ?";
            }
        };
        this.d = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.3
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET questionType=? WHERE answerId=?";
            }
        };
        this.e = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.4
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET status=?, streamContent=?, updatedAt=? ,questionType=? WHERE id=?";
            }
        };
        this.f = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.5
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET status=?, streamContent=?, updatedAt=? ,questionType=?, thinking=?, solve_language=?, displayModules=? WHERE answerId=?";
            }
        };
        this.g = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.6
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET displayModules=?, updatedAt=? WHERE answerId=?";
            }
        };
        this.h = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.7
            @NonNull
            public String createQuery() {
                return "\n        UPDATE answer_attempts\n        SET hasHighlightAnnotation=?,\n            visualAnnotationsStatus=?,\n            visualAnnotations=?,\n            answerJsonWithReferences=?,\n            updatedAt=?\n        WHERE answerId=?\n        ";
            }
        };
        this.i = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.8
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET status=?, updatedAt=?  WHERE answerId=?";
            }
        };
        this.j = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.9
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET feedback=?, updatedAt=? WHERE questionId=? AND attemptNo=?";
            }
        };
        this.k = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.10
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET feedback=?, updatedAt=? WHERE questionId=? AND attemptNo=(SELECT MAX(attemptNo) FROM answer_attempts WHERE questionId=?)";
            }
        };
        this.l = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.11
            @NonNull
            public String createQuery() {
                return "UPDATE answer_attempts SET selectedTags=?, userInput=?, imageUrls=?, updatedAt=? WHERE questionId=? AND answerId=?";
            }
        };
        this.m = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.12
            @NonNull
            public String createQuery() {
                return "DELETE FROM answer_attempts WHERE questionId=?";
            }
        };
        this.n = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.13
            @NonNull
            public String createQuery() {
                return "DELETE FROM answer_attempts WHERE answerId=?";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object countByModel(String str, String str2, Continuation<? super Integer> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM answer_attempts WHERE questionId=? AND answerDisplayModel=?", 2);
        roomSQLiteQueryAcquire.bindString(1, str);
        roomSQLiteQueryAcquire.bindString(2, str2);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<Integer>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.39
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    return cursorQuery.moveToFirst() ? Integer.valueOf(cursorQuery.getInt(0)) : 0;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object countByQid(String str, Continuation<? super Integer> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM answer_attempts WHERE questionId=?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<Integer>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.29
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    return cursorQuery.moveToFirst() ? Integer.valueOf(cursorQuery.getInt(0)) : 0;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object deleteByAnswerId(final String str, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.26
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.n.acquire();
                supportSQLiteStatementAcquire.bindString(1, str);
                try {
                    AnswerAttemptDao_Impl.this.a.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        AnswerAttemptDao_Impl.this.a.endTransaction();
                        AnswerAttemptDao_Impl.this.n.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        AnswerAttemptDao_Impl.this.a.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    AnswerAttemptDao_Impl.this.n.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object deleteByQuestionId(final String str, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.25
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.m.acquire();
                supportSQLiteStatementAcquire.bindString(1, str);
                try {
                    AnswerAttemptDao_Impl.this.a.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        AnswerAttemptDao_Impl.this.a.endTransaction();
                        AnswerAttemptDao_Impl.this.m.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        AnswerAttemptDao_Impl.this.a.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    AnswerAttemptDao_Impl.this.m.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object getAllModelAttempts(String str, Continuation<? super List<AnswerAttemptEntity>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE questionId=? ORDER BY answerDisplayModel, attemptNo ASC", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnswerAttemptEntity>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.38
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<AnswerAttemptEntity> call() throws Exception {
                AnonymousClass38 anonymousClass38;
                Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                    try {
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                        int i = columnIndexOrThrow14;
                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                        while (cursorQuery.moveToNext()) {
                            long j = cursorQuery.getLong(columnIndexOrThrow);
                            String string = cursorQuery.getString(columnIndexOrThrow2);
                            String string2 = cursorQuery.getString(columnIndexOrThrow3);
                            String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                            int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                            int i3 = cursorQuery.getInt(columnIndexOrThrow6);
                            int i4 = cursorQuery.getInt(columnIndexOrThrow7);
                            String string4 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                            String string5 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                            String string6 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                            String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                            String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                            String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                            String string10 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                            int i5 = columnIndexOrThrow15;
                            int i6 = columnIndexOrThrow;
                            String string11 = cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5);
                            int i7 = columnIndexOrThrow16;
                            long j2 = cursorQuery.getLong(i7);
                            int i8 = columnIndexOrThrow17;
                            long j3 = cursorQuery.getLong(i8);
                            columnIndexOrThrow17 = i8;
                            columnIndexOrThrow18 = columnIndexOrThrow18;
                            String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                            int i9 = cursorQuery.getInt(columnIndexOrThrow19);
                            columnIndexOrThrow19 = columnIndexOrThrow19;
                            int i10 = columnIndexOrThrow20;
                            int i11 = cursorQuery.getInt(i10);
                            columnIndexOrThrow20 = i10;
                            columnIndexOrThrow21 = columnIndexOrThrow21;
                            String string13 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                            String string14 = cursorQuery.getString(columnIndexOrThrow22);
                            columnIndexOrThrow22 = columnIndexOrThrow22;
                            columnIndexOrThrow23 = columnIndexOrThrow23;
                            boolean z = cursorQuery.getInt(columnIndexOrThrow23) != 0;
                            String string15 = cursorQuery.getString(columnIndexOrThrow24);
                            columnIndexOrThrow24 = columnIndexOrThrow24;
                            int i12 = columnIndexOrThrow25;
                            String string16 = cursorQuery.getString(i12);
                            columnIndexOrThrow25 = i12;
                            int i13 = columnIndexOrThrow26;
                            columnIndexOrThrow26 = i13;
                            arrayList.add(new AnswerAttemptEntity(j, string, string2, string3, i2, i3, i4, string4, string5, string6, string7, string8, string9, string10, string11, j2, j3, string12, i9, i11, string13, string14, z, string15, string16, cursorQuery.getString(i13)));
                            columnIndexOrThrow = i6;
                            columnIndexOrThrow15 = i5;
                            columnIndexOrThrow16 = i7;
                            i = i;
                        }
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass38 = this;
                        cursorQuery.close();
                        roomSQLiteQueryAcquire.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass38 = this;
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
    public Object getAttempt(String str, int i, Continuation<? super AnswerAttemptEntity> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE questionId=? AND attemptNo=? LIMIT 1", 2);
        roomSQLiteQueryAcquire.bindString(1, str);
        roomSQLiteQueryAcquire.bindLong(2, i);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<AnswerAttemptEntity>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.28
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AnswerAttemptEntity call() throws Exception {
                AnswerAttemptEntity answerAttemptEntity;
                AnonymousClass28 anonymousClass28 = this;
                Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                    try {
                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                        if (cursorQuery.moveToFirst()) {
                            answerAttemptEntity = new AnswerAttemptEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10), cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12), cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13), cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14), cursorQuery.isNull(
                            /*  JADX ERROR: Method code generation error
                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01dd: CONSTRUCTOR (r4v6 'answerAttemptEntity' com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity) = 
                                  (wrap long:0x00d0: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r0v5 'columnIndexOrThrow' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:209))
                                  (wrap java.lang.String:0x00d4: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r5v1 'columnIndexOrThrow2' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:213))
                                  (wrap java.lang.String:0x00d8: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r6v1 'columnIndexOrThrow3' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:217))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00dc: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:221)) != false) ? (null java.lang.String) : (wrap ??:0x00e9: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:230)))
                                  (wrap int:0x00eb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r8v1 'columnIndexOrThrow5' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:236))
                                  (wrap int:0x00ef: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r9v1 'columnIndexOrThrow6' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:240))
                                  (wrap int:0x00f3: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r10v1 'columnIndexOrThrow7' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:244))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00f7: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:248)) != false) ? (null java.lang.String) : (wrap ??:0x0104: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:257)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0106: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:263)) != false) ? (null java.lang.String) : (wrap ??:0x0113: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:272)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0115: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:278)) != false) ? (null java.lang.String) : (wrap ??:0x0122: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:287)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0124: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:293)) != false) ? (null java.lang.String) : (wrap ??:0x0131: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:302)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0133: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:308)) != false) ? (null java.lang.String) : (wrap ??:0x0140: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:317)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0142: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:323)) != false) ? (null java.lang.String) : (wrap ??:0x014f: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:332)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0151: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:338)) != false) ? (null java.lang.String) : (wrap ??:0x0160: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:349)))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0164: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r16v0 int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:357)) != false) ? (null java.lang.String) : (wrap ??:0x0173: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v4 'columnIndexOrThrow15' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:368)))
                                  (wrap long:0x0177: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v6 'columnIndexOrThrow16' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:376))
                                  (wrap long:0x017d: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v8 'columnIndexOrThrow17' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:382))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0183: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:388)) != false) ? (null java.lang.String) : (wrap ??:0x0192: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:399)))
                                  (wrap int:0x0196: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v12 'columnIndexOrThrow19' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:407))
                                  (wrap int:0x019c: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v14 'columnIndexOrThrow20' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:413))
                                  (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x01a2: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:419)) != false) ? (null java.lang.String) : (wrap ??:0x01b1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:430)))
                                  (wrap java.lang.String:0x01b5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v18 'columnIndexOrThrow22' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:438))
                                  (wrap boolean:?: TERNARY null = ((wrap int:0x01bb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v20 'columnIndexOrThrow23' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:444)) != (0 int)) ? true : false)
                                  (wrap java.lang.String:0x01cb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v22 'columnIndexOrThrow24' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:460))
                                  (wrap java.lang.String:0x01d1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v24 'columnIndexOrThrow25' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:466))
                                  (wrap java.lang.String:0x01d5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v26 'columnIndexOrThrow26' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:470))
                                 A[Catch: all -> 0x01e1, MD:(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void (m), TRY_LEAVE] (LINE:478) call: com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity.<init>(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void type: CONSTRUCTOR in method: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.28.a():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 int
                                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                */
                            /*
                                Method dump skipped, instruction units count: 507
                                To view this dump change 'Code comments level' option to 'DEBUG'
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.AnonymousClass28.call():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity");
                        }
                    }, continuation);
                }

                @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                public Object getAttemptKeysByStatus(int i, Continuation<? super List<AttemptKey>> continuation) {
                    final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT questionId, answerId FROM answer_attempts WHERE status=? ORDER BY updatedAt DESC", 1);
                    roomSQLiteQueryAcquire.bindLong(1, i);
                    return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AttemptKey>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.31
                        @Override // java.util.concurrent.Callable
                        @NonNull
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public List<AttemptKey> call() throws Exception {
                            Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(new AttemptKey(cursorQuery.getString(0), cursorQuery.getString(1)));
                                }
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                return arrayList;
                            } catch (Throwable th) {
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                throw th;
                            }
                        }
                    }, continuation);
                }

                @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                public Object getAttemptKeysByStatusNotEqual(int i, Continuation<? super List<AttemptKey>> continuation) {
                    final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT questionId, answerId FROM answer_attempts WHERE status != ? ORDER BY updatedAt DESC", 1);
                    roomSQLiteQueryAcquire.bindLong(1, i);
                    return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AttemptKey>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.32
                        @Override // java.util.concurrent.Callable
                        @NonNull
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public List<AttemptKey> call() throws Exception {
                            Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(new AttemptKey(cursorQuery.getString(0), cursorQuery.getString(1)));
                                }
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                return arrayList;
                            } catch (Throwable th) {
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                throw th;
                            }
                        }
                    }, continuation);
                }

                @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                public Object getAttempts(String str, Continuation<? super List<AnswerAttemptEntity>> continuation) {
                    final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE questionId=? ORDER BY attemptNo ASC", 1);
                    roomSQLiteQueryAcquire.bindString(1, str);
                    return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnswerAttemptEntity>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.27
                        @Override // java.util.concurrent.Callable
                        @NonNull
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public List<AnswerAttemptEntity> call() throws Exception {
                            AnonymousClass27 anonymousClass27;
                            Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                            try {
                                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                try {
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                                    int i = columnIndexOrThrow14;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        long j = cursorQuery.getLong(columnIndexOrThrow);
                                        String string = cursorQuery.getString(columnIndexOrThrow2);
                                        String string2 = cursorQuery.getString(columnIndexOrThrow3);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                                        int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                                        int i3 = cursorQuery.getInt(columnIndexOrThrow6);
                                        int i4 = cursorQuery.getInt(columnIndexOrThrow7);
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                                        String string10 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                                        int i5 = columnIndexOrThrow15;
                                        int i6 = columnIndexOrThrow;
                                        String string11 = cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5);
                                        int i7 = columnIndexOrThrow16;
                                        long j2 = cursorQuery.getLong(i7);
                                        int i8 = columnIndexOrThrow17;
                                        long j3 = cursorQuery.getLong(i8);
                                        columnIndexOrThrow17 = i8;
                                        columnIndexOrThrow18 = columnIndexOrThrow18;
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        int i9 = cursorQuery.getInt(columnIndexOrThrow19);
                                        columnIndexOrThrow19 = columnIndexOrThrow19;
                                        int i10 = columnIndexOrThrow20;
                                        int i11 = cursorQuery.getInt(i10);
                                        columnIndexOrThrow20 = i10;
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        String string14 = cursorQuery.getString(columnIndexOrThrow22);
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        columnIndexOrThrow23 = columnIndexOrThrow23;
                                        boolean z = cursorQuery.getInt(columnIndexOrThrow23) != 0;
                                        String string15 = cursorQuery.getString(columnIndexOrThrow24);
                                        columnIndexOrThrow24 = columnIndexOrThrow24;
                                        int i12 = columnIndexOrThrow25;
                                        String string16 = cursorQuery.getString(i12);
                                        columnIndexOrThrow25 = i12;
                                        int i13 = columnIndexOrThrow26;
                                        columnIndexOrThrow26 = i13;
                                        arrayList.add(new AnswerAttemptEntity(j, string, string2, string3, i2, i3, i4, string4, string5, string6, string7, string8, string9, string10, string11, j2, j3, string12, i9, i11, string13, string14, z, string15, string16, cursorQuery.getString(i13)));
                                        columnIndexOrThrow = i6;
                                        columnIndexOrThrow15 = i5;
                                        columnIndexOrThrow16 = i7;
                                        i = i;
                                    }
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                    return arrayList;
                                } catch (Throwable th) {
                                    th = th;
                                    anonymousClass27 = this;
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                anonymousClass27 = this;
                            }
                        }
                    }, continuation);
                }

                @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                public Object getAttemptsByModel(String str, String str2, Continuation<? super List<AnswerAttemptEntity>> continuation) {
                    final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE questionId=? AND answerDisplayModel=? ORDER BY attemptNo ASC", 2);
                    roomSQLiteQueryAcquire.bindString(1, str);
                    roomSQLiteQueryAcquire.bindString(2, str2);
                    return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnswerAttemptEntity>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.36
                        @Override // java.util.concurrent.Callable
                        @NonNull
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public List<AnswerAttemptEntity> call() throws Exception {
                            AnonymousClass36 anonymousClass36;
                            Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                            try {
                                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                try {
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                                    int i = columnIndexOrThrow14;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        long j = cursorQuery.getLong(columnIndexOrThrow);
                                        String string = cursorQuery.getString(columnIndexOrThrow2);
                                        String string2 = cursorQuery.getString(columnIndexOrThrow3);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                                        int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                                        int i3 = cursorQuery.getInt(columnIndexOrThrow6);
                                        int i4 = cursorQuery.getInt(columnIndexOrThrow7);
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                                        String string10 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                                        int i5 = columnIndexOrThrow15;
                                        int i6 = columnIndexOrThrow;
                                        String string11 = cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5);
                                        int i7 = columnIndexOrThrow16;
                                        long j2 = cursorQuery.getLong(i7);
                                        int i8 = columnIndexOrThrow17;
                                        long j3 = cursorQuery.getLong(i8);
                                        columnIndexOrThrow17 = i8;
                                        columnIndexOrThrow18 = columnIndexOrThrow18;
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        int i9 = cursorQuery.getInt(columnIndexOrThrow19);
                                        columnIndexOrThrow19 = columnIndexOrThrow19;
                                        int i10 = columnIndexOrThrow20;
                                        int i11 = cursorQuery.getInt(i10);
                                        columnIndexOrThrow20 = i10;
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        String string14 = cursorQuery.getString(columnIndexOrThrow22);
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        columnIndexOrThrow23 = columnIndexOrThrow23;
                                        boolean z = cursorQuery.getInt(columnIndexOrThrow23) != 0;
                                        String string15 = cursorQuery.getString(columnIndexOrThrow24);
                                        columnIndexOrThrow24 = columnIndexOrThrow24;
                                        int i12 = columnIndexOrThrow25;
                                        String string16 = cursorQuery.getString(i12);
                                        columnIndexOrThrow25 = i12;
                                        int i13 = columnIndexOrThrow26;
                                        columnIndexOrThrow26 = i13;
                                        arrayList.add(new AnswerAttemptEntity(j, string, string2, string3, i2, i3, i4, string4, string5, string6, string7, string8, string9, string10, string11, j2, j3, string12, i9, i11, string13, string14, z, string15, string16, cursorQuery.getString(i13)));
                                        columnIndexOrThrow = i6;
                                        columnIndexOrThrow15 = i5;
                                        columnIndexOrThrow16 = i7;
                                        i = i;
                                    }
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                    return arrayList;
                                } catch (Throwable th) {
                                    th = th;
                                    anonymousClass36 = this;
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                anonymousClass36 = this;
                            }
                        }
                    }, continuation);
                }

                @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                public Object getByAnswerId(String str, Continuation<? super AnswerAttemptEntity> continuation) {
                    final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE answerId=?", 1);
                    roomSQLiteQueryAcquire.bindString(1, str);
                    return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<AnswerAttemptEntity>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.30
                        @Override // java.util.concurrent.Callable
                        @Nullable
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public AnswerAttemptEntity call() throws Exception {
                            AnswerAttemptEntity answerAttemptEntity;
                            AnonymousClass30 anonymousClass30 = this;
                            Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                            try {
                                int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                                int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                                int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                                int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                                int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                                int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                                int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                                int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                                int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                                int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                                int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                                int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                try {
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                                    if (cursorQuery.moveToFirst()) {
                                        answerAttemptEntity = new AnswerAttemptEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10), cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12), cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13), cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14), cursorQuery.isNull(
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01dd: CONSTRUCTOR (r4v6 'answerAttemptEntity' com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity) = 
                                              (wrap long:0x00d0: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r0v5 'columnIndexOrThrow' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:209))
                                              (wrap java.lang.String:0x00d4: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r5v1 'columnIndexOrThrow2' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:213))
                                              (wrap java.lang.String:0x00d8: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r6v1 'columnIndexOrThrow3' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:217))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00dc: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:221)) != false) ? (null java.lang.String) : (wrap ??:0x00e9: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:230)))
                                              (wrap int:0x00eb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r8v1 'columnIndexOrThrow5' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:236))
                                              (wrap int:0x00ef: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r9v1 'columnIndexOrThrow6' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:240))
                                              (wrap int:0x00f3: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r10v1 'columnIndexOrThrow7' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:244))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00f7: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:248)) != false) ? (null java.lang.String) : (wrap ??:0x0104: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:257)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0106: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:263)) != false) ? (null java.lang.String) : (wrap ??:0x0113: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:272)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0115: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:278)) != false) ? (null java.lang.String) : (wrap ??:0x0122: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:287)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0124: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:293)) != false) ? (null java.lang.String) : (wrap ??:0x0131: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:302)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0133: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:308)) != false) ? (null java.lang.String) : (wrap ??:0x0140: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:317)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0142: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:323)) != false) ? (null java.lang.String) : (wrap ??:0x014f: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:332)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0151: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:338)) != false) ? (null java.lang.String) : (wrap ??:0x0160: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:349)))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0164: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r16v0 int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:357)) != false) ? (null java.lang.String) : (wrap ??:0x0173: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v4 'columnIndexOrThrow15' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:368)))
                                              (wrap long:0x0177: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v6 'columnIndexOrThrow16' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:376))
                                              (wrap long:0x017d: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v8 'columnIndexOrThrow17' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:382))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0183: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:388)) != false) ? (null java.lang.String) : (wrap ??:0x0192: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:399)))
                                              (wrap int:0x0196: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v12 'columnIndexOrThrow19' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:407))
                                              (wrap int:0x019c: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v14 'columnIndexOrThrow20' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:413))
                                              (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x01a2: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:419)) != false) ? (null java.lang.String) : (wrap ??:0x01b1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:430)))
                                              (wrap java.lang.String:0x01b5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v18 'columnIndexOrThrow22' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:438))
                                              (wrap boolean:?: TERNARY null = ((wrap int:0x01bb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v20 'columnIndexOrThrow23' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:444)) != (0 int)) ? true : false)
                                              (wrap java.lang.String:0x01cb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v22 'columnIndexOrThrow24' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:460))
                                              (wrap java.lang.String:0x01d1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v24 'columnIndexOrThrow25' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:466))
                                              (wrap java.lang.String:0x01d5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v26 'columnIndexOrThrow26' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:470))
                                             A[Catch: all -> 0x01e1, MD:(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void (m), TRY_LEAVE] (LINE:478) call: com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity.<init>(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void type: CONSTRUCTOR in method: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.30.a():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 int
                                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 507
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.AnonymousClass30.call():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity");
                                    }
                                }, continuation);
                            }

                            @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                            public Object getHighlightAnnotationGeneratingAttemptKeys(Continuation<? super List<AttemptKey>> continuation) {
                                final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("\n        SELECT questionId, answerId\n        FROM answer_attempts\n        WHERE hasHighlightAnnotation = 1\n          AND visualAnnotationsStatus IN ('processing', 'generating')\n        ORDER BY updatedAt DESC\n        LIMIT 50\n        ", 0);
                                return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AttemptKey>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.35
                                    @Override // java.util.concurrent.Callable
                                    @NonNull
                                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public List<AttemptKey> call() throws Exception {
                                        Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                        try {
                                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                            while (cursorQuery.moveToNext()) {
                                                arrayList.add(new AttemptKey(cursorQuery.getString(0), cursorQuery.getString(1)));
                                            }
                                            cursorQuery.close();
                                            roomSQLiteQueryAcquire.release();
                                            return arrayList;
                                        } catch (Throwable th) {
                                            cursorQuery.close();
                                            roomSQLiteQueryAcquire.release();
                                            throw th;
                                        }
                                    }
                                }, continuation);
                            }

                            @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                            public Object getLatestAttemptByModel(String str, String str2, Continuation<? super AnswerAttemptEntity> continuation) {
                                final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE questionId=? AND answerDisplayModel=? ORDER BY attemptNo DESC LIMIT 1", 2);
                                roomSQLiteQueryAcquire.bindString(1, str);
                                roomSQLiteQueryAcquire.bindString(2, str2);
                                return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<AnswerAttemptEntity>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.37
                                    @Override // java.util.concurrent.Callable
                                    @Nullable
                                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                    public AnswerAttemptEntity call() throws Exception {
                                        AnswerAttemptEntity answerAttemptEntity;
                                        AnonymousClass37 anonymousClass37 = this;
                                        Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                        try {
                                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                            try {
                                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                                                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                                                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                                                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                                                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                                                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                                                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                                                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                                                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                                                if (cursorQuery.moveToFirst()) {
                                                    answerAttemptEntity = new AnswerAttemptEntity(cursorQuery.getLong(columnIndexOrThrow), cursorQuery.getString(columnIndexOrThrow2), cursorQuery.getString(columnIndexOrThrow3), cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), cursorQuery.getInt(columnIndexOrThrow6), cursorQuery.getInt(columnIndexOrThrow7), cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8), cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9), cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10), cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11), cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12), cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13), cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14), cursorQuery.isNull(
                                                    /*  JADX ERROR: Method code generation error
                                                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x01dd: CONSTRUCTOR (r4v6 'answerAttemptEntity' com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity) = 
                                                          (wrap long:0x00d0: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r0v5 'columnIndexOrThrow' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:209))
                                                          (wrap java.lang.String:0x00d4: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r5v1 'columnIndexOrThrow2' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:213))
                                                          (wrap java.lang.String:0x00d8: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r6v1 'columnIndexOrThrow3' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:217))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00dc: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:221)) != false) ? (null java.lang.String) : (wrap ??:0x00e9: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r7v1 'columnIndexOrThrow4' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:230)))
                                                          (wrap int:0x00eb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r8v1 'columnIndexOrThrow5' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:236))
                                                          (wrap int:0x00ef: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r9v1 'columnIndexOrThrow6' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:240))
                                                          (wrap int:0x00f3: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r10v1 'columnIndexOrThrow7' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:244))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x00f7: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:248)) != false) ? (null java.lang.String) : (wrap ??:0x0104: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r11v1 'columnIndexOrThrow8' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:257)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0106: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:263)) != false) ? (null java.lang.String) : (wrap ??:0x0113: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r12v1 'columnIndexOrThrow9' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:272)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0115: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:278)) != false) ? (null java.lang.String) : (wrap ??:0x0122: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r13v1 'columnIndexOrThrow10' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:287)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0124: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:293)) != false) ? (null java.lang.String) : (wrap ??:0x0131: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r14v1 'columnIndexOrThrow11' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:302)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0133: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:308)) != false) ? (null java.lang.String) : (wrap ??:0x0140: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r15v1 'columnIndexOrThrow12' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:317)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0142: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:323)) != false) ? (null java.lang.String) : (wrap ??:0x014f: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r3v2 'columnIndexOrThrow13' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:332)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0151: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:338)) != false) ? (null java.lang.String) : (wrap ??:0x0160: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:349)))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0164: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r16v0 int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:357)) != false) ? (null java.lang.String) : (wrap ??:0x0173: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v4 'columnIndexOrThrow15' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:368)))
                                                          (wrap long:0x0177: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v6 'columnIndexOrThrow16' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:376))
                                                          (wrap long:0x017d: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v8 'columnIndexOrThrow17' int) INTERFACE call: android.database.Cursor.getLong(int):long A[Catch: all -> 0x01e1, MD:(int):long (c), WRAPPED] (LINE:382))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x0183: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:388)) != false) ? (null java.lang.String) : (wrap ??:0x0192: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v10 'columnIndexOrThrow18' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:399)))
                                                          (wrap int:0x0196: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v12 'columnIndexOrThrow19' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:407))
                                                          (wrap int:0x019c: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v14 'columnIndexOrThrow20' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:413))
                                                          (wrap java.lang.String:?: TERNARY null = ((wrap boolean:0x01a2: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x01e1, MD:(int):boolean (c), WRAPPED] (LINE:419)) != false) ? (null java.lang.String) : (wrap ??:0x01b1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v16 'columnIndexOrThrow21' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:430)))
                                                          (wrap java.lang.String:0x01b5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v18 'columnIndexOrThrow22' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:438))
                                                          (wrap boolean:?: TERNARY null = ((wrap int:0x01bb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v20 'columnIndexOrThrow23' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x01e1, MD:(int):int (c), WRAPPED] (LINE:444)) != (0 int)) ? true : false)
                                                          (wrap java.lang.String:0x01cb: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v22 'columnIndexOrThrow24' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:460))
                                                          (wrap java.lang.String:0x01d1: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v24 'columnIndexOrThrow25' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:466))
                                                          (wrap java.lang.String:0x01d5: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r1v26 'columnIndexOrThrow26' int) INTERFACE call: android.database.Cursor.getString(int):java.lang.String A[Catch: all -> 0x01e1, MD:(int):java.lang.String (c), WRAPPED] (LINE:470))
                                                         A[Catch: all -> 0x01e1, MD:(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void (m), TRY_LEAVE] (LINE:478) call: com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity.<init>(long, java.lang.String, java.lang.String, java.lang.String, int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, long, java.lang.String, int, int, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String):void type: CONSTRUCTOR in method: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.37.a():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 int
                                                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                                        */
                                                    /*
                                                        Method dump skipped, instruction units count: 507
                                                        To view this dump change 'Code comments level' option to 'DEBUG'
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.AnonymousClass37.call():com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity");
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object getQuestionMediaGeneratingAttemptKeys(Continuation<? super List<AttemptKey>> continuation) {
                                            final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("\n        SELECT a.questionId, a.answerId\n        FROM answer_attempts a\n        INNER JOIN SolvedProblem s ON s.question_id = a.questionId\n        WHERE (s.html_video_status = 'generating' OR s.html_image_status = 'generating')\n          AND a.attemptNo = (\n              SELECT MAX(a2.attemptNo)\n              FROM answer_attempts a2\n              WHERE a2.questionId = a.questionId\n          )\n        ORDER BY a.updatedAt DESC\n        LIMIT 50\n        ", 0);
                                            return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AttemptKey>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.34
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public List<AttemptKey> call() throws Exception {
                                                    Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                                    try {
                                                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                                        while (cursorQuery.moveToNext()) {
                                                            arrayList.add(new AttemptKey(cursorQuery.getString(0), cursorQuery.getString(1)));
                                                        }
                                                        cursorQuery.close();
                                                        roomSQLiteQueryAcquire.release();
                                                        return arrayList;
                                                    } catch (Throwable th) {
                                                        cursorQuery.close();
                                                        roomSQLiteQueryAcquire.release();
                                                        throw th;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object getSuccessAttemptsWithChemistryPic(Continuation<? super List<AnswerAttemptEntity>> continuation) {
                                            final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM answer_attempts WHERE status = 0 AND streamContent LIKE '%answer_chemistry_pic%' ORDER BY updatedAt DESC LIMIT 50", 0);
                                            return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AnswerAttemptEntity>>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.33
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public List<AnswerAttemptEntity> call() throws Exception {
                                                    AnonymousClass33 anonymousClass33;
                                                    Cursor cursorQuery = DBUtil.query(AnswerAttemptDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                                    try {
                                                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                                                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
                                                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerId");
                                                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "fromAnswerId");
                                                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "attemptNo");
                                                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "renderType");
                                                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "streamContent");
                                                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.THINKING);
                                                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "selectedTags");
                                                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "userInput");
                                                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrls");
                                                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                                        try {
                                                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerDisplayModel");
                                                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "createdAt");
                                                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "updatedAt");
                                                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "extra");
                                                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "schemaVersion");
                                                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isLegacyData");
                                                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solve_language");
                                                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayModules");
                                                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasHighlightAnnotation");
                                                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotationsStatus");
                                                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "visualAnnotations");
                                                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answerJsonWithReferences");
                                                            int i = columnIndexOrThrow14;
                                                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                                            while (cursorQuery.moveToNext()) {
                                                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                                                String string = cursorQuery.getString(columnIndexOrThrow2);
                                                                String string2 = cursorQuery.getString(columnIndexOrThrow3);
                                                                String string3 = cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4);
                                                                int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                                                                int i3 = cursorQuery.getInt(columnIndexOrThrow6);
                                                                int i4 = cursorQuery.getInt(columnIndexOrThrow7);
                                                                String string4 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                                                String string5 = cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9);
                                                                String string6 = cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10);
                                                                String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                                                String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                                                String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                                                                String string10 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                                                                int i5 = columnIndexOrThrow15;
                                                                int i6 = columnIndexOrThrow;
                                                                String string11 = cursorQuery.isNull(i5) ? null : cursorQuery.getString(i5);
                                                                int i7 = columnIndexOrThrow16;
                                                                long j2 = cursorQuery.getLong(i7);
                                                                int i8 = columnIndexOrThrow17;
                                                                long j3 = cursorQuery.getLong(i8);
                                                                columnIndexOrThrow17 = i8;
                                                                columnIndexOrThrow18 = columnIndexOrThrow18;
                                                                String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                                                int i9 = cursorQuery.getInt(columnIndexOrThrow19);
                                                                columnIndexOrThrow19 = columnIndexOrThrow19;
                                                                int i10 = columnIndexOrThrow20;
                                                                int i11 = cursorQuery.getInt(i10);
                                                                columnIndexOrThrow20 = i10;
                                                                columnIndexOrThrow21 = columnIndexOrThrow21;
                                                                String string13 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                                                String string14 = cursorQuery.getString(columnIndexOrThrow22);
                                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                columnIndexOrThrow23 = columnIndexOrThrow23;
                                                                boolean z = cursorQuery.getInt(columnIndexOrThrow23) != 0;
                                                                String string15 = cursorQuery.getString(columnIndexOrThrow24);
                                                                columnIndexOrThrow24 = columnIndexOrThrow24;
                                                                int i12 = columnIndexOrThrow25;
                                                                String string16 = cursorQuery.getString(i12);
                                                                columnIndexOrThrow25 = i12;
                                                                int i13 = columnIndexOrThrow26;
                                                                columnIndexOrThrow26 = i13;
                                                                arrayList.add(new AnswerAttemptEntity(j, string, string2, string3, i2, i3, i4, string4, string5, string6, string7, string8, string9, string10, string11, j2, j3, string12, i9, i11, string13, string14, z, string15, string16, cursorQuery.getString(i13)));
                                                                columnIndexOrThrow = i6;
                                                                columnIndexOrThrow15 = i5;
                                                                columnIndexOrThrow16 = i7;
                                                                i = i;
                                                            }
                                                            cursorQuery.close();
                                                            roomSQLiteQueryAcquire.release();
                                                            return arrayList;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            anonymousClass33 = this;
                                                            cursorQuery.close();
                                                            roomSQLiteQueryAcquire.release();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        anonymousClass33 = this;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object insertAttempt(final AnswerAttemptEntity answerAttemptEntity, Continuation<? super Long> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Long>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.14
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Long call() throws Exception {
                                                    AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                    try {
                                                        Long lValueOf = Long.valueOf(AnswerAttemptDao_Impl.this.b.insertAndReturnId(answerAttemptEntity));
                                                        AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                        return lValueOf;
                                                    } finally {
                                                        AnswerAttemptDao_Impl.this.a.endTransaction();
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object setAttemptFeedback(final String str, final int i, final int i2, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.22
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.j.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i2);
                                                    supportSQLiteStatementAcquire.bindLong(2, j);
                                                    supportSQLiteStatementAcquire.bindString(3, str);
                                                    supportSQLiteStatementAcquire.bindLong(4, i);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.j.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.j.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object setLatestAttemptFeedback(final String str, final int i, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.23
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.k.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i);
                                                    supportSQLiteStatementAcquire.bindLong(2, j);
                                                    supportSQLiteStatementAcquire.bindString(3, str);
                                                    supportSQLiteStatementAcquire.bindString(4, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.k.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.k.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object update(final AnswerAttemptEntity answerAttemptEntity, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.15
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                    try {
                                                        AnswerAttemptDao_Impl.this.c.handle(answerAttemptEntity);
                                                        AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                        return Unit.INSTANCE;
                                                    } finally {
                                                        AnswerAttemptDao_Impl.this.a.endTransaction();
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateDisplayModulesForAnswerId(final String str, final String str2, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.19
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.g.acquire();
                                                    supportSQLiteStatementAcquire.bindString(1, str2);
                                                    supportSQLiteStatementAcquire.bindLong(2, j);
                                                    supportSQLiteStatementAcquire.bindString(3, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.g.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.g.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateHighlightAnnotationForAnswerId(final String str, final boolean z, final String str2, final String str3, final String str4, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.20
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.h.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
                                                    supportSQLiteStatementAcquire.bindString(2, str2);
                                                    supportSQLiteStatementAcquire.bindString(3, str3);
                                                    supportSQLiteStatementAcquire.bindString(4, str4);
                                                    supportSQLiteStatementAcquire.bindLong(5, j);
                                                    supportSQLiteStatementAcquire.bindString(6, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.h.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.h.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateQuestionTypeForAnswerId(final String str, final int i, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.16
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.d.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i);
                                                    supportSQLiteStatementAcquire.bindString(2, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.d.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.d.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateStatusForAnswerId(final String str, final int i, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.21
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.i.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i);
                                                    supportSQLiteStatementAcquire.bindLong(2, j);
                                                    supportSQLiteStatementAcquire.bindString(3, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.i.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.i.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateStream(final long j, final int i, final String str, final long j2, final int i2, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.17
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.e.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i);
                                                    String str2 = str;
                                                    if (str2 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(2);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(2, str2);
                                                    }
                                                    supportSQLiteStatementAcquire.bindLong(3, j2);
                                                    supportSQLiteStatementAcquire.bindLong(4, i2);
                                                    supportSQLiteStatementAcquire.bindLong(5, j);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.e.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.e.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateStreamForAnswerId(final String str, final int i, final String str2, final long j, final int i2, final String str3, final String str4, final String str5, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.18
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.f.acquire();
                                                    supportSQLiteStatementAcquire.bindLong(1, i);
                                                    String str6 = str2;
                                                    if (str6 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(2);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(2, str6);
                                                    }
                                                    supportSQLiteStatementAcquire.bindLong(3, j);
                                                    supportSQLiteStatementAcquire.bindLong(4, i2);
                                                    String str7 = str3;
                                                    if (str7 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(5);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(5, str7);
                                                    }
                                                    String str8 = str4;
                                                    if (str8 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(6);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(6, str8);
                                                    }
                                                    supportSQLiteStatementAcquire.bindString(7, str5);
                                                    supportSQLiteStatementAcquire.bindString(8, str);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }

                                        @Override // com.mathsolvenow.panda.data.dao.AnswerAttemptDao
                                        public Object updateUserInputs(final String str, final String str2, final String str3, final String str4, final String str5, final long j, Continuation<? super Unit> continuation) {
                                            return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl.24
                                                @Override // java.util.concurrent.Callable
                                                @NonNull
                                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                                public Unit call() throws Exception {
                                                    SupportSQLiteStatement supportSQLiteStatementAcquire = AnswerAttemptDao_Impl.this.l.acquire();
                                                    String str6 = str3;
                                                    if (str6 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(1);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(1, str6);
                                                    }
                                                    String str7 = str4;
                                                    if (str7 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(2);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(2, str7);
                                                    }
                                                    String str8 = str5;
                                                    if (str8 == null) {
                                                        supportSQLiteStatementAcquire.bindNull(3);
                                                    } else {
                                                        supportSQLiteStatementAcquire.bindString(3, str8);
                                                    }
                                                    supportSQLiteStatementAcquire.bindLong(4, j);
                                                    supportSQLiteStatementAcquire.bindString(5, str);
                                                    supportSQLiteStatementAcquire.bindString(6, str2);
                                                    try {
                                                        AnswerAttemptDao_Impl.this.a.beginTransaction();
                                                        try {
                                                            supportSQLiteStatementAcquire.executeUpdateDelete();
                                                            AnswerAttemptDao_Impl.this.a.setTransactionSuccessful();
                                                            Unit unit = Unit.INSTANCE;
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            AnswerAttemptDao_Impl.this.l.release(supportSQLiteStatementAcquire);
                                                            return unit;
                                                        } catch (Throwable th) {
                                                            AnswerAttemptDao_Impl.this.a.endTransaction();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        AnswerAttemptDao_Impl.this.l.release(supportSQLiteStatementAcquire);
                                                        throw th2;
                                                    }
                                                }
                                            }, continuation);
                                        }
                                    }
