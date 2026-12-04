package com.mathsolvenow.panda.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class AiTutorDao_Impl implements AiTutorDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<AiTutor> b;

    public AiTutorDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<AiTutor>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull AiTutor aiTutor) {
                supportSQLiteStatement.bindLong(1, aiTutor.getMessageType());
                supportSQLiteStatement.bindLong(2, aiTutor.getAskTime());
                supportSQLiteStatement.bindLong(3, aiTutor.getRequestStatus());
                supportSQLiteStatement.bindLong(4, aiTutor.getNativeStatus());
                supportSQLiteStatement.bindString(5, aiTutor.getTitle());
                supportSQLiteStatement.bindString(6, aiTutor.getDialogueText());
                supportSQLiteStatement.bindString(7, aiTutor.getAnswer());
                supportSQLiteStatement.bindString(8, aiTutor.getEmoji());
                supportSQLiteStatement.bindLong(9, aiTutor.getResponseTime());
                supportSQLiteStatement.bindLong(10, aiTutor.getRequestTime());
            }

            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `AiTutor` (`messageType`,`askTime`,`requestStatus`,`nativeStatus`,`title`,`dialogueText`,`answer`,`emoji`,`responseTime`,`requestTime`) VALUES (?,?,?,?,?,?,?,?,?,?)";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.mathsolvenow.panda.data.dao.AiTutorDao
    public Object findAiTutor(long j, int i, Continuation<? super AiTutor> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AiTutor WHERE messageType = ? and askTime=?", 2);
        roomSQLiteQueryAcquire.bindLong(1, i);
        roomSQLiteQueryAcquire.bindLong(2, j);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<AiTutor>() { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.5
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AiTutor call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AiTutorDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    return cursorQuery.moveToFirst() ? new AiTutor(cursorQuery.getInt(CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageType")), cursorQuery.getLong(CursorUtil.getColumnIndexOrThrow(cursorQuery, "askTime")), cursorQuery.getInt(CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestStatus")), cursorQuery.getInt(CursorUtil.getColumnIndexOrThrow(cursorQuery, "nativeStatus")), cursorQuery.getString(CursorUtil.getColumnIndexOrThrow(cursorQuery, CampaignEx.JSON_KEY_TITLE)), cursorQuery.getString(CursorUtil.getColumnIndexOrThrow(cursorQuery, "dialogueText")), cursorQuery.getString(CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer")), cursorQuery.getString(CursorUtil.getColumnIndexOrThrow(cursorQuery, "emoji")), cursorQuery.getLong(CursorUtil.getColumnIndexOrThrow(cursorQuery, "responseTime")), cursorQuery.getLong(CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestTime"))) : null;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AiTutorDao
    public Object findPendingAnswers(Continuation<? super List<AiTutor>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AiTutor WHERE messageType = 2 and nativeStatus=0", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AiTutor>>() { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.6
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<AiTutor> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AiTutorDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageType");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "askTime");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestStatus");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nativeStatus");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, CampaignEx.JSON_KEY_TITLE);
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dialogueText");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "emoji");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "responseTime");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestTime");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new AiTutor(cursorQuery.getInt(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getString(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getString(columnIndexOrThrow8), cursorQuery.getLong(columnIndexOrThrow9), cursorQuery.getLong(columnIndexOrThrow10)));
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

    @Override // com.mathsolvenow.panda.data.dao.AiTutorDao
    public Object getAllAiTutors(Continuation<? super List<AiTutor>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AiTutor ORDER BY askTime", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<AiTutor>>() { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.3
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<AiTutor> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AiTutorDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageType");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "askTime");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestStatus");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nativeStatus");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, CampaignEx.JSON_KEY_TITLE);
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dialogueText");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "emoji");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "responseTime");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestTime");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new AiTutor(cursorQuery.getInt(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getString(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getString(columnIndexOrThrow8), cursorQuery.getLong(columnIndexOrThrow9), cursorQuery.getLong(columnIndexOrThrow10)));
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

    @Override // com.mathsolvenow.panda.data.dao.AiTutorDao
    public Object insert(final AiTutor aiTutor, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.2
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                AiTutorDao_Impl.this.a.beginTransaction();
                try {
                    AiTutorDao_Impl.this.b.insert(aiTutor);
                    AiTutorDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    AiTutorDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.AiTutorDao
    public LiveData<List<AiTutor>> observeData() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM AiTutor order by askTime", 0);
        return this.a.getInvalidationTracker().createLiveData(new String[]{"AiTutor"}, false, new Callable<List<AiTutor>>() { // from class: com.mathsolvenow.panda.data.dao.AiTutorDao_Impl.4
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<AiTutor> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(AiTutorDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "messageType");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "askTime");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestStatus");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nativeStatus");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, CampaignEx.JSON_KEY_TITLE);
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "dialogueText");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "emoji");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "responseTime");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "requestTime");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        arrayList.add(new AiTutor(cursorQuery.getInt(columnIndexOrThrow), cursorQuery.getLong(columnIndexOrThrow2), cursorQuery.getInt(columnIndexOrThrow3), cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getString(columnIndexOrThrow5), cursorQuery.getString(columnIndexOrThrow6), cursorQuery.getString(columnIndexOrThrow7), cursorQuery.getString(columnIndexOrThrow8), cursorQuery.getLong(columnIndexOrThrow9), cursorQuery.getLong(columnIndexOrThrow10)));
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }

            public void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }
}
