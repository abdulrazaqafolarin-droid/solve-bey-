package com.mathsolvenow.panda.ui.studyset;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ToastUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseVbActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.AppOpenAdHotStartHandler;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.web.PackagedH5Page;
import com.mathsolvenow.panda.databinding.ActivityStudySetBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.examprep.ExamPrepActivity;
import com.mathsolvenow.panda.ui.examprep.ExamPrepRoute;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.web.engine.WebEngine;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 g2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002ghB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\u0015J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u000fJ\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020&H\u0014¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020\u0006H\u0014¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0014¢\u0006\u0004\b1\u0010\u0005R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020G0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0016\u0010d\u001a\u0004\u0018\u00010a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u000b¨\u0006i"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbActivity;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityStudySetBinding;", "<init>", "()V", "", "D", "Y", "", "N", "()Z", "", "raw", "U", "(Ljava/lang/String;)V", "T", "id", "Lcom/google/gson/JsonObject;", "params", "i0", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "d0", "value", "C", "(Z)Lcom/google/gson/JsonObject;", "result", "g0", "code", "M", "(Ljava/lang/String;Ljava/lang/String;)V", RewardPlus.NAME, DataSchemeDataSource.SCHEME_DATA, "K", "script", "h0", "X", "J", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroy", "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", "a", "Lcom/mathsolvenow/panda/app/web/PackagedH5Page;", AppWebPayload.PRESENTATION_PAGE, "Lcom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/studyset/StudySetNativeOperations;", "native", "Lcom/mathsolvenow/panda/ui/studyset/StudySetPrinter;", "c", "Lkotlin/Lazy;", "R", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetPrinter;", "printer", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "restoredUrl", "Lcom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker;", "e", "Lcom/mathsolvenow/panda/ui/studyset/StudySetMaterialPicker;", "materialPicker", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "loadingJob", "", "g", "Ljava/util/Set;", "downloads", "h", "Z", "dark", "Lcom/mathsolvenow/panda/ui/studyset/StudySetActivity$PendingPaywall;", "i", "Lcom/mathsolvenow/panda/ui/studyset/StudySetActivity$PendingPaywall;", "pendingPaywall", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "j", "Landroidx/activity/result/ActivityResultLauncher;", "paywall", "O", "()Lcom/mathsolvenow/panda/databinding/ActivityStudySetBinding;", "binding", "Q", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetViewModel;", "model", "Landroid/webkit/WebView;", "S", "()Landroid/webkit/WebView;", "web", "P", "loaded", "Companion", "PendingPaywall", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStudySetActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StudySetActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,349:1\n1#2:350\n256#3,2:351\n256#3,2:355\n256#3,2:357\n1869#4,2:353\n*S KotlinDebug\n*F\n+ 1 StudySetActivity.kt\ncom/mathsolvenow/panda/ui/studyset/StudySetActivity\n*L\n170#1:351,2\n147#1:355,2\n148#1:357,2\n327#1:353,2\n*E\n"})
public final class StudySetActivity extends BaseVbActivity<StudySetViewModel, ActivityStudySetBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public PackagedH5Page page;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public StudySetNativeOperations native;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public String restoredUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Job loadingJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean dark;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public PendingPaywall pendingPaywall;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy printer = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.h
        public final Object invoke() {
            return StudySetActivity.f0(this.a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final StudySetMaterialPicker materialPicker = new StudySetMaterialPicker(this, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.i
        public final Object invoke() {
            return StudySetActivity.a0(this.a);
        }
    }, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.j
        public final Object invoke() {
            return Boolean.valueOf(StudySetActivity.b0(this.a));
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<Job> downloads = new LinkedHashSet();

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> paywall = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.studyset.k
        public final void onActivityResult(Object obj) {
            StudySetActivity.c0(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: StudySetActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetActivity$Companion;", "", "<init>", "()V", "start", "", "context", "Landroid/content/Context;", "deckId", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            companion.start(context, str);
        }

        public final void start(@NotNull Context context, @Nullable String deckId) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) StudySetActivity.class).putExtra("deckId", deckId));
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: StudySetActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetActivity$PendingPaywall;", "", "", "requestId", "", "deckId", "generation", "<init>", "(Ljava/lang/String;Ljava/lang/Long;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Long;", "()Ljava/lang/Long;", "J", "()J", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PendingPaywall {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String requestId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long deckId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final long generation;

        public PendingPaywall(@NotNull String str, @Nullable Long l, long j) {
            Intrinsics.checkNotNullParameter(str, "requestId");
            this.requestId = str;
            this.deckId = l;
            this.generation = j;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getDeckId() {
            return this.deckId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingPaywall)) {
                return false;
            }
            PendingPaywall pendingPaywall = (PendingPaywall) other;
            return Intrinsics.areEqual(this.requestId, pendingPaywall.requestId) && Intrinsics.areEqual(this.deckId, pendingPaywall.deckId) && this.generation == pendingPaywall.generation;
        }

        public int hashCode() {
            int iHashCode = this.requestId.hashCode() * 31;
            Long l = this.deckId;
            return ((iHashCode + (l == null ? 0 : l.hashCode())) * 31) + Long.hashCode(this.generation);
        }

        @NotNull
        public String toString() {
            return "PendingPaywall(requestId=" + this.requestId + ", deckId=" + this.deckId + ", generation=" + this.generation + ")";
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.studyset.StudySetActivity$initView$3, reason: invalid class name */
    /* JADX INFO: compiled from: StudySetActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/mathsolvenow/panda/ui/studyset/StudySetActivity$initView$3", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3 extends OnBackPressedCallback {
        public AnonymousClass3() {
            super(true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void b(StudySetActivity studySetActivity, PackagedH5Page packagedH5Page, Long l, String str) {
            if (studySetActivity.page == packagedH5Page) {
                if (!Intrinsics.areEqual(packagedH5Page != null ? Long.valueOf(packagedH5Page.getDocumentGeneration()) : null, l) || Intrinsics.areEqual(str, "true")) {
                    return;
                }
                studySetActivity.finish();
            }
        }

        public void handleOnBackPressed() {
            final PackagedH5Page packagedH5Page = StudySetActivity.this.page;
            WebView webViewS = StudySetActivity.this.S();
            final Long lValueOf = packagedH5Page != null ? Long.valueOf(packagedH5Page.getDocumentGeneration()) : null;
            if (!StudySetActivity.this.P() || webViewS == null) {
                StudySetActivity.this.finish();
                return;
            }
            String strEvent$default = StudySetHostPolicy.event$default(StudySetHostPolicy.INSTANCE, "back", null, 2, null);
            final StudySetActivity studySetActivity = StudySetActivity.this;
            webViewS.evaluateJavascript(strEvent$default, new ValueCallback() { // from class: com.mathsolvenow.panda.ui.studyset.p
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    StudySetActivity.AnonymousClass3.b(studySetActivity, packagedH5Page, lValueOf, (String) obj);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean E(StudySetActivity studySetActivity) {
        return (studySetActivity.isFinishing() || studySetActivity.isDestroyed() || !studySetActivity.Q().validSession()) ? false : true;
    }

    public static final WebResourceResponse F(StudySetActivity studySetActivity, WebResourceRequest webResourceRequest) {
        Intrinsics.checkNotNullParameter(webResourceRequest, "it");
        StudySetNativeOperations studySetNativeOperations = studySetActivity.native;
        if (studySetNativeOperations != null) {
            return studySetNativeOperations.localResource(webResourceRequest);
        }
        return null;
    }

    public static final Unit G(StudySetActivity studySetActivity) {
        ProgressBar progressBar = studySetActivity.O().loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(8);
        return Unit.INSTANCE;
    }

    public static final Unit H(StudySetActivity studySetActivity) {
        ProgressBar progressBar = studySetActivity.O().loading;
        Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
        progressBar.setVisibility(8);
        Button button = studySetActivity.O().retry;
        Intrinsics.checkNotNullExpressionValue(button, "retry");
        button.setVisibility(0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit I(StudySetActivity studySetActivity) {
        studySetActivity.finish();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void L(StudySetActivity studySetActivity, String str, JsonObject jsonObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = new JsonObject();
        }
        studySetActivity.K(str, jsonObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void V(StudySetActivity studySetActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual(bundle.getString("uid"), studySetActivity.Q().getUid()) && studySetActivity.Q().validSession()) {
            studySetActivity.startActivity(new Intent((Context) studySetActivity, (Class<?>) StudySetCreationActivity.class).putExtra("createEntrance", bundle.getString("entrance")).putExtra("source", bundle.getString("source")));
        }
    }

    public static final void W(StudySetActivity studySetActivity, View view) {
        PackagedH5Page packagedH5Page = studySetActivity.page;
        if (packagedH5Page != null) {
            packagedH5Page.retry();
        }
    }

    public static final Unit Z(StudySetActivity studySetActivity, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "source");
        if (studySetActivity.N()) {
            studySetActivity.materialPicker.pick(str, str2);
        } else {
            StudySetNativeOperations studySetNativeOperations = studySetActivity.native;
            if (studySetNativeOperations != null) {
                studySetNativeOperations.failure(str, "NOT_FOREGROUND");
            }
        }
        return Unit.INSTANCE;
    }

    public static final StudySetNativeOperations a0(StudySetActivity studySetActivity) {
        return studySetActivity.native;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean b0(StudySetActivity studySetActivity) {
        return (studySetActivity.isFinishing() || studySetActivity.isDestroyed() || !studySetActivity.Q().validSession()) ? false : true;
    }

    public static final void c0(StudySetActivity studySetActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        PendingPaywall pendingPaywall = studySetActivity.pendingPaywall;
        if (pendingPaywall == null) {
            return;
        }
        studySetActivity.pendingPaywall = null;
        String requestId = pendingPaywall.getRequestId();
        PackagedH5Page packagedH5Page = studySetActivity.page;
        if (packagedH5Page == null) {
            return;
        }
        long generation = pendingPaywall.getGeneration();
        if (packagedH5Page.getDocumentGeneration() != generation) {
            return;
        }
        Intent data = activityResult.getData();
        if (!Intrinsics.areEqual(data != null ? data.getStringExtra(VipBuyMoreAIActivity.PAYMENT_RESULT_KEY) : null, "purchased")) {
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(studySetActivity), (CoroutineContext) null, (CoroutineStart) null, new StudySetActivity$paywall$1$5(studySetActivity, packagedH5Page, generation, requestId, null), 3, (Object) null);
            return;
        }
        if (studySetActivity.page == packagedH5Page && studySetActivity.P() && packagedH5Page.getDocumentGeneration() == generation && studySetActivity.Q().validSession()) {
            Long deckId = pendingPaywall.getDeckId();
            if (deckId != null) {
                studySetActivity.Q().grantStudySetContent(deckId.longValue());
            }
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            Boolean bool = Boolean.TRUE;
            jsonObject2.addProperty("isMember", bool);
            Unit unit = Unit.INSTANCE;
            jsonObject.add("entitlement", jsonObject2);
            studySetActivity.K("entitlementChanged", jsonObject);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.addProperty("unlocked", bool);
            studySetActivity.g0(requestId, jsonObject3);
        }
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(studySetActivity), (CoroutineContext) null, (CoroutineStart) null, new StudySetActivity$paywall$1$4(studySetActivity, null), 3, (Object) null);
    }

    public static final Unit e0(StudySetActivity studySetActivity, PackagedH5Page packagedH5Page, Long l, String str, boolean z) {
        if (!z) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
        }
        if (studySetActivity.page == packagedH5Page) {
            if (Intrinsics.areEqual(packagedH5Page != null ? Long.valueOf(packagedH5Page.getDocumentGeneration()) : null, l)) {
                studySetActivity.g0(str, studySetActivity.C(z));
            }
        }
        return Unit.INSTANCE;
    }

    public static final StudySetPrinter f0(StudySetActivity studySetActivity) {
        return new StudySetPrinter(studySetActivity);
    }

    public static final String j0(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null) {
            return null;
        }
        if (!jsonElement.isJsonPrimitive()) {
            jsonElement = null;
        }
        if (jsonElement != null) {
            return jsonElement.getAsString();
        }
        return null;
    }

    public final JsonObject C(boolean value) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("completed", Boolean.valueOf(value));
        return jsonObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        Object obj;
        if (this.page != null || isFinishing() || isDestroyed()) {
            return;
        }
        String uid = Q().getUid();
        Function0 function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.m
            public final Object invoke() {
                return Boolean.valueOf(StudySetActivity.E(this.a));
            }
        };
        StudySetHostPolicy studySetHostPolicy = StudySetHostPolicy.INSTANCE;
        PackagedH5Page packagedH5Page = new PackagedH5Page(this, uid, this, function0, new StudySetActivity$createPage$host$2(studySetHostPolicy), new StudySetActivity$createPage$host$3(studySetHostPolicy), "study_set", Integer.valueOf(ContextCompat.getColor(this, 2131099817)), null, 0, false, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.n
            public final Object invoke(Object obj2) {
                return StudySetActivity.F(this.a, (WebResourceRequest) obj2);
            }
        }, new StudySetActivity$createPage$host$5(this, null), new StudySetActivity$createPage$host$6(this, null), new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.o
            public final Object invoke() {
                return StudySetActivity.G(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.d
            public final Object invoke() {
                return StudySetActivity.H(this.a);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.e
            public final Object invoke() {
                return StudySetActivity.I(this.a);
            }
        }, new StudySetActivity$createPage$host$10(this), null, 262912, null);
        this.page = packagedH5Page;
        O().webContainer.addView(packagedH5Page.getView(), new ViewGroup.LayoutParams(-1, -1));
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(Boolean.valueOf(packagedH5Page.initialize(MapsKt.mapOf(new Pair[]{TuplesKt.to(StudySetHostPolicy.CHANNEL, new StudySetActivity$createPage$ready$1$1(this)), TuplesKt.to("StudySetNativeV1", new StudySetActivity$createPage$ready$1$2(this))}), new StudySetActivity$createPage$ready$1$3(this))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj)) {
            obj = bool;
        }
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        J();
        ToastUtils.showShort(R.string.please_try_again_later);
        finish();
    }

    public final void J() {
        PackagedH5Page packagedH5Page = this.page;
        this.page = null;
        if (packagedH5Page != null) {
            packagedH5Page.dispose();
        }
        X();
    }

    public final void K(String name, JsonObject data) {
        if (P()) {
            h0(StudySetHostPolicy.INSTANCE.event(name, data));
        }
    }

    public final void M(String id, String code) {
        h0(StudySetHostPolicy.INSTANCE.failure(id, code));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean N() {
        return (this.page == null || isFinishing() || !getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ActivityStudySetBinding O() {
        return (ActivityStudySetBinding) getMViewBind();
    }

    public final boolean P() {
        PackagedH5Page packagedH5Page = this.page;
        return packagedH5Page != null && packagedH5Page.getLoaded();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final StudySetViewModel Q() {
        return (StudySetViewModel) getMViewModel();
    }

    public final StudySetPrinter R() {
        return (StudySetPrinter) this.printer.getValue();
    }

    public final WebView S() {
        WebEngine engine;
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null || (engine = packagedH5Page.getEngine()) == null) {
            return null;
        }
        return engine.getAndroidWebView();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void T(String raw) throws NoWhenBranchMatchedException {
        WebView webViewS;
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null) {
            return;
        }
        long documentGeneration = packagedH5Page.getDocumentGeneration();
        StudySetHostPolicy studySetHostPolicy = StudySetHostPolicy.INSTANCE;
        StudySetHostPolicy.Parsed parsed = studySetHostPolicy.parse(raw);
        if (!(parsed instanceof StudySetHostPolicy.Parsed.Ok)) {
            if (parsed instanceof StudySetHostPolicy.Parsed.Reject) {
                StudySetHostPolicy.Parsed.Reject reject = (StudySetHostPolicy.Parsed.Reject) parsed;
                M(reject.getId(), reject.getCode());
                return;
            } else {
                if (!Intrinsics.areEqual(parsed, StudySetHostPolicy.Parsed.Ignore.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        StudySetHostPolicy.Call call = ((StudySetHostPolicy.Parsed.Ok) parsed).getCall();
        String id = call.getId();
        String method = call.getMethod();
        switch (method.hashCode()) {
            case -1698770038:
                if (method.equals("auth.requireLogin")) {
                    Intrinsics.checkNotNull(id);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("loggedIn", Boolean.valueOf(Q().validSession()));
                    Unit unit = Unit.INSTANCE;
                    g0(id, jsonObject);
                    return;
                }
                return;
            case -1345850148:
                if (method.equals("analytics.log")) {
                    FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                    String asString = call.getParams().get(RewardPlus.NAME).getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    firebaseLogger.logEvent(asString, studySetHostPolicy.analyticsParams(call.getParams()));
                    return;
                }
                return;
            case -1224502633:
                if (method.equals("haptic") && N() && (webViewS = S()) != null) {
                    webViewS.performHapticFeedback(3);
                    return;
                }
                return;
            case -998618146:
                if (method.equals("share.print")) {
                    Intrinsics.checkNotNull(id);
                    d0(id, call.getParams());
                    return;
                }
                return;
            case -939668115:
                if (method.equals("nav.close")) {
                    finish();
                    return;
                }
                return;
            case -799736034:
                if (method.equals("share.system")) {
                    Intrinsics.checkNotNull(id);
                    i0(id, call.getParams());
                    return;
                }
                return;
            case 651239187:
                if (method.equals("paywall.request")) {
                    if (!N() || this.pendingPaywall != null) {
                        Intrinsics.checkNotNull(id);
                        M(id, "failed");
                        return;
                    }
                    Intrinsics.checkNotNull(id);
                    this.pendingPaywall = new PendingPaywall(id, studySetHostPolicy.paywallDeckId(call.getParams()), documentGeneration);
                    VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (ActivityResultLauncher) this.paywall, (Context) this, "study_set_" + call.getParams().get("source").getAsString(), false, 8, (Object) null);
                    return;
                }
                return;
            case 1525493946:
                if (method.equals("file.download")) {
                    Job jobLaunch$default = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, CoroutineStart.LAZY, new StudySetActivity$handle$job$1(this, call, packagedH5Page, documentGeneration, id, null), 1, (Object) null);
                    this.downloads.add(jobLaunch$default);
                    jobLaunch$default.start();
                    return;
                }
                return;
            case 2048259125:
                if (method.equals("nav.open")) {
                    ExamPrepRoute examPrepRoute = studySetHostPolicy.examPrepRoute(call);
                    boolean z = examPrepRoute != null && N();
                    if (z) {
                        ExamPrepActivity.Companion companion = ExamPrepActivity.INSTANCE;
                        Intrinsics.checkNotNull(examPrepRoute);
                        companion.start((Context) this, examPrepRoute);
                    }
                    Intrinsics.checkNotNull(id);
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("handled", Boolean.valueOf(z));
                    Unit unit2 = Unit.INSTANCE;
                    g0(id, jsonObject2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void U(String raw) {
        JsonObject jsonObject;
        String asString;
        Object obj;
        boolean z;
        JsonElement jsonElement;
        String asString2;
        Object obj2;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        Object obj3;
        JsonElement jsonElement4 = null;
        jsonElement4 = null;
        if (raw == null) {
            jsonObject = null;
        } else {
            String str = raw.length() <= 262144 ? raw : null;
            if (str != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    obj3 = Result.constructor-impl(JsonParser.parseString(str).getAsJsonObject());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj3 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                jsonObject = (JsonObject) obj3;
            } else {
                jsonObject = null;
            }
        }
        if (Intrinsics.areEqual((jsonObject == null || (jsonElement3 = jsonObject.get("v")) == null) ? null : jsonElement3.toString(), "1")) {
            JsonElement jsonElement5 = jsonObject.get("method");
            if (Intrinsics.areEqual(jsonElement5 != null ? jsonElement5.toString() : null, "\"openCreation\"")) {
                JsonElement jsonElement6 = jsonObject.get("id");
                if (jsonElement6 != null) {
                    if (!jsonElement6.isJsonPrimitive() || !jsonElement6.getAsJsonPrimitive().isString()) {
                        jsonElement6 = null;
                    }
                    if (jsonElement6 == null || (asString2 = jsonElement6.getAsString()) == null || !new Regex("[A-Za-z0-9_.:-]{1,96}").matches(asString2)) {
                        return;
                    }
                    try {
                        Result.Companion companion3 = Result.Companion;
                        JsonObject asJsonObject = jsonObject.getAsJsonObject("params");
                        obj2 = Result.constructor-impl((asJsonObject == null || (jsonElement2 = asJsonObject.get("entrance")) == null) ? null : jsonElement2.getAsString());
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    String str2 = (String) (Result.isFailure-impl(obj2) ? null : obj2);
                    if (!N() || !CollectionsKt.contains(SetsKt.setOf(new String[]{"flashcards", "quiz", "guide"}), str2)) {
                        StudySetNativeOperations studySetNativeOperations = this.native;
                        if (studySetNativeOperations != null) {
                            studySetNativeOperations.failure(asString2, "NOT_FOREGROUND");
                            return;
                        }
                        return;
                    }
                    StudySetSourceSheet.Companion companion5 = StudySetSourceSheet.INSTANCE;
                    FragmentManager supportFragmentManager = getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    String uid = Q().getUid();
                    Intrinsics.checkNotNull(str2);
                    companion5.show(supportFragmentManager, uid, str2);
                    StudySetNativeOperations studySetNativeOperations2 = this.native;
                    if (studySetNativeOperations2 != null) {
                        studySetNativeOperations2.result(asString2, new JsonPrimitive(Boolean.TRUE));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (Intrinsics.areEqual((jsonObject == null || (jsonElement = jsonObject.get("v")) == null) ? null : jsonElement.toString(), "1")) {
            JsonElement jsonElement7 = jsonObject.get("method");
            if (Intrinsics.areEqual(jsonElement7 != null ? jsonElement7.toString() : null, "\"openPrivacyPolicy\"")) {
                JsonElement jsonElement8 = jsonObject.get("id");
                if (jsonElement8 != null) {
                    if (jsonElement8.isJsonPrimitive() && jsonElement8.getAsJsonPrimitive().isString()) {
                        jsonElement4 = jsonElement8;
                    }
                    if (jsonElement4 == null || (asString = jsonElement4.getAsString()) == null || !new Regex("[A-Za-z0-9_.:-]{1,96}").matches(asString)) {
                        return;
                    }
                    if (N()) {
                        try {
                            Result.Companion companion6 = Result.Companion;
                            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://solvely.ai/privacy-policy")));
                            obj = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion7 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        if (Result.isSuccess-impl(obj)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    StudySetNativeOperations studySetNativeOperations3 = this.native;
                    if (studySetNativeOperations3 != null) {
                        studySetNativeOperations3.result(asString, new JsonPrimitive(Boolean.valueOf(z)));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        StudySetNativeOperations studySetNativeOperations4 = this.native;
        if (studySetNativeOperations4 != null) {
            studySetNativeOperations4.handle(raw);
        }
    }

    public final void X() {
        Job job = this.loadingJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.loadingJob = null;
        Iterator it = CollectionsKt.toList(this.downloads).iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        this.downloads.clear();
        this.materialPicker.cancelCurrent();
        R().close();
        StudySetNativeOperations studySetNativeOperations = this.native;
        if (studySetNativeOperations != null) {
            studySetNativeOperations.close();
        }
        this.native = null;
        this.pendingPaywall = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y() {
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page == null) {
            D();
            return;
        }
        Job job = this.loadingJob;
        if (job == null || !job.isActive()) {
            this.materialPicker.cancelCurrent();
            StudySetNativeOperations studySetNativeOperations = this.native;
            if (studySetNativeOperations != null) {
                studySetNativeOperations.close();
            }
            this.native = new StudySetNativeOperations(this, Q(), new StudySetActivity$load$1(this), new Function2() { // from class: com.mathsolvenow.panda.ui.studyset.l
                public final Object invoke(Object obj, Object obj2) {
                    return StudySetActivity.Z(this.a, (String) obj, (String) obj2);
                }
            }, new StudySetActivity$load$3(this.materialPicker));
            packagedH5Page.beginLoad();
            long documentGeneration = packagedH5Page.getDocumentGeneration();
            Button button = O().retry;
            Intrinsics.checkNotNullExpressionValue(button, "retry");
            button.setVisibility(8);
            ProgressBar progressBar = O().loading;
            Intrinsics.checkNotNullExpressionValue(progressBar, "loading");
            progressBar.setVisibility(0);
            this.loadingJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new StudySetActivity$load$4(this, packagedH5Page, documentGeneration, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    public final void d0(final String id, JsonObject params) {
        String asString;
        String asString2;
        final PackagedH5Page packagedH5Page = this.page;
        final Long lValueOf = packagedH5Page != null ? Long.valueOf(packagedH5Page.getDocumentGeneration()) : null;
        WebView webViewS = S();
        if (!N() || webViewS == null) {
            g0(id, C(false));
            return;
        }
        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("StudySet 打印返回");
        StudySetPrinter studySetPrinterR = R();
        JsonElement jsonElement = params.get("html");
        if (jsonElement == null) {
            asString = null;
        } else {
            if (!jsonElement.isJsonPrimitive()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
        }
        JsonElement jsonElement2 = params.get(CampaignEx.JSON_KEY_TITLE);
        if (jsonElement2 == null) {
            asString2 = "Study Set";
        } else {
            JsonElement jsonElement3 = jsonElement2.isJsonPrimitive() ? jsonElement2 : null;
            if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                asString2 = "Study Set";
            }
        }
        studySetPrinterR.print(asString, asString2, webViewS, new Function1() { // from class: com.mathsolvenow.panda.ui.studyset.f
            public final Object invoke(Object obj) {
                return StudySetActivity.e0(this.a, packagedH5Page, lValueOf, id, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void g0(String id, JsonObject result) {
        h0(StudySetHostPolicy.INSTANCE.response(id, result));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(String script) {
        WebView webViewS = S();
        if (webViewS != null && !isDestroyed() && Q().validSession() && StudySetHostPolicy.INSTANCE.trustedPage(webViewS.getUrl())) {
            webViewS.evaluateJavascript(script, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(String id, JsonObject params) {
        Object obj;
        if (!N()) {
            g0(id, C(false));
            return;
        }
        String strJ0 = j0(params, "fileRef");
        File fileDownloaded = strJ0 != null ? Q().downloaded(strJ0) : null;
        Intent intent = new Intent("android.intent.action.SEND");
        if (fileDownloaded != null) {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".epfiles", fileDownloaded);
            String type = getContentResolver().getType(uriForFile);
            if (type == null) {
                type = "application/octet-stream";
            }
            intent.setType(type);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.addFlags(1);
            intent.setClipData(ClipData.newRawUri(fileDownloaded.getName(), uriForFile));
        } else {
            intent.setType("text/plain");
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{j0(params, MimeTypes.BASE_TYPE_TEXT), j0(params, "url")}), "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String str = StringsKt.isBlank(strJoinToString$default) ? null : strJoinToString$default;
        if (str != null) {
            intent.putExtra("android.intent.extra.TEXT", str);
        }
        String strJ1 = j0(params, CampaignEx.JSON_KEY_TITLE);
        if (strJ1 != null) {
            intent.putExtra("android.intent.extra.SUBJECT", strJ1);
        }
        AppOpenAdHotStartHandler.INSTANCE.setSkipNextShow("StudySet 分享返回");
        try {
            Result.Companion companion = Result.Companion;
            startActivity(Intent.createChooser(intent, j0(params, CampaignEx.JSON_KEY_TITLE)));
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        boolean z = Result.isSuccess-impl(obj);
        if (!z) {
            AppOpenAdHotStartHandler.INSTANCE.clearSkipFlag();
        }
        g0(id, C(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        String string;
        String str = null;
        if (savedInstanceState != null && (string = savedInstanceState.getString("studySetUrl")) != null && Intrinsics.areEqual(savedInstanceState.getString("studySetUid"), Q().getUid()) && StudySetHostPolicy.INSTANCE.trustedPage(string)) {
            str = string;
        }
        this.restoredUrl = str;
        getSupportFragmentManager().setFragmentResultListener(StudySetSourceSheet.RESULT, this, new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.studyset.c
            public final void onFragmentResult(String str2, Bundle bundle) {
                StudySetActivity.V(this.a, str2, bundle);
            }
        });
        boolean zIsDarkMode = AppearanceManager.INSTANCE.isDarkMode(this);
        this.dark = zIsDarkMode;
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, !zIsDarkMode);
        D();
        getOnBackPressedDispatcher().addCallback(this, new AnonymousClass3());
        O().retry.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.studyset.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudySetActivity.W(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        boolean zIsDarkMode = AppearanceManager.INSTANCE.isDarkMode(this);
        if (zIsDarkMode == this.dark) {
            return;
        }
        this.dark = zIsDarkMode;
        O().layoutRoot.setBackgroundResource(2131099817);
        PackagedH5Page packagedH5Page = this.page;
        if (packagedH5Page != null) {
            packagedH5Page.setBackgroundColor(ContextCompat.getColor(this, 2131099817));
        }
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, !this.dark);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("theme", this.dark ? "dark" : "light");
        Unit unit = Unit.INSTANCE;
        K("themeChanged", jsonObject);
    }

    public void onDestroy() {
        J();
        this.materialPicker.close();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.page == null) {
            return;
        }
        if (Q().validSession()) {
            L(this, CampaignEx.JSON_NATIVE_VIDEO_RESUME, null, 2, null);
        } else {
            finish();
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        String url;
        Intrinsics.checkNotNullParameter(outState, "outState");
        WebView webViewS = S();
        if (webViewS != null && (url = webViewS.getUrl()) != null) {
            if (!StudySetHostPolicy.INSTANCE.trustedPage(url)) {
                url = null;
            }
            if (url != null) {
                outState.putString("studySetUrl", url);
                outState.putString("studySetUid", Q().getUid());
            }
        }
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
    }
}
