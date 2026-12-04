package com.mathsolvenow.panda.ui.main.home;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HomeEntryContinuation.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u000201BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u0010,\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Lkotlin/Function0;", "", "currentUid", "", "isHomeVisible", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "", "open", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;", "restored", "<init>", "(Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;)V", "entry", "expectSessionReset", "start", "(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;Z)V", "granted", "(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;)V", "sessionChanged", "()V", "loggedOut", "cancel", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onDestroy", "a", "Landroidx/lifecycle/Lifecycle;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function1;", "value", "e", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;", "getPending", "()Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;", V9EventType.Command.PENDING, "f", "Z", "sessionResetExpected", "Entry", "Pending", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeEntryContinuation implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lifecycle lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<String> currentUid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isHomeVisible;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Entry, Unit> open;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Pending pending;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean sessionResetExpected;

    /* JADX INFO: compiled from: HomeEntryContinuation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "", "<init>", "(Ljava/lang/String;I)V", "TUTOR", "MINI_GAMES", "RECENT_FILTER", "EXAM_PREP", "FLASHCARDS", "QUIZ", "STUDY_GUIDE", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Entry {
        TUTOR,
        MINI_GAMES,
        RECENT_FILTER,
        EXAM_PREP,
        FLASHCARDS,
        QUIZ,
        STUDY_GUIDE;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Entry> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: HomeEntryContinuation.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;", "", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "entry", "", "sourceUid", "grantedUid", "<init>", "(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Pending;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "getEntry", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getSourceUid", "c", "getGrantedUid", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pending {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Entry entry;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String sourceUid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String grantedUid;

        public Pending(@NotNull Entry entry, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.entry = entry;
            this.sourceUid = str;
            this.grantedUid = str2;
        }

        public static /* synthetic */ Pending copy$default(Pending pending, Entry entry, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                entry = pending.entry;
            }
            if ((i & 2) != 0) {
                str = pending.sourceUid;
            }
            if ((i & 4) != 0) {
                str2 = pending.grantedUid;
            }
            return pending.copy(entry, str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Entry getEntry() {
            return this.entry;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSourceUid() {
            return this.sourceUid;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGrantedUid() {
            return this.grantedUid;
        }

        @NotNull
        public final Pending copy(@NotNull Entry entry, @Nullable String sourceUid, @Nullable String grantedUid) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return new Pending(entry, sourceUid, grantedUid);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            Pending pending = (Pending) other;
            return this.entry == pending.entry && Intrinsics.areEqual(this.sourceUid, pending.sourceUid) && Intrinsics.areEqual(this.grantedUid, pending.grantedUid);
        }

        @NotNull
        public final Entry getEntry() {
            return this.entry;
        }

        @Nullable
        public final String getGrantedUid() {
            return this.grantedUid;
        }

        @Nullable
        public final String getSourceUid() {
            return this.sourceUid;
        }

        public int hashCode() {
            int iHashCode = this.entry.hashCode() * 31;
            String str = this.sourceUid;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.grantedUid;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Pending(entry=" + this.entry + ", sourceUid=" + this.sourceUid + ", grantedUid=" + this.grantedUid + ")";
        }

        public /* synthetic */ Pending(Entry entry, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(entry, str, (i & 4) != 0 ? null : str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HomeEntryContinuation(@NotNull Lifecycle lifecycle, @NotNull Function0<String> function0, @NotNull Function0<Boolean> function1, @NotNull Function1<? super Entry, Unit> function2, @Nullable Pending pending) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(function0, "currentUid");
        Intrinsics.checkNotNullParameter(function1, "isHomeVisible");
        Intrinsics.checkNotNullParameter(function2, "open");
        this.lifecycle = lifecycle;
        this.currentUid = function0;
        this.isHomeVisible = function1;
        this.open = function2;
        this.pending = pending;
        lifecycle.addObserver(this);
    }

    public static /* synthetic */ void start$default(HomeEntryContinuation homeEntryContinuation, Entry entry, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        homeEntryContinuation.start(entry, z);
    }

    public final void a() {
        String grantedUid;
        Pending pending = this.pending;
        if (pending == null || (grantedUid = pending.getGrantedUid()) == null) {
            return;
        }
        if (!((Boolean) this.isHomeVisible.invoke()).booleanValue() || !Intrinsics.areEqual(this.currentUid.invoke(), grantedUid)) {
            cancel();
        } else if (this.lifecycle.getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            this.pending = null;
            this.open.invoke(pending.getEntry());
        }
    }

    public final void cancel() {
        this.pending = null;
        this.sessionResetExpected = false;
    }

    @Nullable
    public final Pending getPending() {
        return this.pending;
    }

    public final void granted(@NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Pending pending = this.pending;
        if (pending != null && pending.getEntry() == entry) {
            this.sessionResetExpected = false;
            String str = (String) this.currentUid.invoke();
            if (!((Boolean) this.isHomeVisible.invoke()).booleanValue() || str == null || (pending.getSourceUid() != null && !Intrinsics.areEqual(pending.getSourceUid(), str))) {
                cancel();
            } else {
                this.pending = Pending.copy$default(pending, null, null, str, 3, null);
                a();
            }
        }
    }

    public final void loggedOut() {
        Pending pending = this.pending;
        boolean z = this.sessionResetExpected && pending != null && pending.getGrantedUid() == null && this.currentUid.invoke() == null && ((Boolean) this.isHomeVisible.invoke()).booleanValue();
        this.sessionResetExpected = false;
        if (z) {
            return;
        }
        cancel();
    }

    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        cancel();
        this.lifecycle.removeObserver(this);
    }

    public void onResume(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        a();
    }

    public final void sessionChanged() {
        String sourceUid;
        if (this.currentUid.invoke() != null) {
            this.sessionResetExpected = false;
        }
        Pending pending = this.pending;
        if (pending == null || (sourceUid = pending.getGrantedUid()) == null) {
            Pending pending2 = this.pending;
            sourceUid = pending2 != null ? pending2.getSourceUid() : null;
        }
        if (sourceUid == null || Intrinsics.areEqual(sourceUid, this.currentUid.invoke())) {
            return;
        }
        cancel();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public final void start(@NotNull Entry entry, boolean expectSessionReset) {
        Pending pending;
        boolean z;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (((Boolean) this.isHomeVisible.invoke()).booleanValue()) {
            pending = new Pending(entry, (String) this.currentUid.invoke(), null, 4, null);
        } else {
            pending = null;
        }
        this.pending = pending;
        if (!expectSessionReset || pending == null) {
            z = false;
        } else {
            if ((pending != null ? pending.getSourceUid() : null) == null) {
                z = true;
            } else {
                z = false;
            }
        }
        this.sessionResetExpected = z;
    }

    public /* synthetic */ HomeEntryContinuation(Lifecycle lifecycle, Function0 function0, Function0 function1, Function1 function2, Pending pending, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycle, function0, function1, function2, (i & 16) != 0 ? null : pending);
    }
}
