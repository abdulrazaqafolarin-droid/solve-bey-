package com.mathsolvenow.panda.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.mathsolvenow.panda.data.dao.AiTutorDao;
import com.mathsolvenow.panda.data.dao.AiTutorDao_Impl;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao_Impl;
import com.mathsolvenow.panda.data.dao.ProblemMessageDao;
import com.mathsolvenow.panda.data.dao.ProblemMessageDao_Impl;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao_Impl;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public volatile SolvedProblemDao p;
    public volatile AiTutorDao q;
    public volatile ProblemMessageDao r;
    public volatile AnswerAttemptDao s;

    @Override // com.mathsolvenow.panda.data.AppDatabase
    public AiTutorDao aiTutorDao() {
        AiTutorDao aiTutorDao;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new AiTutorDao_Impl(this);
                }
                aiTutorDao = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aiTutorDao;
    }

    @Override // com.mathsolvenow.panda.data.AppDatabase
    public AnswerAttemptDao answerAttemptDao() {
        AnswerAttemptDao answerAttemptDao;
        if (this.s != null) {
            return this.s;
        }
        synchronized (this) {
            try {
                if (this.s == null) {
                    this.s = new AnswerAttemptDao_Impl(this);
                }
                answerAttemptDao = this.s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return answerAttemptDao;
    }

    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.execSQL("DELETE FROM `SolvedProblem`");
            writableDatabase.execSQL("DELETE FROM `AiTutor`");
            writableDatabase.execSQL("DELETE FROM `problem_conversation`");
            writableDatabase.execSQL("DELETE FROM `problem_message`");
            writableDatabase.execSQL("DELETE FROM `answer_attempts`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @NonNull
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), new String[]{"SolvedProblem", "AiTutor", "problem_conversation", "problem_message", "answer_attempts"});
    }

    @NonNull
    public SupportSQLiteOpenHelper createOpenHelper(@NonNull DatabaseConfiguration databaseConfiguration) {
        return databaseConfiguration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context).name(databaseConfiguration.name).callback(new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate(14) { // from class: com.mathsolvenow.panda.data.AppDatabase_Impl.1
            public void createAllTables(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SolvedProblem` (`question_id` TEXT NOT NULL, `subject` TEXT, `image_path` TEXT, `timestamp` INTEGER, `solvelyTime` TEXT, `request_id` TEXT, `answer` TEXT, `question_text` TEXT, `status` INTEGER, `unread` INTEGER, `question_tag` TEXT, `graph_desc` TEXT, `feedback` TEXT, `isStream` INTEGER, `picture_key` TEXT, `stream_content` TEXT, `questionType` INTEGER, `questionCategory` TEXT, `realSubject` TEXT, `subType` TEXT, `language` TEXT, `isImageSolve` INTEGER, `api_version` TEXT, `is_graph` INTEGER, `is_code_graph` INTEGER, `auto_rotate_degrees` INTEGER, `multi_photo_image_urls` TEXT, `multi_photo_local_paths` TEXT, `multi_photo_count` INTEGER, `question_render_protocol` TEXT NOT NULL, `html_video_status` TEXT NOT NULL, `html_video_url` TEXT NOT NULL, `html_video_cover_url` TEXT NOT NULL, `html_image_status` TEXT NOT NULL, `html_images` TEXT NOT NULL, PRIMARY KEY(`question_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `AiTutor` (`messageType` INTEGER NOT NULL, `askTime` INTEGER NOT NULL, `requestStatus` INTEGER NOT NULL, `nativeStatus` INTEGER NOT NULL, `title` TEXT NOT NULL, `dialogueText` TEXT NOT NULL, `answer` TEXT NOT NULL, `emoji` TEXT NOT NULL, `responseTime` INTEGER NOT NULL, `requestTime` INTEGER NOT NULL, PRIMARY KEY(`askTime`, `messageType`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `problem_conversation` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `question_id` TEXT NOT NULL, `answerId` TEXT, `conversationTime` TEXT NOT NULL, `stepKey` TEXT, `stepContent` TEXT, `stepType` TEXT, `stepSequence` INTEGER, `stepTitle` TEXT, FOREIGN KEY(`question_id`) REFERENCES `SolvedProblem`(`question_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_problem_conversation_question_id` ON `problem_conversation` (`question_id`)");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_problem_conversation_answerId` ON `problem_conversation` (`answerId`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `problem_message` (`pm_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pm_conversationId` INTEGER NOT NULL, `pm_question_id` TEXT NOT NULL, `pm_answer_id` TEXT, `pm_content` TEXT NOT NULL, `pm_msgType` INTEGER NOT NULL, `pm_role` TEXT NOT NULL, `pm_status` INTEGER NOT NULL, `pm_localStatus` INTEGER NOT NULL, `pm_command` INTEGER, `pm_timestamp` INTEGER NOT NULL, `pm_feedback` INTEGER, `pm_view_length` INTEGER, FOREIGN KEY(`pm_conversationId`) REFERENCES `problem_conversation`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`pm_question_id`) REFERENCES `SolvedProblem`(`question_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_problem_message_pm_conversationId` ON `problem_message` (`pm_conversationId`)");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_problem_message_pm_question_id` ON `problem_message` (`pm_question_id`)");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_problem_message_pm_answer_id` ON `problem_message` (`pm_answer_id`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `answer_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `questionId` TEXT NOT NULL, `answerId` TEXT NOT NULL, `fromAnswerId` TEXT, `attemptNo` INTEGER NOT NULL, `status` INTEGER NOT NULL, `questionType` INTEGER NOT NULL, `renderType` TEXT, `streamContent` TEXT, `thinking` TEXT, `selectedTags` TEXT, `userInput` TEXT, `imageUrls` TEXT, `feedback` TEXT, `answerDisplayModel` TEXT, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `extra` TEXT, `schemaVersion` INTEGER NOT NULL, `isLegacyData` INTEGER NOT NULL, `solve_language` TEXT, `displayModules` TEXT NOT NULL, `hasHighlightAnnotation` INTEGER NOT NULL, `visualAnnotationsStatus` TEXT NOT NULL, `visualAnnotations` TEXT NOT NULL, `answerJsonWithReferences` TEXT NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_answer_attempts_questionId` ON `answer_attempts` (`questionId`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6215f6db555115f0aeda4d90a248c454')");
            }

            public void dropAllTables(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SolvedProblem`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `AiTutor`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `problem_conversation`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `problem_message`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `answer_attempts`");
                List list = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            public void onCreate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                List list = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            public void onOpen(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                ((RoomDatabase) AppDatabase_Impl.this).mDatabase = supportSQLiteDatabase;
                supportSQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
                AppDatabase_Impl.this.internalInitInvalidationTracker(supportSQLiteDatabase);
                List list = ((RoomDatabase) AppDatabase_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((RoomDatabase.Callback) it.next()).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            public void onPreMigrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            @NonNull
            public RoomOpenHelper.ValidationResult onValidateSchema(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(35);
                map.put("question_id", new TableInfo.Column("question_id", "TEXT", true, 1, (String) null, 1));
                map.put("subject", new TableInfo.Column("subject", "TEXT", false, 0, (String) null, 1));
                map.put("image_path", new TableInfo.Column("image_path", "TEXT", false, 0, (String) null, 1));
                map.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", false, 0, (String) null, 1));
                map.put("solvelyTime", new TableInfo.Column("solvelyTime", "TEXT", false, 0, (String) null, 1));
                map.put("request_id", new TableInfo.Column("request_id", "TEXT", false, 0, (String) null, 1));
                map.put("answer", new TableInfo.Column("answer", "TEXT", false, 0, (String) null, 1));
                map.put("question_text", new TableInfo.Column("question_text", "TEXT", false, 0, (String) null, 1));
                map.put("status", new TableInfo.Column("status", "INTEGER", false, 0, (String) null, 1));
                map.put("unread", new TableInfo.Column("unread", "INTEGER", false, 0, (String) null, 1));
                map.put("question_tag", new TableInfo.Column("question_tag", "TEXT", false, 0, (String) null, 1));
                map.put("graph_desc", new TableInfo.Column("graph_desc", "TEXT", false, 0, (String) null, 1));
                map.put("feedback", new TableInfo.Column("feedback", "TEXT", false, 0, (String) null, 1));
                map.put("isStream", new TableInfo.Column("isStream", "INTEGER", false, 0, (String) null, 1));
                map.put("picture_key", new TableInfo.Column("picture_key", "TEXT", false, 0, (String) null, 1));
                map.put("stream_content", new TableInfo.Column("stream_content", "TEXT", false, 0, (String) null, 1));
                map.put(V9EventType.ContentSection.QUESTION_TYPE, new TableInfo.Column(V9EventType.ContentSection.QUESTION_TYPE, "INTEGER", false, 0, (String) null, 1));
                map.put("questionCategory", new TableInfo.Column("questionCategory", "TEXT", false, 0, (String) null, 1));
                map.put("realSubject", new TableInfo.Column("realSubject", "TEXT", false, 0, (String) null, 1));
                map.put("subType", new TableInfo.Column("subType", "TEXT", false, 0, (String) null, 1));
                map.put("language", new TableInfo.Column("language", "TEXT", false, 0, (String) null, 1));
                map.put("isImageSolve", new TableInfo.Column("isImageSolve", "INTEGER", false, 0, (String) null, 1));
                map.put("api_version", new TableInfo.Column("api_version", "TEXT", false, 0, (String) null, 1));
                map.put("is_graph", new TableInfo.Column("is_graph", "INTEGER", false, 0, (String) null, 1));
                map.put("is_code_graph", new TableInfo.Column("is_code_graph", "INTEGER", false, 0, (String) null, 1));
                map.put("auto_rotate_degrees", new TableInfo.Column("auto_rotate_degrees", "INTEGER", false, 0, (String) null, 1));
                map.put("multi_photo_image_urls", new TableInfo.Column("multi_photo_image_urls", "TEXT", false, 0, (String) null, 1));
                map.put("multi_photo_local_paths", new TableInfo.Column("multi_photo_local_paths", "TEXT", false, 0, (String) null, 1));
                map.put("multi_photo_count", new TableInfo.Column("multi_photo_count", "INTEGER", false, 0, (String) null, 1));
                map.put("question_render_protocol", new TableInfo.Column("question_render_protocol", "TEXT", true, 0, (String) null, 1));
                map.put("html_video_status", new TableInfo.Column("html_video_status", "TEXT", true, 0, (String) null, 1));
                map.put("html_video_url", new TableInfo.Column("html_video_url", "TEXT", true, 0, (String) null, 1));
                map.put("html_video_cover_url", new TableInfo.Column("html_video_cover_url", "TEXT", true, 0, (String) null, 1));
                map.put("html_image_status", new TableInfo.Column("html_image_status", "TEXT", true, 0, (String) null, 1));
                map.put("html_images", new TableInfo.Column("html_images", "TEXT", true, 0, (String) null, 1));
                TableInfo tableInfo = new TableInfo("SolvedProblem", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "SolvedProblem");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "SolvedProblem(com.mathsolvenow.panda.data.model.entity.SolvedProblem).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(10);
                map2.put("messageType", new TableInfo.Column("messageType", "INTEGER", true, 2, (String) null, 1));
                map2.put("askTime", new TableInfo.Column("askTime", "INTEGER", true, 1, (String) null, 1));
                map2.put("requestStatus", new TableInfo.Column("requestStatus", "INTEGER", true, 0, (String) null, 1));
                map2.put("nativeStatus", new TableInfo.Column("nativeStatus", "INTEGER", true, 0, (String) null, 1));
                map2.put(CampaignEx.JSON_KEY_TITLE, new TableInfo.Column(CampaignEx.JSON_KEY_TITLE, "TEXT", true, 0, (String) null, 1));
                map2.put("dialogueText", new TableInfo.Column("dialogueText", "TEXT", true, 0, (String) null, 1));
                map2.put("answer", new TableInfo.Column("answer", "TEXT", true, 0, (String) null, 1));
                map2.put("emoji", new TableInfo.Column("emoji", "TEXT", true, 0, (String) null, 1));
                map2.put("responseTime", new TableInfo.Column("responseTime", "INTEGER", true, 0, (String) null, 1));
                map2.put("requestTime", new TableInfo.Column("requestTime", "INTEGER", true, 0, (String) null, 1));
                TableInfo tableInfo3 = new TableInfo("AiTutor", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "AiTutor");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "AiTutor(com.mathsolvenow.panda.data.model.entity.AiTutor).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                HashMap map3 = new HashMap(9);
                map3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String) null, 1));
                map3.put("question_id", new TableInfo.Column("question_id", "TEXT", true, 0, (String) null, 1));
                map3.put("answerId", new TableInfo.Column("answerId", "TEXT", false, 0, (String) null, 1));
                map3.put("conversationTime", new TableInfo.Column("conversationTime", "TEXT", true, 0, (String) null, 1));
                map3.put("stepKey", new TableInfo.Column("stepKey", "TEXT", false, 0, (String) null, 1));
                map3.put("stepContent", new TableInfo.Column("stepContent", "TEXT", false, 0, (String) null, 1));
                map3.put("stepType", new TableInfo.Column("stepType", "TEXT", false, 0, (String) null, 1));
                map3.put("stepSequence", new TableInfo.Column("stepSequence", "INTEGER", false, 0, (String) null, 1));
                map3.put("stepTitle", new TableInfo.Column("stepTitle", "TEXT", false, 0, (String) null, 1));
                HashSet hashSet = new HashSet(1);
                hashSet.add(new TableInfo.ForeignKey("SolvedProblem", "CASCADE", "NO ACTION", Arrays.asList("question_id"), Arrays.asList("question_id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new TableInfo.Index("index_problem_conversation_question_id", false, Arrays.asList("question_id"), Arrays.asList("ASC")));
                hashSet2.add(new TableInfo.Index("index_problem_conversation_answerId", false, Arrays.asList("answerId"), Arrays.asList("ASC")));
                TableInfo tableInfo5 = new TableInfo("problem_conversation", map3, hashSet, hashSet2);
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "problem_conversation");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenHelper.ValidationResult(false, "problem_conversation(com.mathsolvenow.panda.data.model.entity.ProblemConversation).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                HashMap map4 = new HashMap(13);
                map4.put("pm_id", new TableInfo.Column("pm_id", "INTEGER", true, 1, (String) null, 1));
                map4.put("pm_conversationId", new TableInfo.Column("pm_conversationId", "INTEGER", true, 0, (String) null, 1));
                map4.put("pm_question_id", new TableInfo.Column("pm_question_id", "TEXT", true, 0, (String) null, 1));
                map4.put("pm_answer_id", new TableInfo.Column("pm_answer_id", "TEXT", false, 0, (String) null, 1));
                map4.put("pm_content", new TableInfo.Column("pm_content", "TEXT", true, 0, (String) null, 1));
                map4.put("pm_msgType", new TableInfo.Column("pm_msgType", "INTEGER", true, 0, (String) null, 1));
                map4.put("pm_role", new TableInfo.Column("pm_role", "TEXT", true, 0, (String) null, 1));
                map4.put("pm_status", new TableInfo.Column("pm_status", "INTEGER", true, 0, (String) null, 1));
                map4.put("pm_localStatus", new TableInfo.Column("pm_localStatus", "INTEGER", true, 0, (String) null, 1));
                map4.put("pm_command", new TableInfo.Column("pm_command", "INTEGER", false, 0, (String) null, 1));
                map4.put("pm_timestamp", new TableInfo.Column("pm_timestamp", "INTEGER", true, 0, (String) null, 1));
                map4.put("pm_feedback", new TableInfo.Column("pm_feedback", "INTEGER", false, 0, (String) null, 1));
                map4.put("pm_view_length", new TableInfo.Column("pm_view_length", "INTEGER", false, 0, (String) null, 1));
                HashSet hashSet3 = new HashSet(2);
                hashSet3.add(new TableInfo.ForeignKey("problem_conversation", "CASCADE", "NO ACTION", Arrays.asList("pm_conversationId"), Arrays.asList("id")));
                hashSet3.add(new TableInfo.ForeignKey("SolvedProblem", "CASCADE", "NO ACTION", Arrays.asList("pm_question_id"), Arrays.asList("question_id")));
                HashSet hashSet4 = new HashSet(3);
                hashSet4.add(new TableInfo.Index("index_problem_message_pm_conversationId", false, Arrays.asList("pm_conversationId"), Arrays.asList("ASC")));
                hashSet4.add(new TableInfo.Index("index_problem_message_pm_question_id", false, Arrays.asList("pm_question_id"), Arrays.asList("ASC")));
                hashSet4.add(new TableInfo.Index("index_problem_message_pm_answer_id", false, Arrays.asList("pm_answer_id"), Arrays.asList("ASC")));
                TableInfo tableInfo7 = new TableInfo("problem_message", map4, hashSet3, hashSet4);
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "problem_message");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenHelper.ValidationResult(false, "problem_message(com.mathsolvenow.panda.data.model.entity.ProblemMessage).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                HashMap map5 = new HashMap(26);
                map5.put("id", new TableInfo.Column("id", "INTEGER", true, 1, (String) null, 1));
                map5.put(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, new TableInfo.Column(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "TEXT", true, 0, (String) null, 1));
                map5.put("answerId", new TableInfo.Column("answerId", "TEXT", true, 0, (String) null, 1));
                map5.put("fromAnswerId", new TableInfo.Column("fromAnswerId", "TEXT", false, 0, (String) null, 1));
                map5.put("attemptNo", new TableInfo.Column("attemptNo", "INTEGER", true, 0, (String) null, 1));
                map5.put("status", new TableInfo.Column("status", "INTEGER", true, 0, (String) null, 1));
                map5.put(V9EventType.ContentSection.QUESTION_TYPE, new TableInfo.Column(V9EventType.ContentSection.QUESTION_TYPE, "INTEGER", true, 0, (String) null, 1));
                map5.put("renderType", new TableInfo.Column("renderType", "TEXT", false, 0, (String) null, 1));
                map5.put("streamContent", new TableInfo.Column("streamContent", "TEXT", false, 0, (String) null, 1));
                map5.put(V9EventType.ContentSection.THINKING, new TableInfo.Column(V9EventType.ContentSection.THINKING, "TEXT", false, 0, (String) null, 1));
                map5.put("selectedTags", new TableInfo.Column("selectedTags", "TEXT", false, 0, (String) null, 1));
                map5.put("userInput", new TableInfo.Column("userInput", "TEXT", false, 0, (String) null, 1));
                map5.put("imageUrls", new TableInfo.Column("imageUrls", "TEXT", false, 0, (String) null, 1));
                map5.put("feedback", new TableInfo.Column("feedback", "TEXT", false, 0, (String) null, 1));
                map5.put("answerDisplayModel", new TableInfo.Column("answerDisplayModel", "TEXT", false, 0, (String) null, 1));
                map5.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, (String) null, 1));
                map5.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, (String) null, 1));
                map5.put("extra", new TableInfo.Column("extra", "TEXT", false, 0, (String) null, 1));
                map5.put("schemaVersion", new TableInfo.Column("schemaVersion", "INTEGER", true, 0, (String) null, 1));
                map5.put("isLegacyData", new TableInfo.Column("isLegacyData", "INTEGER", true, 0, (String) null, 1));
                map5.put("solve_language", new TableInfo.Column("solve_language", "TEXT", false, 0, (String) null, 1));
                map5.put("displayModules", new TableInfo.Column("displayModules", "TEXT", true, 0, (String) null, 1));
                map5.put("hasHighlightAnnotation", new TableInfo.Column("hasHighlightAnnotation", "INTEGER", true, 0, (String) null, 1));
                map5.put("visualAnnotationsStatus", new TableInfo.Column("visualAnnotationsStatus", "TEXT", true, 0, (String) null, 1));
                map5.put("visualAnnotations", new TableInfo.Column("visualAnnotations", "TEXT", true, 0, (String) null, 1));
                map5.put("answerJsonWithReferences", new TableInfo.Column("answerJsonWithReferences", "TEXT", true, 0, (String) null, 1));
                HashSet hashSet5 = new HashSet(0);
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new TableInfo.Index("index_answer_attempts_questionId", false, Arrays.asList(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID), Arrays.asList("ASC")));
                TableInfo tableInfo9 = new TableInfo("answer_attempts", map5, hashSet5, hashSet6);
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "answer_attempts");
                if (tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenHelper.ValidationResult(true, (String) null);
                }
                return new RoomOpenHelper.ValidationResult(false, "answer_attempts(com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
            }

            public void onPostMigrate(@NonNull SupportSQLiteDatabase supportSQLiteDatabase) {
            }
        }, "6215f6db555115f0aeda4d90a248c454", "212afd475764cd98f31aa4766e007f53")).build());
    }

    @NonNull
    public List<Migration> getAutoMigrations(@NonNull Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return new ArrayList();
    }

    @NonNull
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @NonNull
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(SolvedProblemDao.class, SolvedProblemDao_Impl.getRequiredConverters());
        map.put(AiTutorDao.class, AiTutorDao_Impl.getRequiredConverters());
        map.put(ProblemMessageDao.class, ProblemMessageDao_Impl.getRequiredConverters());
        map.put(AnswerAttemptDao.class, AnswerAttemptDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.mathsolvenow.panda.data.AppDatabase
    public ProblemMessageDao problemMessageDao() {
        ProblemMessageDao problemMessageDao;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    this.r = new ProblemMessageDao_Impl(this);
                }
                problemMessageDao = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return problemMessageDao;
    }

    @Override // com.mathsolvenow.panda.data.AppDatabase
    public SolvedProblemDao solvedProblemDao() {
        SolvedProblemDao solvedProblemDao;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new SolvedProblemDao_Impl(this);
                }
                solvedProblemDao = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return solvedProblemDao;
    }
}
