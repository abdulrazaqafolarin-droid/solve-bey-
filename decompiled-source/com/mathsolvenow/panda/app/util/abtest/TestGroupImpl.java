package com.mathsolvenow.panda.app.util.abtest;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TestGroup.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\fR\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/TestGroupImpl;", "Lcom/mathsolvenow/panda/app/util/abtest/TestGroup;", "", "id", "", RewardPlus.NAME, "description", "proportion", "firebaseEvent", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/mathsolvenow/panda/app/util/abtest/TestGroupImpl;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getName", "c", "getDescription", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getProportion", "e", "getFirebaseEvent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TestGroupImpl implements TestGroup {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int proportion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String firebaseEvent;

    public TestGroupImpl(int i, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "firebaseEvent");
        this.id = i;
        this.name = str;
        this.description = str2;
        this.proportion = i2;
        this.firebaseEvent = str3;
    }

    public static /* synthetic */ TestGroupImpl copy$default(TestGroupImpl testGroupImpl, int i, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = testGroupImpl.id;
        }
        if ((i3 & 2) != 0) {
            str = testGroupImpl.name;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            str2 = testGroupImpl.description;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            i2 = testGroupImpl.proportion;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            str3 = testGroupImpl.firebaseEvent;
        }
        return testGroupImpl.copy(i, str4, str5, i4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getProportion() {
        return this.proportion;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirebaseEvent() {
        return this.firebaseEvent;
    }

    @NotNull
    public final TestGroupImpl copy(int id, @NotNull String name, @NotNull String description, int proportion, @NotNull String firebaseEvent) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(firebaseEvent, "firebaseEvent");
        return new TestGroupImpl(id, name, description, proportion, firebaseEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TestGroupImpl)) {
            return false;
        }
        TestGroupImpl testGroupImpl = (TestGroupImpl) other;
        return this.id == testGroupImpl.id && Intrinsics.areEqual(this.name, testGroupImpl.name) && Intrinsics.areEqual(this.description, testGroupImpl.description) && this.proportion == testGroupImpl.proportion && Intrinsics.areEqual(this.firebaseEvent, testGroupImpl.firebaseEvent);
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.TestGroup
    @NotNull
    public String getDescription() {
        return this.description;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.TestGroup
    @NotNull
    public String getFirebaseEvent() {
        return this.firebaseEvent;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.TestGroup
    public int getId() {
        return this.id;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.TestGroup
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // com.mathsolvenow.panda.app.util.abtest.TestGroup
    public int getProportion() {
        return this.proportion;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.proportion)) * 31) + this.firebaseEvent.hashCode();
    }

    @NotNull
    public String toString() {
        return "TestGroupImpl(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", proportion=" + this.proportion + ", firebaseEvent=" + this.firebaseEvent + ")";
    }
}
