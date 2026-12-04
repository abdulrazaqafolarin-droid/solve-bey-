package com.mathsolvenow.panda.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.LongSparseArray;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mathsolvenow.libbaseimpl.util.Converters;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithConversations;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class SolvedProblemDao_Impl implements SolvedProblemDao {
    public final RoomDatabase a;
    public final EntityInsertionAdapter<SolvedProblem> b;
    public final Converters c = new Converters();
    public final EntityDeletionOrUpdateAdapter<SolvedProblem> d;
    public final EntityDeletionOrUpdateAdapter<SolvedProblem> e;
    public final SharedSQLiteStatement f;
    public final SharedSQLiteStatement g;
    public final SharedSQLiteStatement h;
    public final SharedSQLiteStatement i;
    public final SharedSQLiteStatement j;
    public final SharedSQLiteStatement k;

    public SolvedProblemDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
        this.b = new EntityInsertionAdapter<SolvedProblem>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull SolvedProblem solvedProblem) {
                supportSQLiteStatement.bindString(1, solvedProblem.getQuestionId());
                if (solvedProblem.getSubject() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, solvedProblem.getSubject());
                }
                if (solvedProblem.getImagePath() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, solvedProblem.getImagePath());
                }
                if (solvedProblem.getTimestamp() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindLong(4, solvedProblem.getTimestamp().longValue());
                }
                if (solvedProblem.getSolvelyTime() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, solvedProblem.getSolvelyTime());
                }
                if (solvedProblem.getRequestId() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, solvedProblem.getRequestId());
                }
                String strListToString = SolvedProblemDao_Impl.this.c.listToString(solvedProblem.getAnswer_temp());
                if (strListToString == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, strListToString);
                }
                if (solvedProblem.getQuestionText() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, solvedProblem.getQuestionText());
                }
                if (solvedProblem.getStatus() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindLong(9, solvedProblem.getStatus().intValue());
                }
                Integer numValueOf = solvedProblem.getUnread() == null ? null : Integer.valueOf(solvedProblem.getUnread().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, numValueOf.intValue());
                }
                if (solvedProblem.getQuestionTag() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, solvedProblem.getQuestionTag());
                }
                if (solvedProblem.getGraphDesc() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, solvedProblem.getGraphDesc());
                }
                if (solvedProblem.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, solvedProblem.getFeedback());
                }
                Integer numValueOf2 = solvedProblem.isStream() == null ? null : Integer.valueOf(solvedProblem.isStream().booleanValue() ? 1 : 0);
                if (numValueOf2 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindLong(14, numValueOf2.intValue());
                }
                if (solvedProblem.getPictureKey() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, solvedProblem.getPictureKey());
                }
                if (solvedProblem.getStreamContent() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, solvedProblem.getStreamContent());
                }
                if (solvedProblem.getQuestionType() == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindLong(17, solvedProblem.getQuestionType().intValue());
                }
                if (solvedProblem.getQuestionCategory() == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, solvedProblem.getQuestionCategory());
                }
                if (solvedProblem.getRealSubject() == null) {
                    supportSQLiteStatement.bindNull(19);
                } else {
                    supportSQLiteStatement.bindString(19, solvedProblem.getRealSubject());
                }
                String strListToString2 = SolvedProblemDao_Impl.this.c.listToString(solvedProblem.getSubType());
                if (strListToString2 == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindString(20, strListToString2);
                }
                if (solvedProblem.getLanguage() == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindString(21, solvedProblem.getLanguage());
                }
                Integer numValueOf3 = solvedProblem.isImageSolve() == null ? null : Integer.valueOf(solvedProblem.isImageSolve().booleanValue() ? 1 : 0);
                if (numValueOf3 == null) {
                    supportSQLiteStatement.bindNull(22);
                } else {
                    supportSQLiteStatement.bindLong(22, numValueOf3.intValue());
                }
                if (solvedProblem.getApiVersion() == null) {
                    supportSQLiteStatement.bindNull(23);
                } else {
                    supportSQLiteStatement.bindString(23, solvedProblem.getApiVersion());
                }
                Integer numValueOf4 = solvedProblem.isGraph() == null ? null : Integer.valueOf(solvedProblem.isGraph().booleanValue() ? 1 : 0);
                if (numValueOf4 == null) {
                    supportSQLiteStatement.bindNull(24);
                } else {
                    supportSQLiteStatement.bindLong(24, numValueOf4.intValue());
                }
                Integer numValueOf5 = solvedProblem.isCodeGraph() != null ? Integer.valueOf(solvedProblem.isCodeGraph().booleanValue() ? 1 : 0) : null;
                if (numValueOf5 == null) {
                    supportSQLiteStatement.bindNull(25);
                } else {
                    supportSQLiteStatement.bindLong(25, numValueOf5.intValue());
                }
                if (solvedProblem.getAutoRotateDegrees() == null) {
                    supportSQLiteStatement.bindNull(26);
                } else {
                    supportSQLiteStatement.bindLong(26, solvedProblem.getAutoRotateDegrees().intValue());
                }
                if (solvedProblem.getMultiPhotoImageUrls() == null) {
                    supportSQLiteStatement.bindNull(27);
                } else {
                    supportSQLiteStatement.bindString(27, solvedProblem.getMultiPhotoImageUrls());
                }
                if (solvedProblem.getMultiPhotoLocalPaths() == null) {
                    supportSQLiteStatement.bindNull(28);
                } else {
                    supportSQLiteStatement.bindString(28, solvedProblem.getMultiPhotoLocalPaths());
                }
                if (solvedProblem.getMultiPhotoCount() == null) {
                    supportSQLiteStatement.bindNull(29);
                } else {
                    supportSQLiteStatement.bindLong(29, solvedProblem.getMultiPhotoCount().intValue());
                }
                supportSQLiteStatement.bindString(30, solvedProblem.getQuestionRenderProtocol());
                supportSQLiteStatement.bindString(31, solvedProblem.getHtmlVideoStatus());
                supportSQLiteStatement.bindString(32, solvedProblem.getHtmlVideoUrl());
                supportSQLiteStatement.bindString(33, solvedProblem.getHtmlVideoCoverUrl());
                supportSQLiteStatement.bindString(34, solvedProblem.getHtmlImageStatus());
                supportSQLiteStatement.bindString(35, solvedProblem.getHtmlImages());
            }

            @NonNull
            public String createQuery() {
                return "INSERT OR REPLACE INTO `SolvedProblem` (`question_id`,`subject`,`image_path`,`timestamp`,`solvelyTime`,`request_id`,`answer`,`question_text`,`status`,`unread`,`question_tag`,`graph_desc`,`feedback`,`isStream`,`picture_key`,`stream_content`,`questionType`,`questionCategory`,`realSubject`,`subType`,`language`,`isImageSolve`,`api_version`,`is_graph`,`is_code_graph`,`auto_rotate_degrees`,`multi_photo_image_urls`,`multi_photo_local_paths`,`multi_photo_count`,`question_render_protocol`,`html_video_status`,`html_video_url`,`html_video_cover_url`,`html_image_status`,`html_images`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.d = new EntityDeletionOrUpdateAdapter<SolvedProblem>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull SolvedProblem solvedProblem) {
                supportSQLiteStatement.bindString(1, solvedProblem.getQuestionId());
            }

            @NonNull
            public String createQuery() {
                return "DELETE FROM `SolvedProblem` WHERE `question_id` = ?";
            }
        };
        this.e = new EntityDeletionOrUpdateAdapter<SolvedProblem>(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.3
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(@NonNull SupportSQLiteStatement supportSQLiteStatement, @NonNull SolvedProblem solvedProblem) {
                supportSQLiteStatement.bindString(1, solvedProblem.getQuestionId());
                if (solvedProblem.getSubject() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, solvedProblem.getSubject());
                }
                if (solvedProblem.getImagePath() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, solvedProblem.getImagePath());
                }
                if (solvedProblem.getTimestamp() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindLong(4, solvedProblem.getTimestamp().longValue());
                }
                if (solvedProblem.getSolvelyTime() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, solvedProblem.getSolvelyTime());
                }
                if (solvedProblem.getRequestId() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, solvedProblem.getRequestId());
                }
                String strListToString = SolvedProblemDao_Impl.this.c.listToString(solvedProblem.getAnswer_temp());
                if (strListToString == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, strListToString);
                }
                if (solvedProblem.getQuestionText() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, solvedProblem.getQuestionText());
                }
                if (solvedProblem.getStatus() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindLong(9, solvedProblem.getStatus().intValue());
                }
                Integer numValueOf = solvedProblem.getUnread() == null ? null : Integer.valueOf(solvedProblem.getUnread().booleanValue() ? 1 : 0);
                if (numValueOf == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindLong(10, numValueOf.intValue());
                }
                if (solvedProblem.getQuestionTag() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, solvedProblem.getQuestionTag());
                }
                if (solvedProblem.getGraphDesc() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, solvedProblem.getGraphDesc());
                }
                if (solvedProblem.getFeedback() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, solvedProblem.getFeedback());
                }
                Integer numValueOf2 = solvedProblem.isStream() == null ? null : Integer.valueOf(solvedProblem.isStream().booleanValue() ? 1 : 0);
                if (numValueOf2 == null) {
                    supportSQLiteStatement.bindNull(14);
                } else {
                    supportSQLiteStatement.bindLong(14, numValueOf2.intValue());
                }
                if (solvedProblem.getPictureKey() == null) {
                    supportSQLiteStatement.bindNull(15);
                } else {
                    supportSQLiteStatement.bindString(15, solvedProblem.getPictureKey());
                }
                if (solvedProblem.getStreamContent() == null) {
                    supportSQLiteStatement.bindNull(16);
                } else {
                    supportSQLiteStatement.bindString(16, solvedProblem.getStreamContent());
                }
                if (solvedProblem.getQuestionType() == null) {
                    supportSQLiteStatement.bindNull(17);
                } else {
                    supportSQLiteStatement.bindLong(17, solvedProblem.getQuestionType().intValue());
                }
                if (solvedProblem.getQuestionCategory() == null) {
                    supportSQLiteStatement.bindNull(18);
                } else {
                    supportSQLiteStatement.bindString(18, solvedProblem.getQuestionCategory());
                }
                if (solvedProblem.getRealSubject() == null) {
                    supportSQLiteStatement.bindNull(19);
                } else {
                    supportSQLiteStatement.bindString(19, solvedProblem.getRealSubject());
                }
                String strListToString2 = SolvedProblemDao_Impl.this.c.listToString(solvedProblem.getSubType());
                if (strListToString2 == null) {
                    supportSQLiteStatement.bindNull(20);
                } else {
                    supportSQLiteStatement.bindString(20, strListToString2);
                }
                if (solvedProblem.getLanguage() == null) {
                    supportSQLiteStatement.bindNull(21);
                } else {
                    supportSQLiteStatement.bindString(21, solvedProblem.getLanguage());
                }
                Integer numValueOf3 = solvedProblem.isImageSolve() == null ? null : Integer.valueOf(solvedProblem.isImageSolve().booleanValue() ? 1 : 0);
                if (numValueOf3 == null) {
                    supportSQLiteStatement.bindNull(22);
                } else {
                    supportSQLiteStatement.bindLong(22, numValueOf3.intValue());
                }
                if (solvedProblem.getApiVersion() == null) {
                    supportSQLiteStatement.bindNull(23);
                } else {
                    supportSQLiteStatement.bindString(23, solvedProblem.getApiVersion());
                }
                Integer numValueOf4 = solvedProblem.isGraph() == null ? null : Integer.valueOf(solvedProblem.isGraph().booleanValue() ? 1 : 0);
                if (numValueOf4 == null) {
                    supportSQLiteStatement.bindNull(24);
                } else {
                    supportSQLiteStatement.bindLong(24, numValueOf4.intValue());
                }
                Integer numValueOf5 = solvedProblem.isCodeGraph() != null ? Integer.valueOf(solvedProblem.isCodeGraph().booleanValue() ? 1 : 0) : null;
                if (numValueOf5 == null) {
                    supportSQLiteStatement.bindNull(25);
                } else {
                    supportSQLiteStatement.bindLong(25, numValueOf5.intValue());
                }
                if (solvedProblem.getAutoRotateDegrees() == null) {
                    supportSQLiteStatement.bindNull(26);
                } else {
                    supportSQLiteStatement.bindLong(26, solvedProblem.getAutoRotateDegrees().intValue());
                }
                if (solvedProblem.getMultiPhotoImageUrls() == null) {
                    supportSQLiteStatement.bindNull(27);
                } else {
                    supportSQLiteStatement.bindString(27, solvedProblem.getMultiPhotoImageUrls());
                }
                if (solvedProblem.getMultiPhotoLocalPaths() == null) {
                    supportSQLiteStatement.bindNull(28);
                } else {
                    supportSQLiteStatement.bindString(28, solvedProblem.getMultiPhotoLocalPaths());
                }
                if (solvedProblem.getMultiPhotoCount() == null) {
                    supportSQLiteStatement.bindNull(29);
                } else {
                    supportSQLiteStatement.bindLong(29, solvedProblem.getMultiPhotoCount().intValue());
                }
                supportSQLiteStatement.bindString(30, solvedProblem.getQuestionRenderProtocol());
                supportSQLiteStatement.bindString(31, solvedProblem.getHtmlVideoStatus());
                supportSQLiteStatement.bindString(32, solvedProblem.getHtmlVideoUrl());
                supportSQLiteStatement.bindString(33, solvedProblem.getHtmlVideoCoverUrl());
                supportSQLiteStatement.bindString(34, solvedProblem.getHtmlImageStatus());
                supportSQLiteStatement.bindString(35, solvedProblem.getHtmlImages());
                supportSQLiteStatement.bindString(36, solvedProblem.getQuestionId());
            }

            @NonNull
            public String createQuery() {
                return "UPDATE OR ABORT `SolvedProblem` SET `question_id` = ?,`subject` = ?,`image_path` = ?,`timestamp` = ?,`solvelyTime` = ?,`request_id` = ?,`answer` = ?,`question_text` = ?,`status` = ?,`unread` = ?,`question_tag` = ?,`graph_desc` = ?,`feedback` = ?,`isStream` = ?,`picture_key` = ?,`stream_content` = ?,`questionType` = ?,`questionCategory` = ?,`realSubject` = ?,`subType` = ?,`language` = ?,`isImageSolve` = ?,`api_version` = ?,`is_graph` = ?,`is_code_graph` = ?,`auto_rotate_degrees` = ?,`multi_photo_image_urls` = ?,`multi_photo_local_paths` = ?,`multi_photo_count` = ?,`question_render_protocol` = ?,`html_video_status` = ?,`html_video_url` = ?,`html_video_cover_url` = ?,`html_image_status` = ?,`html_images` = ? WHERE `question_id` = ?";
            }
        };
        this.f = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.4
            @NonNull
            public String createQuery() {
                return "UPDATE SolvedProblem SET unread=? WHERE question_id=?";
            }
        };
        this.g = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.5
            @NonNull
            public String createQuery() {
                return "UPDATE SolvedProblem SET unread = 0 WHERE question_id=?";
            }
        };
        this.h = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.6
            @NonNull
            public String createQuery() {
                return "UPDATE SolvedProblem SET feedback = ? WHERE question_id=?";
            }
        };
        this.i = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.7
            @NonNull
            public String createQuery() {
                return "UPDATE SolvedProblem SET stream_content = ? WHERE question_id=?";
            }
        };
        this.j = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.8
            @NonNull
            public String createQuery() {
                return "\n        UPDATE SolvedProblem\n        SET html_video_status=?,\n            html_video_url=?,\n            html_video_cover_url=?,\n            html_image_status=?,\n            html_images=?\n        WHERE question_id=?\n        ";
            }
        };
        this.k = new SharedSQLiteStatement(roomDatabase) { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.9
            @NonNull
            public String createQuery() {
                return "UPDATE SolvedProblem SET question_render_protocol=? WHERE question_id=?";
            }
        };
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
    public Object delete(final SolvedProblem solvedProblem, Continuation<? super Unit> continuation) {
        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.11
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unit call() throws Exception {
                SolvedProblemDao_Impl.this.a.beginTransaction();
                try {
                    SolvedProblemDao_Impl.this.d.handle(solvedProblem);
                    SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    SolvedProblemDao_Impl.this.a.endTransaction();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
    public Object getAll(Continuation<? super List<SolvedProblem>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem order by timestamp desc limit 50", 0);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<SolvedProblem>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.22
            @Override // java.util.concurrent.Callable
            @NonNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<SolvedProblem> call() throws Exception {
                Boolean boolValueOf;
                Boolean boolValueOf2;
                Boolean boolValueOf3;
                Boolean boolValueOf4;
                Boolean boolValueOf5;
                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                    int i = columnIndexOrThrow13;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                        String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                        String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                        if (numValueOf2 == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                        }
                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                        String string9 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                        Integer numValueOf3 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                        if (numValueOf3 == null) {
                            boolValueOf2 = null;
                        } else {
                            boolValueOf2 = Boolean.valueOf(numValueOf3.intValue() != 0);
                        }
                        String string10 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                        String string11 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                        String string13 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                        columnIndexOrThrow21 = columnIndexOrThrow21;
                        String string14 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                        if (numValueOf5 == null) {
                            boolValueOf3 = null;
                        } else {
                            boolValueOf3 = Boolean.valueOf(numValueOf5.intValue() != 0);
                        }
                        String string15 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                        if (numValueOf6 == null) {
                            boolValueOf4 = null;
                        } else {
                            boolValueOf4 = Boolean.valueOf(numValueOf6.intValue() != 0);
                        }
                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                        if (numValueOf7 == null) {
                            boolValueOf5 = null;
                        } else {
                            boolValueOf5 = Boolean.valueOf(numValueOf7.intValue() != 0);
                        }
                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                        String string16 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                        String string17 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                        String string18 = cursorQuery.getString(columnIndexOrThrow30);
                        columnIndexOrThrow30 = columnIndexOrThrow30;
                        int i2 = columnIndexOrThrow31;
                        String string19 = cursorQuery.getString(i2);
                        columnIndexOrThrow31 = i2;
                        int i3 = columnIndexOrThrow32;
                        String string20 = cursorQuery.getString(i3);
                        columnIndexOrThrow32 = i3;
                        int i4 = columnIndexOrThrow33;
                        String string21 = cursorQuery.getString(i4);
                        columnIndexOrThrow33 = i4;
                        int i5 = columnIndexOrThrow34;
                        String string22 = cursorQuery.getString(i5);
                        columnIndexOrThrow34 = i5;
                        int i6 = columnIndexOrThrow35;
                        columnIndexOrThrow35 = i6;
                        arrayList.add(new SolvedProblem(string, string2, string3, lValueOf, string4, string5, listStringToList, string6, numValueOf, boolValueOf, string7, string8, string9, boolValueOf2, string10, string11, numValueOf4, string12, string13, listStringToList2, string14, boolValueOf3, string15, boolValueOf4, boolValueOf5, numValueOf8, string16, string17, numValueOf9, string18, string19, string20, string21, string22, cursorQuery.getString(i6)));
                        columnIndexOrThrow22 = columnIndexOrThrow22;
                        columnIndexOrThrow14 = columnIndexOrThrow14;
                        columnIndexOrThrow = columnIndexOrThrow;
                        columnIndexOrThrow20 = columnIndexOrThrow20;
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
    public Object getByQuestionId(String str, Continuation<? super SolvedProblem> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem WHERE question_id=?", 1);
        roomSQLiteQueryAcquire.bindString(1, str);
        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<SolvedProblem>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.24
            @Override // java.util.concurrent.Callable
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SolvedProblem call() throws Exception {
                SolvedProblem solvedProblem;
                Boolean boolValueOf;
                Boolean boolValueOf2;
                Boolean boolValueOf3;
                Boolean boolValueOf4;
                Boolean boolValueOf5;
                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                    if (cursorQuery.moveToFirst()) {
                        String string = cursorQuery.getString(columnIndexOrThrow);
                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                        String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                        String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                        String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                        if (numValueOf2 == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                        }
                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                        String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                        Integer numValueOf3 = cursorQuery.isNull(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: TERNARY (r0v43 'numValueOf3' java.lang.Integer) = ((wrap boolean:0x01fa: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r16v0 int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x03b7, MD:(int):boolean (c), WRAPPED] (LINE:507)) != false) ? (null java.lang.Integer) : (wrap ??:0x0206: INVOKE 
                              (wrap int:0x0202: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x03b7, MD:(int):int (c), WRAPPED] (LINE:515))
                             STATIC call: java.lang.Integer.valueOf(int):java.lang.Integer A[Catch: all -> 0x03b7, MD:(int):java.lang.Integer (c), WRAPPED] (LINE:519)) in method: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.24.a():com.mathsolvenow.panda.data.model.entity.SolvedProblem, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex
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
                            Method dump skipped, instruction units count: 972
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.AnonymousClass24.call():com.mathsolvenow.panda.data.model.entity.SolvedProblem");
                    }
                }, continuation);
            }

            @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
            public Object getBySolvelyTime(String str, Continuation<? super SolvedProblem> continuation) {
                final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem WHERE solvelyTime=?", 1);
                roomSQLiteQueryAcquire.bindString(1, str);
                return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<SolvedProblem>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.25
                    @Override // java.util.concurrent.Callable
                    @Nullable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public SolvedProblem call() throws Exception {
                        SolvedProblem solvedProblem;
                        Boolean boolValueOf;
                        Boolean boolValueOf2;
                        Boolean boolValueOf3;
                        Boolean boolValueOf4;
                        Boolean boolValueOf5;
                        Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                            int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                            int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                            int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                            int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                            int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                            int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                            int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                            int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                            int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                            int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                            int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                            int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                            int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                            int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                            int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                            int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                            int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(columnIndexOrThrow);
                                String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                if (numValueOf2 == null) {
                                    boolValueOf = null;
                                } else {
                                    boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                                }
                                String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                String string9 = cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13);
                                Integer numValueOf3 = cursorQuery.isNull(
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: ?: TERNARY (r0v43 'numValueOf3' java.lang.Integer) = ((wrap boolean:0x01fa: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r16v0 int) INTERFACE call: android.database.Cursor.isNull(int):boolean A[Catch: all -> 0x03b7, MD:(int):boolean (c), WRAPPED] (LINE:507)) != false) ? (null java.lang.Integer) : (wrap ??:0x0206: INVOKE 
                                      (wrap int:0x0202: INVOKE (r2v1 'cursorQuery' android.database.Cursor), (r4v2 'columnIndexOrThrow14' int) INTERFACE call: android.database.Cursor.getInt(int):int A[Catch: all -> 0x03b7, MD:(int):int (c), WRAPPED] (LINE:515))
                                     STATIC call: java.lang.Integer.valueOf(int):java.lang.Integer A[Catch: all -> 0x03b7, MD:(int):java.lang.Integer (c), WRAPPED] (LINE:519)) in method: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.25.a():com.mathsolvenow.panda.data.model.entity.SolvedProblem, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex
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
                                    Method dump skipped, instruction units count: 972
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.AnonymousClass25.call():com.mathsolvenow.panda.data.model.entity.SolvedProblem");
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object getSolvedProblemByState(int i, Continuation<? super List<SolvedProblem>> continuation) {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem WHERE status=? limit 50", 1);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<SolvedProblem>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.26
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblem> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                    int i2 = columnIndexOrThrow13;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(columnIndexOrThrow);
                                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                        if (numValueOf2 == null) {
                                            boolValueOf = null;
                                        } else {
                                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                                        }
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string9 = cursorQuery.isNull(i2) ? null : cursorQuery.getString(i2);
                                        Integer numValueOf3 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                        if (numValueOf3 == null) {
                                            boolValueOf2 = null;
                                        } else {
                                            boolValueOf2 = Boolean.valueOf(numValueOf3.intValue() != 0);
                                        }
                                        String string10 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                        String string11 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string14 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                        if (numValueOf5 == null) {
                                            boolValueOf3 = null;
                                        } else {
                                            boolValueOf3 = Boolean.valueOf(numValueOf5.intValue() != 0);
                                        }
                                        String string15 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                        if (numValueOf6 == null) {
                                            boolValueOf4 = null;
                                        } else {
                                            boolValueOf4 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                        }
                                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                        if (numValueOf7 == null) {
                                            boolValueOf5 = null;
                                        } else {
                                            boolValueOf5 = Boolean.valueOf(numValueOf7.intValue() != 0);
                                        }
                                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                        String string16 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                        String string17 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                        String string18 = cursorQuery.getString(columnIndexOrThrow30);
                                        columnIndexOrThrow30 = columnIndexOrThrow30;
                                        int i3 = columnIndexOrThrow31;
                                        String string19 = cursorQuery.getString(i3);
                                        columnIndexOrThrow31 = i3;
                                        int i4 = columnIndexOrThrow32;
                                        String string20 = cursorQuery.getString(i4);
                                        columnIndexOrThrow32 = i4;
                                        int i5 = columnIndexOrThrow33;
                                        String string21 = cursorQuery.getString(i5);
                                        columnIndexOrThrow33 = i5;
                                        int i6 = columnIndexOrThrow34;
                                        String string22 = cursorQuery.getString(i6);
                                        columnIndexOrThrow34 = i6;
                                        int i7 = columnIndexOrThrow35;
                                        columnIndexOrThrow35 = i7;
                                        arrayList.add(new SolvedProblem(string, string2, string3, lValueOf, string4, string5, listStringToList, string6, numValueOf, boolValueOf, string7, string8, string9, boolValueOf2, string10, string11, numValueOf4, string12, string13, listStringToList2, string14, boolValueOf3, string15, boolValueOf4, boolValueOf5, numValueOf8, string16, string17, numValueOf9, string18, string19, string20, string21, string22, cursorQuery.getString(i7)));
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                        columnIndexOrThrow = columnIndexOrThrow;
                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                    }
                                    return arrayList;
                                } finally {
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object getSolvedProblemsWithConversations(Continuation<? super List<SolvedProblemWithConversations>> continuation) {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem", 0);
                        return CoroutinesRoom.execute(this.a, true, DBUtil.createCancellationSignal(), new Callable<List<SolvedProblemWithConversations>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.21
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblemWithConversations> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                SolvedProblemDao_Impl.this.a.beginTransaction();
                                try {
                                    Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                                    try {
                                        int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                        int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                        int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                        int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                        int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                        int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                        int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                        int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                        int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                        int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                        int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                        int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                        int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                        int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                        int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                        int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                        int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                        int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                        int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                        int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                        int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                        int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                        int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                        int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                        int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                        int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                        int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                        int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                        int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                        int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                        int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                        int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                        int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                        int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                        int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                        ArrayMap arrayMap = new ArrayMap();
                                        while (cursorQuery.moveToNext()) {
                                            int i = columnIndexOrThrow13;
                                            String string = cursorQuery.getString(columnIndexOrThrow);
                                            if (!arrayMap.containsKey(string)) {
                                                arrayMap.put(string, new ArrayList());
                                            }
                                            columnIndexOrThrow13 = i;
                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                        }
                                        int i2 = columnIndexOrThrow13;
                                        int i3 = columnIndexOrThrow12;
                                        cursorQuery.moveToPosition(-1);
                                        SolvedProblemDao_Impl.this.o(arrayMap);
                                        ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                        while (cursorQuery.moveToNext()) {
                                            String string2 = cursorQuery.getString(columnIndexOrThrow);
                                            String string3 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                            String string4 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                            Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                            String string5 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                            String string6 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                            List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                            String string7 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                            Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                            Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                            if (numValueOf2 == null) {
                                                boolValueOf = null;
                                            } else {
                                                boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                                            }
                                            String string8 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                            String string9 = cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3);
                                            String string10 = cursorQuery.isNull(i2) ? null : cursorQuery.getString(i2);
                                            Integer numValueOf3 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                            if (numValueOf3 == null) {
                                                boolValueOf2 = null;
                                            } else {
                                                boolValueOf2 = Boolean.valueOf(numValueOf3.intValue() != 0);
                                            }
                                            String string11 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                            String string12 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                            Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                            String string13 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                            String string14 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                            List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                            columnIndexOrThrow21 = columnIndexOrThrow21;
                                            String string15 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                            Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                            if (numValueOf5 == null) {
                                                boolValueOf3 = null;
                                            } else {
                                                boolValueOf3 = Boolean.valueOf(numValueOf5.intValue() != 0);
                                            }
                                            String string16 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                            Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                            if (numValueOf6 == null) {
                                                boolValueOf4 = null;
                                            } else {
                                                boolValueOf4 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                            }
                                            Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                            if (numValueOf7 == null) {
                                                boolValueOf5 = null;
                                            } else {
                                                boolValueOf5 = Boolean.valueOf(numValueOf7.intValue() != 0);
                                            }
                                            Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                            String string17 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                            String string18 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                            Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                            String string19 = cursorQuery.getString(columnIndexOrThrow30);
                                            columnIndexOrThrow30 = columnIndexOrThrow30;
                                            int i4 = columnIndexOrThrow31;
                                            String string20 = cursorQuery.getString(i4);
                                            columnIndexOrThrow31 = i4;
                                            int i5 = columnIndexOrThrow32;
                                            String string21 = cursorQuery.getString(i5);
                                            columnIndexOrThrow32 = i5;
                                            int i6 = columnIndexOrThrow33;
                                            String string22 = cursorQuery.getString(i6);
                                            columnIndexOrThrow33 = i6;
                                            int i7 = columnIndexOrThrow34;
                                            String string23 = cursorQuery.getString(i7);
                                            columnIndexOrThrow34 = i7;
                                            int i8 = columnIndexOrThrow35;
                                            columnIndexOrThrow35 = i8;
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            arrayList.add(new SolvedProblemWithConversations(new SolvedProblem(string2, string3, string4, lValueOf, string5, string6, listStringToList, string7, numValueOf, boolValueOf, string8, string9, string10, boolValueOf2, string11, string12, numValueOf4, string13, string14, listStringToList2, string15, boolValueOf3, string16, boolValueOf4, boolValueOf5, numValueOf8, string17, string18, numValueOf9, string19, string20, string21, string22, string23, cursorQuery.getString(i8)), (ArrayList) arrayMap.get(cursorQuery.getString(columnIndexOrThrow))));
                                            columnIndexOrThrow3 = columnIndexOrThrow3;
                                            columnIndexOrThrow = columnIndexOrThrow;
                                            columnIndexOrThrow2 = columnIndexOrThrow2;
                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                            i2 = i2;
                                        }
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        cursorQuery.close();
                                        roomSQLiteQueryAcquire.release();
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        return arrayList;
                                    } catch (Throwable th) {
                                        cursorQuery.close();
                                        roomSQLiteQueryAcquire.release();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.a.endTransaction();
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object getStreamSolvedProblems(Continuation<? super List<SolvedProblem>> continuation) {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem WHERE isStream=1 order by timestamp desc limit 50", 0);
                        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<List<SolvedProblem>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.29
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblem> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                    int i = columnIndexOrThrow13;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(columnIndexOrThrow);
                                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                        if (numValueOf2 == null) {
                                            boolValueOf = null;
                                        } else {
                                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                                        }
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string9 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                                        Integer numValueOf3 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                        if (numValueOf3 == null) {
                                            boolValueOf2 = null;
                                        } else {
                                            boolValueOf2 = Boolean.valueOf(numValueOf3.intValue() != 0);
                                        }
                                        String string10 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                        String string11 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string14 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                        if (numValueOf5 == null) {
                                            boolValueOf3 = null;
                                        } else {
                                            boolValueOf3 = Boolean.valueOf(numValueOf5.intValue() != 0);
                                        }
                                        String string15 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                        if (numValueOf6 == null) {
                                            boolValueOf4 = null;
                                        } else {
                                            boolValueOf4 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                        }
                                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                        if (numValueOf7 == null) {
                                            boolValueOf5 = null;
                                        } else {
                                            boolValueOf5 = Boolean.valueOf(numValueOf7.intValue() != 0);
                                        }
                                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                        String string16 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                        String string17 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                        String string18 = cursorQuery.getString(columnIndexOrThrow30);
                                        columnIndexOrThrow30 = columnIndexOrThrow30;
                                        int i2 = columnIndexOrThrow31;
                                        String string19 = cursorQuery.getString(i2);
                                        columnIndexOrThrow31 = i2;
                                        int i3 = columnIndexOrThrow32;
                                        String string20 = cursorQuery.getString(i3);
                                        columnIndexOrThrow32 = i3;
                                        int i4 = columnIndexOrThrow33;
                                        String string21 = cursorQuery.getString(i4);
                                        columnIndexOrThrow33 = i4;
                                        int i5 = columnIndexOrThrow34;
                                        String string22 = cursorQuery.getString(i5);
                                        columnIndexOrThrow34 = i5;
                                        int i6 = columnIndexOrThrow35;
                                        columnIndexOrThrow35 = i6;
                                        arrayList.add(new SolvedProblem(string, string2, string3, lValueOf, string4, string5, listStringToList, string6, numValueOf, boolValueOf, string7, string8, string9, boolValueOf2, string10, string11, numValueOf4, string12, string13, listStringToList2, string14, boolValueOf3, string15, boolValueOf4, boolValueOf5, numValueOf8, string16, string17, numValueOf9, string18, string19, string20, string21, string22, cursorQuery.getString(i6)));
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                        columnIndexOrThrow = columnIndexOrThrow;
                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                    }
                                    return arrayList;
                                } finally {
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object getUnreadCount(Continuation<? super Integer> continuation) {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM SolvedProblem WHERE unread = 1 ", 0);
                        return CoroutinesRoom.execute(this.a, false, DBUtil.createCancellationSignal(), new Callable<Integer>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.27
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Integer call() throws Exception {
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    return cursorQuery.moveToFirst() ? Integer.valueOf(cursorQuery.getInt(0)) : 0;
                                } finally {
                                    cursorQuery.close();
                                    roomSQLiteQueryAcquire.release();
                                }
                            }
                        }, continuation);
                    }

                    public final void o(@NonNull ArrayMap<String, ArrayList<ConversationWithMessages>> arrayMap) {
                        Set setKeySet = arrayMap.keySet();
                        if (setKeySet.isEmpty()) {
                            return;
                        }
                        if (arrayMap.size() > 999) {
                            RelationUtil.recursiveFetchArrayMap(arrayMap, true, new Function1() { // from class: com.mathsolvenow.panda.data.dao.b
                                public final Object invoke(Object obj) {
                                    return this.a.q((ArrayMap) obj);
                                }
                            });
                            return;
                        }
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("SELECT `id`,`question_id`,`answerId`,`conversationTime`,`stepKey`,`stepContent`,`stepType`,`stepSequence`,`stepTitle` FROM `problem_conversation` WHERE `question_id` IN (");
                        int size = setKeySet.size();
                        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
                        sbNewStringBuilder.append(")");
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
                        Iterator it = setKeySet.iterator();
                        int i = 1;
                        while (it.hasNext()) {
                            roomSQLiteQueryAcquire.bindString(i, (String) it.next());
                            i++;
                        }
                        Cursor cursorQuery = DBUtil.query(this.a, roomSQLiteQueryAcquire, true, (CancellationSignal) null);
                        try {
                            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "question_id");
                            if (columnIndex == -1) {
                                return;
                            }
                            LongSparseArray<ArrayList<ProblemMessage>> longSparseArray = new LongSparseArray<>();
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(0);
                                if (!longSparseArray.containsKey(j)) {
                                    longSparseArray.put(j, new ArrayList());
                                }
                            }
                            cursorQuery.moveToPosition(-1);
                            p(longSparseArray);
                            while (cursorQuery.moveToNext()) {
                                ArrayList arrayList = (ArrayList) arrayMap.get(cursorQuery.getString(columnIndex));
                                if (arrayList != null) {
                                    arrayList.add(new ConversationWithMessages(new ProblemConversation(cursorQuery.getLong(0), cursorQuery.getString(1), cursorQuery.isNull(2) ? null : cursorQuery.getString(2), cursorQuery.getString(3), cursorQuery.isNull(4) ? null : cursorQuery.getString(4), cursorQuery.isNull(5) ? null : cursorQuery.getString(5), cursorQuery.isNull(6) ? null : cursorQuery.getString(6), cursorQuery.isNull(7) ? null : Integer.valueOf(cursorQuery.getInt(7)), cursorQuery.isNull(8) ? null : cursorQuery.getString(8)), (ArrayList) longSparseArray.get(cursorQuery.getLong(0))));
                                }
                            }
                        } finally {
                            cursorQuery.close();
                        }
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public LiveData<List<SolvedProblem>> observeData() {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM SolvedProblem order by timestamp desc limit 50", 0);
                        return this.a.getInvalidationTracker().createLiveData(new String[]{"SolvedProblem"}, false, new Callable<List<SolvedProblem>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.23
                            @Override // java.util.concurrent.Callable
                            @Nullable
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblem> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                    int i = columnIndexOrThrow13;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        String string = cursorQuery.getString(columnIndexOrThrow);
                                        String string2 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        Integer numValueOf = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                        Integer numValueOf2 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                        if (numValueOf2 == null) {
                                            boolValueOf = null;
                                        } else {
                                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                                        }
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string9 = cursorQuery.isNull(i) ? null : cursorQuery.getString(i);
                                        Integer numValueOf3 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                        if (numValueOf3 == null) {
                                            boolValueOf2 = null;
                                        } else {
                                            boolValueOf2 = Boolean.valueOf(numValueOf3.intValue() != 0);
                                        }
                                        String string10 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                        String string11 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string14 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                        if (numValueOf5 == null) {
                                            boolValueOf3 = null;
                                        } else {
                                            boolValueOf3 = Boolean.valueOf(numValueOf5.intValue() != 0);
                                        }
                                        String string15 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                        if (numValueOf6 == null) {
                                            boolValueOf4 = null;
                                        } else {
                                            boolValueOf4 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                        }
                                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                        if (numValueOf7 == null) {
                                            boolValueOf5 = null;
                                        } else {
                                            boolValueOf5 = Boolean.valueOf(numValueOf7.intValue() != 0);
                                        }
                                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                        String string16 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                        String string17 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                        String string18 = cursorQuery.getString(columnIndexOrThrow30);
                                        columnIndexOrThrow30 = columnIndexOrThrow30;
                                        int i2 = columnIndexOrThrow31;
                                        String string19 = cursorQuery.getString(i2);
                                        columnIndexOrThrow31 = i2;
                                        int i3 = columnIndexOrThrow32;
                                        String string20 = cursorQuery.getString(i3);
                                        columnIndexOrThrow32 = i3;
                                        int i4 = columnIndexOrThrow33;
                                        String string21 = cursorQuery.getString(i4);
                                        columnIndexOrThrow33 = i4;
                                        int i5 = columnIndexOrThrow34;
                                        String string22 = cursorQuery.getString(i5);
                                        columnIndexOrThrow34 = i5;
                                        int i6 = columnIndexOrThrow35;
                                        columnIndexOrThrow35 = i6;
                                        arrayList.add(new SolvedProblem(string, string2, string3, lValueOf, string4, string5, listStringToList, string6, numValueOf, boolValueOf, string7, string8, string9, boolValueOf2, string10, string11, numValueOf4, string12, string13, listStringToList2, string14, boolValueOf3, string15, boolValueOf4, boolValueOf5, numValueOf8, string16, string17, numValueOf9, string18, string19, string20, string21, string22, cursorQuery.getString(i6)));
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                        columnIndexOrThrow = columnIndexOrThrow;
                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                    }
                                    return arrayList;
                                } finally {
                                    cursorQuery.close();
                                }
                            }

                            public void finalize() {
                                roomSQLiteQueryAcquire.release();
                            }
                        });
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Flow<List<SolvedProblemWithMessageSummary>> observeSelectionHistory() {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("\n    SELECT sp.*, pm.*\n    FROM SolvedProblem sp\n    LEFT JOIN problem_message pm\n      ON pm.pm_id = COALESCE(\n        (\n          SELECT MIN(pm2.pm_id)\n          FROM problem_message pm2\n          WHERE pm2.pm_role = 'assistant'\n            AND pm2.pm_question_id = sp.question_id\n            AND pm2.pm_answer_id = (\n              SELECT aa1.answerId FROM answer_attempts aa1\n              WHERE aa1.questionId = sp.question_id\n                AND EXISTS (\n                  SELECT 1 FROM problem_message pmx\n                  WHERE pmx.pm_question_id = aa1.questionId AND pmx.pm_answer_id = aa1.answerId\n                )\n              ORDER BY aa1.createdAt DESC\n              LIMIT 1\n            )\n        ),\n        (\n          SELECT MIN(pm3.pm_id)\n          FROM problem_message pm3\n          WHERE pm3.pm_role = 'assistant'\n            AND pm3.pm_question_id = sp.question_id\n            AND (pm3.pm_answer_id IS NULL OR pm3.pm_answer_id = '')\n        )\n      )\n    ORDER BY sp.timestamp DESC\n", 0);
                        return CoroutinesRoom.createFlow(this.a, false, new String[]{"SolvedProblem", "problem_message", "answer_attempts"}, new Callable<List<SolvedProblemWithMessageSummary>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.20
                            /* JADX WARN: Code duplicated, block: B:199:0x05b7  */
                            /* JADX WARN: Code duplicated, block: B:200:0x05ba A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:203:0x05da  */
                            /* JADX WARN: Code duplicated, block: B:204:0x05dd A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:207:0x05f1  */
                            /* JADX WARN: Code duplicated, block: B:208:0x05f4 A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:211:0x0604  */
                            /* JADX WARN: Code duplicated, block: B:212:0x0607 A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblemWithMessageSummary> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                int i;
                                int i2;
                                int i3;
                                int i4;
                                int i5;
                                int i6;
                                int i7;
                                int i8;
                                int i9;
                                int i10;
                                int i11;
                                int i12;
                                int i13;
                                int i14;
                                int i15;
                                int i16;
                                int i17;
                                int i18;
                                int i19;
                                int i20;
                                int i21;
                                int i22;
                                ProblemMessage problemMessage;
                                String string;
                                Integer numValueOf;
                                Integer numValueOf2;
                                Integer numValueOf3;
                                AnonymousClass20 anonymousClass20 = this;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                    int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_id");
                                    int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_conversationId");
                                    int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_question_id");
                                    int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_answer_id");
                                    int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_content");
                                    int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_msgType");
                                    int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_role");
                                    int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_status");
                                    int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_localStatus");
                                    int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_command");
                                    int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_timestamp");
                                    int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_feedback");
                                    int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_view_length");
                                    int i23 = columnIndexOrThrow13;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                        if (numValueOf5 == null) {
                                            boolValueOf = null;
                                        } else {
                                            boolValueOf = Boolean.valueOf(numValueOf5.intValue() != 0);
                                        }
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string9 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string10 = cursorQuery.isNull(i23) ? null : cursorQuery.getString(i23);
                                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                        if (numValueOf6 == null) {
                                            boolValueOf2 = null;
                                        } else {
                                            boolValueOf2 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                        }
                                        String string11 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        String string14 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string15 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                        if (numValueOf8 == null) {
                                            boolValueOf3 = null;
                                        } else {
                                            boolValueOf3 = Boolean.valueOf(numValueOf8.intValue() != 0);
                                        }
                                        String string16 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                        if (numValueOf9 == null) {
                                            boolValueOf4 = null;
                                        } else {
                                            boolValueOf4 = Boolean.valueOf(numValueOf9.intValue() != 0);
                                        }
                                        Integer numValueOf10 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                        if (numValueOf10 == null) {
                                            boolValueOf5 = null;
                                        } else {
                                            boolValueOf5 = Boolean.valueOf(numValueOf10.intValue() != 0);
                                        }
                                        Integer numValueOf11 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                        String string17 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                        String string18 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                        Integer numValueOf12 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                        String string19 = cursorQuery.getString(columnIndexOrThrow30);
                                        columnIndexOrThrow30 = columnIndexOrThrow30;
                                        int i24 = columnIndexOrThrow31;
                                        String string20 = cursorQuery.getString(i24);
                                        columnIndexOrThrow31 = i24;
                                        int i25 = columnIndexOrThrow32;
                                        String string21 = cursorQuery.getString(i25);
                                        columnIndexOrThrow32 = i25;
                                        int i26 = columnIndexOrThrow33;
                                        String string22 = cursorQuery.getString(i26);
                                        columnIndexOrThrow33 = i26;
                                        int i27 = columnIndexOrThrow34;
                                        String string23 = cursorQuery.getString(i27);
                                        columnIndexOrThrow34 = i27;
                                        int i28 = columnIndexOrThrow35;
                                        columnIndexOrThrow35 = i28;
                                        SolvedProblem solvedProblem = new SolvedProblem(string2, string3, string4, lValueOf, string5, string6, listStringToList, string7, numValueOf4, boolValueOf, string8, string9, string10, boolValueOf2, string11, string12, numValueOf7, string13, string14, listStringToList2, string15, boolValueOf3, string16, boolValueOf4, boolValueOf5, numValueOf11, string17, string18, numValueOf12, string19, string20, string21, string22, string23, cursorQuery.getString(i28));
                                        int i29 = columnIndexOrThrow36;
                                        if (cursorQuery.isNull(i29)) {
                                            i3 = columnIndexOrThrow37;
                                            if (cursorQuery.isNull(i3)) {
                                                i = columnIndexOrThrow2;
                                                i4 = columnIndexOrThrow38;
                                                if (cursorQuery.isNull(i4)) {
                                                    i2 = columnIndexOrThrow3;
                                                    i5 = columnIndexOrThrow39;
                                                    if (cursorQuery.isNull(i5)) {
                                                        i6 = columnIndexOrThrow4;
                                                        i9 = columnIndexOrThrow40;
                                                        if (cursorQuery.isNull(i9)) {
                                                            i7 = columnIndexOrThrow5;
                                                            i10 = columnIndexOrThrow41;
                                                            if (cursorQuery.isNull(i10)) {
                                                                i8 = columnIndexOrThrow6;
                                                                i11 = columnIndexOrThrow42;
                                                                if (cursorQuery.isNull(i11)) {
                                                                    i12 = columnIndexOrThrow7;
                                                                    i15 = columnIndexOrThrow43;
                                                                    if (cursorQuery.isNull(i15)) {
                                                                        i13 = columnIndexOrThrow8;
                                                                        i16 = columnIndexOrThrow44;
                                                                        if (cursorQuery.isNull(i16)) {
                                                                            i14 = columnIndexOrThrow9;
                                                                            i17 = columnIndexOrThrow45;
                                                                            if (cursorQuery.isNull(i17)) {
                                                                                i18 = columnIndexOrThrow10;
                                                                                i19 = columnIndexOrThrow46;
                                                                                if (cursorQuery.isNull(i19)) {
                                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                                    i20 = columnIndexOrThrow47;
                                                                                    if (cursorQuery.isNull(i20)) {
                                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                                        i21 = columnIndexOrThrow48;
                                                                                        if (cursorQuery.isNull(i21)) {
                                                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                                            i22 = i3;
                                                                                            problemMessage = null;
                                                                                        } else {
                                                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                                            long j = cursorQuery.getLong(i29);
                                                                                            long j2 = cursorQuery.getLong(i3);
                                                                                            String string24 = cursorQuery.getString(i4);
                                                                                            if (cursorQuery.isNull(i5)) {
                                                                                                string = null;
                                                                                            } else {
                                                                                                string = cursorQuery.getString(i5);
                                                                                            }
                                                                                            String string25 = cursorQuery.getString(i9);
                                                                                            int i30 = cursorQuery.getInt(i10);
                                                                                            String string26 = cursorQuery.getString(i11);
                                                                                            int i31 = cursorQuery.getInt(i15);
                                                                                            int i32 = cursorQuery.getInt(i16);
                                                                                            if (cursorQuery.isNull(i17)) {
                                                                                                numValueOf = null;
                                                                                            } else {
                                                                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                                            }
                                                                                            long j3 = cursorQuery.getLong(i19);
                                                                                            if (cursorQuery.isNull(i20)) {
                                                                                                numValueOf2 = null;
                                                                                            } else {
                                                                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                                            }
                                                                                            if (cursorQuery.isNull(i21)) {
                                                                                                numValueOf3 = null;
                                                                                            } else {
                                                                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                                            }
                                                                                            problemMessage = new ProblemMessage(j, j2, string24, string, string25, i30, string26, i31, i32, numValueOf, j3, numValueOf2, numValueOf3);
                                                                                            i22 = i3;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                            anonymousClass20 = this;
                                                                            columnIndexOrThrow48 = i21;
                                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                            columnIndexOrThrow = columnIndexOrThrow;
                                                                            columnIndexOrThrow45 = i17;
                                                                            columnIndexOrThrow9 = i14;
                                                                            columnIndexOrThrow42 = i11;
                                                                            columnIndexOrThrow6 = i8;
                                                                            columnIndexOrThrow39 = i5;
                                                                            columnIndexOrThrow3 = i2;
                                                                            columnIndexOrThrow36 = i29;
                                                                            columnIndexOrThrow47 = i20;
                                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                            columnIndexOrThrow44 = i16;
                                                                            columnIndexOrThrow8 = i13;
                                                                            columnIndexOrThrow41 = i10;
                                                                            columnIndexOrThrow5 = i7;
                                                                            columnIndexOrThrow38 = i4;
                                                                            columnIndexOrThrow2 = i;
                                                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                            int i33 = i12;
                                                                            columnIndexOrThrow40 = i9;
                                                                            columnIndexOrThrow4 = i6;
                                                                            columnIndexOrThrow37 = i22;
                                                                            columnIndexOrThrow46 = i19;
                                                                            columnIndexOrThrow10 = i18;
                                                                            columnIndexOrThrow43 = i15;
                                                                            columnIndexOrThrow7 = i33;
                                                                        }
                                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                        i21 = columnIndexOrThrow48;
                                                                        long j4 = cursorQuery.getLong(i29);
                                                                        long j5 = cursorQuery.getLong(i3);
                                                                        String string27 = cursorQuery.getString(i4);
                                                                        if (cursorQuery.isNull(i5)) {
                                                                            string = null;
                                                                        } else {
                                                                            string = cursorQuery.getString(i5);
                                                                        }
                                                                        String string28 = cursorQuery.getString(i9);
                                                                        int i34 = cursorQuery.getInt(i10);
                                                                        String string29 = cursorQuery.getString(i11);
                                                                        int i35 = cursorQuery.getInt(i15);
                                                                        int i36 = cursorQuery.getInt(i16);
                                                                        if (cursorQuery.isNull(i17)) {
                                                                            numValueOf = null;
                                                                        } else {
                                                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                        }
                                                                        long j6 = cursorQuery.getLong(i19);
                                                                        if (cursorQuery.isNull(i20)) {
                                                                            numValueOf2 = null;
                                                                        } else {
                                                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                        }
                                                                        if (cursorQuery.isNull(i21)) {
                                                                            numValueOf3 = null;
                                                                        } else {
                                                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                        }
                                                                        problemMessage = new ProblemMessage(j4, j5, string27, string, string28, i34, string29, i35, i36, numValueOf, j6, numValueOf2, numValueOf3);
                                                                        i22 = i3;
                                                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                        anonymousClass20 = this;
                                                                        columnIndexOrThrow48 = i21;
                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                        columnIndexOrThrow = columnIndexOrThrow;
                                                                        columnIndexOrThrow45 = i17;
                                                                        columnIndexOrThrow9 = i14;
                                                                        columnIndexOrThrow42 = i11;
                                                                        columnIndexOrThrow6 = i8;
                                                                        columnIndexOrThrow39 = i5;
                                                                        columnIndexOrThrow3 = i2;
                                                                        columnIndexOrThrow36 = i29;
                                                                        columnIndexOrThrow47 = i20;
                                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                        columnIndexOrThrow44 = i16;
                                                                        columnIndexOrThrow8 = i13;
                                                                        columnIndexOrThrow41 = i10;
                                                                        columnIndexOrThrow5 = i7;
                                                                        columnIndexOrThrow38 = i4;
                                                                        columnIndexOrThrow2 = i;
                                                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                        int i37 = i12;
                                                                        columnIndexOrThrow40 = i9;
                                                                        columnIndexOrThrow4 = i6;
                                                                        columnIndexOrThrow37 = i22;
                                                                        columnIndexOrThrow46 = i19;
                                                                        columnIndexOrThrow10 = i18;
                                                                        columnIndexOrThrow43 = i15;
                                                                        columnIndexOrThrow7 = i37;
                                                                    }
                                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                    i20 = columnIndexOrThrow47;
                                                                    i21 = columnIndexOrThrow48;
                                                                    long j7 = cursorQuery.getLong(i29);
                                                                    long j8 = cursorQuery.getLong(i3);
                                                                    String string210 = cursorQuery.getString(i4);
                                                                    if (cursorQuery.isNull(i5)) {
                                                                        string = null;
                                                                    } else {
                                                                        string = cursorQuery.getString(i5);
                                                                    }
                                                                    String string211 = cursorQuery.getString(i9);
                                                                    int i38 = cursorQuery.getInt(i10);
                                                                    String string212 = cursorQuery.getString(i11);
                                                                    int i39 = cursorQuery.getInt(i15);
                                                                    int i310 = cursorQuery.getInt(i16);
                                                                    if (cursorQuery.isNull(i17)) {
                                                                        numValueOf = null;
                                                                    } else {
                                                                        numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                    }
                                                                    long j9 = cursorQuery.getLong(i19);
                                                                    if (cursorQuery.isNull(i20)) {
                                                                        numValueOf2 = null;
                                                                    } else {
                                                                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                    }
                                                                    if (cursorQuery.isNull(i21)) {
                                                                        numValueOf3 = null;
                                                                    } else {
                                                                        numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                    }
                                                                    problemMessage = new ProblemMessage(j7, j8, string210, string, string211, i38, string212, i39, i310, numValueOf, j9, numValueOf2, numValueOf3);
                                                                    i22 = i3;
                                                                    arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                    anonymousClass20 = this;
                                                                    columnIndexOrThrow48 = i21;
                                                                    columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                    columnIndexOrThrow = columnIndexOrThrow;
                                                                    columnIndexOrThrow45 = i17;
                                                                    columnIndexOrThrow9 = i14;
                                                                    columnIndexOrThrow42 = i11;
                                                                    columnIndexOrThrow6 = i8;
                                                                    columnIndexOrThrow39 = i5;
                                                                    columnIndexOrThrow3 = i2;
                                                                    columnIndexOrThrow36 = i29;
                                                                    columnIndexOrThrow47 = i20;
                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                    columnIndexOrThrow44 = i16;
                                                                    columnIndexOrThrow8 = i13;
                                                                    columnIndexOrThrow41 = i10;
                                                                    columnIndexOrThrow5 = i7;
                                                                    columnIndexOrThrow38 = i4;
                                                                    columnIndexOrThrow2 = i;
                                                                    columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                    columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                    int i311 = i12;
                                                                    columnIndexOrThrow40 = i9;
                                                                    columnIndexOrThrow4 = i6;
                                                                    columnIndexOrThrow37 = i22;
                                                                    columnIndexOrThrow46 = i19;
                                                                    columnIndexOrThrow10 = i18;
                                                                    columnIndexOrThrow43 = i15;
                                                                    columnIndexOrThrow7 = i311;
                                                                }
                                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                i18 = columnIndexOrThrow10;
                                                                i19 = columnIndexOrThrow46;
                                                                i20 = columnIndexOrThrow47;
                                                                i21 = columnIndexOrThrow48;
                                                                long j10 = cursorQuery.getLong(i29);
                                                                long j11 = cursorQuery.getLong(i3);
                                                                String string213 = cursorQuery.getString(i4);
                                                                if (cursorQuery.isNull(i5)) {
                                                                    string = null;
                                                                } else {
                                                                    string = cursorQuery.getString(i5);
                                                                }
                                                                String string214 = cursorQuery.getString(i9);
                                                                int i312 = cursorQuery.getInt(i10);
                                                                String string215 = cursorQuery.getString(i11);
                                                                int i313 = cursorQuery.getInt(i15);
                                                                int i314 = cursorQuery.getInt(i16);
                                                                if (cursorQuery.isNull(i17)) {
                                                                    numValueOf = null;
                                                                } else {
                                                                    numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                }
                                                                long j12 = cursorQuery.getLong(i19);
                                                                if (cursorQuery.isNull(i20)) {
                                                                    numValueOf2 = null;
                                                                } else {
                                                                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                }
                                                                if (cursorQuery.isNull(i21)) {
                                                                    numValueOf3 = null;
                                                                } else {
                                                                    numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                }
                                                                problemMessage = new ProblemMessage(j10, j11, string213, string, string214, i312, string215, i313, i314, numValueOf, j12, numValueOf2, numValueOf3);
                                                                i22 = i3;
                                                                arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                anonymousClass20 = this;
                                                                columnIndexOrThrow48 = i21;
                                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                columnIndexOrThrow = columnIndexOrThrow;
                                                                columnIndexOrThrow45 = i17;
                                                                columnIndexOrThrow9 = i14;
                                                                columnIndexOrThrow42 = i11;
                                                                columnIndexOrThrow6 = i8;
                                                                columnIndexOrThrow39 = i5;
                                                                columnIndexOrThrow3 = i2;
                                                                columnIndexOrThrow36 = i29;
                                                                columnIndexOrThrow47 = i20;
                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                columnIndexOrThrow44 = i16;
                                                                columnIndexOrThrow8 = i13;
                                                                columnIndexOrThrow41 = i10;
                                                                columnIndexOrThrow5 = i7;
                                                                columnIndexOrThrow38 = i4;
                                                                columnIndexOrThrow2 = i;
                                                                columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                int i315 = i12;
                                                                columnIndexOrThrow40 = i9;
                                                                columnIndexOrThrow4 = i6;
                                                                columnIndexOrThrow37 = i22;
                                                                columnIndexOrThrow46 = i19;
                                                                columnIndexOrThrow10 = i18;
                                                                columnIndexOrThrow43 = i15;
                                                                columnIndexOrThrow7 = i315;
                                                            }
                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                            i14 = columnIndexOrThrow9;
                                                            i18 = columnIndexOrThrow10;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            i17 = columnIndexOrThrow45;
                                                            i19 = columnIndexOrThrow46;
                                                            i20 = columnIndexOrThrow47;
                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                            i21 = columnIndexOrThrow48;
                                                            long j13 = cursorQuery.getLong(i29);
                                                            long j14 = cursorQuery.getLong(i3);
                                                            String string216 = cursorQuery.getString(i4);
                                                            if (cursorQuery.isNull(i5)) {
                                                                string = null;
                                                            } else {
                                                                string = cursorQuery.getString(i5);
                                                            }
                                                            String string217 = cursorQuery.getString(i9);
                                                            int i316 = cursorQuery.getInt(i10);
                                                            String string218 = cursorQuery.getString(i11);
                                                            int i317 = cursorQuery.getInt(i15);
                                                            int i318 = cursorQuery.getInt(i16);
                                                            if (cursorQuery.isNull(i17)) {
                                                                numValueOf = null;
                                                            } else {
                                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                            }
                                                            long j15 = cursorQuery.getLong(i19);
                                                            if (cursorQuery.isNull(i20)) {
                                                                numValueOf2 = null;
                                                            } else {
                                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                            }
                                                            if (cursorQuery.isNull(i21)) {
                                                                numValueOf3 = null;
                                                            } else {
                                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                            }
                                                            problemMessage = new ProblemMessage(j13, j14, string216, string, string217, i316, string218, i317, i318, numValueOf, j15, numValueOf2, numValueOf3);
                                                            i22 = i3;
                                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                            anonymousClass20 = this;
                                                            columnIndexOrThrow48 = i21;
                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                            columnIndexOrThrow = columnIndexOrThrow;
                                                            columnIndexOrThrow45 = i17;
                                                            columnIndexOrThrow9 = i14;
                                                            columnIndexOrThrow42 = i11;
                                                            columnIndexOrThrow6 = i8;
                                                            columnIndexOrThrow39 = i5;
                                                            columnIndexOrThrow3 = i2;
                                                            columnIndexOrThrow36 = i29;
                                                            columnIndexOrThrow47 = i20;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            columnIndexOrThrow44 = i16;
                                                            columnIndexOrThrow8 = i13;
                                                            columnIndexOrThrow41 = i10;
                                                            columnIndexOrThrow5 = i7;
                                                            columnIndexOrThrow38 = i4;
                                                            columnIndexOrThrow2 = i;
                                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                                            int i319 = i12;
                                                            columnIndexOrThrow40 = i9;
                                                            columnIndexOrThrow4 = i6;
                                                            columnIndexOrThrow37 = i22;
                                                            columnIndexOrThrow46 = i19;
                                                            columnIndexOrThrow10 = i18;
                                                            columnIndexOrThrow43 = i15;
                                                            columnIndexOrThrow7 = i319;
                                                        }
                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                        i13 = columnIndexOrThrow8;
                                                        i14 = columnIndexOrThrow9;
                                                        i18 = columnIndexOrThrow10;
                                                        i16 = columnIndexOrThrow44;
                                                        i17 = columnIndexOrThrow45;
                                                        i19 = columnIndexOrThrow46;
                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                        i20 = columnIndexOrThrow47;
                                                        i21 = columnIndexOrThrow48;
                                                        long j16 = cursorQuery.getLong(i29);
                                                        long j17 = cursorQuery.getLong(i3);
                                                        String string219 = cursorQuery.getString(i4);
                                                        if (cursorQuery.isNull(i5)) {
                                                            string = null;
                                                        } else {
                                                            string = cursorQuery.getString(i5);
                                                        }
                                                        String string2110 = cursorQuery.getString(i9);
                                                        int i3110 = cursorQuery.getInt(i10);
                                                        String string2111 = cursorQuery.getString(i11);
                                                        int i3111 = cursorQuery.getInt(i15);
                                                        int i3112 = cursorQuery.getInt(i16);
                                                        if (cursorQuery.isNull(i17)) {
                                                            numValueOf = null;
                                                        } else {
                                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                        }
                                                        long j18 = cursorQuery.getLong(i19);
                                                        if (cursorQuery.isNull(i20)) {
                                                            numValueOf2 = null;
                                                        } else {
                                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                        }
                                                        if (cursorQuery.isNull(i21)) {
                                                            numValueOf3 = null;
                                                        } else {
                                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                        }
                                                        problemMessage = new ProblemMessage(j16, j17, string219, string, string2110, i3110, string2111, i3111, i3112, numValueOf, j18, numValueOf2, numValueOf3);
                                                        i22 = i3;
                                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                        anonymousClass20 = this;
                                                        columnIndexOrThrow48 = i21;
                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                        columnIndexOrThrow = columnIndexOrThrow;
                                                        columnIndexOrThrow45 = i17;
                                                        columnIndexOrThrow9 = i14;
                                                        columnIndexOrThrow42 = i11;
                                                        columnIndexOrThrow6 = i8;
                                                        columnIndexOrThrow39 = i5;
                                                        columnIndexOrThrow3 = i2;
                                                        columnIndexOrThrow36 = i29;
                                                        columnIndexOrThrow47 = i20;
                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                        columnIndexOrThrow44 = i16;
                                                        columnIndexOrThrow8 = i13;
                                                        columnIndexOrThrow41 = i10;
                                                        columnIndexOrThrow5 = i7;
                                                        columnIndexOrThrow38 = i4;
                                                        columnIndexOrThrow2 = i;
                                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                                        int i3113 = i12;
                                                        columnIndexOrThrow40 = i9;
                                                        columnIndexOrThrow4 = i6;
                                                        columnIndexOrThrow37 = i22;
                                                        columnIndexOrThrow46 = i19;
                                                        columnIndexOrThrow10 = i18;
                                                        columnIndexOrThrow43 = i15;
                                                        columnIndexOrThrow7 = i3113;
                                                    }
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i12 = columnIndexOrThrow7;
                                                    i13 = columnIndexOrThrow8;
                                                    i14 = columnIndexOrThrow9;
                                                    i15 = columnIndexOrThrow43;
                                                    i16 = columnIndexOrThrow44;
                                                    i17 = columnIndexOrThrow45;
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i18 = columnIndexOrThrow10;
                                                    i19 = columnIndexOrThrow46;
                                                    i20 = columnIndexOrThrow47;
                                                    i21 = columnIndexOrThrow48;
                                                    long j19 = cursorQuery.getLong(i29);
                                                    long j110 = cursorQuery.getLong(i3);
                                                    String string2112 = cursorQuery.getString(i4);
                                                    if (cursorQuery.isNull(i5)) {
                                                        string = null;
                                                    } else {
                                                        string = cursorQuery.getString(i5);
                                                    }
                                                    String string2113 = cursorQuery.getString(i9);
                                                    int i3114 = cursorQuery.getInt(i10);
                                                    String string2114 = cursorQuery.getString(i11);
                                                    int i3115 = cursorQuery.getInt(i15);
                                                    int i3116 = cursorQuery.getInt(i16);
                                                    if (cursorQuery.isNull(i17)) {
                                                        numValueOf = null;
                                                    } else {
                                                        numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                    }
                                                    long j111 = cursorQuery.getLong(i19);
                                                    if (cursorQuery.isNull(i20)) {
                                                        numValueOf2 = null;
                                                    } else {
                                                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                    }
                                                    if (cursorQuery.isNull(i21)) {
                                                        numValueOf3 = null;
                                                    } else {
                                                        numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                    }
                                                    problemMessage = new ProblemMessage(j19, j110, string2112, string, string2113, i3114, string2114, i3115, i3116, numValueOf, j111, numValueOf2, numValueOf3);
                                                    i22 = i3;
                                                    arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                    anonymousClass20 = this;
                                                    columnIndexOrThrow48 = i21;
                                                    columnIndexOrThrow12 = columnIndexOrThrow12;
                                                    columnIndexOrThrow = columnIndexOrThrow;
                                                    columnIndexOrThrow45 = i17;
                                                    columnIndexOrThrow9 = i14;
                                                    columnIndexOrThrow42 = i11;
                                                    columnIndexOrThrow6 = i8;
                                                    columnIndexOrThrow39 = i5;
                                                    columnIndexOrThrow3 = i2;
                                                    columnIndexOrThrow36 = i29;
                                                    columnIndexOrThrow47 = i20;
                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                    columnIndexOrThrow44 = i16;
                                                    columnIndexOrThrow8 = i13;
                                                    columnIndexOrThrow41 = i10;
                                                    columnIndexOrThrow5 = i7;
                                                    columnIndexOrThrow38 = i4;
                                                    columnIndexOrThrow2 = i;
                                                    columnIndexOrThrow14 = columnIndexOrThrow14;
                                                    columnIndexOrThrow20 = columnIndexOrThrow20;
                                                    int i3117 = i12;
                                                    columnIndexOrThrow40 = i9;
                                                    columnIndexOrThrow4 = i6;
                                                    columnIndexOrThrow37 = i22;
                                                    columnIndexOrThrow46 = i19;
                                                    columnIndexOrThrow10 = i18;
                                                    columnIndexOrThrow43 = i15;
                                                    columnIndexOrThrow7 = i3117;
                                                } else {
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i2 = columnIndexOrThrow3;
                                                    i6 = columnIndexOrThrow4;
                                                    i7 = columnIndexOrThrow5;
                                                    i5 = columnIndexOrThrow39;
                                                    i9 = columnIndexOrThrow40;
                                                    i10 = columnIndexOrThrow41;
                                                }
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i8 = columnIndexOrThrow6;
                                                i12 = columnIndexOrThrow7;
                                                i13 = columnIndexOrThrow8;
                                                i11 = columnIndexOrThrow42;
                                                i15 = columnIndexOrThrow43;
                                                i16 = columnIndexOrThrow44;
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i14 = columnIndexOrThrow9;
                                                i18 = columnIndexOrThrow10;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                i17 = columnIndexOrThrow45;
                                                i19 = columnIndexOrThrow46;
                                                i20 = columnIndexOrThrow47;
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                i21 = columnIndexOrThrow48;
                                                long j112 = cursorQuery.getLong(i29);
                                                long j113 = cursorQuery.getLong(i3);
                                                String string2115 = cursorQuery.getString(i4);
                                                if (cursorQuery.isNull(i5)) {
                                                    string = null;
                                                } else {
                                                    string = cursorQuery.getString(i5);
                                                }
                                                String string2116 = cursorQuery.getString(i9);
                                                int i3118 = cursorQuery.getInt(i10);
                                                String string2117 = cursorQuery.getString(i11);
                                                int i3119 = cursorQuery.getInt(i15);
                                                int i31110 = cursorQuery.getInt(i16);
                                                if (cursorQuery.isNull(i17)) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                }
                                                long j114 = cursorQuery.getLong(i19);
                                                if (cursorQuery.isNull(i20)) {
                                                    numValueOf2 = null;
                                                } else {
                                                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                }
                                                if (cursorQuery.isNull(i21)) {
                                                    numValueOf3 = null;
                                                } else {
                                                    numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                }
                                                problemMessage = new ProblemMessage(j112, j113, string2115, string, string2116, i3118, string2117, i3119, i31110, numValueOf, j114, numValueOf2, numValueOf3);
                                                i22 = i3;
                                                arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                anonymousClass20 = this;
                                                columnIndexOrThrow48 = i21;
                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                columnIndexOrThrow = columnIndexOrThrow;
                                                columnIndexOrThrow45 = i17;
                                                columnIndexOrThrow9 = i14;
                                                columnIndexOrThrow42 = i11;
                                                columnIndexOrThrow6 = i8;
                                                columnIndexOrThrow39 = i5;
                                                columnIndexOrThrow3 = i2;
                                                columnIndexOrThrow36 = i29;
                                                columnIndexOrThrow47 = i20;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                columnIndexOrThrow44 = i16;
                                                columnIndexOrThrow8 = i13;
                                                columnIndexOrThrow41 = i10;
                                                columnIndexOrThrow5 = i7;
                                                columnIndexOrThrow38 = i4;
                                                columnIndexOrThrow2 = i;
                                                columnIndexOrThrow14 = columnIndexOrThrow14;
                                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                                int i31111 = i12;
                                                columnIndexOrThrow40 = i9;
                                                columnIndexOrThrow4 = i6;
                                                columnIndexOrThrow37 = i22;
                                                columnIndexOrThrow46 = i19;
                                                columnIndexOrThrow10 = i18;
                                                columnIndexOrThrow43 = i15;
                                                columnIndexOrThrow7 = i31111;
                                            } else {
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i = columnIndexOrThrow2;
                                                i2 = columnIndexOrThrow3;
                                                i6 = columnIndexOrThrow4;
                                                i4 = columnIndexOrThrow38;
                                                i5 = columnIndexOrThrow39;
                                                i9 = columnIndexOrThrow40;
                                            }
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i7 = columnIndexOrThrow5;
                                            i8 = columnIndexOrThrow6;
                                            i12 = columnIndexOrThrow7;
                                            i10 = columnIndexOrThrow41;
                                            i11 = columnIndexOrThrow42;
                                            i15 = columnIndexOrThrow43;
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i13 = columnIndexOrThrow8;
                                            i14 = columnIndexOrThrow9;
                                            i18 = columnIndexOrThrow10;
                                            i16 = columnIndexOrThrow44;
                                            i17 = columnIndexOrThrow45;
                                            i19 = columnIndexOrThrow46;
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i20 = columnIndexOrThrow47;
                                            i21 = columnIndexOrThrow48;
                                            long j115 = cursorQuery.getLong(i29);
                                            long j116 = cursorQuery.getLong(i3);
                                            String string2118 = cursorQuery.getString(i4);
                                            if (cursorQuery.isNull(i5)) {
                                                string = null;
                                            } else {
                                                string = cursorQuery.getString(i5);
                                            }
                                            String string2119 = cursorQuery.getString(i9);
                                            int i31112 = cursorQuery.getInt(i10);
                                            String string21110 = cursorQuery.getString(i11);
                                            int i31113 = cursorQuery.getInt(i15);
                                            int i31114 = cursorQuery.getInt(i16);
                                            if (cursorQuery.isNull(i17)) {
                                                numValueOf = null;
                                            } else {
                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                            }
                                            long j117 = cursorQuery.getLong(i19);
                                            if (cursorQuery.isNull(i20)) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                            }
                                            if (cursorQuery.isNull(i21)) {
                                                numValueOf3 = null;
                                            } else {
                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                            }
                                            problemMessage = new ProblemMessage(j115, j116, string2118, string, string2119, i31112, string21110, i31113, i31114, numValueOf, j117, numValueOf2, numValueOf3);
                                            i22 = i3;
                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                            anonymousClass20 = this;
                                            columnIndexOrThrow48 = i21;
                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                            columnIndexOrThrow = columnIndexOrThrow;
                                            columnIndexOrThrow45 = i17;
                                            columnIndexOrThrow9 = i14;
                                            columnIndexOrThrow42 = i11;
                                            columnIndexOrThrow6 = i8;
                                            columnIndexOrThrow39 = i5;
                                            columnIndexOrThrow3 = i2;
                                            columnIndexOrThrow36 = i29;
                                            columnIndexOrThrow47 = i20;
                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                            columnIndexOrThrow44 = i16;
                                            columnIndexOrThrow8 = i13;
                                            columnIndexOrThrow41 = i10;
                                            columnIndexOrThrow5 = i7;
                                            columnIndexOrThrow38 = i4;
                                            columnIndexOrThrow2 = i;
                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                            int i31115 = i12;
                                            columnIndexOrThrow40 = i9;
                                            columnIndexOrThrow4 = i6;
                                            columnIndexOrThrow37 = i22;
                                            columnIndexOrThrow46 = i19;
                                            columnIndexOrThrow10 = i18;
                                            columnIndexOrThrow43 = i15;
                                            columnIndexOrThrow7 = i31115;
                                        } else {
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i = columnIndexOrThrow2;
                                            i2 = columnIndexOrThrow3;
                                            i3 = columnIndexOrThrow37;
                                            i4 = columnIndexOrThrow38;
                                            i5 = columnIndexOrThrow39;
                                        }
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i6 = columnIndexOrThrow4;
                                        i7 = columnIndexOrThrow5;
                                        i8 = columnIndexOrThrow6;
                                        i9 = columnIndexOrThrow40;
                                        i10 = columnIndexOrThrow41;
                                        i11 = columnIndexOrThrow42;
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i12 = columnIndexOrThrow7;
                                        i13 = columnIndexOrThrow8;
                                        i14 = columnIndexOrThrow9;
                                        i15 = columnIndexOrThrow43;
                                        i16 = columnIndexOrThrow44;
                                        i17 = columnIndexOrThrow45;
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i18 = columnIndexOrThrow10;
                                        i19 = columnIndexOrThrow46;
                                        i20 = columnIndexOrThrow47;
                                        i21 = columnIndexOrThrow48;
                                        long j118 = cursorQuery.getLong(i29);
                                        long j119 = cursorQuery.getLong(i3);
                                        String string21111 = cursorQuery.getString(i4);
                                        if (cursorQuery.isNull(i5)) {
                                            string = null;
                                        } else {
                                            string = cursorQuery.getString(i5);
                                        }
                                        String string21112 = cursorQuery.getString(i9);
                                        int i31116 = cursorQuery.getInt(i10);
                                        String string21113 = cursorQuery.getString(i11);
                                        int i31117 = cursorQuery.getInt(i15);
                                        int i31118 = cursorQuery.getInt(i16);
                                        if (cursorQuery.isNull(i17)) {
                                            numValueOf = null;
                                        } else {
                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                        }
                                        long j1110 = cursorQuery.getLong(i19);
                                        if (cursorQuery.isNull(i20)) {
                                            numValueOf2 = null;
                                        } else {
                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                        }
                                        if (cursorQuery.isNull(i21)) {
                                            numValueOf3 = null;
                                        } else {
                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                        }
                                        problemMessage = new ProblemMessage(j118, j119, string21111, string, string21112, i31116, string21113, i31117, i31118, numValueOf, j1110, numValueOf2, numValueOf3);
                                        i22 = i3;
                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                        anonymousClass20 = this;
                                        columnIndexOrThrow48 = i21;
                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                        columnIndexOrThrow = columnIndexOrThrow;
                                        columnIndexOrThrow45 = i17;
                                        columnIndexOrThrow9 = i14;
                                        columnIndexOrThrow42 = i11;
                                        columnIndexOrThrow6 = i8;
                                        columnIndexOrThrow39 = i5;
                                        columnIndexOrThrow3 = i2;
                                        columnIndexOrThrow36 = i29;
                                        columnIndexOrThrow47 = i20;
                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                        columnIndexOrThrow44 = i16;
                                        columnIndexOrThrow8 = i13;
                                        columnIndexOrThrow41 = i10;
                                        columnIndexOrThrow5 = i7;
                                        columnIndexOrThrow38 = i4;
                                        columnIndexOrThrow2 = i;
                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                        int i31119 = i12;
                                        columnIndexOrThrow40 = i9;
                                        columnIndexOrThrow4 = i6;
                                        columnIndexOrThrow37 = i22;
                                        columnIndexOrThrow46 = i19;
                                        columnIndexOrThrow10 = i18;
                                        columnIndexOrThrow43 = i15;
                                        columnIndexOrThrow7 = i31119;
                                    }
                                    return arrayList;
                                } finally {
                                    cursorQuery.close();
                                }
                            }

                            public void finalize() {
                                roomSQLiteQueryAcquire.release();
                            }
                        });
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public LiveData<List<SolvedProblemWithMessageSummary>> observeSolvedMsgData() {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("\n    SELECT sp.*, pm.*\n    FROM SolvedProblem sp\n    LEFT JOIN problem_message pm\n      ON pm.pm_id = COALESCE(\n        (\n          SELECT MIN(pm2.pm_id)\n          FROM problem_message pm2\n          WHERE pm2.pm_role = 'assistant'\n            AND pm2.pm_question_id = sp.question_id\n            AND pm2.pm_answer_id = (\n              SELECT aa1.answerId FROM answer_attempts aa1\n              WHERE aa1.questionId = sp.question_id\n                AND EXISTS (\n                  SELECT 1 FROM problem_message pmx\n                  WHERE pmx.pm_question_id = aa1.questionId AND pmx.pm_answer_id = aa1.answerId\n                )\n              ORDER BY aa1.createdAt DESC\n              LIMIT 1\n            )\n        ),\n        (\n          SELECT MIN(pm3.pm_id)\n          FROM problem_message pm3\n          WHERE pm3.pm_role = 'assistant'\n            AND pm3.pm_question_id = sp.question_id\n            AND (pm3.pm_answer_id IS NULL OR pm3.pm_answer_id = '')\n        )\n      )\n    ORDER BY sp.timestamp DESC\n LIMIT 50", 0);
                        return this.a.getInvalidationTracker().createLiveData(new String[]{"SolvedProblem", "problem_message", "answer_attempts"}, false, new Callable<List<SolvedProblemWithMessageSummary>>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.19
                            /* JADX WARN: Code duplicated, block: B:199:0x05b7  */
                            /* JADX WARN: Code duplicated, block: B:200:0x05ba A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:203:0x05da  */
                            /* JADX WARN: Code duplicated, block: B:204:0x05dd A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:207:0x05f1  */
                            /* JADX WARN: Code duplicated, block: B:208:0x05f4 A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            /* JADX WARN: Code duplicated, block: B:211:0x0604  */
                            /* JADX WARN: Code duplicated, block: B:212:0x0607 A[Catch: all -> 0x0517, TryCatch #0 {all -> 0x0517, blocks: (B:3:0x0010, B:4:0x0188, B:6:0x018e, B:10:0x01a1, B:14:0x01b0, B:18:0x01c3, B:22:0x01d2, B:26:0x01e1, B:30:0x01f1, B:34:0x020a, B:38:0x021d, B:49:0x0241, B:53:0x0250, B:57:0x0263, B:61:0x0276, B:72:0x02a5, B:76:0x02bc, B:80:0x02d3, B:84:0x02ee, B:88:0x0305, B:92:0x031c, B:96:0x0332, B:100:0x0351, B:111:0x0380, B:115:0x0397, B:126:0x03c6, B:137:0x03f5, B:141:0x0410, B:145:0x0427, B:149:0x043e, B:153:0x0459, B:155:0x0496, B:157:0x04a0, B:159:0x04aa, B:161:0x04b4, B:163:0x04be, B:165:0x04c8, B:167:0x04d2, B:169:0x04dc, B:171:0x04e6, B:173:0x04f0, B:175:0x04fa, B:177:0x0504, B:197:0x05a5, B:201:0x05c0, B:205:0x05e7, B:209:0x05fe, B:213:0x0611, B:214:0x061e, B:212:0x0607, B:208:0x05f4, B:204:0x05dd, B:200:0x05ba, B:152:0x044b, B:148:0x0434, B:144:0x041d, B:140:0x0402, B:132:0x03e0, B:136:0x03eb, B:129:0x03cf, B:121:0x03b1, B:125:0x03bc, B:118:0x03a0, B:114:0x038d, B:106:0x036b, B:110:0x0376, B:103:0x035a, B:99:0x0349, B:95:0x0328, B:91:0x0312, B:87:0x02fb, B:83:0x02e0, B:79:0x02c9, B:75:0x02b2, B:67:0x0290, B:71:0x029b, B:64:0x027f, B:60:0x026e, B:56:0x025b, B:52:0x024a, B:44:0x0232, B:48:0x023b, B:41:0x0225, B:37:0x0213, B:33:0x0204, B:29:0x01eb, B:25:0x01db, B:21:0x01cc, B:17:0x01b9, B:13:0x01aa, B:9:0x019b), top: B:220:0x0010 }] */
                            @Override // java.util.concurrent.Callable
                            @Nullable
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public List<SolvedProblemWithMessageSummary> call() throws Exception {
                                Boolean boolValueOf;
                                Boolean boolValueOf2;
                                Boolean boolValueOf3;
                                Boolean boolValueOf4;
                                Boolean boolValueOf5;
                                int i;
                                int i2;
                                int i3;
                                int i4;
                                int i5;
                                int i6;
                                int i7;
                                int i8;
                                int i9;
                                int i10;
                                int i11;
                                int i12;
                                int i13;
                                int i14;
                                int i15;
                                int i16;
                                int i17;
                                int i18;
                                int i19;
                                int i20;
                                int i21;
                                int i22;
                                ProblemMessage problemMessage;
                                String string;
                                Integer numValueOf;
                                Integer numValueOf2;
                                Integer numValueOf3;
                                AnonymousClass19 anonymousClass19 = this;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_id");
                                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subject");
                                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "image_path");
                                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "solvelyTime");
                                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "request_id");
                                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "answer");
                                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_text");
                                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "status");
                                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unread");
                                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_tag");
                                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "graph_desc");
                                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feedback");
                                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isStream");
                                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "picture_key");
                                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "stream_content");
                                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, V9EventType.ContentSection.QUESTION_TYPE);
                                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionCategory");
                                    int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "realSubject");
                                    int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "subType");
                                    int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "language");
                                    int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isImageSolve");
                                    int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "api_version");
                                    int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_graph");
                                    int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_code_graph");
                                    int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "auto_rotate_degrees");
                                    int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_image_urls");
                                    int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_local_paths");
                                    int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "multi_photo_count");
                                    int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "question_render_protocol");
                                    int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_status");
                                    int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_url");
                                    int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_video_cover_url");
                                    int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_image_status");
                                    int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "html_images");
                                    int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_id");
                                    int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_conversationId");
                                    int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_question_id");
                                    int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_answer_id");
                                    int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_content");
                                    int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_msgType");
                                    int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_role");
                                    int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_status");
                                    int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_localStatus");
                                    int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_command");
                                    int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_timestamp");
                                    int columnIndexOrThrow47 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_feedback");
                                    int columnIndexOrThrow48 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pm_view_length");
                                    int i23 = columnIndexOrThrow13;
                                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                    while (cursorQuery.moveToNext()) {
                                        String string2 = cursorQuery.getString(columnIndexOrThrow);
                                        String string3 = cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2);
                                        String string4 = cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3);
                                        Long lValueOf = cursorQuery.isNull(columnIndexOrThrow4) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow4));
                                        String string5 = cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5);
                                        String string6 = cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6);
                                        List<String> listStringToList = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                                        String string7 = cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8);
                                        Integer numValueOf4 = cursorQuery.isNull(columnIndexOrThrow9) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow9));
                                        Integer numValueOf5 = cursorQuery.isNull(columnIndexOrThrow10) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow10));
                                        if (numValueOf5 == null) {
                                            boolValueOf = null;
                                        } else {
                                            boolValueOf = Boolean.valueOf(numValueOf5.intValue() != 0);
                                        }
                                        String string8 = cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11);
                                        String string9 = cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12);
                                        String string10 = cursorQuery.isNull(i23) ? null : cursorQuery.getString(i23);
                                        Integer numValueOf6 = cursorQuery.isNull(columnIndexOrThrow14) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow14));
                                        if (numValueOf6 == null) {
                                            boolValueOf2 = null;
                                        } else {
                                            boolValueOf2 = Boolean.valueOf(numValueOf6.intValue() != 0);
                                        }
                                        String string11 = cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15);
                                        String string12 = cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16);
                                        Integer numValueOf7 = cursorQuery.isNull(columnIndexOrThrow17) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow17));
                                        String string13 = cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18);
                                        String string14 = cursorQuery.isNull(columnIndexOrThrow19) ? null : cursorQuery.getString(columnIndexOrThrow19);
                                        List<String> listStringToList2 = SolvedProblemDao_Impl.this.c.stringToList(cursorQuery.isNull(columnIndexOrThrow20) ? null : cursorQuery.getString(columnIndexOrThrow20));
                                        columnIndexOrThrow21 = columnIndexOrThrow21;
                                        String string15 = cursorQuery.isNull(columnIndexOrThrow21) ? null : cursorQuery.getString(columnIndexOrThrow21);
                                        Integer numValueOf8 = cursorQuery.isNull(columnIndexOrThrow22) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow22));
                                        if (numValueOf8 == null) {
                                            boolValueOf3 = null;
                                        } else {
                                            boolValueOf3 = Boolean.valueOf(numValueOf8.intValue() != 0);
                                        }
                                        String string16 = cursorQuery.isNull(columnIndexOrThrow23) ? null : cursorQuery.getString(columnIndexOrThrow23);
                                        Integer numValueOf9 = cursorQuery.isNull(columnIndexOrThrow24) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow24));
                                        if (numValueOf9 == null) {
                                            boolValueOf4 = null;
                                        } else {
                                            boolValueOf4 = Boolean.valueOf(numValueOf9.intValue() != 0);
                                        }
                                        Integer numValueOf10 = cursorQuery.isNull(columnIndexOrThrow25) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow25));
                                        if (numValueOf10 == null) {
                                            boolValueOf5 = null;
                                        } else {
                                            boolValueOf5 = Boolean.valueOf(numValueOf10.intValue() != 0);
                                        }
                                        Integer numValueOf11 = cursorQuery.isNull(columnIndexOrThrow26) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow26));
                                        String string17 = cursorQuery.isNull(columnIndexOrThrow27) ? null : cursorQuery.getString(columnIndexOrThrow27);
                                        String string18 = cursorQuery.isNull(columnIndexOrThrow28) ? null : cursorQuery.getString(columnIndexOrThrow28);
                                        Integer numValueOf12 = cursorQuery.isNull(columnIndexOrThrow29) ? null : Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow29));
                                        String string19 = cursorQuery.getString(columnIndexOrThrow30);
                                        columnIndexOrThrow30 = columnIndexOrThrow30;
                                        int i24 = columnIndexOrThrow31;
                                        String string20 = cursorQuery.getString(i24);
                                        columnIndexOrThrow31 = i24;
                                        int i25 = columnIndexOrThrow32;
                                        String string21 = cursorQuery.getString(i25);
                                        columnIndexOrThrow32 = i25;
                                        int i26 = columnIndexOrThrow33;
                                        String string22 = cursorQuery.getString(i26);
                                        columnIndexOrThrow33 = i26;
                                        int i27 = columnIndexOrThrow34;
                                        String string23 = cursorQuery.getString(i27);
                                        columnIndexOrThrow34 = i27;
                                        int i28 = columnIndexOrThrow35;
                                        columnIndexOrThrow35 = i28;
                                        SolvedProblem solvedProblem = new SolvedProblem(string2, string3, string4, lValueOf, string5, string6, listStringToList, string7, numValueOf4, boolValueOf, string8, string9, string10, boolValueOf2, string11, string12, numValueOf7, string13, string14, listStringToList2, string15, boolValueOf3, string16, boolValueOf4, boolValueOf5, numValueOf11, string17, string18, numValueOf12, string19, string20, string21, string22, string23, cursorQuery.getString(i28));
                                        int i29 = columnIndexOrThrow36;
                                        if (cursorQuery.isNull(i29)) {
                                            i3 = columnIndexOrThrow37;
                                            if (cursorQuery.isNull(i3)) {
                                                i = columnIndexOrThrow2;
                                                i4 = columnIndexOrThrow38;
                                                if (cursorQuery.isNull(i4)) {
                                                    i2 = columnIndexOrThrow3;
                                                    i5 = columnIndexOrThrow39;
                                                    if (cursorQuery.isNull(i5)) {
                                                        i6 = columnIndexOrThrow4;
                                                        i9 = columnIndexOrThrow40;
                                                        if (cursorQuery.isNull(i9)) {
                                                            i7 = columnIndexOrThrow5;
                                                            i10 = columnIndexOrThrow41;
                                                            if (cursorQuery.isNull(i10)) {
                                                                i8 = columnIndexOrThrow6;
                                                                i11 = columnIndexOrThrow42;
                                                                if (cursorQuery.isNull(i11)) {
                                                                    i12 = columnIndexOrThrow7;
                                                                    i15 = columnIndexOrThrow43;
                                                                    if (cursorQuery.isNull(i15)) {
                                                                        i13 = columnIndexOrThrow8;
                                                                        i16 = columnIndexOrThrow44;
                                                                        if (cursorQuery.isNull(i16)) {
                                                                            i14 = columnIndexOrThrow9;
                                                                            i17 = columnIndexOrThrow45;
                                                                            if (cursorQuery.isNull(i17)) {
                                                                                i18 = columnIndexOrThrow10;
                                                                                i19 = columnIndexOrThrow46;
                                                                                if (cursorQuery.isNull(i19)) {
                                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                                    i20 = columnIndexOrThrow47;
                                                                                    if (cursorQuery.isNull(i20)) {
                                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                                        i21 = columnIndexOrThrow48;
                                                                                        if (cursorQuery.isNull(i21)) {
                                                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                                            i22 = i3;
                                                                                            problemMessage = null;
                                                                                        } else {
                                                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                                            long j = cursorQuery.getLong(i29);
                                                                                            long j2 = cursorQuery.getLong(i3);
                                                                                            String string24 = cursorQuery.getString(i4);
                                                                                            if (cursorQuery.isNull(i5)) {
                                                                                                string = null;
                                                                                            } else {
                                                                                                string = cursorQuery.getString(i5);
                                                                                            }
                                                                                            String string25 = cursorQuery.getString(i9);
                                                                                            int i30 = cursorQuery.getInt(i10);
                                                                                            String string26 = cursorQuery.getString(i11);
                                                                                            int i31 = cursorQuery.getInt(i15);
                                                                                            int i32 = cursorQuery.getInt(i16);
                                                                                            if (cursorQuery.isNull(i17)) {
                                                                                                numValueOf = null;
                                                                                            } else {
                                                                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                                            }
                                                                                            long j3 = cursorQuery.getLong(i19);
                                                                                            if (cursorQuery.isNull(i20)) {
                                                                                                numValueOf2 = null;
                                                                                            } else {
                                                                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                                            }
                                                                                            if (cursorQuery.isNull(i21)) {
                                                                                                numValueOf3 = null;
                                                                                            } else {
                                                                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                                            }
                                                                                            problemMessage = new ProblemMessage(j, j2, string24, string, string25, i30, string26, i31, i32, numValueOf, j3, numValueOf2, numValueOf3);
                                                                                            i22 = i3;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                            anonymousClass19 = this;
                                                                            columnIndexOrThrow48 = i21;
                                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                            columnIndexOrThrow = columnIndexOrThrow;
                                                                            columnIndexOrThrow45 = i17;
                                                                            columnIndexOrThrow9 = i14;
                                                                            columnIndexOrThrow42 = i11;
                                                                            columnIndexOrThrow6 = i8;
                                                                            columnIndexOrThrow39 = i5;
                                                                            columnIndexOrThrow3 = i2;
                                                                            columnIndexOrThrow36 = i29;
                                                                            columnIndexOrThrow47 = i20;
                                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                            columnIndexOrThrow44 = i16;
                                                                            columnIndexOrThrow8 = i13;
                                                                            columnIndexOrThrow41 = i10;
                                                                            columnIndexOrThrow5 = i7;
                                                                            columnIndexOrThrow38 = i4;
                                                                            columnIndexOrThrow2 = i;
                                                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                            int i33 = i12;
                                                                            columnIndexOrThrow40 = i9;
                                                                            columnIndexOrThrow4 = i6;
                                                                            columnIndexOrThrow37 = i22;
                                                                            columnIndexOrThrow46 = i19;
                                                                            columnIndexOrThrow10 = i18;
                                                                            columnIndexOrThrow43 = i15;
                                                                            columnIndexOrThrow7 = i33;
                                                                        }
                                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                        i21 = columnIndexOrThrow48;
                                                                        long j4 = cursorQuery.getLong(i29);
                                                                        long j5 = cursorQuery.getLong(i3);
                                                                        String string27 = cursorQuery.getString(i4);
                                                                        if (cursorQuery.isNull(i5)) {
                                                                            string = null;
                                                                        } else {
                                                                            string = cursorQuery.getString(i5);
                                                                        }
                                                                        String string28 = cursorQuery.getString(i9);
                                                                        int i34 = cursorQuery.getInt(i10);
                                                                        String string29 = cursorQuery.getString(i11);
                                                                        int i35 = cursorQuery.getInt(i15);
                                                                        int i36 = cursorQuery.getInt(i16);
                                                                        if (cursorQuery.isNull(i17)) {
                                                                            numValueOf = null;
                                                                        } else {
                                                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                        }
                                                                        long j6 = cursorQuery.getLong(i19);
                                                                        if (cursorQuery.isNull(i20)) {
                                                                            numValueOf2 = null;
                                                                        } else {
                                                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                        }
                                                                        if (cursorQuery.isNull(i21)) {
                                                                            numValueOf3 = null;
                                                                        } else {
                                                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                        }
                                                                        problemMessage = new ProblemMessage(j4, j5, string27, string, string28, i34, string29, i35, i36, numValueOf, j6, numValueOf2, numValueOf3);
                                                                        i22 = i3;
                                                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                        anonymousClass19 = this;
                                                                        columnIndexOrThrow48 = i21;
                                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                        columnIndexOrThrow = columnIndexOrThrow;
                                                                        columnIndexOrThrow45 = i17;
                                                                        columnIndexOrThrow9 = i14;
                                                                        columnIndexOrThrow42 = i11;
                                                                        columnIndexOrThrow6 = i8;
                                                                        columnIndexOrThrow39 = i5;
                                                                        columnIndexOrThrow3 = i2;
                                                                        columnIndexOrThrow36 = i29;
                                                                        columnIndexOrThrow47 = i20;
                                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                        columnIndexOrThrow44 = i16;
                                                                        columnIndexOrThrow8 = i13;
                                                                        columnIndexOrThrow41 = i10;
                                                                        columnIndexOrThrow5 = i7;
                                                                        columnIndexOrThrow38 = i4;
                                                                        columnIndexOrThrow2 = i;
                                                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                        int i37 = i12;
                                                                        columnIndexOrThrow40 = i9;
                                                                        columnIndexOrThrow4 = i6;
                                                                        columnIndexOrThrow37 = i22;
                                                                        columnIndexOrThrow46 = i19;
                                                                        columnIndexOrThrow10 = i18;
                                                                        columnIndexOrThrow43 = i15;
                                                                        columnIndexOrThrow7 = i37;
                                                                    }
                                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                    i20 = columnIndexOrThrow47;
                                                                    i21 = columnIndexOrThrow48;
                                                                    long j7 = cursorQuery.getLong(i29);
                                                                    long j8 = cursorQuery.getLong(i3);
                                                                    String string210 = cursorQuery.getString(i4);
                                                                    if (cursorQuery.isNull(i5)) {
                                                                        string = null;
                                                                    } else {
                                                                        string = cursorQuery.getString(i5);
                                                                    }
                                                                    String string211 = cursorQuery.getString(i9);
                                                                    int i38 = cursorQuery.getInt(i10);
                                                                    String string212 = cursorQuery.getString(i11);
                                                                    int i39 = cursorQuery.getInt(i15);
                                                                    int i310 = cursorQuery.getInt(i16);
                                                                    if (cursorQuery.isNull(i17)) {
                                                                        numValueOf = null;
                                                                    } else {
                                                                        numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                    }
                                                                    long j9 = cursorQuery.getLong(i19);
                                                                    if (cursorQuery.isNull(i20)) {
                                                                        numValueOf2 = null;
                                                                    } else {
                                                                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                    }
                                                                    if (cursorQuery.isNull(i21)) {
                                                                        numValueOf3 = null;
                                                                    } else {
                                                                        numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                    }
                                                                    problemMessage = new ProblemMessage(j7, j8, string210, string, string211, i38, string212, i39, i310, numValueOf, j9, numValueOf2, numValueOf3);
                                                                    i22 = i3;
                                                                    arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                    anonymousClass19 = this;
                                                                    columnIndexOrThrow48 = i21;
                                                                    columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                    columnIndexOrThrow = columnIndexOrThrow;
                                                                    columnIndexOrThrow45 = i17;
                                                                    columnIndexOrThrow9 = i14;
                                                                    columnIndexOrThrow42 = i11;
                                                                    columnIndexOrThrow6 = i8;
                                                                    columnIndexOrThrow39 = i5;
                                                                    columnIndexOrThrow3 = i2;
                                                                    columnIndexOrThrow36 = i29;
                                                                    columnIndexOrThrow47 = i20;
                                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                    columnIndexOrThrow44 = i16;
                                                                    columnIndexOrThrow8 = i13;
                                                                    columnIndexOrThrow41 = i10;
                                                                    columnIndexOrThrow5 = i7;
                                                                    columnIndexOrThrow38 = i4;
                                                                    columnIndexOrThrow2 = i;
                                                                    columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                    columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                    int i311 = i12;
                                                                    columnIndexOrThrow40 = i9;
                                                                    columnIndexOrThrow4 = i6;
                                                                    columnIndexOrThrow37 = i22;
                                                                    columnIndexOrThrow46 = i19;
                                                                    columnIndexOrThrow10 = i18;
                                                                    columnIndexOrThrow43 = i15;
                                                                    columnIndexOrThrow7 = i311;
                                                                }
                                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                                i18 = columnIndexOrThrow10;
                                                                i19 = columnIndexOrThrow46;
                                                                i20 = columnIndexOrThrow47;
                                                                i21 = columnIndexOrThrow48;
                                                                long j10 = cursorQuery.getLong(i29);
                                                                long j11 = cursorQuery.getLong(i3);
                                                                String string213 = cursorQuery.getString(i4);
                                                                if (cursorQuery.isNull(i5)) {
                                                                    string = null;
                                                                } else {
                                                                    string = cursorQuery.getString(i5);
                                                                }
                                                                String string214 = cursorQuery.getString(i9);
                                                                int i312 = cursorQuery.getInt(i10);
                                                                String string215 = cursorQuery.getString(i11);
                                                                int i313 = cursorQuery.getInt(i15);
                                                                int i314 = cursorQuery.getInt(i16);
                                                                if (cursorQuery.isNull(i17)) {
                                                                    numValueOf = null;
                                                                } else {
                                                                    numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                                }
                                                                long j12 = cursorQuery.getLong(i19);
                                                                if (cursorQuery.isNull(i20)) {
                                                                    numValueOf2 = null;
                                                                } else {
                                                                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                                }
                                                                if (cursorQuery.isNull(i21)) {
                                                                    numValueOf3 = null;
                                                                } else {
                                                                    numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                                }
                                                                problemMessage = new ProblemMessage(j10, j11, string213, string, string214, i312, string215, i313, i314, numValueOf, j12, numValueOf2, numValueOf3);
                                                                i22 = i3;
                                                                arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                                anonymousClass19 = this;
                                                                columnIndexOrThrow48 = i21;
                                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                                columnIndexOrThrow = columnIndexOrThrow;
                                                                columnIndexOrThrow45 = i17;
                                                                columnIndexOrThrow9 = i14;
                                                                columnIndexOrThrow42 = i11;
                                                                columnIndexOrThrow6 = i8;
                                                                columnIndexOrThrow39 = i5;
                                                                columnIndexOrThrow3 = i2;
                                                                columnIndexOrThrow36 = i29;
                                                                columnIndexOrThrow47 = i20;
                                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                                columnIndexOrThrow44 = i16;
                                                                columnIndexOrThrow8 = i13;
                                                                columnIndexOrThrow41 = i10;
                                                                columnIndexOrThrow5 = i7;
                                                                columnIndexOrThrow38 = i4;
                                                                columnIndexOrThrow2 = i;
                                                                columnIndexOrThrow14 = columnIndexOrThrow14;
                                                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                                                int i315 = i12;
                                                                columnIndexOrThrow40 = i9;
                                                                columnIndexOrThrow4 = i6;
                                                                columnIndexOrThrow37 = i22;
                                                                columnIndexOrThrow46 = i19;
                                                                columnIndexOrThrow10 = i18;
                                                                columnIndexOrThrow43 = i15;
                                                                columnIndexOrThrow7 = i315;
                                                            }
                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                            i14 = columnIndexOrThrow9;
                                                            i18 = columnIndexOrThrow10;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            i17 = columnIndexOrThrow45;
                                                            i19 = columnIndexOrThrow46;
                                                            i20 = columnIndexOrThrow47;
                                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                            i21 = columnIndexOrThrow48;
                                                            long j13 = cursorQuery.getLong(i29);
                                                            long j14 = cursorQuery.getLong(i3);
                                                            String string216 = cursorQuery.getString(i4);
                                                            if (cursorQuery.isNull(i5)) {
                                                                string = null;
                                                            } else {
                                                                string = cursorQuery.getString(i5);
                                                            }
                                                            String string217 = cursorQuery.getString(i9);
                                                            int i316 = cursorQuery.getInt(i10);
                                                            String string218 = cursorQuery.getString(i11);
                                                            int i317 = cursorQuery.getInt(i15);
                                                            int i318 = cursorQuery.getInt(i16);
                                                            if (cursorQuery.isNull(i17)) {
                                                                numValueOf = null;
                                                            } else {
                                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                            }
                                                            long j15 = cursorQuery.getLong(i19);
                                                            if (cursorQuery.isNull(i20)) {
                                                                numValueOf2 = null;
                                                            } else {
                                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                            }
                                                            if (cursorQuery.isNull(i21)) {
                                                                numValueOf3 = null;
                                                            } else {
                                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                            }
                                                            problemMessage = new ProblemMessage(j13, j14, string216, string, string217, i316, string218, i317, i318, numValueOf, j15, numValueOf2, numValueOf3);
                                                            i22 = i3;
                                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                            anonymousClass19 = this;
                                                            columnIndexOrThrow48 = i21;
                                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                                            columnIndexOrThrow = columnIndexOrThrow;
                                                            columnIndexOrThrow45 = i17;
                                                            columnIndexOrThrow9 = i14;
                                                            columnIndexOrThrow42 = i11;
                                                            columnIndexOrThrow6 = i8;
                                                            columnIndexOrThrow39 = i5;
                                                            columnIndexOrThrow3 = i2;
                                                            columnIndexOrThrow36 = i29;
                                                            columnIndexOrThrow47 = i20;
                                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                                            columnIndexOrThrow44 = i16;
                                                            columnIndexOrThrow8 = i13;
                                                            columnIndexOrThrow41 = i10;
                                                            columnIndexOrThrow5 = i7;
                                                            columnIndexOrThrow38 = i4;
                                                            columnIndexOrThrow2 = i;
                                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                                            int i319 = i12;
                                                            columnIndexOrThrow40 = i9;
                                                            columnIndexOrThrow4 = i6;
                                                            columnIndexOrThrow37 = i22;
                                                            columnIndexOrThrow46 = i19;
                                                            columnIndexOrThrow10 = i18;
                                                            columnIndexOrThrow43 = i15;
                                                            columnIndexOrThrow7 = i319;
                                                        }
                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                        i13 = columnIndexOrThrow8;
                                                        i14 = columnIndexOrThrow9;
                                                        i18 = columnIndexOrThrow10;
                                                        i16 = columnIndexOrThrow44;
                                                        i17 = columnIndexOrThrow45;
                                                        i19 = columnIndexOrThrow46;
                                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                                        i20 = columnIndexOrThrow47;
                                                        i21 = columnIndexOrThrow48;
                                                        long j16 = cursorQuery.getLong(i29);
                                                        long j17 = cursorQuery.getLong(i3);
                                                        String string219 = cursorQuery.getString(i4);
                                                        if (cursorQuery.isNull(i5)) {
                                                            string = null;
                                                        } else {
                                                            string = cursorQuery.getString(i5);
                                                        }
                                                        String string2110 = cursorQuery.getString(i9);
                                                        int i3110 = cursorQuery.getInt(i10);
                                                        String string2111 = cursorQuery.getString(i11);
                                                        int i3111 = cursorQuery.getInt(i15);
                                                        int i3112 = cursorQuery.getInt(i16);
                                                        if (cursorQuery.isNull(i17)) {
                                                            numValueOf = null;
                                                        } else {
                                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                        }
                                                        long j18 = cursorQuery.getLong(i19);
                                                        if (cursorQuery.isNull(i20)) {
                                                            numValueOf2 = null;
                                                        } else {
                                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                        }
                                                        if (cursorQuery.isNull(i21)) {
                                                            numValueOf3 = null;
                                                        } else {
                                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                        }
                                                        problemMessage = new ProblemMessage(j16, j17, string219, string, string2110, i3110, string2111, i3111, i3112, numValueOf, j18, numValueOf2, numValueOf3);
                                                        i22 = i3;
                                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                        anonymousClass19 = this;
                                                        columnIndexOrThrow48 = i21;
                                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                                        columnIndexOrThrow = columnIndexOrThrow;
                                                        columnIndexOrThrow45 = i17;
                                                        columnIndexOrThrow9 = i14;
                                                        columnIndexOrThrow42 = i11;
                                                        columnIndexOrThrow6 = i8;
                                                        columnIndexOrThrow39 = i5;
                                                        columnIndexOrThrow3 = i2;
                                                        columnIndexOrThrow36 = i29;
                                                        columnIndexOrThrow47 = i20;
                                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                                        columnIndexOrThrow44 = i16;
                                                        columnIndexOrThrow8 = i13;
                                                        columnIndexOrThrow41 = i10;
                                                        columnIndexOrThrow5 = i7;
                                                        columnIndexOrThrow38 = i4;
                                                        columnIndexOrThrow2 = i;
                                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                                        int i3113 = i12;
                                                        columnIndexOrThrow40 = i9;
                                                        columnIndexOrThrow4 = i6;
                                                        columnIndexOrThrow37 = i22;
                                                        columnIndexOrThrow46 = i19;
                                                        columnIndexOrThrow10 = i18;
                                                        columnIndexOrThrow43 = i15;
                                                        columnIndexOrThrow7 = i3113;
                                                    }
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i12 = columnIndexOrThrow7;
                                                    i13 = columnIndexOrThrow8;
                                                    i14 = columnIndexOrThrow9;
                                                    i15 = columnIndexOrThrow43;
                                                    i16 = columnIndexOrThrow44;
                                                    i17 = columnIndexOrThrow45;
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i18 = columnIndexOrThrow10;
                                                    i19 = columnIndexOrThrow46;
                                                    i20 = columnIndexOrThrow47;
                                                    i21 = columnIndexOrThrow48;
                                                    long j19 = cursorQuery.getLong(i29);
                                                    long j110 = cursorQuery.getLong(i3);
                                                    String string2112 = cursorQuery.getString(i4);
                                                    if (cursorQuery.isNull(i5)) {
                                                        string = null;
                                                    } else {
                                                        string = cursorQuery.getString(i5);
                                                    }
                                                    String string2113 = cursorQuery.getString(i9);
                                                    int i3114 = cursorQuery.getInt(i10);
                                                    String string2114 = cursorQuery.getString(i11);
                                                    int i3115 = cursorQuery.getInt(i15);
                                                    int i3116 = cursorQuery.getInt(i16);
                                                    if (cursorQuery.isNull(i17)) {
                                                        numValueOf = null;
                                                    } else {
                                                        numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                    }
                                                    long j111 = cursorQuery.getLong(i19);
                                                    if (cursorQuery.isNull(i20)) {
                                                        numValueOf2 = null;
                                                    } else {
                                                        numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                    }
                                                    if (cursorQuery.isNull(i21)) {
                                                        numValueOf3 = null;
                                                    } else {
                                                        numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                    }
                                                    problemMessage = new ProblemMessage(j19, j110, string2112, string, string2113, i3114, string2114, i3115, i3116, numValueOf, j111, numValueOf2, numValueOf3);
                                                    i22 = i3;
                                                    arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                    anonymousClass19 = this;
                                                    columnIndexOrThrow48 = i21;
                                                    columnIndexOrThrow12 = columnIndexOrThrow12;
                                                    columnIndexOrThrow = columnIndexOrThrow;
                                                    columnIndexOrThrow45 = i17;
                                                    columnIndexOrThrow9 = i14;
                                                    columnIndexOrThrow42 = i11;
                                                    columnIndexOrThrow6 = i8;
                                                    columnIndexOrThrow39 = i5;
                                                    columnIndexOrThrow3 = i2;
                                                    columnIndexOrThrow36 = i29;
                                                    columnIndexOrThrow47 = i20;
                                                    columnIndexOrThrow11 = columnIndexOrThrow11;
                                                    columnIndexOrThrow44 = i16;
                                                    columnIndexOrThrow8 = i13;
                                                    columnIndexOrThrow41 = i10;
                                                    columnIndexOrThrow5 = i7;
                                                    columnIndexOrThrow38 = i4;
                                                    columnIndexOrThrow2 = i;
                                                    columnIndexOrThrow14 = columnIndexOrThrow14;
                                                    columnIndexOrThrow20 = columnIndexOrThrow20;
                                                    int i3117 = i12;
                                                    columnIndexOrThrow40 = i9;
                                                    columnIndexOrThrow4 = i6;
                                                    columnIndexOrThrow37 = i22;
                                                    columnIndexOrThrow46 = i19;
                                                    columnIndexOrThrow10 = i18;
                                                    columnIndexOrThrow43 = i15;
                                                    columnIndexOrThrow7 = i3117;
                                                } else {
                                                    columnIndexOrThrow22 = columnIndexOrThrow22;
                                                    i2 = columnIndexOrThrow3;
                                                    i6 = columnIndexOrThrow4;
                                                    i7 = columnIndexOrThrow5;
                                                    i5 = columnIndexOrThrow39;
                                                    i9 = columnIndexOrThrow40;
                                                    i10 = columnIndexOrThrow41;
                                                }
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i8 = columnIndexOrThrow6;
                                                i12 = columnIndexOrThrow7;
                                                i13 = columnIndexOrThrow8;
                                                i11 = columnIndexOrThrow42;
                                                i15 = columnIndexOrThrow43;
                                                i16 = columnIndexOrThrow44;
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i14 = columnIndexOrThrow9;
                                                i18 = columnIndexOrThrow10;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                i17 = columnIndexOrThrow45;
                                                i19 = columnIndexOrThrow46;
                                                i20 = columnIndexOrThrow47;
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                i21 = columnIndexOrThrow48;
                                                long j112 = cursorQuery.getLong(i29);
                                                long j113 = cursorQuery.getLong(i3);
                                                String string2115 = cursorQuery.getString(i4);
                                                if (cursorQuery.isNull(i5)) {
                                                    string = null;
                                                } else {
                                                    string = cursorQuery.getString(i5);
                                                }
                                                String string2116 = cursorQuery.getString(i9);
                                                int i3118 = cursorQuery.getInt(i10);
                                                String string2117 = cursorQuery.getString(i11);
                                                int i3119 = cursorQuery.getInt(i15);
                                                int i31110 = cursorQuery.getInt(i16);
                                                if (cursorQuery.isNull(i17)) {
                                                    numValueOf = null;
                                                } else {
                                                    numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                                }
                                                long j114 = cursorQuery.getLong(i19);
                                                if (cursorQuery.isNull(i20)) {
                                                    numValueOf2 = null;
                                                } else {
                                                    numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                                }
                                                if (cursorQuery.isNull(i21)) {
                                                    numValueOf3 = null;
                                                } else {
                                                    numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                                }
                                                problemMessage = new ProblemMessage(j112, j113, string2115, string, string2116, i3118, string2117, i3119, i31110, numValueOf, j114, numValueOf2, numValueOf3);
                                                i22 = i3;
                                                arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                                anonymousClass19 = this;
                                                columnIndexOrThrow48 = i21;
                                                columnIndexOrThrow12 = columnIndexOrThrow12;
                                                columnIndexOrThrow = columnIndexOrThrow;
                                                columnIndexOrThrow45 = i17;
                                                columnIndexOrThrow9 = i14;
                                                columnIndexOrThrow42 = i11;
                                                columnIndexOrThrow6 = i8;
                                                columnIndexOrThrow39 = i5;
                                                columnIndexOrThrow3 = i2;
                                                columnIndexOrThrow36 = i29;
                                                columnIndexOrThrow47 = i20;
                                                columnIndexOrThrow11 = columnIndexOrThrow11;
                                                columnIndexOrThrow44 = i16;
                                                columnIndexOrThrow8 = i13;
                                                columnIndexOrThrow41 = i10;
                                                columnIndexOrThrow5 = i7;
                                                columnIndexOrThrow38 = i4;
                                                columnIndexOrThrow2 = i;
                                                columnIndexOrThrow14 = columnIndexOrThrow14;
                                                columnIndexOrThrow20 = columnIndexOrThrow20;
                                                int i31111 = i12;
                                                columnIndexOrThrow40 = i9;
                                                columnIndexOrThrow4 = i6;
                                                columnIndexOrThrow37 = i22;
                                                columnIndexOrThrow46 = i19;
                                                columnIndexOrThrow10 = i18;
                                                columnIndexOrThrow43 = i15;
                                                columnIndexOrThrow7 = i31111;
                                            } else {
                                                columnIndexOrThrow22 = columnIndexOrThrow22;
                                                i = columnIndexOrThrow2;
                                                i2 = columnIndexOrThrow3;
                                                i6 = columnIndexOrThrow4;
                                                i4 = columnIndexOrThrow38;
                                                i5 = columnIndexOrThrow39;
                                                i9 = columnIndexOrThrow40;
                                            }
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i7 = columnIndexOrThrow5;
                                            i8 = columnIndexOrThrow6;
                                            i12 = columnIndexOrThrow7;
                                            i10 = columnIndexOrThrow41;
                                            i11 = columnIndexOrThrow42;
                                            i15 = columnIndexOrThrow43;
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i13 = columnIndexOrThrow8;
                                            i14 = columnIndexOrThrow9;
                                            i18 = columnIndexOrThrow10;
                                            i16 = columnIndexOrThrow44;
                                            i17 = columnIndexOrThrow45;
                                            i19 = columnIndexOrThrow46;
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i20 = columnIndexOrThrow47;
                                            i21 = columnIndexOrThrow48;
                                            long j115 = cursorQuery.getLong(i29);
                                            long j116 = cursorQuery.getLong(i3);
                                            String string2118 = cursorQuery.getString(i4);
                                            if (cursorQuery.isNull(i5)) {
                                                string = null;
                                            } else {
                                                string = cursorQuery.getString(i5);
                                            }
                                            String string2119 = cursorQuery.getString(i9);
                                            int i31112 = cursorQuery.getInt(i10);
                                            String string21110 = cursorQuery.getString(i11);
                                            int i31113 = cursorQuery.getInt(i15);
                                            int i31114 = cursorQuery.getInt(i16);
                                            if (cursorQuery.isNull(i17)) {
                                                numValueOf = null;
                                            } else {
                                                numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                            }
                                            long j117 = cursorQuery.getLong(i19);
                                            if (cursorQuery.isNull(i20)) {
                                                numValueOf2 = null;
                                            } else {
                                                numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                            }
                                            if (cursorQuery.isNull(i21)) {
                                                numValueOf3 = null;
                                            } else {
                                                numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                            }
                                            problemMessage = new ProblemMessage(j115, j116, string2118, string, string2119, i31112, string21110, i31113, i31114, numValueOf, j117, numValueOf2, numValueOf3);
                                            i22 = i3;
                                            arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                            anonymousClass19 = this;
                                            columnIndexOrThrow48 = i21;
                                            columnIndexOrThrow12 = columnIndexOrThrow12;
                                            columnIndexOrThrow = columnIndexOrThrow;
                                            columnIndexOrThrow45 = i17;
                                            columnIndexOrThrow9 = i14;
                                            columnIndexOrThrow42 = i11;
                                            columnIndexOrThrow6 = i8;
                                            columnIndexOrThrow39 = i5;
                                            columnIndexOrThrow3 = i2;
                                            columnIndexOrThrow36 = i29;
                                            columnIndexOrThrow47 = i20;
                                            columnIndexOrThrow11 = columnIndexOrThrow11;
                                            columnIndexOrThrow44 = i16;
                                            columnIndexOrThrow8 = i13;
                                            columnIndexOrThrow41 = i10;
                                            columnIndexOrThrow5 = i7;
                                            columnIndexOrThrow38 = i4;
                                            columnIndexOrThrow2 = i;
                                            columnIndexOrThrow14 = columnIndexOrThrow14;
                                            columnIndexOrThrow20 = columnIndexOrThrow20;
                                            int i31115 = i12;
                                            columnIndexOrThrow40 = i9;
                                            columnIndexOrThrow4 = i6;
                                            columnIndexOrThrow37 = i22;
                                            columnIndexOrThrow46 = i19;
                                            columnIndexOrThrow10 = i18;
                                            columnIndexOrThrow43 = i15;
                                            columnIndexOrThrow7 = i31115;
                                        } else {
                                            columnIndexOrThrow22 = columnIndexOrThrow22;
                                            i = columnIndexOrThrow2;
                                            i2 = columnIndexOrThrow3;
                                            i3 = columnIndexOrThrow37;
                                            i4 = columnIndexOrThrow38;
                                            i5 = columnIndexOrThrow39;
                                        }
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i6 = columnIndexOrThrow4;
                                        i7 = columnIndexOrThrow5;
                                        i8 = columnIndexOrThrow6;
                                        i9 = columnIndexOrThrow40;
                                        i10 = columnIndexOrThrow41;
                                        i11 = columnIndexOrThrow42;
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i12 = columnIndexOrThrow7;
                                        i13 = columnIndexOrThrow8;
                                        i14 = columnIndexOrThrow9;
                                        i15 = columnIndexOrThrow43;
                                        i16 = columnIndexOrThrow44;
                                        i17 = columnIndexOrThrow45;
                                        columnIndexOrThrow22 = columnIndexOrThrow22;
                                        i18 = columnIndexOrThrow10;
                                        i19 = columnIndexOrThrow46;
                                        i20 = columnIndexOrThrow47;
                                        i21 = columnIndexOrThrow48;
                                        long j118 = cursorQuery.getLong(i29);
                                        long j119 = cursorQuery.getLong(i3);
                                        String string21111 = cursorQuery.getString(i4);
                                        if (cursorQuery.isNull(i5)) {
                                            string = null;
                                        } else {
                                            string = cursorQuery.getString(i5);
                                        }
                                        String string21112 = cursorQuery.getString(i9);
                                        int i31116 = cursorQuery.getInt(i10);
                                        String string21113 = cursorQuery.getString(i11);
                                        int i31117 = cursorQuery.getInt(i15);
                                        int i31118 = cursorQuery.getInt(i16);
                                        if (cursorQuery.isNull(i17)) {
                                            numValueOf = null;
                                        } else {
                                            numValueOf = Integer.valueOf(cursorQuery.getInt(i17));
                                        }
                                        long j1110 = cursorQuery.getLong(i19);
                                        if (cursorQuery.isNull(i20)) {
                                            numValueOf2 = null;
                                        } else {
                                            numValueOf2 = Integer.valueOf(cursorQuery.getInt(i20));
                                        }
                                        if (cursorQuery.isNull(i21)) {
                                            numValueOf3 = null;
                                        } else {
                                            numValueOf3 = Integer.valueOf(cursorQuery.getInt(i21));
                                        }
                                        problemMessage = new ProblemMessage(j118, j119, string21111, string, string21112, i31116, string21113, i31117, i31118, numValueOf, j1110, numValueOf2, numValueOf3);
                                        i22 = i3;
                                        arrayList.add(new SolvedProblemWithMessageSummary(solvedProblem, problemMessage));
                                        anonymousClass19 = this;
                                        columnIndexOrThrow48 = i21;
                                        columnIndexOrThrow12 = columnIndexOrThrow12;
                                        columnIndexOrThrow = columnIndexOrThrow;
                                        columnIndexOrThrow45 = i17;
                                        columnIndexOrThrow9 = i14;
                                        columnIndexOrThrow42 = i11;
                                        columnIndexOrThrow6 = i8;
                                        columnIndexOrThrow39 = i5;
                                        columnIndexOrThrow3 = i2;
                                        columnIndexOrThrow36 = i29;
                                        columnIndexOrThrow47 = i20;
                                        columnIndexOrThrow11 = columnIndexOrThrow11;
                                        columnIndexOrThrow44 = i16;
                                        columnIndexOrThrow8 = i13;
                                        columnIndexOrThrow41 = i10;
                                        columnIndexOrThrow5 = i7;
                                        columnIndexOrThrow38 = i4;
                                        columnIndexOrThrow2 = i;
                                        columnIndexOrThrow14 = columnIndexOrThrow14;
                                        columnIndexOrThrow20 = columnIndexOrThrow20;
                                        int i31119 = i12;
                                        columnIndexOrThrow40 = i9;
                                        columnIndexOrThrow4 = i6;
                                        columnIndexOrThrow37 = i22;
                                        columnIndexOrThrow46 = i19;
                                        columnIndexOrThrow10 = i18;
                                        columnIndexOrThrow43 = i15;
                                        columnIndexOrThrow7 = i31119;
                                    }
                                    return arrayList;
                                } finally {
                                    cursorQuery.close();
                                }
                            }

                            public void finalize() {
                                roomSQLiteQueryAcquire.release();
                            }
                        });
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public LiveData<Integer> observeUnreadCount() {
                        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM SolvedProblem WHERE unread = 1 and status= 0 ", 0);
                        return this.a.getInvalidationTracker().createLiveData(new String[]{"SolvedProblem"}, false, new Callable<Integer>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.28
                            @Override // java.util.concurrent.Callable
                            @Nullable
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Integer call() throws Exception {
                                Integer numValueOf = null;
                                Cursor cursorQuery = DBUtil.query(SolvedProblemDao_Impl.this.a, roomSQLiteQueryAcquire, false, (CancellationSignal) null);
                                try {
                                    if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                                        numValueOf = Integer.valueOf(cursorQuery.getInt(0));
                                    }
                                    return numValueOf;
                                } finally {
                                    cursorQuery.close();
                                }
                            }

                            public void finalize() {
                                roomSQLiteQueryAcquire.release();
                            }
                        });
                    }

                    public final void p(@NonNull LongSparseArray<ArrayList<ProblemMessage>> longSparseArray) {
                        if (longSparseArray.isEmpty()) {
                            return;
                        }
                        if (longSparseArray.size() > 999) {
                            RelationUtil.recursiveFetchLongSparseArray(longSparseArray, true, new Function1() { // from class: com.mathsolvenow.panda.data.dao.c
                                public final Object invoke(Object obj) {
                                    return this.a.r((LongSparseArray) obj);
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

                    public final /* synthetic */ Unit q(ArrayMap arrayMap) {
                        o(arrayMap);
                        return Unit.INSTANCE;
                    }

                    public final /* synthetic */ Unit r(LongSparseArray longSparseArray) {
                        p(longSparseArray);
                        return Unit.INSTANCE;
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object readProblem(final String str, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.14
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.g.acquire();
                                supportSQLiteStatementAcquire.bindString(1, str);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.g.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.g.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object save(final SolvedProblem solvedProblem, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.10
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SolvedProblemDao_Impl.this.a.beginTransaction();
                                try {
                                    SolvedProblemDao_Impl.this.b.insert(solvedProblem);
                                    SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                    return Unit.INSTANCE;
                                } finally {
                                    SolvedProblemDao_Impl.this.a.endTransaction();
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object setFeedback(final String str, final String str2, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.15
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.h.acquire();
                                supportSQLiteStatementAcquire.bindString(1, str);
                                supportSQLiteStatementAcquire.bindString(2, str2);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.h.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.h.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object update(final SolvedProblem solvedProblem, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.12
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SolvedProblemDao_Impl.this.a.beginTransaction();
                                try {
                                    SolvedProblemDao_Impl.this.e.handle(solvedProblem);
                                    SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                    return Unit.INSTANCE;
                                } finally {
                                    SolvedProblemDao_Impl.this.a.endTransaction();
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object updateQuestionMedia(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.17
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.j.acquire();
                                supportSQLiteStatementAcquire.bindString(1, str2);
                                supportSQLiteStatementAcquire.bindString(2, str3);
                                supportSQLiteStatementAcquire.bindString(3, str4);
                                supportSQLiteStatementAcquire.bindString(4, str5);
                                supportSQLiteStatementAcquire.bindString(5, str6);
                                supportSQLiteStatementAcquire.bindString(6, str);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.j.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.j.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object updateQuestionRenderRoute(final String str, final String str2, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.18
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.k.acquire();
                                supportSQLiteStatementAcquire.bindString(1, str2);
                                supportSQLiteStatementAcquire.bindString(2, str);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.k.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.k.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object updateStreamContent(final String str, final String str2, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.16
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.i.acquire();
                                supportSQLiteStatementAcquire.bindString(1, str);
                                supportSQLiteStatementAcquire.bindString(2, str2);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.i.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.i.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }

                    @Override // com.mathsolvenow.panda.data.dao.SolvedProblemDao
                    public Object updateUnread(final String str, final boolean z, Continuation<? super Unit> continuation) {
                        return CoroutinesRoom.execute(this.a, true, new Callable<Unit>() { // from class: com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl.13
                            @Override // java.util.concurrent.Callable
                            @NonNull
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Unit call() throws Exception {
                                SupportSQLiteStatement supportSQLiteStatementAcquire = SolvedProblemDao_Impl.this.f.acquire();
                                supportSQLiteStatementAcquire.bindLong(1, z ? 1L : 0L);
                                supportSQLiteStatementAcquire.bindString(2, str);
                                try {
                                    SolvedProblemDao_Impl.this.a.beginTransaction();
                                    try {
                                        supportSQLiteStatementAcquire.executeUpdateDelete();
                                        SolvedProblemDao_Impl.this.a.setTransactionSuccessful();
                                        Unit unit = Unit.INSTANCE;
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        SolvedProblemDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                                        return unit;
                                    } catch (Throwable th) {
                                        SolvedProblemDao_Impl.this.a.endTransaction();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    SolvedProblemDao_Impl.this.f.release(supportSQLiteStatementAcquire);
                                    throw th2;
                                }
                            }
                        }, continuation);
                    }
                }
