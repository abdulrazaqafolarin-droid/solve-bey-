package com.mathsolvenow.panda.data;

import android.content.Context;
import android.database.Cursor;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.mathsolvenow.libbaseimpl.util.Converters;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.data.dao.AiTutorDao;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.dao.ProblemMessageDao;
import com.mathsolvenow.panda.data.dao.SolvedProblemDao;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppDatabase.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@TypeConverters({Converters.class})
@Database(entities = {SolvedProblem.class, AiTutor.class, ProblemConversation.class, ProblemMessage.class, AnswerAttemptEntity.class}, exportSchema = false, version = 14)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/data/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "solvedProblemDao", "Lcom/mathsolvenow/panda/data/dao/SolvedProblemDao;", "aiTutorDao", "Lcom/mathsolvenow/panda/data/dao/AiTutorDao;", "problemMessageDao", "Lcom/mathsolvenow/panda/data/dao/ProblemMessageDao;", "answerAttemptDao", "Lcom/mathsolvenow/panda/data/dao/AnswerAttemptDao;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AppDatabase extends RoomDatabase {

    @Nullable
    public static volatile AppDatabase a;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_1_2$1 b = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_1_2$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("\n                    CREATE TABLE AiTutor (\n                        messageType INTEGER NOT NULL,\n                        askTime INTEGER NOT NULL,\n                        requestStatus INTEGER NOT NULL DEFAULT 100,\n                        nativeStatus INTEGER NOT NULL,\n                        title TEXT NOT NULL DEFAULT '',\n                        dialogueText TEXT NOT NULL DEFAULT '',\n                        answer TEXT NOT NULL DEFAULT '',\n                        emoji TEXT NOT NULL DEFAULT '',\n                        responseTime INTEGER NOT NULL,\n                        requestTime INTEGER NOT NULL,\n                        PRIMARY KEY(askTime, messageType)\n                    )\n                ");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_2_3$1 c = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_2_3$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN isStream INTEGER");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN stream_content TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN picture_key TEXT");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_3_4$1 d = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_3_4$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN questionType INTEGER");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN questionCategory TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN realSubject TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN subType TEXT");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_2_4$1 e = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_2_4$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN isStream INTEGER");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN stream_content TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN picture_key TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN questionType INTEGER");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN questionCategory TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN realSubject TEXT");
            database.execSQL("ALTER TABLE SolvedProblem ADD COLUMN subType TEXT");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_4_5$1 f = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_4_5$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS problem_conversation (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    question_id TEXT NOT NULL,\n    stepKey TEXT,\n    stepContent TEXT,\n    stepType TEXT,\n    stepSequence INTEGER,\n    stepTitle TEXT,\n    conversationTime TEXT NOT NULL,\n    FOREIGN KEY(question_id) REFERENCES SolvedProblem(question_id) ON DELETE CASCADE\n)");
            database.execSQL("CREATE TABLE IF NOT EXISTS problem_message (\n    pm_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    pm_conversationId INTEGER NOT NULL,\n    pm_question_id TEXT NOT NULL,\n    pm_content TEXT NOT NULL,\n    pm_role TEXT NOT NULL,\n    pm_status INTEGER NOT NULL,\n    pm_localStatus INTEGER NOT NULL,\n    pm_timestamp INTEGER NOT NULL,\n    pm_command INTEGER,\n    pm_feedback INTEGER,\n    pm_view_length INTEGER,\n    pm_msgType INTEGER NOT NULL,\n    FOREIGN KEY(pm_conversationId) REFERENCES problem_conversation(id) ON DELETE CASCADE\n    FOREIGN KEY(pm_question_id) REFERENCES SolvedProblem(question_id) ON DELETE CASCADE\n)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_problem_conversation_question_id ON problem_conversation(question_id)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_problem_message_conversationId ON problem_message(pm_conversationId)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_problem_message_question_id ON problem_message(pm_question_id)");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_5_6$1 g = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_5_6$1
        public void migrate(SupportSQLiteDatabase database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.execSQL("CREATE TABLE IF NOT EXISTS answer_attempts(\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    questionId TEXT NOT NULL,\n    attemptNo INTEGER NOT NULL,\n    answerId TEXT NOT NULL,\n    fromAnswerId TEXT,\n    status INTEGER NOT NULL DEFAULT 0,\n    questionType INTEGER NOT NULL DEFAULT 0,\n    renderType TEXT,\n    streamContent TEXT,\n    selectedTags TEXT,\n    userInput TEXT,\n    imageUrls TEXT,\n    feedback TEXT,\n    createdAt INTEGER NOT NULL,\n    updatedAt INTEGER NOT NULL,\n    extra TEXT,\n    schemaVersion INTEGER NOT NULL DEFAULT 1,\n    isLegacyData INTEGER NOT NULL DEFAULT 0\n)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_answer_attempts_questionId ON answer_attempts(questionId)");
            Cursor cursorQuery = database.query("SELECT question_id, stream_content, questionType ,status,timestamp,feedback FROM SolvedProblem WHERE stream_content IS NOT NULL AND stream_content != ''");
            while (true) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    int i2 = cursorQuery.getInt(2);
                    int i3 = cursorQuery.getInt(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    String string3 = cursorQuery.isNull(5) ? null : cursorQuery.getString(5);
                    long jLongValue = lValueOf != null ? lValueOf.longValue() : System.currentTimeMillis();
                    database.execSQL("INSERT OR IGNORE INTO answer_attempts(questionId,attemptNo,status,questionType,streamContent,answerId,createdAt,updatedAt,feedback,selectedTags,userInput,imageUrls,isLegacyData) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)", new Object[]{string, 0, Integer.valueOf(i3), Integer.valueOf(i2), string2, string + "#" + jLongValue, Long.valueOf(jLongValue), Long.valueOf(System.currentTimeMillis()), string3, null, null, null, 1});
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(cursorQuery, th);
                        throw th2;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorQuery, (Throwable) null);
            try {
                database.execSQL("ALTER TABLE problem_conversation ADD COLUMN answerId TEXT");
            } catch (Exception unused) {
            }
            try {
                database.execSQL("ALTER TABLE problem_message ADD COLUMN pm_answer_id TEXT");
            } catch (Exception unused2) {
            }
            database.execSQL("CREATE INDEX IF NOT EXISTS index_problem_conversation_answerId ON problem_conversation(answerId)");
            database.execSQL("CREATE INDEX IF NOT EXISTS index_problem_message_pm_answer_id ON problem_message(pm_answer_id)");
            database.execSQL("UPDATE problem_conversation\nSET answerId = (\n    SELECT aa.answerId FROM answer_attempts aa\n    WHERE aa.questionId = problem_conversation.question_id\n    ORDER BY aa.attemptNo ASC LIMIT 1\n)\nWHERE answerId IS NULL");
            database.execSQL("UPDATE problem_message\nSET pm_answer_id = (\n    SELECT aa.answerId FROM answer_attempts aa\n    WHERE aa.questionId = problem_message.pm_question_id\n    ORDER BY aa.attemptNo ASC LIMIT 1\n)\nWHERE pm_answer_id IS NULL");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_6_7$1 h = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_6_7$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE answer_attempts ADD COLUMN answerDisplayModel TEXT");
            db.execSQL("UPDATE answer_attempts\nSET answerDisplayModel = ''\nWHERE answerDisplayModel IS NULL");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_7_8$1 i = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_7_8$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN language TEXT");
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_8_9$1 j = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_8_9$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN isImageSolve INTEGER");
            } catch (Exception unused) {
            }
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_9_10$1 k = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_9_10$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN api_version TEXT");
                db.execSQL("UPDATE SolvedProblem SET api_version = 'v10' WHERE api_version IS NULL");
            } catch (Exception unused) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN is_graph INTEGER DEFAULT 0");
            } catch (Exception unused2) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN is_code_graph INTEGER DEFAULT 0");
            } catch (Exception unused3) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN auto_rotate_degrees INTEGER DEFAULT 0");
            } catch (Exception unused4) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN thinking TEXT");
            } catch (Exception unused5) {
            }
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_10_11$1 l = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_10_11$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN solve_language TEXT");
            } catch (Exception unused) {
            }
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_11_12$1 m = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_11_12$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN multi_photo_image_urls TEXT DEFAULT ''");
            } catch (Exception unused) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN multi_photo_local_paths TEXT DEFAULT ''");
            } catch (Exception unused2) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN multi_photo_count INTEGER DEFAULT 1");
            } catch (Exception unused3) {
            }
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_12_13$1 n = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_12_13$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN question_render_protocol TEXT NOT NULL DEFAULT 'legacy_v4'");
            } catch (Exception unused) {
            }
        }
    };

    @NotNull
    public static final AppDatabase$Companion$MIGRATION_13_14$1 o = new Migration() { // from class: com.mathsolvenow.panda.data.AppDatabase$Companion$MIGRATION_13_14$1
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN html_video_status TEXT NOT NULL DEFAULT 'notStarted'");
            } catch (Exception unused) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN html_video_url TEXT NOT NULL DEFAULT ''");
            } catch (Exception unused2) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN html_video_cover_url TEXT NOT NULL DEFAULT ''");
            } catch (Exception unused3) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN html_image_status TEXT NOT NULL DEFAULT 'notStarted'");
            } catch (Exception unused4) {
            }
            try {
                db.execSQL("ALTER TABLE SolvedProblem ADD COLUMN html_images TEXT NOT NULL DEFAULT '[]'");
            } catch (Exception unused5) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN displayModules TEXT NOT NULL DEFAULT '[]'");
            } catch (Exception unused6) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN hasHighlightAnnotation INTEGER NOT NULL DEFAULT 0");
            } catch (Exception unused7) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN visualAnnotationsStatus TEXT NOT NULL DEFAULT 'notStarted'");
            } catch (Exception unused8) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN visualAnnotations TEXT NOT NULL DEFAULT '[]'");
            } catch (Exception unused9) {
            }
            try {
                db.execSQL("ALTER TABLE answer_attempts ADD COLUMN answerJsonWithReferences TEXT NOT NULL DEFAULT ''");
            } catch (Exception unused10) {
            }
        }
    };

    /* JADX INFO: compiled from: AppDatabase.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003*\u000e\b\u000b\u000e\u0011\u0014\u0017\u001a\u001d #&),/\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0010\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0004\n\u0002\u00100¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/data/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/mathsolvenow/panda/data/AppDatabase;", "getDatabase", "MIGRATION_1_2", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_1_2$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_1_2$1;", "MIGRATION_2_3", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_2_3$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_2_3$1;", "MIGRATION_3_4", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_3_4$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_3_4$1;", "MIGRATION_2_4", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_2_4$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_2_4$1;", "MIGRATION_4_5", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_4_5$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_4_5$1;", "MIGRATION_5_6", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_5_6$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_5_6$1;", "MIGRATION_6_7", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_6_7$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_6_7$1;", "MIGRATION_7_8", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_7_8$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_7_8$1;", "MIGRATION_8_9", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_8_9$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_8_9$1;", "MIGRATION_9_10", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_9_10$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_9_10$1;", "MIGRATION_10_11", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_10_11$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_10_11$1;", "MIGRATION_11_12", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_11_12$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_11_12$1;", "MIGRATION_12_13", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_12_13$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_12_13$1;", "MIGRATION_13_14", "com/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_13_14$1", "Lcom/mathsolvenow/panda/data/AppDatabase$Companion$MIGRATION_13_14$1;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AppDatabase getDatabase() {
            AppDatabase appDatabase = AppDatabase.a;
            if (appDatabase == null) {
                synchronized (this) {
                    Context applicationContext = App.INSTANCE.getInstance().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    appDatabase = (AppDatabase) Room.databaseBuilder(applicationContext, AppDatabase.class, "solvey_database").addMigrations(new Migration[]{AppDatabase.b, AppDatabase.c, AppDatabase.d, AppDatabase.e, AppDatabase.f, AppDatabase.g, AppDatabase.h, AppDatabase.i, AppDatabase.j, AppDatabase.k, AppDatabase.l, AppDatabase.m, AppDatabase.n, AppDatabase.o}).build();
                    AppDatabase.a = appDatabase;
                }
            }
            return appDatabase;
        }

        public Companion() {
        }
    }

    @NotNull
    public abstract AiTutorDao aiTutorDao();

    @NotNull
    public abstract AnswerAttemptDao answerAttemptDao();

    @NotNull
    public abstract ProblemMessageDao problemMessageDao();

    @NotNull
    public abstract SolvedProblemDao solvedProblemDao();
}
