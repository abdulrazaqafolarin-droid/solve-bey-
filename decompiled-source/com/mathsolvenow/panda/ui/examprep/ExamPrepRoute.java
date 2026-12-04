package com.mathsolvenow.panda.ui.examprep;

import android.os.Bundle;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExamPrepModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "", "", "entry", "", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/os/Bundle;", "bundle", "()Landroid/os/Bundle;", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/Map;", "copy", "(Ljava/lang/String;Ljava/util/Map;)Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEntry", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "getParameters", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExamPrepModels.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRoute\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,73:1\n1#2:74\n216#3,2:75\n*S KotlinDebug\n*F\n+ 1 ExamPrepModels.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRoute\n*L\n29#1:75,2\n*E\n"})
public final /* data */ class ExamPrepRoute {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String entry;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, String> parameters;

    /* JADX INFO: compiled from: ExamPrepModels.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute$Companion;", "", "<init>", "()V", "plan", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepRoute;", "location", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "create", "list", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExamPrepRoute create() {
            Map map = null;
            return new ExamPrepRoute("create", map, 2, map);
        }

        @NotNull
        public final ExamPrepRoute list() {
            Map map = null;
            return new ExamPrepRoute("list", map, 2, map);
        }

        @NotNull
        public final ExamPrepRoute plan(@NotNull ExamPrepLocation location) {
            Intrinsics.checkNotNullParameter(location, "location");
            return new ExamPrepRoute("plan", location.parameters());
        }

        public Companion() {
        }
    }

    public ExamPrepRoute(@NotNull String str, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str, "entry");
        Intrinsics.checkNotNullParameter(map, "parameters");
        this.entry = str;
        this.parameters = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExamPrepRoute copy$default(ExamPrepRoute examPrepRoute, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = examPrepRoute.entry;
        }
        if ((i & 2) != 0) {
            map = examPrepRoute.parameters;
        }
        return examPrepRoute.copy(str, map);
    }

    @NotNull
    public final Bundle bundle() {
        Bundle bundle = new Bundle();
        bundle.putString("entry", this.entry);
        for (Map.Entry<String, String> entry : this.parameters.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEntry() {
        return this.entry;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.parameters;
    }

    @NotNull
    public final ExamPrepRoute copy(@NotNull String entry, @NotNull Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        return new ExamPrepRoute(entry, parameters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamPrepRoute)) {
            return false;
        }
        ExamPrepRoute examPrepRoute = (ExamPrepRoute) other;
        return Intrinsics.areEqual(this.entry, examPrepRoute.entry) && Intrinsics.areEqual(this.parameters, examPrepRoute.parameters);
    }

    @NotNull
    public final String getEntry() {
        return this.entry;
    }

    @NotNull
    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public int hashCode() {
        return (this.entry.hashCode() * 31) + this.parameters.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExamPrepRoute(entry=" + this.entry + ", parameters=" + this.parameters + ")";
    }

    public /* synthetic */ ExamPrepRoute(String str, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MapsKt.emptyMap() : map);
    }
}
