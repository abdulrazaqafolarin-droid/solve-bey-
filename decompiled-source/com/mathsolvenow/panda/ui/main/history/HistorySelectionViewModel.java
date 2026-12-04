package com.mathsolvenow.panda.ui.main.history;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.entity.SolvedProblemWithMessageSummary;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistorySelectionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0006J\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R%\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "validSession", "()Z", "", "load", "", "id", "toggle", "(Ljava/lang/String;)Z", "toggleAll", "", "confirm", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "uid", "Ljava/lang/String;", "getUid", "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Lcom/mathsolvenow/panda/ui/main/history/SolutionHistorySelection;", "selection", "Lcom/mathsolvenow/panda/ui/main/history/SolutionHistorySelection;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "history", "Ljava/util/List;", "Lkotlinx/coroutines/Job;", "loading", "Lkotlinx/coroutines/Job;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$State;", "kotlin.jvm.PlatformType", "state", "Landroidx/lifecycle/MutableLiveData;", "getState", "()Landroidx/lifecycle/MutableLiveData;", "Row", "State", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistorySelectionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistorySelectionViewModel.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n1491#2:93\n1516#2,3:94\n1519#2,3:104\n1563#2:110\n1634#2,3:111\n384#3,7:97\n77#4:107\n97#4,2:108\n99#4,3:114\n*S KotlinDebug\n*F\n+ 1 HistorySelectionViewModel.kt\ncom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel\n*L\n86#1:93\n86#1:94,3\n86#1:104,3\n87#1:110\n87#1:111,3\n86#1:97,7\n86#1:107\n86#1:108,2\n86#1:114,3\n*E\n"})
public final class HistorySelectionViewModel extends BaseViewModel {

    @NotNull
    private List<SolvedProblemWithMessageSummary> history;

    @Nullable
    private Job loading;

    @NotNull
    private final SolveyRepository repository;

    @NotNull
    private final SolutionHistorySelection selection;

    @NotNull
    private final MutableLiveData<State> state;

    @NotNull
    private final String uid;

    /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row;", "", "<init>", "()V", "Month", "Question", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Month;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Question;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Row {

        /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Month;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row;", "", CampaignEx.JSON_KEY_TITLE, "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Month;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTitle", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Month extends Row {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Month(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, CampaignEx.JSON_KEY_TITLE);
                this.title = str;
            }

            public static /* synthetic */ Month copy$default(Month month, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = month.title;
                }
                return month.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            @NotNull
            public final Month copy(@NotNull String title) {
                Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
                return new Month(title);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Month) && Intrinsics.areEqual(this.title, ((Month) other).title);
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return this.title.hashCode();
            }

            @NotNull
            public String toString() {
                return "Month(title=" + this.title + ")";
            }
        }

        /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Question;", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row;", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "item", "", "selected", "<init>", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;Z)V", "component1", "()Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "component2", "()Z", "copy", "(Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;Z)Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row$Question;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "getItem", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getSelected", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Question extends Row {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final SolvedProblemWithMessageSummary item;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean selected;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Question(@NotNull SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(solvedProblemWithMessageSummary, "item");
                this.item = solvedProblemWithMessageSummary;
                this.selected = z;
            }

            public static /* synthetic */ Question copy$default(Question question, SolvedProblemWithMessageSummary solvedProblemWithMessageSummary, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    solvedProblemWithMessageSummary = question.item;
                }
                if ((i & 2) != 0) {
                    z = question.selected;
                }
                return question.copy(solvedProblemWithMessageSummary, z);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SolvedProblemWithMessageSummary getItem() {
                return this.item;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getSelected() {
                return this.selected;
            }

            @NotNull
            public final Question copy(@NotNull SolvedProblemWithMessageSummary item, boolean selected) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new Question(item, selected);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Question)) {
                    return false;
                }
                Question question = (Question) other;
                return Intrinsics.areEqual(this.item, question.item) && this.selected == question.selected;
            }

            @NotNull
            public final SolvedProblemWithMessageSummary getItem() {
                return this.item;
            }

            public final boolean getSelected() {
                return this.selected;
            }

            public int hashCode() {
                return (this.item.hashCode() * 31) + Boolean.hashCode(this.selected);
            }

            @NotNull
            public String toString() {
                return "Question(item=" + this.item + ", selected=" + this.selected + ")";
            }
        }

        public /* synthetic */ Row(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Row() {
        }
    }

    /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012JH\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u0012R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0012¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$State;", "", "", "Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$Row;", "rows", "", "count", "", "allSelected", "loading", "failed", "<init>", "(Ljava/util/List;IZZZ)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()Z", "component4", "component5", "copy", "(Ljava/util/List;IZZZ)Lcom/mathsolvenow/panda/ui/main/history/HistorySelectionViewModel$State;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getRows", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getCount", "c", "Z", "getAllSelected", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getLoading", "e", "getFailed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Row> rows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int count;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean allSelected;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean loading;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean failed;

        public State() {
            this(null, 0, false, false, false, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ State copy$default(State state, List list, int i, boolean z, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = state.rows;
            }
            if ((i2 & 2) != 0) {
                i = state.count;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                z = state.allSelected;
            }
            boolean z4 = z;
            if ((i2 & 8) != 0) {
                z2 = state.loading;
            }
            boolean z5 = z2;
            if ((i2 & 16) != 0) {
                z3 = state.failed;
            }
            return state.copy(list, i3, z4, z5, z3);
        }

        @NotNull
        public final List<Row> component1() {
            return this.rows;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAllSelected() {
            return this.allSelected;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFailed() {
            return this.failed;
        }

        @NotNull
        public final State copy(@NotNull List<? extends Row> rows, int count, boolean allSelected, boolean loading, boolean failed) {
            Intrinsics.checkNotNullParameter(rows, "rows");
            return new State(rows, count, allSelected, loading, failed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.rows, state.rows) && this.count == state.count && this.allSelected == state.allSelected && this.loading == state.loading && this.failed == state.failed;
        }

        public final boolean getAllSelected() {
            return this.allSelected;
        }

        public final int getCount() {
            return this.count;
        }

        public final boolean getFailed() {
            return this.failed;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @NotNull
        public final List<Row> getRows() {
            return this.rows;
        }

        public int hashCode() {
            return (((((((this.rows.hashCode() * 31) + Integer.hashCode(this.count)) * 31) + Boolean.hashCode(this.allSelected)) * 31) + Boolean.hashCode(this.loading)) * 31) + Boolean.hashCode(this.failed);
        }

        @NotNull
        public String toString() {
            return "State(rows=" + this.rows + ", count=" + this.count + ", allSelected=" + this.allSelected + ", loading=" + this.loading + ", failed=" + this.failed + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public State(@NotNull List<? extends Row> list, int i, boolean z, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(list, "rows");
            this.rows = list;
            this.count = i;
            this.allSelected = z;
            this.loading = z2;
            this.failed = z3;
        }

        public /* synthetic */ State(List list, int i, boolean z, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? CollectionsKt.emptyList() : list, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? true : z2, (i2 & 16) == 0 ? z3 : false);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistorySelectionViewModel$load$1, reason: invalid class name */
    /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistorySelectionViewModel$load$1", f = "HistorySelectionViewModel.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.history.HistorySelectionViewModel$load$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HistorySelectionViewModel.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/mathsolvenow/panda/data/model/entity/SolvedProblemWithMessageSummary;", "error", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistorySelectionViewModel$load$1$1", f = "HistorySelectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00481 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends SolvedProblemWithMessageSummary>>, Throwable, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HistorySelectionViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00481(HistorySelectionViewModel historySelectionViewModel, Continuation<? super C00481> continuation) {
                super(3, continuation);
                this.this$0 = historySelectionViewModel;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                if (this.this$0.validSession()) {
                    this.this$0.getState().setValue(new State(null, 0, false, false, true, 7, null));
                }
                LogUtils.INSTANCE.debugInfo("HistorySelection", "读取本地历史失败：" + th.getClass().getSimpleName());
                return Unit.INSTANCE;
            }

            public final Object invoke(FlowCollector<? super List<SolvedProblemWithMessageSummary>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                C00481 c00481 = new C00481(this.this$0, continuation);
                c00481.L$0 = th;
                return c00481.invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HistorySelectionViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCatch = FlowKt.catch(HistorySelectionViewModel.this.repository.observeSelectionHistory(), new C00481(HistorySelectionViewModel.this, null));
                final HistorySelectionViewModel historySelectionViewModel = HistorySelectionViewModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.main.history.HistorySelectionViewModel.load.1.2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(List<SolvedProblemWithMessageSummary> list, Continuation<? super Unit> continuation) {
                        if (!historySelectionViewModel.validSession()) {
                            return Unit.INSTANCE;
                        }
                        HistorySelectionViewModel historySelectionViewModel2 = historySelectionViewModel;
                        ArrayList arrayList = new ArrayList();
                        for (T t : list) {
                            if (!StringsKt.isBlank(((SolvedProblemWithMessageSummary) t).getProblem().getQuestionId())) {
                                arrayList.add(t);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (T t2 : arrayList) {
                            if (hashSet.add(((SolvedProblemWithMessageSummary) t2).getProblem().getQuestionId())) {
                                arrayList2.add(t2);
                            }
                        }
                        historySelectionViewModel2.history = arrayList2;
                        SolutionHistorySelection solutionHistorySelection = historySelectionViewModel.selection;
                        List list2 = historySelectionViewModel.history;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((SolvedProblemWithMessageSummary) it.next()).getProblem().getQuestionId());
                        }
                        solutionHistorySelection.update(arrayList3);
                        historySelectionViewModel.b();
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowCatch.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HistorySelectionViewModel() {
        String strCurrentUid = AppWebSessions.INSTANCE.currentUid();
        this.uid = strCurrentUid == null ? "" : strCurrentUid;
        this.repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
        this.selection = new SolutionHistorySelection();
        this.history = CollectionsKt.emptyList();
        this.state = new MutableLiveData<>(new State(null, 0, false, false, false, 31, null));
    }

    public final void b() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMM yyyy", Locale.getDefault());
        List<SolvedProblemWithMessageSummary> list = this.history;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Long timestamp = ((SolvedProblemWithMessageSummary) obj).getProblem().getTimestamp();
            String str = simpleDateFormat.format(new Date(timestamp != null ? timestamp.longValue() : 0L));
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            Intrinsics.checkNotNull(str2);
            List listListOf = CollectionsKt.listOf(new Row.Month(str2));
            List<SolvedProblemWithMessageSummary> list3 = list2;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (SolvedProblemWithMessageSummary solvedProblemWithMessageSummary : list3) {
                arrayList3.add(new Row.Question(solvedProblemWithMessageSummary, this.selection.getSelectedIds().contains(solvedProblemWithMessageSummary.getProblem().getQuestionId())));
            }
            CollectionsKt.addAll(arrayList2, CollectionsKt.plus(listListOf, arrayList3));
        }
        this.state.setValue(new State(arrayList2, this.selection.getSelectedIds().size(), this.selection.getAllSelected(), false, false, 16, null));
    }

    @NotNull
    public final List<String> confirm() {
        if (!validSession()) {
            return CollectionsKt.emptyList();
        }
        List<String> listOrderedSelection = this.selection.orderedSelection();
        if (!listOrderedSelection.isEmpty()) {
            FirebaseLogger.INSTANCE.logEvent("click_history_create_study_set", MapsKt.mapOf(TuplesKt.to("selected_count", Integer.valueOf(listOrderedSelection.size()))));
        }
        return listOrderedSelection;
    }

    @NotNull
    public final MutableLiveData<State> getState() {
        return this.state;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final void load() {
        Job job = this.loading;
        if ((job == null || !job.isActive()) && validSession()) {
            MutableLiveData<State> mutableLiveData = this.state;
            State state = (State) mutableLiveData.getValue();
            mutableLiveData.setValue(state != null ? State.copy$default(state, null, 0, false, true, false, 7, null) : null);
            this.loading = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    public final boolean toggle(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!validSession()) {
            return false;
        }
        boolean z = this.selection.toggle(id);
        b();
        return z;
    }

    public final boolean toggleAll() {
        if (!validSession()) {
            return false;
        }
        FirebaseLogger.INSTANCE.logEvent("click_history_select_all", MapsKt.mapOf(TuplesKt.to("is_selected", Boolean.valueOf(!this.selection.getAllSelected()))));
        boolean z = this.selection.toggleAll();
        b();
        return z;
    }

    public final boolean validSession() {
        return AppWebSessions.INSTANCE.isCurrentUser(this.uid);
    }
}
