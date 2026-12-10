# Database — Room v14

`AppDatabase` (Room, version **14**) stores the native AI Tutor chat locally. The H5 Whiteboard Tutor does **not** use Room: its sessions live on `api-web.solvely.ai`. This folder is therefore the persistence layer for the second surface, included because both are the "AI Tutor" feature in the app.

### Entities in v14

`AppDatabase` declares five entities:

| Entity | Purpose |
|---|---|
| `SolvedProblem` | scanned/solved question history (not tutor-specific) |
| **`AiTutor`** | tutor chat rows (this feature) |
| `ProblemConversation` | grouped conversation metadata |
| `ProblemMessage` | messages within a problem conversation |
| `AnswerAttemptEntity` | answer attempts / retries |

### `AiTutor` schema

```sql
CREATE TABLE IF NOT EXISTS `AiTutor` (
  `messageType`   INTEGER NOT NULL,
  `askTime`       INTEGER NOT NULL,
  `requestStatus` INTEGER NOT NULL,
  `nativeStatus`  INTEGER NOT NULL,
  `title`         TEXT    NOT NULL,
  `dialogueText`  TEXT    NOT NULL,
  `answer`        TEXT    NOT NULL,
  `emoji`         TEXT    NOT NULL,
  `responseTime`  INTEGER NOT NULL,
  `requestTime`   INTEGER NOT NULL,
  PRIMARY KEY(`askTime`, `messageType`)
);
```

Field semantics (from `AiTutorViewModel` + DAO usage):

| Field | Meaning |
|---|---|
| `messageType` | `1` = user turn, `2` = assistant answer (queries hard-code `2`) |
| `askTime` | client timestamp, also the ordering key |
| `requestStatus` | request lifecycle (`0` pending → `1` success → `-1`/error) |
| `nativeStatus` | UI/render state; `0` means "answer not yet consumed" (cold-start recovery) |
| `title` | short title for history |
| `dialogueText` | user prompt |
| `answer` | assistant text |
| `emoji` | reaction/emoji chosen by server |
| `responseTime` | server latency (ms) |
| `requestTime` | round-trip time (ms) |

Composite primary key `(askTime, messageType)` lets a prompt and its answer share `askTime` while remaining distinct rows; `INSERT OR REPLACE` (DAO `onConflict = REPLACE`) makes stream completion idempotent.

### DAO

`AiTutorDao.java`:

```java
@Dao
public interface AiTutorDao {
    @Insert(onConflict = 1)                       // REPLACE
    Object insert(AiTutor aiTutor, Continuation<? super Unit> c);

    @Query("SELECT * FROM AiTutor WHERE messageType = :messageType and askTime=:askTime")
    Object findAiTutor(long askTime, int messageType, Continuation<? super AiTutor> c);

    @Query("SELECT * FROM AiTutor WHERE messageType = 2 and nativeStatus=0")
    Object findPendingAnswers(Continuation<? super List<AiTutor>> c);

    @Query("SELECT * FROM AiTutor ORDER BY askTime")
    Object getAllAiTutors(Continuation<? super List<AiTutor>> c);

    @Query("SELECT * FROM AiTutor order by askTime")
    LiveData<List<AiTutor>> observeData();
}
```

Generated SQL (`AiTutorDao_Impl.java`, archived in `room-generated/`):

```sql
INSERT OR REPLACE INTO `AiTutor`
 (`messageType`,`askTime`,`requestStatus`,`nativeStatus`,`title`,
  `dialogueText`,`answer`,`emoji`,`responseTime`,`requestTime`)
 VALUES (?,?,?,?,?,?,?,?,?,?);

SELECT * FROM AiTutor WHERE messageType = ? and askTime=?
SELECT * FROM AiTutor WHERE messageType = 2 and nativeStatus=0
SELECT * FROM AiTutor ORDER BY askTime
SELECT * FROM AiTutor order by askTime
```

### Repository

`AiTutorRepository` (see `decompiled-source/com/mathsolvenow/panda/data/repository/local/AiTutorRepository.java`) is the single write point:

* `insert` from the streaming collector
* `findAiTutor` for dedupe on resume
* `findPendingAnswers` on cold start / push
* `observeData` for the chat list

`AiTutorViewModel.k(requestBean, line)` parses each stream line, appends deltas, writes the row, and flips `nativeStatus` when the final chunk arrives.

### Migration 13 → 14

Not tutor-related; it extends `SolvedProblem` for HTML video/image rendering:

```sql
ALTER TABLE SolvedProblem ADD COLUMN html_video_status     TEXT NOT NULL DEFAULT 'notStarted';
ALTER TABLE SolvedProblem ADD COLUMN html_video_url        TEXT NOT NULL DEFAULT '';
ALTER TABLE SolvedProblem ADD COLUMN html_video_cover_url  TEXT NOT NULL DEFAULT '';
ALTER TABLE SolvedProblem ADD COLUMN html_image_status     TEXT NOT NULL DEFAULT 'notStarted';
-- … more html_* columns
```

Each `ALTER` is wrapped in `try/catch` so partially migrated databases still open.

### Files

| File | Contents |
|---|---|
| `AppDatabase.java` | `@Database(version = 14, entities = {...})`, migrations |
| `AppDatabase_Impl.java` | generated Room implementation (open/create/migrate) |
| `room-generated/AiTutorDao_Impl.java` | generated DAO with the SQL above |
| `../frontend/native/` | `AiTutor` entity/DAO/repository under `panda/data/…` (root `decompiled-source`) |

### Reuse notes

1. Keep the composite key and `REPLACE` semantics; they make stream retries safe.
2. Keep `nativeStatus=0` as the "unconsumed answer" flag for cold-start recovery/push reconciliation.
3. Do not add a foreign key to `ProblemConversation`; tutor rows are independent in v14.
4. If you port to a server, mirror `(askTime, messageType)` as the upsert key.
