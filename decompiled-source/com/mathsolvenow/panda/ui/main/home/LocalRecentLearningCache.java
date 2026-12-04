package com.mathsolvenow.panda.ui.main.home;

import androidx.annotation.Keep;
import com.google.gson.Gson;
import com.mathsolvenow.panda.preference.Preferences;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentLearningCache.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/LocalRecentLearningCache;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningCache;", "<init>", "()V", "", "uid", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "read", "(Ljava/lang/String;)Ljava/util/List;", "records", "", "write", "(Ljava/lang/String;Ljava/util/List;)V", "clear", "(Ljava/lang/String;)V", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "gson", "Snapshot", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentLearningCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearningCache.kt\ncom/mathsolvenow/panda/ui/main/home/LocalRecentLearningCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1#2:42\n1740#3,3:43\n*S KotlinDebug\n*F\n+ 1 RecentLearningCache.kt\ncom/mathsolvenow/panda/ui/main/home/LocalRecentLearningCache\n*L\n27#1:43,3\n*E\n"})
public final class LocalRecentLearningCache implements RecentLearningCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Gson gson = new Gson();

    /* JADX INFO: compiled from: RecentLearningCache.kt */
    @Keep
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/LocalRecentLearningCache$Snapshot;", "", "uid", "", "records", "", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getUid", "()Ljava/lang/String;", "getRecords", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {

        @NotNull
        private final List<RecentLearning> records;

        @NotNull
        private final String uid;

        public Snapshot(@NotNull String str, @NotNull List<RecentLearning> list) {
            Intrinsics.checkNotNullParameter(str, "uid");
            Intrinsics.checkNotNullParameter(list, "records");
            this.uid = str;
            this.records = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Snapshot copy$default(Snapshot snapshot, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = snapshot.uid;
            }
            if ((i & 2) != 0) {
                list = snapshot.records;
            }
            return snapshot.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        public final List<RecentLearning> component2() {
            return this.records;
        }

        @NotNull
        public final Snapshot copy(@NotNull String uid, @NotNull List<RecentLearning> records) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(records, "records");
            return new Snapshot(uid, records);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return Intrinsics.areEqual(this.uid, snapshot.uid) && Intrinsics.areEqual(this.records, snapshot.records);
        }

        @NotNull
        public final List<RecentLearning> getRecords() {
            return this.records;
        }

        @NotNull
        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            return (this.uid.hashCode() * 31) + this.records.hashCode();
        }

        @NotNull
        public String toString() {
            return "Snapshot(uid=" + this.uid + ", records=" + this.records + ")";
        }
    }

    public final String a(String uid) {
        return "new_home_learning_v1:" + uid;
    }

    @Override // com.mathsolvenow.panda.ui.main.home.RecentLearningCache
    public void clear(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Preferences.INSTANCE.getGlobal().remove(a(uid));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    @Override // com.mathsolvenow.panda.ui.main.home.RecentLearningCache
    @Nullable
    public List<RecentLearning> read(@NotNull String uid) {
        Object obj;
        List<RecentLearning> records;
        Intrinsics.checkNotNullParameter(uid, "uid");
        try {
            Result.Companion companion = Result.Companion;
            Snapshot snapshot = (Snapshot) this.gson.fromJson(Preferences.INSTANCE.getGlobal().getString(a(uid)), Snapshot.class);
            if (snapshot == null) {
                records = null;
                break;
            }
            if (!Intrinsics.areEqual(snapshot.getUid(), uid)) {
                snapshot = null;
            }
            if (snapshot == null || (records = snapshot.getRecords()) == null) {
                records = null;
                break;
            }
            List<RecentLearning> list = records;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (RecentLearning recentLearning : list) {
                    if (StringsKt.isBlank(recentLearning.getId()) || StringsKt.isBlank(recentLearning.getTitle())) {
                        records = null;
                        break;
                    }
                }
            }
            obj = Result.constructor-impl(records);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (List) (Result.isFailure-impl(obj) ? null : obj);
    }

    @Override // com.mathsolvenow.panda.ui.main.home.RecentLearningCache
    public void write(@NotNull String uid, @NotNull List<RecentLearning> records) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(records, "records");
        Preferences.INSTANCE.getGlobal().putString(a(uid), this.gson.toJson(new Snapshot(uid, records)));
    }
}
